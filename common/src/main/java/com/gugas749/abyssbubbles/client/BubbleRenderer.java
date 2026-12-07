package com.gugas749.abyssbubbles.client;

import com.gugas749.abyssbubbles.AbyssBubblesConfig;
import com.gugas749.abyssbubbles.Constants;
import com.gugas749.abyssbubbles.data.BubbleStyle;
import com.gugas749.abyssbubbles.platform.ClientServices;
import com.gugas749.abyssbubbles.platform.services.IBubbleRenderHelper;
import com.gugas749.abyssbubbles.util.Color;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.player.Player;
import org.joml.Matrix4f;

import java.util.ArrayList;
import java.util.List;

/**
 * CLIENT: draws a player's chat bubbles above their head, facing the camera.
 * Called by the loader's "a player was rendered" event:
 *   NeoForge 1.21.1 -> RenderLivingEvent.Post
 *   Forge 1.20.1    -> RenderPlayerEvent.Post
 *
 * The bubble shapes come from one white texture tinted with the player's colors
 * (assets/abyssbubbles/textures/allparts.png, layout below). Units after the pose is set up are
 * GUI pixels, with +Y pointing DOWN, so the bubbles grow towards negative Y.
 */
public final class BubbleRenderer {

    // ── Texture layout (64 x 64) ──────────────────────────────────────────────
    private static final ResourceLocation TEXTURE = Constants.id("textures/allparts.png");
    private static final float TEXTURE_SIZE = 64.0F;
    /** Box outline at (0, 0) and box fill at (0, 32), both 48 x 32, stretched as a 9-slice. */
    private static final int BOX_W = 48, BOX_H = 32, BOX_OUTLINE_V = 0, BOX_FILL_V = 32;
    /** Size of the 9-slice corners: the part of the box texture that is never stretched. */
    private static final int CORNER = 7;
    /** Tail (the little arrow under the newest bubble): outline at (48, 0), fill at (48, 7), both 12 x 7. */
    private static final int TAIL_U = 48, TAIL_W = 12, TAIL_H = 7, TAIL_OUTLINE_V = 0, TAIL_FILL_V = 7;
    private static final float TAIL_SCALE = 0.6F;
    /** How far the tail reaches up into the box, so it joins the box's bottom edge. */
    private static final float TAIL_OVERLAP = 2.0F;

    // ── Layout ────────────────────────────────────────────────────────────────
    private static final float WORLD_SCALE = 0.025F;
    private static final int WRAP_WIDTH = 150;
    private static final int MIN_TEXT_WIDTH = 20;
    /** Font widths include one empty pixel after the last glyph: shift right by half of it to look centered. */
    private static final float TEXT_CENTER_FIX = 0.5F;

    /**
     * Draw order, back to front: box fill, box outline, tail fill, tail outline, text (at z = 0).
     * The sign is flipped on 1.20.1, see IBubbleRenderHelper.legacyBillboard().
     */
    private static final float Z_BOX_FILL = 0.04F, Z_BOX_OUTLINE = 0.03F, Z_TAIL_FILL = 0.02F, Z_TAIL_OUTLINE = 0.01F;

    /** Where one bubble ends up, worked out once and used by both drawing passes. */
    private record Placement(Bubble bubble, float left, float top, float width, float height) {}

    private BubbleRenderer() {}

    public static void render(Player player, PoseStack poseStack, MultiBufferSource buffers) {
        Minecraft mc = Minecraft.getInstance();
        // Your own bubbles would cover the screen in first person
        if (player == mc.player && mc.options.getCameraType().isFirstPerson()) return;

        BubbleStack stack = ClientBubbleData.bubbles(player.getUUID());
        stack.removeExpired(player.level().getGameTime(), AbyssBubblesConfig.bubbleLifetime());
        if (stack.isEmpty()) return;

        BubbleStyle style = ClientBubbleData.config(player.getUUID());
        Font font = mc.font;
        List<Placement> placements = layout(stack.bubbles(), font, AbyssBubblesConfig.bubblePadding(), (float) style.getSpacing());

        boolean legacy = ClientServices.RENDER.legacyBillboard();
        float zSign = legacy ? 1.0F : -1.0F;

        poseStack.pushPose();
        poseStack.translate(0.0, player.getBbHeight() + style.getOffset() / 10.0, 0.0);
        poseStack.mulPose(mc.getEntityRenderDispatcher().cameraOrientation());
        poseStack.scale(legacy ? -WORLD_SCALE : WORLD_SCALE, -WORLD_SCALE, WORLD_SCALE);
        Matrix4f pose = poseStack.last().pose();

        // Pass 1: every box (one buffer). Pass 2: every text. Text must come last: getting the font's
        // buffer from the MultiBufferSource can end the box buffer, so the two can't be interleaved.
        VertexConsumer shapes = buffers.getBuffer(RenderType.entityTranslucent(TEXTURE));
        for (int i = 0; i < placements.size(); i++) {
            drawBox(shapes, pose, placements.get(i), style, zSign);
            if (i == 0) drawTail(shapes, pose, placements.get(i), style, zSign);   // only under the newest one
        }
        int textColor = style.getTextColor();
        for (Placement p : placements) {
            drawText(font, buffers, pose, p, textColor);
        }

        poseStack.popPose();
    }

    /** Newest bubble first, its bottom edge at y = 0; each older one stacks above the previous. */
    private static List<Placement> layout(List<Bubble> oldestFirst, Font font, int padding, float spacing) {
        List<Placement> out = new ArrayList<>(oldestFirst.size());
        float bottom = 0.0F;
        for (int i = oldestFirst.size() - 1; i >= 0; i--) {
            Bubble bubble = oldestFirst.get(i);
            bubble.measure(font, WRAP_WIDTH);

            float width = Math.max(bubble.textWidth(), MIN_TEXT_WIDTH) + 2 * padding;
            float height = Math.max(bubble.textHeight() + 2 * padding, 2 * CORNER);   // corners must fit
            float top = bottom - height;
            out.add(new Placement(bubble, -width / 2.0F, top, width, height));
            bottom = top - spacing;
        }
        return out;
    }

    // ── Drawing ───────────────────────────────────────────────────────────────

    private static void drawBox(VertexConsumer vc, Matrix4f pose, Placement p, BubbleStyle style, float zSign) {
        nineSlice(vc, pose, p, BOX_FILL_V, Z_BOX_FILL * zSign, style.getBgColor());
        nineSlice(vc, pose, p, BOX_OUTLINE_V, Z_BOX_OUTLINE * zSign, style.getBorderColor());
    }

    private static void drawTail(VertexConsumer vc, Matrix4f pose, Placement p, BubbleStyle style, float zSign) {
        float w = TAIL_W * TAIL_SCALE, h = TAIL_H * TAIL_SCALE;
        float x = -w / 2.0F;
        float y = p.top() + p.height() - TAIL_OVERLAP;
        quad(vc, pose, x, y, x + w, y + h, TAIL_U, TAIL_FILL_V, TAIL_U + TAIL_W, TAIL_FILL_V + TAIL_H,
                Z_TAIL_FILL * zSign, style.getBgColor());
        quad(vc, pose, x, y, x + w, y + h, TAIL_U, TAIL_OUTLINE_V, TAIL_U + TAIL_W, TAIL_OUTLINE_V + TAIL_H,
                Z_TAIL_OUTLINE * zSign, style.getBorderColor());
    }

    private static void drawText(Font font, MultiBufferSource buffers, Matrix4f pose, Placement p, int color) {
        Bubble bubble = p.bubble();
        float x = -bubble.textWidth() / 2.0F + TEXT_CENTER_FIX;
        float y = p.top() + (p.height() - bubble.textHeight()) / 2.0F;   // vertically centered in the box
        for (FormattedCharSequence line : bubble.lines()) {
            font.drawInBatch(line, x, y, color, false, pose, buffers, Font.DisplayMode.NORMAL, 0, LightTexture.FULL_BRIGHT);
            y += font.lineHeight;
        }
    }

    /**
     * Stretches the 48 x 32 box texture starting at (0, v) over the placement: the four corners keep
     * their size, the edges stretch along one axis and the middle stretches along both.
     */
    private static void nineSlice(VertexConsumer vc, Matrix4f pose, Placement p, int v, float z, Color color) {
        float[] xs = {p.left(), p.left() + CORNER, p.left() + p.width() - CORNER, p.left() + p.width()};
        float[] ys = {p.top(), p.top() + CORNER, p.top() + p.height() - CORNER, p.top() + p.height()};
        int[] us = {0, CORNER, BOX_W - CORNER, BOX_W};
        int[] vs = {v, v + CORNER, v + BOX_H - CORNER, v + BOX_H};

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                quad(vc, pose, xs[col], ys[row], xs[col + 1], ys[row + 1],
                        us[col], vs[row], us[col + 1], vs[row + 1], z, color);
            }
        }
    }

    /** One textured, tinted rectangle. u/v are in texture pixels. */
    private static void quad(VertexConsumer vc, Matrix4f pose, float x0, float y0, float x1, float y1,
                             float u0, float v0, float u1, float v1, float z, Color c) {
        IBubbleRenderHelper r = ClientServices.RENDER;
        float s = TEXTURE_SIZE;
        r.vertex(vc, pose, x0, y0, z, c.r(), c.g(), c.b(), 1.0F, u0 / s, v0 / s, OverlayTexture.NO_OVERLAY, LightTexture.FULL_BRIGHT, 0.0F, 0.0F, 1.0F);
        r.vertex(vc, pose, x0, y1, z, c.r(), c.g(), c.b(), 1.0F, u0 / s, v1 / s, OverlayTexture.NO_OVERLAY, LightTexture.FULL_BRIGHT, 0.0F, 0.0F, 1.0F);
        r.vertex(vc, pose, x1, y1, z, c.r(), c.g(), c.b(), 1.0F, u1 / s, v1 / s, OverlayTexture.NO_OVERLAY, LightTexture.FULL_BRIGHT, 0.0F, 0.0F, 1.0F);
        r.vertex(vc, pose, x1, y0, z, c.r(), c.g(), c.b(), 1.0F, u1 / s, v0 / s, OverlayTexture.NO_OVERLAY, LightTexture.FULL_BRIGHT, 0.0F, 0.0F, 1.0F);
    }
}

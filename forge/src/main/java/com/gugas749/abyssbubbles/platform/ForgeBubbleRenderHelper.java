package com.gugas749.abyssbubbles.platform;

import com.gugas749.abyssbubbles.platform.services.IBubbleRenderHelper;
import com.mojang.blaze3d.vertex.VertexConsumer;
import org.joml.Matrix4f;

public class ForgeBubbleRenderHelper implements IBubbleRenderHelper {
    @Override
    public void vertex(VertexConsumer vc, Matrix4f pose, float x, float y, float z,
                       float r, float g, float b, float a, float u, float v,
                       int overlay, int light, float nx, float ny, float nz) {
        // 1.20.1: calls must follow the NEW_ENTITY format order and every vertex must end with endVertex()
        vc.vertex(pose, x, y, z)
                .color(r, g, b, a)
                .uv(u, v)
                .overlayCoords(overlay)
                .uv2(light)
                .normal(nx, ny, nz)
                .endVertex();
    }

    @Override
    public boolean legacyBillboard() {
        // With the 1.21 values the bubble is seen from behind here and its text is culled
        return true;
    }
}

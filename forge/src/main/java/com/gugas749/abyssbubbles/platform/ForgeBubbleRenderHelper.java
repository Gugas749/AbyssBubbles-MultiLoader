package com.gugas749.abyssbubbles.platform;

import com.gugas749.abyssbubbles.platform.services.IBubbleRenderHelper;
import com.mojang.blaze3d.vertex.VertexConsumer;
import org.joml.Matrix4f;

/** CLIENT ONLY. 1.20.1 vertex building. */
public class ForgeBubbleRenderHelper implements IBubbleRenderHelper {

    /*
     * 1.20.1 VertexConsumer: every vertex MUST end with endVertex(), and the calls must follow the
     * render type's vertex format order. entityTranslucent uses NEW_ENTITY:
     *   position → color → uv (texture) → overlayCoords → uv2 (light) → normal
     */
    @Override
    public void vertex(VertexConsumer vc, Matrix4f pose, float x, float y, float z,
                       float r, float g, float b, float a, float u, float v,
                       int overlay, int light, float nx, float ny, float nz) {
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
        return true;
    }
}

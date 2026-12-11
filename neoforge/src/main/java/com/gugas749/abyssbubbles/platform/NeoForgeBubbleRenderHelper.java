package com.gugas749.abyssbubbles.platform;

import com.gugas749.abyssbubbles.platform.services.IBubbleRenderHelper;
import com.mojang.blaze3d.vertex.VertexConsumer;
import org.joml.Matrix4f;

public class NeoForgeBubbleRenderHelper implements IBubbleRenderHelper {
    @Override
    public void vertex(VertexConsumer vc, Matrix4f pose, float x, float y, float z,
                       float r, float g, float b, float a, float u, float v,
                       int overlay, int light, float nx, float ny, float nz) {
        // 1.21.1: the vertex finishes by itself, no endVertex()
        vc.addVertex(pose, x, y, z)
                .setColor(r, g, b, a)
                .setUv(u, v)
                .setOverlay(overlay)
                .setLight(light)
                .setNormal(nx, ny, nz);
    }

    @Override
    public boolean legacyBillboard() {
        return false;
    }
}

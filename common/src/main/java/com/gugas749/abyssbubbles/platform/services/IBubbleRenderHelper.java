package com.gugas749.abyssbubbles.platform.services;

import com.mojang.blaze3d.vertex.VertexConsumer;
import org.joml.Matrix4f;

public interface IBubbleRenderHelper {
    /** One NEW_ENTITY vertex (position, color, uv, overlay, light, normal), position transformed by pose */
    void vertex(VertexConsumer vc, Matrix4f pose, float x, float y, float z,
                float r, float g, float b, float a, float u, float v,
                int overlay, int light, float nx, float ny, float nz);

    /** True on 1.20.1, where the camera orientation is turned 180 degrees: mirror on X and stack layers with positive Z */
    boolean legacyBillboard();
}

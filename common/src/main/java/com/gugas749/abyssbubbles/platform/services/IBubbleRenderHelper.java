package com.gugas749.abyssbubbles.platform.services;

import com.mojang.blaze3d.vertex.VertexConsumer;
import org.joml.Matrix4f;

/**
 * CLIENT ONLY. Rendering calls that changed between 1.20.1 and 1.21.1.
 * Get it from ClientServices.RENDER, never from the server.
 */
public interface IBubbleRenderHelper {

    /**
     * One NEW_ENTITY vertex (position, color, uv, overlay, light, normal), position transformed by {@code pose}.
     *   1.21.1: addVertex(...).setColor(...).setUv(...).setOverlay(...).setLight(...).setNormal(...)
     *   1.20.1: vertex(...).color(...).uv(...).overlayCoords(...).uv2(...).normal(...).endVertex()
     */
    void vertex(VertexConsumer vc, Matrix4f pose, float x, float y, float z,
                float r, float g, float b, float a, float u, float v,
                int overlay, int light, float nx, float ny, float nz);

    /**
     * True on 1.20.1. The camera orientation used to face the bubble at the camera is turned 180°
     * there compared to 1.20.5+, so the bubble must be mirrored on X (same as vanilla's nametag
     * renderer) and its layers stacked with positive Z. With the 1.21 values on 1.20.1 everything is
     * seen from behind: the bubble still shows (entityTranslucent draws both sides) but the text is
     * culled and invisible.
     */
    boolean legacyBillboard();
}

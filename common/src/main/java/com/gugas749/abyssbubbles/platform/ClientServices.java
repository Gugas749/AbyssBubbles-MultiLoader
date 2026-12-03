package com.gugas749.abyssbubbles.platform;

import com.gugas749.abyssbubbles.platform.services.IBubbleRenderHelper;

/** CLIENT ONLY. Client services, in their own class so a dedicated server never loads them. */
public final class ClientServices {

    /** Rendering calls that changed between 1.20.1 and 1.21.1. */
    public static final IBubbleRenderHelper RENDER = Services.load(IBubbleRenderHelper.class);

    private ClientServices() {}
}

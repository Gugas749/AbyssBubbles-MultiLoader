package com.gugas749.abyssbubbles.platform;

import com.gugas749.abyssbubbles.platform.services.IBubbleRenderHelper;

public final class ClientServices {
    /** CLIENT ONLY, kept out of Services so a dedicated server never loads it */
    public static final IBubbleRenderHelper RENDER = Services.load(IBubbleRenderHelper.class);



    private ClientServices() {
    }
}

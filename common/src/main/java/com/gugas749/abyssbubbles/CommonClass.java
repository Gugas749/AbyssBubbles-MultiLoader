package com.gugas749.abyssbubbles;

import com.gugas749.abyssbubbles.network.ModNetwork;
import com.gugas749.abyssbubbles.platform.Services;

public class CommonClass {
    /** Shared start-up, called from each loader's @Mod constructor */
    public static void init() {
        Constants.LOG.info("[AbyssBubbles] Starting on {} ({})",
                Services.PLATFORM.getPlatformName(), Services.PLATFORM.getEnvironmentName());

        // AbyssCore: the channel must be created while the mod is being constructed
        ModNetwork.init();
    }
}

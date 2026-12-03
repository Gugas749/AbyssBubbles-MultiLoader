package com.gugas749.abyssbubbles;

import com.gugas749.abyssbubbles.network.ModNetwork;
import com.gugas749.abyssbubbles.platform.Services;

/**
 * Shared start-up, called from each loader's @Mod constructor.
 *
 * Common code can only use vanilla Minecraft and AbyssCore's common API. Everything that needs a
 * loader (events, config specs, data attachments, vertex building) goes through the services in
 * {@link Services} / {@link com.gugas749.abyssbubbles.platform.ClientServices}, or is called
 * from the loader's event listeners.
 */
public class CommonClass {

    public static void init() {
        Constants.LOG.info("[AbyssBubbles] Starting on {} ({})",
                Services.PLATFORM.getPlatformName(), Services.PLATFORM.getEnvironmentName());

        // AbyssCore: the channel must be created while the mod is being constructed
        ModNetwork.init();
    }
}

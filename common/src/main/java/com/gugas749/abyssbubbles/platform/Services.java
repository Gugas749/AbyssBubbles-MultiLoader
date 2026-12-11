package com.gugas749.abyssbubbles.platform;

import com.gugas749.abyssbubbles.Constants;
import com.gugas749.abyssbubbles.platform.services.IConfigHelper;
import com.gugas749.abyssbubbles.platform.services.IPlatformHelper;
import com.gugas749.abyssbubbles.platform.services.IPlayerDataHelper;

import java.util.ServiceLoader;

public class Services {
    public static final IPlatformHelper PLATFORM = load(IPlatformHelper.class);

    /** NeoForge ModConfigSpec / Forge ForgeConfigSpec */
    public static final IConfigHelper CONFIG = load(IConfigHelper.class);

    /** Data attachment on NeoForge, persistent NBT on Forge */
    public static final IPlayerDataHelper PLAYER_DATA = load(IPlayerDataHelper.class);



    /** Finds the loader's implementation, listed in META-INF/services/(interface name) */
    public static <T> T load(Class<T> clazz) {
        final T loadedService = ServiceLoader.load(clazz)
                .findFirst()
                .orElseThrow(() -> new NullPointerException("Failed to load service for " + clazz.getName()));
        Constants.LOG.debug("Loaded {} for service {}", loadedService, clazz);
        return loadedService;
    }
}

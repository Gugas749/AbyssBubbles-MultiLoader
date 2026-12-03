package com.gugas749.abyssbubbles.platform;

import com.gugas749.abyssbubbles.Constants;
import com.gugas749.abyssbubbles.platform.services.IConfigHelper;
import com.gugas749.abyssbubbles.platform.services.IPlatformHelper;
import com.gugas749.abyssbubbles.platform.services.IPlayerDataHelper;

import java.util.ServiceLoader;

/**
 * Loader-specific implementations, found with Java's ServiceLoader: each loader lists its
 * classes in src/main/resources/META-INF/services/(interface name).
 *
 * Client-only services are in {@link ClientServices}, so a dedicated server never loads them.
 */
public class Services {

    /** Which loader we're on, is a mod loaded, dev environment... */
    public static final IPlatformHelper PLATFORM = load(IPlatformHelper.class);

    /** The server config values (NeoForge ModConfigSpec / Forge ForgeConfigSpec). */
    public static final IConfigHelper CONFIG = load(IConfigHelper.class);

    /** Where each player's bubble config is saved: data attachment (NeoForge) / persistent NBT (Forge). */
    public static final IPlayerDataHelper PLAYER_DATA = load(IPlayerDataHelper.class);

    public static <T> T load(Class<T> clazz) {
        final T loadedService = ServiceLoader.load(clazz).findFirst().orElseThrow(() -> new NullPointerException("Failed to load service for " + clazz.getName()));
        Constants.LOG.debug("Loaded {} for service {}", loadedService, clazz);
        return loadedService;
    }
}

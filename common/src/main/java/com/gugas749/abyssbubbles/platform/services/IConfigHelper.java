package com.gugas749.abyssbubbles.platform.services;

/**
 * The server config values. Each loader builds the same spec with its own config API
 * (NeoForge ModConfigSpec / Forge ForgeConfigSpec). Read them through AbyssBubblesConfig.
 */
public interface IConfigHelper {

    boolean onlyOps();

    int maxBubbles();

    boolean hideNametag();

    int bubblePadding();

    double bubbleSpacing();

    double bubbleOffset();

    int bubbleLifetime();
}

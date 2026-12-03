package com.gugas749.abyssbubbles;

import com.gugas749.abyssbubbles.platform.Services;

/**
 * The SERVER config values (file: serverconfig/abyssbubbles-server.toml).
 *
 * The config spec itself is loader code (NeoForge ModConfigSpec / Forge ForgeConfigSpec), see
 * NeoForgeConfigHelper and ForgeConfigHelper. Both loaders sync SERVER configs to the clients on
 * join, which is why the client can read the lifetime / padding / max bubbles here too.
 */
public final class AbyssBubblesConfig {

    private AbyssBubblesConfig() {}

    /** If true, only OPs can change their visual settings. */
    public static boolean onlyOps()          { return Services.CONFIG.onlyOps(); }

    /** Max number of bubbles above the player's head. */
    public static int maxBubbles()           { return Services.CONFIG.maxBubbles(); }

    /** Default for "hide the nametag while bubbles are shown" (players can change it). */
    public static boolean hideNametag()      { return Services.CONFIG.hideNametag(); }

    /** The bubble's inner space. */
    public static int bubblePadding()        { return Services.CONFIG.bubblePadding(); }

    /** Default spacing between bubbles (players can change it). */
    public static double bubbleSpacing()     { return Services.CONFIG.bubbleSpacing(); }

    /** Default offset between the bubbles and the player's head (players can change it). */
    public static double bubbleOffset()      { return Services.CONFIG.bubbleOffset(); }

    /** How long a single bubble lasts, in ticks. */
    public static int bubbleLifetime()       { return Services.CONFIG.bubbleLifetime(); }
}

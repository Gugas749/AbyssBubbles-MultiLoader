package com.gugas749.abyssbubbles;

import com.gugas749.abyssbubbles.platform.Services;

// Both loaders sync SERVER configs to the clients on join, so the client can read these too
public final class AbyssBubblesConfig {
    private AbyssBubblesConfig() {
    }

    /** If true, only OPs can save a bubble style */
    public static boolean onlyOps() {
        return Services.CONFIG.onlyOps();
    }

    /** Max bubbles shown above one player at once */
    public static int maxBubbles() {
        return Services.CONFIG.maxBubbles();
    }

    /** Default for hiding the nametag while bubbles are shown, players can change it */
    public static boolean hideNametag() {
        return Services.CONFIG.hideNametag();
    }

    /** Inner space of a bubble, in GUI pixels */
    public static int bubblePadding() {
        return Services.CONFIG.bubblePadding();
    }

    /** Default gap between bubbles in GUI pixels, players can change it */
    public static double bubbleSpacing() {
        return Services.CONFIG.bubbleSpacing();
    }

    /** Default height above the head in tenths of a block, players can change it */
    public static double bubbleOffset() {
        return Services.CONFIG.bubbleOffset();
    }

    /** How long one bubble lasts, in ticks */
    public static int bubbleLifetime() {
        return Services.CONFIG.bubbleLifetime();
    }
}

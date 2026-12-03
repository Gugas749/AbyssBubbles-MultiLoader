package com.gugas749.abyssbubbles.client;

import com.gugas749.abyssbubbles.data.BubbleConfigAttachment;
import com.gugas749.abyssbubbles.data.BubblesAttachment;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * CLIENT side: what this client knows about every player's bubbles and bubble config.
 *
 * Keyed by player UUID instead of being stored ON the player entity. Advantage: a packet
 * for a player whose entity isn't loaded yet is not lost — it's waiting here when the entity appears.
 */
public final class ClientBubbleData {

    private static final Map<UUID, BubblesAttachment> BUBBLES = new HashMap<>();
    private static final Map<UUID, BubbleConfigAttachment> CONFIGS = new HashMap<>();

    private ClientBubbleData() {}

    public static BubblesAttachment bubbles(UUID player) {
        return BUBBLES.computeIfAbsent(player, id -> new BubblesAttachment());
    }

    public static BubbleConfigAttachment config(UUID player) {
        // No sync received yet → server defaults (server config is synced to the client on join)
        return CONFIGS.computeIfAbsent(player, id -> BubbleConfigAttachment.createDefault());
    }

    public static void setConfig(UUID player, BubbleConfigAttachment config) {
        CONFIGS.put(player, config);
    }

    /** Leaving a world/server: forget everything so nothing leaks into the next one. Called by the loader's logout event. */
    public static void clear() {
        BUBBLES.clear();
        CONFIGS.clear();
    }
}

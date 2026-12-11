package com.gugas749.abyssbubbles.client;

import com.gugas749.abyssbubbles.data.BubbleStyle;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class ClientBubbleData {
    // Keyed by player UUID instead of stored on the entity, so a packet for a player whose entity
    // isn't loaded yet is not lost
    private static final Map<UUID, BubbleStack> BUBBLES = new HashMap<>();
    private static final Map<UUID, BubbleStyle> CONFIGS = new HashMap<>();



    private ClientBubbleData() {
    }

    public static BubbleStack bubbles(UUID player) {
        return BUBBLES.computeIfAbsent(player, id -> new BubbleStack());
    }

    /** Server defaults until a sync arrives (the server config is synced to the client on join) */
    public static BubbleStyle config(UUID player) {
        return CONFIGS.computeIfAbsent(player, id -> BubbleStyle.createDefault());
    }

    public static void setConfig(UUID player, BubbleStyle config) {
        CONFIGS.put(player, config);
    }

    /** Called on logout, so nothing leaks into the next world or server */
    public static void clear() {
        BUBBLES.clear();
        CONFIGS.clear();
    }
}

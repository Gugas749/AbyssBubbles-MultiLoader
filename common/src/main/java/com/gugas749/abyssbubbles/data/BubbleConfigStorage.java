package com.gugas749.abyssbubbles.data;

import com.gugas749.abyssbubbles.network.BubbleConfigSyncPacket;
import com.gugas749.abyssbubbles.network.ModNetwork;
import com.gugas749.abyssbubbles.platform.Services;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

/**
 * SERVER side: stores each player's bubble config and keeps clients in sync.
 *
 *   1. saves the config with the player, keeps it after death → Services.PLAYER_DATA (loader code)
 *   2. syncs it to the player AND to everyone who can see them → BubbleConfigSyncPacket, sent on
 *      change (set), when someone starts seeing the player (onStartTracking) and on login (onLogin)
 *
 * The client keeps what it receives in ClientBubbleData.
 */
public final class BubbleConfigStorage {

    private BubbleConfigStorage() {}

    // ── Read / write ──────────────────────────────────────────────────────────

    public static BubbleConfigAttachment get(ServerPlayer player) {
        return Services.PLAYER_DATA.getBubbleConfig(player);
    }

    /** Saves the config and pushes it to the player + everyone tracking them. */
    public static void set(ServerPlayer player, BubbleConfigAttachment config) {
        Services.PLAYER_DATA.setBubbleConfig(player, config);
        syncToTrackingAndSelf(player);
    }

    // ── Syncing ───────────────────────────────────────────────────────────────

    /** Everyone who can currently see this player (and the player) gets their config. */
    public static void syncToTrackingAndSelf(ServerPlayer player) {
        ModNetwork.CHANNEL.sendToTrackingAndSelf(player, new BubbleConfigSyncPacket(player.getUUID(), get(player)));
    }

    // ── Events (called from the loader listeners) ─────────────────────────────

    /**
     * `receiver` starts seeing `target` (comes into range, joins, respawns nearby...).
     * This is the moment the receiver's client needs the target's colors.
     */
    public static void onStartTracking(Entity receiver, Entity target) {
        if (!(target instanceof ServerPlayer targetPlayer)) return;
        if (!(receiver instanceof ServerPlayer receiverPlayer)) return;

        ModNetwork.CHANNEL.sendToPlayer(receiverPlayer, new BubbleConfigSyncPacket(targetPlayer.getUUID(), get(targetPlayer)));
    }

    /** A player never "tracks" themselves, so send their own config on login. */
    public static void onLogin(Entity entity) {
        if (!(entity instanceof ServerPlayer player)) return;
        ModNetwork.CHANNEL.sendToPlayer(player, new BubbleConfigSyncPacket(player.getUUID(), get(player)));
    }
}

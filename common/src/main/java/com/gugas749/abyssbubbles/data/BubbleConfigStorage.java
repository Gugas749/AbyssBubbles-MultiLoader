package com.gugas749.abyssbubbles.data;

import com.gugas749.abyssbubbles.network.BubbleConfigSyncPacket;
import com.gugas749.abyssbubbles.network.ModNetwork;
import com.gugas749.abyssbubbles.platform.Services;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

public final class BubbleConfigStorage {
    private BubbleConfigStorage() {
    }

    public static BubbleStyle get(ServerPlayer player) {
        return Services.PLAYER_DATA.getBubbleConfig(player);
    }

    /** Saves the config and sends it to the player and everyone tracking them */
    public static void set(ServerPlayer player, BubbleStyle config) {
        Services.PLAYER_DATA.setBubbleConfig(player, config);
        syncToTrackingAndSelf(player);
    }

    public static void syncToTrackingAndSelf(ServerPlayer player) {
        ModNetwork.CHANNEL.sendToTrackingAndSelf(player, new BubbleConfigSyncPacket(player.getUUID(), get(player)));
    }

    /** receiver starts seeing target (comes into range, joins, respawns nearby), so its client needs the target's style */
    public static void onStartTracking(Entity receiver, Entity target) {
        if (!(target instanceof ServerPlayer targetPlayer)) {
            return;
        }
        if (!(receiver instanceof ServerPlayer receiverPlayer)) {
            return;
        }

        BubbleConfigSyncPacket packet = new BubbleConfigSyncPacket(targetPlayer.getUUID(), get(targetPlayer));
        ModNetwork.CHANNEL.sendToPlayer(receiverPlayer, packet);
    }

    /** A player never tracks themselves, so their own config is sent on login */
    public static void onLogin(Entity entity) {
        if (!(entity instanceof ServerPlayer player)) {
            return;
        }

        ModNetwork.CHANNEL.sendToPlayer(player, new BubbleConfigSyncPacket(player.getUUID(), get(player)));
    }
}

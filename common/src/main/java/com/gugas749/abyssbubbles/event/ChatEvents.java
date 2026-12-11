package com.gugas749.abyssbubbles.event;

import com.gugas749.abyssbubbles.commands.BubblePermissionManager;
import com.gugas749.abyssbubbles.network.BubblePacket;
import com.gugas749.abyssbubbles.network.ModNetwork;
import net.minecraft.server.level.ServerPlayer;

public class ChatEvents {
    /** SERVER: shows a chat message as a bubble to the sender and everyone who can see them */
    public static void onMessage(ServerPlayer player, String rawText) {
        if (!BubblePermissionManager.get(player.server).hasUsage(player.getUUID())) {
            return;
        }

        long curTime = player.level().getGameTime();
        ModNetwork.CHANNEL.sendToTrackingAndSelf(player, new BubblePacket(player.getUUID(), rawText, curTime));
    }
}

package com.gugas749.abyssbubbles.event;

import com.gugas749.abyssbubbles.commands.BubblePermissionManager;
import com.gugas749.abyssbubbles.network.BubblePacket;
import com.gugas749.abyssbubbles.network.ModNetwork;
import net.minecraft.server.level.ServerPlayer;

/**
 * SERVER: a player sent a chat message → show it as a bubble to them and everyone who can see them.
 * Called by the loader's ServerChatEvent (priority LOW, receiveCanceled = true).
 */
public class ChatEvents {

    public static void onMessage(ServerPlayer player, String rawText) {
        if (!BubblePermissionManager.get(player.server).hasUsage(player.getUUID())) return;

        long curTime = player.level().getGameTime();
        ModNetwork.CHANNEL.sendToTrackingAndSelf(player, new BubblePacket(player.getUUID(), rawText, curTime));
    }
}

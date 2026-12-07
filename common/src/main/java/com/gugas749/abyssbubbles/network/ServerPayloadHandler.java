package com.gugas749.abyssbubbles.network;

import com.gugas749.abyssbubbles.AbyssBubblesConfig;
import com.gugas749.abyssbubbles.commands.BubblePermissionManager;
import com.gugas749.abyssbubbles.data.BubbleConfigAttachment;
import com.gugas749.abyssbubbles.data.BubbleConfigStorage;
import com.gugas749.abysscore.api.network.AbyssPacketContext;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import static com.gugas749.abyssbubbles.data.BubbleConfigAttachment.*;

public class ServerPayloadHandler {

    /**
     * The player pressed Save in the settings screen. Never trust the packet: a modified client can
     * send it without opening the screen, so the permission is checked again and every value is clamped.
     */
    public static void handleUpdateBubbleConfig(BubbleConfigUpdatePacket packet, AbyssPacketContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) return;

            if (!BubblePermissionManager.get(player.server).hasConfig(player.getUUID())) {
                player.sendSystemMessage(Component.translatable("abyssbubbles.command.no_config_permission"));
                return;
            }
            if (AbyssBubblesConfig.onlyOps() && !player.hasPermissions(2)) {
                player.sendSystemMessage(Component.translatable("abyssbubbles.command.only_ops"));
                return;
            }

            BubbleConfigAttachment data = BubbleConfigStorage.get(player);
            data.setBgColor(packet.bgColor().clamped());
            data.setBorderColor(packet.borderColor().clamped());
            data.setTextColor(packet.textColor() & 0xFFFFFF);
            data.setOffset(clamp(packet.offset(), OFFSET_MIN, OFFSET_MAX));
            data.setSpacing(clamp(packet.spacing(), SPACING_MIN, SPACING_MAX));
            data.setHideNametag(packet.hideNametag());
            // Saves + sends to this player and everyone who can see them
            BubbleConfigStorage.set(player, data);
        });
    }
}

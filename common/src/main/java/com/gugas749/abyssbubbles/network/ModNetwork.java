package com.gugas749.abyssbubbles.network;

import com.gugas749.abyssbubbles.Constants;
import com.gugas749.abysscore.api.network.AbyssChannel;
import com.gugas749.abysscore.api.network.AbyssNetworking;
import com.gugas749.abysscore.api.network.AbyssPacketRegistrar;

/**
 * The mod's packets, through AbyssCore's loader-neutral networking (same code on NeoForge and Forge).
 * ORDER MATTERS on Forge: always add new packets at the END.
 */
public class ModNetwork {

    public static final AbyssChannel CHANNEL =
            AbyssNetworking.createChannel(Constants.MOD_ID, "1", ModNetwork::register);

    public static void init() {}

    private static void register(AbyssPacketRegistrar r) {
        // ── S2C ── (client handlers wrapped in a Supplier: only resolved on the CLIENT)
        r.s2c("bubble", BubblePacket.class, BubblePacket.CODEC,
                () -> ClientPayloadHandler::handleNewBubble);

        r.s2c("bubble_screen",
                OpenBubbleScreenPacket.class, OpenBubbleScreenPacket.CODEC,
                () -> ClientPayloadHandler::handleOpenScreen);

        r.s2c("bubble_config_sync",
                BubbleConfigSyncPacket.class, BubbleConfigSyncPacket.CODEC,
                () -> ClientPayloadHandler::handleConfigSync);

        // ── C2S ──
        r.c2s("bubble_config_update",
                BubbleConfigUpdatePacket.class, BubbleConfigUpdatePacket.CODEC,
                ServerPayloadHandler::handleUpdateBubbleConfig);
    }
}

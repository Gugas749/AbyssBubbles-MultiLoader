package com.gugas749.abyssbubbles.platform.services;

import com.gugas749.abyssbubbles.data.BubbleConfigAttachment;
import net.minecraft.server.level.ServerPlayer;

/**
 * SERVER side: saves each player's bubble config with the player, and keeps it after death.
 *   NeoForge 1.21.1 -> a data attachment (abyssbubbles:bubble_config, copyOnDeath)
 *   Forge 1.20.1    -> the player's persistent NBT (key "abyssbubbles_config", copied on clone)
 * Both keep the exact storage of the old single-loader versions, so existing worlds keep their settings.
 *
 * Use BubbleConfigStorage, which also syncs the config to the clients.
 */
public interface IPlayerDataHelper {

    /** The saved config, or the defaults from the server config if the player has none yet. */
    BubbleConfigAttachment getBubbleConfig(ServerPlayer player);

    /** Saves the config. Does NOT sync it. */
    void setBubbleConfig(ServerPlayer player, BubbleConfigAttachment config);
}

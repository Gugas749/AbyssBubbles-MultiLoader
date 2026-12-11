package com.gugas749.abyssbubbles.platform.services;

import com.gugas749.abyssbubbles.data.BubbleStyle;
import net.minecraft.server.level.ServerPlayer;

public interface IPlayerDataHelper {
    /** The saved config, or the server config defaults if the player has none yet */
    BubbleStyle getBubbleConfig(ServerPlayer player);

    /** Saves the config without syncing it, BubbleConfigStorage.set also syncs */
    void setBubbleConfig(ServerPlayer player, BubbleStyle config);
}

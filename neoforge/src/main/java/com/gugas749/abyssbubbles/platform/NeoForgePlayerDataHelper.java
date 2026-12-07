package com.gugas749.abyssbubbles.platform;

import com.gugas749.abyssbubbles.data.BubbleStyle;
import com.gugas749.abyssbubbles.data.ModAttachments;
import com.gugas749.abyssbubbles.platform.services.IPlayerDataHelper;
import net.minecraft.server.level.ServerPlayer;

/** NeoForge: the config is a data attachment on the player (saved with them, copied on death). */
public class NeoForgePlayerDataHelper implements IPlayerDataHelper {

    @Override
    public BubbleStyle getBubbleConfig(ServerPlayer player) {
        return player.getData(ModAttachments.BUBBLE_CONFIG.get());
    }

    @Override
    public void setBubbleConfig(ServerPlayer player, BubbleStyle config) {
        player.setData(ModAttachments.BUBBLE_CONFIG.get(), config);
    }
}

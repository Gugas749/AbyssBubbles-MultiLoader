package com.gugas749.abyssbubbles.platform;

import com.gugas749.abyssbubbles.data.BubbleConfigAttachment;
import com.gugas749.abyssbubbles.data.ModAttachments;
import com.gugas749.abyssbubbles.platform.services.IPlayerDataHelper;
import net.minecraft.server.level.ServerPlayer;

/** NeoForge: the config is a data attachment on the player (saved with them, copied on death). */
public class NeoForgePlayerDataHelper implements IPlayerDataHelper {

    @Override
    public BubbleConfigAttachment getBubbleConfig(ServerPlayer player) {
        return player.getData(ModAttachments.BUBBLE_CONFIG.get());
    }

    @Override
    public void setBubbleConfig(ServerPlayer player, BubbleConfigAttachment config) {
        player.setData(ModAttachments.BUBBLE_CONFIG.get(), config);
    }
}

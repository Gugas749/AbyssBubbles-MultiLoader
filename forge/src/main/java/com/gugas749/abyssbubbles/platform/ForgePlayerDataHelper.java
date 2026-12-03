package com.gugas749.abyssbubbles.platform;

import com.gugas749.abyssbubbles.Constants;
import com.gugas749.abyssbubbles.data.BubbleConfigAttachment;
import com.gugas749.abyssbubbles.platform.services.IPlayerDataHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

/**
 * Forge 1.20.1 has no data attachments: the config is saved in the player's persistent NBT,
 * under the same key as the old Forge-only version (so existing worlds keep their settings).
 * Not kept on death by itself — ForgeEventListeners.onClone calls {@link #copy}.
 */
public class ForgePlayerDataHelper implements IPlayerDataHelper {

    private static final String KEY = "abyssbubbles_config";

    @Override
    public BubbleConfigAttachment getBubbleConfig(ServerPlayer player) {
        CompoundTag persistent = player.getPersistentData();
        if (!persistent.contains(KEY)) return BubbleConfigAttachment.createDefault();

        return BubbleConfigAttachment.CODEC.parse(NbtOps.INSTANCE, persistent.get(KEY))
                .resultOrPartial(err -> Constants.LOG.error("[AbyssBubbles] Bad bubble config for {}: {}", player.getScoreboardName(), err))
                .orElseGet(BubbleConfigAttachment::createDefault);
    }

    @Override
    public void setBubbleConfig(ServerPlayer player, BubbleConfigAttachment config) {
        BubbleConfigAttachment.CODEC.encodeStart(NbtOps.INSTANCE, config)
                .resultOrPartial(err -> Constants.LOG.error("[AbyssBubbles] Failed to encode bubble config: {}", err))
                .ifPresent(encoded -> player.getPersistentData().put(KEY, encoded));
    }

    /** Respawn / End return create a NEW player object — copy the saved config across. */
    public static void copy(Player original, Player clone) {
        CompoundTag oldData = original.getPersistentData();
        if (oldData.contains(KEY)) {
            clone.getPersistentData().put(KEY, oldData.get(KEY).copy());
        }
    }
}

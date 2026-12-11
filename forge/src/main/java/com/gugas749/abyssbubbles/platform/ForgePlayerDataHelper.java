package com.gugas749.abyssbubbles.platform;

import com.gugas749.abyssbubbles.Constants;
import com.gugas749.abyssbubbles.data.BubbleStyle;
import com.gugas749.abyssbubbles.platform.services.IPlayerDataHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public class ForgePlayerDataHelper implements IPlayerDataHelper {
    /** Persistent NBT key, same as the old Forge-only version so existing worlds keep their settings */
    private static final String KEY = "abyssbubbles_config";



    @Override
    public BubbleStyle getBubbleConfig(ServerPlayer player) {
        CompoundTag persistent = player.getPersistentData();
        if (!persistent.contains(KEY)) {
            return BubbleStyle.createDefault();
        }

        return BubbleStyle.CODEC.parse(NbtOps.INSTANCE, persistent.get(KEY))
                .resultOrPartial(err -> Constants.LOG.error("[AbyssBubbles] Bad bubble config for {}: {}",
                        player.getScoreboardName(), err))
                .orElseGet(BubbleStyle::createDefault);
    }

    @Override
    public void setBubbleConfig(ServerPlayer player, BubbleStyle config) {
        BubbleStyle.CODEC.encodeStart(NbtOps.INSTANCE, config)
                .resultOrPartial(err -> Constants.LOG.error("[AbyssBubbles] Failed to encode bubble config: {}", err))
                .ifPresent(encoded -> player.getPersistentData().put(KEY, encoded));
    }

    /** Persistent NBT is not kept on respawn or End return, so ForgeEventListeners.onClone copies it across */
    public static void copy(Player original, Player clone) {
        CompoundTag oldData = original.getPersistentData();
        if (oldData.contains(KEY)) {
            clone.getPersistentData().put(KEY, oldData.get(KEY).copy());
        }
    }
}

package com.gugas749.abyssbubbles.client;

import com.gugas749.abyssbubbles.AbyssBubblesConfig;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public final class NametagVisibility {
    private NametagVisibility() {
    }

    /** True for a player with hide nametag on who is showing at least one bubble */
    public static boolean shouldHide(Entity entity) {
        if (!(entity instanceof Player player)) {
            return false;
        }
        if (!ClientBubbleData.config(player.getUUID()).isHideNametag()) {
            return false;
        }

        return ClientBubbleData.bubbles(player.getUUID())
                .hasActive(player.level().getGameTime(), AbyssBubblesConfig.bubbleLifetime());
    }
}

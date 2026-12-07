package com.gugas749.abyssbubbles.client;

import com.gugas749.abyssbubbles.AbyssBubblesConfig;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

/**
 * CLIENT: should this entity's nametag be hidden right now?
 * Yes for a player who turned on "hide nametag while talking" and is showing at least one bubble.
 *
 * The loader's RenderNameTagEvent asks this and then cancels the nametag:
 *   NeoForge 1.21.1 -> setCanRender(TriState.FALSE)
 *   Forge 1.20.1    -> setResult(Event.Result.DENY)
 */
public final class NametagVisibility {

    private NametagVisibility() {}

    public static boolean shouldHide(Entity entity) {
        if (!(entity instanceof Player player)) return false;
        if (!ClientBubbleData.config(player.getUUID()).isHideNametag()) return false;

        return ClientBubbleData.bubbles(player.getUUID())
                .hasActive(player.level().getGameTime(), AbyssBubblesConfig.bubbleLifetime());
    }
}

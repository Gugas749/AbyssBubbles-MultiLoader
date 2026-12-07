package com.gugas749.abyssbubbles.client;

import com.gugas749.abyssbubbles.AbyssBubblesConfig;
import com.gugas749.abyssbubbles.data.Bubble;
import com.gugas749.abyssbubbles.data.BubbleConfigAttachment;
import java.util.List;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

/**
 * CLIENT: hides a player's nametag while they have a bubble (if their config says so).
 * Called by the loader's RenderNameTagEvent, which then cancels the nametag:
 *   NeoForge 1.21.1 -> setCanRender(TriState.FALSE)
 *   Forge 1.20.1    -> setResult(Event.Result.DENY)
 */
public class NametagRenderer {

    public static boolean shouldHideNametag(Entity entity) {
        if (entity instanceof Player player) {
            BubbleConfigAttachment config = ClientBubbleData.config(player.getUUID());
            boolean hideNametag = config.isHideNametag();
            if (hideNametag) {
                List<Bubble> bubbles = ClientBubbleData.bubbles(player.getUUID()).bubbles();
                if (bubbles.size() > 0) {
                    int LIFETIME = AbyssBubblesConfig.bubbleLifetime();
                    long gameTime = player.level().getGameTime();

                    for (Bubble bubble : bubbles) {
                        long age = gameTime - bubble.startTime();
                        if (age < LIFETIME) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}

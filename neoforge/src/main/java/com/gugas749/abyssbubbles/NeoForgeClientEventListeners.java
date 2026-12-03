package com.gugas749.abyssbubbles;

import com.gugas749.abyssbubbles.client.BubbleRenderer;
import com.gugas749.abyssbubbles.client.ClientBubbleData;
import com.gugas749.abyssbubbles.client.NametagRenderer;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.RenderLivingEvent;
import net.neoforged.neoforge.client.event.RenderNameTagEvent;
import net.neoforged.neoforge.common.util.TriState;

/**
 * Client game events → the common code.
 * value = Dist.CLIENT: these are client classes, a dedicated server must never load this subscriber.
 */
@EventBusSubscriber(modid = Constants.MOD_ID, value = Dist.CLIENT)
public class NeoForgeClientEventListeners {

    @SubscribeEvent
    public static void onRenderLiving(RenderLivingEvent.Post<?, ?> event) {
        if (event.getEntity() instanceof Player player) {
            BubbleRenderer.render(player, event.getPoseStack(), event.getMultiBufferSource());
        }
    }

    @SubscribeEvent
    public static void onNametagRender(RenderNameTagEvent event) {
        if (NametagRenderer.shouldHideNametag(event.getEntity())) {
            event.setCanRender(TriState.FALSE);
        }
    }

    @SubscribeEvent
    public static void onLoggingOut(ClientPlayerNetworkEvent.LoggingOut event) {
        ClientBubbleData.clear();
    }
}

package com.gugas749.abyssbubbles;

import com.gugas749.abyssbubbles.client.BubbleRenderer;
import com.gugas749.abyssbubbles.client.ClientBubbleData;
import com.gugas749.abyssbubbles.client.NametagRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.RenderNameTagEvent;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Client game events → the common code.
 * value = Dist.CLIENT: these are client classes, a dedicated server must never load this subscriber.
 */
@Mod.EventBusSubscriber(modid = Constants.MOD_ID, value = Dist.CLIENT)
public class ForgeClientEventListeners {

    @SubscribeEvent
    public static void onRenderPlayer(RenderPlayerEvent.Post event) {
        BubbleRenderer.render(event.getEntity(), event.getPoseStack(), event.getMultiBufferSource());
    }

    @SubscribeEvent
    public static void onNametagRender(RenderNameTagEvent event) {
        if (NametagRenderer.shouldHideNametag(event.getEntity())) {
            event.setResult(Event.Result.DENY);  // Forge 1.20.1: DENY = never render the nametag
        }
    }

    @SubscribeEvent
    public static void onLoggingOut(ClientPlayerNetworkEvent.LoggingOut event) {
        ClientBubbleData.clear();
    }
}

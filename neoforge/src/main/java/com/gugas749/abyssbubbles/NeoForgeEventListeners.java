package com.gugas749.abyssbubbles;

import com.gugas749.abyssbubbles.commands.ABModCommands;
import com.gugas749.abyssbubbles.data.BubbleConfigStorage;
import com.gugas749.abyssbubbles.event.ChatEvents;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.ServerChatEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

// No clone handler: the attachment's copyOnDeath keeps the config on respawn
@EventBusSubscriber(modid = Constants.MOD_ID)
public class NeoForgeEventListeners {
    @SubscribeEvent(priority = EventPriority.LOW, receiveCanceled = true)
    public static void onServerChat(ServerChatEvent event) {
        ChatEvents.onMessage(event.getPlayer(), event.getRawText());
    }

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        new ABModCommands().registerAll(event.getDispatcher());
    }

    @SubscribeEvent
    public static void onStartTracking(PlayerEvent.StartTracking event) {
        BubbleConfigStorage.onStartTracking(event.getEntity(), event.getTarget());
    }

    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        BubbleConfigStorage.onLogin(event.getEntity());
    }
}

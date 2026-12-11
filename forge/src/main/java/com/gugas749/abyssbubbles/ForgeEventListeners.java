package com.gugas749.abyssbubbles;

import com.gugas749.abyssbubbles.commands.ABModCommands;
import com.gugas749.abyssbubbles.data.BubbleConfigStorage;
import com.gugas749.abyssbubbles.event.ChatEvents;
import com.gugas749.abyssbubbles.platform.ForgePlayerDataHelper;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.ServerChatEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

// Default bus = FORGE (game events, both sides)
@Mod.EventBusSubscriber(modid = Constants.MOD_ID)
public class ForgeEventListeners {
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

    /** Respawn and End return create a new player object, so the config is copied across (NeoForge: copyOnDeath) */
    @SubscribeEvent
    public static void onClone(PlayerEvent.Clone event) {
        ForgePlayerDataHelper.copy(event.getOriginal(), event.getEntity());
    }
}

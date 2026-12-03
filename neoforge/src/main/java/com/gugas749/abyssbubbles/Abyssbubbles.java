package com.gugas749.abyssbubbles;

import com.gugas749.abyssbubbles.data.ModAttachments;
import com.gugas749.abyssbubbles.platform.NeoForgeConfigHelper;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(Constants.MOD_ID)
public class Abyssbubbles {

    public Abyssbubbles(IEventBus modEventBus, ModContainer modContainer) {
        ModAttachments.ATTACHMENT_TYPES.register(modEventBus);
        modContainer.registerConfig(ModConfig.Type.SERVER, NeoForgeConfigHelper.SPEC);

        CommonClass.init();

        // NeoForgeEventListeners and NeoForgeClientEventListeners register themselves
        // through @EventBusSubscriber
    }
}

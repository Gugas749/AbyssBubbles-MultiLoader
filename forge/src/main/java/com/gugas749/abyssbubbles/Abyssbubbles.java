package com.gugas749.abyssbubbles;

import com.gugas749.abyssbubbles.platform.ForgeConfigHelper;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;

@Mod(Constants.MOD_ID)
public class Abyssbubbles {

    // Forge 1.20.1: no-arg constructor (no IEventBus / ModContainer parameters)
    public Abyssbubbles() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, ForgeConfigHelper.SPEC);

        CommonClass.init();

        // ForgeEventListeners and ForgeClientEventListeners register themselves
        // through @Mod.EventBusSubscriber
    }
}

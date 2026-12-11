package com.gugas749.abyssbubbles;

import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Constants {
    public static final String MOD_ID = "abyssbubbles";
    public static final String MOD_NAME = "AbyssBubbles";
    public static final Logger LOG = LoggerFactory.getLogger(MOD_NAME);



    /** abyssbubbles:path on both versions (only tryBuild exists on both 1.20.1 and 1.21.1) */
    public static ResourceLocation id(String path) {
        ResourceLocation id = ResourceLocation.tryBuild(MOD_ID, path);
        if (id == null) {
            throw new IllegalArgumentException("Invalid resource location: " + MOD_ID + ":" + path);
        }
        return id;
    }
}

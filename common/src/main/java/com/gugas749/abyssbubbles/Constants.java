package com.gugas749.abyssbubbles;

import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Constants {

    public static final String MOD_ID = "abyssbubbles";
    public static final String MOD_NAME = "AbyssBubbles";
    public static final Logger LOG = LoggerFactory.getLogger(MOD_NAME);

    /**
     * abyssbubbles:path, on both versions.
     * (1.20.1 only has "new ResourceLocation(...)", 1.21.1 only has "fromNamespaceAndPath" - tryBuild exists in both.)
     */
    public static ResourceLocation id(String path) {
        ResourceLocation id = ResourceLocation.tryBuild(MOD_ID, path);
        if (id == null) throw new IllegalArgumentException("Invalid resource location: " + MOD_ID + ":" + path);
        return id;
    }
}

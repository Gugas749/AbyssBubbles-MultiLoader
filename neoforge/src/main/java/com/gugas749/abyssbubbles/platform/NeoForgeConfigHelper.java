package com.gugas749.abyssbubbles.platform;

import com.gugas749.abyssbubbles.platform.services.IConfigHelper;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.ModConfigSpec.Builder;
import net.neoforged.neoforge.common.ModConfigSpec.ConfigValue;
import net.neoforged.neoforge.common.ModConfigSpec.IntValue;

/** The SERVER config spec (serverconfig/abyssbubbles-server.toml). Keep in sync with ForgeConfigHelper. */
public class NeoForgeConfigHelper implements IConfigHelper {
    public static final ModConfigSpec SPEC;
    public static final ConfigValue<Boolean> ONLY_OPS;
    public static final ConfigValue<Integer> MAX_BUBBLES;
    public static final IntValue BUBBLE_PADDING;
    public static final ConfigValue<Integer> BUBBLE_LIFETIME;
    public static final ConfigValue<Double> BUBBLE_SPACING;
    public static final ConfigValue<Double> BUBBLE_OFFSET;
    public static final ConfigValue<Boolean> HIDE_NAMETAG;

    static {
        Builder builder = new Builder();
        builder.push("Permissions");
        ONLY_OPS = builder.comment("If true, only OPs can change their visual settings").define("only_ops_can_change", false);
        builder.pop();
        builder.push("General Settings");
        MAX_BUBBLES = builder.comment("Max number of bubbles above the player's head").defineInRange("max_bubbles", 5, 0, 15);
        builder.pop();
        builder.push("Visual Settings");
        HIDE_NAMETAG = builder.comment(
                "Default for 'hide nametag while talking': if true, the nametag is hidden while bubbles are shown (WARNING: Players can change this value in game)"
            )
            .define("hide_nametag", true);
        BUBBLE_PADDING = builder.comment("Bubble's inner space").defineInRange("bubble_padding", 6, 0, 15);
        BUBBLE_SPACING = builder.comment("Default value for the spacing between bubbles (WARNING: Players can change their spacing in game)")
            .defineInRange("bubble_spacing", 4.0, 0.0, 10.0);
        BUBBLE_OFFSET = builder.comment("Default height of the bubbles above the player's head, in tenths of a block (WARNING: Players can change their offset in game)")
            .defineInRange("bubble_offset", 3.0, -2.0, 50.0);
        builder.pop();
        builder.push("Time Settings");
        BUBBLE_LIFETIME = builder.comment("How long will a single bubble last? (In ticks)").defineInRange("bubble_lifetime", 500, 20, 1200);
        builder.pop();
        SPEC = builder.build();
    }

    @Override public boolean onlyOps()        { return ONLY_OPS.get(); }
    @Override public int maxBubbles()         { return MAX_BUBBLES.get(); }
    @Override public boolean hideNametag()    { return HIDE_NAMETAG.get(); }
    @Override public int bubblePadding()      { return BUBBLE_PADDING.get(); }
    @Override public double bubbleSpacing()   { return BUBBLE_SPACING.get(); }
    @Override public double bubbleOffset()    { return BUBBLE_OFFSET.get(); }
    @Override public int bubbleLifetime()     { return BUBBLE_LIFETIME.get(); }
}

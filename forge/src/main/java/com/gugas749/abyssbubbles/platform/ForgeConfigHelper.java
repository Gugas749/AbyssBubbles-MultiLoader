package com.gugas749.abyssbubbles.platform;

import com.gugas749.abyssbubbles.data.BubbleStyle;
import com.gugas749.abyssbubbles.platform.services.IConfigHelper;
import net.minecraftforge.common.ForgeConfigSpec;

public class ForgeConfigHelper implements IConfigHelper {
    // serverconfig/abyssbubbles-server.toml
    // Keep identical to NeoForgeConfigHelper: same sections, keys, defaults and ranges
    public static final ForgeConfigSpec SPEC;

    private static final ForgeConfigSpec.BooleanValue ONLY_OPS;
    private static final ForgeConfigSpec.IntValue MAX_BUBBLES;
    private static final ForgeConfigSpec.IntValue LIFETIME;
    private static final ForgeConfigSpec.IntValue PADDING;
    private static final ForgeConfigSpec.BooleanValue DEFAULT_HIDE_NAMETAG;
    private static final ForgeConfigSpec.DoubleValue DEFAULT_OFFSET;
    private static final ForgeConfigSpec.DoubleValue DEFAULT_SPACING;

    static {
        ForgeConfigSpec.Builder b = new ForgeConfigSpec.Builder();

        b.comment("Who may change their bubble style").push("permissions");
        ONLY_OPS = b
                .comment("true: only operators (permission level 2+) can save a bubble style, even with the 'config' permission")
                .define("only_ops_can_change", false);
        b.pop();

        b.comment("Rules for every bubble on the server").push("bubbles");
        MAX_BUBBLES = b
                .comment("How many bubbles one player can show at once; the oldest disappears first (0 = no bubbles)")
                .defineInRange("max_bubbles", 5, 0, 15);
        LIFETIME = b
                .comment("How long a bubble stays, in ticks (20 ticks = 1 second)")
                .defineInRange("bubble_lifetime", 500, 20, 1200);
        PADDING = b
                .comment("Empty space between the text and the edge of the bubble, in GUI pixels")
                .defineInRange("bubble_padding", 6, 0, 15);
        b.pop();

        b.comment("Starting values for players who never saved a style. "
                        + "Players with the 'config' permission can change their own.")
                .push("player_defaults");
        DEFAULT_HIDE_NAMETAG = b
                .comment("Hide the player's nametag while they have a bubble")
                .define("hide_nametag", true);
        DEFAULT_OFFSET = b
                .comment("Height of the bubbles above the head, in tenths of a block")
                .defineInRange("bubble_offset", 3.0, BubbleStyle.OFFSET_MIN, BubbleStyle.OFFSET_MAX);
        DEFAULT_SPACING = b
                .comment("Gap between stacked bubbles, in GUI pixels")
                .defineInRange("bubble_spacing", 4.0, BubbleStyle.SPACING_MIN, BubbleStyle.SPACING_MAX);
        b.pop();

        SPEC = b.build();
    }



    @Override
    public boolean onlyOps() {
        return ONLY_OPS.get();
    }

    @Override
    public int maxBubbles() {
        return MAX_BUBBLES.get();
    }

    @Override
    public int bubbleLifetime() {
        return LIFETIME.get();
    }

    @Override
    public int bubblePadding() {
        return PADDING.get();
    }

    @Override
    public boolean hideNametag() {
        return DEFAULT_HIDE_NAMETAG.get();
    }

    @Override
    public double bubbleOffset() {
        return DEFAULT_OFFSET.get();
    }

    @Override
    public double bubbleSpacing() {
        return DEFAULT_SPACING.get();
    }
}

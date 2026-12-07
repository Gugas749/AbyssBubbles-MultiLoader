package com.gugas749.abyssbubbles.data;

import com.gugas749.abyssbubbles.AbyssBubblesConfig;
import com.gugas749.abyssbubbles.util.Color;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

/**
 * One player's bubble style. Saved with the player (see IPlayerDataHelper) and synced to clients
 * (see BubbleConfigStorage). The codec field names are the save format: don't rename them.
 */
public class BubbleConfigAttachment {

    /** Allowed ranges, shared by the settings screen and the server-side check. Units: tenths of a block / GUI pixels. */
    public static final double OFFSET_MIN = -2.0, OFFSET_MAX = 50.0;
    public static final double SPACING_MIN = 0.0, SPACING_MAX = 10.0;

    public static final Color DEFAULT_BG = new Color(1.0F, 1.0F, 1.0F);
    public static final Color DEFAULT_BORDER = new Color(0.0F, 0.0F, 0.0F);
    public static final int DEFAULT_TEXT = 0x000000;

    public static final Codec<BubbleConfigAttachment> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                    Color.CODEC.fieldOf("bg_color").forGetter(BubbleConfigAttachment::getBgColor),
                    Color.CODEC.fieldOf("border_color").forGetter(BubbleConfigAttachment::getBorderColor),
                    Codec.INT.fieldOf("text_color").forGetter(BubbleConfigAttachment::getTextColor),
                    Codec.BOOL.fieldOf("hide_nametag").forGetter(BubbleConfigAttachment::isHideNametag),
                    Codec.DOUBLE.fieldOf("offset").forGetter(BubbleConfigAttachment::getOffset),
                    Codec.DOUBLE.fieldOf("spacing").forGetter(BubbleConfigAttachment::getSpacing)
            ).apply(instance, BubbleConfigAttachment::new)
    );

    private Color bgColor;
    private Color borderColor;
    private int textColor;
    private boolean hideNametag;
    private double offset;
    private double spacing;

    public BubbleConfigAttachment(Color bgColor, Color borderColor, int textColor, boolean hideNametag, double offset, double spacing) {
        this.bgColor = bgColor;
        this.borderColor = borderColor;
        this.textColor = textColor;
        this.hideNametag = hideNametag;
        this.offset = offset;
        this.spacing = spacing;
    }

    /**
     * Default config built from the server config values.
     * Forge and NeoForge both sync SERVER configs to clients on join, so this also works client-side in-game.
     */
    public static BubbleConfigAttachment createDefault() {
        return new BubbleConfigAttachment(
                DEFAULT_BG,
                DEFAULT_BORDER,
                DEFAULT_TEXT,
                AbyssBubblesConfig.hideNametag(),
                AbyssBubblesConfig.bubbleOffset(),
                AbyssBubblesConfig.bubbleSpacing()
        );
    }

    /** Clamps a value into [min, max]; NaN becomes min. */
    public static double clamp(double value, double min, double max) {
        if (Double.isNaN(value)) return min;
        return Math.max(min, Math.min(max, value));
    }

    public Color getBgColor()                 { return bgColor; }
    public void setBgColor(Color bgColor)     { this.bgColor = bgColor; }

    public Color getBorderColor()             { return borderColor; }
    public void setBorderColor(Color color)   { this.borderColor = color; }

    /** 0xRRGGBB, no alpha. */
    public int getTextColor()                 { return textColor; }
    public void setTextColor(int textColor)   { this.textColor = textColor; }

    public boolean isHideNametag()            { return hideNametag; }
    public void setHideNametag(boolean hide)  { this.hideNametag = hide; }

    public double getOffset()                 { return offset; }
    public void setOffset(double offset)      { this.offset = offset; }

    public double getSpacing()                { return spacing; }
    public void setSpacing(double spacing)    { this.spacing = spacing; }
}

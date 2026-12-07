package com.gugas749.abyssbubbles.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.FriendlyByteBuf;

/** An opaque RGB color, each channel 0..1. */
public record Color(float r, float g, float b) {

    public static final Codec<Color> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                    Codec.FLOAT.fieldOf("r").forGetter(Color::r),
                    Codec.FLOAT.fieldOf("g").forGetter(Color::g),
                    Codec.FLOAT.fieldOf("b").forGetter(Color::b)
            ).apply(instance, Color::new)
    );

    // 1.20.1 has no StreamCodec: packets write/read colors with these two helpers (works on both versions).
    // Wire format: three floats, r then g then b.
    public static void write(FriendlyByteBuf buf, Color color) {
        buf.writeFloat(color.r());
        buf.writeFloat(color.g());
        buf.writeFloat(color.b());
    }

    public static Color read(FriendlyByteBuf buf) {
        return new Color(buf.readFloat(), buf.readFloat(), buf.readFloat());
    }

    /** 0xRRGGBB → Color (any alpha bits are ignored). */
    public static Color fromRgb(int rgb) {
        return new Color(((rgb >> 16) & 0xFF) / 255.0F, ((rgb >> 8) & 0xFF) / 255.0F, (rgb & 0xFF) / 255.0F);
    }

    /** Same color with every channel forced into 0..1 (NaN becomes 0). For values that came from a client. */
    public Color clamped() {
        return new Color(clamp01(r), clamp01(g), clamp01(b));
    }

    private static float clamp01(float v) {
        if (Float.isNaN(v)) return 0.0F;
        return Math.max(0.0F, Math.min(1.0F, v));
    }
}

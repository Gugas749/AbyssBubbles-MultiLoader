package com.gugas749.abyssbubbles.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.FriendlyByteBuf;

public record Color(float r, float g, float b) {
    public static final Codec<Color> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                    Codec.FLOAT.fieldOf("r").forGetter(Color::r),
                    Codec.FLOAT.fieldOf("g").forGetter(Color::g),
                    Codec.FLOAT.fieldOf("b").forGetter(Color::b)
            ).apply(instance, Color::new)
    );



    // 1.20.1 has no StreamCodec, so packets use write/read. Wire format: three floats, r then g then b
    public static void write(FriendlyByteBuf buf, Color color) {
        buf.writeFloat(color.r());
        buf.writeFloat(color.g());
        buf.writeFloat(color.b());
    }

    public static Color read(FriendlyByteBuf buf) {
        return new Color(buf.readFloat(), buf.readFloat(), buf.readFloat());
    }

    /** 0xRRGGBB -> Color, alpha bits are ignored */
    public static Color fromRgb(int rgb) {
        int red = (rgb >> 16) & 0xFF;
        int green = (rgb >> 8) & 0xFF;
        int blue = rgb & 0xFF;
        return new Color(red / 255.0F, green / 255.0F, blue / 255.0F);
    }

    /** Every channel forced into 0..1 (NaN becomes 0), for values that came from a client */
    public Color clamped() {
        return new Color(clamp01(r), clamp01(g), clamp01(b));
    }

    private static float clamp01(float v) {
        if (Float.isNaN(v)) {
            return 0.0F;
        }
        return Math.max(0.0F, Math.min(1.0F, v));
    }
}

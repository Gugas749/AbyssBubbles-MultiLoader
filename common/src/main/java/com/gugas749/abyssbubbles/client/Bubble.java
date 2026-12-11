package com.gugas749.abyssbubbles.client;

import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;

import java.util.List;

public final class Bubble {
    private final String message;
    /** Server game time when sent, so every viewer expires the bubble at the same tick */
    private final long sentAt;

    // Wrapped once on the first measure, not every frame
    private List<FormattedCharSequence> lines;
    private int textWidth;
    private int textHeight;



    public Bubble(String message, long sentAt) {
        this.message = message;
        this.sentAt = sentAt;
    }

    public boolean isExpired(long gameTime, int lifetimeTicks) {
        return gameTime - sentAt >= lifetimeTicks;
    }

    /** Wraps the text at wrapWidth, only the first call does any work */
    public void measure(Font font, int wrapWidth) {
        if (lines != null) {
            return;
        }

        lines = font.split(Component.literal(message), wrapWidth);
        textWidth = lines.stream().mapToInt(font::width).max().orElse(0);
        textHeight = lines.size() * font.lineHeight;
    }

    /** The wrapped lines, call measure first */
    public List<FormattedCharSequence> lines() {
        return lines;
    }

    /** Width of the widest line, in GUI pixels */
    public int textWidth() {
        return textWidth;
    }

    public int textHeight() {
        return textHeight;
    }
}

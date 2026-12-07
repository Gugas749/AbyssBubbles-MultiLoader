package com.gugas749.abyssbubbles.client;

import com.gugas749.abyssbubbles.AbyssBubblesConfig;

import java.util.ArrayList;
import java.util.List;

/** CLIENT: the bubbles one player is showing, oldest first. Never longer than the server's max_bubbles. */
public final class BubbleStack {

    private final List<Bubble> bubbles = new ArrayList<>();

    public void push(Bubble bubble) {
        bubbles.add(bubble);
        int max = AbyssBubblesConfig.maxBubbles();
        while (bubbles.size() > max) bubbles.remove(0);
    }

    /** Drops every bubble that has run out of time. */
    public void removeExpired(long gameTime, int lifetimeTicks) {
        bubbles.removeIf(b -> b.isExpired(gameTime, lifetimeTicks));
    }

    public boolean hasActive(long gameTime, int lifetimeTicks) {
        for (Bubble b : bubbles) {
            if (!b.isExpired(gameTime, lifetimeTicks)) return true;
        }
        return false;
    }

    /** Oldest first. The renderer draws them from the end, so the newest sits closest to the head. */
    public List<Bubble> bubbles() { return bubbles; }

    public boolean isEmpty() { return bubbles.isEmpty(); }
}

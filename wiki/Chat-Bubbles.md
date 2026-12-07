# Chat bubbles: how they work

## When a bubble appears

When a player with **usage** permission sends a chat message, the server sends it as a bubble to that player and
to every player who can currently see them (the players "tracking" them, which roughly means within the
server's entity view distance).

Only normal chat messages make bubbles. Commands like `/me`, `/say`, `/msg` and `/tell` don't, so private
messages are never shown above anyone's head.

## What a bubble looks like

<img src="images/bubbles-stacked.png" alt="Three stacked chat bubbles above a player" width="720">

```
        ┌──────────────────────┐
        │ older message        │   ← pushed up by newer ones
        └──────────────────────┘
        ┌──────────────────────┐
        │ newest message       │   ← closest to the head, with the arrow
        └──────────┬───────────┘
                   ▼
                 (head)
```

- A rounded box with a **border color**, a **background color** and a **text color**. Each player picks their own
  in the [settings screen](Bubble-Settings-Screen). The default is a white bubble with a black border and black text.
- The newest message sits just above the head and has a small arrow pointing down. Older messages stack above it.
- Text wraps at about 150 pixels, so long messages make taller bubbles, not wider ones.
- Bubbles always face the camera and are drawn at full brightness, so they stay readable at night and in caves.
- The inner space around the text is the server's `bubble_padding`.

## How long they stay

- Each bubble lasts `bubble_lifetime` ticks (default **500 ticks = 25 seconds**), then disappears. There is no
  fade-out.
- A player shows at most `max_bubbles` bubbles (default **5**). When they send one more, the oldest one goes away.
- The time is counted in game ticks from the moment the server received the message, so all viewers see a bubble
  disappear at the same time.

Both values are server settings: see [Server config](Server-Config).

## Your own bubbles

You see your own bubbles in third-person views (`F5`), but not in first person, so they never block your view.

## Hiding the nametag while talking

With **Hide nametag while talking** on, a player's nametag is hidden while they have at least one bubble, so the
bubble and the name don't overlap. It comes back when their last bubble disappears.

- The server's `hide_nametag` option sets the default (on).
- Each player with **config** access can turn it on or off for themselves in the settings screen.

## Height and spacing

- **Vertical offset**: how far above the head the first bubble starts.
- **Spacing**: the gap between stacked bubbles.

Both are per player (settings screen). New players get the server defaults `bubble_offset` and `bubble_spacing`.

## Who sees which style

Every player's style belongs to that player. When Alex picks a red bubble, everyone sees Alex's bubbles in red,
and their own in their own colors. Styles are sent to other players when they come into view, when the owner
logs in, and right after the owner saves new settings.

Styles are saved with the player on the server. They are kept on death, on respawn and when returning from the End.

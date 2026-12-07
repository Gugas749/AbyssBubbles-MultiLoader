# Bubble settings screen

```
/bubble screen
```

Opens your bubble settings. You need the **config** permission
([Commands and permissions](Commands-and-Permissions)). Without it you get
*"You do not have permission to configure your bubble."*

The screen opens with your current settings. Nothing changes until you press **Save**.

```
┌ Bubble Settings ─────────────────────────────────────────────┐
│ COLORS                                     PREVIEW           │
│ Background Color   [FFFFFF] ■              ┌────────┐        │
│ Border Color       [000000] ■              │ Hello! │        │
│ Text Color         [000000] ■              └───┬────┘        │
│                                                              │
│ LAYOUT                                                       │
│ [ Vertical Offset: 3.0 ─────●──────── ]                      │
│ [ Spacing: 4.0 ────────●──────────── ]                       │
│ [✓] Hide nametag while talking                               │
│                                                              │
│ Import / Export                                              │
│ [ Paste export string here...       ] [Export] [Import]      │
│                                                              │
│ [ Save ] [ Cancel ]                                          │
└──────────────────────────────────────────────────────────────┘
```

## Colors

| Field | Colors | Default |
|---|---|---|
| Background Color | The inside of the bubble and the arrow | `FFFFFF` (white) |
| Border Color | The outline of the bubble and the arrow | `000000` (black) |
| Text Color | The message text | `000000` (black) |

- Type a **6-digit hex color**, `RRGGBB`, with or without `#`: `FF8800`, `#1E90FF`. Only hex digits can be typed.
- The square next to each field shows the color. A red empty frame means the value isn't 6 digits yet.
- There is no transparency: colors are always fully opaque.

## Layout

| Control | Range in the screen | Step | Default |
|---|---|---|---|
| Vertical Offset | -2.0 to 50.0 | 0.5 | server `bubble_offset` (3.0) |
| Spacing | 0.0 to 10.0 | 0.5 | server `bubble_spacing` (4.0) |
| Hide nametag while talking | on / off | | server `hide_nametag` (on) |

- **Vertical Offset** moves your bubbles up or down. Each 1.0 is a tenth of a block, so 10.0 is one block above the
  head. Negative values lower the bubble into the top of the head.
- **Spacing** is the gap between your stacked bubbles.
- **Hide nametag while talking** hides your nametag while you have a bubble. See
  [Chat bubbles](Chat-Bubbles#hiding-the-nametag-while-talking).

## Preview

The **PREVIEW** box on the right shows a small "Hello!" bubble with the colors you typed, before you save. It is a
flat drawing: it shows colors only, not your offset or spacing.

## Import and export

Share a style with a friend, or keep a copy of yours:

- **Export** writes your current settings as a text string into the field **and copies it to the clipboard**.
- **Import** reads the string in the field and fills in the colors, sliders and toggle. Press **Save** to keep them.

The string has six parts, separated by commas:

```
BACKGROUND,BORDER,TEXT,OFFSET,SPACING,HIDE_NAMETAG
FFFFFF,000000,000000,3.0,4.0,true
```

| Part | Format |
|---|---|
| `BACKGROUND`, `BORDER`, `TEXT` | 6-digit hex, `#` optional |
| `OFFSET` | A number. Clamped to -2.0 … 50.0 |
| `SPACING` | A number. Clamped to 1.0 … 10.0 |
| `HIDE_NAMETAG` | `true`; anything else counts as `false` |

Some styles to try:

| Style | String |
|---|---|
| Classic (default) | `FFFFFF,000000,000000,3.0,4.0,true` |
| Dark mode | `1E1E1E,5A5A5A,EAEAEA,3.0,4.0,true` |
| Abyss purple | `2A1440,9B59FF,F0E6FF,3.0,4.0,true` |
| Warning sign | `FFD000,000000,000000,5.0,3.0,false` |

## Save and cancel

- **Save** checks the three colors. If one is invalid you get a red message
  (*"Invalid background color hex."*, etc.) and the screen stays open. Otherwise the settings go to the server,
  which saves them and shows them to everyone who can see you.
- **Cancel** (or `Esc`) closes the screen without changing anything.

> On a server with `only_ops_can_change = true`, saves from players below OP level 2 are refused: the screen closes
> and you get the chat message *"Only operators can change bubble settings on this server."* See [Server config](Server-Config).
>
> The server checks every save again: it needs the **config** permission, and out-of-range values are clamped.

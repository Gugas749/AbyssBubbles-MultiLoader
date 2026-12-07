# Changelog

## 0.0.4: MultiLoader

One code base now builds both jars: **NeoForge 1.21.1** and **Forge 1.20.1**. Both behave the same.

- **Networking** goes through AbyssCore's loader-neutral networking. The style sync always sends the full style.
- **Client data** is kept by player UUID, so bubbles that arrive before a player is loaded are not lost. It is cleared
  when you leave a world or server.
- **Saves are compatible:** player styles and permissions keep the same storage keys as the older single-loader
  versions, so existing worlds keep their settings.
- **Server-side checks:** saving a style now needs the **config** permission on the server too (before, only
  `/bubble screen` checked it), and colors, offset and spacing are clamped to their valid ranges.
- With `only_ops_can_change = true`, a refused save now tells the player why instead of doing nothing.
- The settings screen is fully translated (section titles, the hide-nametag toggle, the import hint), and the color
  labels no longer say `AARRGGBB` (only `RRGGBB` was ever read).
- The slider and config ranges now match: offset -2.0 to 50.0, spacing 0.0 to 10.0.
- New bubbles no longer flash at zero height on their first frame.
- The mod now has a logo and a homepage link in the mods list.
- **New bubble texture**, with rounder corners, a soft shadow and a new tail. Resource packs that replace
  `allparts.png` still work: the layout is unchanged.
- **Server config reorganized** into three sections: `permissions`, `bubbles` and `player_defaults`. The option
  names are the same, but values set under the old section names are not read: set them again after updating.
- Very small bubbles (`bubble_padding` below 3) no longer squash their rounded corners.

## Before 0.0.4

**Forge 1.20.1 port** (for the Cursed Walking server). The settings screen was rebuilt on the
[AbyssCore GUI toolkit](https://github.com/Gugas749/AbyssCore-MultiLoader/wiki/GUI-Toolkit):

- Sliders for vertical offset and spacing (0.5 steps, always in range) instead of number fields.
- New **Hide nametag while talking** toggle. Before, only an imported string could change it.
- Live **preview** of the colors, and a color swatch next to each hex field.
- Hex fields only accept hex digits.
- **Export** also copies the string to the clipboard. **Import** now applies the hide-nametag part too.
- Labels are measured with the real font, so fields never cover them in any language.

**First version** for **NeoForge 1.21.1**, with per-player colors, offset and spacing, an import/export string, and
two permissions per player (usage and config).

# Server config

AbyssBubbles has one config file, a **server** config:

```
<world>/serverconfig/abyssbubbles-server.toml
```

- It is created the first time the world (or server) starts.
- To give every **new** world the same settings, put a copy in `defaultconfigs/abyssbubbles-server.toml` in the
  game or server folder.
- The server sends it to every client when they join, so clients always use the server's lifetime, padding and
  limits. Players don't need to edit anything.
- NeoForge and Forge reload the file when it changes on disk, so most edits apply without a restart. Players may
  need to rejoin to pick up new values.

## Options

| Section | Option | Default | Range | What it does |
|---|---|---|---|---|
| `permissions` | `only_ops_can_change` | `false` | `true` / `false` | When `true`, only players with OP level 2+ can save bubble settings. Others still need the **config** permission to open the screen, but their saves are refused with a chat message. |
| `bubbles` | `max_bubbles` | `5` | 0 – 15 | How many bubbles a player can show at once. The oldest goes away when a new one would go over. `0` means no bubbles are shown. |
| `player_defaults` | `hide_nametag` | `true` | `true` / `false` | **Default** for "Hide nametag while talking". Players with **config** access can change their own. |
| `bubbles` | `bubble_padding` | `6` | 0 – 15 | Space between the text and the bubble's edge, in GUI pixels. Same for everyone. |
| `player_defaults` | `bubble_spacing` | `4.0` | 0.0 – 10.0 | **Default** gap between stacked bubbles. Players can change their own. |
| `player_defaults` | `bubble_offset` | `3.0` | -2.0 – 50.0 | **Default** height of the bubbles above the head, in tenths of a block. Players can change their own. |
| `bubbles` | `bubble_lifetime` | `500` | 20 – 1200 | How long a bubble stays, in ticks (20 ticks = 1 second). Default is 25 s; the range is 1 s to 60 s. |

**Defaults vs. player settings.** `hide_nametag`, `bubble_spacing` and `bubble_offset` are only the starting
values. Once a player's own values are stored, changing the config won't change them:

- **NeoForge 1.21.1:** a player's values are stored the first time they join, so the config defaults only apply to
  players who join **after** you change them.
- **Forge 1.20.1:** a player's values are stored the first time they press **Save** in the settings screen. Until
  then, they follow the config.

## Example file

The file looks like this. Older builds called the sections `Permissions`, `General Settings`, `Visual Settings`
and `Time Settings`; values under those old names are ignored, so set them again in the new sections.

```toml
#Who may change their bubble style
[permissions]
	#true: only operators (permission level 2+) can save a bubble style, even with the 'config' permission
	only_ops_can_change = false

#Rules for every bubble on the server
[bubbles]
	#How many bubbles one player can show at once; the oldest disappears first (0 = no bubbles)
	#Range: 0 ~ 15
	max_bubbles = 5
	#How long a bubble stays, in ticks (20 ticks = 1 second)
	#Range: 20 ~ 1200
	bubble_lifetime = 500
	#Empty space between the text and the edge of the bubble, in GUI pixels
	#Range: 0 ~ 15
	bubble_padding = 6

#Starting values for players who never saved a style. Players with the 'config' permission can change their own.
[player_defaults]
	#Hide the player's nametag while they have a bubble
	hide_nametag = true
	#Height of the bubbles above the head, in tenths of a block
	#Range: -2.0 ~ 50.0
	bubble_offset = 3.0
	#Gap between stacked bubbles, in GUI pixels
	#Range: 0.0 ~ 10.0
	bubble_spacing = 4.0
```

## Other saved data

| What | Where |
|---|---|
| usage / config permissions | `<world>/data/abyssbubbles_perms.dat` |
| Each player's style, **NeoForge 1.21.1** | In the player's save data, as the data attachment `abyssbubbles:bubble_config` |
| Each player's style, **Forge 1.20.1** | In the player's save data, in persistent NBT under `abyssbubbles_config` |

To reset one player's style, grant them **config** and have them set the defaults (for example by importing
`FFFFFF,000000,000000,3.0,4.0,true`). There is no reset command yet.

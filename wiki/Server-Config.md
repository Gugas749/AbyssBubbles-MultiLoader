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
| Permissions | `only_ops_can_change` | `false` | `true` / `false` | When `true`, only players with OP level 2+ can save bubble settings. Others still need the **config** permission to open the screen, but their saves are refused with a chat message. |
| General Settings | `max_bubbles` | `5` | 0 – 15 | How many bubbles a player can show at once. The oldest goes away when a new one would go over. `0` means no bubbles are shown. |
| Visual Settings | `hide_nametag` | `true` | `true` / `false` | **Default** for "Hide nametag while talking". Players with **config** access can change their own. |
| Visual Settings | `bubble_padding` | `6` | 0 – 15 | Space between the text and the bubble's edge, in GUI pixels. Same for everyone. |
| Visual Settings | `bubble_spacing` | `4.0` | 0.0 – 10.0 | **Default** gap between stacked bubbles. Players can change their own. |
| Visual Settings | `bubble_offset` | `3.0` | -2.0 – 50.0 | **Default** height of the bubbles above the head, in tenths of a block. Players can change their own. |
| Time Settings | `bubble_lifetime` | `500` | 20 – 1200 | How long a bubble stays, in ticks (20 ticks = 1 second). Default is 25 s; the range is 1 s to 60 s. |

**Defaults vs. player settings.** `hide_nametag`, `bubble_spacing` and `bubble_offset` are only the starting
values. Once a player's own values are stored, changing the config won't change them:

- **NeoForge 1.21.1:** a player's values are stored the first time they join, so the config defaults only apply to
  players who join **after** you change them.
- **Forge 1.20.1:** a player's values are stored the first time they press **Save** in the settings screen. Until
  then, they follow the config.

## Example file

The file looks like this (the exact comment lines may differ slightly between loaders):

```toml
[Permissions]
	#If true, only OPs can change their visual settings
	only_ops_can_change = false

["General Settings"]
	#Max number of bubbles above the player's head
	#Range: 0 ~ 15
	max_bubbles = 5

["Visual Settings"]
	#Default for 'hide nametag while talking': if true, the nametag is hidden while bubbles are shown (WARNING: Players can change this value in game)
	hide_nametag = true
	#Bubble's inner space
	#Range: 0 ~ 15
	bubble_padding = 6
	#Default value for the spacing between bubbles (WARNING: Players can change their spacing in game)
	#Range: 0.0 ~ 10.0
	bubble_spacing = 4.0
	#Default height of the bubbles above the player's head, in tenths of a block (WARNING: Players can change their offset in game)
	#Range: -2.0 ~ 50.0
	bubble_offset = 3.0

["Time Settings"]
	#How long will a single bubble last? (In ticks)
	#Range: 20 ~ 1200
	bubble_lifetime = 500
```

## Other saved data

| What | Where |
|---|---|
| usage / config permissions | `<world>/data/abyssbubbles_perms.dat` |
| Each player's style, **NeoForge 1.21.1** | In the player's save data, as the data attachment `abyssbubbles:bubble_config` |
| Each player's style, **Forge 1.20.1** | In the player's save data, in persistent NBT under `abyssbubbles_config` |

To reset one player's style, grant them **config** and have them set the defaults (for example by importing
`FFFFFF,000000,000000,3.0,4.0,true`). There is no reset command yet.

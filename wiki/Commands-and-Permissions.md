# Commands and permissions

## Commands

| Command | Who can run it | What it does |
|---|---|---|
| `/bubble screen` | Players with **config** permission | Opens the [settings screen](Bubble-Settings-Screen) |
| `/bubble grant usage <player>` | AbyssCore **MODERATOR** or higher | Turns on chat bubbles for the player |
| `/bubble grant config <player>` | AbyssCore **MODERATOR** or higher | Lets the player style their bubbles. Also turns on bubbles (gives **usage**). |
| `/bubble revoke usage <player>` | AbyssCore **MODERATOR** or higher | Turns off chat bubbles for the player |
| `/bubble revoke config <player>` | AbyssCore **MODERATOR** or higher | Removes access to the settings screen. Their saved style is kept. |

- `<player>` must be **online** (normal player selector: a name or `@p`, `@a`… that matches one player).
- The target gets a chat message (*"Your chat bubble has been enabled."*, etc.), and the change is announced to
  other staff like any vanilla admin command.
- With AbyssCore **0.1.1 or newer**, `grant` and `revoke` also work from the server console, command blocks and
  functions: AbyssCore counts them as ADMIN when they have permission level 2. With 0.1.0 only players can run
  them. `/bubble screen` always needs a player.
- Players without MODERATOR don't see `grant` and `revoke` in tab completion.

## The two bubble permissions

AbyssBubbles keeps two flags per player:

| | **usage** | **config** |
|---|---|---|
| Chat appears as bubbles | ✅ | ✅ (config gives usage) |
| Can open `/bubble screen` and save a style | ❌ | ✅ |
| Default for new players | off | off |

Some details:

- `grant config` turns on **both** flags.
- `revoke config` only removes **config**. The player keeps their bubbles and their saved style.
- `revoke usage` only removes **usage**. A player who still has **config** can open the settings screen, but their
  chat no longer shows as bubbles. To remove everything, revoke both.
- The flags are per player UUID, so renaming doesn't lose them.
- They are saved in the world, in `<world>/data/abyssbubbles_perms.dat`. A new world starts empty.

### Common setups

| Goal | Commands |
|---|---|
| Everyone gets bubbles, staff picks the style | `/bubble grant usage <player>` for each player. Nobody gets config. |
| Everyone styles their own bubble | `/bubble grant config <player>` for each player |
| Bubbles as a VIP perk | `/bubble grant config <player>` only for VIPs |
| Mute a player's bubbles (not their chat) | `/bubble revoke usage <player>` |

There is no "grant to everyone" option yet. Run the command for each player, or from a function/command block
with a selector that matches one player at a time.

## Who counts as staff: AbyssCore levels

`grant` and `revoke` are checked with [AbyssCore's permission levels](https://github.com/Gugas749/AbyssCore-MultiLoader/wiki/Permissions):

| AbyssCore level | Who | Can grant/revoke bubbles |
|---|---|---|
| `ADMIN` | Any player with vanilla OP level 2+ | ✅ |
| `MODERATOR` | Players given it with `/abysscore permission grant` | ✅ |
| `PLAYER` | Everyone else | ❌ |

Being ADMIN or MODERATOR does **not** give you bubbles or the settings screen: grant yourself **usage** or
**config** like anyone else.

## The `only_ops_can_change` option

The server config has one more switch: `only_ops_can_change` (default `false`). When `true`, settings sent from
the screen are only saved for players with vanilla OP level 2 or higher. Everyone else can still open the screen
(if they have **config**), but **Save** is refused with a chat message. See [Server config](Server-Config).

## Messages

<img src="images/commands-chat.png" alt="AbyssBubbles messages in chat" width="500">

| Key | English |
|---|---|
| `abyssbubbles.command.usage_granted` | Your chat bubble has been enabled. |
| `abyssbubbles.command.usage_revoked` | Your chat bubble has been disabled. |
| `abyssbubbles.command.config_granted` | You can now configure your bubble. Use /bubble screen. |
| `abyssbubbles.command.config_revoked` | Your bubble configuration access has been removed. Your settings are kept. |
| `abyssbubbles.command.no_config_permission` | You do not have permission to configure your bubble. |
| `abyssbubbles.command.player_only` | This command can only be used by a player. |
| `abyssbubbles.command.player_not_found` | Player not found. |

Server owners can change these with a resource pack (on the clients) that overrides
`assets/abyssbubbles/lang/<language>.json`.

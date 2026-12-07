# Installation and getting started

## What you need

| Loader | Minecraft | Java | Jars to put in `mods/` |
|---|---|---|---|
| NeoForge 21.1+ | 1.21.1 | 21 | `abyssbubbles-neoforge-1.21.1-<version>.jar`, `abysscore-neoforge-1.21.1-<version>.jar`, GeckoLib for NeoForge 1.21.1 |
| Forge 47+ | 1.20.1 | 17 | `abyssbubbles-forge-1.20.1-<version>.jar`, `abysscore-forge-1.20.1-<version>.jar`, GeckoLib for Forge 1.20.1 |

AbyssBubbles itself does not use GeckoLib, but AbyssCore needs it to start.

## Install

1. Put the jars above in the `mods/` folder of the **server** and of **every client**. A player without
   AbyssBubbles (or with a different AbyssCore version) can't join: the mods talk over their own network
   channels, and both sides must have them.
2. Start the server once. It creates the config file `serverconfig/abyssbubbles-server.toml` inside the world
   folder. See [Server config](Server-Config).
3. Single player works the same way: the integrated server uses the same permissions and config.

## First-time setup (server owners)

Bubbles are **off for everyone** until staff turn them on. There are two permissions per player
(details in [Commands and permissions](Commands-and-Permissions)):

| Permission | What it gives |
|---|---|
| **usage** | The player's chat messages appear as bubbles above their head |
| **config** | The player can open `/bubble screen` and style their bubbles. It also gives **usage**. |

You need AbyssCore **MODERATOR** or higher to grant them (any OP level 2+ player is ADMIN, which counts).

```
/bubble grant usage Steve      # Steve's chat now shows as bubbles
/bubble grant config Alex      # Alex gets bubbles AND can style them
```

The player must be online when you grant or revoke.

> **This includes you.** Being OP lets you run `/bubble grant`, but it does not give you bubbles or the settings
> screen. Grant yourself `config` too: `/bubble grant config <your name>`.

The permissions are saved in the world, so they stay after restarts.

## First steps (players)

1. Ask staff for bubble access.
2. Type in chat as usual. Your message appears above your head for everyone near you
   (in third person you see it too, with `F5`).
3. If you have **config** access, run `/bubble screen` to change your colors, height and spacing.
   See [Bubble settings screen](Bubble-Settings-Screen).

## Updating

- Replace the jars on the server and all clients at the same time.
- Player styles and permissions are kept. They are saved under the same keys as before the MultiLoader
  rewrite, so worlds from the older NeoForge-only and Forge-only versions keep their settings too.

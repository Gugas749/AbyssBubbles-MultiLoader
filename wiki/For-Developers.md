# For developers

> AbyssBubbles has **no public API package** yet. The classes below are public Java classes, but they are internals:
> names and packets may change between versions. If you build on them, pin the AbyssBubbles version.

## Project layout

A [MultiLoader](https://github.com/jaredlll08/MultiLoader-Template) project: one code base, two jars.

| Module | Minecraft | Loader | Java | Jar |
|---|---|---|---|---|
| `common` | 1.21.1 | (none, vanilla) | 21 | Not a mod. Compiled into both jars. |
| `neoforge` | 1.21.1 | NeoForge 21.1 | 21 | `abyssbubbles-neoforge-1.21.1-<v>.jar` |
| `forge` | 1.20.1 | Forge 47 | 17 | `abyssbubbles-forge-1.20.1-<v>.jar` |

Almost all the code lives in `common`. Each loader module **recompiles the common sources** against its own
Minecraft version, so common code may only use APIs that exist (with the same names) in both 1.20.1 and 1.21.1,
and Java 17 syntax. What differs lives in the loader modules:

- **Events** (chat, commands, player tracking, rendering, nametags): `NeoForgeEventListeners` /
  `ForgeEventListeners` and the `*ClientEventListeners`, which call into common.
- **Services** (`platform/Services`, `platform/ClientServices`, registered in `META-INF/services`):

| Service | Job | NeoForge 1.21.1 | Forge 1.20.1 |
|---|---|---|---|
| `IConfigHelper` | The server config | `ModConfigSpec` | `ForgeConfigSpec` |
| `IPlayerDataHelper` | Where each player's style is saved | Data attachment (`copyOnDeath`) | Persistent NBT + copy on `PlayerEvent.Clone` |
| `IBubbleRenderHelper` | Vertex building and the billboard direction | 1.21 vertex API | 1.20 vertex API, flipped billboard |
| `IPlatformHelper` | Loader name, "is mod X loaded", dev environment | | |

- **Networking** goes through AbyssCore's loader-neutral [`AbyssNetworking`](https://github.com/Gugas749/AbyssCore-MultiLoader/wiki/Networking),
  so it all lives in common.

## How a bubble travels

```
Player types in chat
  └─ ServerChatEvent (priority LOW, receiveCanceled = true)
       └─ ChatEvents.onMessage
            ├─ BubblePermissionManager.hasUsage(uuid)?  no → stop
            └─ CHANNEL.sendToTrackingAndSelf(player, BubblePacket(uuid, rawText, gameTime))
                 └─ client: ClientBubbleData.bubbles(uuid).addBubble(...)   (keeps max_bubbles)
                      └─ RenderLivingEvent.Post / RenderPlayerEvent.Post → BubbleRenderer.render
```

The client stores bubbles and styles **by player UUID** in `ClientBubbleData`, not on the entity, so a packet that
arrives before the player entity is loaded is not lost. Everything is cleared on logout.

## Network channel

Channel `abyssbubbles`, protocol version `"1"`, created with `AbyssNetworking.createChannel` in `ModNetwork`.
**On Forge the order of registration is the packet id**: add new packets at the end, and bump the version when
you change a packet.

| Id | Direction | Record | Contents | Sent when |
|---|---|---|---|---|
| `bubble` | S → C | `BubblePacket` | player UUID, message, game time | A player with usage chats |
| `bubble_screen` | S → C | `OpenBubbleScreenPacket` | bg, border, text color, offset, spacing, hideNametag | `/bubble screen` |
| `bubble_config_sync` | S → C | `BubbleConfigSyncPacket` | player UUID + the full style | On login, when a player starts tracking another, after a save |
| `bubble_config_update` | C → S | `BubbleConfigUpdatePacket` | bg, border, text color, offset, spacing, hideNametag | **Save** in the settings screen |

Colors travel as three floats (r, g, b, 0–1); text color as an RGB `int`.

## Storage

| Data | Class | Where |
|---|---|---|
| Permissions | `commands.BubblePermissionManager` (`SavedData`) | `<world>/data/abyssbubbles_perms.dat`: string lists `usage` and `config` of UUIDs |
| Player style | `data.BubbleConfigAttachment` (codec: `bg_color`, `border_color`, `text_color`, `hide_nametag`, `offset`, `spacing`) | NeoForge: attachment `abyssbubbles:bubble_config`. Forge: persistent NBT key `abyssbubbles_config`. |

Read and write styles on the server with `BubbleConfigStorage.get(player)` / `set(player, config)`; `set` also
syncs the new style to the player and everyone tracking them.

## Recipes

**Show a bubble from your own mod** (server side; it ignores the usage permission):

```java
import com.gugas749.abyssbubbles.network.BubblePacket;
import com.gugas749.abyssbubbles.network.ModNetwork;

ModNetwork.CHANNEL.sendToTrackingAndSelf(player,
        new BubblePacket(player.getUUID(), "Hello from my mod!", player.level().getGameTime()));
```

**Check or change bubble permissions:**

```java
import com.gugas749.abyssbubbles.commands.BubblePermissionManager;

BubblePermissionManager perms = BubblePermissionManager.get(player.server);
if (!perms.hasUsage(player.getUUID())) {
    perms.grantUsage(player);       // saved with the world
}
```

**Give a player a style:**

```java
import com.gugas749.abyssbubbles.data.BubbleConfigAttachment;
import com.gugas749.abyssbubbles.data.BubbleConfigStorage;
import com.gugas749.abyssbubbles.util.Color;

BubbleConfigAttachment style = BubbleConfigStorage.get(player);
style.setBgColor(Color.hexToRGB("2A1440"));
style.setBorderColor(Color.hexToRGB("9B59FF"));
style.setTextColor(0xF0E6FF);
BubbleConfigStorage.set(player, style);    // saves and syncs
```

Depend on AbyssBubbles with `side = "BOTH"` and `ordering = "AFTER"` in your `mods.toml`, like on
[AbyssCore](https://github.com/Gugas749/AbyssCore-MultiLoader/wiki/Setup#modstoml).

## Building from source

AbyssCore must be in your local Maven repository first. In the AbyssCore project:

```
./gradlew publishToMavenLocal
```

The AbyssCore version used is `abysscore_version` in `gradle.properties`. Then, in AbyssBubbles:

```
./gradlew build
```

Jars end up in `neoforge/build/libs` and `forge/build/libs` (the Forge one is reobfuscated to SRG names, as Forge
1.20.1 needs). There is no Fabric module: AbyssCore has no Fabric version.

When you add a field to `gradle.properties`, also add it to the `expandProps` map in
`buildSrc/src/main/groovy/multiloader-common.gradle`, or it won't reach `mods.toml`.

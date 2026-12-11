<p align="center"><img src="wiki/images/logo.png" alt="AbyssBubbles" width="300"></p>
<h1 align="center">AbyssBubbles  <br>
	<a><img src="https://img.shields.io/badge/Loader-NeoForge%201.21.1-1976d2?style=flat-square&color=orange&logo=curseforge&labelColor=0d1117" alt="NeoForge 1.21.1"></a>
	<a><img src="https://img.shields.io/badge/Loader-Forge%201.20.1-1976d2?style=flat-square&color=orange&logo=curseforge&labelColor=0d1117" alt="Forge 1.20.1"></a>
	<br><br>
</h1>
<br>

Shows chat messages as speech bubbles above players' heads. Each player can style their own bubble (colors,
height, spacing, hide nametag while talking) and share the style with an export string. Server staff choose who gets
bubbles and who may style them.

Requires [AbyssCore](https://github.com/Gugas749/AbyssCore-MultiLoader). Full documentation is in the
[wiki](https://github.com/Gugas749/AbyssBubbles-MultiLoader/wiki).

---

## Project layout

A [MultiLoader](https://github.com/jaredlll08/MultiLoader-Template) project: one code base, two jars.

| Module     | Minecraft | Loader          | Java | Jar                                     |
|------------|-----------|-----------------|------|-----------------------------------------|
| `common`   | 1.21.1    | (none, vanilla) | 21   | not a mod, compiled into both jars      |
| `neoforge` | 1.21.1    | NeoForge 21.1   | 21   | `abyssbubbles-neoforge-1.21.1-<v>.jar`  |
| `forge`    | 1.20.1    | Forge 47        | 17   | `abyssbubbles-forge-1.20.1-<v>.jar`     |

Almost all the code lives in `common`. Each loader module **recompiles the common sources** against its own
Minecraft version, so common code must only use APIs that exist (with the same names) in both 1.20.1 and
1.21.1, and Java 17 syntax. What differs lives in the loader modules:

- **Events** (chat, commands, player tracking, rendering, nametags) - `NeoForgeEventListeners` / `ForgeEventListeners`
  (+ the `*ClientEventListeners`), which call into common.
- **Services** (`platform/Services`, `platform/ClientServices`, registered in `META-INF/services`):
  - `IConfigHelper` - the server config (`ModConfigSpec` / `ForgeConfigSpec`)
  - `IPlayerDataHelper` - where each player's bubble config is saved (data attachment / persistent NBT)
  - `IBubbleRenderHelper` - vertex building and the 1.20.1 billboard flip
- **Networking** goes through AbyssCore's loader-neutral `AbyssNetworking` API, so it's all in common.

## Building

AbyssCore must be in your local Maven repo first (`publishToMavenLocal` in the AbyssCore project).
The version is `abysscore_version` in `gradle.properties`.

```
./gradlew build
```

Jars end up in `neoforge/build/libs` and `forge/build/libs` (the Forge one is reobfuscated to SRG names,
as Forge 1.20.1 needs).

There is no Fabric version: AbyssCore, a required dependency, has no Fabric version.

---

## License

[BSD 3-Clause License](LICENSE) - (c) 2026 Gugas749

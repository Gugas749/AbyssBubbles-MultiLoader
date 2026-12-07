<p align="center"><img src="images/logo.png" alt="AbyssBubbles" width="220"></p>

# AbyssBubbles - Wiki

> AbyssBubbles **0.0.4** · NeoForge 1.21.1 · Forge 1.20.1 · requires [AbyssCore](https://github.com/Gugas749/AbyssCore-MultiLoader/wiki)

AbyssBubbles shows what players type in chat as **speech bubbles above their heads**. Each player can choose
their own bubble colors, height and spacing in a settings screen, and copy their style to someone else with
an export string.

<img src="images/bubbles-custom-style.png" alt="Purple chat bubbles above a player" width="720">

This wiki is for **players**, **server owners** and **developers**.

**The main idea:** server staff decide **who** gets bubbles and who may style them (two permissions per
player). Players with access decide **how** their bubbles look. Server owners set the limits and defaults in the
server config.

---

## At a glance

| | |
|---|---|
| **What it adds** | Chat bubbles above players, a per-player settings screen, the `/bubble` command |
| **Loaders** | NeoForge 1.21.1 (Java 21), Forge 1.20.1 (Java 17). No Fabric build. |
| **Required** | [AbyssCore](https://github.com/Gugas749/AbyssCore-MultiLoader/wiki) (any version from 0.1.0), and GeckoLib, which AbyssCore needs |
| **Optional** | None |
| **Sides** | Install on **both** the server and every client |
| **Items, blocks, mobs** | None. The mod only changes how chat is shown. |
| **Languages** | English (`en_us`), Brazilian Portuguese (`pt_br`) |
| **License** | BSD 3-Clause |

> **Bubbles are off for everyone at first.** A new player has no bubble until staff run
> `/bubble grant usage <player>`. See [Installation and getting started](Installation-and-Getting-Started).

---

## Contents

1. [Installation and getting started](Installation-and-Getting-Started)
2. [Chat bubbles: how they work](Chat-Bubbles)
3. [Bubble settings screen](Bubble-Settings-Screen): colors, layout, import and export
4. [Commands and permissions](Commands-and-Permissions)
5. [Server config](Server-Config): every option and its default
6. [Compatibility, FAQ and known issues](Compatibility-FAQ-and-Known-Issues)
7. [For developers](For-Developers): packets, storage, building from source
8. [Changelog](Changelog)

---

## Other Abyss mods

- [AbyssCore](https://github.com/Gugas749/AbyssCore-MultiLoader/wiki): the shared library every Abyss mod needs.
  AbyssBubbles uses its permission levels, networking, command registrar and GUI toolkit.

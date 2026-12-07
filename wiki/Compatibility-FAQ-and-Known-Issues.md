# Compatibility, FAQ and known issues

## Compatibility

| With | Status |
|---|---|
| **AbyssCore** | Required. Any version from 0.1.0 works. Server and clients must run the **same** AbyssCore version. |
| **Other Abyss mods** | Work together. They share AbyssCore's MODERATOR/ADMIN levels. |
| **Fabric / Quilt** | Not supported. AbyssCore has no Fabric version, so AbyssBubbles has none either. |
| **Server-only or client-only install** | Not supported. Both sides need the mod. |
| **Chat mods (filters, mutes, channels, formatting)** | Bubbles show the **raw** text the player typed, before other mods change it. Bubbles also show for messages another mod **cancelled**, see [known issues](#known-issues). |
| **Resource packs** | The bubble texture and all text can be changed, see below. |
| **Shader packs (Iris / Oculus / OptiFine)** | Not tested. Bubbles use vanilla's translucent entity rendering, so most shader packs should draw them. |
| **Other nametag mods** | "Hide nametag while talking" uses the loader's nametag event. A mod that draws its own nametag outside that event will still show it. |

### Resource packs

The bubble is drawn from one 64 × 64 texture, `assets/abyssbubbles/textures/allparts.png`:

<img src="images/allparts.png" alt="allparts.png (white parts on a transparent background)" width="128" style="background:#444">

| Part | Position (x, y) | Size | Tinted with |
|---|---|---|---|
| Bubble border (9-slice, 7 px corners) | 0, 0 | 48 × 32 | Border color |
| Bubble background (9-slice, 7 px corners) | 0, 32 | 48 × 32 | Background color |
| Arrow border | 48, 0 | 12 × 7 | Border color |
| Arrow background | 48, 7 | 12 × 7 | Background color |

Keep the parts **white** (or grey; the shadow is translucent white): the game multiplies them by each player's colors. Any other color would tint
every player's bubble.

Text is in `assets/abyssbubbles/lang/en_us.json` and `pt_br.json`.

## FAQ

**I installed the mod but nothing happens when I chat.**
Bubbles are off until staff grant them. Run `/bubble grant usage <player>` (or `config`). This applies to OPs too.
See [Installation and getting started](Installation-and-Getting-Started#first-time-setup-server-owners).

**I can't see my own bubble.**
Your own bubbles are hidden in first person. Press `F5` to see them.

**I'm OP but `/bubble screen` says I don't have permission.**
OP lets you *grant* permissions, it doesn't give them. Run `/bubble grant config <your name>`.

**I pressed Save and got "Only operators can change bubble settings on this server."**
The server has `only_ops_can_change = true`, and you aren't OP. Ask staff.

**Can players see `/msg` or `/tell` messages as bubbles?**
No. Only normal chat makes bubbles.

**Can I make the bubble transparent?**
Not yet. Colors are always fully opaque.

**How do I give the same style to everyone?**
Set your style, press **Export**, and send the string to the others; they paste it and press **Import**, then
**Save**. To change the starting values for new players, edit `bubble_offset`, `bubble_spacing` and `hide_nametag`
in the [server config](Server-Config). The colors' defaults (white, black border, black text) can't be changed in
the config.

**How far away can people see my bubbles?**
As far as they can see you: the server sends bubbles to the players tracking you, which depends on the server's
entity view distance.

**Do bubbles show for players who are not on screen?**
No. They only show above player models being drawn.

**Can I turn bubbles off on my client only?**
Not yet. Staff can turn off a player's bubbles with `/bubble revoke usage <player>`.

## Known issues

| Issue | Workaround |
|---|---|
| Messages that another mod **cancelled** (mute plugins, chat filters, anti-spam) still appear as bubbles to nearby players. | Revoke **usage** from muted players. |
| Grant/revoke only work on online players. | Run them when the player is online. |
| Bubble permissions are AbyssBubbles' own, not AbyssCore's permission system. Moving them into AbyssCore is planned. | |

# NewYearNexus

**Permanent New Year Plugin — Full Christmas World.**

V1.4 adds a Christmas quests GUI and targets broad Bukkit/Spigot API compatibility.

## Compatibility target
- Minecraft 1.16.5 — Java 16 runtime
- Minecraft 1.19.x — Java 17 runtime
- Spigot 1.20.1–1.20.4 — Java 17 runtime
- Paper 1.20.1–1.20.4 — Java 21 recommended by PaperMC
- Minecraft 1.20.5–1.21.x — Java 21 runtime
- Minecraft 26.1+ including 26.2 — Java 25 runtime

The plugin is compiled to Java 16 bytecode against the Spigot 1.16.5 API and declares API version 1.16. The newer targets still require real server-side testing before being advertised as fully verified. Always follow the Java requirement of your exact server software; Paper's recommendation can differ from Spigot's.

## Features
- Configurable snowfall in selected worlds
- Decorative Christmas tree with ornaments
- Countdown to New Year with configurable timezone
- New Year broadcast and fireworks
- Santa villager NPC with daily gifts
- Daily snowball quest with emerald reward
- Festive bell/chime melody, toggleable by each player
- Armenian, English and Russian messages
- Christmas Quests inventory GUI with quest progress and music control

## Commands
| Command | Description | Permission |
|---|---|---|
| /nynexus | Plugin information | — |
| /nynexus countdown | Show countdown | — |
| /nynexus quests | Open Christmas Quests GUI | — |
| /nynexus mission | Open quest GUI | — |
| /nynexus tree | Create decorated tree | newyearnexus.tree |
| /nynexus santa | Spawn Santa | newyearnexus.admin |
| /nynexus music | Toggle festive melody | — |
| /nynexus language hy\|en\|ru | Change messages language | newyearnexus.admin |
| /nynexus timezone Asia/Yerevan | Set timezone | newyearnexus.admin |
| /nynexus reload | Reload config and effects | newyearnexus.admin |

## Build
Run `mvn clean package`. The output JAR is in `target/`. GitHub Actions builds on Java 16, 17, 21 and 25.
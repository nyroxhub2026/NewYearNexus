# NewYearNexus

**Permanent New Year Plugin — Full Christmas World.**

NewYearNexus brings a festive Christmas and New Year atmosphere to your Minecraft server all year round.

## V1.2 features
- Permanent configurable snowfall in selected worlds
- Decorative Christmas tree creation with /nynexus tree
- Live countdown to 2027-01-01 00:00 in the configured time zone
- /nynexus countdown displays days, hours, minutes and seconds
- Automatic New Year announcement and configurable firework bursts
- Safe tree placement: existing blocks and builds are never overwritten
- Editable messages and settings
- /nynexus reload reloads the configuration and restarts effects
- GitHub Actions builds and uploads the plugin JAR

## Requirements
- Minecraft server: Spigot or Paper 1.20.1+
- Java 17 or newer
- Maven 3.9+ for local development

The project compiles against Spigot API 1.20.1 and targets Java 17 bytecode. Newer server versions should be tested before being advertised as fully supported.

## Commands
| Command | Description | Permission |
|---|---|---|
| /nynexus | Show plugin information | — |
| /nynexus about | Show plugin information | — |
| /nynexus countdown | Show the live New Year countdown | — |
| /nynexus tree | Create a decorative Christmas tree | newyearnexus.tree |
| /nynexus reload | Reload configuration and effects | newyearnexus.admin |

Both permissions default to operators.

## Countdown and fireworks
The default target is 2027-01-01 00:00:00 in the Asia/Yerevan time zone. Change countdown.target and countdown.timezone in config.yml to customize it. After the celebration, countdown.completed is set to true to prevent repeat fireworks after a restart. Set it to false when configuring a new target.

Fireworks can be disabled with fireworks.enabled: false. fireworks.bursts controls the number of modest bursts per online player.

## Snowfall
Set settings.enabled and holiday.snowfall.enabled to true. Under holiday.snowfall.worlds, list the exact world names where snowfall should appear. Particle amount is limited to 1–100.

## Build
Run mvn clean package. The JAR is created in target/.

## Planned features
- Advent Calendar and daily surprises
- Santa missions and holiday rewards
- More configurable Christmas world decorations

## License
License information will be added before the first public release.

# NewYearNexus

**Permanent New Year Plugin — Full Christmas World.**

NewYearNexus brings a festive Christmas and New Year atmosphere to your Minecraft server all year round.

## V1.1 features

- Permanent configurable snowfall in selected worlds
- Decorative Christmas tree creation with /nynexus tree
- Safe tree placement: existing blocks and builds are never overwritten
- Editable messages and snowfall settings
- /nynexus reload reloads the configuration and restarts effects
- GitHub Actions workflow builds and uploads the plugin JAR

## Requirements

- Minecraft server: Spigot or Paper 1.20.1+
- Java 17 or newer (use the Java version required by your Minecraft server)
- Maven 3.9+ for local development

The project compiles against Spigot API 1.20.1 and targets Java 17 bytecode. Newer server versions should be tested before being advertised as fully supported.

## Commands

| Command | Description | Permission |
|---|---|---|
| /nynexus | Show plugin information | — |
| /nynexus about | Show plugin information | — |
| /nynexus tree | Create a decorative Christmas tree in front of you | newyearnexus.tree |
| /nynexus reload | Reload configuration and effects | newyearnexus.admin |

Both permissions default to operators.

## Snowfall configuration

Edit config.yml. Set settings.enabled and holiday.snowfall.enabled to true. Under holiday.snowfall.worlds, list the exact world names where snowfall should appear. The particle amount is limited to 1–100.

## Build

Run: mvn clean package

The JAR is created in the target/ directory.

## Planned features

- New Year countdown and celebration
- Advent Calendar and daily surprises
- Santa missions and holiday rewards
- More configurable Christmas world decorations

## License

License information will be added before the first public release.

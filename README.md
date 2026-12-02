# NewYearNexus

**A permanent Christmas and New Year experience for Minecraft servers.**

NewYearNexus is a configurable Spigot/Paper plugin focused on bringing a festive world atmosphere to your server all year round.

## Current foundation

- Configurable plugin settings and messages
- Main command: `/nynexus`
- Reload command: `/nynexus reload`
- Maven build
- GitHub Actions workflow that builds and uploads the plugin JAR

## Requirements

- Minecraft server: Spigot or Paper 1.20.1+
- Java 17 or newer (use the Java version required by your Minecraft server)
- Maven 3.9+ for local development

The project currently compiles against Spigot API 1.20.1 and targets Java 17 bytecode. Newer server versions should be tested before being advertised as fully supported.

## Build

```bash
mvn clean package
```

The JAR is created in the `target/` directory.

## Commands

| Command | Description | Permission |
|---|---|---|
| `/nynexus` | Show plugin information | — |
| `/nynexus about` | Show plugin information | — |
| `/nynexus reload` | Reload configuration | `newyearnexus.admin` |

## Planned features

- Shared Living Christmas Tree
- Advent Calendar and daily surprises
- Configurable snowfall zones
- New Year countdown and celebration
- Santa missions and holiday rewards

## License

License information will be added before the first public release.

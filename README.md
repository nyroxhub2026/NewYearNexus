# NewYearNexus

**Permanent New Year Plugin — Full Christmas World.**

NewYearNexus adds a year-round Christmas atmosphere, Santa gifts, daily missions, an original note-block New Year melody, snowfall and a live countdown.

## V1.3 features
- Permanent configurable snowfall in selected worlds
- Decorative Christmas tree with colorful ornaments
- Live countdown to 2027-01-01 in a configurable time zone
- New Year broadcast and fireworks
- Santa Claus villager NPC with one daily gift per player
- Daily snowball mission: collect the configured number of snowballs for 3 emeralds
- Original festive bell/chime melody; each player can toggle it
- Armenian, English and Russian message translations
- Time zone can be changed independently of the language
- GitHub Actions builds and uploads the plugin JAR

## Requirements
- Spigot or Paper 1.20.1+
- Java 17+

## Commands
| Command | Description | Permission |
|---|---|---|
| /nynexus | Plugin information | — |
| /nynexus countdown | Show countdown | — |
| /nynexus tree | Create a decorated tree | newyearnexus.tree |
| /nynexus santa | Spawn Santa beside you | newyearnexus.admin |
| /nynexus music | Toggle the original festive melody | — |
| /nynexus mission | Show daily snowball mission progress | — |
| /nynexus language hy\|en\|ru | Change plugin message language | newyearnexus.admin |
| /nynexus timezone Asia/Yerevan | Change countdown and daily reset time zone | newyearnexus.admin |
| /nynexus reload | Reload config and effects | newyearnexus.admin |

## Configuration
- `settings.language`: `hy`, `en`, or `ru`
- `countdown.timezone`: any valid Java time-zone ID, e.g. `Asia/Yerevan`, `Europe/Moscow`, `America/New_York`
- `music.enabled`, `music.volume`, and `music.note-interval-ticks` control the original note-block melody
- `missions.snowball-goal` sets the daily mission target
- All player-facing messages are under `messages.translations`

The melody is an original sequence played with Minecraft bell and chime sounds, not a recording of a copyrighted commercial song.

## Build
Run `mvn clean package`. The JAR is created in `target/`.

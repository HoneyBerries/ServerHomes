# ServerHomes

Named homes for [Paper](https://papermc.io) and [Folia](https://papermc.io/software/folia) 26.3, stored in SQLite.

| Command                       | Permission               | Description                          |
|-------------------------------|--------------------------|--------------------------------------|
| `/sethome <name>`             | `serverhomes.sethome`    | Save your location as a home.        |
| `/home <name>`                | `serverhomes.home`       | Teleport to a home.                  |
| `/delhome <name>`             | `serverhomes.delhome`    | Delete a home.                       |
| `/renamehome <name> <new>`    | `serverhomes.renamehome` | Rename a home.                       |
| `/homes`                      | `serverhomes.homes`      | List your homes.                     |

All of the above are for players only and default to everyone. `serverhomes.unlimited` (default: op) ignores the home limit.

## Good to know

- Home names are 1-32 characters: letters, numbers, `-` and `_`. They are not case-sensitive, and are saved in lowercase (`/sethome Base` and `/home base` refer to the same home).
- Running `/sethome` with a name you already use moves that home to where you are standing. This works even when you are at your home limit.
- Homes remember their world. `/home` can only teleport you to a world that is currently loaded.
- Home names are suggested as you type.

## Configuration

`plugins/ServerHomes/config.yml` is created on first start:

```yaml
max-homes: 5   # -1 for unlimited
```

There is no reload command, so restart the server after editing the file.

Homes live in `plugins/ServerHomes/homes.db`. The SQLite driver is bundled in the jar.

## Build

Requires JDK 25. The Gradle wrapper is included:

```
./gradlew build
```

The jar is written to `build/libs/ServerHomes-<version>.jar`. The version comes from `plugin_version` in `gradle.properties`.

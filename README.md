# No FOV Effects
**[A papermc plugin]**

_Requires packetevents_

[Modrinth](https://modrinth.com/plugin/no-fov-effects) | [Hangar](https://hangar.papermc.io/Lumen_Fire/No-FOV-Effects)

Normally, giving players immense speed or slowness on your server makes their FOV warp into almost unplayability. 
While players can turn off FOV effects client side, this makes it difficult to tell when they are sprinting.
This plugin allows you to give players immense speed or slowness without client side effort, warping their FOV, or making it difficult to tell when you are sprinting.
The FOV is configurably warped when sprinting, but is never warped to the point of unusability.

## Features
- Per player FOV modifiers when sprinting
- MySQL, MariaDB, PostgreSQL, or SQLite (default) storage for per-player sprint FOV modifiers
- Configurable messages with minimessage support
- Full permissions
- Dialog GUI for player editing sprint FOV modifiers
- Brigadier for enhanced tab completion in commands

## Commands
### /nofoveffects
The main plugin command

| Command Node          | Description               | Permission           |
|:----------------------|:--------------------------|:---------------------|
| /nofoveffects reload  | Reloads the config.       | nofoveffects.reload  |
| /nofoveffects version | Shows the plugin version. | nofoveffects.version |

### /sprint-modifier
The player command for configuring their FOV modifier when they sprint.

| Command Node                | Description                                                                        | Permission                   |
|:----------------------------|:-----------------------------------------------------------------------------------|:-----------------------------|
| /sprint-modifier            | Opens the dialog to set your sprint FOV modifier.                                  | nofoveffects.sprint-modifier |
| /sprint-modifier none       | Sets your sprint FOV modifier to none.                                             | nofoveffects.sprint-modifier |
| /sprint-modifier <modifier> | Sets your sprint modifier to the value you specify. Higher values are less warped. | nofoveffects.sprint-modifier |

## Config
The config.yml file for the plugin.
```yaml 
# The default value for players' FOV to be modified with when they sprint
default-sprint-fov-modifier: 0.07
# Changes to the database require a server restart
database:
  # Either SQLITE, MYSQL, MARIADB or POSTGRES
  type: SQLITE

  # Not used in SQLITE
  # You must configure these if using POSTGRES, MYSQL, or MARIADB
  url: localhost:3306/database
  username: root
  password: password
# Messages support minimessage (see https://docs.papermc.io/adventure/minimessage/format/)
messages:
  reload: <green>Reloaded NoFOVEffects
  version: <green>Running version <version> of NoFOVEffects
  sprint-modifier: <green>Set sprint FOV modifier to <modifier>
  ```
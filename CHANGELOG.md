# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

## [3.9.2] - 2026-12-31

### Changed

- The 26.4 jar needs Minecraft 26.4.1 and NeoForge 26.4.1.4-beta or newer. On Minecraft 26.4, stay on 3.9.1

### Fixed

- Joining a world no longer crashes on NeoForge 26.4.1.4-beta or newer

## [3.9.1] - 2026-12-28

### Fixed

- The camera rolls again on 1.21.1 with Figura installed, instead of staying level while wearing an avatar that has a script

## [3.9.0] - 2026-12-12

### Added

- Minecraft 26.4 support, on NeoForge 26.4.0.21-beta or newer

## [3.8.2] - 2026-11-20

### Fixed

- Flight keys keep working while Shift, Ctrl or Alt is held, instead of cutting out and sometimes staying held after being let go
- A flight key bound to Shift, Ctrl or Alt works

## [3.8.1] - 2026-11-19

### Fixed

- A flight key bound to a mouse button no longer stays held when let go outside of flight, which kept the camera rolling on the next flight
- A flight key bound to a mouse button works when already held at takeoff, instead of needing a fresh click

## [3.8.0] - 2026-11-16

### Added

- Thrust While Disabled option, off by default. When on, thrusting keeps working while the mod is turned off, so you can fly with the vanilla controls and still thrust

### Fixed

- The Kinetic Damage Type description is about wall damage instead of a copy of the Activation Behaviour one
- The Spanish Insta-kill description shows its option name in bold instead of a stray "l"

## [3.7.5] - 2026-11-12

### Added

- Operator Bypass server setting (`operatorBypass`), off by default. When on, level 2 operators and players with the `do_a_barrel_roll.ignore_config` permission ignore `allowThrusting` and `forceEnabled`. Upstream documented this bypass but never applied it

### Changed

- Each jar requires the oldest NeoForge build it has been checked against: 21.1.217, 21.11.45, 26.1.0.19-beta, 26.2.0.76 and 26.3.0.12-beta
- The forced install kick message names Do Another Barrel Roll instead of upstream's Fabric release

### Fixed

- Thrust works when the thrust key is already held as you take off, instead of needing a fresh press mid-flight
- Thrust no longer fires on its own at the start of a flight after landing with the thrust key held
- Server tab changes made from the main menu are saved instead of being lost when the game closes
- The installed timeout slider starts at 1, since a value of 0 was rejected by servers and reset the whole server config when saved
- Roll sync and Server tab changes are no longer dropped while the server re-sends its config, and a player who already passed the forced install check is not kicked over a slow reply to a re-send
- A player who leaves before the forced install check no longer gets a kick fired at their closed connection
- The installed timeout description says ticks rather than seconds

## [3.7.4] - 2026-09-09

### Added

- Minecraft 1.21.11, 26.1 and 26.2 support alongside 1.21.1, with the 26.1 jar covering 26.1, 26.1.1 and 26.1.2
- Minecraft 26.3 support, added to this version on 2026-09-23

### Changed

- The F3 roll readout is its own line from 1.21.11 on, since the debug screen there can only add lines rather than change vanilla's facing line
- On 26.3, jumps made in lava no longer count towards triple jump or hybrid activation, matching vanilla refusing to glide in lava
- On 26.3, default keybinds use the new SDL3 key codes, and binds already saved in options.txt carry over
- The 1.21.1 jar no longer requires NeoForge 21.1.249 or newer
- The mod list's homepage button opens the Modrinth page instead of GitHub
- The mod ships its own icon rather than the one inherited from upstream

## [3.7.3] - 2026-09-03

First release of the native NeoForge port, forked from Do a Barrel Roll 3.7.3.

### Changed

- The config screen opens from the Config button in NeoForge's mod list, and YACL stays optional
- Camera roll, the crosshair widgets, the Peppy overlay and the F3 roll readout run on NeoForge events instead of mixins
- Kinetic damage goes through NeoForge's incoming damage event rather than rewriting a local inside `LivingEntity.travel`
- Flight keybinds use NeoForge key conflict contexts, so yaw on A and D no longer shows as conflicting with strafing
- The permission nodes `do_a_barrel_roll.configure` and `do_a_barrel_roll.ignore_config` are registered with NeoForge's permission API
- The serverbound roll packet moved to `do_a_barrel_roll:roll_sync_c2s`, since NeoForge allows one payload per channel id rather than one per direction
- Lang files are JSON rather than YAML

### Removed

- Fabric API, Forgified Fabric API, CICADA, Mod Menu and the Fabric permissions API, with nothing in their place
- Controller support, since upstream's Controlify integration is a Fabric entrypoint and was already missing from its NeoForge build

[Unreleased]: https://github.com/aspctt/do-a-barrel-roll-neoforge/compare/3.9.2...HEAD
[3.9.2]: https://github.com/aspctt/do-a-barrel-roll-neoforge/compare/3.9.1...3.9.2
[3.9.1]: https://github.com/aspctt/do-a-barrel-roll-neoforge/compare/3.9.0...3.9.1
[3.9.0]: https://github.com/aspctt/do-a-barrel-roll-neoforge/compare/3.8.2...3.9.0
[3.8.2]: https://github.com/aspctt/do-a-barrel-roll-neoforge/compare/3.8.1...3.8.2
[3.8.1]: https://github.com/aspctt/do-a-barrel-roll-neoforge/compare/3.8.0...3.8.1
[3.8.0]: https://github.com/aspctt/do-a-barrel-roll-neoforge/compare/3.7.5...3.8.0
[3.7.5]: https://github.com/aspctt/do-a-barrel-roll-neoforge/compare/3.7.4...3.7.5
[3.7.4]: https://github.com/aspctt/do-a-barrel-roll-neoforge/compare/3.7.3...3.7.4
[3.7.3]: https://github.com/aspctt/do-a-barrel-roll-neoforge/releases/tag/3.7.3

# Structure Block Unlimiter

[![Minecraft](https://img.shields.io/badge/Minecraft-1.21--26.3-green.svg?style=for-the-badge)](https://www.minecraft.net)
[![Modloader](https://img.shields.io/badge/Modloader-Fabric%20%7C%20NeoForge-blue.svg?style=for-the-badge)](https://fabricmc.net/)
[![Architecture](https://img.shields.io/badge/Multi--loader-Architectury-orange.svg?style=for-the-badge)](https://docs.architectury.dev/)
[![License](https://img.shields.io/badge/License-MIT-lightgrey.svg?style=for-the-badge)](https://opensource.org/licenses/MIT)

A simple, quality-of-life mod that removes the vanilla restrictions on Minecraft's Structure Block, unlocking its true potential for builders, server admins, and creative minds. Now built on **Architectury** for both **Fabric** and **NeoForge** with support from **Minecraft 1.21 up to 26.3** — with **no extra Architectury API runtime dependency** required!

---

## Features

Have you ever tried to save your megastructure, sprawling city, or complex redstone contraption, only to be stopped by the frustrating **48x48x48 block limit**? This mod fixes that and adds powerful tools for on-the-fly manipulation.

- **Fully Configurable Size Limit:** Increases the maximum size and offset per axis from `48` to **`512`** blocks by default (configurable in TOML).
- **Extended Render Distance:** Increases the structure bounding box view distance from `96` to **`256`** blocks by default (configurable).
- **"Re-open Last" Keybind (`G`):** Instantly re-open the GUI of the last Structure Block you interacted with.
- **Dynamic Grid Resizing (`Up` / `Down` Arrows):** Look in a direction and push/pull the matching face of the bounding box by `1` block (or `5` blocks while holding Shift).
- **Dynamic Grid Shifting (`V`):** Nudge the entire structure area by `1` block (or `5` blocks while holding Shift) in the direction you are looking.
- **Strict Mode Preserved (1.21.5+):** Properly forwards the vanilla `strict` placement flag in custom packets.
- **Client + Server:** Required on both the client and the server.
- **Lightweight & Vanilla-Friendly:** No new blocks or items. Zero extra runtime dependencies on NeoForge; Fabric only requires Fabric API.

---

## Supported Versions

Built with **Architectury Plugin 3.5**, **Architectury Loom 1.17** (`loom` for remapped 1.21.x, `loom-no-remap` for unobfuscated 26.x), and **Gradle 9.7**:

| Build Target | Supported Minecraft Versions | Loaders | Java |
| --- | --- | --- | --- |
| `26.3` | `26.3` | Fabric, NeoForge | 25 |
| `26.2` | `26.2` | Fabric, NeoForge | 25 |
| `26.1.2` | `26.1` – `26.1.2` | Fabric, NeoForge | 25 |
| `1.21.11` | `1.21.11` | Fabric, NeoForge | 21 |
| `1.21.10` | `1.21.9` – `1.21.10` | Fabric, NeoForge | 21 |
| `1.21.8` | `1.21.6` – `1.21.8` | Fabric, NeoForge | 21 |
| `1.21.5` | `1.21.5` | Fabric, NeoForge | 21 |
| `1.21.4` | `1.21.2` – `1.21.4` | Fabric, NeoForge | 21 |
| `1.21.1` | `1.21` – `1.21.1` | Fabric, NeoForge | 21 |

---

## Configuration

After launching the game once, a config file is created at `config/structure_block_unlimiter-common.toml` (identical format on both Fabric and NeoForge, preserving existing configs from 1.x):

```toml
["Structure Block Settings"]
# The maximum size (per axis) that a Structure Block can save or load.
# Vanilla default is 48.
# Default: 512
# Range: >= 1
max_structure_size = 512

# The distance in blocks from which the structure's bounding box is visible.
# Vanilla default is 96.
# Default: 256
# Range: >= 16
render_distance = 256
```

All keybinds can be changed in the standard Minecraft Controls menu under **"Structure Block Unlimiter"**.

---

## Installation

Install the matching `.jar` for your loader and Minecraft version on **both the client and the server**:

- **Fabric:** Requires [Fabric Loader](https://fabricmc.net/) and [Fabric API](https://modrinth.com/mod/fabric-api).
- **NeoForge:** Requires [NeoForge](https://neoforged.net/). No extra library dependencies required.

---

## Project Structure & Building

```text
common/    Shared mod logic, config, networking payloads, and mixins
fabric/    Fabric loader entrypoint, networking & keybind bindings
neoforge/  NeoForge loader entrypoint, networking & keybind bindings
versions/  Per-version dependency and compatibility range definitions
```

Build a single target version:

```bash
./gradlew :fabric:build :neoforge:build -PmcVersion=26.3
```

Build all release targets (1.21.1 through 26.3):

```bash
./gradlew buildAll
```

---

## License

Licensed under the [MIT License](LICENSE). You are welcome to include this mod in any modpack!

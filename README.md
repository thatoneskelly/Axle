# Axle — Minecraft 1.2.5

Axle is a Forge/ModLoader mod for **Minecraft 1.2.5**. It expands vanilla wood, stair and slab behaviour, adds matching wooden and wool building blocks, and provides targeted compatibility with selected legacy mods.

Axle is designed around existing Minecraft building rules: block facing, placement side, hit position, metadata, drops and material properties are retained where applicable. New block variants use the vanilla or provider-mod textures; Axle does not require a separate resource pack.

## Installation requirement

Axle requires **both** the Forge mod and the companion Minecraft JAR modification. Download both from the [Axle 1.1.0 release](https://github.com/thatoneskelly/Axle/releases/tag/Axle_1.1.0). The JAR modification must be applied by a launcher that supports modifying the Minecraft JAR; it is not another file to put in the `mods` folder.

## What Axle adds

### Directional logs

The vanilla oak, spruce, birch and jungle logs can be placed along the horizontal X or Z axis using the face used for placement. Their wood species metadata is preserved. Normal vertical logs remain supported.

### Dynamic stairs

Vanilla stair blocks gain neighbour-based straight, inner-corner and outer-corner shapes. Placement retains the player's horizontal facing and uses the clicked face and hit position to determine whether the stair is upright or upside down.

Axle also adds:

- Spruce, birch and jungle wooden stairs.
- Stairs for all 16 wool colours.
- Five optional RedPower World stone stair types: Marble, Basalt, Marble Brick, Basalt Cobblestone and Basalt Brick.

The RedPower stairs are Axle-owned blocks. RedPower's original stone blocks are not replaced.

### Slabs and mixed double slabs

Axle adds wooden slabs for oak, spruce, birch and jungle, plus single and double slab variants for all 16 wool colours. It also improves placement of vanilla single slabs so the clicked face and hit height select the lower or upper half.

When RedPower World is installed, Axle adds single and double slabs for the same five stone materials used by its RedPower stairs.

The mixed double-slab system supports the six standard vanilla slab materials, four Axle wood types, 16 wool colours and five RedPower stone materials. Different supported types can form one double slab. Each half retains its own material and texture, and breaking the block returns the corresponding single slabs. This includes cross-family combinations between vanilla, Axle wood, wool and RedPower stone slabs.

## Other implementations

- **Block registration and IDs:** Axle validates its block allocations against the active registries. On a new configuration, it selects free IDs after the final registry checks and saves them in `config/Axle.cfg`. Saved assignments are reused rather than silently moved.
- **Recipes and names:** Axle adds recipes for its wooden, wool and optional RedPower stairs/slabs, and registers separate names for metadata variants. The legacy petrified oak slab is named `Petrified Oak Slab` and its crafting recipe is removed.
- **NEI support:** an optional NEI integration cleans up the displayed slab variants. NEI is not required to run Axle.
- **Renderers:** dedicated renderers handle directional logs, dynamic stairs and mixed double slabs. Mixed halves are rendered using the appropriate texture atlas for each material.

## Optional compatibility

Axle detects these mods only when present and keeps their classes out of Axle's required startup dependencies:

- **TreeCapitator:** keeps the directional-log renderer compatible with its `BlockTree` replacement of the vanilla log block.
- **IndustrialCraft 2 (IC2):** directional-log rendering for IC2 rubberwood and supported treetap interactions.
- **RedPower World:** directional RedPower rubberwood logs and Axle-owned RedPower stone stairs/slabs.
- **Thaumcraft:** directional custom-wood logs and the associated fuel-handler integration.
- **Not Enough Items (NEI):** optional inventory-list filtering.

These are targeted integrations, not a general third-party block conversion system.

## Requirements

- Minecraft **1.2.5**.
- Minecraft Forge **3.4.9.171** with FML **2.2.106.176**.
- Java 8-compatible runtime; the release uses Java 8 bytecode.
- Prism Launcher or another launcher capable of applying a Minecraft JAR modification ZIP.

The following mods are optional and only needed for their corresponding compatibility features: TreeCapitator, IC2, RedPower 2 World, Thaumcraft and NEI.

## Installation

1. **Back up or duplicate your instance.** Keep your original instance and world safe.
2. Apply `Axle-1.2.5-Prism-JAR-Mod-1.1.0.zip` using your launcher's JAR Mod / Minecraft JAR modification feature. In Prism Launcher, this is available from the instance's **Edit → Version** page.
3. Put `Axle-1.2.5-Forge-1.1.0.jar` in the instance's `mods` folder.
4. Launch the instance and check that Axle loads successfully.

The Prism ZIP is a Minecraft JAR modification, **not** a Forge mod. Do not put it in the `mods` folder. The Forge JAR and Prism ZIP are both available from the [1.1.0 release page](https://github.com/thatoneskelly/Axle/releases/tag/Axle_1.1.0).

## Configuration and existing worlds

Axle creates `config/Axle.cfg` when it first runs. It records block IDs selected for the installation and any optional RedPower blocks. **Keep this file with the world and do not delete or casually edit it.** Changing block IDs is not a world migration; changing saved IDs can make existing blocks appear as different blocks or disappear.

When moving a world to another instance, move its matching `config/Axle.cfg` as well. Back up the world and configuration before changing mod lists or IDs.

## Small disclaimers

- Mixed slabs support the vanilla and Axle slab families listed above; arbitrary third-party slabs are not automatically supported.
- Axle does not include a resource pack or new block textures.
- With OptiFine HD C6, set `ofNaturalTextures:false` in `optionsof.txt` to prevent Natural Textures from interfering with directional-log texture rotation.

## Source code and release contents

The repository includes the [recovered Axle 1.1.0 source tree](source/1.1.0/), which can be browsed directly on GitHub. The same source package is available as `Axle-1.2.5-Source-1.1.0.zip` under the release assets.

The Java source was recovered from tested release binaries using CFR 0.152 and then updated for the 1.1.0 maintenance and NEI hotfix. It is **recovered/decompiled source, not the original development workspace**. The source folder includes build scripts, verification tools, documentation and pinned binary inputs. A rebuild requires the matching Minecraft 1.2.5 / Forge 3.4.9.171 target JAR and the actual NEI 1.3.0.1 API when it is not already present in that target. See [the source build instructions](source/1.1.0/docs/BUILDING.md).

The current release contains:

- `Axle-1.2.5-Forge-1.1.0.jar` — Forge mod.
- `Axle-1.2.5-Prism-JAR-Mod-1.1.0.zip` — companion Minecraft JAR modification.
- `Axle-1.2.5-Source-1.1.0.zip` — recovered source and build materials.
- `SHA256SUMS.txt` — release asset checksums.

No project licence has been granted. See [LICENSE-STATUS.md](LICENSE-STATUS.md) before reusing or redistributing project files.

## Project notes

This project's code was created with extensive assistance from AI. None of the artwork, models, textures or other assets are AI-generated. AI-assisted code has been reviewed and tested throughout development; see the source documentation for recovery and verification limitations.

# Axle 1.0.0 — Minecraft 1.2.5

Axle is a Forge/ModLoader mod for **Minecraft 1.2.5**. It expands vanilla wood, stair and slab behaviour, adds matching wooden and wool building blocks, and provides targeted compatibility with selected legacy mods.

Axle is designed around existing Minecraft building rules: block facing, placement side, hit position, metadata, drops and material properties are retained where applicable. New block variants use the vanilla or provider-mod textures; Axle does not require a separate resource pack.

## Downloads

A normal installation requires **both** files below:

| File | Purpose |
|---|---|
| [Axle Forge JAR](release-assets/Axle-1.2.5-Forge-1.0.0.jar) | Main Axle mod. Install in the instance's `mods` folder. |
| [Axle Prism JAR Mod ZIP](release-assets/Axle-1.2.5-Prism-JAR-Mod-1.0.0.zip) | Applies the vanilla class replacements and targeted compatibility overlays to the instance's Minecraft JAR through Prism Launcher. |

Do not install only one component. Do not install older Axle builds or the old standalone Directional Logs / Corner Stairs prototypes alongside this release.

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

### Wool mining bonus

Using shears on Axle wool stairs, wool single slabs, matching-colour wool double slabs and wool-only mixed double slabs applies a 5× mining-progress multiplier. The vanilla shears item and its normal behaviour are retained. The bonus does not extend to stone/wood mixed slabs or third-party blocks.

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

These are targeted integrations, not a general third-party block conversion system. Axle's wool mining bonus and mixed-slab handling are not applied to arbitrary blocks from other mods.

## Requirements

- Minecraft **1.2.5**.
- Minecraft Forge **3.4.9.171** with FML **2.2.106.176**.
- Java 8-compatible runtime; the release uses Java 8 bytecode.
- Prism Launcher (or a compatible launcher that supports applying a JAR Mod ZIP to the Minecraft JAR) for the supplied Prism patch.

The following mods are optional and only needed for their corresponding compatibility features: TreeCapitator, IC2, RedPower 2 World, Thaumcraft and NEI.

## Installation (Prism Launcher)

The supplied Prism patch is built for the **Poly Legacy base merged Minecraft JAR** identified by this SHA-256:

```text
bfb4d5f9cec2a1f0fdbab46aa05cdc238156f7906c419ee4b4c3fffaa56675ac
```

Do not apply the Prism ZIP to a different base JAR. A mismatched patch can replace classes from an incompatible Minecraft/Forge/modpack build.

1. **Duplicate your instance.** Keep your original instance as a backup.
2. In Prism Launcher, right-click the duplicate and choose **Edit**.
3. Open **Version** and use **Add to Minecraft.jar** (under the advanced/version actions) to apply `Axle-1.2.5-Prism-JAR-Mod-1.0.0.zip`.
4. Open the instance's `mods` folder and put `Axle-1.2.5-Forge-1.0.0.jar` inside it.
5. Launch the instance and check that Axle loads successfully.

Both files must be from the same Axle release. Remove any older Axle Forge JAR or Axle Prism patch before installing 1.0.0. Do not install the historical standalone Directional Logs or Corner Stairs prototypes alongside Axle.

## Configuration and existing worlds

Axle creates `config/Axle.cfg` when it first runs. It records block IDs selected for the installation and any optional RedPower blocks. **Keep this file with the world and do not delete or casually edit it.** Changing block IDs is not a world migration; changing saved IDs can make existing blocks appear as different blocks or disappear.

When moving a world to another instance, move its matching `config/Axle.cfg` as well. Back up the world and configuration before changing mod lists or IDs.

## Known scope limits

- Mixed slabs support the vanilla and Axle slab families listed above; arbitrary third-party slabs are not automatically supported.
- Vertical slabs are not included.
- Axle does not include a resource pack or new block textures.
- With OptiFine HD C6, set `ofNaturalTextures:false` in `optionsof.txt` to prevent Natural Textures from interfering with directional-log texture rotation.
- The supplied Prism patch is tied to the exact base JAR hash listed above; other modpack builds are not confirmed targets.

## Release contents

This GitHub package contains the two 1.0.0 install files and documentation. **Java source is not included in this release package.** A recovered source archive exists separately but is not being presented here as the official buildable source distribution.

No project licence has been selected yet. See [LICENSE-STATUS.md](LICENSE-STATUS.md) before reusing or redistributing project files.

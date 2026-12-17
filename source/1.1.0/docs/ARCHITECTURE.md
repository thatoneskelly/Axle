# Architecture overview

## Startup and registration

`mod_Axle` is the single ModLoader entry point.

1. `load()` reads `config/Axle.cfg` and allocates the three custom renderer IDs.
2. The Prism patch supplies the matching `pp` log and `nr` stair replacements and the modified `amh` vanilla slab class.
3. `modsLoaded()` runs after other mods have registered their blocks. It checks configured block/item IDs against the final registries, registers Axle's own wood/wool content and initializes optional compatibility adapters.
4. Optional adapters use FML mod detection and reflection, so missing third-party mods do not cause eager class-link failures.

## Main code areas

- `AxleConfig` — versioned configuration, ID validation, fixed allocations and first-run automatic allocation.
- `AxleWoodBlocks` / `AxleWoolBlocks` — registration and recipes for the main Axle content families.
- `AxleMixedSlabLogic` / `AxleMixedDoubleSlab` / `AxleMixedSlabRenderer` — ordered material-pair identity, placement, block drops and rendering of mixed halves.
- `CornerStairsLogic` / `CornerStairsPlacement` / `CornerStairsRenderer` — stair placement metadata, neighbour-derived corner shape and rendering.
- `DirectionalLogRenderer` — axis-aware vanilla and supported third-party log rendering.
- `AxleRedPowerStoneSlabs` / `AxleRedPowerStoneStairsCompatibility` — RedPower World source-block resolution and Axle-owned dependent blocks.
- `NEIAxleConfig` — NEI-only inventory presentation adjustments.

## Stable world data

Block IDs and mixed-slab pair codes are part of saved-world compatibility. Existing configurations are validated, not silently rearranged. The mixed-slab mapping preserves historical pair codes and allocates later RedPower pair codes in a separate range. Do not change IDs or pair-code constants without a deliberate world migration plan.

## Release diagnostics

The F3 stair overlay is not part of the 1.0.0 Forge JAR. `CornerStairsDebugState` remains as an inert compatibility holder because the gameplay classes still contain calls to its no-op methods. It does not record placement or neighbour data.

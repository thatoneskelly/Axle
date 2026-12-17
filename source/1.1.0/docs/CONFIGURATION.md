# Configuration

Axle stores its settings in `config/Axle.cfg`. The current format is version 2. A new installation begins in automatic allocation mode; after Axle checks the final block and item registries, it persists the chosen IDs and switches the configuration to fixed mode.

## Important rules

- Back up `config/Axle.cfg` with the world.
- Do not change saved block IDs in an existing world. Axle validates conflicts and fails rather than silently moving saved block IDs.
- The supported Minecraft block/item registry range is 0–4095; Axle validates its configured values against the active registries.
- Optional RedPower stair/slab IDs are saved under `integration.redPower...` keys when RedPower World is installed. Keep these values unchanged as well.
- If a saved ID is occupied or the configuration is malformed, fix the conflict rather than deleting keys to force a new allocation in an existing world.

## Core allocation groups

The core groups are stored using these property keys:

- `block.woodStairs.first`
- `block.woodSingleSlab`
- `block.woodDoubleSlab`
- `block.mixedSlabs.legacy.first`
- `block.mixedSlabs.woodOnly`
- `block.mixedSlabs.woolStone.first`
- `block.mixedSlabs.woolWood.first`
- `block.mixedSlabs.woolOnly.first`
- `block.woolStairs.first`
- `block.woolSingleSlabs.first`
- `block.woolDoubleSlab`

Optional RedPower allocation keys are maintained by its adapters. Let Axle create them; don't guess values manually.

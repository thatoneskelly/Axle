# Compatibility notes

Axle's compatibility layer is intentionally narrow. It detects optional mods, avoids eager references when a provider is absent, and adds only the specific bridges implemented by the corresponding adapter. It does not generally extend Axle's blocks, mechanics or bonuses to unrelated third-party blocks.

Known targeted integrations in the 1.0.0 source:

- **TreeCapitator** — supports the `BlockTree` replacement when it remains a subclass of the patched vanilla `BlockLog` and retains the vanilla log registry ID.
- **IC2** — recognizes IC2 rubberwood for directional-log rendering and preserves the supported tap interactions.
- **RedPower World** — supports rubberwood log orientation and registers Axle-owned stairs/slabs using the five RedPower stone material definitions.
- **Thaumcraft** — supports custom wood log rendering and the registered fuel-handler integration.
- **NEI** — optional inventory display filtering; it is not needed for normal game startup or block behaviour.

The source tree does not apply Axle shears/mining bonuses to third-party blocks. RedPower stone stairs and slabs are Axle-owned blocks registered only when RedPower World is present; RedPower's own source blocks are not replaced.


## Prism class overlays

The standard Axle 1.1.0 Prism JAR Mod ZIP includes six fixed replacement classes for the supported RedPower World 2.0pr5b2, IndustrialCraft 2 1.97 and Thaumcraft 2.1.6d compatibility targets. These overlays are packaged unconditionally. Prism does not inspect the instance's installed mods, and Axle does not dynamically inject or remove these classes at runtime.

The Forge-side integration manager still detects optional providers and only initializes its corresponding gameplay/rendering adapters when those mods are present. The fixed Prism overlays are retained for the project's target modpack. The standard package was also built against the clean Forge client JAR for standalone use; compatibility with arbitrary third-party mod combinations is not promised. Report reproducible conflicts so they can be addressed in a targeted update.

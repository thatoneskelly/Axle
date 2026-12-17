# Prism JAR Mod overlay inventory

The Axle 1.1.0 Prism JAR Mod ZIP contains nine class files:

| Class | Source/build treatment |
|---|---|
| `pp.class` | Axle vanilla log replacement; source in `prism-src/pp.java` |
| `nr.class` | Axle vanilla stair replacement; source in `prism-src/nr.java` |
| `amh.class` | Axle vanilla slab patch; source in `prism-src/amh.java` |
| `ThaumCraftCore.class` | Pinned third-party compatibility overlay |
| `eloraam/world/BlockCustomLog.class` | Pinned third-party compatibility overlay |
| `ic2/common/BlockRubWood.class` | Pinned third-party compatibility overlay |
| `ic2/common/ItemTreetap.class` | Pinned third-party compatibility overlay |
| `ic2/common/ItemTreetapElectric.class` | Pinned third-party compatibility overlay |
| `thaumcraft/world/BlockCustomWood.class` | Pinned third-party compatibility overlay |

The six non-Axle overlays are copied byte-for-byte from the tested 1.0.0 Prism package and hash-verified by the source build. They are not Axle-authored source files and are not decompiled or represented as original source. This keeps the build input tied to the tested compatible versions of those mods.


All six non-Axle overlays are included unconditionally in the standard Prism package. The build does not detect provider availability or generate instance-specific overlay subsets. This is intentional for the project's supported test environments; conflicts with other mod versions can be handled from concrete reports.

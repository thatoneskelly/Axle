# CFR recovery notes

CFR 0.152 recovered all Axle-owned Java source units from the tested 1.0.0 Forge JAR and the three Axle-owned Prism replacement classes. The decompiler did not have the original Minecraft/Forge/NEI dependency classpath while running. The unresolved-class lists it generated were omitted from the top of each source file because they are dependency diagnostics, not Java source; the required compile-time dependencies are documented in `BUILDING.md`.

CFR marked the following methods with `WARNING - Removed try catching itself - possible behaviour change`. These are retained inline in the source and must be checked during the first full compile/source audit:

- `AxleConfig.load`
- `AxleConfig.storeProperties`
- `AxleMixedSlabRenderer.renderWorldBlock`
- `AxleMixedSlabRenderer.renderWorldHalf`
- `AxleMixedSlabRenderer.renderInventoryBlock`
- `AxleMixedSlabRenderer.renderInventoryHalf`
- `AxleRedPowerStoneSlabs.resolveBlockIds`
- `AxleRedPowerStoneStairsCompatibility.resolveBlockIds`
- `CornerStairsRenderer.renderWorldBlock`
- `CornerStairsRenderer.renderInventoryBlock`
- `DirectionalLogRenderer.renderWorldBlockWithAxis`
- `DirectionalLogRenderer.renderInventoryBlock`

These comments do not prove that the decompiled Java is wrong. They identify places where CFR reconstructed exception/finally control flow and where a compile-and-runtime comparison is especially important.

The six third-party Prism class overlays are not decompiled into source in this project. Their exact tested binary files and hashes are retained as build inputs, as described in `SOURCE-RECOVERY.md`.

CFR recorded 41 distinct unresolved dependency names because the Minecraft/Forge/NEI classpath was not available during decompilation. The list is preserved in `recovery/CFR-UNRESOLVED-DEPENDENCIES.txt`; the required classes are expected from the target JAR and optional NEI API described in `BUILDING.md`.

A local `javac` parse attempt against the recovered files reported missing external symbols because the target JAR was not present, but it produced no Java syntax/parser diagnostics. This is not a successful full compile. The build script's full compilation and signature checks still need to be run with the exact target JAR.

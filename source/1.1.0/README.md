# Axle 1.1.0 — Minecraft 1.2.5

Axle is a legacy Minecraft 1.2.5 mod for Forge 3.4.9.171 / ModLoader. This source distribution contains the Java source recovered from the tested Axle 1.0.0 release binaries and updated for the 1.1.0 compatibility patch, the source for Axle's three Prism replacement classes, and the build support needed to recreate the Forge JAR and Prism JAR Mod ZIP when the matching Minecraft/Forge target JAR is supplied.

## Features

- Directional logs for the vanilla wood species, with the supported TreeCapitator, IC2, RedPower World and Thaumcraft wood integrations.
- Dynamic wooden, wool and RedPower World stone stairs, including upside-down placement and inner/outer corners.
- Wooden, wool, vanilla-compatible and RedPower World stone slabs.
- Mixed double slabs that preserve the material of each half, including cross-family combinations supported by Axle.
- Persistent configurable block-ID allocations, validated against Minecraft's block and item registries.
- Optional NEI inventory-list adjustments.

Forge-side optional integrations are detected at runtime. The Prism JAR Mod package also carries six fixed compatibility overlays for the RedPower 2, IC2 and Thaumcraft versions used by the project's target modpack. Those six class replacements are included unconditionally; the Prism package does not scan an instance or select overlays dynamically. The same standard package is used for the project's standalone Forge test setup and its target modpack.

## Distribution files

A normal installation uses both release components:

1. `Axle-1.2.5-Forge-1.1.0.jar` — the Axle ModLoader/Forge mod.
2. `Axle-1.2.5-Prism-JAR-Mod-1.1.0.zip` — Prism Launcher JAR Mod patch containing the vanilla replacements and targeted compatibility overlays.

Install them together as described by the launcher. Use the same standard Prism package for standalone testing and the target Poly Legacy modpack. Do not install the source archive as a mod.

## Source layout

- `src/` — 45 Java source files recovered from all 45 top-level Axle classes in the 1.0.0 Forge JAR. Two nested class files are declared inside their parent Java files.
- `prism-src/` — recovered source for `pp`, `nr` and `amh`, Axle's vanilla log, stair and slab replacements used by the Prism patch.
- `build-support/prism-overlays/` — six exact precompiled overlays for specific third-party mod classes. These are retained as binary build inputs; they are not represented as original Axle Java source.
- `reference/` — tested 1.0.0 distribution binaries, class inventories and hashes used for package and class-signature comparisons.
- `tools/` — source verification and the guarded build script.
- `docs/` — source recovery, architecture, compatibility, configuration and build notes.

## Important

The source was recovered from the tested release bytecode with CFR 0.152. Original source comments and some local variable names are not present in class files; descriptive class/method comments have been added during recovery. The CFR warning notes are documented in `docs/DECOMPILATION-NOTES.md`.

The build script checks for the required Minecraft 1.2.5 / Forge 3.4.9.171 runtime classes rather than pinning the entire JAR to one modpack fingerprint and the NEI 1.3.0.1 API if it is not already inside that target. Those dependencies are not redistributed here. The source package includes the tested 1.0.0 Forge JAR as a reference binary for class-signature checks.

The six third-party Prism overlays are pinned from the tested 1.0.0 Prism ZIP. They are included in every standard Prism package for this release; there is no conditional overlay detector or automatic per-instance patch selection. Their exact hashes are checked during the build. Rebuilding those overlays from their original third-party source projects is outside this Axle source tree.

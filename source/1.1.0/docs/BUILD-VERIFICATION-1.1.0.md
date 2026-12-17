# Axle 1.1.0 build and runtime verification

## Build inputs and provenance

- Target: clean merged Minecraft 1.2.5 + Forge 3.4.9.171 client JAR.
- Target SHA-256 used for the recorded source build: `9543635dc2515a81bdfd91f2d8747d142679fb8e26b6de3fefffa020b968ef17`.
- NEI compile API: NotEnoughItems Client 1.3.0.1.
- Source baseline: recovered Axle 1.0.0 source and reference binaries, updated for the 1.1.0 maintenance release.
- Java output: Java 8 class-file version 52 (`-source 8 -target 8`).

The build validates the required Minecraft 1.2.5 / Forge / ModLoader class structure rather than requiring one modpack-specific whole-JAR fingerprint. It records the actual target hash in the output marker.

## Original source-build checks

The original recovered-source build recorded the following checks before the post-release NEI hotfix:

| Check | Result |
|---|---|
| Source inventory and reference archive validation | PASS |
| All 45 Forge Java source units compiled | PASS |
| All 3 Prism replacement Java source units compiled | PASS |
| Forge runtime class inventory (47 class files) | PASS |
| Prism patch class inventory (9 class files) | PASS |
| Forge class-file version 52 | PASS |
| Rebuilt Forge class declarations/descriptors compared with 1.0.0 reference | PASS |
| Rebuilt Prism replacement declarations/descriptors compared with 1.0.0 reference | PASS |
| Six pinned third-party overlay hashes | PASS |
| Forge JAR and Prism ZIP integrity | PASS |

These checks describe the original recovered-source build. The corrected post-release Forge JAR was assembled by replacing only `NEIAxleConfig.class` with the previously compiled and verified NEI fix class; the complete 48-source-unit project was **not recompiled from scratch after that transplant**.

## Post-release NEI hotfix

The original 1.1.0 Forge JAR selected NEI 1.3.0.1's `ArrayList` overload for RedPower slab metadata values. That overload stores its elements directly and expects `int[]` ranges, while Axle supplied `Integer` values. NEI later failed while rebuilding its item list with:

```text
java.lang.ClassCastException: java.lang.Integer cannot be cast to [I
    at codechicken.nei.NEIUtils.loadItems(NEIUtils.java:139)
```

The corrected `NEIAxleConfig.refreshRedPowerSlabs()` declares the values as `Collection<Integer>`, selecting NEI's conversion overload. The current source matches the corrected class.

Focused binary verification of the corrected Forge replacement:

| Check | Result |
|---|---|
| Forge class inventory | PASS — same 47 class entries as the original |
| Changed Forge members | PASS — only `NEIAxleConfig.class` differs |
| Fixed class file version | PASS — Java 8 / major 52 |
| NEI damage-variant dispatch | PASS — 3 `Collection` overload calls, 0 `ArrayList` overload calls |
| Other Forge classes | PASS — all 46 unchanged byte-for-byte |
| Mod identity | PASS — original 1.1.0 `mod_Axle.class` retained |
| JAR archive integrity | PASS |

The current build script includes a bytecode guard requiring all three Axle `setItemDamageVariants` call sites to target the `Collection` overload and rejecting the `ArrayList` overload.

## Runtime verification

**User-confirmed: the corrected Axle 1.1.0 Forge JAR now loads and enters a world in the target Poly Legacy instance.** The user reported that the NEI crash no longer occurs after correcting which same-named Forge JAR was installed. The earlier crash log came from the unpatched binary; the patched and unpatched files shared the same filename, which caused confusion between the original and dev-branch instances.

The target test environment reported:

- Minecraft 1.2.5
- Forge 3.4.9.171 / FML 2.2.106.176
- Java 8u51, 64-bit
- OptiFine HD C6
- NEI 1.3.0.1 / CodeChickenCore 0.5.5
- RedPower 2.0pr5b2
- Axle 1.1.0 Forge JAR and the standard Axle 1.1.0 Prism JAR modification

This confirms the reported NEI world-entry regression is resolved in that tested setup. It is not a compatibility test across every possible mod combination or provider version.

## Current release asset hashes

- Forge: `8e4157ff1c25f7e3cc851767fc859a0b9ded008eff465f332f322e59353df9c3`
- Prism: `5bc1c6afb60fc88143c7460682a798413c731fb4bf3c3382bc202fc631f43c07` (unchanged by the NEI hotfix)

The Prism JAR Mod ZIP remains unchanged. The corrected Forge JAR changes only `NEIAxleConfig.class`.

## Remaining limits

- The corrected 48-source-unit tree has not yet had a fresh full-project rebuild from the source folder as published here.
- No runtime compatibility matrix has been run across other versions of TreeCapitator, IC2, RedPower, Thaumcraft or NEI.
- Dedicated-server support has not been tested.
- The source is recovered/decompiled source, not the original authoring workspace. CFR control-flow warnings and recovery limitations are documented in `DECOMPILATION-NOTES.md`.

See `BUILDING.md` for rebuild requirements and `TESTING.md` for the broader gameplay regression checklist.

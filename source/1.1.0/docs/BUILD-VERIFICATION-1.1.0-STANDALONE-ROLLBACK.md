# Axle 1.1.0 — corrected Forge asset verification

## Scope

This is the corrected replacement for the originally published Axle 1.1.0 Forge JAR. The public version and filenames remain 1.1.0. It fixes the RedPower metadata overload selection in `NEIAxleConfig.refreshRedPowerSlabs()`.

## Build provenance

The original 1.1.0 Forge JAR is used as the base. Its only modified archive member is `NEIAxleConfig.class`, replaced with the class from the previously verified 1.1.1 NEI fix build. That class was compiled by JDK 21 with Java 8 target bytecode against the actual Minecraft 1.2.5 / Forge 3.4.9.171 and NEI 1.3.0.1 APIs. The source archive carries the matching fixed Java source. The original `mod_Axle.class` is retained, so the release identity remains 1.1.0.

The complete 48-source-unit build was not rerun after the class transplant because the merged Minecraft/Forge target JAR and standalone NEI API archive were not available as local build inputs. The transplant was instead checked against the original package, and the fixed class came from the previously verified fix build.

## Checks performed on the corrected 1.1.0 asset

| Check | Result |
|---|---|
| Forge class inventory | PASS — same 47 class entries as original |
| Changed Forge members | PASS — only `NEIAxleConfig.class` differs |
| Fixed class file version | PASS — Java 8 / major 52 |
| NEI damage-variant dispatch | PASS — 3 `Collection` overload calls, 0 `ArrayList` overload calls |
| Other Forge classes | PASS — all 46 unchanged byte-for-byte |
| Mod identity | PASS — original 1.1.0 `mod_Axle.class` retained |
| JAR archive integrity | PASS |
| Source inventory and pinned overlay verification | PASS — `python tools/verify_source.py` |

The source now matches the corrected `NEIAxleConfig.class`. The build script checks the compiled bytecode for all three metadata registration call sites and fails if any uses the `ArrayList` overload.

## Output SHA-256

- Forge: `8e4157ff1c25f7e3cc851767fc859a0b9ded008eff465f332f322e59353df9c3`
- Prism: `5bc1c6afb60fc88143c7460682a798413c731fb4bf3c3382bc202fc631f43c07` (unchanged; no replacement required)

## In-game status

**USER-CONFIRMED WORKING.** After the initial crash report, the user identified that the original and patched Forge JARs shared the same filename and had been mixed between instances. The corrected Axle 1.1.0 Forge JAR subsequently loaded and entered a world in Poly Legacy without the NEI `Integer cannot be cast to [I` crash.

The tested modpack environment included Minecraft 1.2.5, Forge 3.4.9.171, Java 8u51, OptiFine HD C6, NEI 1.3.0.1, CodeChickenCore 0.5.5 and RedPower 2.0pr5b2.

This confirms the reported regression is resolved in the tested setup. It does not establish compatibility with every mod combination or version.

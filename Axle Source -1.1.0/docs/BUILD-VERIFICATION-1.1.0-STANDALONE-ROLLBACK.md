# Axle 1.1.0 — corrected Forge asset verification

## Scope

This is a corrected replacement for the originally published Axle 1.1.0 Forge JAR. The public version and filenames remain 1.1.0. It fixes the RedPower metadata overload selection in `NEIAxleConfig.refreshRedPowerSlabs()`.

## Build provenance

The original 1.1.0 Forge JAR is used as the base. Its only modified archive member is `NEIAxleConfig.class`, replaced with the class from the previously verified 1.1.1 NEI fix build. That class was compiled by JDK 21 with Java 8 target bytecode against the actual Minecraft 1.2.5 / Forge 3.4.9.171 and NEI 1.3.0.1 APIs. The source archive carries the matching fixed Java source. The original `mod_Axle.class` is retained, so the release identity remains 1.1.0.

The complete 48-source-unit build was not rerun in this environment because the merged Minecraft/Forge target JAR and standalone NEI API archive were not available as local build inputs. Instead, the already-compiled fix class from the verified fix build was transplanted into the original 1.1.0 package, with the following binary checks performed on the resulting artifact.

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

The build script now checks the compiled bytecode for all three damage-variant call sites and fails the build if any call uses the `ArrayList` overload.

## Output SHA-256

- Forge: `8e4157ff1c25f7e3cc851767fc859a0b9ded008eff465f332f322e59353df9c3`
- Prism: `5bc1c6afb60fc88143c7460682a798413c731fb4bf3c3382bc202fc631f43c07` (unchanged; no replacement required)

## In-game status

NOT YET USER-TESTED. The corrected package needs a new launch in Poly Legacy with RedPower World, NEI 1.3.0.1 and CodeChickenCore enabled, followed by entering a world. The specific regression to watch for is `Integer cannot be cast to [I` in `NEIUtils.loadItems()`.

# Axle 1.1.0 build verification

## Build inputs

- Target: clean merged Minecraft 1.2.5 + Forge 3.4.9.171 client JAR.
- Target SHA-256: `9543635dc2515a81bdfd91f2d8747d142679fb8e26b6de3fefffa020b968ef17`.
- NEI compile API: NotEnoughItems Client 1.3.0.1 archive supplied for this project.
- Source baseline: Axle 1.0.0 recovered source and reference binaries.
- Java output: Java 8 class-file version 52 (`-source 8 -target 8`).

The build no longer requires the Poly Legacy merged-JAR fingerprint. It validates the required Minecraft 1.2.5 / Forge / ModLoader class structure and records the actual target hash in each output marker.

## Automated checks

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
| NEI `setItemDamageVariants` bytecode descriptors | PASS — `Collection` and `ArrayList` overloads |
| Release identity in ModLoader and package metadata | PASS — 1.1.0 |

## Compatibility scope

The Forge build is not tied to a Poly Legacy whole-JAR fingerprint. The standard Prism JAR Mod ZIP includes six precompiled third-party overlays unconditionally (RedPower, IC2 and Thaumcraft class replacements). Their hashes are pinned and checked during the build. The package does not perform conditional detection or per-instance overlay selection. The overlays target the mod versions used by the project's Poly Legacy environment; compatibility with arbitrary third-party combinations or versions is not promised. The same standard package is intended for the project's clean standalone Forge setup and target modpack.

## Not performed

- The build environment does not perform in-game launches. The user subsequently confirmed the Axle 1.1.0 release working in a clean standalone instance.
- No runtime compatibility test was performed against a range of third-party mod versions.
- The clean target was structurally validated; the build does not independently prove every file in an arbitrary target JAR belongs to the stated Forge release beyond the required class checks.

The binaries are build-verified, not yet user-tested in-game. Run `docs/TESTING.md` before treating 1.1.0 as confirmed working.


## Post-release correction

The original 1.1.0 Forge binary had one NEI overload-resolution regression despite the earlier API-signature check. The corrected replacement asset and its focused verification are documented in `NEI-CLASSCAST-FIX-1.1.0.md` and `BUILD-VERIFICATION-1.1.0-STANDALONE-ROLLBACK.md`. Use the corrected Forge JAR embedded in `release/`; the Prism JAR Mod ZIP is unchanged.

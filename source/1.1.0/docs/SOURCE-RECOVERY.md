# Source recovery record

## Recovery source

The authoritative input was the tested Axle 1.0.0 Forge JAR and the tested Axle 1.0.0 Prism JAR Mod ZIP. CFR 0.152 was run directly against the Forge JAR. The `pp.class`, `nr.class` and `amh.class` entries were extracted from the Prism ZIP and decompiled individually.

Recovered source coverage:

| Input | Java source units | Class files |
|---|---:|---:|
| Forge JAR | 45 | 47 |
| Axle-owned Prism replacement classes | 3 | 3 |
| Third-party Prism overlays | Not decompiled | 6 exact class files retained |

The 47 Forge class files comprise 45 top-level Axle types plus two nested types. CFR includes the nested types in their parent `.java` files. The former F3 overlay class is absent from the 1.0.0 Forge JAR and is intentionally not included in `src/`.

## What was recovered

The 45 Forge Java source files are derived from all Axle classes present in the tested 1.0.0 Forge JAR. This includes the final RedPower stone slab and stair integrations, mixed-slab mapping and rendering, configuration/ID allocation, optional wood integrations and the release entry point.

The three Prism source files are the Axle-owned replacements/patches for vanilla classes:

- `pp.java` — vanilla log replacement with directional-log support.
- `nr.java` — vanilla stair replacement with Axle dynamic stair hooks.
- `amh.java` — vanilla slab replacement with the Axle hit-aware placement path.

## Limits of decompilation

A `.class` file does not contain the original source comments. Some local variable names are also lost or simplified by compilation. The class and method comments in this source tree were added during recovery; they are not recovered original comments.

CFR emitted control-flow warnings in several methods. Those inline notes have been retained rather than hidden. Their method list is in `DECOMPILATION-NOTES.md`. The recovered source was subsequently compiled against the supplied clean Minecraft 1.2.5 / Forge 3.4.9.171 target and the actual NEI 1.3.0.1 API. The build passed the included class-signature and package checks. The source remains decompiled/recovered rather than the original authoring source.

## Third-party Prism overlays

Six Prism entries patch classes belonging to optional third-party mods. Their exact tested class files are included under `build-support/prism-overlays/` with SHA-256 checksums. They are supplied as binary build inputs, not claimed as original Axle source. Their presence is required to reproduce the tested Prism package contents.

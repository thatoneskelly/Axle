# Building Axle 1.1.0

## Requirements

- A JDK with `java`, `javac` and `javap` on `PATH`.
- A merged Minecraft 1.2.5 + Forge/FML 3.4.9.171 + ModLoader target JAR.
- The actual NotEnoughItems 1.3.0.1 client/API ZIP or JAR when NEI classes are not already present in the target.
- Python 3.9 or newer (standard library only).

Axle targets Java 8 bytecode (class-file major version 52).

## Target validation

The build does not require a particular whole-JAR SHA-256 and does not assume Poly Legacy. It checks for the Minecraft/Forge/ModLoader classes needed by the recovered source. The target's SHA-256 is recorded in the generated build marker for provenance.

The NEI integration is compiled against the real NEI 1.3.0.1 API. Do not replace it with approximate compile-only stubs: the API's `setItemDamageVariants` overloads use `ArrayList` and `Collection`, not `List`. When supplying integer metadata values, keep the variable statically typed as `Collection<Integer>` so Java selects the conversion overload; the `ArrayList` overload expects prebuilt `int[]` ranges. The build verifies all three Axle call sites in bytecode.

## Build command

From this directory:

```text
python tools/build.py --target-jar "/path/to/minecraft.jar" --nei-api-jar "/path/to/NotEnoughItems-Client-1.3.0.1.zip" --output-dir release
```

If the target already contains NEI classes, `--nei-api-jar` can be omitted. Additional compile-time libraries can be added with repeated `--extra-classpath` arguments.

The build compiles `src/` and `prism-src/` together. It packages Axle-owned classes into the Forge JAR and the three vanilla replacement classes plus six pinned third-party overlays into the Prism JAR Mod ZIP.

## Guard checks

The script verifies:

- the target archive structure and required Minecraft 1.2.5 / Forge 3.4.9.171 classes;
- Java 8 class-file output;
- the exact Forge and Prism class inventories;
- the declared fields/method descriptors of the rebuilt Axle classes against the tested 1.0.0 reference;
- the exact hashes of the six pinned third-party Prism overlays;
- ZIP/JAR archive integrity.

A successful build is a source/package verification, not a replacement for a full in-game regression test. The six pinned third-party overlays are deliberately included unconditionally in the standard 1.1.0 Prism package. The release does not attempt automatic overlay detection or per-instance patch generation.

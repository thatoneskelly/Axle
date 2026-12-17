# Changelog

## 1.1.0 — post-release NEI hotfix (same release version)

- Corrected RedPower stone-slab metadata registration in `NEIAxleConfig.refreshRedPowerSlabs()`. The five integer metadata values now use NEI 1.3.0.1's `Collection<Integer>` conversion overload instead of the `ArrayList` overload, which expects prebuilt `int[]` ranges.
- Added a build-time bytecode check requiring all three `setItemDamageVariants` call sites to target the `Collection` overload. This prevents the same overload-resolution regression from returning.
- No gameplay, block registration, IDs, metadata, recipes, drops, rendering, compatibility overlays or Prism patch behaviour changed.

## 1.1.0 — release maintenance

- Removed the build script's Poly Legacy-specific whole-JAR fingerprint requirement. The target is now validated by the required Minecraft 1.2.5 / Forge 3.4.9.171 class structure.
- Corrected the FML mod-list generic type so the recovered source compiles against the declared Forge API.
- Updated the NEI compile input to use the actual NEI 1.3.0.1 API signatures, avoiding the invalid `List` method descriptor from the earlier stub-based attempt.
- Normalized ABI verification so member ordering and compiler-generated synthetic accessors do not create false mismatches.
- Updated the mod and package identity to 1.1.0.
- Preserved the existing gameplay implementation and all six Prism compatibility overlays; all six remain included in the standard Prism package without automatic detection.

## 1.0.0

- First feature-complete Axle release based on the user-confirmed 0.4.0-dev22 build.
- Removed the F3 corner-stair diagnostic overlay from the Forge release.
- Disabled stair diagnostic recording while retaining inert call-site compatibility methods.
- Preserved the tested gameplay classes, block IDs, metadata, recipes, rendering, drops and optional integrations.
- Corrected RedPower World stone stair display names without changing their IDs or behaviour.
- Integrated all five RedPower stone slab materials with the shared mixed-slab system and per-half texture-atlas rendering.

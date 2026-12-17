# Axle 1.1.0 regression checklist

Use a disposable test world or a backup. Keep the tested dev22 and original 1.0.0 packages as fallbacks. Do not reset or hand-edit `config/Axle.cfg` during these checks.

## Startup and configuration

- [ ] Game launches with Forge 3.4.9.171 in a clean standalone instance.
- [ ] Game launches with Forge 3.4.9.171 and the target Poly Legacy mod set.
- [ ] Log identifies the mod as `Axle - Minecraft 1.2.5`, version `1.1.0`.
- [ ] No F3 corner-stair diagnostic overlay or diagnostic text is shown.
- [ ] Existing saved block IDs remain unchanged after restart.
- [ ] No duplicate/occupied block-ID registration errors occur.

## Logs

- [ ] Oak, spruce, birch and jungle logs place in vertical, X and Z orientations.
- [ ] Log item drops and re-placement behave as expected.
- [ ] Leaves remain supported by placed logs.
- [ ] When installed, TreeCapitator, IC2 rubberwood, RedPower rubberwood and Thaumcraft wood integrations still work.

## Stairs

- [ ] Wooden and wool stairs place in all directions and upside down.
- [ ] Straight, inner and outer corner shapes form correctly and update when neighbours change.
- [ ] The five RedPower stair names are `Marble Stairs`, `Basalt Stairs`, `Marble Brick Stairs`, `Basalt Cobblestone Stairs` and `Basalt Brick Stairs`.
- [ ] All five RedPower stair materials use the correct source texture and hardness.

## Slabs

- [ ] Wooden, wool and RedPower single-slab variants appear with the correct names and textures.
- [ ] Matching halves combine into their normal double slabs.
- [ ] Mixed RedPower/RedPower, RedPower/wood, RedPower/wool and RedPower/stone combinations render both halves correctly.
- [ ] Mixed slabs work in both upper/lower placement orientations.
- [ ] Breaking mixed slabs drops the correct constituent single slabs.
- [ ] Double-slab implementation items remain hidden from the normal Creative listing and NEI as intended.

## Optional integrations

- [ ] Optional integrations do not fail startup when their provider mod is absent.
- [ ] With each provider installed, its supported integration initializes once and registers only the intended Axle-owned dependent blocks or rendering bridge.

## Prism overlays

- [ ] Standard Prism ZIP contains all three Axle vanilla replacement classes and all six pinned third-party compatibility overlays.
- [ ] The standard Prism ZIP is used unchanged in both the standalone test instance and the target Poly Legacy instance.
- [ ] In the Poly Legacy instance, check IC2 and RedPower rubberwood rendering/tap interactions and Thaumcraft custom wood rendering.

The recovered-source build is checked against the tested 1.0.0 reference class surfaces. The 1.1.0 package has also been confirmed by the user in-game on a clean standalone setup. Repeat the launch and gameplay checks when changing the target runtime or bundled overlay binaries.

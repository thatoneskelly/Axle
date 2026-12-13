# Compatibility notes

## Required base

The release targets Minecraft 1.2.5 with Forge 3.4.9.171 / FML 2.2.106.176. Its Prism JAR Mod ZIP is specifically built for the Poly Legacy base merged Minecraft JAR with SHA-256:

`bfb4d5f9cec2a1f0fdbab46aa05cdc238156f7906c419ee4b4c3fffaa56675ac`

The Prism ZIP contains vanilla replacements for the log, stair and slab classes, plus targeted overlays for IC2, RedPower World and Thaumcraft classes. Do not assume it is compatible with a different modpack JAR just because that pack also uses Minecraft 1.2.5.

## Optional mods

| Mod | Axle integration |
|---|---|
| TreeCapitator | Directional-log renderer accepts its compatible `BlockTree` subclass while it uses the vanilla log registry ID. |
| IndustrialCraft 2 | Directional rendering for IC2 rubberwood; supported treetap item interactions are preserved. |
| RedPower 2 World | Directional rendering for RedPower rubberwood; Axle-owned Marble, Basalt, Marble Brick, Basalt Cobblestone and Basalt Brick stairs and slabs. |
| Thaumcraft | Directional rendering for custom wood logs and fuel-handler integration. |
| Not Enough Items | Optional inventory display filtering. |

These integrations are conditional. The corresponding third-party mods are not required for Axle's core features. RedPower stairs and slabs are separate Axle blocks; Axle does not replace RedPower's source stone block.

## OptiFine

With OptiFine HD C6, set `ofNaturalTextures:false` in `optionsof.txt` to prevent Natural Textures from overriding the directional-log UV rotation.

## Unsupported generalisation

Axle does not automatically adapt every third-party log or slab. Its directional-log and mixed-slab systems only support the specific vanilla, Axle and optional-mod types listed in the README.

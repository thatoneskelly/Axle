# Axle 1.1.0 — NEI damage-variant ClassCastException hotfix

## Reported failure

Poly Legacy reached world loading, then NEI failed while rebuilding its item list:

```text
java.lang.ClassCastException: java.lang.Integer cannot be cast to [I
    at codechicken.nei.NEIUtils.loadItems(NEIUtils.java:139)
```

## Root cause

`NEIAxleConfig.refreshRedPowerSlabs()` built an `ArrayList<Integer>` containing metadata values `0` through `4` and passed it to `API.setItemDamageVariants`.

NEI 1.3.0.1 exposes two overloads with different contracts:

- `setItemDamageVariants(int, ArrayList)` stores the supplied list directly. Its elements must already be `int[]` ranges.
- `setItemDamageVariants(int, Collection)` converts integer metadata values into `int[]` ranges before storing them.

Because the local variable was statically typed as `ArrayList<Integer>`, Java selected the wrong overload. NEI later cast each entry to `int[]` and encountered an `Integer`.

## Fix

The metadata list is now declared as `Collection<Integer>`. This selects the conversion overload and turns the values `0, 1, 2, 3, 4` into the expected single range `[0, 4]`.

The vanilla double-slab and End Stone registrations already used the `Collection` overload and were not defective.

## Scope

- Only `NEIAxleConfig.class` changes in the Forge runtime JAR.
- The source now matches the fixed class.
- All other Forge classes are byte-for-byte unchanged.
- The Prism JAR Mod ZIP is unchanged and does not need to be replaced.
- Public version remains **1.1.0**; this is a corrected replacement for the original 1.1.0 release asset, not a separate 1.1.1 release.

## Verification

- Fixed class is Java 8 bytecode (class-file major version 52).
- `javap` confirms all three Axle `setItemDamageVariants` calls target `API.setItemDamageVariants:(ILjava/util/Collection;)V` and none target the `ArrayList` overload.
- The original and patched Forge archives contain the same 47 classes; only `NEIAxleConfig.class` differs.
- The patched Forge JAR passes ZIP integrity checks.
- The matching 1.1.1 fix build was previously compiled against the actual Minecraft 1.2.5 / Forge 3.4.9.171 and NEI 1.3.0.1 APIs, and its integer-to-range conversion test passed. This current replacement reuses that verified fix class while preserving the 1.1.0 mod identity.

A fresh in-game Poly Legacy world-entry test is still required to confirm the crash is resolved in the target modpack.

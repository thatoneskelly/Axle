// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/**
 * Registers Axle’s wooden stairs, slabs, double slabs, mixed slabs, recipes, names and related block IDs.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleWoodBlocks {
    public static final int MIXED_DOUBLE_SLAB_BLOCK_COUNT = 43;
    public static AxleWoodStairs SPRUCE_STAIRS;
    public static AxleWoodStairs BIRCH_STAIRS;
    public static AxleWoodStairs JUNGLE_STAIRS;
    public static AxleWoodSlab WOOD_SLAB;
    public static AxleWoodDoubleSlab WOOD_DOUBLE_SLAB;
    public static final AxleMixedDoubleSlab[] MIXED_DOUBLE_SLABS;
    private static boolean registered;

    private AxleWoodBlocks() {
    }

    public static void register() {
        int n;
        int n2;
        if (registered) {
            return;
        }
        AxleWoodBlocks.verifyBlockIdsAreFree();
        SPRUCE_STAIRS = new AxleWoodStairs(AxleConfig.WOOD_STAIRS_FIRST_ID, 1, "spruce_stairs");
        BIRCH_STAIRS = new AxleWoodStairs(AxleConfig.WOOD_STAIRS_FIRST_ID + 1, 2, "birch_stairs");
        JUNGLE_STAIRS = new AxleWoodStairs(AxleConfig.WOOD_STAIRS_FIRST_ID + 2, 3, "jungle_stairs");
        WOOD_SLAB = new AxleWoodSlab(AxleConfig.WOOD_SINGLE_SLAB_ID);
        WOOD_DOUBLE_SLAB = new AxleWoodDoubleSlab(AxleConfig.WOOD_DOUBLE_SLAB_ID);
        ModLoader.registerBlock((pb)SPRUCE_STAIRS);
        ModLoader.registerBlock((pb)BIRCH_STAIRS);
        ModLoader.registerBlock((pb)JUNGLE_STAIRS);
        ModLoader.registerBlock((pb)WOOD_SLAB, AxleWoodSlabItem.class);
        ModLoader.registerBlock((pb)WOOD_DOUBLE_SLAB, AxleWoodDoubleSlabItem.class);
        AxleWoolBlocks.registerBlocks();
        for (n2 = 0; n2 < 43; ++n2) {
            AxleWoodBlocks.MIXED_DOUBLE_SLABS[n2] = new AxleMixedDoubleSlab(AxleConfig.mixedBlockIdForIndex(n2));
            ModLoader.registerBlock((pb)MIXED_DOUBLE_SLABS[n2], AxleMixedDoubleSlabItem.class);
        }
        if (!(yr.e[AxleWoodBlocks.WOOD_SLAB.bO] instanceof AxleWoodSlabItem)) {
            throw new IllegalStateException("FML did not install Axle's metadata-aware wooden slab ItemBlock");
        }
        if (!(yr.e[AxleWoodBlocks.WOOD_DOUBLE_SLAB.bO] instanceof AxleWoodDoubleSlabItem)) {
            throw new IllegalStateException("FML did not install Axle's metadata-aware wooden double-slab ItemBlock");
        }
        for (n2 = 0; n2 < MIXED_DOUBLE_SLABS.length; ++n2) {
            n = AxleWoodBlocks.MIXED_DOUBLE_SLABS[n2].bO;
            if (yr.e[n] instanceof AxleMixedDoubleSlabItem) continue;
            throw new IllegalStateException("FML did not install a metadata-aware mixed double-slab ItemBlock for block " + n);
        }
        for (n2 = 0; n2 < 2; ++n2) {
            n = AxleConfig.WOOL_SINGLE_SLAB_FIRST_ID + n2;
            if (yr.e[n] instanceof AxleWoolSlabItem) continue;
            throw new IllegalStateException("FML did not install a metadata-aware wool single-slab ItemBlock for ID " + n);
        }
        if (!(yr.e[AxleConfig.WOOL_DOUBLE_SLAB_ID] instanceof AxleWoolDoubleSlabItem)) {
            throw new IllegalStateException("FML did not install a metadata-aware wool double-slab ItemBlock");
        }
        AxleWoodBlocks.replaceVanillaSingleSlabItem();
        AxleWoodBlocks.replacePetrifiedDoubleSlabItem();
        AxleWoodBlocks.enableNeighborBrightnessForCustomBlocks();
        AxleWoodBlocks.registerNames();
        AxleWoodBlocks.replaceLegacyRecipes();
        AxleWoodBlocks.addWoodSpecificRecipes();
        AxleWoolBlocks.registerNamesAndRecipes();
        AxleWoodBlocks.verifyRecipeOutputs();
        registered = true;
        ModLoader.getLogger().info("[Axle] Registered four wood stair/slab species, sixteen wool stair/slab colours, eight backward-compatible mixed-slab IDs and thirty-five wool mixed-slab IDs for 650 ordered pairs; mixed variants are omitted from Creative and filtered from NEI.");
    }

    private static void enableNeighborBrightnessForCustomBlocks() {
        AxleWoodBlocks.enableNeighborBrightness((pb)SPRUCE_STAIRS, "spruce stairs");
        AxleWoodBlocks.enableNeighborBrightness((pb)BIRCH_STAIRS, "birch stairs");
        AxleWoodBlocks.enableNeighborBrightness((pb)JUNGLE_STAIRS, "jungle stairs");
        AxleWoodBlocks.enableNeighborBrightness(WOOD_SLAB, "wooden slabs");
        if (!pb.s[pb.at.bO] || !pb.s[pb.aj.bO]) {
            throw new IllegalStateException("Vanilla neighbour-brightness reference flags are unexpectedly disabled");
        }
        ModLoader.getLogger().info("[Axle] Enabled vanilla neighbour-based brightness for added wooden stairs and slabs.");
    }

    private static void enableNeighborBrightness(pb pb2, String string) {
        if (pb2 == null) {
            throw new IllegalStateException("Cannot configure neighbour brightness for " + string + ": block is not registered");
        }
        int n = pb2.bO;
        if (pb.s == null || n < 0 || n >= pb.s.length) {
            throw new IllegalStateException("Minecraft neighbour-brightness registry is unavailable for " + string + " (block ID " + n + ")");
        }
        pb.s[n] = true;
        if (!pb.s[n]) {
            throw new IllegalStateException("Could not enable vanilla neighbour-based brightness for " + string + " (block ID " + n + ")");
        }
    }

    private static void replaceVanillaSingleSlabItem() {
        int n = pb.ak.bO;
        if (yr.e == null || n < 0 || n >= yr.e.length) {
            throw new IllegalStateException("Vanilla single-slab item slot is unavailable: " + n);
        }
        if (!(yr.e[n] instanceof wt)) {
            throw new IllegalStateException("Expected vanilla ItemSlab (wt) at item slot " + n + ", found " + (yr.e[n] == null ? "null" : yr.e[n].getClass().getName()));
        }
        yr.e[n] = null;
        new AxleVanillaSlabItem(n - 256);
        if (!(yr.e[n] instanceof AxleVanillaSlabItem)) {
            throw new IllegalStateException("Could not install mixed-aware vanilla single-slab ItemBlock wrapper");
        }
    }

    public static AxleMixedDoubleSlab getMixedDoubleSlab(int n) {
        int n2 = AxleConfig.mixedBlockIndexForId(n);
        if (n2 < 0 || n2 >= MIXED_DOUBLE_SLABS.length) {
            return null;
        }
        return MIXED_DOUBLE_SLABS[n2];
    }

    private static void registerMixedDoubleSlabNames() {
        for (int i = 0; i < 672; ++i) {
            if (!AxleMixedSlabLogic.isMixedPairCode(i)) continue;
            int n = AxleMixedSlabLogic.blockIdForPairCode(i);
            int n2 = AxleMixedSlabLogic.metadataForPairCode(i);
            AxleMixedDoubleSlab axleMixedDoubleSlab = AxleWoodBlocks.getMixedDoubleSlab(n);
            String string = AxleMixedSlabLogic.pairDisplayName(i);
            ModLoader.addName((Object)new aan((pb)axleMixedDoubleSlab, 1, n2), (String)string);
            if (!AxleMixedSlabLogic.isWoodOnlyPair(i)) continue;
            int n3 = AxleConfig.LEGACY_MIXED_FIRST_ID + (i >>> 4);
            int n4 = i & 0xF;
            ModLoader.addName((Object)new aan((pb)AxleWoodBlocks.getMixedDoubleSlab(n3), 1, n4), (String)string);
        }
    }

    private static void replacePetrifiedDoubleSlabItem() {
        int n = pb.aj.bO;
        if (yr.e == null || n < 0 || n >= yr.e.length) {
            throw new IllegalStateException("Vanilla double-slab item slot is unavailable: " + n);
        }
        yr.e[n] = null;
        new AxlePetrifiedDoubleSlabItem(n - 256);
        if (!(yr.e[n] instanceof AxlePetrifiedDoubleSlabItem)) {
            throw new IllegalStateException("Could not install metadata-aware vanilla double-slab item wrapper");
        }
    }

    private static void verifyBlockIdsAreFree() {
        Map<Integer, String> map = AxleConfig.getReservedBlockIds();
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            int n = entry.getKey();
            String string = entry.getValue();
            if (n <= 0 || n >= pb.m.length) {
                throw new IllegalStateException("Axle block ID " + n + " for " + string + " is outside this game's block registry (size " + pb.m.length + ")");
            }
            if (n >= yr.e.length) {
                throw new IllegalStateException("Axle block ID " + n + " for " + string + " is outside this game's item registry (size " + yr.e.length + ")");
            }
            if (pb.m[n] != null) {
                throw new IllegalStateException("Configured Axle block ID " + n + " for " + string + " is already occupied by " + pb.m[n].getClass().getName() + ". For a new world with no existing Axle blocks, set allocation.mode=auto for one launch to select and save free IDs. Existing worlds must keep their saved IDs.");
            }
            if (yr.e[n] == null) continue;
            throw new IllegalStateException("Configured Axle item slot " + n + " for " + string + " is already occupied by " + yr.e[n].getClass().getName() + ". For a new world with no existing Axle blocks, set allocation.mode=auto for one launch to select and save free IDs. Existing worlds must keep their saved IDs.");
        }
    }

    private static void registerNames() {
        ModLoader.addName((Object)((Object)SPRUCE_STAIRS), (String)"Spruce Wood Stairs");
        ModLoader.addName((Object)((Object)BIRCH_STAIRS), (String)"Birch Wood Stairs");
        ModLoader.addName((Object)((Object)JUNGLE_STAIRS), (String)"Jungle Wood Stairs");
        ModLoader.addName((Object)new aan((pb)WOOD_SLAB, 1, 0), (String)"Oak Wood Slab");
        ModLoader.addName((Object)new aan((pb)WOOD_SLAB, 1, 1), (String)"Spruce Wood Slab");
        ModLoader.addName((Object)new aan((pb)WOOD_SLAB, 1, 2), (String)"Birch Wood Slab");
        ModLoader.addName((Object)new aan((pb)WOOD_SLAB, 1, 3), (String)"Jungle Wood Slab");
        ModLoader.addName((Object)new aan((pb)WOOD_DOUBLE_SLAB, 1, 0), (String)"Oak Wood Double Slab");
        ModLoader.addName((Object)new aan((pb)WOOD_DOUBLE_SLAB, 1, 1), (String)"Spruce Wood Double Slab");
        ModLoader.addName((Object)new aan((pb)WOOD_DOUBLE_SLAB, 1, 2), (String)"Birch Wood Double Slab");
        ModLoader.addName((Object)new aan((pb)WOOD_DOUBLE_SLAB, 1, 3), (String)"Jungle Wood Double Slab");
        ModLoader.addName((Object)new aan(pb.ak, 1, 2), (String)"Petrified Oak Slab");
        ModLoader.addName((Object)new aan(pb.aj, 1, 2), (String)"Petrified Oak Double Slab");
        AxleWoodBlocks.registerMixedDoubleSlabNames();
    }

    private static void replaceLegacyRecipes() {
        int n = AxleWoodBlocks.removeVanillaWildcardOakStairRecipe();
        int n2 = AxleWoodBlocks.removeRecipesForOutput(pb.ak.bO, 2);
        ModLoader.getLogger().info("[Axle] Replaced " + n + " wildcard oak-stair recipe(s) with species-specific wooden stair recipes.");
        ModLoader.getLogger().info("[Axle] Removed " + n2 + " crafting recipe(s) for Petrified Oak Slab; the legacy block remains intact.");
    }

    private static int removeVanillaWildcardOakStairRecipe() {
        List list = fr.a().b();
        Iterator iterator = list.iterator();
        int n = 0;
        while (iterator.hasNext()) {
            Object e = iterator.next();
            if (!AxleWoodBlocks.isVanillaWildcardOakStairRecipe(e)) continue;
            iterator.remove();
            ++n;
        }
        return n;
    }

    private static boolean isVanillaWildcardOakStairRecipe(Object object) {
        if (!(object instanceof aai)) {
            return false;
        }
        aan aan2 = ((wf)object).b();
        if (aan2 == null || aan2.c != pb.at.bO || aan2.a != 4 || aan2.i() != 0) {
            return false;
        }
        try {
            Field field = aai.class.getDeclaredField("b");
            Field field2 = aai.class.getDeclaredField("c");
            Field field3 = aai.class.getDeclaredField("d");
            field.setAccessible(true);
            field2.setAccessible(true);
            field3.setAccessible(true);
            if (field.getInt(object) != 3 || field2.getInt(object) != 3) {
                return false;
            }
            aan[] aanArray = (aan[])field3.get(object);
            int n = 0;
            for (int i = 0; i < aanArray.length; ++i) {
                aan aan3 = aanArray[i];
                if (aan3 == null) continue;
                if (aan3.c != pb.x.bO || aan3.i() != -1) {
                    return false;
                }
                ++n;
            }
            return n == 6;
        }
        catch (Exception exception) {
            throw new IllegalStateException("Could not identify the original Minecraft 1.2.5 wooden-stair recipe", exception);
        }
    }

    private static int removeRecipesForOutput(int n, int n2) {
        List list = fr.a().b();
        Iterator iterator = list.iterator();
        int n3 = 0;
        while (iterator.hasNext()) {
            aan aan2;
            Object e = iterator.next();
            if (!(e instanceof wf) || (aan2 = ((wf)e).b()) == null || aan2.c != n || aan2.i() != n2) continue;
            iterator.remove();
            ++n3;
        }
        return n3;
    }

    private static void addWoodSpecificRecipes() {
        AxleWoodBlocks.addStairRecipe(pb.at, 0);
        AxleWoodBlocks.addStairRecipe((pb)SPRUCE_STAIRS, 1);
        AxleWoodBlocks.addStairRecipe((pb)BIRCH_STAIRS, 2);
        AxleWoodBlocks.addStairRecipe((pb)JUNGLE_STAIRS, 3);
        for (int i = 0; i < 4; ++i) {
            ModLoader.addRecipe((aan)new aan((pb)WOOD_SLAB, 6, i), (Object[])new Object[]{"###", Character.valueOf('#'), new aan(pb.x, 1, i)});
        }
    }

    private static void addStairRecipe(pb pb2, int n) {
        ModLoader.addRecipe((aan)new aan(pb2, 4), (Object[])new Object[]{"#  ", "## ", "###", Character.valueOf('#'), new aan(pb.x, 1, n)});
    }

    private static void verifyRecipeOutputs() {
        if (AxleWoodBlocks.hasRecipeOutput(pb.ak.bO, 2)) {
            throw new IllegalStateException("Petrified Oak Slab still has a crafting recipe after cleanup");
        }
        AxleWoodBlocks.requireExactlyOneRecipe(pb.at.bO, 0, "oak stairs");
        AxleWoodBlocks.requireExactlyOneRecipe(AxleWoodBlocks.SPRUCE_STAIRS.bO, 0, "spruce stairs");
        AxleWoodBlocks.requireExactlyOneRecipe(AxleWoodBlocks.BIRCH_STAIRS.bO, 0, "birch stairs");
        AxleWoodBlocks.requireExactlyOneRecipe(AxleWoodBlocks.JUNGLE_STAIRS.bO, 0, "jungle stairs");
        for (int i = 0; i < 4; ++i) {
            AxleWoodBlocks.requireExactlyOneRecipe(AxleWoodBlocks.WOOD_SLAB.bO, i, "wood slab species " + i);
        }
    }

    private static boolean hasRecipeOutput(int n, int n2) {
        List list = fr.a().b();
        for (int i = 0; i < list.size(); ++i) {
            aan aan2;
            Object e = list.get(i);
            if (!(e instanceof wf) || (aan2 = ((wf)e).b()) == null || aan2.c != n || aan2.i() != n2) continue;
            return true;
        }
        return false;
    }

    private static void requireExactlyOneRecipe(int n, int n2, String string) {
        List list = fr.a().b();
        int n3 = 0;
        for (int i = 0; i < list.size(); ++i) {
            aan aan2;
            Object e = list.get(i);
            if (!(e instanceof wf) || (aan2 = ((wf)e).b()) == null || aan2.c != n || aan2.i() != n2) continue;
            ++n3;
        }
        if (n3 != 1) {
            throw new IllegalStateException("Expected exactly one recipe for " + string + " but found " + n3);
        }
    }

    static {
        MIXED_DOUBLE_SLABS = new AxleMixedDoubleSlab[43];
    }
}


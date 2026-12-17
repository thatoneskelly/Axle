// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import java.util.List;
/**
 * Registers the sixteen-colour wool stairs, wool slabs, double slabs, recipes and mixed-slab combinations.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleWoolBlocks {
    public static final int WOOL_STAIR_COUNT = 16;
    public static final int WOOL_SINGLE_SLAB_COUNT = 2;
    public static final int COLOUR_COUNT = 16;
    public static final int COLOUR_MASK = 7;
    public static final int UPPER_HALF_BIT = 8;
    public static final String[] COLOUR_KEYS = new String[]{"white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray", "light_gray", "cyan", "purple", "blue", "brown", "green", "red", "black"};
    public static final String[] COLOUR_NAMES = new String[]{"White", "Orange", "Magenta", "Light Blue", "Yellow", "Lime", "Pink", "Gray", "Light Gray", "Cyan", "Purple", "Blue", "Brown", "Green", "Red", "Black"};
    public static AxleWoolStairs[] WOOL_STAIRS = new AxleWoolStairs[16];
    public static AxleWoolSlab[] WOOL_SLABS = new AxleWoolSlab[2];
    public static AxleWoolDoubleSlab WOOL_DOUBLE_SLAB;
    private static boolean blocksRegistered;
    private static boolean recipesRegistered;

    private AxleWoolBlocks() {
    }

    public static void registerBlocks() {
        int n;
        if (blocksRegistered) {
            return;
        }
        for (n = 0; n < 16; ++n) {
            AxleWoolBlocks.WOOL_STAIRS[n] = new AxleWoolStairs(AxleConfig.WOOL_STAIRS_FIRST_ID + n, n);
            ModLoader.registerBlock((pb)WOOL_STAIRS[n]);
            int n2 = AxleWoolBlocks.WOOL_STAIRS[n].bO;
            if (yr.e[n2] != null && yr.e[n2] instanceof vd) continue;
            throw new IllegalStateException("FML did not install a normal stair ItemBlock for wool block ID " + n2);
        }
        for (n = 0; n < 2; ++n) {
            AxleWoolBlocks.WOOL_SLABS[n] = new AxleWoolSlab(AxleConfig.WOOL_SINGLE_SLAB_FIRST_ID + n, n);
            ModLoader.registerBlock((pb)WOOL_SLABS[n], AxleWoolSlabItem.class);
            if (yr.e[AxleWoolBlocks.WOOL_SLABS[n].bO] instanceof AxleWoolSlabItem) continue;
            throw new IllegalStateException("FML did not install the metadata-aware wool slab ItemBlock for ID " + AxleWoolBlocks.WOOL_SLABS[n].bO);
        }
        WOOL_DOUBLE_SLAB = new AxleWoolDoubleSlab(AxleConfig.WOOL_DOUBLE_SLAB_ID);
        ModLoader.registerBlock((pb)WOOL_DOUBLE_SLAB, AxleWoolDoubleSlabItem.class);
        if (!(yr.e[AxleConfig.WOOL_DOUBLE_SLAB_ID] instanceof AxleWoolDoubleSlabItem)) {
            throw new IllegalStateException("FML did not install the metadata-aware wool double-slab ItemBlock");
        }
        AxleWoolBlocks.enableNeighborBrightness();
        blocksRegistered = true;
    }

    public static void registerNamesAndRecipes() {
        if (recipesRegistered) {
            return;
        }
        for (int i = 0; i < 16; ++i) {
            String string = COLOUR_NAMES[i] + " Wool";
            ModLoader.addName((Object)((Object)WOOL_STAIRS[i]), (String)(string + " Stairs"));
            ModLoader.addName((Object)AxleWoolBlocks.singleSlabStack(i), (String)(string + " Slab"));
            ModLoader.addName((Object)new aan((pb)WOOL_DOUBLE_SLAB, 1, i), (String)(string + " Double Slab"));
            aan aan2 = new aan(pb.ab, 1, i);
            ModLoader.addRecipe((aan)new aan((pb)WOOL_STAIRS[i], 4), (Object[])new Object[]{"#  ", "## ", "###", Character.valueOf('#'), aan2});
            ModLoader.addRecipe((aan)new aan((pb)AxleWoolBlocks.getSingleSlabBlock(i), 6, AxleWoolBlocks.localColourMetadata(i)), (Object[])new Object[]{"###", Character.valueOf('#'), aan2});
        }
        AxleWoolBlocks.verifyRecipeOutputs();
        recipesRegistered = true;
    }

    private static void enableNeighborBrightness() {
        int n;
        for (n = 0; n < WOOL_STAIRS.length; ++n) {
            AxleWoolBlocks.setNeighbourBrightness((pb)WOOL_STAIRS[n]);
            if (pb.s[AxleWoolBlocks.WOOL_STAIRS[n].bO]) continue;
            throw new IllegalStateException("Wool stair neighbour-brightness flag was not enabled for colour " + n);
        }
        for (n = 0; n < WOOL_SLABS.length; ++n) {
            AxleWoolBlocks.setNeighbourBrightness(WOOL_SLABS[n]);
            if (pb.s[AxleWoolBlocks.WOOL_SLABS[n].bO]) continue;
            throw new IllegalStateException("Wool slab neighbour-brightness flag was not enabled for bank " + n);
        }
        ModLoader.getLogger().info("[Axle] Enabled vanilla neighbour-based brightness for all wool stairs and single slabs.");
    }

    private static void setNeighbourBrightness(pb pb2) {
        if (pb2 == null || pb.s == null || pb2.bO < 0 || pb2.bO >= pb.s.length) {
            throw new IllegalStateException("Cannot enable neighbour brightness for an unregistered wool block");
        }
        pb.s[pb2.bO] = true;
    }

    public static int singleSlabBlockIdForColour(int n) {
        AxleWoolBlocks.requireColour(n);
        return AxleConfig.WOOL_SINGLE_SLAB_FIRST_ID + (n >>> 3);
    }

    public static int localColourMetadata(int n) {
        AxleWoolBlocks.requireColour(n);
        return n & 7;
    }

    public static int colourFromSingleSlab(int n, int n2) {
        if (n < AxleConfig.WOOL_SINGLE_SLAB_FIRST_ID || n >= AxleConfig.WOOL_SINGLE_SLAB_FIRST_ID + 2) {
            return -1;
        }
        return n - AxleConfig.WOOL_SINGLE_SLAB_FIRST_ID << 3 | n2 & 7;
    }

    public static boolean isWoolSingleSlabId(int n) {
        return n >= AxleConfig.WOOL_SINGLE_SLAB_FIRST_ID && n < AxleConfig.WOOL_SINGLE_SLAB_FIRST_ID + 2;
    }

    public static AxleWoolSlab getSingleSlabBlock(int n) {
        AxleWoolBlocks.requireColour(n);
        return WOOL_SLABS[n >>> 3];
    }

    public static aan singleSlabStack(int n) {
        AxleWoolBlocks.requireColour(n);
        return new aan((pb)AxleWoolBlocks.getSingleSlabBlock(n), 1, AxleWoolBlocks.localColourMetadata(n));
    }

    public static int colourForType(int n) {
        if (n < 10 || n >= 26) {
            throw new IllegalArgumentException("Not a wool slab type: " + n);
        }
        return n - 10;
    }

    private static void requireColour(int n) {
        if (n < 0 || n >= 16) {
            throw new IllegalArgumentException("Invalid wool colour: " + n);
        }
    }

    private static void verifyRecipeOutputs() {
        for (int i = 0; i < 16; ++i) {
            AxleWoolBlocks.requireExactlyOneRecipe(AxleWoolBlocks.WOOL_STAIRS[i].bO, 0, COLOUR_NAMES[i] + " wool stairs");
            AxleWoolBlocks.requireExactlyOneRecipe(AxleWoolBlocks.singleSlabBlockIdForColour(i), AxleWoolBlocks.localColourMetadata(i), COLOUR_NAMES[i] + " wool slab");
        }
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
}


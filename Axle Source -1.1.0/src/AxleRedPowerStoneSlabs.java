// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import forge.ISpecialResistance;
import forge.ITextureProvider;
import forge.MinecraftForge;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Properties;
import java.util.Set;
import java.util.logging.Logger;
/**
 * Registers the optional RedPower slab family and its mixed-slab variants after RedPower World is available.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleRedPowerStoneSlabs {
    public static final int MIXED_BLOCK_COUNT = 18;
    private static final String CONFIG_SINGLE_KEY = "integration.redPowerStoneSlabs.single";
    private static final String CONFIG_DOUBLE_KEY = "integration.redPowerStoneSlabs.double";
    private static final String CONFIG_MIXED_FIRST_KEY = "integration.redPowerStoneSlabs.mixed.first";
    private static final int SEARCH_START_ID = 192;
    private static final String[] MATERIAL_NAMES = new String[]{"Marble", "Basalt", "Marble Brick", "Basalt Cobblestone", "Basalt Brick"};
    public static AxleRedPowerStoneSlab SINGLE_SLAB;
    public static AxleRedPowerStoneDoubleSlab DOUBLE_SLAB;
    public static final AxleMixedDoubleSlab[] MIXED_DOUBLE_SLABS;
    private static pb sourceStone;
    private static int mixedFirstId;
    private static boolean registered;

    private AxleRedPowerStoneSlabs() {
    }

    /** Registers RedPower-dependent blocks only after the compatibility adapter has resolved the source stone block. */
    public static synchronized void register(pb pb2) {
        if (registered) {
            return;
        }
        if (pb2 == null || !"eloraam.world.BlockCustomStone".equals(pb2.getClass().getName())) {
            throw new IllegalArgumentException("Expected RedPower World's BlockCustomStone source block");
        }
        if (!(pb2 instanceof ITextureProvider) || !(pb2 instanceof ISpecialResistance)) {
            throw new IllegalArgumentException("RedPower World stone block is missing required texture/resistance interfaces");
        }
        Logger logger = ModLoader.getLogger();
        int[] nArray = AxleRedPowerStoneSlabs.resolveBlockIds();
        sourceStone = pb2;
        mixedFirstId = nArray[2];
        SINGLE_SLAB = new AxleRedPowerStoneSlab(nArray[0], pb2);
        DOUBLE_SLAB = new AxleRedPowerStoneDoubleSlab(nArray[1], pb2, SINGLE_SLAB);
        SINGLE_SLAB.setDoubleSlab(DOUBLE_SLAB);
        ModLoader.registerBlock((pb)SINGLE_SLAB, AxleRedPowerStoneSlabItem.class);
        ModLoader.registerBlock((pb)DOUBLE_SLAB, AxleRedPowerStoneDoubleSlabItem.class);
        AxleRedPowerStoneSlabs.verifyItemBlock(nArray[0], AxleRedPowerStoneSlabItem.class, "single slab");
        AxleRedPowerStoneSlabs.verifyItemBlock(nArray[1], AxleRedPowerStoneDoubleSlabItem.class, "double slab");
        for (int i = 0; i < 18; ++i) {
            AxleMixedDoubleSlab axleMixedDoubleSlab;
            AxleRedPowerStoneSlabs.MIXED_DOUBLE_SLABS[i] = axleMixedDoubleSlab = new AxleMixedDoubleSlab(mixedFirstId + i);
            ModLoader.registerBlock((pb)axleMixedDoubleSlab, AxleMixedDoubleSlabItem.class);
            MinecraftForge.setBlockHarvestLevel((pb)axleMixedDoubleSlab, (String)"pickaxe", (int)0);
        }
        AxleRedPowerStoneSlabs.enableNeighbourBrightness(SINGLE_SLAB);
        MinecraftForge.setBlockHarvestLevel((pb)SINGLE_SLAB, (String)"pickaxe", (int)0);
        MinecraftForge.setBlockHarvestLevel((pb)DOUBLE_SLAB, (String)"pickaxe", (int)0);
        AxleRedPowerStoneSlabs.registerMaterialNamesAndRecipes(pb2);
        AxleRedPowerStoneSlabs.registerMixedPairNames();
        registered = true;
        AxleRedPowerStoneSlabs.refreshNEI(logger);
        logger.info("[Axle] Registered five RedPower stone slab variants at block IDs " + nArray[0] + " (single), " + nArray[1] + " (matching double), and mixed pair range " + mixedFirstId + "-" + (mixedFirstId + 18 - 1) + ".");
        logger.info("[Axle] RedPower stone materials now use Axle's shared mixed-slab system; all 280 new ordered RedPower-containing pairs are assigned codes 672-951.");
    }

    private static void registerMaterialNamesAndRecipes(pb pb2) {
        for (int i = 0; i < MATERIAL_NAMES.length; ++i) {
            String string = MATERIAL_NAMES[i] + " Slab";
            ModLoader.addName((Object)new aan((pb)SINGLE_SLAB, 1, i), (String)string);
            ModLoader.addName((Object)new aan((pb)DOUBLE_SLAB, 1, i), (String)("Double " + string));
            ModLoader.addRecipe((aan)new aan((pb)SINGLE_SLAB, 6, i), (Object[])new Object[]{"###", Character.valueOf('#'), new aan(pb2, 1, i)});
        }
    }

    private static void registerMixedPairNames() {
        for (int i = 672; i < 952; ++i) {
            int n = AxleMixedSlabLogic.blockIdForPairCode(i);
            int n2 = AxleMixedSlabLogic.metadataForPairCode(i);
            AxleMixedDoubleSlab axleMixedDoubleSlab = AxleRedPowerStoneSlabs.getMixedDoubleSlab(n);
            if (axleMixedDoubleSlab == null) {
                throw new IllegalStateException("No registered mixed slab block for pair code " + i);
            }
            ModLoader.addName((Object)new aan((pb)axleMixedDoubleSlab, 1, n2), (String)AxleMixedSlabLogic.pairDisplayName(i));
        }
    }

    private static void verifyItemBlock(int n, Class clazz, String string) {
        if (yr.e == null || n >= yr.e.length || !clazz.isInstance(yr.e[n])) {
            throw new IllegalStateException("FML did not install Axle's metadata-aware RedPower " + string + " ItemBlock at ID " + n);
        }
    }

    private static void enableNeighbourBrightness(pb pb2) {
        int n = pb2.bO;
        if (pb.s == null || n < 0 || n >= pb.s.length) {
            throw new IllegalStateException("Minecraft neighbour-brightness registry is unavailable for RedPower slabs");
        }
        pb.s[n] = true;
        if (!pb.s[n]) {
            throw new IllegalStateException("Could not enable neighbour brightness for RedPower slab block " + n);
        }
    }

    public static boolean isSingleSlabId(int n) {
        return SINGLE_SLAB != null && n == AxleRedPowerStoneSlabs.SINGLE_SLAB.bO;
    }

    public static boolean isMixedDoubleSlabId(int n) {
        return mixedFirstId > 0 && n >= mixedFirstId && n < mixedFirstId + 18;
    }

    public static AxleMixedDoubleSlab getMixedDoubleSlab(int n) {
        int n2 = AxleRedPowerStoneSlabs.mixedBlockIndexForId(n);
        return n2 < 0 ? null : MIXED_DOUBLE_SLABS[n2];
    }

    public static int mixedBlockIndexForId(int n) {
        return AxleRedPowerStoneSlabs.isMixedDoubleSlabId(n) ? n - mixedFirstId : -1;
    }

    public static int mixedBlockIdForSlot(int n) {
        if (n < 0 || n >= 280) {
            throw new IllegalArgumentException("Invalid RedPower mixed pair slot: " + n);
        }
        return mixedFirstId + (n >>> 4);
    }

    public static int getMixedFirstId() {
        return mixedFirstId;
    }

    public static int getSingleSlabId() {
        return SINGLE_SLAB == null ? -1 : AxleRedPowerStoneSlabs.SINGLE_SLAB.bO;
    }

    public static pb getSourceStone() {
        return sourceStone;
    }

    public static String getTextureFile() {
        return sourceStone instanceof ITextureProvider ? sourceStone.getTextureFile() : "/terrain.png";
    }

    public static int textureForMaterial(int n, int n2) {
        if (sourceStone == null) {
            return pb.ak.a(n, 0);
        }
        return sourceStone.a(n, n2 & 7);
    }

    public static float getHardness(int n) {
        return sourceStone == null ? 2.0f : sourceStone.getHardness(n & 7);
    }

    public static float explosionResistance(int n) {
        int n2 = n & 7;
        return n2 == 1 || n2 == 3 || n2 == 4 ? 12.0f : 6.0f;
    }

    public static boolean canHarvestBlock(yw yw2, int n) {
        return sourceStone == null || sourceStone.canHarvestBlock(yw2, n & 7);
    }

    public static aan singleSlabStack(int n) {
        if (SINGLE_SLAB == null) {
            throw new IllegalStateException("RedPower slabs are not registered");
        }
        return new aan((pb)SINGLE_SLAB, 1, n & 7);
    }

    private static void refreshNEI(Logger logger) {
        try {
            Class<?> clazz = Class.forName("NEIAxleConfig");
            clazz.getMethod("refreshRedPowerSlabs", new Class[0]).invoke(null, new Object[0]);
        }
        catch (ClassNotFoundException classNotFoundException) {
        }
        catch (Exception exception) {
            logger.warning("[Axle] Could not refresh RedPower slab variants in NEI: " + exception);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    /** Reuses saved slab and mixed-slab IDs; a conflict is an error, not permission to silently move world IDs. */
    private static int[] resolveBlockIds() {
        File file = new File(new File("config"), "Axle.cfg").getAbsoluteFile();
        Properties properties = new Properties();
        try {
            int n;
            int n2;
            int n3;
            Object object;
            File file2 = file.getParentFile();
            if (!file.isFile()) {
                if (file2 != null && !file2.isDirectory() && !file2.mkdirs()) {
                    throw new IOException("Could not create " + file2);
                }
                properties.setProperty("config.version", Integer.toString(2));
            } else {
                object = new FileInputStream(file);
                try {
                    properties.load((InputStream)object);
                }
                finally {
                    ((FileInputStream)object).close();
                }
            }
            object = properties.getProperty(CONFIG_SINGLE_KEY);
            String string = properties.getProperty(CONFIG_DOUBLE_KEY);
            String string2 = properties.getProperty(CONFIG_MIXED_FIRST_KEY);
            if (object == null != (string == null)) {
                throw new IllegalStateException("RedPower stone slab ID configuration is incomplete; both single and double IDs must be present");
            }
            if (object == null && string2 != null) {
                throw new IllegalStateException("RedPower mixed-slab ID range exists without the corresponding single and double slab IDs; refusing to overwrite it");
            }
            if (object == null) {
                int n4;
                n3 = n4 = AxleRedPowerStoneSlabs.findFreeRange(20, null, null);
                n2 = n4 + 1;
                n = n4 + 2;
                properties.setProperty(CONFIG_SINGLE_KEY, Integer.toString(n3));
                properties.setProperty(CONFIG_DOUBLE_KEY, Integer.toString(n2));
                properties.setProperty(CONFIG_MIXED_FIRST_KEY, Integer.toString(n));
            } else {
                n3 = AxleRedPowerStoneSlabs.parseId(CONFIG_SINGLE_KEY, (String)object);
                n2 = AxleRedPowerStoneSlabs.parseId(CONFIG_DOUBLE_KEY, string);
                AxleRedPowerStoneSlabs.verifySavedId(n3, CONFIG_SINGLE_KEY);
                AxleRedPowerStoneSlabs.verifySavedId(n2, CONFIG_DOUBLE_KEY);
                if (n3 == n2) {
                    throw new IllegalStateException("RedPower single and double slab IDs must be distinct");
                }
                if (string2 == null) {
                    n = AxleRedPowerStoneSlabs.findFreeRange(18, n3, n2);
                    properties.setProperty(CONFIG_MIXED_FIRST_KEY, Integer.toString(n));
                } else {
                    n = AxleRedPowerStoneSlabs.parseId(CONFIG_MIXED_FIRST_KEY, string2);
                }
            }
            AxleRedPowerStoneSlabs.verifyAllIds(n3, n2, n);
            if (string2 == null || object == null) {
                try (FileOutputStream fileOutputStream = new FileOutputStream(file);){
                    properties.store(fileOutputStream, "Axle block IDs. Do not change these in an existing world without migrating its saved blocks.");
                }
                ModLoader.getLogger().info("[Axle] Saved RedPower slab IDs in " + file + ".");
            }
            return new int[]{n3, n2, n};
        }
        catch (IOException iOException) {
            throw new IllegalStateException("Could not read or save RedPower slab IDs in " + file + ": " + iOException.getMessage(), iOException);
        }
    }

    private static int parseId(String string, String string2) {
        try {
            return Integer.parseInt(string2.trim());
        }
        catch (NumberFormatException numberFormatException) {
            throw new IllegalStateException("Invalid integer for " + string + ": " + string2, numberFormatException);
        }
    }

    private static int findFreeRange(int n, Integer n2, Integer n3) {
        if (pb.m == null || yr.e == null) {
            throw new IllegalStateException("Final Minecraft block/item registries are unavailable for RedPower slabs");
        }
        HashSet<Integer> hashSet = new HashSet<Integer>(AxleConfig.getReservedBlockIds().keySet());
        if (n2 != null) {
            hashSet.add(n2);
        }
        if (n3 != null) {
            hashSet.add(n3);
        }
        int n4 = Math.min(4095, Math.min(pb.m.length - 1, yr.e.length - 1));
        int n5 = 192;
        while (n5 + n - 1 <= n4) {
            if (AxleRedPowerStoneSlabs.rangeIsFree(n5, n, hashSet)) {
                return n5;
            }
            ++n5;
        }
        throw new IllegalStateException("No free contiguous range of " + n + " block/item IDs is available for RedPower mixed slabs");
    }

    private static boolean rangeIsFree(int n, int n2, Set<Integer> set) {
        for (int i = n; i < n + n2; ++i) {
            if (!set.contains(i) && pb.m[i] == null && yr.e[i] == null) continue;
            return false;
        }
        return true;
    }

    private static void verifySavedId(int n, String string) {
        if (pb.m == null || yr.e == null || n <= 0 || n > 4095 || n >= pb.m.length || n >= yr.e.length) {
            throw new IllegalStateException("Configured RedPower slab ID " + n + " for " + string + " is outside the supported registry range");
        }
        if (AxleConfig.getReservedBlockIds().containsKey(n)) {
            throw new IllegalStateException("Configured RedPower slab ID " + n + " for " + string + " conflicts with an Axle block ID");
        }
        if (pb.m[n] != null || yr.e[n] != null) {
            throw new IllegalStateException("Configured RedPower slab ID " + n + " for " + string + " is already occupied; the saved assignment was not changed automatically");
        }
    }

    private static void verifyAllIds(int n, int n2, int n3) {
        AxleRedPowerStoneSlabs.verifySavedId(n, CONFIG_SINGLE_KEY);
        AxleRedPowerStoneSlabs.verifySavedId(n2, CONFIG_DOUBLE_KEY);
        if (n == n2) {
            throw new IllegalStateException("RedPower slab IDs overlap");
        }
        HashSet<Integer> hashSet = new HashSet<Integer>(AxleConfig.getReservedBlockIds().keySet());
        hashSet.add(n);
        hashSet.add(n2);
        if (n3 <= 0 || n3 + 18 - 1 > 4095 || n3 + 18 - 1 >= pb.m.length || n3 + 18 - 1 >= yr.e.length) {
            throw new IllegalStateException("Configured RedPower mixed slab ID range is invalid: " + n3);
        }
        int n4 = n3 + 18 - 1;
        if (n >= n3 && n <= n4 || n2 >= n3 && n2 <= n4) {
            throw new IllegalStateException("RedPower single/double slab IDs overlap the mixed-slab range");
        }
        if (!AxleRedPowerStoneSlabs.rangeIsFree(n3, 18, hashSet)) {
            throw new IllegalStateException("Configured RedPower mixed slab block IDs beginning at " + n3 + " are occupied or conflict with another Axle block; the saved assignment was not changed automatically");
        }
    }

    static {
        MIXED_DOUBLE_SLABS = new AxleMixedDoubleSlab[18];
    }
}


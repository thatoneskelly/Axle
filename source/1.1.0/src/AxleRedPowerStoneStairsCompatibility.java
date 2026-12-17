// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.ModContainer;
import forge.ISpecialResistance;
import forge.ITextureProvider;
import forge.MinecraftForge;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Properties;
import java.util.logging.Logger;
/**
 * Detects RedPower World, resolves its registered stone block, and registers the five Axle-owned stone stair variants.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleRedPowerStoneStairsCompatibility
implements AxleCompatibilityIntegration {
    private static final String REDPOWER_WORLD_CLASS = "RedPowerWorld";
    private static final String REDPOWER_STONE_CLASS = "eloraam.world.BlockCustomStone";
    private static final String CONFIG_KEY = "integration.redPowerStoneStairs.first";
    private static final int VARIANT_COUNT = 5;
    private static final int SEARCH_START_ID = 192;
    private static final int[] MATERIAL_METADATA = new int[]{0, 1, 2, 3, 4};
    private static final String[] INTERNAL_NAMES = new String[]{"marble", "basalt", "marble_brick", "basalt_cobblestone", "basalt_brick"};
    private static final String[] DISPLAY_NAMES = new String[]{"Marble Stairs", "Basalt Stairs", "Marble Brick Stairs", "Basalt Cobblestone Stairs", "Basalt Brick Stairs"};

    @Override
    public String getDisplayName() {
        return "RedPower World stone building blocks";
    }

    @Override
    public String[] getModNames() {
        return new String[]{"RedPower 2 World", "RedPower World", "RedPower 2"};
    }

    @Override
    public String[] getModClassNames() {
        return new String[]{"mod_RedPowerWorld"};
    }

    @Override
    /** Resolves RedPower World reflectively so Axle still loads when RedPower is absent. */
    public void initialize(ModContainer modContainer) {
        Logger logger = ModLoader.getLogger();
        pb pb2 = AxleRedPowerStoneStairsCompatibility.resolveSourceStone();
        int n = AxleRedPowerStoneStairsCompatibility.resolveBlockIds();
        AxleRedPowerStoneStairsCompatibility.verifyTargetRange(n);
        for (int i = 0; i < 5; ++i) {
            int n2 = n + i;
            AxleRedPowerStoneStairs axleRedPowerStoneStairs = new AxleRedPowerStoneStairs(n2, pb2, MATERIAL_METADATA[i], INTERNAL_NAMES[i]);
            ModLoader.registerBlock((pb)axleRedPowerStoneStairs);
            ModLoader.addName((Object)((Object)axleRedPowerStoneStairs), (String)DISPLAY_NAMES[i]);
            ModLoader.addRecipe((aan)new aan((pb)axleRedPowerStoneStairs, 4), (Object[])new Object[]{"#  ", "## ", "###", Character.valueOf('#'), new aan(pb2, 1, MATERIAL_METADATA[i])});
            AxleRedPowerStoneStairsCompatibility.enableNeighbourBrightness((pb)axleRedPowerStoneStairs);
            MinecraftForge.setBlockHarvestLevel((pb)axleRedPowerStoneStairs, (String)"pickaxe", (int)0);
        }
        logger.info("[Axle] Registered five optional RedPower World stone stair variants at block IDs " + n + "-" + (n + 5 - 1) + ": Marble, Basalt, Marble Brick, Basalt Cobblestone and Basalt Brick.");
        logger.info("[Axle] RedPower stair recipes use the original BlockCustomStone metadata 0-4; stair orientation remains in each Axle block's own metadata.");
        AxleRedPowerStoneSlabs.register(pb2);
    }

    private static pb resolveSourceStone() {
        try {
            ClassLoader classLoader = Loader.instance().getModClassLoader();
            Class<?> clazz = Class.forName(REDPOWER_WORLD_CLASS, true, classLoader);
            Field field = clazz.getDeclaredField("blockStone");
            field.setAccessible(true);
            Object object = field.get(null);
            if (!(object instanceof pb) || !REDPOWER_STONE_CLASS.equals(object.getClass().getName())) {
                throw new IllegalStateException("RedPower World blockStone is not the expected BlockCustomStone class");
            }
            pb pb2 = (pb)object;
            int n = pb2.bO;
            if (n <= 0 || pb.m == null || n >= pb.m.length || pb.m[n] != pb2) {
                throw new IllegalStateException("RedPower BlockCustomStone is not registered in the final block registry");
            }
            if (!(pb2 instanceof ITextureProvider) || !(pb2 instanceof ISpecialResistance)) {
                throw new IllegalStateException("RedPower BlockCustomStone is missing expected texture/resistance interfaces");
            }
            pb2.getClass().getMethod("getHardness", Integer.TYPE);
            pb2.getClass().getMethod("a", Integer.TYPE, Integer.TYPE);
            return pb2;
        }
        catch (ReflectiveOperationException reflectiveOperationException) {
            throw new IllegalStateException("Could not resolve RedPower World's registered BlockCustomStone", reflectiveOperationException);
        }
        catch (LinkageError linkageError) {
            throw new IllegalStateException("Could not link RedPower World's BlockCustomStone", linkageError);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static int resolveBlockIds() {
        File file = new File(new File("config"), "Axle.cfg").getAbsoluteFile();
        Properties properties = new Properties();
        try {
            try (FileInputStream fileInputStream = new FileInputStream(file);){
                properties.load(fileInputStream);
            }
            String string = properties.getProperty(CONFIG_KEY);
            if (string != null) {
                int n;
                try {
                    n = Integer.parseInt(string.trim());
                }
                catch (NumberFormatException numberFormatException) {
                    throw new IllegalStateException("Invalid integer for integration.redPowerStoneStairs.first: " + string, numberFormatException);
                }
                return n;
            }
            int n = AxleRedPowerStoneStairsCompatibility.findFreeRange();
            properties.setProperty(CONFIG_KEY, Integer.toString(n));
            try (FileOutputStream fileOutputStream = new FileOutputStream(file);){
                properties.store(fileOutputStream, "Axle block IDs. Do not change these in an existing world without migrating its saved blocks.");
            }
            ModLoader.getLogger().info("[Axle] Allocated RedPower stone stair block IDs " + n + "-" + (n + 5 - 1) + " and saved " + CONFIG_KEY + " to Axle.cfg.");
            return n;
        }
        catch (IOException iOException) {
            throw new IllegalStateException("Could not read or save RedPower stair IDs in " + file, iOException);
        }
    }

    private static int findFreeRange() {
        if (pb.m == null || yr.e == null) {
            throw new IllegalStateException("Final Minecraft block/item registries are unavailable");
        }
        int n = Math.min(pb.m.length, yr.e.length) - 5;
        for (int i = 192; i <= n; ++i) {
            boolean bl = true;
            for (int j = 0; j < 5; ++j) {
                int n2 = i + j;
                if (pb.m[n2] == null && yr.e[n2] == null) continue;
                bl = false;
                break;
            }
            if (!bl) continue;
            return i;
        }
        throw new IllegalStateException("No free contiguous range of 5 block/item IDs is available for RedPower stone stairs");
    }

    private static void verifyTargetRange(int n) {
        if (pb.m == null || yr.e == null) {
            throw new IllegalStateException("Final Minecraft block/item registries are unavailable");
        }
        int n2 = n + 5 - 1;
        if (n <= 0 || n2 >= pb.m.length || n2 >= yr.e.length) {
            throw new IllegalStateException("Configured RedPower stair ID range " + n + "-" + n2 + " is outside the available block/item registries");
        }
        for (int i = 0; i < 5; ++i) {
            int n3 = n + i;
            if (pb.m[n3] == null && yr.e[n3] == null) continue;
            throw new IllegalStateException("Configured RedPower stair block ID " + n3 + " is already occupied (block=" + AxleRedPowerStoneStairsCompatibility.describe(pb.m[n3]) + ", item=" + AxleRedPowerStoneStairsCompatibility.describe(yr.e[n3]) + "). The saved ID assignment was not changed automatically.");
        }
    }

    private static String describe(Object object) {
        return object == null ? "free" : object.getClass().getName();
    }

    private static void enableNeighbourBrightness(pb pb2) {
        int n = pb2.bO;
        if (pb.s == null || n < 0 || n >= pb.s.length) {
            throw new IllegalStateException("Minecraft neighbour-brightness registry is unavailable for RedPower stairs");
        }
        pb.s[n] = true;
        if (!pb.s[n]) {
            throw new IllegalStateException("Could not enable neighbour brightness for RedPower stairs block " + n);
        }
    }
}


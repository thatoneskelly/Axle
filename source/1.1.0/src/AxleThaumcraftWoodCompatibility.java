// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import cpw.mods.fml.common.ModContainer;
import forge.IFuelHandler;
import forge.MinecraftForge;
import java.lang.reflect.Method;
import java.util.logging.Logger;
/**
 * Detects Thaumcraft custom wood and connects its logs to Axle’s directional-log rendering path.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleThaumcraftWoodCompatibility
implements AxleCompatibilityIntegration {
    private static final String BLOCK_CLASS = "thaumcraft.world.BlockCustomWood";
    private static int customWoodBlockId = -1;

    @Override
    public String getDisplayName() {
        return "Thaumcraft 2 custom wood directional logs";
    }

    @Override
    public String[] getModNames() {
        return new String[]{"Thaumcraft", "ThaumCraft", "Thaumcraft 2"};
    }

    @Override
    public String[] getModClassNames() {
        return new String[]{"mod_ThaumCraft"};
    }

    @Override
    public void initialize(ModContainer modContainer) {
        Logger logger = ModLoader.getLogger();
        try {
            ClassLoader classLoader = modContainer.getMod().getClass().getClassLoader();
            Class<?> clazz = Class.forName("mod_ThaumCraft", false, classLoader);
            if (clazz == null) {
                logger.warning("[Axle] Thaumcraft entrypoint could not be resolved; directional wood support is disabled.");
                return;
            }
            Class<?> clazz2 = Class.forName(BLOCK_CLASS, false, classLoader);
            int n = -1;
            int n2 = 0;
            for (int i = 0; i < pb.m.length; ++i) {
                pb pb2 = pb.m[i];
                if (pb2 == null || !BLOCK_CLASS.equals(pb2.getClass().getName())) continue;
                n = i;
                ++n2;
            }
            if (n2 != 1 || n < 0) {
                logger.warning("[Axle] Thaumcraft was detected, but expected exactly one registered BlockCustomWood; found " + n2 + ". Directional wood support is disabled.");
                return;
            }
            if (AxleThaumcraftWoodCompatibility.readPatchVersion(clazz2) != 17) {
                logger.warning("[Axle] Thaumcraft BlockCustomWood patch is missing or incompatible. Directional wood support is disabled.");
                return;
            }
            Class<?> clazz3 = Class.forName("ThaumCraftCore", false, classLoader);
            if (AxleThaumcraftWoodCompatibility.readPatchVersion(clazz3) != 16) {
                logger.warning("[Axle] Thaumcraft taint/greenification patch is missing or incompatible. Directional wood support is disabled.");
                return;
            }
            clazz2.getDeclaredMethod("d", new Class[0]);
            clazz2.getDeclaredMethod("c", xd.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            AxleThaumcraftWoodCompatibility.verifyMetadataMethod(clazz2, 2, 0);
            AxleThaumcraftWoodCompatibility.verifyMetadataMethod(clazz2, 3, 0);
            AxleThaumcraftWoodCompatibility.verifyMetadataMethod(clazz2, 4, 1);
            AxleThaumcraftWoodCompatibility.verifyMetadataMethod(clazz2, 10, 1);
            AxleThaumcraftWoodCompatibility.verifyMetadataMethod(clazz2, 11, 5);
            AxleThaumcraftWoodCompatibility.verifyMetadataMethod(clazz2, 12, 5);
            AxleThaumcraftWoodCompatibility.verifyMetadataMethod(clazz2, 13, 14);
            AxleThaumcraftWoodCompatibility.verifyMetadataMethod(clazz2, 15, 14);
            customWoodBlockId = n;
            MinecraftForge.registerFuelHandler((IFuelHandler)new AxleThaumcraftWoodFuelHandler(n));
            logger.info("[Axle] Thaumcraft 2.1.6d BlockCustomWood detected at block ID " + n + ". Original metadata 0, 1, 5, 6-9, and 14 is retained; Axle horizontal orientations use 2-4 and 10-13,15.");
            logger.info("[Axle] Registered Thaumcraft directional-log fuel handling through Forge; the Thaumcraft ModLoader entrypoint remains unpatched.");
        }
        catch (NoSuchMethodException noSuchMethodException) {
            logger.warning("[Axle] Thaumcraft BlockCustomWood patch is incomplete: " + noSuchMethodException + ". Directional wood support is disabled.");
        }
        catch (Throwable throwable) {
            logger.warning("[Axle] Could not initialize Thaumcraft wood compatibility: " + throwable + ". Directional wood support is disabled.");
        }
    }

    private static int readPatchVersion(Class<?> clazz) throws Exception {
        Method method = clazz.getDeclaredMethod("axle$patchVersion", new Class[0]);
        method.setAccessible(true);
        Object object = method.invoke(null, new Object[0]);
        if (!(object instanceof Integer)) {
            return -1;
        }
        return (Integer)object;
    }

    private static void verifyMetadataMethod(Class<?> clazz, int n, int n2) throws Exception {
        Method method = clazz.getDeclaredMethod("axle$baseMetadata", Integer.TYPE);
        method.setAccessible(true);
        Object object = method.invoke(null, n);
        if (!(object instanceof Integer) || (Integer)object != n2) {
            throw new IllegalStateException("Thaumcraft metadata mapping mismatch for " + n);
        }
    }

    static boolean isCustomWoodBlock(pb pb2) {
        return customWoodBlockId >= 0 && pb2 != null && BLOCK_CLASS.equals(pb2.getClass().getName()) && pb2.bO == customWoodBlockId;
    }

    static int getRegisteredBlockId() {
        return customWoodBlockId;
    }
}


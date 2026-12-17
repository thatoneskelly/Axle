// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import cpw.mods.fml.common.ModContainer;
import java.lang.reflect.Method;
import java.util.logging.Logger;
/**
 * Recognizes IC2 rubberwood and supplies the narrow metadata and texture bridge used by the directional-log renderer.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleIC2RubberWoodCompatibility
implements AxleCompatibilityIntegration {
    private static final String BLOCK_CLASS = "ic2.common.BlockRubWood";
    private static int rubberWoodBlockId = -1;

    @Override
    public String getDisplayName() {
        return "IndustrialCraft 2 rubberwood directional logs";
    }

    @Override
    public String[] getModNames() {
        return new String[]{"IndustrialCraft 2", "IC2"};
    }

    @Override
    public String[] getModClassNames() {
        return new String[]{"mod_IC2"};
    }

    @Override
    public void initialize(ModContainer modContainer) {
        Object object;
        Logger logger = ModLoader.getLogger();
        Object object2 = null;
        int n = -1;
        int n2 = 0;
        for (int i = 0; i < pb.m.length; ++i) {
            object = pb.m[i];
            if (object == null || !BLOCK_CLASS.equals(object.getClass().getName())) continue;
            object2 = object;
            n = i;
            ++n2;
        }
        if (n2 != 1 || object2 == null) {
            logger.warning("[Axle] IC2 was detected, but expected exactly one registered ic2.common.BlockRubWood block; found " + n2 + ". Directional rubberwood support is disabled.");
            return;
        }
        try {
            Method method = object2.getClass().getDeclaredMethod("axle$patchVersion", new Class[0]);
            object = method.invoke(null, new Object[0]);
            if (!(object instanceof Integer) || (Integer)object != 13) {
                logger.warning("[Axle] IC2 BlockRubWood has an incompatible Axle class patch version. Directional rubberwood support is disabled.");
                return;
            }
            object2.getClass().getDeclaredMethod("d", new Class[0]);
            object2.getClass().getDeclaredMethod("c", xd.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            object2.getClass().getDeclaredMethod("d", ali.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            object2.getClass().getDeclaredMethod("axle$placedMetadataForSide", Integer.TYPE);
            AxleIC2RubberWoodCompatibility.verifyToolPatch(object2.getClass().getClassLoader(), "ic2.common.ItemTreetap");
            AxleIC2RubberWoodCompatibility.verifyToolPatch(object2.getClass().getClassLoader(), "ic2.common.ItemTreetapElectric");
        }
        catch (NoSuchMethodException noSuchMethodException) {
            logger.warning("[Axle] IC2 BlockRubWood was found at block ID " + n + ", but the matching Prism class patch is absent. IC2 rubberwood remains unmodified.");
            return;
        }
        catch (Exception exception) {
            logger.warning("[Axle] Could not verify the IC2 rubberwood patch: " + exception);
            return;
        }
        catch (LinkageError linkageError) {
            logger.warning("[Axle] Could not link the IC2 rubberwood patch: " + linkageError);
            return;
        }
        rubberWoodBlockId = n;
        logger.info("[Axle] IC2 1.97 BlockRubWood detected at block ID " + n + ". Original IC2 metadata 0-11 is preserved; Axle directional placements use metadata 12-14.");
    }

    private static void verifyToolPatch(ClassLoader classLoader, String string) throws Exception {
        Class<?> clazz = Class.forName(string, false, classLoader);
        Method method = clazz.getDeclaredMethod("axle$patchVersion", new Class[0]);
        Object object = method.invoke(null, new Object[0]);
        if (!(object instanceof Integer) || (Integer)object != 13) {
            throw new NoSuchMethodException(string + " has an incompatible Axle patch version");
        }
    }

    static boolean isRubberWoodBlock(pb pb2) {
        return rubberWoodBlockId >= 0 && pb2 != null && BLOCK_CLASS.equals(pb2.getClass().getName()) && pb2.bO == rubberWoodBlockId;
    }

    static int getRegisteredBlockId() {
        return rubberWoodBlockId;
    }
}


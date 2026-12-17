// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import cpw.mods.fml.common.ModContainer;
import java.lang.reflect.Method;
import java.util.logging.Logger;
/**
 * Recognizes RedPower World rubberwood and translates its metadata for directional-log rendering.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleRedPowerRubberWoodCompatibility
implements AxleCompatibilityIntegration {
    private static final String BLOCK_CLASS = "eloraam.world.BlockCustomLog";
    private static int rubberWoodBlockId = -1;

    @Override
    public String getDisplayName() {
        return "RedPower World rubberwood directional logs";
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
            logger.warning("[Axle] RedPower World was detected, but expected exactly one registered eloraam.world.BlockCustomLog block; found " + n2 + ". Directional rubberwood support is disabled.");
            return;
        }
        try {
            Method method = object2.getClass().getDeclaredMethod("axle$patchVersion", new Class[0]);
            object = method.invoke(null, new Object[0]);
            if (!(object instanceof Integer) || (Integer)object != 14) {
                logger.warning("[Axle] RedPower BlockCustomLog has an incompatible Axle class patch version. Directional rubberwood support is disabled.");
                return;
            }
            object2.getClass().getDeclaredMethod("d", new Class[0]);
            object2.getClass().getDeclaredMethod("a", Integer.TYPE, Integer.TYPE);
            object2.getClass().getDeclaredMethod("c", Integer.TYPE);
            object2.getClass().getDeclaredMethod("c", xd.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            object2.getClass().getDeclaredMethod("axle$placedMetadataForSide", Integer.TYPE);
        }
        catch (NoSuchMethodException noSuchMethodException) {
            logger.warning("[Axle] RedPower BlockCustomLog was found at block ID " + n + ", but the matching Prism class patch is absent. RedPower rubberwood remains unmodified.");
            return;
        }
        catch (Exception exception) {
            logger.warning("[Axle] Could not verify the RedPower rubberwood patch: " + exception);
            return;
        }
        catch (LinkageError linkageError) {
            logger.warning("[Axle] Could not link the RedPower rubberwood patch: " + linkageError);
            return;
        }
        rubberWoodBlockId = n;
        logger.info("[Axle] RedPower World 2.0pr5b2 BlockCustomLog detected at block ID " + n + ". Original metadata 0-1 is preserved; Axle player placements use metadata 2 (Y), 3 (Z), and 4 (X).");
    }

    static boolean isRubberWoodBlock(pb pb2) {
        return rubberWoodBlockId >= 0 && pb2 != null && BLOCK_CLASS.equals(pb2.getClass().getName()) && pb2.bO == rubberWoodBlockId;
    }

    static int getRegisteredBlockId() {
        return rubberWoodBlockId;
    }
}


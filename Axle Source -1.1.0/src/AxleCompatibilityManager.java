// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import cpw.mods.fml.common.ModContainer;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 * Coordinates the optional integrations after the other mods have completed registration.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleCompatibilityManager {
    private static boolean initialized;

    private AxleCompatibilityManager() {
    }

    /** Initializes supported adapters independently; one optional integration failure does not disable Axle itself. */
    public static synchronized void initialize() {
        if (initialized) {
            return;
        }
        initialized = true;
        Logger logger = ModLoader.getLogger();
        List<AxleCompatibilityIntegration> list = AxleCompatibilityManager.createIntegrations();
        int n = 0;
        int n2 = 0;
        logger.info("[Axle] Scanning optional mod compatibility integrations.");
        for (AxleCompatibilityIntegration axleCompatibilityIntegration : list) {
            ModContainer modContainer = AxleModDetector.findLoadedMod(axleCompatibilityIntegration.getModNames(), axleCompatibilityIntegration.getModClassNames());
            if (modContainer == null) continue;
            ++n;
            String string = AxleModDetector.safeName(modContainer);
            logger.info("[Axle] Detected " + axleCompatibilityIntegration.getDisplayName() + " (FML name: " + string + ").");
            try {
                axleCompatibilityIntegration.initialize(modContainer);
                ++n2;
            }
            catch (Exception exception) {
                logger.log(Level.WARNING, "[Axle] Compatibility integration failed: " + axleCompatibilityIntegration.getDisplayName() + ". Axle will continue without its optional integration.", exception);
            }
            catch (LinkageError linkageError) {
                logger.log(Level.WARNING, "[Axle] Compatibility integration could not link: " + axleCompatibilityIntegration.getDisplayName() + ". Axle will continue without its optional integration.", linkageError);
            }
        }
        logger.info("[Axle] Compatibility scan complete: " + n + " integration(s) detected, " + n2 + " initialized.");
    }

    private static List<AxleCompatibilityIntegration> createIntegrations() {
        ArrayList<AxleCompatibilityIntegration> arrayList = new ArrayList<AxleCompatibilityIntegration>();
        arrayList.add(new AxleTreeCapitatorCompatibility());
        arrayList.add(new AxleIC2RubberWoodCompatibility());
        arrayList.add(new AxleRedPowerRubberWoodCompatibility());
        arrayList.add(new AxleRedPowerStoneStairsCompatibility());
        arrayList.add(new AxleThaumcraftWoodCompatibility());
        return arrayList;
    }
}


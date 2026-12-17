// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import cpw.mods.fml.common.ModContainer;
import java.util.logging.Logger;
/**
 * Checks the TreeCapitator BlockTree replacement and confirms compatibility with Axle’s vanilla-log-ID renderer bridge.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleTreeCapitatorCompatibility
implements AxleCompatibilityIntegration {
    private static final String EXPECTED_BLOCK_CLASS = "bspkrs.treecapitator.BlockTree";

    @Override
    public String getDisplayName() {
        return "TreeCapitator directional-log rendering";
    }

    @Override
    public String[] getModNames() {
        return new String[]{"TreeCapitator"};
    }

    @Override
    public String[] getModClassNames() {
        return new String[]{"mod_treecapitator"};
    }

    @Override
    public void initialize(ModContainer modContainer) {
        Logger logger = ModLoader.getLogger();
        int n = pb.J.bO;
        pb pb2 = pb.m[n];
        if (pb2 == null) {
            logger.warning("[Axle] TreeCapitator is present, but the vanilla log registry slot is empty. Directional-log compatibility could not be confirmed.");
            return;
        }
        if (!(pb2 instanceof pp)) {
            logger.warning("[Axle] TreeCapitator is present, but the registered log block is not an Axle BlockLog implementation (" + pb2.getClass().getName() + "). The TreeCapitator log replacement may bypass Axle's directional renderer.");
            return;
        }
        String string = pb2.getClass().getName();
        if (EXPECTED_BLOCK_CLASS.equals(string)) {
            logger.info("[Axle] TreeCapitator's BlockTree extends Axle's patched BlockLog class. Subclass-aware renderer dispatch is active; no third-party classes are modified.");
        } else {
            logger.info("[Axle] TreeCapitator's registered log replacement is Axle-compatible (" + string + "). Subclass-aware renderer dispatch is active.");
        }
    }
}


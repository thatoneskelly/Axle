// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
/**
 * Applies the established wool-only mining-speed adjustment without replacing vanilla shears.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */
public final class AxleWoolMiningSpeed {
    public static final int VANILLA_SHEARS_ITEM_ID = 359;
    public static final float SHEARS_PROGRESS_MULTIPLIER = 5.0f;

    private AxleWoolMiningSpeed() {
    }

    public static float applyShearsBonus(float f, yw yw2) {
        if (yw2 == null) {
            return f;
        }
        return AxleWoolMiningSpeed.applyShearsBonus(f, yw2.av());
    }

    static float applyShearsBonus(float f, aan aan2) {
        if (f <= 0.0f || aan2 == null || aan2.c != 359) {
            return f;
        }
        yr yr2 = aan2.a();
        if (!(yr2 instanceof bh)) {
            return f;
        }
        return f * 5.0f;
    }
}


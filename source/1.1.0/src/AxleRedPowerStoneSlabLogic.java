// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
/**
 * Decodes RedPower slab material and half metadata and determines when two RedPower halves may combine.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */
public final class AxleRedPowerStoneSlabLogic {
    private AxleRedPowerStoneSlabLogic() {
    }

    public static int materialMetadata(int n) {
        return n & 7;
    }

    public static boolean isUpperHalf(int n) {
        return (n & 8) != 0;
    }

    public static int placedMetadata(int n, boolean bl) {
        int n2 = n & 7;
        return bl ? n2 | 8 : n2;
    }

    /** Compares material metadata independently of the upper-half bit. */
    public static boolean shouldCombine(int n, int n2, int n3, int n4, int n5) {
        if (n != n2) {
            return false;
        }
        if (AxleRedPowerStoneSlabLogic.materialMetadata(n3) != AxleRedPowerStoneSlabLogic.materialMetadata(n4)) {
            return false;
        }
        boolean bl = AxleRedPowerStoneSlabLogic.isUpperHalf(n3);
        return n5 == 1 && !bl || n5 == 0 && bl;
    }

    public static int combinedMetadata(int n, int n2) {
        if (AxleRedPowerStoneSlabLogic.materialMetadata(n) != AxleRedPowerStoneSlabLogic.materialMetadata(n2)) {
            throw new IllegalArgumentException("Cannot combine different RedPower stone slab materials");
        }
        return AxleRedPowerStoneSlabLogic.materialMetadata(n);
    }
}


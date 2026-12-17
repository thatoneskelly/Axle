// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
/**
 * Shared metadata and compatibility rules for wooden single-slab halves.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */
public final class AxleWoodSlabLogic {
    private AxleWoodSlabLogic() {
    }

    public static boolean shouldCombine(int n, int n2, int n3, int n4, int n5) {
        if (n != n2) {
            return false;
        }
        int n6 = n3 & 3;
        int n7 = n4 & 3;
        if (n6 != n7) {
            return false;
        }
        boolean bl = (n3 & 8) != 0;
        return n5 == 1 && !bl || n5 == 0 && bl;
    }

    public static int combinedMetadata(int n, int n2) {
        return n & n2 & 3;
    }
}


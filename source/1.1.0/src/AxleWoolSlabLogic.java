// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
/**
 * Shared metadata and matching rules for wool slab halves.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */
public final class AxleWoolSlabLogic {
    private AxleWoolSlabLogic() {
    }

    public static boolean shouldCombine(int n, int n2, int n3, int n4, int n5) {
        int n6 = AxleWoolBlocks.colourFromSingleSlab(n, n2);
        int n7 = AxleWoolBlocks.colourFromSingleSlab(n3, n4);
        if (n6 < 0 || n7 < 0 || n6 != n7) {
            return false;
        }
        boolean bl = (n2 & 8) != 0;
        return n5 == 1 && !bl || n5 == 0 && bl;
    }

    public static int combinedMetadata(int n, int n2) {
        int n3 = AxleWoolBlocks.colourFromSingleSlab(n, n2);
        if (n3 < 0) {
            throw new IllegalArgumentException("Target is not a wool single slab");
        }
        return n3;
    }
}


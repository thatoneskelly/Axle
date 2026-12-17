// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
/**
 * Compatibility holder for former stair diagnostics. In the release build its recording methods are inert and return disabled/empty results.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */
public final class CornerStairsDebugState {
    private static volatile Snapshot lastPlacement;
    private static volatile int neighborUpdateCount;
    private static volatile int lastNeighborX;
    private static volatile int lastNeighborY;
    private static volatile int lastNeighborZ;
    private static volatile int lastChangedBlockId;
    private static volatile int renderRefreshCount;
    private static volatile int lastRefreshX;
    private static volatile int lastRefreshY;
    private static volatile int lastRefreshZ;
    private static volatile String lastRefreshCause;

    private CornerStairsDebugState() {
    }

    public static void recordNeighborUpdate(int n, int n2, int n3, int n4) {
    }

    public static int getNeighborUpdateCount() {
        return 0;
    }

    public static String getLastNeighborUpdateText() {
        return "disabled";
    }

    public static void recordRenderRefresh(int n, int n2, int n3, String string) {
    }

    public static int getRenderRefreshCount() {
        return 0;
    }

    public static String getLastRenderRefreshText() {
        return "disabled";
    }

    public static void recordPlacement(int n, int n2, int n3, int n4, int n5, int n6, int n7, double d, double d2, double d3, boolean bl, String string, int n8, int n9) {
    }

    public static Snapshot getLastPlacement() {
        return null;
    }

    static {
        lastRefreshCause = "none";
    }

    public static final class Snapshot {
        public final int stairX;
        public final int stairY;
        public final int stairZ;
        public final int supportX;
        public final int supportY;
        public final int supportZ;
        public final int side;
        public final double localHitX;
        public final double localHitY;
        public final double localHitZ;
        public final boolean exactMouseOver;
        public final String reason;
        public final int metadata;
        public final int shape;

        private Snapshot(int n, int n2, int n3, int n4, int n5, int n6, int n7, double d, double d2, double d3, boolean bl, String string, int n8, int n9) {
            this.stairX = n;
            this.stairY = n2;
            this.stairZ = n3;
            this.supportX = n4;
            this.supportY = n5;
            this.supportZ = n6;
            this.side = n7;
            this.localHitX = d;
            this.localHitY = d2;
            this.localHitZ = d3;
            this.exactMouseOver = bl;
            this.reason = string;
            this.metadata = n8;
            this.shape = n9;
        }
    }
}


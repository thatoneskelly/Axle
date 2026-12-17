// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import net.minecraft.client.Minecraft;
/**
 * Reads the original mouse-over hit information and converts it into vanilla-style stair placement decisions.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class CornerStairsPlacement {
    private CornerStairsPlacement() {
    }

    public static int facingMetadataFromYaw(float f) {
        int n = (int)Math.floor((double)(f * 4.0f / 360.0f) + 0.5) & 3;
        switch (n) {
            case 0: {
                return 2;
            }
            case 1: {
                return 1;
            }
            case 2: {
                return 3;
            }
        }
        return 0;
    }

    /** Uses the original hit vector captured by Minecraft before placement mutates the world. */
    public static Decision readOriginalMouseOver(xd xd2, int n, int n2, int n3, acq acq2) {
        return CornerStairsPlacement.readOriginalMouseOver(xd2, n, n2, n3, acq2, 4);
    }

    public static Decision readOriginalMouseOver(xd xd2, int n, int n2, int n3, acq acq2, int n4) {
        int n5 = xd2.e(n, n2, n3) & n4;
        Minecraft minecraft = ModLoader.getMinecraftInstance();
        if (minecraft == null) {
            return Decision.fallback(n5, -1, -1, -1, -1, Double.NaN, Double.NaN, Double.NaN, "Minecraft client unavailable");
        }
        if (!(acq2 instanceof yw)) {
            return Decision.fallback(n5, -1, -1, -1, -1, Double.NaN, Double.NaN, Double.NaN, "placer is not a player");
        }
        pl pl2 = minecraft.z;
        if (pl2 == null) {
            return Decision.fallback(n5, -1, -1, -1, -1, Double.NaN, Double.NaN, Double.NaN, "no original mouse-over hit");
        }
        if (pl2.a != aat.a) {
            return Decision.fallback(n5, pl2.b, pl2.c, pl2.d, pl2.e, Double.NaN, Double.NaN, Double.NaN, "original hit is not a block");
        }
        if (pl2.e < 0 || pl2.e > 5 || pl2.f == null) {
            return Decision.fallback(n5, pl2.b, pl2.c, pl2.d, pl2.e, Double.NaN, Double.NaN, Double.NaN, "original hit has no valid face/vector");
        }
        double d = pl2.f.a - (double)pl2.b;
        double d2 = pl2.f.b - (double)pl2.c;
        double d3 = pl2.f.c - (double)pl2.d;
        if (!CornerStairsLogic.isExpectedSupportBlock(n, n2, n3, pl2.e, pl2.b, pl2.c, pl2.d)) {
            return Decision.fallback(n5, pl2.b, pl2.c, pl2.d, pl2.e, d, d2, d3, "mouse-over block is not the placed block's support block");
        }
        if (!CornerStairsLogic.isLocalHitInsideBlock(d, d2, d3)) {
            return Decision.fallback(n5, pl2.b, pl2.c, pl2.d, pl2.e, d, d2, d3, "mouse-over point falls outside its hit block");
        }
        d2 = Math.max(0.0, Math.min(1.0, d2));
        int n6 = CornerStairsLogic.placementHalfBitFromHit(pl2.e, d2, n5, n4);
        return Decision.exact(n6, pl2.b, pl2.c, pl2.d, pl2.e, d, d2, d3, "original mouse-over matches support block");
    }

    public static final class Decision {
        public final int halfBit;
        public final int supportX;
        public final int supportY;
        public final int supportZ;
        public final int side;
        public final double localX;
        public final double localY;
        public final double localZ;
        public final boolean exactMouseOver;
        public final String reason;

        private Decision(int n, int n2, int n3, int n4, int n5, double d, double d2, double d3, boolean bl, String string) {
            this.halfBit = n;
            this.supportX = n2;
            this.supportY = n3;
            this.supportZ = n4;
            this.side = n5;
            this.localX = d;
            this.localY = d2;
            this.localZ = d3;
            this.exactMouseOver = bl;
            this.reason = string;
        }

        private static Decision exact(int n, int n2, int n3, int n4, int n5, double d, double d2, double d3, String string) {
            return new Decision(n, n2, n3, n4, n5, d, d2, d3, true, string);
        }

        private static Decision fallback(int n, int n2, int n3, int n4, int n5, double d, double d2, double d3, String string) {
            return new Decision(n & 4, n2, n3, n4, n5, d, d2, d3, false, string);
        }
    }
}


// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
/**
 * Renders the dynamic straight, inner-corner and outer-corner stair shapes.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */
public final class CornerStairsRenderer {
    private static final int VANILLA_STAIR_RENDER_TYPE = 10;

    private CornerStairsRenderer() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static boolean renderWorldBlock(vl vl2, ali ali2, int n, int n2, int n3, pb pb2) {
        int n4 = ali2.e(n, n2, n3);
        float[][] fArray = CornerStairsLogic.getBoxes(ali2, n, n2, n3, n4);
        boolean bl = false;
        try {
            for (int i = 0; i < fArray.length; ++i) {
                float[] fArray2 = fArray[i];
                pb2.a(fArray2[0], fArray2[1], fArray2[2], fArray2[3], fArray2[4], fArray2[5]);
                bl |= vl2.o(pb2, n, n2, n3);
            }
        }
        finally {
            pb2.a(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        }
        return bl;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void renderInventoryBlock(vl vl2, pb pb2, int n) {
        int n2 = nr.getCornerRenderType();
        try {
            nr.setCornerRenderType((int)10);
            vl2.a(pb2, n, 1.0f);
        }
        finally {
            nr.setCornerRenderType((int)n2);
        }
    }
}


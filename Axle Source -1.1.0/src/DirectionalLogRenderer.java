// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
/**
 * Renders directional logs and the explicitly supported IC2, RedPower and Thaumcraft wood variants.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */
public final class DirectionalLogRenderer {
    private DirectionalLogRenderer() {
    }

    public static boolean renderWorldBlock(vl vl2, int n, int n2, int n3, pb pb2, ali ali2) {
        int n4 = ali2.e(n, n2, n3);
        int n5 = n4 & 0xC;
        return DirectionalLogRenderer.renderWorldBlockWithAxis(vl2, n, n2, n3, pb2, n5);
    }

    public static boolean renderIC2RubberWoodWorldBlock(vl vl2, int n, int n2, int n3, pb pb2, ali ali2) {
        int n4 = ali2.e(n, n2, n3);
        return DirectionalLogRenderer.renderWorldBlockWithAxis(vl2, n, n2, n3, pb2, DirectionalLogRenderer.ic2AxisForMetadata(n4));
    }

    static int ic2AxisForMetadata(int n) {
        if (n == 12) {
            return 0;
        }
        if (n == 13) {
            return 8;
        }
        if (n == 14) {
            return 4;
        }
        return 0;
    }

    public static boolean renderRedPowerRubberWoodWorldBlock(vl vl2, int n, int n2, int n3, pb pb2, ali ali2) {
        int n4 = ali2.e(n, n2, n3);
        return DirectionalLogRenderer.renderWorldBlockWithAxis(vl2, n, n2, n3, pb2, DirectionalLogRenderer.redPowerAxisForMetadata(n4));
    }

    static int redPowerAxisForMetadata(int n) {
        if (n == 3) {
            return 8;
        }
        if (n == 4) {
            return 4;
        }
        return 0;
    }

    public static boolean renderThaumcraftWoodWorldBlock(vl vl2, int n, int n2, int n3, pb pb2, ali ali2) {
        int n4 = ali2.e(n, n2, n3);
        return DirectionalLogRenderer.renderWorldBlockWithAxis(vl2, n, n2, n3, pb2, DirectionalLogRenderer.thaumcraftAxisForMetadata(n4));
    }

    static int thaumcraftAxisForMetadata(int n) {
        if (n == 2 || n == 4 || n == 11 || n == 13) {
            return 8;
        }
        if (n == 3 || n == 10 || n == 12 || n == 15) {
            return 4;
        }
        return 0;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    /** Temporarily adjusts the world renderer’s face bounds to rotate the log end-grain texture. */
    private static boolean renderWorldBlockWithAxis(vl vl2, int n, int n2, int n3, pb pb2, int n4) {
        int n5 = vl2.g;
        int n6 = vl2.h;
        int n7 = vl2.i;
        int n8 = vl2.j;
        int n9 = vl2.k;
        int n10 = vl2.l;
        try {
            if (n4 == 4) {
                vl2.g = 1;
                vl2.h = 1;
                vl2.k = 1;
                vl2.l = 1;
            } else if (n4 == 8) {
                vl2.i = 1;
                vl2.j = 1;
            }
            boolean bl = vl2.o(pb2, n, n2, n3);
            return bl;
        }
        finally {
            vl2.g = n5;
            vl2.h = n6;
            vl2.i = n7;
            vl2.j = n8;
            vl2.k = n9;
            vl2.l = n10;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void renderInventoryBlock(vl vl2, pb pb2, int n, int n2) {
        int n3 = vl2.g;
        int n4 = vl2.h;
        int n5 = vl2.i;
        int n6 = vl2.j;
        int n7 = vl2.k;
        int n8 = vl2.l;
        try {
            vl2.g = 0;
            vl2.h = 0;
            vl2.i = 0;
            vl2.j = 0;
            vl2.k = 0;
            vl2.l = 0;
            pp.setDirectionalRenderType((int)0);
            vl2.a(pb2, n, 1.0f);
        }
        finally {
            vl2.g = n3;
            vl2.h = n4;
            vl2.i = n5;
            vl2.j = n6;
            vl2.k = n7;
            vl2.l = n8;
            pp.setDirectionalRenderType((int)n2);
        }
    }
}


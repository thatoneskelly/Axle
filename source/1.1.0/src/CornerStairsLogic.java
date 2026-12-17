// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
/**
 * Calculates stair facing, upside-down state, neighbour-dependent inner/outer shapes and the render boxes for each shape.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */
public final class CornerStairsLogic {
    public static final int FACING_MASK = 3;
    public static final int UPSIDE_DOWN_BIT = 4;
    public static final int STAIR_METADATA_MASK = 7;
    public static final int FACING_EAST = 0;
    public static final int FACING_WEST = 1;
    public static final int FACING_SOUTH = 2;
    public static final int FACING_NORTH = 3;
    private static final int FACING_AXIS_X = 0;
    private static final int FACING_AXIS_Z = 1;
    public static final int HIT_FACE_DOWN = 0;
    public static final int HIT_FACE_UP = 1;
    public static final int HIT_FACE_NORTH = 2;
    public static final int HIT_FACE_SOUTH = 3;
    public static final int HIT_FACE_WEST = 4;
    public static final int HIT_FACE_EAST = 5;
    public static final double SIDE_FACE_HALF_HEIGHT = 0.5;
    public static final int STRAIGHT = 0;
    public static final int OUTER_LEFT = 1;
    public static final int OUTER_RIGHT = 2;
    public static final int INNER_LEFT = 3;
    public static final int INNER_RIGHT = 4;
    private static final float[][][][] BOXES = CornerStairsLogic.buildBoxTable();

    private CornerStairsLogic() {
    }

    public static int placementHalfBitFromHit(int n, double d, int n2) {
        return CornerStairsLogic.placementHalfBitFromHit(n, d, n2, 4);
    }

    public static int placementHalfBitFromHit(int n, double d, int n2, int n3) {
        if (n3 <= 0 || (n3 & n3 - 1) != 0) {
            return 0;
        }
        if (n == 0) {
            return n3;
        }
        if (n == 1) {
            return 0;
        }
        if (n >= 2 && n <= 5 && d >= 0.0 && d <= 1.0) {
            return d > 0.5 ? n3 : 0;
        }
        return n2 & n3;
    }

    public static boolean isExpectedSupportBlock(int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        switch (n4) {
            case 0: {
                return n5 == n && n6 == n2 + 1 && n7 == n3;
            }
            case 1: {
                return n5 == n && n6 == n2 - 1 && n7 == n3;
            }
            case 2: {
                return n5 == n && n6 == n2 && n7 == n3 + 1;
            }
            case 3: {
                return n5 == n && n6 == n2 && n7 == n3 - 1;
            }
            case 4: {
                return n5 == n + 1 && n6 == n2 && n7 == n3;
            }
            case 5: {
                return n5 == n - 1 && n6 == n2 && n7 == n3;
            }
        }
        return false;
    }

    public static boolean isLocalHitInsideBlock(double d, double d2, double d3) {
        return CornerStairsLogic.finite(d) && CornerStairsLogic.finite(d2) && CornerStairsLogic.finite(d3) && d >= -1.0E-4 && d <= 1.0001 && d2 >= -1.0E-4 && d2 <= 1.0001 && d3 >= -1.0E-4 && d3 <= 1.0001;
    }

    private static boolean finite(double d) {
        return !Double.isNaN(d) && !Double.isInfinite(d);
    }

    /** Determines straight/inner/outer shape from neighbouring stairs with compatible facing and half. */
    public static int getShape(ali ali2, int n, int n2, int n3, int n4) {
        int n5;
        int n6;
        int n7;
        int n8;
        int n9;
        int n10 = n4 & 3;
        int n11 = n4 & 4;
        int n12 = n + CornerStairsLogic.dx(n10);
        int n13 = ali2.a(n12, n2, n9 = n3 + CornerStairsLogic.dz(n10));
        if (CornerStairsLogic.isStairId(n13)) {
            n8 = ali2.e(n12, n2, n9);
            n7 = n8 & 3;
            if ((n8 & 4) == n11 && CornerStairsLogic.axis(n7) != CornerStairsLogic.axis(n10) && CornerStairsLogic.canTakeShape(ali2, n, n2, n3, n10, n11, CornerStairsLogic.opposite(n7))) {
                return n7 == CornerStairsLogic.counterClockwise(n10) ? 1 : 2;
            }
        }
        if (CornerStairsLogic.isStairId(n6 = ali2.a(n7 = n + CornerStairsLogic.dx(n8 = CornerStairsLogic.opposite(n10)), n2, n5 = n3 + CornerStairsLogic.dz(n8)))) {
            int n14 = ali2.e(n7, n2, n5);
            int n15 = n14 & 3;
            if ((n14 & 4) == n11 && CornerStairsLogic.axis(n15) != CornerStairsLogic.axis(n10) && CornerStairsLogic.canTakeShape(ali2, n, n2, n3, n10, n11, n15)) {
                return n15 == CornerStairsLogic.counterClockwise(n10) ? 3 : 4;
            }
        }
        return 0;
    }

    private static boolean canTakeShape(ali ali2, int n, int n2, int n3, int n4, int n5, int n6) {
        int n7;
        int n8 = n + CornerStairsLogic.dx(n6);
        int n9 = ali2.a(n8, n2, n7 = n3 + CornerStairsLogic.dz(n6));
        if (!CornerStairsLogic.isStairId(n9)) {
            return true;
        }
        int n10 = ali2.e(n8, n2, n7);
        return (n10 & 3) != n4 || (n10 & 4) != n5;
    }

    private static boolean isStairId(int n) {
        return n > 0 && n < pb.m.length && pb.m[n] instanceof nr;
    }

    private static int axis(int n) {
        return n == 0 || n == 1 ? 0 : 1;
    }

    private static int opposite(int n) {
        switch (n & 3) {
            case 0: {
                return 1;
            }
            case 1: {
                return 0;
            }
            case 2: {
                return 3;
            }
        }
        return 2;
    }

    private static int counterClockwise(int n) {
        switch (n & 3) {
            case 0: {
                return 3;
            }
            case 3: {
                return 1;
            }
            case 1: {
                return 2;
            }
        }
        return 0;
    }

    private static int clockwise(int n) {
        switch (n & 3) {
            case 0: {
                return 2;
            }
            case 2: {
                return 1;
            }
            case 1: {
                return 3;
            }
        }
        return 0;
    }

    private static int dx(int n) {
        return n == 0 ? 1 : (n == 1 ? -1 : 0);
    }

    private static int dz(int n) {
        return n == 2 ? 1 : (n == 3 ? -1 : 0);
    }

    /** Returns the collision/render boxes for the selected stair orientation and corner shape. */
    public static float[][] getBoxes(ali ali2, int n, int n2, int n3, int n4) {
        int n5 = CornerStairsLogic.getShape(ali2, n, n2, n3, n4);
        return BOXES[n4 & 7][n5];
    }

    private static float[][][][] buildBoxTable() {
        float[][][][] fArray = new float[8][5][][];
        for (int i = 0; i < 8; ++i) {
            for (int j = 0; j <= 4; ++j) {
                fArray[i][j] = CornerStairsLogic.buildBoxes(i, j);
            }
        }
        return fArray;
    }

    private static float[][] buildBoxes(int n, int n2) {
        int n3 = n & 3;
        boolean bl = (n & 4) != 0;
        float f = bl ? 0.5f : 0.0f;
        float f2 = bl ? 1.0f : 0.5f;
        float f3 = bl ? 0.0f : 0.5f;
        float f4 = bl ? 0.5f : 1.0f;
        float[][] fArray = new float[n2 == 3 || n2 == 4 ? 3 : 2][6];
        CornerStairsLogic.setBox(fArray[0], 0.0f, f, 0.0f, 1.0f, f2, 1.0f);
        float[] fArray2 = CornerStairsLogic.directionHalf(n3);
        if (n2 == 0) {
            CornerStairsLogic.setBox(fArray[1], fArray2[0], f3, fArray2[2], fArray2[3], f4, fArray2[5]);
        } else if (n2 == 1 || n2 == 2) {
            int n4 = n2 == 1 ? CornerStairsLogic.counterClockwise(n3) : CornerStairsLogic.clockwise(n3);
            float[] fArray3 = CornerStairsLogic.intersect(fArray2, CornerStairsLogic.directionHalf(n4));
            CornerStairsLogic.setBox(fArray[1], fArray3[0], f3, fArray3[2], fArray3[3], f4, fArray3[5]);
        } else {
            CornerStairsLogic.setBox(fArray[1], fArray2[0], f3, fArray2[2], fArray2[3], f4, fArray2[5]);
            int n5 = n2 == 3 ? CornerStairsLogic.counterClockwise(n3) : CornerStairsLogic.clockwise(n3);
            float[] fArray4 = CornerStairsLogic.intersect(CornerStairsLogic.directionHalf(CornerStairsLogic.opposite(n3)), CornerStairsLogic.directionHalf(n5));
            CornerStairsLogic.setBox(fArray[2], fArray4[0], f3, fArray4[2], fArray4[3], f4, fArray4[5]);
        }
        return fArray;
    }

    private static void setBox(float[] fArray, float f, float f2, float f3, float f4, float f5, float f6) {
        fArray[0] = f;
        fArray[1] = f2;
        fArray[2] = f3;
        fArray[3] = f4;
        fArray[4] = f5;
        fArray[5] = f6;
    }

    private static float[] directionHalf(int n) {
        switch (n & 3) {
            case 0: {
                return new float[]{0.5f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
            }
            case 1: {
                return new float[]{0.0f, 0.0f, 0.0f, 0.5f, 1.0f, 1.0f};
            }
            case 2: {
                return new float[]{0.0f, 0.0f, 0.5f, 1.0f, 1.0f, 1.0f};
            }
        }
        return new float[]{0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.5f};
    }

    private static float[] intersect(float[] fArray, float[] fArray2) {
        return new float[]{Math.max(fArray[0], fArray2[0]), 0.0f, Math.max(fArray[2], fArray2[2]), Math.min(fArray[3], fArray2[3]), 1.0f, Math.min(fArray[5], fArray2[5])};
    }
}


// Recovered from the Axle 1.0.0 Prism patch with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import java.util.Random;

/**
 * Axle’s replacement for the vanilla BlockLog class. It preserves the original block ID while adding directional log metadata and rendering hooks.
 *
 * Recovered from the tested 1.0.0 Prism class file; see docs/SOURCE-RECOVERY.md.
 */
public class pp
extends pb {
    private static final int SPECIES_MASK = 3;
    private static final int SPECIES_OAK = 0;
    private static final int SPECIES_SPRUCE = 1;
    private static final int SPECIES_BIRCH = 2;
    private static final int SPECIES_JUNGLE = 3;
    public static final int AXIS_MASK = 12;
    public static final int AXIS_Y = 0;
    public static final int AXIS_X = 4;
    public static final int AXIS_Z = 8;
    private static final int SIDE_DOWN = 0;
    private static final int SIDE_UP = 1;
    private static final int SIDE_NORTH = 2;
    private static final int SIDE_SOUTH = 3;
    private static final int SIDE_WEST = 4;
    private static final int SIDE_EAST = 5;
    private static final int TEXTURE_OAK_BARK = 20;
    private static final int TEXTURE_LOG_END_GRAIN = 21;
    private static final int TEXTURE_SPRUCE_BARK = 116;
    private static final int TEXTURE_BIRCH_BARK = 117;
    private static final int TEXTURE_JUNGLE_BARK = 153;
    private static int directionalRenderType = 0;

    protected pp(int n) {
        super(n, acn.d);
        this.bN = 20;
    }

    public static void setDirectionalRenderType(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Directional log render type cannot be negative");
        }
        directionalRenderType = n;
    }

    public int d() {
        return directionalRenderType;
    }

    public int a(Random random) {
        return 1;
    }

    public int a(int n, Random random, int n2) {
        return pb.J.bO;
    }

    public void a(xd xd2, yw yw2, int n, int n2, int n3, int n4) {
        super.a(xd2, yw2, n, n2, n3, n4);
    }

    public void b_(xd xd2, int n, int n2, int n3) {
        int n4 = 4;
        int n5 = n4 + 1;
        if (xd2.b(n - n5, n2 - n5, n3 - n5, n + n5, n2 + n5, n3 + n5)) {
            for (int i = -n4; i <= n4; ++i) {
                for (int j = -n4; j <= n4; ++j) {
                    for (int k = -n4; k <= n4; ++k) {
                        int n6 = xd2.a(n + i, n2 + j, n3 + k);
                        if (pb.m[n6] == null) continue;
                        pb.m[n6].beginLeavesDecay(xd2, n + i, n2 + j, n3 + k);
                    }
                }
            }
        }
    }

    public void c(xd xd2, int n, int n2, int n3, int n4) {
        int n5;
        if (xd2.a(n, n2, n3) != this.bO) {
            return;
        }
        int n6 = xd2.e(n, n2, n3) & 3;
        switch (n4) {
            case 0: 
            case 1: {
                n5 = 0;
                break;
            }
            case 2: 
            case 3: {
                n5 = 8;
                break;
            }
            case 4: 
            case 5: {
                n5 = 4;
                break;
            }
            default: {
                n5 = 0;
            }
        }
        xd2.f(n, n2, n3, n6 | n5);
    }

    public int a(int n, int n2) {
        int n3 = n2 & 0xC;
        int n4 = n2 & 3;
        if (n3 == 0 && (n == 0 || n == 1) || n3 == 4 && (n == 4 || n == 5) || n3 == 8 && (n == 2 || n == 3)) {
            return 21;
        }
        switch (n4) {
            case 1: {
                return 116;
            }
            case 2: {
                return 117;
            }
            case 3: {
                return 153;
            }
        }
        return 20;
    }

    protected int c(int n) {
        return n & 3;
    }

    protected aan b(int n) {
        return new aan(this.bO, 1, n & 3);
    }

    public boolean canSustainLeaves(xd xd2, int n, int n2, int n3) {
        return true;
    }

    public boolean isWood(xd xd2, int n, int n2, int n3) {
        return true;
    }
}

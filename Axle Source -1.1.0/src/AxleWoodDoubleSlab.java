// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import java.util.Random;
/**
 * Full-block representation of two matching wooden slab halves.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleWoodDoubleSlab
extends pb {
    public AxleWoodDoubleSlab(int n) {
        super(n, 4, acn.d);
        this.c(2.0f);
        this.b(5.0f);
        this.a(pb.e);
        this.f(255);
        this.k();
        this.a("axle.wood_double_slab");
    }

    public boolean a() {
        return true;
    }

    public boolean b() {
        return true;
    }

    public int a(int n, int n2) {
        return pb.x.a(n, n2 & 3);
    }

    public int a_(int n) {
        return pb.x.a(n, 0);
    }

    public int a(int n, Random random, int n2) {
        return AxleWoodBlocks.WOOD_SLAB.bO;
    }

    public int a(Random random) {
        return 2;
    }

    protected int c(int n) {
        return n & 3;
    }

    protected aan b(int n) {
        return new aan((pb)AxleWoodBlocks.WOOD_SLAB, 2, n & 3);
    }
}


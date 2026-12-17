// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import java.util.ArrayList;
import java.util.Random;
/**
 * Full-block representation of two matching wool slab halves.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleWoolDoubleSlab
extends pb {
    public AxleWoolDoubleSlab(int n) {
        super(n, 64, acn.m);
        this.c(pb.ab.bP);
        this.b(pb.ab.bQ);
        this.a(pb.ab.cb);
        this.f(255);
        this.k();
        this.a("axle.wool_double_slab");
    }

    public boolean a() {
        return true;
    }

    public boolean b() {
        return true;
    }

    public int a(int n, int n2) {
        return pb.ab.a(n, n2 & 0xF);
    }

    public int a_(int n) {
        return pb.ab.a(n, 0);
    }

    public int a(int n, Random random, int n2) {
        return AxleWoolBlocks.singleSlabBlockIdForColour(n & 0xF);
    }

    public int a(Random random) {
        return 2;
    }

    protected int c(int n) {
        return AxleWoolBlocks.localColourMetadata(n & 0xF);
    }

    protected aan b(int n) {
        int n2 = n & 0xF;
        return new aan((pb)AxleWoolBlocks.getSingleSlabBlock(n2), 2, AxleWoolBlocks.localColourMetadata(n2));
    }

    public float blockStrength(xd xd2, yw yw2, int n, int n2, int n3) {
        float f = super.blockStrength(xd2, yw2, n, n2, n3);
        return AxleWoolMiningSpeed.applyShearsBonus(f, yw2);
    }

    public void addCreativeItems(ArrayList arrayList) {
    }
}


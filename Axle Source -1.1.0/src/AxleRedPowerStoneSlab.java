// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import forge.ISpecialResistance;
import forge.ITextureProvider;
import java.util.ArrayList;
import java.util.Random;
/**
 * Single-slab block for the five RedPower World stone materials.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleRedPowerStoneSlab
extends pb
implements ITextureProvider,
ISpecialResistance {
    public static final int MATERIAL_MASK = 7;
    public static final int UPPER_HALF_BIT = 8;
    public static final int MATERIAL_COUNT = 5;
    private final pb sourceStone;
    private final String textureFile;
    private AxleRedPowerStoneDoubleSlab doubleSlab;

    public AxleRedPowerStoneSlab(int n, pb pb2) {
        super(n, 4, acn.e);
        if (pb2 == null || !(pb2 instanceof ITextureProvider) || !(pb2 instanceof ISpecialResistance)) {
            throw new IllegalArgumentException("RedPower source stone must provide texture and explosion-resistance data");
        }
        this.sourceStone = pb2;
        this.textureFile = pb2.getTextureFile();
        this.c(pb2.getHardness(0));
        this.b(pb2.bQ);
        this.a(pb2.cb);
        this.a(0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 1.0f);
        this.f(255);
        this.k();
        this.a("axle.redpower_stone_slab");
    }

    public void setDoubleSlab(AxleRedPowerStoneDoubleSlab axleRedPowerStoneDoubleSlab) {
        if (axleRedPowerStoneDoubleSlab == null) {
            throw new IllegalArgumentException("RedPower double slab cannot be null");
        }
        this.doubleSlab = axleRedPowerStoneDoubleSlab;
    }

    public pb getSourceStone() {
        return this.sourceStone;
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return false;
    }

    public void c(xd xd2, int n, int n2, int n3, int n4) {
        if (n4 == 0) {
            int n5 = xd2.e(n, n2, n3) & 7;
            xd2.f(n, n2, n3, n5 | 8);
        }
    }

    public void a(xd xd2, int n, int n2, int n3, acq acq2) {
        CornerStairsPlacement.Decision decision = CornerStairsPlacement.readOriginalMouseOver(xd2, n, n2, n3, acq2, 8);
        int n4 = xd2.e(n, n2, n3) & 7;
        xd2.f(n, n2, n3, n4 | decision.halfBit);
    }

    public void a(ali ali2, int n, int n2, int n3) {
        if ((ali2.e(n, n2, n3) & 8) != 0) {
            this.a(0.0f, 0.5f, 0.0f, 1.0f, 1.0f, 1.0f);
        } else {
            this.a(0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 1.0f);
        }
    }

    public void h() {
        this.a(0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 1.0f);
    }

    public void a(xd xd2, int n, int n2, int n3, wu wu2, ArrayList arrayList) {
        this.a((ali)xd2, n, n2, n3);
        super.a(xd2, n, n2, n3, wu2, arrayList);
    }

    public boolean a(ali ali2, int n, int n2, int n3, int n4) {
        boolean bl;
        if (n4 != 0 && n4 != 1 && !super.a(ali2, n, n2, n3, n4)) {
            return false;
        }
        int n5 = qs.a[n4];
        int n6 = n + qs.b[n5];
        int n7 = n2 + qs.c[n5];
        int n8 = n3 + qs.d[n5];
        boolean bl2 = bl = (ali2.e(n6, n7, n8) & 8) != 0;
        if (!bl) {
            if (n4 == 1) {
                return true;
            }
            if (n4 == 0 && super.a(ali2, n, n2, n3, n4)) {
                return true;
            }
            return ali2.a(n, n2, n3) != this.bO || (ali2.e(n, n2, n3) & 8) != 0;
        }
        if (n4 == 0) {
            return true;
        }
        if (n4 == 1 && super.a(ali2, n, n2, n3, n4)) {
            return true;
        }
        return ali2.a(n, n2, n3) != this.bO || (ali2.e(n, n2, n3) & 8) == 0;
    }

    public int a(int n, int n2) {
        return this.sourceStone.a(n, n2 & 7);
    }

    public int a_(int n) {
        return this.sourceStone.a_(n);
    }

    public float getHardness(int n) {
        return this.sourceStone.getHardness(n & 7);
    }

    public float getSpecialExplosionResistance(xd xd2, int n, int n2, int n3, double d, double d2, double d3, nn nn2) {
        int n4 = xd2.e(n, n2, n3) & 7;
        return AxleRedPowerStoneSlabs.explosionResistance(n4);
    }

    public String getTextureFile() {
        return this.textureFile;
    }

    public int a(int n, Random random, int n2) {
        return this.bO;
    }

    public int a(Random random) {
        return 1;
    }

    protected int c(int n) {
        return n & 7;
    }

    protected aan b(int n) {
        return new aan((pb)this, 1, n & 7);
    }

    public void addCreativeItems(ArrayList arrayList) {
        for (int i = 0; i < 5; ++i) {
            arrayList.add(new aan((pb)this, 1, i));
        }
    }
}


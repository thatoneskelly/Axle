// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import forge.ISpecialResistance;
import forge.ITextureProvider;
import java.util.ArrayList;
import java.util.Random;
/**
 * Full-block representation of a matching pair of RedPower stone slab halves.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleRedPowerStoneDoubleSlab
extends pb
implements ITextureProvider,
ISpecialResistance {
    private final pb sourceStone;
    private final AxleRedPowerStoneSlab singleSlab;
    private final String textureFile;

    public AxleRedPowerStoneDoubleSlab(int n, pb pb2, AxleRedPowerStoneSlab axleRedPowerStoneSlab) {
        super(n, 4, acn.e);
        if (pb2 == null || axleRedPowerStoneSlab == null) {
            throw new IllegalArgumentException("RedPower double slab requires its source stone and single slab");
        }
        if (!(pb2 instanceof ITextureProvider) || !(pb2 instanceof ISpecialResistance)) {
            throw new IllegalArgumentException("RedPower source stone is missing required texture/resistance interfaces");
        }
        this.sourceStone = pb2;
        this.singleSlab = axleRedPowerStoneSlab;
        this.textureFile = pb2.getTextureFile();
        this.c(pb2.getHardness(0));
        this.b(pb2.bQ);
        this.a(pb2.cb);
        this.f(255);
        this.k();
        this.a("axle.redpower_stone_double_slab");
    }

    public boolean a() {
        return true;
    }

    public boolean b() {
        return true;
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
        return n4 == 1 || n4 == 3 || n4 == 4 ? 12.0f : 6.0f;
    }

    public String getTextureFile() {
        return this.textureFile;
    }

    public int a(int n, Random random, int n2) {
        return this.singleSlab.bO;
    }

    public int a(Random random) {
        return 2;
    }

    protected int c(int n) {
        return n & 7;
    }

    protected aan b(int n) {
        return new aan((pb)this.singleSlab, 2, n & 7);
    }

    public void addCreativeItems(ArrayList arrayList) {
    }
}


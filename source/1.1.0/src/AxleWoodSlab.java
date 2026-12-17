// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import java.util.ArrayList;
import java.util.Random;
/**
 * Single wooden slab block with metadata for the supported wood species.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleWoodSlab
extends pb {
    public static final int SPECIES_MASK = 3;
    public static final int UPPER_HALF_BIT = 8;
    public static final int SPECIES_COUNT = 4;

    public AxleWoodSlab(int n) {
        super(n, 4, acn.d);
        this.c(2.0f);
        this.b(5.0f);
        this.a(pb.e);
        this.a(0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 1.0f);
        this.f(255);
        this.k();
        this.a("axle.wood_slab");
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return false;
    }

    public void c(xd xd2, int n, int n2, int n3, int n4) {
        if (n4 == 0) {
            int n5 = xd2.e(n, n2, n3) & 3;
            xd2.f(n, n2, n3, n5 | 8);
        }
    }

    public void a(xd xd2, int n, int n2, int n3, acq acq2) {
        CornerStairsPlacement.Decision decision = CornerStairsPlacement.readOriginalMouseOver(xd2, n, n2, n3, acq2, 8);
        int n4 = xd2.e(n, n2, n3) & 3;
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
        this.a(xd2, n, n2, n3);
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
        return pb.x.a(n, n2 & 3);
    }

    public int a_(int n) {
        return pb.x.a(n, 0);
    }

    public int a(int n, Random random, int n2) {
        return this.bO;
    }

    public int a(Random random) {
        return 1;
    }

    protected int c(int n) {
        return n & 3;
    }

    protected aan b(int n) {
        return new aan((pb)this, 1, n & 3);
    }

    public void addCreativeItems(ArrayList arrayList) {
        for (int i = 0; i < 4; ++i) {
            arrayList.add(new aan((pb)this, 1, i));
        }
    }
}


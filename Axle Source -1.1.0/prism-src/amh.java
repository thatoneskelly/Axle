// Recovered from the Axle 1.0.0 Prism patch with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import java.util.ArrayList;
import java.util.Random;

/**
 * Axle’s patched vanilla BlockStep implementation. It preserves vanilla slab behaviour and delegates placement-hit handling to the shared Axle helper.
 *
 * Recovered from the tested 1.0.0 Prism class file; see docs/SOURCE-RECOVERY.md.
 */
public class amh
extends pb {
    public static final String[] a = new String[]{"stone", "sand", "wood", "cobble", "brick", "smoothStoneBrick"};
    private boolean b;

    public amh(int n, boolean bl) {
        super(n, 6, acn.e);
        this.b = bl;
        if (!bl) {
            this.a(0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 1.0f);
        } else {
            amh.n[n] = true;
        }
        this.f(255);
    }

    public void a(ali ali2, int n, int n2, int n3) {
        if (this.b) {
            this.a(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        } else {
            boolean bl;
            boolean bl2 = bl = (ali2.e(n, n2, n3) & 8) != 0;
            if (bl) {
                this.a(0.0f, 0.5f, 0.0f, 1.0f, 1.0f, 1.0f);
            } else {
                this.a(0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 1.0f);
            }
        }
    }

    public void h() {
        if (this.b) {
            this.a(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        } else {
            this.a(0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 1.0f);
        }
    }

    public void a(xd xd2, int n, int n2, int n3, wu wu2, ArrayList arrayList) {
        this.a((ali)xd2, n, n2, n3);
        super.a(xd2, n, n2, n3, wu2, arrayList);
    }

    public int a(int n, int n2) {
        int n3 = n2 & 7;
        if (n3 == 0) {
            if (n <= 1) {
                return 6;
            }
            return 5;
        }
        if (n3 == 1) {
            if (n == 0) {
                return 208;
            }
            if (n == 1) {
                return 176;
            }
            return 192;
        }
        if (n3 == 2) {
            return 4;
        }
        if (n3 == 3) {
            return 16;
        }
        if (n3 == 4) {
            return pb.al.bN;
        }
        if (n3 == 5) {
            return pb.bm.bN;
        }
        return 6;
    }

    public int a_(int n) {
        return this.a(n, 0);
    }

    public boolean a() {
        return this.b;
    }

    public void c(xd xd2, int n, int n2, int n3, int n4) {
        if (n4 == 0 && !this.b) {
            int n5 = xd2.e(n, n2, n3) & 7;
            xd2.f(n, n2, n3, n5 | 8);
        }
    }

    public int a(int n, Random random, int n2) {
        return pb.ak.bO;
    }

    public int a(Random random) {
        if (this.b) {
            return 2;
        }
        return 1;
    }

    protected int c(int n) {
        return n & 7;
    }

    public boolean b() {
        return this.b;
    }

    public boolean a(ali ali2, int n, int n2, int n3, int n4) {
        boolean bl;
        if (this.b) {
            super.a(ali2, n, n2, n3, n4);
        }
        if (n4 != 1 && n4 != 0 && !super.a(ali2, n, n2, n3, n4)) {
            return false;
        }
        int n5 = n;
        int n6 = n2;
        int n7 = n3;
        boolean bl2 = bl = (ali2.e(n5 += qs.b[qs.a[n4]], n6 += qs.c[qs.a[n4]], n7 += qs.d[qs.a[n4]]) & 8) != 0;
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

    protected aan b(int n) {
        return new aan(pb.ak.bO, this.b ? 2 : 1, n & 7);
    }

    public void a(xd xd2, int n, int n2, int n3, acq acq2) {
        if (!this.b) {
            int n4 = CornerStairsPlacement.readOriginalMouseOver((xd)xd2, (int)n, (int)n2, (int)n3, (acq)acq2, (int)8).halfBit;
            xd2.f(n, n2, n3, xd2.e(n, n2, n3) & 7 | n4);
        }
    }
}

// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
/**
 * Metadata-aware ItemBlock for Axle’s wooden single-slab variants and placement merging.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */
public final class AxleWoodSlabItem
extends vd {
    private static final String[] SPECIES_NAMES = new String[]{"oak", "spruce", "birch", "jungle"};

    public AxleWoodSlabItem(int n) {
        super(n);
        this.g(0);
        this.a(true);
    }

    public int a(int n) {
        return n & 3;
    }

    public boolean a(aan aan2, yw yw2, xd xd2, int n, int n2, int n3, int n4) {
        int n5;
        int n6;
        int n7;
        int n8;
        if (AxleMixedSlabLogic.tryCombineMixed(aan2, yw2, xd2, n, n2, n3, n4, AxleWoodBlocks.WOOD_SLAB.bO)) {
            return true;
        }
        if (aan2 != null && aan2.a > 0 && AxleWoodBlocks.WOOD_SLAB != null && AxleWoodBlocks.WOOD_DOUBLE_SLAB != null && AxleWoodSlabLogic.shouldCombine(n8 = xd2.a(n, n2, n3), AxleWoodBlocks.WOOD_SLAB.bO, n7 = xd2.e(n, n2, n3), n6 = aan2.i() & 3, n4) && xd2.d(n, n2, n3, AxleWoodBlocks.WOOD_DOUBLE_SLAB.bO, n5 = AxleWoodSlabLogic.combinedMetadata(n7, n6))) {
            vj vj2 = AxleWoodBlocks.WOOD_DOUBLE_SLAB.cb;
            xd2.a((double)n + 0.5, (double)n2 + 0.5, (double)n3 + 0.5, vj2.d(), (vj2.b() + 1.0f) / 2.0f, vj2.c() * 0.8f);
            --aan2.a;
            return true;
        }
        return super.a(aan2, yw2, xd2, n, n2, n3, n4);
    }

    public String a(aan aan2) {
        int n = aan2.i() & 3;
        if (n < 0 || n >= SPECIES_NAMES.length) {
            n = 0;
        }
        return super.a(aan2) + "." + SPECIES_NAMES[n];
    }
}


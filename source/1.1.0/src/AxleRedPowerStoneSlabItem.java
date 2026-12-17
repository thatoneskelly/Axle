// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
/**
 * Metadata-aware ItemBlock that exposes the five RedPower stone slab variants.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */
public final class AxleRedPowerStoneSlabItem
extends vd {
    private static final String[] MATERIAL_KEYS = new String[]{"marble", "basalt", "marble_brick", "basalt_cobblestone", "basalt_brick"};

    public AxleRedPowerStoneSlabItem(int n) {
        super(n);
        this.g(0);
        this.a(true);
    }

    public int a(int n) {
        return n & 7;
    }

    public int b(int n) {
        AxleRedPowerStoneSlab axleRedPowerStoneSlab = AxleRedPowerStoneSlabs.SINGLE_SLAB;
        return axleRedPowerStoneSlab == null ? super.b(n) : axleRedPowerStoneSlab.a(2, this.a(n));
    }

    public String a(aan aan2) {
        int n = aan2.i() & 7;
        if (n >= MATERIAL_KEYS.length) {
            n = 0;
        }
        return super.a(aan2) + "." + MATERIAL_KEYS[n];
    }

    public boolean a(aan aan2, yw yw2, xd xd2, int n, int n2, int n3, int n4) {
        int n5;
        int n6;
        int n7;
        AxleRedPowerStoneSlab axleRedPowerStoneSlab = AxleRedPowerStoneSlabs.SINGLE_SLAB;
        AxleRedPowerStoneDoubleSlab axleRedPowerStoneDoubleSlab = AxleRedPowerStoneSlabs.DOUBLE_SLAB;
        if (aan2 == null || aan2.a <= 0 || axleRedPowerStoneSlab == null || axleRedPowerStoneDoubleSlab == null) {
            return super.a(aan2, yw2, xd2, n, n2, n3, n4);
        }
        if (AxleMixedSlabLogic.tryCombineMixed(aan2, yw2, xd2, n, n2, n3, n4, axleRedPowerStoneSlab.bO)) {
            return true;
        }
        int n8 = xd2.a(n, n2, n3);
        if (AxleRedPowerStoneSlabLogic.shouldCombine(n8, axleRedPowerStoneSlab.bO, n7 = xd2.e(n, n2, n3), n6 = aan2.i() & 7, n4) && xd2.d(n, n2, n3, axleRedPowerStoneDoubleSlab.bO, n5 = AxleRedPowerStoneSlabLogic.combinedMetadata(n7, n6))) {
            vj vj2 = axleRedPowerStoneDoubleSlab.cb;
            xd2.a((double)n + 0.5, (double)n2 + 0.5, (double)n3 + 0.5, vj2.d(), (vj2.b() + 1.0f) / 2.0f, vj2.c() * 0.8f);
            --aan2.a;
            return true;
        }
        return super.a(aan2, yw2, xd2, n, n2, n3, n4);
    }
}


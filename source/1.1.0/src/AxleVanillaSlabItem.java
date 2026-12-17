// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
/**
 * Adds Axle mixed-slab placement handling to the existing vanilla single-slab item.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */
public final class AxleVanillaSlabItem
extends wt {
    public AxleVanillaSlabItem(int n) {
        super(n);
    }

    public boolean a(aan aan2, yw yw2, xd xd2, int n, int n2, int n3, int n4) {
        if (AxleMixedSlabLogic.tryCombineMixed(aan2, yw2, xd2, n, n2, n3, n4, this.d())) {
            return true;
        }
        return super.a(aan2, yw2, xd2, n, n2, n3, n4);
    }
}


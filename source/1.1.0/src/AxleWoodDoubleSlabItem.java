// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
/**
 * Metadata-aware ItemBlock for the four wooden double-slab material variants.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */
public final class AxleWoodDoubleSlabItem
extends vd {
    private static final String[] SPECIES_NAMES = new String[]{"oak", "spruce", "birch", "jungle"};

    public AxleWoodDoubleSlabItem(int n) {
        super(n);
        this.g(0);
        this.a(true);
    }

    public int a(int n) {
        return n & 3;
    }

    public String a(aan aan2) {
        int n = aan2.i() & 3;
        if (n < 0 || n >= SPECIES_NAMES.length) {
            n = 0;
        }
        return super.a(aan2) + "." + SPECIES_NAMES[n];
    }
}


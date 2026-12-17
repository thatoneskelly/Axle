// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
/**
 * Provides the metadata and display-name behaviour for the vanilla petrified double-slab item.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */
public final class AxlePetrifiedDoubleSlabItem
extends vd {
    public AxlePetrifiedDoubleSlabItem(int n) {
        super(n);
        this.g(0);
        this.a(true);
    }

    public int a(int n) {
        return n;
    }

    public String a(aan aan2) {
        int n = aan2.i();
        if (n < 0 || n >= amh.a.length) {
            n = 0;
        }
        if (n == 2) {
            return "tile.axle.petrified_double_slab";
        }
        return super.a(aan2) + "." + amh.a[n];
    }
}


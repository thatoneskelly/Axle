// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import java.util.ArrayList;
/**
 * ItemBlock wrapper for wool double slabs; the full-block variants are hidden from ordinary Creative listing.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleWoolDoubleSlabItem
extends vd {
    public AxleWoolDoubleSlabItem(int n) {
        super(n);
        this.g(0);
        this.a(true);
    }

    public int a(int n) {
        return n & 0xF;
    }

    public String a(aan aan2) {
        int n = aan2.i() & 0xF;
        return super.a(aan2) + "." + AxleWoolBlocks.COLOUR_KEYS[n];
    }

    public void addCreativeItems(ArrayList arrayList) {
    }
}


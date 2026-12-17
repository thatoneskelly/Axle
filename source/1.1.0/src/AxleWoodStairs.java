// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import java.util.ArrayList;
/**
 * Wooden stair variants sharing Axle’s dynamic corner-stair placement and geometry.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleWoodStairs
extends nr {
    private final int woodSpecies;

    public AxleWoodStairs(int n, int n2, String string) {
        super(n, pb.x);
        if (n2 < 1 || n2 > 3) {
            throw new IllegalArgumentException("Non-oak stair species must be 1..3: " + n2);
        }
        if (string == null || string.length() == 0) {
            throw new IllegalArgumentException("Wood stair internal name must not be empty");
        }
        this.woodSpecies = n2;
        this.a("axle." + string);
    }

    public int getWoodSpecies() {
        return this.woodSpecies;
    }

    public void addCreativeItems(ArrayList arrayList) {
        arrayList.add(new aan((pb)this, 1, 0));
    }

    public int a(int n, int n2) {
        return pb.x.a(n, this.woodSpecies);
    }

    public int a_(int n) {
        return pb.x.a(n, this.woodSpecies);
    }
}


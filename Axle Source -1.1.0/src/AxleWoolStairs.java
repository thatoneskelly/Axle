// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import java.util.ArrayList;
/**
 * Sixteen-colour wool stair variants using Axle’s shared dynamic stair implementation.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleWoolStairs
extends nr {
    private final int colour;

    public AxleWoolStairs(int n, int n2) {
        super(n, pb.ab);
        if (n2 < 0 || n2 >= 16) {
            throw new IllegalArgumentException("Invalid wool stair colour: " + n2);
        }
        this.colour = n2;
        this.a("axle.wool_stairs." + AxleWoolBlocks.COLOUR_KEYS[n2]);
    }

    public int getWoolColour() {
        return this.colour;
    }

    public float blockStrength(xd xd2, yw yw2, int n, int n2, int n3) {
        float f = super.blockStrength(xd2, yw2, n, n2, n3);
        return AxleWoolMiningSpeed.applyShearsBonus(f, yw2);
    }

    public void addCreativeItems(ArrayList arrayList) {
        arrayList.add(new aan((pb)this, 1, 0));
    }

    public int a(int n, int n2) {
        return pb.ab.a(n, this.colour);
    }

    public int a_(int n) {
        return pb.ab.a(n, this.colour);
    }
}


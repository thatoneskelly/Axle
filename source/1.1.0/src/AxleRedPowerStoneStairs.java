// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import forge.ISpecialResistance;
import forge.ITextureProvider;
import java.util.ArrayList;
import java.util.Random;
/**
 * Axle-owned stair block that uses RedPower World stone textures and material properties.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleRedPowerStoneStairs
extends nr
implements ITextureProvider,
ISpecialResistance {
    private final pb sourceStone;
    private final int sourceMetadata;
    private final String textureFile;

    public AxleRedPowerStoneStairs(int n, pb pb2, int n2, String string) {
        super(n, AxleRedPowerStoneStairs.requireSource(pb2));
        if (n2 < 0 || n2 > 4) {
            throw new IllegalArgumentException("Unsupported RedPower stone metadata: " + n2);
        }
        if (string == null || string.trim().length() == 0) {
            throw new IllegalArgumentException("RedPower stair internal name must not be empty");
        }
        if (!(pb2 instanceof ITextureProvider)) {
            throw new IllegalArgumentException("RedPower stone block does not provide its texture sheet");
        }
        this.sourceStone = pb2;
        this.sourceMetadata = n2;
        this.textureFile = pb2.getTextureFile();
        this.c(pb2.getHardness(n2));
        this.a("axle.redpower_" + string + "_stairs");
    }

    private static pb requireSource(pb pb2) {
        if (pb2 == null) {
            throw new IllegalArgumentException("RedPower source stone block cannot be null");
        }
        return pb2;
    }

    public int getSourceMetadata() {
        return this.sourceMetadata;
    }

    public int a(int n, int n2) {
        return this.sourceStone.a(n, this.sourceMetadata);
    }

    public int a_(int n) {
        return this.sourceStone.a(n, this.sourceMetadata);
    }

    public float getHardness(int n) {
        return this.sourceStone.getHardness(this.sourceMetadata);
    }

    public float getSpecialExplosionResistance(xd xd2, int n, int n2, int n3, double d, double d2, double d3, nn nn2) {
        return this.sourceMetadata == 1 || this.sourceMetadata == 3 || this.sourceMetadata == 4 ? 12.0f : 6.0f;
    }

    public String getTextureFile() {
        return this.textureFile;
    }

    public void addCreativeItems(ArrayList arrayList) {
        arrayList.add(new aan((pb)this, 1, 0));
    }

    public int a(int n, Random random, int n2) {
        return this.bO;
    }

    protected int c(int n) {
        return 0;
    }

    public int a(Random random) {
        return 1;
    }
}


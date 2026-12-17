// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import forge.ISpecialResistance;
import java.util.ArrayList;
import java.util.Random;
/**
 * Represents a mixed double slab whose lower and upper halves can use different supported slab materials.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleMixedDoubleSlab
extends pb
implements ISpecialResistance {
    public static final int RENDER_HALF_NONE = -1;
    public static final int RENDER_HALF_LOWER = 0;
    public static final int RENDER_HALF_UPPER = 1;
    private static final int MATERIAL_ROCK = 0;
    private static final int MATERIAL_WOOD = 1;
    private static final int MATERIAL_CLOTH = 2;
    private static int mixedRenderType = 0;
    private final int materialFamily;
    private final boolean legacyWoodOnlyBlock;
    private int renderHalf = -1;
    private int renderMetadata;

    public AxleMixedDoubleSlab(int n) {
        super(n, 6, AxleMixedDoubleSlab.materialForBlockId(n));
        this.materialFamily = AxleMixedDoubleSlab.materialFamilyForBlockId(n);
        boolean bl = this.legacyWoodOnlyBlock = n == AxleConfig.WOOD_ONLY_MIXED_ID;
        if (this.materialFamily < 0 || this.materialFamily > 2) {
            throw new IllegalArgumentException("Invalid mixed double-slab block ID: " + n);
        }
        if (this.materialFamily == 1) {
            this.c(2.0f);
            this.b(5.0f);
            this.a(pb.x.cb);
        } else if (this.materialFamily == 2) {
            this.c(pb.ab.bP);
            this.b(pb.ab.bQ);
            this.a(pb.ab.cb);
        } else {
            this.c(2.0f);
            this.b(10.0f);
            this.a(pb.ak.cb);
        }
        this.f(255);
        this.k();
        this.a("axle.mixed_double_slab");
    }

    private static int materialFamilyForBlockId(int n) {
        if (n == AxleConfig.WOOD_ONLY_MIXED_ID || n >= AxleConfig.WOOL_WOOD_MIXED_FIRST_ID && n < AxleConfig.WOOL_WOOD_MIXED_FIRST_ID + 8) {
            return 1;
        }
        if (n >= AxleConfig.WOOL_ONLY_MIXED_FIRST_ID && n < AxleConfig.WOOL_ONLY_MIXED_FIRST_ID + 15) {
            return 2;
        }
        if (AxleRedPowerStoneSlabs.isMixedDoubleSlabId(n)) {
            return 0;
        }
        if (n >= AxleConfig.LEGACY_MIXED_FIRST_ID && n < AxleConfig.LEGACY_MIXED_FIRST_ID + 7 || n >= AxleConfig.WOOL_STONE_MIXED_FIRST_ID && n < AxleConfig.WOOL_STONE_MIXED_FIRST_ID + 12) {
            return 0;
        }
        return -1;
    }

    private static acn materialForBlockId(int n) {
        int n2 = AxleMixedDoubleSlab.materialFamilyForBlockId(n);
        if (n2 == 1) {
            return acn.d;
        }
        if (n2 == 2) {
            return acn.m;
        }
        return acn.e;
    }

    public static void setMixedRenderType(int n) {
        mixedRenderType = n;
    }

    public static int getMixedRenderType() {
        return mixedRenderType;
    }

    public int d() {
        return mixedRenderType;
    }

    public int getPairCode(int n) {
        return AxleMixedSlabLogic.pairCodeFromBlock(this.bO, n);
    }

    public boolean isWoodOnlyBlockFamily() {
        return this.legacyWoodOnlyBlock;
    }

    public boolean isWoodMaterialBlockFamily() {
        return this.materialFamily == 1;
    }

    public boolean isClothMaterialBlockFamily() {
        return this.materialFamily == 2;
    }

    public float blockStrength(xd xd2, yw yw2, int n, int n2, int n3) {
        float f = super.blockStrength(xd2, yw2, n, n2, n3);
        if (!this.isClothMaterialBlockFamily()) {
            return f;
        }
        return AxleWoolMiningSpeed.applyShearsBonus(f, yw2);
    }

    public boolean isWoolContainingBlockFamily() {
        return this.bO >= AxleConfig.WOOL_STONE_MIXED_FIRST_ID && this.bO < AxleConfig.WOOL_STONE_MIXED_FIRST_ID + 12 || this.bO >= AxleConfig.WOOL_WOOD_MIXED_FIRST_ID && this.bO < AxleConfig.WOOL_WOOD_MIXED_FIRST_ID + 8 || this.bO >= AxleConfig.WOOL_ONLY_MIXED_FIRST_ID && this.bO < AxleConfig.WOOL_ONLY_MIXED_FIRST_ID + 15;
    }

    public float getHardness(int n) {
        int n2 = this.getPairCode(n);
        if (!AxleMixedSlabLogic.isMixedPairCode(n2)) {
            return super.getHardness(n);
        }
        int n3 = AxleMixedSlabLogic.bottomTypeFromPairCode(n2);
        int n4 = AxleMixedSlabLogic.topTypeFromPairCode(n2);
        return Math.max(this.hardnessForType(n3), this.hardnessForType(n4));
    }

    private float hardnessForType(int n) {
        if (AxleMixedSlabLogic.typeIsRedPower(n)) {
            return AxleRedPowerStoneSlabs.getHardness(AxleMixedSlabLogic.redPowerMetadataForType(n));
        }
        if (AxleMixedSlabLogic.typeIsWood(n)) {
            return AxleWoodBlocks.WOOD_SLAB.getHardness(AxleMixedSlabLogic.woodMetadataForType(n));
        }
        if (AxleMixedSlabLogic.isWoolType(n)) {
            int n2 = AxleWoolBlocks.colourForType(n);
            return AxleWoolBlocks.getSingleSlabBlock(n2).getHardness(AxleWoolBlocks.localColourMetadata(n2));
        }
        return pb.ak.getHardness(AxleMixedSlabLogic.vanillaMetadataForType(n));
    }

    public void beginRenderHalf(int n) {
        this.beginRenderHalf(n, 0);
    }

    public void beginRenderHalf(int n, int n2) {
        if (n != 0 && n != 1) {
            throw new IllegalArgumentException("Invalid mixed slab render half: " + n);
        }
        this.renderHalf = n;
        this.renderMetadata = n2 & 0xF;
    }

    public void endRender() {
        this.renderHalf = -1;
        this.renderMetadata = 0;
        this.a(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
    }

    public boolean a() {
        return true;
    }

    public boolean b() {
        return true;
    }

    public void a(ali ali2, int n, int n2, int n3) {
        this.a(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
    }

    public void h() {
        if (this.renderHalf == 0) {
            this.a(0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 1.0f);
        } else if (this.renderHalf == 1) {
            this.a(0.0f, 0.5f, 0.0f, 1.0f, 1.0f, 1.0f);
        } else {
            this.a(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        }
    }

    public boolean a(ali ali2, int n, int n2, int n3, int n4) {
        if (this.renderHalf == 0 && n4 == 1 || this.renderHalf == 1 && n4 == 0) {
            return false;
        }
        return super.a(ali2, n, n2, n3, n4);
    }

    private int activeType(int n) {
        int n2 = this.getPairCode(n);
        if (!AxleMixedSlabLogic.isMixedPairCode(n2)) {
            return 0;
        }
        return this.renderHalf == 1 ? AxleMixedSlabLogic.topTypeFromPairCode(n2) : AxleMixedSlabLogic.bottomTypeFromPairCode(n2);
    }

    private int textureForType(int n, int n2) {
        if (n2 < 6) {
            return pb.ak.a(n, n2);
        }
        if (AxleMixedSlabLogic.typeIsRedPower(n2)) {
            return AxleRedPowerStoneSlabs.textureForMaterial(n, AxleMixedSlabLogic.redPowerMetadataForType(n2));
        }
        if (AxleMixedSlabLogic.typeIsWood(n2)) {
            return AxleWoodBlocks.WOOD_SLAB.a(n, n2 - 6);
        }
        int n3 = AxleWoolBlocks.colourForType(n2);
        return AxleWoolBlocks.getSingleSlabBlock(n3).a(n, AxleWoolBlocks.localColourMetadata(n3));
    }

    public int a(int n, int n2) {
        return this.textureForType(n, this.activeType(n2));
    }

    public int a_(int n) {
        return this.textureForType(n, this.activeType(this.renderMetadata));
    }

    public String getTextureFile() {
        int n = this.activeType(this.renderMetadata);
        return AxleMixedSlabLogic.typeIsRedPower(n) ? AxleRedPowerStoneSlabs.getTextureFile() : "/terrain.png";
    }

    public int d(ali ali2, int n, int n2, int n3, int n4) {
        return this.a(n4, ali2.e(n, n2, n3));
    }

    public boolean canSilkHarvest(xd xd2, yw yw2, int n, int n2, int n3, int n4) {
        return false;
    }

    public ArrayList<aan> getBlockDropped(xd xd2, int n, int n2, int n3, int n4, int n5) {
        ArrayList<aan> arrayList = new ArrayList<aan>(2);
        int n6 = this.getPairCode(n4);
        if (!AxleMixedSlabLogic.isMixedPairCode(n6)) {
            return arrayList;
        }
        arrayList.add(this.singleSlabStack(AxleMixedSlabLogic.bottomTypeFromPairCode(n6)));
        arrayList.add(this.singleSlabStack(AxleMixedSlabLogic.topTypeFromPairCode(n6)));
        return arrayList;
    }

    private aan singleSlabStack(int n) {
        if (AxleMixedSlabLogic.typeIsWood(n)) {
            return new aan((pb)AxleWoodBlocks.WOOD_SLAB, 1, AxleMixedSlabLogic.woodMetadataForType(n));
        }
        if (AxleMixedSlabLogic.isWoolType(n)) {
            return AxleWoolBlocks.singleSlabStack(AxleWoolBlocks.colourForType(n));
        }
        if (AxleMixedSlabLogic.typeIsRedPower(n)) {
            return AxleRedPowerStoneSlabs.singleSlabStack(AxleMixedSlabLogic.redPowerMetadataForType(n));
        }
        return new aan(pb.ak, 1, AxleMixedSlabLogic.vanillaMetadataForType(n));
    }

    protected aan b(int n) {
        return new aan((pb)this, 1, n & 0xF);
    }

    protected int c(int n) {
        return n & 0xF;
    }

    public float getSpecialExplosionResistance(xd xd2, int n, int n2, int n3, double d, double d2, double d3, nn nn2) {
        int n4 = this.getPairCode(xd2.e(n, n2, n3));
        if (!AxleMixedSlabLogic.isMixedPairCode(n4)) {
            return this.bQ;
        }
        int n5 = AxleMixedSlabLogic.bottomTypeFromPairCode(n4);
        int n6 = AxleMixedSlabLogic.topTypeFromPairCode(n4);
        return Math.max(this.explosionResistanceForType(n5), this.explosionResistanceForType(n6));
    }

    private float explosionResistanceForType(int n) {
        if (AxleMixedSlabLogic.typeIsRedPower(n)) {
            return AxleRedPowerStoneSlabs.explosionResistance(AxleMixedSlabLogic.redPowerMetadataForType(n));
        }
        if (AxleMixedSlabLogic.typeIsWood(n)) {
            return AxleWoodBlocks.WOOD_SLAB.bQ;
        }
        if (AxleMixedSlabLogic.isWoolType(n)) {
            return AxleWoolBlocks.getSingleSlabBlock((int)AxleWoolBlocks.colourForType((int)n)).bQ;
        }
        return pb.ak.bQ;
    }

    public boolean canHarvestBlock(yw yw2, int n) {
        int n2 = this.getPairCode(n);
        if (!AxleMixedSlabLogic.isMixedPairCode(n2)) {
            return super.canHarvestBlock(yw2, n);
        }
        int n3 = AxleMixedSlabLogic.bottomTypeFromPairCode(n2);
        int n4 = AxleMixedSlabLogic.topTypeFromPairCode(n2);
        if (AxleMixedSlabLogic.typeIsRedPower(n3)) {
            return AxleRedPowerStoneSlabs.canHarvestBlock(yw2, AxleMixedSlabLogic.redPowerMetadataForType(n3));
        }
        if (AxleMixedSlabLogic.typeIsRedPower(n4)) {
            return AxleRedPowerStoneSlabs.canHarvestBlock(yw2, AxleMixedSlabLogic.redPowerMetadataForType(n4));
        }
        if (n3 < 6) {
            return pb.ak.canHarvestBlock(yw2, n3);
        }
        if (n4 < 6) {
            return pb.ak.canHarvestBlock(yw2, n4);
        }
        if (AxleMixedSlabLogic.typeIsWood(n3)) {
            return AxleWoodBlocks.WOOD_SLAB.canHarvestBlock(yw2, AxleMixedSlabLogic.woodMetadataForType(n3));
        }
        if (AxleMixedSlabLogic.typeIsWood(n4)) {
            return AxleWoodBlocks.WOOD_SLAB.canHarvestBlock(yw2, AxleMixedSlabLogic.woodMetadataForType(n4));
        }
        int n5 = AxleWoolBlocks.colourForType(n3);
        return AxleWoolBlocks.getSingleSlabBlock(n5).canHarvestBlock(yw2, AxleWoolBlocks.localColourMetadata(n5));
    }

    public int getFlammability(ali ali2, int n, int n2, int n3, int n4, int n5) {
        int n6 = this.getPairCode(n5);
        if (!AxleMixedSlabLogic.isMixedPairCode(n6)) {
            return 0;
        }
        int n7 = AxleMixedSlabLogic.bottomTypeFromPairCode(n6);
        int n8 = AxleMixedSlabLogic.topTypeFromPairCode(n6);
        return Math.max(this.sourceFlammability(n7, ali2, n, n2, n3, n4), this.sourceFlammability(n8, ali2, n, n2, n3, n4));
    }

    private int sourceFlammability(int n, ali ali2, int n2, int n3, int n4, int n5) {
        if (AxleMixedSlabLogic.typeIsRedPower(n)) {
            return 0;
        }
        if (AxleMixedSlabLogic.typeIsWood(n)) {
            return pb.x.getFlammability(ali2, n2, n3, n4, n5, AxleMixedSlabLogic.woodMetadataForType(n));
        }
        if (AxleMixedSlabLogic.isWoolType(n)) {
            return pb.ab.getFlammability(ali2, n2, n3, n4, n5, AxleWoolBlocks.colourForType(n));
        }
        return 0;
    }

    public boolean isFlammable(ali ali2, int n, int n2, int n3, int n4, int n5) {
        return this.getFlammability(ali2, n, n2, n3, n4, n5) > 0;
    }

    public int getFireSpreadSpeed(xd xd2, int n, int n2, int n3, int n4, int n5) {
        int n6 = this.getPairCode(n5);
        if (!AxleMixedSlabLogic.isMixedPairCode(n6)) {
            return 0;
        }
        int n7 = AxleMixedSlabLogic.bottomTypeFromPairCode(n6);
        int n8 = AxleMixedSlabLogic.topTypeFromPairCode(n6);
        return Math.max(this.sourceFireSpread(n7, xd2, n, n2, n3, n4), this.sourceFireSpread(n8, xd2, n, n2, n3, n4));
    }

    private int sourceFireSpread(int n, xd xd2, int n2, int n3, int n4, int n5) {
        if (AxleMixedSlabLogic.typeIsRedPower(n)) {
            return 0;
        }
        if (AxleMixedSlabLogic.typeIsWood(n)) {
            return pb.x.getFireSpreadSpeed(xd2, n2, n3, n4, n5, AxleMixedSlabLogic.woodMetadataForType(n));
        }
        if (AxleMixedSlabLogic.isWoolType(n)) {
            return pb.ab.getFireSpreadSpeed(xd2, n2, n3, n4, n5, AxleWoolBlocks.colourForType(n));
        }
        return 0;
    }

    public boolean isWood(xd xd2, int n, int n2, int n3) {
        int n4 = this.getPairCode(xd2.e(n, n2, n3));
        return this.isWoodMaterialBlockFamily() && AxleMixedSlabLogic.isMixedPairCode(n4) && (AxleMixedSlabLogic.typeIsWood(AxleMixedSlabLogic.bottomTypeFromPairCode(n4)) || AxleMixedSlabLogic.typeIsWood(AxleMixedSlabLogic.topTypeFromPairCode(n4)));
    }

    public int a(int n, Random random, int n2) {
        return this.bO;
    }

    public int a(Random random) {
        return 1;
    }

    public void addCreativeItems(ArrayList arrayList) {
    }
}


// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
/**
 * Maps supported single-slab materials to stable ordered pair codes and handles mixed-slab placement and combination.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */
public final class AxleMixedSlabLogic {
    public static final int VANILLA_SINGLE_SLAB_ID = 44;
    public static final int LEGACY_MIXED_BLOCK_COUNT = 7;
    public static final int WOOL_STONE_MIXED_BLOCK_COUNT = 12;
    public static final int WOOL_WOOD_MIXED_BLOCK_COUNT = 8;
    public static final int WOOL_ONLY_MIXED_BLOCK_COUNT = 15;
    public static final int NEW_WOOL_MIXED_BLOCK_COUNT = 35;
    public static final int MIXED_BLOCK_COUNT = 43;
    public static final int TYPE_COUNT = 31;
    public static final int OLD_TYPE_COUNT = 10;
    public static final int FIRST_WOOL_TYPE = 10;
    public static final int FIRST_REDPOWER_TYPE = 26;
    public static final int REDPOWER_PAIR_FIRST_CODE = 672;
    public static final int REDPOWER_PAIR_COUNT = 280;
    public static final int UPPER_HALF_BIT = 8;
    public static final int METADATA_MASK = 15;
    public static final int FIRST_NEW_PAIR_CODE = 112;
    public static final int NEW_PAIR_CODE_LIMIT = 672;
    public static final int MAX_PAIR_CODE_EXCLUSIVE = 952;
    private static final String[] TYPE_NAMES = new String[]{"Stone", "Sandstone", "Petrified Oak", "Cobblestone", "Brick", "Stone Brick", "Oak Wood", "Spruce Wood", "Birch Wood", "Jungle Wood", "White Wool", "Orange Wool", "Magenta Wool", "Light Blue Wool", "Yellow Wool", "Lime Wool", "Pink Wool", "Gray Wool", "Light Gray Wool", "Cyan Wool", "Purple Wool", "Blue Wool", "Brown Wool", "Green Wool", "Red Wool", "Black Wool", "Marble", "Basalt", "Marble Brick", "Basalt Cobblestone", "Basalt Brick"};

    private AxleMixedSlabLogic() {
    }

    public static int typeFromSingleSlab(int n, int n2) {
        if (n == 44) {
            int n3 = n2 & 7;
            return n3 < 6 ? n3 : -1;
        }
        if (n == AxleConfig.WOOD_SINGLE_SLAB_ID) {
            return 6 + (n2 & 3);
        }
        if (AxleWoolBlocks.isWoolSingleSlabId(n)) {
            int n4 = AxleWoolBlocks.colourFromSingleSlab(n, n2);
            return n4 < 0 ? -1 : 10 + n4;
        }
        if (AxleRedPowerStoneSlabs.isSingleSlabId(n)) {
            int n5 = n2 & 7;
            return n5 < 5 ? 26 + n5 : -1;
        }
        return -1;
    }

    public static int typeFromItem(int n, int n2) {
        return AxleMixedSlabLogic.typeFromSingleSlab(n, n2);
    }

    public static boolean isValidType(int n) {
        return n >= 0 && n < 31;
    }

    public static boolean isMixedPair(int n, int n2) {
        return AxleMixedSlabLogic.isValidType(n) && AxleMixedSlabLogic.isValidType(n2) && n != n2;
    }

    /** Encodes an ordered bottom/top material pair; order matters because the two halves render separately. */
    public static int pairCode(int n, int n2) {
        if (!AxleMixedSlabLogic.isValidType(n) || !AxleMixedSlabLogic.isValidType(n2)) {
            throw new IllegalArgumentException("Invalid mixed slab type pair: " + n + ", " + n2);
        }
        if (n == n2) {
            throw new IllegalArgumentException("Matching slab types use their existing double-slab block");
        }
        if (n < 10 && n2 < 10) {
            return n * 10 + n2;
        }
        if (AxleMixedSlabLogic.typeIsRedPower(n) || AxleMixedSlabLogic.typeIsRedPower(n2)) {
            return 672 + AxleMixedSlabLogic.redPowerPairSlot(n, n2);
        }
        return 112 + AxleMixedSlabLogic.newPairSlot(n, n2);
    }

    public static boolean isMixedPairCode(int n) {
        if (n >= 0 && n < 100) {
            int n2 = n / 10;
            int n3 = n % 10;
            return n2 < 10 && n3 < 10 && n2 != n3;
        }
        return n >= 112 && n < 672 || n >= 672 && n < 952;
    }

    public static int bottomTypeFromPairCode(int n) {
        AxleMixedSlabLogic.requirePairCode(n);
        if (n < 100) {
            return n / 10;
        }
        if (n >= 672) {
            return AxleMixedSlabLogic.decodeRedPowerPairSlot(n - 672)[0];
        }
        return AxleMixedSlabLogic.decodeNewPairSlot(n - 112)[0];
    }

    public static int topTypeFromPairCode(int n) {
        AxleMixedSlabLogic.requirePairCode(n);
        if (n < 100) {
            return n % 10;
        }
        if (n >= 672) {
            return AxleMixedSlabLogic.decodeRedPowerPairSlot(n - 672)[1];
        }
        return AxleMixedSlabLogic.decodeNewPairSlot(n - 112)[1];
    }

    private static void requirePairCode(int n) {
        if (!AxleMixedSlabLogic.isMixedPairCode(n)) {
            throw new IllegalArgumentException("Invalid mixed slab pair code: " + n);
        }
    }

    private static int newPairSlot(int n, int n2) {
        if (AxleMixedSlabLogic.isWoolType(n) && AxleMixedSlabLogic.isWoolType(n2)) {
            int n3 = n2 - 10;
            int n4 = n - 10;
            int n5 = n3 < n4 ? n3 : n3 - 1;
            return 320 + n4 * 15 + n5;
        }
        if (AxleMixedSlabLogic.isWoolType(n) || AxleMixedSlabLogic.isWoolType(n2)) {
            int n6;
            int n7 = AxleMixedSlabLogic.isWoolType(n) ? n : n2;
            int n8 = n7 - 10;
            int n9 = n6 = AxleMixedSlabLogic.isWoolType(n) ? n2 : n;
            if (n6 < 6) {
                int n10 = n < 6 ? n * 16 + n8 : 96 + n8 * 6 + n6;
                return n10;
            }
            int n11 = n >= 6 && n < 10 ? (n - 6) * 16 + n8 : 64 + n8 * 4 + (n6 - 6);
            return 192 + n11;
        }
        throw new IllegalArgumentException("New mixed pair must contain wool: " + n + "/" + n2);
    }

    private static int redPowerPairSlot(int n, int n2) {
        if (AxleMixedSlabLogic.typeIsRedPower(n)) {
            int n3 = n - 26;
            int n4 = n2 < n ? n2 : n2 - 1;
            return n3 * 30 + n4;
        }
        return 150 + n * 5 + (n2 - 26);
    }

    private static int[] decodeRedPowerPairSlot(int n) {
        if (n < 0 || n >= 280) {
            throw new IllegalArgumentException("Invalid RedPower mixed-pair slot: " + n);
        }
        if (n < 150) {
            int n2 = n % 30;
            int n3 = 26 + n / 30;
            int n4 = n2 < n3 ? n2 : n2 + 1;
            return new int[]{n3, n4};
        }
        int n5 = n - 150;
        return new int[]{n5 / 5, 26 + n5 % 5};
    }

    private static int[] decodeNewPairSlot(int n) {
        if (n < 0 || n >= 560) {
            throw new IllegalArgumentException("Invalid wool mixed-pair slot: " + n);
        }
        if (n < 192) {
            if (n < 96) {
                return new int[]{n / 16, 10 + (n & 0xF)};
            }
            int n2 = n - 96;
            return new int[]{10 + n2 / 6, n2 % 6};
        }
        if (n < 320) {
            int n3 = n - 192;
            if (n3 < 64) {
                return new int[]{6 + n3 / 16, 10 + (n3 & 0xF)};
            }
            return new int[]{10 + (n3 -= 64) / 4, 6 + n3 % 4};
        }
        int n4 = n - 320;
        int n5 = n4 % 15;
        int n6 = n4 / 15;
        int n7 = n5 < n6 ? n5 : n5 + 1;
        return new int[]{10 + n6, 10 + n7};
    }

    public static boolean isWoodOnlyPair(int n) {
        return AxleMixedSlabLogic.isMixedPairCode(n) && AxleMixedSlabLogic.typeIsWood(AxleMixedSlabLogic.bottomTypeFromPairCode(n)) && AxleMixedSlabLogic.typeIsWood(AxleMixedSlabLogic.topTypeFromPairCode(n));
    }

    public static boolean isWoodOnlyPair(int n, int n2) {
        return AxleMixedSlabLogic.isMixedPair(n, n2) && AxleMixedSlabLogic.typeIsWood(n) && AxleMixedSlabLogic.typeIsWood(n2);
    }

    public static boolean isStoneContainingPair(int n) {
        return AxleMixedSlabLogic.isMixedPairCode(n) && (AxleMixedSlabLogic.bottomTypeFromPairCode(n) < 6 || AxleMixedSlabLogic.topTypeFromPairCode(n) < 6 || AxleMixedSlabLogic.typeIsRedPower(AxleMixedSlabLogic.bottomTypeFromPairCode(n)) || AxleMixedSlabLogic.typeIsRedPower(AxleMixedSlabLogic.topTypeFromPairCode(n)));
    }

    public static boolean isWoodMaterialPair(int n) {
        return AxleMixedSlabLogic.isMixedPairCode(n) && !AxleMixedSlabLogic.isStoneContainingPair(n) && (AxleMixedSlabLogic.typeIsWood(AxleMixedSlabLogic.bottomTypeFromPairCode(n)) || AxleMixedSlabLogic.typeIsWood(AxleMixedSlabLogic.topTypeFromPairCode(n)));
    }

    public static boolean isClothMaterialPair(int n) {
        return AxleMixedSlabLogic.isMixedPairCode(n) && !AxleMixedSlabLogic.isStoneContainingPair(n) && !AxleMixedSlabLogic.isWoodMaterialPair(n);
    }

    /** Resolves a stable pair code to its allocated mixed-double-slab block ID. */
    public static int blockIdForPairCode(int n) {
        AxleMixedSlabLogic.requirePairCode(n);
        if (n < 100) {
            if (AxleMixedSlabLogic.isWoodOnlyPair(n)) {
                return AxleConfig.WOOD_ONLY_MIXED_ID;
            }
            return AxleConfig.LEGACY_MIXED_FIRST_ID + (n >>> 4);
        }
        if (n >= 672) {
            return AxleRedPowerStoneSlabs.mixedBlockIdForSlot(n - 672);
        }
        int n2 = n - 112;
        if (n2 < 192) {
            return AxleConfig.WOOL_STONE_MIXED_FIRST_ID + (n2 >>> 4);
        }
        if (n2 < 320) {
            return AxleConfig.WOOL_WOOD_MIXED_FIRST_ID + (n2 - 192 >>> 4);
        }
        return AxleConfig.WOOL_ONLY_MIXED_FIRST_ID + (n2 - 320 >>> 4);
    }

    public static int metadataForPairCode(int n) {
        AxleMixedSlabLogic.requirePairCode(n);
        if (n < 100 && AxleMixedSlabLogic.isWoodOnlyPair(n)) {
            int n2 = AxleMixedSlabLogic.bottomTypeFromPairCode(n) - 6;
            int n3 = AxleMixedSlabLogic.topTypeFromPairCode(n) - 6;
            return n2 << 2 | n3;
        }
        if (n < 100) {
            return n & 0xF;
        }
        if (n >= 672) {
            return n - 672 & 0xF;
        }
        int n4 = n - 112;
        if (n4 < 192) {
            return n4 & 0xF;
        }
        if (n4 < 320) {
            return n4 - 192 & 0xF;
        }
        return n4 - 320 & 0xF;
    }

    public static int pairCodeFromBlock(int n, int n2) {
        int n3;
        int n4 = n2 & 0xF;
        if (n == AxleConfig.WOOD_ONLY_MIXED_ID) {
            int n5 = 6 + (n4 >>> 2 & 3);
            int n6 = 6 + (n4 & 3);
            if (!AxleMixedSlabLogic.isWoodOnlyPair(n5, n6)) {
                return -1;
            }
            return AxleMixedSlabLogic.pairCode(n5, n6);
        }
        int n7 = n - AxleConfig.LEGACY_MIXED_FIRST_ID;
        if (n7 >= 0 && n7 < 7) {
            int n8 = n7 << 4 | n4;
            return AxleMixedSlabLogic.isMixedPairCode(n8) ? n8 : -1;
        }
        if (n >= AxleConfig.WOOL_STONE_MIXED_FIRST_ID && n < AxleConfig.WOOL_STONE_MIXED_FIRST_ID + 12) {
            n3 = n - AxleConfig.WOOL_STONE_MIXED_FIRST_ID << 4 | n4;
        } else if (n >= AxleConfig.WOOL_WOOD_MIXED_FIRST_ID && n < AxleConfig.WOOL_WOOD_MIXED_FIRST_ID + 8) {
            n3 = 192 + (n - AxleConfig.WOOL_WOOD_MIXED_FIRST_ID << 4 | n4);
        } else if (n >= AxleConfig.WOOL_ONLY_MIXED_FIRST_ID && n < AxleConfig.WOOL_ONLY_MIXED_FIRST_ID + 15) {
            n3 = 320 + (n - AxleConfig.WOOL_ONLY_MIXED_FIRST_ID << 4 | n4);
        } else {
            if (AxleRedPowerStoneSlabs.isMixedDoubleSlabId(n)) {
                int n9 = AxleRedPowerStoneSlabs.mixedBlockIndexForId(n);
                int n10 = n9 << 4 | n4;
                int n11 = 672 + n10;
                return AxleMixedSlabLogic.isMixedPairCode(n11) ? n11 : -1;
            }
            return -1;
        }
        int n12 = 112 + n3;
        return AxleMixedSlabLogic.isMixedPairCode(n12) ? n12 : -1;
    }

    public static boolean isExpectedCombination(int n, int n2, boolean bl, int n3) {
        if (!AxleMixedSlabLogic.isMixedPair(n, n2)) {
            return false;
        }
        return n3 == 1 && !bl || n3 == 0 && bl;
    }

    public static int pairCodeForCombination(int n, boolean bl, int n2) {
        if (!AxleMixedSlabLogic.isMixedPair(n, n2)) {
            throw new IllegalArgumentException("Combination is not a mixed pair");
        }
        return bl ? AxleMixedSlabLogic.pairCode(n2, n) : AxleMixedSlabLogic.pairCode(n, n2);
    }

    /** Handles the cross-family merge path shared by vanilla, wood, wool and RedPower single slabs. */
    public static boolean tryCombineMixed(aan aan2, yw yw2, xd xd2, int n, int n2, int n3, int n4, int n5) {
        boolean bl;
        if (aan2 == null || aan2.a <= 0 || yw2 == null || xd2 == null) {
            return false;
        }
        if (!yw2.e(n, n2, n3)) {
            return false;
        }
        int n6 = xd2.a(n, n2, n3);
        if (n6 != 44 && n6 != AxleConfig.WOOD_SINGLE_SLAB_ID && !AxleWoolBlocks.isWoolSingleSlabId(n6) && !AxleRedPowerStoneSlabs.isSingleSlabId(n6)) {
            return false;
        }
        int n7 = xd2.e(n, n2, n3);
        int n8 = AxleMixedSlabLogic.typeFromItem(n5, aan2.i());
        int n9 = AxleMixedSlabLogic.typeFromSingleSlab(n6, n7);
        if (!AxleMixedSlabLogic.isValidType(n9) || !AxleMixedSlabLogic.isValidType(n8)) {
            return false;
        }
        boolean bl2 = bl = (n7 & 8) != 0;
        if (!AxleMixedSlabLogic.isExpectedCombination(n9, n8, bl, n4)) {
            return false;
        }
        int n10 = AxleMixedSlabLogic.pairCodeForCombination(n9, bl, n8);
        int n11 = AxleMixedSlabLogic.blockIdForPairCode(n10);
        int n12 = AxleMixedSlabLogic.metadataForPairCode(n10);
        AxleMixedDoubleSlab axleMixedDoubleSlab = AxleWoodBlocks.getMixedDoubleSlab(n11);
        if (axleMixedDoubleSlab == null) {
            axleMixedDoubleSlab = AxleRedPowerStoneSlabs.getMixedDoubleSlab(n11);
        }
        if (axleMixedDoubleSlab == null) {
            return false;
        }
        axleMixedDoubleSlab.a((ali)xd2, n, n2, n3);
        wu wu2 = axleMixedDoubleSlab.c(xd2, n, n2, n3);
        if (wu2 != null && !xd2.a(wu2)) {
            return false;
        }
        if (!xd2.d(n, n2, n3, n11, n12)) {
            return false;
        }
        vj vj2 = axleMixedDoubleSlab.cb;
        xd2.a((double)n + 0.5, (double)n2 + 0.5, (double)n3 + 0.5, vj2.d(), (vj2.b() + 1.0f) / 2.0f, vj2.c() * 0.8f);
        --aan2.a;
        return true;
    }

    public static String typeName(int n) {
        return AxleMixedSlabLogic.isValidType(n) ? TYPE_NAMES[n] : "Unknown";
    }

    public static String pairDisplayName(int n) {
        int n2 = AxleMixedSlabLogic.bottomTypeFromPairCode(n);
        int n3 = AxleMixedSlabLogic.topTypeFromPairCode(n);
        return AxleMixedSlabLogic.typeName(n2) + " Bottom / " + AxleMixedSlabLogic.typeName(n3) + " Top Mixed Double Slab";
    }

    public static boolean typeIsWood(int n) {
        return n >= 6 && n < 10;
    }

    public static boolean isWoolType(int n) {
        return n >= 10 && n < 26;
    }

    public static boolean typeIsRedPower(int n) {
        return n >= 26 && n < 31;
    }

    public static int redPowerMetadataForType(int n) {
        if (!AxleMixedSlabLogic.typeIsRedPower(n)) {
            throw new IllegalArgumentException("Not a RedPower stone type: " + n);
        }
        return n - 26;
    }

    public static int vanillaMetadataForType(int n) {
        if (n < 0 || n >= 6) {
            throw new IllegalArgumentException("Not a vanilla slab type: " + n);
        }
        return n;
    }

    public static int woodMetadataForType(int n) {
        if (!AxleMixedSlabLogic.typeIsWood(n)) {
            throw new IllegalArgumentException("Not an Axle wooden slab type: " + n);
        }
        return n - 6;
    }
}


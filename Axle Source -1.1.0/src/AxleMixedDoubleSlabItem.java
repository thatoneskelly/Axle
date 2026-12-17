// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import java.util.ArrayList;
/**
 * ItemBlock wrapper for Axle mixed double slabs; the double-block item is not exposed as an ordinary Creative entry.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleMixedDoubleSlabItem
extends vd {
    public AxleMixedDoubleSlabItem(int n) {
        super(n);
        this.g(0);
        this.a(true);
    }

    public int a(int n) {
        return n & 0xF;
    }

    public String a(aan aan2) {
        int n = AxleMixedSlabLogic.pairCodeFromBlock(this.d(), aan2.i());
        if (n < 0) {
            return super.a(aan2) + ".invalid_pair";
        }
        int n2 = AxleMixedSlabLogic.bottomTypeFromPairCode(n);
        int n3 = AxleMixedSlabLogic.topTypeFromPairCode(n);
        return super.a(aan2) + "." + AxleMixedDoubleSlabItem.keyForType(n2) + "_bottom_" + AxleMixedDoubleSlabItem.keyForType(n3) + "_top";
    }

    public void addCreativeItems(ArrayList arrayList) {
    }

    private static String keyForType(int n) {
        switch (n) {
            case 0: {
                return "stone";
            }
            case 1: {
                return "sandstone";
            }
            case 2: {
                return "petrified_oak";
            }
            case 3: {
                return "cobblestone";
            }
            case 4: {
                return "brick";
            }
            case 5: {
                return "stone_brick";
            }
            case 6: {
                return "oak";
            }
            case 7: {
                return "spruce";
            }
            case 8: {
                return "birch";
            }
            case 9: {
                return "jungle";
            }
            case 10: {
                return "white_wool";
            }
            case 11: {
                return "orange_wool";
            }
            case 12: {
                return "magenta_wool";
            }
            case 13: {
                return "light_blue_wool";
            }
            case 14: {
                return "yellow_wool";
            }
            case 15: {
                return "lime_wool";
            }
            case 16: {
                return "pink_wool";
            }
            case 17: {
                return "gray_wool";
            }
            case 18: {
                return "light_gray_wool";
            }
            case 19: {
                return "cyan_wool";
            }
            case 20: {
                return "purple_wool";
            }
            case 21: {
                return "blue_wool";
            }
            case 22: {
                return "brown_wool";
            }
            case 23: {
                return "green_wool";
            }
            case 24: {
                return "red_wool";
            }
            case 25: {
                return "black_wool";
            }
            case 26: {
                return "marble";
            }
            case 27: {
                return "basalt";
            }
            case 28: {
                return "marble_brick";
            }
            case 29: {
                return "basalt_cobblestone";
            }
            case 30: {
                return "basalt_brick";
            }
        }
        return "unknown";
    }
}


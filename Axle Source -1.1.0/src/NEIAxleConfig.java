// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import codechicken.nei.API;
import codechicken.nei.IConfigureNEI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
/**
 * Registers Axle’s NEI display adjustments, including hiding implementation-only double-slab items.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class NEIAxleConfig
implements IConfigureNEI {
    public void loadConfig() {
        int n;
        int[] nArray = AxleConfig.getMixedBlockIds();
        for (n = 0; n < nArray.length; ++n) {
            API.hideItem((int)nArray[n]);
        }
        API.hideItem((int)AxleConfig.WOOL_DOUBLE_SLAB_ID);
        API.hideItem((int)AxleConfig.WOOD_DOUBLE_SLAB_ID);
        n = pb.aj.bO;
        API.setItemDamageVariants((int)n, Collections.singletonList(6));
        int n2 = pb.bJ.bO;
        API.setOverrideName((int)n2, (int)0, (String)"End Stone");
        API.setItemDamageVariants((int)n2, Collections.singletonList(0));
        NEIAxleConfig.refreshRedPowerSlabs();
        ModLoader.getLogger().info("[Axle] NEI integration hid " + nArray.length + " mixed double-slab item IDs, hid wooden double-slab item " + AxleConfig.WOOD_DOUBLE_SLAB_ID + " and wool double-slab item " + AxleConfig.WOOL_DOUBLE_SLAB_ID + ", retained only vanilla double-slab metadata 6 (item " + n + ") and limited End Stone (item " + n2 + ") to metadata 0.");
    }

    public static void refreshRedPowerSlabs() {
        int n;
        AxleRedPowerStoneSlab axleRedPowerStoneSlab = AxleRedPowerStoneSlabs.SINGLE_SLAB;
        AxleRedPowerStoneDoubleSlab axleRedPowerStoneDoubleSlab = AxleRedPowerStoneSlabs.DOUBLE_SLAB;
        if (axleRedPowerStoneDoubleSlab != null) {
            API.hideItem((int)axleRedPowerStoneDoubleSlab.bO);
        }
        if (axleRedPowerStoneSlab != null) {
            // Keep the static type as Collection<Integer> so Java selects NEI's
            // integer-conversion overload. The ArrayList overload expects a list
            // of int[] ranges and stores its contents without conversion.
            Collection<Integer> damageVariants = new ArrayList<Integer>(5);
            for (n = 0; n < 5; ++n) {
                damageVariants.add(n);
            }
            API.setItemDamageVariants((int)axleRedPowerStoneSlab.bO, damageVariants);
        }
        if (AxleRedPowerStoneSlabs.getMixedFirstId() > 0) {
            for (int i = 0; i < 18; ++i) {
                n = AxleRedPowerStoneSlabs.getMixedFirstId() + i;
                API.hideItem((int)n);
            }
        }
    }
}


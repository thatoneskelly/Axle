// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import forge.IFuelHandler;
/**
 * Supplies the targeted Thaumcraft wood fuel handling registered by the optional integration.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleThaumcraftWoodFuelHandler
implements IFuelHandler {
    private final int woodBlockId;

    public AxleThaumcraftWoodFuelHandler(int n) {
        this.woodBlockId = n;
    }

    public int getItemBurnTime(aan aan2) {
        if (aan2 == null || aan2.c != this.woodBlockId) {
            return 0;
        }
        int n = aan2.h();
        switch (n) {
            case 2: 
            case 3: {
                return 600;
            }
            case 11: 
            case 12: {
                return 400;
            }
        }
        return 0;
    }
}


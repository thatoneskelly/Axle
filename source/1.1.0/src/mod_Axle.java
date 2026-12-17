// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import java.io.File;
/**
 * The single legacy ModLoader entry point. It registers render callbacks early and registers Axle blocks after the final mod registry is available.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class mod_Axle
extends BaseMod {
    private int logRenderId = -1;
    private int stairRenderId = -1;
    private int mixedSlabRenderId = -1;
    private boolean lateRegistrationComplete;

    public String getName() {
        return "Axle - Minecraft 1.2.5";
    }

    public String getVersion() {
        return "1.1.0";
    }

    public String getPriorities() {
        return "after:*";
    }

    /** Allocates the three renderer IDs before blocks and optional integrations are registered. */
    public void load() {
        File file = AxleConfig.load();
        ModLoader.getLogger().info("[Axle] Loaded block ID configuration from " + file.getPath());
        this.logRenderId = ModLoader.getUniqueBlockModelID((BaseMod)this, (boolean)true);
        this.stairRenderId = ModLoader.getUniqueBlockModelID((BaseMod)this, (boolean)true);
        this.mixedSlabRenderId = ModLoader.getUniqueBlockModelID((BaseMod)this, (boolean)true);
        pp.setDirectionalRenderType((int)this.logRenderId);
        nr.setCornerRenderType((int)this.stairRenderId);
        AxleMixedDoubleSlab.setMixedRenderType(this.mixedSlabRenderId);
        ModLoader.getLogger().info("[Axle] Registered directional log renderer with model ID " + this.logRenderId);
        ModLoader.getLogger().info("[Axle] Registered dynamic stair renderer with model ID " + this.stairRenderId);
        ModLoader.getLogger().info("[Axle] Registered mixed double-slab renderer with model ID " + this.mixedSlabRenderId);
    }

    private static void verifyBlockReplacements() {
        if (!(pb.J instanceof pp)) {
            throw new IllegalStateException("Axle requires the matching BlockLog replacement (pp.class)");
        }
        if (pb.m[pb.J.bO] == null || !(pb.m[pb.J.bO] instanceof pp)) {
            throw new IllegalStateException("Axle requires the registered vanilla log block to remain an Axle BlockLog or a compatible subclass (pp.class)");
        }
        if (!(pb.at instanceof nr && pb.aH instanceof nr && pb.bw instanceof nr && pb.bx instanceof nr && pb.bC instanceof nr)) {
            throw new IllegalStateException("Axle requires the matching BlockStairs replacement (nr.class)");
        }
    }

    static boolean isDirectionalLogRendererBlock(pb pb2) {
        return pb2 != null && mod_Axle.isDirectionalLogRendererClass(pb2.getClass(), pb2.bO);
    }

    static boolean isDirectionalLogRendererClass(Class<?> clazz, int n) {
        return clazz != null && pb.J != null && pp.class.isAssignableFrom(clazz) && n == pb.J.bO;
    }

    /** Runs after other mods have registered blocks, so saved IDs are checked against final registries. */
    public void modsLoaded() {
        if (this.lateRegistrationComplete) {
            return;
        }
        ModLoader.getLogger().info("[Axle] Post-init: checking final block and item registries before registering Axle blocks.");
        boolean bl = "auto".equals(AxleConfig.getAllocationMode());
        String[] stringArray = AxleConfig.resolveAutomaticBlockIds(pb.m, yr.e);
        if (bl) {
            if (stringArray.length == 0) {
                ModLoader.getLogger().info("[Axle] All configured block-ID ranges were free in the final registries; keeping them.");
            } else {
                ModLoader.getLogger().info("[Axle] Automatic allocation completed against the final registries and was saved as fixed.");
                for (String string : stringArray) {
                    ModLoader.getLogger().info("[Axle] " + string);
                }
            }
        } else {
            ModLoader.getLogger().info("[Axle] Using the saved fixed block-ID allocation; checking it against the final registries.");
        }
        mod_Axle.verifyBlockReplacements();
        AxleWoodBlocks.register();
        AxleCompatibilityManager.initialize();
        this.lateRegistrationComplete = true;
        ModLoader.getLogger().info("[Axle] Post-init registry check and block registration completed successfully.");
    }

    public boolean renderWorldBlock(vl vl2, ali ali2, int n, int n2, int n3, pb pb2, int n4) {
        if (mod_Axle.isDirectionalLogRendererBlock(pb2) && n4 == this.logRenderId) {
            return DirectionalLogRenderer.renderWorldBlock(vl2, n, n2, n3, pb2, ali2);
        }
        if (AxleIC2RubberWoodCompatibility.isRubberWoodBlock(pb2) && n4 == this.logRenderId) {
            return DirectionalLogRenderer.renderIC2RubberWoodWorldBlock(vl2, n, n2, n3, pb2, ali2);
        }
        if (AxleRedPowerRubberWoodCompatibility.isRubberWoodBlock(pb2) && n4 == this.logRenderId) {
            return DirectionalLogRenderer.renderRedPowerRubberWoodWorldBlock(vl2, n, n2, n3, pb2, ali2);
        }
        if (AxleThaumcraftWoodCompatibility.isCustomWoodBlock(pb2) && n4 == this.logRenderId) {
            return DirectionalLogRenderer.renderThaumcraftWoodWorldBlock(vl2, n, n2, n3, pb2, ali2);
        }
        if (pb2 instanceof nr && n4 == this.stairRenderId) {
            return CornerStairsRenderer.renderWorldBlock(vl2, ali2, n, n2, n3, pb2);
        }
        if (pb2 instanceof AxleMixedDoubleSlab && n4 == this.mixedSlabRenderId) {
            return AxleMixedSlabRenderer.renderWorldBlock(vl2, ali2, n, n2, n3, (AxleMixedDoubleSlab)pb2);
        }
        return false;
    }

    public void renderInvBlock(vl vl2, pb pb2, int n, int n2) {
        if (mod_Axle.isDirectionalLogRendererBlock(pb2) && n2 == this.logRenderId) {
            DirectionalLogRenderer.renderInventoryBlock(vl2, pb2, n, this.logRenderId);
        } else if (AxleIC2RubberWoodCompatibility.isRubberWoodBlock(pb2) && n2 == this.logRenderId) {
            DirectionalLogRenderer.renderInventoryBlock(vl2, pb2, n, this.logRenderId);
        } else if (AxleRedPowerRubberWoodCompatibility.isRubberWoodBlock(pb2) && n2 == this.logRenderId) {
            DirectionalLogRenderer.renderInventoryBlock(vl2, pb2, n, this.logRenderId);
        } else if (AxleThaumcraftWoodCompatibility.isCustomWoodBlock(pb2) && n2 == this.logRenderId) {
            DirectionalLogRenderer.renderInventoryBlock(vl2, pb2, n, this.logRenderId);
        } else if (pb2 instanceof nr && n2 == this.stairRenderId) {
            CornerStairsRenderer.renderInventoryBlock(vl2, pb2, n);
        } else if (pb2 instanceof AxleMixedDoubleSlab && n2 == this.mixedSlabRenderId) {
            AxleMixedSlabRenderer.renderInventoryBlock(vl2, (AxleMixedDoubleSlab)pb2, n);
        }
    }
}


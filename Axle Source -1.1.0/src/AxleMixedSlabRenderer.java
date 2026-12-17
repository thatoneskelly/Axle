// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import forge.MinecraftForgeClient;
/**
 * Renders each half of a mixed double slab with that half’s own material and texture atlas.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleMixedSlabRenderer {
    private static final int STANDARD_BLOCK_RENDER_TYPE = 0;

    private AxleMixedSlabRenderer() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static boolean renderWorldBlock(vl vl2, ali ali2, int n, int n2, int n3, AxleMixedDoubleSlab axleMixedDoubleSlab) {
        int n4 = ali2.e(n, n2, n3);
        boolean bl = false;
        try {
            bl |= AxleMixedSlabRenderer.renderWorldHalf(vl2, n, n2, n3, axleMixedDoubleSlab, n4, 0, 0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 1.0f);
        }
        finally {
            axleMixedDoubleSlab.endRender();
        }
        return bl |= AxleMixedSlabRenderer.renderWorldHalf(vl2, n, n2, n3, axleMixedDoubleSlab, n4, 1, 0.0f, 0.5f, 0.0f, 1.0f, 1.0f, 1.0f);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    /** Each half can use a different texture sheet; bind its atlas separately before dispatching the block renderer. */
    private static boolean renderWorldHalf(vl vl2, int n, int n2, int n3, AxleMixedDoubleSlab axleMixedDoubleSlab, int n4, int n5, float f, float f2, float f3, float f4, float f5, float f6) {
        axleMixedDoubleSlab.beginRenderHalf(n5, n4);
        axleMixedDoubleSlab.a(f, f2, f3, f4, f5, f6);
        MinecraftForgeClient.bindTexture((String)axleMixedDoubleSlab.getTextureFile());
        try {
            boolean bl = vl2.o((pb)axleMixedDoubleSlab, n, n2, n3);
            return bl;
        }
        finally {
            MinecraftForgeClient.unbindTexture();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void renderInventoryBlock(vl vl2, AxleMixedDoubleSlab axleMixedDoubleSlab, int n) {
        int n2 = AxleMixedDoubleSlab.getMixedRenderType();
        try {
            AxleMixedDoubleSlab.setMixedRenderType(0);
            AxleMixedSlabRenderer.renderInventoryHalf(vl2, axleMixedDoubleSlab, n, 0);
            AxleMixedSlabRenderer.renderInventoryHalf(vl2, axleMixedDoubleSlab, n, 1);
        }
        finally {
            axleMixedDoubleSlab.endRender();
            AxleMixedDoubleSlab.setMixedRenderType(n2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void renderInventoryHalf(vl vl2, AxleMixedDoubleSlab axleMixedDoubleSlab, int n, int n2) {
        axleMixedDoubleSlab.beginRenderHalf(n2, n);
        MinecraftForgeClient.bindTexture((String)axleMixedDoubleSlab.getTextureFile());
        try {
            vl2.a((pb)axleMixedDoubleSlab, n, 1.0f);
        }
        finally {
            MinecraftForgeClient.unbindTexture();
        }
    }
}


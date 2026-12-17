// Recovered from the Axle 1.0.0 Prism patch with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import java.util.ArrayList;
import java.util.Random;

/**
 * Axle’s replacement for the vanilla BlockStairs class. It preserves vanilla stair registration while routing Axle stairs through dynamic corner logic.
 *
 * Recovered from the tested 1.0.0 Prism class file; see docs/SOURCE-RECOVERY.md.
 */
public class nr
extends pb {
    private pb a;
    private static final int VANILLA_STAIR_RENDER_TYPE = 10;
    private static int cornerRenderType = 10;

    public static void setCornerRenderType(int n) {
        cornerRenderType = n;
    }

    public static int getCornerRenderType() {
        return cornerRenderType;
    }

    protected nr(int n, pb pb2) {
        super(n, pb2.bN, pb2.cd);
        this.a = pb2;
        this.c(pb2.bP);
        this.b(pb2.bQ / 3.0f);
        this.a(pb2.cb);
        this.f(255);
    }

    public void a(ali ali2, int n, int n2, int n3) {
        this.a(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
    }

    public wu c(xd xd2, int n, int n2, int n3) {
        return super.c(xd2, n, n2, n3);
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return false;
    }

    public int d() {
        return cornerRenderType;
    }

    public boolean a(ali ali2, int n, int n2, int n3, int n4) {
        return super.a(ali2, n, n2, n3, n4);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(xd xd2, int n, int n2, int n3, wu wu2, ArrayList arrayList) {
        int n4 = xd2.e(n, n2, n3);
        float[][] fArray = CornerStairsLogic.getBoxes((ali)xd2, (int)n, (int)n2, (int)n3, (int)n4);
        try {
            for (int i = 0; i < fArray.length; ++i) {
                float[] fArray2 = fArray[i];
                this.a(fArray2[0], fArray2[1], fArray2[2], fArray2[3], fArray2[4], fArray2[5]);
                super.a(xd2, n, n2, n3, wu2, arrayList);
            }
        }
        finally {
            this.a(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        }
    }

    public void b(xd xd2, int n, int n2, int n3, Random random) {
        this.a.b(xd2, n, n2, n3, random);
    }

    public void a(xd xd2, int n, int n2, int n3, yw yw2) {
        this.a.a(xd2, n, n2, n3, yw2);
    }

    public void b(xd xd2, int n, int n2, int n3, int n4) {
        this.a.b(xd2, n, n2, n3, n4);
    }

    public int d(ali ali2, int n, int n2, int n3) {
        return this.a.d(ali2, n, n2, n3);
    }

    public float e(ali ali2, int n, int n2, int n3) {
        return this.a.e(ali2, n, n2, n3);
    }

    public float a(nn nn2) {
        return this.a.a(nn2);
    }

    public int c() {
        return this.a.c();
    }

    public int a(int n, int n2) {
        return this.a.a(n, 0);
    }

    public int a_(int n) {
        return this.a.a(n, 0);
    }

    public int e() {
        return this.a.e();
    }

    public wu d(xd xd2, int n, int n2, int n3) {
        return this.a.d(xd2, n, n2, n3);
    }

    public void a(xd xd2, int n, int n2, int n3, nn nn2, bo bo2) {
        this.a.a(xd2, n, n2, n3, nn2, bo2);
    }

    public boolean j() {
        return this.a.j();
    }

    public boolean a(int n, boolean bl) {
        return this.a.a(n, bl);
    }

    public boolean e(xd xd2, int n, int n2, int n3) {
        return this.a.e(xd2, n, n2, n3);
    }

    public void a(xd xd2, int n, int n2, int n3) {
        super.a(xd2, n, n2, n3, 0);
        this.a.a(xd2, n, n2, n3);
    }

    public void b_(xd xd2, int n, int n2, int n3) {
        this.a.b_(xd2, n, n2, n3);
        nr.refreshHorizontalRenderArea(xd2, n, n2, n3, "removal");
    }

    public void b(xd xd2, int n, int n2, int n3, nn nn2) {
        this.a.b(xd2, n, n2, n3, nn2);
    }

    public void a(xd xd2, int n, int n2, int n3, Random random) {
        this.a.a(xd2, n, n2, n3, random);
    }

    public boolean b(xd xd2, int n, int n2, int n3, yw yw2) {
        return this.a.b(xd2, n, n2, n3, yw2);
    }

    public void b(xd xd2, int n, int n2, int n3) {
        this.a.b(xd2, n, n2, n3);
    }

    public void a(xd xd2, int n, int n2, int n3, acq acq2) {
        int n4 = CornerStairsPlacement.facingMetadataFromYaw((float)acq2.u);
        CornerStairsPlacement.Decision decision = CornerStairsPlacement.readOriginalMouseOver((xd)xd2, (int)n, (int)n2, (int)n3, (acq)acq2);
        int n5 = n4 | decision.halfBit;
        xd2.f(n, n2, n3, n5);
        int n6 = CornerStairsLogic.getShape((ali)xd2, (int)n, (int)n2, (int)n3, (int)n5);
        CornerStairsDebugState.recordPlacement((int)n, (int)n2, (int)n3, (int)decision.supportX, (int)decision.supportY, (int)decision.supportZ, (int)decision.side, (double)decision.localX, (double)decision.localY, (double)decision.localZ, (boolean)decision.exactMouseOver, (String)decision.reason, (int)n5, (int)n6);
        nr.refreshHorizontalRenderArea(xd2, n, n2, n3, "placement");
    }

    private static void refreshHorizontalRenderArea(xd xd2, int n, int n2, int n3, String string) {
        xd2.k(n, n2, n3);
        xd2.k(n - 1, n2, n3);
        xd2.k(n + 1, n2, n3);
        xd2.k(n, n2, n3 - 1);
        xd2.k(n, n2, n3 + 1);
        CornerStairsDebugState.recordRenderRefresh((int)n, (int)n2, (int)n3, (String)string);
    }

    public void a(xd xd2, int n, int n2, int n3, int n4) {
        super.a(xd2, n, n2, n3, n4);
        CornerStairsDebugState.recordNeighborUpdate((int)n, (int)n2, (int)n3, (int)n4);
        xd2.k(n, n2, n3);
    }

    public void c(xd xd2, int n, int n2, int n3, int n4) {
        xd2.k(n, n2, n3);
    }
}

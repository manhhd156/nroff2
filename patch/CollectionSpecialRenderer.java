/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.CollectionCardPose;
import a.I;
import a.aq_0;
import a.bp_0;
import a.c_0;
import a.q_0;
import javax.microedition.lcdui.Image;
import patch.BrolyCollection397;
import patch.CollectionRuntimeGuard;
import patch.GokuMuiCollectionIdle;
import patch.ServerGameClock;

public final class CollectionSpecialRenderer {
    private static Image roseIdle;
    private static boolean roseIdleTried;
    private static final int[][] ROSE_IDLE;

    private CollectionSpecialRenderer() {
    }

    private static c_0 actor(I i, int n2, int n3, int n4) {
        c_0 c_02 = i.k;
        if (c_02 == null) {
            i.k = c_02 = new c_0();
        }
        c_02.aB = n2;
        c_02.aD = n3;
        c_02.aC = n4;
        c_02.aE = -1;
        i.G = 1;
        return c_02;
    }

    private static void ensureRoseIdle() {
        if (CollectionRuntimeGuard.skipRoseIdleImage()) {
            return;
        }
        roseIdleTried = true;
        try {
            roseIdle = Image.createImage((String)"/x1/blackrose/main_72_Parado.png");
        }
        catch (Throwable throwable) {
            roseIdle = null;
        }
    }

    private static void drawRoseIdle(q_0 q_02, int n2, int n3) {
        long l2;
        CollectionSpecialRenderer.ensureRoseIdle();
        if (q_02 == null || q_02.a == null || roseIdle == null) {
            return;
        }
        try {
            l2 = ServerGameClock.nowMillis();
        }
        catch (Throwable throwable) {
            l2 = System.currentTimeMillis();
        }
        int n4 = (int)(l2 / 90L % (long)ROSE_IDLE.length);
        int[] nArray = ROSE_IDLE[n4];
        int n5 = nArray[4] * nArray[2] / 10000;
        int n6 = nArray[5] * nArray[3] / 10000;
        q_02.a.drawRegion(roseIdle, nArray[0], nArray[1], nArray[2], nArray[3], 0, n2 - n5, n3 - n6, 20);
    }

    public static boolean draw(I i, q_0 q_02, int n2, int n3) {
        if (i != null && i.fr == 24 && BrolyCollection397.draw(q_02, n2, n3)) {
            return true;
        }
        if (i != null && i.fr == 23 && GokuMuiCollectionIdle.draw(q_02, n2, n3)) {
            return true;
        }
        if (i == null || q_02 == null) {
            return false;
        }
        int n4 = CollectionCardPose.frame(i);
        if (i.fr == 17) {
            c_0 c_02 = CollectionSpecialRenderer.actor(i, 994, 995, 996);
            c_02.a(q_02, n2, n3, 1, n4, true);
            return true;
        }
        if (i.fr == 18) {
            c_0 c_03 = CollectionSpecialRenderer.actor(i, 1204, 1205, 1206);
            c_03.a(q_02, n2, n3, 1, n4, true);
            return true;
        }
        if (i.fr == 19) {
            int n5 = bp_0.se;
            int n6 = n4;
            int n7 = n4;
            if (i.H >= 3) {
                aq_0.b(q_02, 14676, n2 + 2, n3 - 7, 0, n5);
                aq_0.b(q_02, 14675, n2, n3 - 17 + n7, 0, n5);
                aq_0.b(q_02, 14674, n2 + 12, n3 - 29 + n6, 0, n5);
            } else if (i.H >= 2) {
                aq_0.b(q_02, 14673, n2 + 2, n3 - 7, 0, n5);
                aq_0.b(q_02, 14672, n2, n3 - 17 + n7, 0, n5);
                aq_0.b(q_02, 14671, n2 + 12, n3 - 29 + n6, 0, n5);
            } else {
                aq_0.b(q_02, 14670, n2 + 2, n3 - 7, 0, n5);
                aq_0.b(q_02, 14669, n2, n3 - 17 + n7, 0, n5);
                aq_0.b(q_02, 14668, n2 + 12, n3 - 29 + n6, 0, n5);
            }
            return true;
        }
        if (i.fr == 20) {
            CollectionSpecialRenderer.drawRoseIdle(q_02, n2, n3);
            return true;
        }
        return false;
    }

    static {
        ROSE_IDLE = new int[][]{{1, 1, 33, 51, 4242, 10000}, {35, 1, 33, 52, 4242, 10000}, {69, 1, 33, 52, 4242, 10000}, {103, 1, 33, 52, 4242, 10000}, {137, 1, 33, 51, 4242, 10000}, {171, 1, 33, 50, 4242, 10000}, {205, 1, 34, 49, 4118, 10000}, {240, 1, 33, 50, 4242, 10000}};
    }
}


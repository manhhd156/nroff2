/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import patch.DH23Access;

public final class BrolyUltimate390Motion {
    private static final int PT1 = 3;
    private static final int PT2 = 5;
    private static final int CINEMA = 6;
    private static final int FINAL = 8;
    private static final long PUSH_MS = 350L;
    private static boolean pushStarted;
    private static boolean pushFinished;
    private static long pushStart;
    private static int pushFrom;
    private static int pushTo;
    private static c_0 pushedTarget;
    private static boolean anchorSet;
    private static int anchorX;
    private static int anchorY;
    private static c_0 anchoredBoss;

    private BrolyUltimate390Motion() {
    }

    public static synchronized void reset() {
        pushStarted = false;
        pushFinished = false;
        pushStart = 0L;
        pushedTarget = null;
        anchorSet = false;
        anchoredBoss = null;
    }

    public static void holdPosition(c_0 c_02, int n2, int n3) {
    }

    public static void noFinalLift(c_0 c_02, int n2) {
    }

    public static synchronized void update(long l2, c_0 c_02, c_0 c_03, int n2, boolean bl2, int n3) {
        if (c_02 == null || c_03 == null) {
            return;
        }
        if (!anchorSet && n2 >= 5 && n2 <= 8) {
            anchorSet = true;
            anchoredBoss = c_02;
            anchorX = DH23Access.x(c_02);
            anchorY = DH23Access.ypos(c_02);
        }
        if (anchorSet && c_02 == anchoredBoss && n2 >= 6 && n2 <= 8) {
            DH23Access.setX(c_02, anchorX);
            DH23Access.setY(c_02, anchorY);
        }
        if (!pushStarted && bl2 && (n2 == 3 || n2 == 5) && DH23Access.alive(c_03)) {
            pushStarted = true;
            pushedTarget = c_03;
            pushFrom = DH23Access.x(c_03);
            pushTo = Math.max(0, Math.min(1919, pushFrom + (n3 < 0 ? -100 : 100)));
            pushStart = l2;
        }
        if (!pushStarted || pushFinished || pushedTarget != c_03) {
            return;
        }
        if (!DH23Access.alive(c_03)) {
            pushFinished = true;
            return;
        }
        long l3 = Math.max(0L, l2 - pushStart);
        double d2 = Math.min(1.0, (double)l3 / 350.0);
        double d3 = d2 * d2 * (3.0 - 2.0 * d2);
        int n4 = pushFrom + (int)Math.round((double)(pushTo - pushFrom) * d3);
        DH23Access.setX(c_03, n4);
        if (d2 >= 1.0) {
            pushFinished = true;
        }
    }
}


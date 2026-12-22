/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;

public final class GodWheelSky {
    private static boolean saved;
    private static boolean oldDark;
    private static int oldColor;

    private GodWheelSky() {
    }

    public static void start() {
        if (saved) {
            return;
        }
        am am2 = am.a_am_a();
        if (am2 == null) {
            return;
        }
        oldDark = am2.dF;
        oldColor = am2.lQ;
        saved = true;
        am2.cV();
    }

    public static void finish() {
        if (!saved) {
            return;
        }
        am am2 = am.a_am_a();
        if (am2 != null) {
            am2.dF = oldDark;
            am2.lQ = oldColor;
        }
        saved = false;
    }
}


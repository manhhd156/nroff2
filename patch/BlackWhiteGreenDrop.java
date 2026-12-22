/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import a.m;
import patch.BGAccess;
import patch.DH23Access;
import patch.DT;

public final class BlackWhiteGreenDrop {
    private static final int FIRST_GREEN_BALL = 2074;
    private static final int GREEN_BALL_COUNT = 7;
    private static final int DROP_PERCENT = 5;

    private BlackWhiteGreenDrop() {
    }

    public static void tryDrop(c_0 c_02) {
        try {
            if (c_02 == null) {
                return;
            }
            if (BGAccess.random(100) >= 5) {
                return;
            }
            m m2 = new m();
            m2.cp = DH23Access.x(c_02);
            m2.cq = DH23Access.ypos(c_02);
            m2.cI = 1;
            int n2 = 2074 + BGAccess.random(7);
            int n3 = BGAccess.drop5(m2, n2, 1, -1, 0);
            if (n3 >= 0) {
                DT.autoAttract(n3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import a.m;
import patch.BGAccess;
import patch.DH23Access;
import patch.DT;

public final class WorldBossWhetstoneDrop {
    public static final int WHETSTONE_ID = 1439;
    public static final int DROP_PERCENT = 20;

    private WorldBossWhetstoneDrop() {
    }

    public static boolean eligibleId(int n2) {
        if (n2 >= -30003 && n2 <= -30001) {
            return true;
        }
        if (n2 >= -30012 && n2 <= -30010) {
            return true;
        }
        if (n2 >= -30103 && n2 <= -30101) {
            return true;
        }
        if (n2 >= -30113 && n2 <= -30111) {
            return true;
        }
        if (n2 >= -30202 && n2 <= -30201) {
            return true;
        }
        if (n2 >= -30214 && n2 <= -30210) {
            return true;
        }
        return n2 >= -30225 && n2 <= -30220;
    }

    public static void tryDrop(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        try {
            int n2 = DH23Access.z(c_02);
            if (!WorldBossWhetstoneDrop.eligibleId(n2)) {
                return;
            }
            if (BGAccess.random(100) >= 20) {
                return;
            }
            m m2 = new m();
            m2.cp = DH23Access.x(c_02);
            m2.cq = DH23Access.ypos(c_02);
            m2.cI = 1;
            int n3 = BGAccess.drop5(m2, 1439, 1, -1, 0);
            if (n3 >= 0) {
                DT.autoAttract(n3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


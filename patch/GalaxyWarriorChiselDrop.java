/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import a.m;
import patch.BGAccess;
import patch.DH23Access;

public final class GalaxyWarriorChiselDrop {
    public static final int CHISEL_ID = 1438;

    private GalaxyWarriorChiselDrop() {
    }

    public static void tryDrop(c_0 c_02, int n2) {
        if (c_02 == null || n2 < 0 || n2 >= 5) {
            return;
        }
        try {
            int n3 = BGAccess.random(100);
            if (n3 < 0) {
                n3 = -n3;
            }
            if (n3 % 100 >= 20) {
                return;
            }
            m m2 = new m();
            m2.cp = DH23Access.x(c_02) + 24;
            m2.cq = DH23Access.ypos(c_02);
            m2.cI = 1;
            BGAccess.drop5(m2, 1438, 1, -1, 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import patch.DH23Access;

public final class SuperLeagueRingOut {
    private SuperLeagueRingOut() {
    }

    public static boolean isOut(c_0 c_02) {
        if (c_02 == null) {
            return false;
        }
        int n2 = DH23Access.ypos(c_02);
        int n3 = DH23Access.x(c_02);
        return n2 > 264 && (n3 <= 150 || n3 >= 630);
    }
}


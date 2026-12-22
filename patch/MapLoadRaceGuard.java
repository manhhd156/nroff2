/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.c_0;
import patch.DH23Access;

public final class MapLoadRaceGuard {
    private static int sourceMap = -999;
    private static int destMap = -999;
    private static int token = -1;

    private MapLoadRaceGuard() {
    }

    public static synchronized void arm(int n2, int n3) {
        sourceMap = ba.pU;
        destMap = n2;
        token = n3;
    }

    public static synchronized boolean allowFinish(int n2, int n3, boolean bl2) {
        int n4 = ba.pU;
        c_0 c_02 = DH23Access.player();
        if (n3 != token || n2 != destMap) {
            return false;
        }
        if (bl2 && (c_02 == null || DH23Access.hp(c_02) <= 0L)) {
            System.out.println(">>>> OFFLINE SPACESHIP GUARD: cancel timeout while dead dest=" + n2);
            MapLoadRaceGuard.clear();
            return false;
        }
        if (sourceMap >= 0 && n4 != sourceMap && n4 != n2) {
            System.out.println(">>>> OFFLINE SPACESHIP GUARD: cancel stale source=" + sourceMap + " current=" + n4 + " dest=" + n2);
            MapLoadRaceGuard.clear();
            return false;
        }
        if (n4 == n2 && n4 != sourceMap) {
            System.out.println(">>>> OFFLINE SPACESHIP GUARD: destination already loaded " + n2);
            MapLoadRaceGuard.clear();
            return false;
        }
        MapLoadRaceGuard.clear();
        return true;
    }

    private static void clear() {
        sourceMap = -999;
        destMap = -999;
        token = -1;
    }
}


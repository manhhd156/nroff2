/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.ba;
import a.c_0;
import java.util.Hashtable;
import patch.DH23Access;

public final class BossSpawnGroundResolver {
    private static final Hashtable lastY = new Hashtable();
    private static final Hashtable lastX = new Hashtable();
    private static int lastMap = Integer.MIN_VALUE;
    private static final int NO_FLOOR = Integer.MIN_VALUE;

    private BossSpawnGroundResolver() {
    }

    private static boolean isWorldBossId(int n2) {
        if (n2 == -30119) {
            return false;
        }
        return n2 <= -30000 && n2 >= -30999;
    }

    public static void tick() {
        try {
            int n2 = ba.pU;
            if (n2 != lastMap) {
                lastY.clear();
                lastX.clear();
                lastMap = n2;
            }
            if (am.U == null || ba.pM <= 0 || ba.pN <= 0) {
                return;
            }
            int n3 = ba.aA > 0 ? ba.aA : 24;
            int n4 = am.U.size();
            for (int i = 0; i < n4; ++i) {
                int n5;
                Object e2 = am.U.elementAt(i);
                if (!(e2 instanceof c_0)) continue;
                c_0 c_02 = (c_0)e2;
                try {
                    n5 = DH23Access.z(c_02);
                }
                catch (Throwable throwable) {
                    continue;
                }
                if (!BossSpawnGroundResolver.isWorldBossId(n5)) continue;
                try {
                    BossSpawnGroundResolver.protect(c_02, n3);
                    continue;
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void protect(c_0 c_02, int n2) {
        int n3;
        int n4 = BossSpawnGroundResolver.clampX(DH23Access.x(c_02), n2);
        int n5 = DH23Access.ypos(c_02);
        Integer n6 = (Integer)lastY.get(c_02);
        Integer n7 = (Integer)lastX.get(c_02);
        if (n6 == null || n7 == null) {
            if (!BossSpawnGroundResolver.isStandingOnFloor(n4, n5, n2)) {
                BossSpawnGroundResolver.initialResolve(c_02, n2);
                n4 = DH23Access.x(c_02);
                n5 = DH23Access.ypos(c_02);
            }
            BossSpawnGroundResolver.remember(c_02, n4, n5);
            return;
        }
        int n8 = n6;
        int n9 = n7;
        if (BossSpawnGroundResolver.isStandingOnFloor(n4, n5, n2)) {
            BossSpawnGroundResolver.remember(c_02, n4, n5);
            return;
        }
        if (n5 >= n8 && (n3 = BossSpawnGroundResolver.firstCrossedFloor(n4, n8, n5, n2)) != Integer.MIN_VALUE) {
            BossSpawnGroundResolver.place(c_02, n4, n3);
            BossSpawnGroundResolver.remember(c_02, n4, n3);
            return;
        }
        if (BossSpawnGroundResolver.isInsideSolid(n4, n5, n2)) {
            n3 = BossSpawnGroundResolver.nearestSurfaceAbove(n4, n5, n2, n2 * 6);
            if (n3 != Integer.MIN_VALUE) {
                BossSpawnGroundResolver.place(c_02, n4, n3);
                BossSpawnGroundResolver.remember(c_02, n4, n3);
                return;
            }
            BossSpawnGroundResolver.place(c_02, n9, n8);
            BossSpawnGroundResolver.remember(c_02, n9, n8);
            return;
        }
        if (n5 >= ba.pN - Math.max(2, n2 / 2) || n5 < -n2 * 2) {
            BossSpawnGroundResolver.place(c_02, n9, n8);
            BossSpawnGroundResolver.remember(c_02, n9, n8);
            return;
        }
        BossSpawnGroundResolver.remember(c_02, n4, n5);
    }

    private static int clampX(int n2, int n3) {
        int n4 = Math.max(1, n3 / 2);
        int n5 = ba.pM - n4;
        if (n2 < n4) {
            return n4;
        }
        if (n2 > n5) {
            return n5;
        }
        return n2;
    }

    private static void remember(c_0 c_02, int n2, int n3) {
        lastX.put(c_02, new Integer(n2));
        lastY.put(c_02, new Integer(n3));
    }

    private static void place(c_0 c_02, int n2, int n3) {
        DH23Access.setX(c_02, n2);
        DH23Access.setY(c_02, n3);
        try {
            DH23Access.setAs(c_02, n3);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int firstCrossedFloor(int n2, int n3, int n4, int n5) {
        int n6 = Math.max(0, Math.min(n3, n4) - Math.max(2, n5 / 2));
        int n7 = Math.min(ba.pN - 1, Math.max(n3, n4) + Math.max(2, n5 / 2));
        int n8 = Math.max(1, n6 / n5 - 1);
        int n9 = Math.min(ba.pL - 1, n7 / n5 + 1);
        int n10 = Integer.MIN_VALUE;
        for (int i = n8; i <= n9; ++i) {
            int n11 = i * n5;
            if (n11 + n5 / 2 < n3) continue;
            if (n11 - n5 / 2 > n4) break;
            if (!BossSpawnGroundResolver.isStandingOnFloor(n2, n11, n5) || n10 != Integer.MIN_VALUE && n11 >= n10) continue;
            n10 = n11;
        }
        return n10;
    }

    private static int nearestSurfaceAbove(int n2, int n3, int n4, int n5) {
        int n6 = Math.max(n4, n3 - n5);
        int n7 = Math.min(ba.pL - 1, Math.max(1, n3 / n4 + 1));
        int n8 = Math.max(1, n6 / n4 - 1);
        int n9 = Integer.MIN_VALUE;
        int n10 = Integer.MAX_VALUE;
        for (int i = n7; i >= n8; --i) {
            int n11;
            int n12 = i * n4;
            if (n12 > n3 + n4 || !BossSpawnGroundResolver.isStandingOnFloor(n2, n12, n4) || (n11 = Math.abs(n12 - n3)) >= n10) continue;
            n10 = n11;
            n9 = n12;
        }
        return n9;
    }

    private static boolean isInsideSolid(int n2, int n3, int n4) {
        try {
            if (BossSpawnGroundResolver.isStandingOnFloor(n2, n3, n4)) {
                return false;
            }
            int n5 = n3 - Math.max(2, n4 / 3);
            return ba.c(n2, n5, 2) || ba.c(n2, n3, 2);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static boolean initialResolve(c_0 c_02, int n2) {
        try {
            int n3 = ba.pM;
            int n4 = ba.pN;
            if (n3 <= n2 * 2 || n4 <= n2 * 2) {
                return false;
            }
            int n5 = BossSpawnGroundResolver.clampX(DH23Access.x(c_02), n2);
            int n6 = DH23Access.ypos(c_02);
            try {
                c_0 c_03 = DH23Access.player();
                if (c_03 != null) {
                    n6 = DH23Access.ypos(c_03);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            int n7 = -1;
            int n8 = -1;
            int n9 = Integer.MAX_VALUE;
            int n10 = 8;
            for (int i = 0; i <= n10; ++i) {
                int n11 = i == 0 ? 1 : 2;
                for (int j = 0; j < n11; ++j) {
                    int n12 = i == 0 ? 0 : (j == 0 ? -i * n2 : i * n2);
                    int n13 = n5 + n12;
                    if (n13 < n2 || n13 > n3 - n2) continue;
                    for (int i2 = 1; i2 < ba.pL - 1; ++i2) {
                        int n14 = i2 * n2;
                        if (!BossSpawnGroundResolver.isStandingOnFloor(n13, n14, n2)) continue;
                        int n15 = Math.abs(n14 - n6) * 8 + Math.abs(n12);
                        if (n14 >= n4 - n2 * 2) {
                            n15 += 1000000;
                        }
                        if (n15 >= n9) continue;
                        n9 = n15;
                        n7 = n13;
                        n8 = n14;
                    }
                }
            }
            if (n8 < 0) {
                return false;
            }
            BossSpawnGroundResolver.place(c_02, n7, n8);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static boolean isStandingOnFloor(int n2, int n3, int n4) {
        try {
            if (n3 < 0 || n3 >= ba.pN) {
                return false;
            }
            int n5 = Math.max(2, n4 / 2);
            int n6 = n3 + n5;
            if (n6 >= ba.pN) {
                return false;
            }
            if (!ba.c(n2, n6, 2)) {
                return false;
            }
            int n7 = n3 - n5;
            if (n7 < 0) {
                return true;
            }
            if (ba.c(n2, n7, 2)) {
                return false;
            }
            int n8 = Math.max(2, n4 / 3);
            if (ba.c(n2 - n8, n7, 2)) {
                return false;
            }
            return !ba.c(n2 + n8, n7, 2);
        }
        catch (Throwable throwable) {
            return false;
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.am;
import a.ba;
import a.bv_0;
import a.c_0;
import patch.KKRBridge;
import patch.ServerGameClock;
import patch.TA;
import patch.TB;
import patch.WukongMountain;

public final class YardratRoamTravel {
    private static int pendingKind = 0;
    private static int pendingMap = -1;
    private static long pendingUntil = 0L;

    private YardratRoamTravel() {
    }

    private static int targetMap(int n2) {
        try {
            if (n2 == 3) {
                return TB.currentMap();
            }
            if (n2 == 4) {
                return WukongMountain.currentRoamMap();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return -1;
    }

    private static int safeX(int n2) {
        switch (n2) {
            case 0: {
                return 780;
            }
            case 1: {
                return 348;
            }
            case 2: {
                return 348;
            }
            case 3: {
                return 372;
            }
            case 4: {
                return 1044;
            }
            case 5: {
                return 420;
            }
            case 6: {
                return 228;
            }
            case 7: {
                return 708;
            }
            case 8: {
                return 276;
            }
            case 9: {
                return 276;
            }
            case 10: {
                return 228;
            }
            case 11: {
                return 348;
            }
            case 12: {
                return 660;
            }
            case 13: {
                return 1188;
            }
            case 14: {
                return 708;
            }
            case 15: {
                return 228;
            }
            case 16: {
                return 564;
            }
            case 17: {
                return 588;
            }
            case 18: {
                return 1044;
            }
            case 19: {
                return 876;
            }
            case 20: {
                return 300;
            }
        }
        return 120;
    }

    private static int safeY(int n2) {
        switch (n2) {
            case 0: {
                return 432;
            }
            case 1: {
                return 384;
            }
            case 2: {
                return 408;
            }
            case 3: {
                return 408;
            }
            case 4: {
                return 360;
            }
            case 5: {
                return 288;
            }
            case 6: {
                return 336;
            }
            case 7: {
                return 432;
            }
            case 8: {
                return 384;
            }
            case 9: {
                return 288;
            }
            case 10: {
                return 288;
            }
            case 11: {
                return 384;
            }
            case 12: {
                return 288;
            }
            case 13: {
                return 384;
            }
            case 14: {
                return 408;
            }
            case 15: {
                return 408;
            }
            case 16: {
                return 312;
            }
            case 17: {
                return 432;
            }
            case 18: {
                return 288;
            }
            case 19: {
                return 360;
            }
            case 20: {
                return 360;
            }
        }
        return 360;
    }

    public static void go(int n2) {
        int n3 = YardratRoamTravel.targetMap(n2);
        if (n3 < 0 || n3 > 20) {
            KKRBridge.msg(n2 == 3 ? "Kh\u00f4ng t\u00ecm th\u1ea5y Tori-Bot." : "Kh\u00f4ng t\u00ecm th\u1ea5y \u0110\u01b0\u1eddng T\u0103ng.");
            return;
        }
        pendingKind = n2;
        pendingMap = n3;
        pendingUntil = ServerGameClock.nowMillis() + 10000L;
        if (!KKRBridge.teleport(n3, YardratRoamTravel.safeX(n3), YardratRoamTravel.safeY(n3))) {
            pendingKind = 0;
            pendingMap = -1;
            pendingUntil = 0L;
            KKRBridge.msg("Kh\u00f4ng th\u1ec3 d\u1ecbch chuy\u1ec3n l\u00fac n\u00e0y.");
        }
    }

    private static bv_0 findNpc(int n2) {
        try {
            O o = am.var_a_O_Y;
            if (o == null) {
                return null;
            }
            for (int i = 0; i < o.size(); ++i) {
                bv_0 bv_02;
                Object e2 = o.elementAt(i);
                if (!(e2 instanceof bv_0) || TA.npcId(bv_02 = (bv_0)e2) != n2) continue;
                return bv_02;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    public static void tick() {
        if (pendingKind == 0) {
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        if (l2 > pendingUntil) {
            pendingKind = 0;
            pendingMap = -1;
            pendingUntil = 0L;
            return;
        }
        if (ba.pU != pendingMap) {
            return;
        }
        int n2 = pendingKind == 3 ? 74 : 49;
        bv_0 bv_02 = YardratRoamTravel.findNpc(n2);
        if (bv_02 == null) {
            return;
        }
        try {
            c_0 c_02 = KKRBridge.playerChar();
            if (c_02 != null) {
                int n3 = TA.npcX(bv_02);
                int n4 = TA.npcY(bv_02);
                int n5 = n3 >= 72 ? n3 - 36 : n3 + 36;
                KKRBridge.setCharPos(c_02, n5, n4);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        pendingKind = 0;
        pendingMap = -1;
        pendingUntil = 0L;
    }
}


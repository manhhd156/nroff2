/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.am;
import a.bE;
import a.ba;
import patch.BuffHudChain;
import patch.DT;
import patch.DTNativeClock;
import patch.KKRBDKB;
import patch.NamekCycle;
import patch.PT;
import patch.PrivateZoneHud;
import patch.ServerGameClock;
import patch.WukongMountain;

public final class NativeTimerSync {
    private static bE dtHud;
    private static bE wukongHud;
    private static bE potageHud;
    private static bE namekHud;
    private static int dtMode;
    private static int namekMode;
    private static long lastTick;

    private NativeTimerSync() {
    }

    private static int seconds(long l2) {
        if (l2 <= 0L) {
            return 0;
        }
        long l3 = (l2 + 999L) / 1000L;
        if (l3 > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int)l3;
    }

    private static boolean attached(bE bE2) {
        try {
            return bE2 != null && am.var_a_O_aa != null && am.var_a_O_aa.contains(bE2);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void remove(bE bE2) {
        if (bE2 == null) {
            return;
        }
        try {
            O o = am.var_a_O_aa;
            if (o != null) {
                o.a(bE2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int shownSeconds(bE bE2) {
        if (bE2 == null) {
            return -999999;
        }
        try {
            return bE2.tj * 60 + bE2.ti;
        }
        catch (Throwable throwable) {
            return -999999;
        }
    }

    private static bE syncNamed(bE bE2, byte by2, String string, long l2, boolean bl2) {
        int n2 = NativeTimerSync.seconds(l2);
        if (n2 <= 0) {
            NativeTimerSync.remove(bE2);
            return null;
        }
        try {
            O o = am.var_a_O_aa;
            if (o == null) {
                return bE2;
            }
            if (!NativeTimerSync.attached(bE2)) {
                bE2 = new bE();
                bE2.a(by2, string, n2);
                o.b(bE2);
                return bE2;
            }
            int n3 = NativeTimerSync.shownSeconds(bE2);
            int n4 = n3 - n2;
            if (n4 < 0) {
                n4 = -n4;
            }
            if (bl2 || n4 > 2) {
                bE2.a(by2, string, n2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return bE2;
    }

    public static void syncDT() {
        try {
            int n2 = ba.pU;
            int n3 = DT.nativePhase();
            if (n3 == 0 || n2 < 53 || n2 > 62) {
                NativeTimerSync.remove(dtHud);
                dtHud = null;
                dtMode = -1;
                return;
            }
            long l2 = n3 == 2 ? DT.nativeHuntEndAt() : DT.nativeClearEndAt();
            long l3 = l2 - DTNativeClock.nowMillis();
            int n4 = n3 == 2 ? 2 : 1;
            String string = n4 == 2 ? "T\u00ecm ng\u1ecdc: " : "Doanh tr\u1ea1i: ";
            boolean bl2 = n4 != dtMode;
            dtHud = NativeTimerSync.syncNamed(dtHud, (byte)-101, string, l3, bl2);
            dtMode = n4;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void syncWukong() {
        try {
            int n2 = ba.pU;
            if (!WukongMountain.active() || n2 < 122 || n2 > 124) {
                NativeTimerSync.remove(wukongHud);
                wukongHud = null;
                return;
            }
            wukongHud = NativeTimerSync.syncNamed(wukongHud, (byte)-102, "Ng\u0169 H\u00e0nh S\u01a1n: ", WukongMountain.remaining(), false);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void syncPotage() {
        try {
            if (!PT.isActive() || ba.pU != 140) {
                NativeTimerSync.remove(potageHud);
                potageHud = null;
                return;
            }
            long l2 = PT.nativeRawDeadline();
            potageHud = NativeTimerSync.syncNamed(potageHud, (byte)-103, "Potage: ", l2 - ServerGameClock.nowMillis(), false);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean namekMap(int n2) {
        if (n2 == 7) {
            return true;
        }
        try {
            int[] nArray = NamekCycle.POOL;
            if (nArray != null) {
                for (int i = 0; i < nArray.length; ++i) {
                    if (nArray[i] != n2) continue;
                    return true;
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    public static void syncNamek() {
        try {
            long l2;
            int n2 = ba.pU;
            long l3 = ServerGameClock.nowMillis();
            int n3 = 0;
            long l4 = 0L;
            if (NamekCycle.phase == 0 && (l2 = NamekCycle.nativeNextCycleAt()) > l3) {
                n3 = 1;
                l4 = l2;
            }
            if (n3 == 0 && NamekCycle.phase == 2 && (l2 = NamekCycle.nativeTransformAt()) > l3) {
                n3 = 2;
                l4 = l2;
            }
            if (n3 == 0 && (l2 = NamekCycle.nativeCallReadyAt()) > l3) {
                n3 = 3;
                l4 = l2;
            }
            if (n3 == 0 || !NativeTimerSync.namekMap(n2)) {
                NativeTimerSync.remove(namekHud);
                namekHud = null;
                namekMode = -1;
                return;
            }
            String string = n3 == 1 ? "Ng\u1ecdc r\u1ed3ng Namek: " : (n3 == 2 ? "H\u00f3a ng\u1ecdc Namek: " : "G\u1ecdi Porunga: ");
            boolean bl2 = n3 != namekMode;
            namekHud = NativeTimerSync.syncNamed(namekHud, (byte)-104, string, l4 - ServerGameClock.nowMillis(), bl2);
            namekMode = n3;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void syncBDKB() {
        try {
            int n2 = ba.pU;
            if (!KKRBDKB.isActive() || n2 < 135 || n2 > 138) {
                return;
            }
            bE bE2 = bE.b(1);
            if (bE2 == null) {
                return;
            }
            int n3 = NativeTimerSync.seconds(KKRBDKB.remainingMillis());
            int n4 = NativeTimerSync.shownSeconds(bE2);
            int n5 = n4 - n3;
            if (n5 < 0) {
                n5 = -n5;
            }
            if (n3 > 0 && n5 > 2) {
                bE2.a((byte)1, "Hang kho b\u00e1u: ", n3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void tick() {
        long l2 = ServerGameClock.nowMillis();
        if (l2 - lastTick < 250L) {
            return;
        }
        lastTick = l2;
        NativeTimerSync.syncBDKB();
        NativeTimerSync.syncDT();
        NativeTimerSync.syncWukong();
        NativeTimerSync.syncPotage();
        NativeTimerSync.syncNamek();
        BuffHudChain.syncHud();
        PrivateZoneHud.tick();
    }

    static {
        dtMode = -1;
        namekMode = -1;
    }
}


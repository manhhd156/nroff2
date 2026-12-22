/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.W;
import a.a.H;
import a.a.a.c_0;
import a.a.e_0;
import a.a.r_0;
import a.a.w_0;
import a.a.x;
import a.aK;
import a.al;
import a.am;
import a.bH;
import a.ba;
import a.bv_0;
import a.c_0;
import a.d_0;
import patch.BeastExitGuard;
import patch.BeastSecretBase;
import patch.BillCerealExitNpc;
import patch.BillDiscipleChallengeMenu;
import patch.PlayerScope;
import patch.WhisLadder;
import patch.WhisReturnNpc;

public final class WhisMenuAdapter {
    private static final int NPC_WHIS = 56;
    private static final int MAP_BILL = 154;
    private static final int MANUAL = 1229;
    private static final int REQUIRED = 9999;
    private static final long GOLD = 10000000L;
    private static final int GEMS = 999;
    private static boolean pending;
    private static int pendingRace;
    private static String pendingPlayer;
    private static int whisUiDelay;

    private WhisMenuAdapter() {
    }

    public static c_0.a decorate(c_0.a a2, int n2, int n3) {
        a2 = (c_0.a)BillCerealExitNpc.decorate(a2, n2, n3);
        Object object = BeastExitGuard.decorate(a2, n2, n3);
        if (object != null) {
            return (c_0.a)object;
        }
        a2 = (c_0.a)BeastSecretBase.extend(a2, n2, n3);
        Object object2 = WhisReturnNpc.decorate(a2, n2, n3);
        if (object2 != null) {
            return (c_0.a)object2;
        }
        if (n2 == 56 && n3 == 154) {
            WhisMenuAdapter.resetLearnUiSession();
        }
        c_0.a a3 = BillDiscipleChallengeMenu.extend(a2, n2, n3);
        if (n2 == 56 && n3 == 154 && a3 != null && a3.aH != null && a3.aH.length >= 4 && a3.df != null && a3.df.length >= 4 && a3.dg != null && a3.dg.length >= 4) {
            a3.aH[3] = WhisLadder.label();
            a3.df[3] = 5;
            a3.dg[3] = 0;
        }
        return a3;
    }

    private static H player() {
        r_0 r_02 = r_0.a();
        return r_02 == null ? null : r_02.var_a_a_H_b;
    }

    private static int countManual(H h) {
        if (h == null || h.e == null) {
            return 0;
        }
        long l2 = 0L;
        for (int i = 0; i < h.e.length; ++i) {
            w_0 w_02 = h.e[i];
            if (w_02 == null || w_02.cG != 1229 || w_02.xh <= 0 || w_02.av()) continue;
            l2 += (long)w_02.xh;
        }
        return l2 >= Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
    }

    private static String skillName(int n2) {
        if (n2 == 0) {
            return "Super Kamejoko";
        }
        if (n2 == 1) {
            return "Ma Phong Ba";
        }
        return "Ca\u0111\u00edc li\u00ean ho\u00e0n ch\u01b0\u1edfng";
    }

    private static W skillTemplate(int n2) {
        if (n2 < 0 || n2 > 2 || am.var_a_bH_arr_a == null || n2 >= am.var_a_bH_arr_a.length) {
            return null;
        }
        bH bH2 = am.var_a_bH_arr_a[n2];
        if (bH2 == null || bH2.a == null) {
            return null;
        }
        for (int i = 0; i < bH2.a.length; ++i) {
            W w = bH2.a[i];
            if (w == null || w.gD != 9 || w.b == null || w.b.length == 0 || w.b[0] == null) continue;
            return w;
        }
        return null;
    }

    private static boolean learned(H h, W w) {
        if (h != null && w != null && h.cP != null && w.gD == 9 && w.b != null && w.b.length != 0 && w.b[0] != null) {
            short s = w.b[0].Q;
            for (int i = 0; i < h.cP.length; ++i) {
                int n2 = h.cP[i];
                if (n2 < 0 || n2 != s) {
                    continue;
                }
                return true;
            }
        }
        return false;
    }

    private static int emptySkillSlot(H h) {
        if (h == null || h.cP == null || h.cQ == null || h.cR == null) {
            return -1;
        }
        for (int i = 0; i < h.cP.length; ++i) {
            if (h.cP[i] >= 0) continue;
            return i;
        }
        return -1;
    }

    private static void show() {
        H h = WhisMenuAdapter.player();
        if (h == null) {
            e_0.B("Kh\u00f4ng t\u00ecm th\u1ea5y nh\u00e2n v\u1eadt.");
            return;
        }
        byte by2 = h.aX;
        if (by2 < 0 || by2 > 2) {
            e_0.B("H\u00e0nh tinh nh\u00e2n v\u1eadt kh\u00f4ng h\u1ee3p l\u1ec7.");
            return;
        }
        bv_0 bv_02 = am.a((short)56);
        if (bv_02 == null) {
            e_0.B("Kh\u00f4ng t\u00ecm th\u1ea5y Whis.");
            return;
        }
        int n2 = WhisMenuAdapter.countManual(h);
        W w = WhisMenuAdapter.skillTemplate(by2);
        if (w == null) {
            e_0.B("Kh\u00f4ng t\u00ecm th\u1ea5y d\u1eef li\u1ec7u tuy\u1ec7t k\u1ef9 native.");
            return;
        }
        if (WhisMenuAdapter.learned(h, w)) {
            e_0.B("Con \u0111\u00e3 h\u1ecdc tuy\u1ec7t k\u0129 r\u1ed3i");
            return;
        }
        String string = "Ta s\u1ebd d\u1ea1y ng\u01b0\u01a1i " + WhisMenuAdapter.skillName(by2) + ".\n" + (n2 >= 9999 ? "|2|" : "|7|") + "B\u00ed k\u00edp tuy\u1ec7t k\u1ef9: " + n2 + "/9.999\nV\u00e0ng: 10.000.000\nNg\u1ecdc: 999";
        pending = true;
        pendingRace = by2;
        pendingPlayer = PlayerScope.id();
        try {
            am.a(new String[]{"\u0110\u1ed3ng \u00fd", "T\u1eeb ch\u1ed1i"}, bv_02);
            d_0.a_d_0_a(string, 100000, bv_02);
        }
        catch (Throwable throwable) {
            pending = false;
            e_0.B("Kh\u00f4ng th\u1ec3 m\u1edf b\u1ea3ng H\u1ecdc tuy\u1ec7t k\u1ef9: " + throwable.getClass().getName());
        }
    }

    private static void learn() {
        H h = WhisMenuAdapter.player();
        if (h == null || h.aX != pendingRace || pendingPlayer == null || !pendingPlayer.equals(PlayerScope.id())) {
            e_0.B("Nh\u00e2n v\u1eadt \u0111\u00e3 thay \u0111\u1ed5i. M\u1edf l\u1ea1i menu Whis.");
            return;
        }
        W w = WhisMenuAdapter.skillTemplate(h.aX);
        if (w == null || w.b == null || w.b.length == 0 || w.b[0] == null) {
            e_0.B("D\u1eef li\u1ec7u tuy\u1ec7t k\u1ef9 ch\u01b0a s\u1eb5n s\u00e0ng.");
            return;
        }
        if (WhisMenuAdapter.learned(h, w)) {
            e_0.B("Con \u0111\u00e3 h\u1ecdc tuy\u1ec7t k\u0129 r\u1ed3i");
            return;
        }
        if (WhisMenuAdapter.countManual(h) < 9999 || h.bS < 10000000L || h.xv < 999) {
            e_0.B("Kh\u00f4ng \u0111\u1ee7 9.999 B\u00ed k\u00edp, 10 tri\u1ec7u v\u00e0ng v\u00e0 999 ng\u1ecdc.");
            return;
        }
        int n2 = WhisMenuAdapter.emptySkillSlot(h);
        if (n2 < 0) {
            e_0.B("Kh\u00f4ng c\u00f2n \u00f4 k\u1ef9 n\u0103ng tr\u1ed1ng.");
            return;
        }
        aK aK2 = w.b[0];
        if (al.a(aK2.Q) == null) {
            e_0.B("M\u00e3 k\u1ef9 n\u0103ng native ch\u01b0a t\u1ea3i. Kh\u00f4ng tr\u1eeb nguy\u00ean li\u1ec7u.");
            return;
        }
        int[] nArray = new int[h.e.length];
        for (int i = 0; i < h.e.length; ++i) {
            nArray[i] = h.e[i] == null ? 0 : h.e[i].xh;
        }
        long l2 = h.bS;
        int n3 = h.xv;
        int n4 = h.cP[n2];
        int n5 = h.cQ[n2];
        int n6 = h.cR[n2];
        int n7 = h.yi;
        boolean bl2 = false;
        c_0 c_02 = c_0.a_c_0_a();
        try {
            w_0 w_02;
            int n8;
            h.cP[n2] = aK2.Q;
            h.cQ[n2] = aK2.og;
            h.cR[n2] = 0;
            if (h.yi < 0) {
                h.yi = aK2.Q;
            }
            int n9 = 9999;
            for (n8 = 0; n8 < h.e.length && n9 > 0; ++n8) {
                w_02 = h.e[n8];
                if (w_02 == null || w_02.cG != 1229 || w_02.xh <= 0) continue;
                int n10 = w_02.xh < n9 ? w_02.xh : n9;
                w_02.xh -= n10;
                n9 -= n10;
            }
            if (n9 != 0) {
                throw new IllegalStateException("manual count changed");
            }
            h.bS -= 10000000L;
            h.xv -= 999;
            if (c_02 != null && c_02.var_a_O_a != null && c_02.a(w) == null) {
                c_02.var_a_O_a.addElement(aK2);
                bl2 = true;
            }
            x.b(h, true);
            r_0.a().fL();
            for (n8 = 0; n8 < h.e.length; ++n8) {
                w_02 = h.e[n8];
                if (w_02 == null || w_02.cG != 1229 || w_02.xh > 0) continue;
                w_02.clear();
            }
            x.b(h, true);
            r_0.a().fL();
            e_0.B("\u0110\u00e3 h\u1ecdc " + WhisMenuAdapter.skillName(h.aX) + "!");
        }
        catch (Throwable throwable) {
            h.cP[n2] = n4;
            h.cQ[n2] = n5;
            h.cR[n2] = n6;
            h.yi = n7;
            h.bS = l2;
            h.xv = n3;
            for (int i = 0; i < h.e.length; ++i) {
                if (h.e[i] == null) continue;
                h.e[i].xh = nArray[i];
            }
            if (bl2 && c_02 != null && c_02.var_a_O_a != null) {
                c_02.var_a_O_a.removeElement(aK2);
            }
            e_0.B("H\u1ecdc tuy\u1ec7t k\u1ef9 th\u1ea5t b\u1ea1i, kh\u00f4ng tr\u1eeb nguy\u00ean li\u1ec7u.");
        }
    }

    public static synchronized boolean handleLearnPacket(byte[] byArray) {
        if (byArray == null || byArray.length < 3) {
            return false;
        }
        int n2 = (byArray[0] & 0xFF) << 8 | byArray[1] & 0xFF;
        if (n2 != 56 || ba.pU != 154) {
            pending = false;
            return false;
        }
        int n3 = byArray[2] & 0xFF;
        if (pending) {
            pending = false;
            if (n3 == 0) {
                WhisMenuAdapter.learn();
            }
            return true;
        }
        if (n3 == 1) {
            WhisMenuAdapter.requestLearnOpen();
            return true;
        }
        return false;
    }

    static {
        pendingRace = -1;
    }

    private static void resetLearnUiSession() {
        pending = false;
        whisUiDelay = 0;
    }

    private static void requestLearnOpen() {
        whisUiDelay = 2;
    }

    public static synchronized void processLearnUiOpen() {
        if (whisUiDelay > 0 && --whisUiDelay == 0) {
            WhisMenuAdapter.show();
        }
    }

    public static boolean hasLearnedSkill9(H h) {
        if (h != null) {
            return WhisMenuAdapter.learned(h, WhisMenuAdapter.skillTemplate(h.aX));
        }
        return false;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.W;
import a.a.aa;
import a.a.e_0;
import a.a.r_0;
import a.a.w_0;
import a.a.x;
import a.a.x_0;
import a.am;
import a.ba;
import a.bv_0;
import a.c_0;
import a.d_0;
import a.m;
import patch.BGAccess;
import patch.CH;
import patch.DH23Access;
import patch.DT;

public final class LegendQuest {
    private static final int TASK = 29;
    private static final int BARDock = 70;
    private static final int BERRY = 71;
    private static final int RING = 992;
    private static final int FOOD = 993;
    private static final int TOBI = 81;
    private static final int CABIRA = 80;

    private LegendQuest() {
    }

    private static H player() {
        try {
            r_0 r_02 = r_0.a();
            return r_02 == null ? null : r_02.var_a_a_H_b;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public static String[] main() {
        return new String[]{"29", "Truy\u1ec1n thuy\u1ebft v\u1ec1 Si\u00eau Xayda Huy\u1ec1n Tho\u1ea1i", "T\u00ecm nh\u1eabn th\u1eddi kh\u00f4ng t\u1eeb Super Black Goku\nS\u1eed d\u1ee5ng nh\u1eabn th\u1eddi kh\u00f4ng\nT\u00ecm ng\u01b0\u1eddi Xayda \u0111ang b\u1ecb th\u01b0\u01a1ng\nH\u1ea1 5.000 Tobi v\u00e0 Cabira\nN\u00f3i chuy\u1ec7n v\u1edbi Bardock\nT\u00ecm ki\u1ebfm Berry \u0111i l\u1ea1c\nMang Berry v\u1ec1 hang cho Bardock\nT\u00ecm 99 th\u1ee9c \u0103n cho Bardock t\u1ea1i b\u00eca r\u1eebng\nH\u1ea1 10.000 Tobi v\u00e0 Cabira t\u1ea1i b\u00eca r\u1eebng\nN\u00f3i chuy\u1ec7n v\u1edbi Bardock\n- Th\u01b0\u1edfng 10.000.000 s\u1ee9c m\u1ea1nh\n- Th\u01b0\u1edfng 10.000.000 ti\u1ec1m n\u0103ng"};
    }

    public static String[][] steps() {
        return new String[][]{{"29", "T\u00ecm nh\u1eabn th\u1eddi kh\u00f4ng t\u1eeb Super Black Goku", "1", "H\u00e3y h\u1ea1 Super Black Goku v\u00e0 nh\u1eb7t Nh\u1eabn th\u1eddi kh\u00f4ng sai l\u1ec7ch", "-1", "-1", "125"}, {"29", "S\u1eed d\u1ee5ng nh\u1eabn th\u1eddi kh\u00f4ng", "1", "S\u1eed d\u1ee5ng Nh\u1eabn th\u1eddi kh\u00f4ng sai l\u1ec7ch \u0111\u1ec3 \u0111\u1ebfn H\u00e0nh tinh Th\u1ef1c V\u1eadt", "-1", "-1", "126"}, {"29", "T\u00ecm ng\u01b0\u1eddi Xayda \u0111ang b\u1ecb th\u01b0\u01a1ng", "1", "T\u00ecm Bardock t\u1ea1i Khu hang \u0111\u1ed9ng", "70", "160", "127"}, {"29", "H\u1ea1 5.000 Tobi v\u00e0 Cabira", "5000", "H\u1ea1 t\u1ed5ng c\u1ed9ng 5.000 Tobi v\u00e0 Cabira t\u1ea1i H\u00e0nh tinh Th\u1ef1c V\u1eadt", "-1", "-1", "128"}, {"29", "N\u00f3i chuy\u1ec7n v\u1edbi Bardock", "1", "Quay l\u1ea1i n\u00f3i chuy\u1ec7n v\u1edbi Bardock t\u1ea1i Khu hang \u0111\u1ed9ng", "70", "160", "129"}, {"29", "T\u00ecm ki\u1ebfm Berry \u0111i l\u1ea1c", "1", "T\u00ecm Berry t\u1ea1i R\u1eebng nguy\u00ean th\u1ee7y", "71", "162", "130"}, {"29", "Mang Berry v\u1ec1 hang cho Bardock", "1", "\u0110\u01b0a Berry tr\u1edf v\u1ec1 Khu hang \u0111\u1ed9ng", "70", "160", "131"}, {"29", "T\u00ecm 99 th\u1ee9c \u0103n cho Bardock t\u1ea1i b\u00eca r\u1eebng", "99", "H\u1ea1 Tobi v\u00e0 Cabira \u1edf B\u00eca r\u1eebng nguy\u00ean th\u1ee7y \u0111\u1ec3 t\u00ecm Gi\u1ecf th\u1ee9c \u0103n", "-1", "161", "132"}, {"29", "H\u1ea1 10.000 Tobi v\u00e0 Cabira t\u1ea1i b\u00eca r\u1eebng", "10000", "H\u1ea1 10.000 Tobi v\u00e0 Cabira t\u1ea1i B\u00eca r\u1eebng nguy\u00ean th\u1ee7y", "-1", "161", "133"}, {"29", "N\u00f3i chuy\u1ec7n v\u1edbi Bardock", "1", "Quay v\u1ec1 Khu hang \u0111\u1ed9ng v\u00e0 n\u00f3i chuy\u1ec7n v\u1edbi Bardock", "70", "160", "134"}};
    }

    private static void sync(H h, boolean bl2) {
        if (h == null) {
            return;
        }
        try {
            if (bl2) {
                x.b(h, true);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            W.N(h);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            r_0 r_02 = r_0.a();
            if (r_02 != null) {
                r_02.fL();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setStep(H h, int n2) {
        if (h == null) {
            return;
        }
        h.an = (short)n2;
        h.ao = 0;
        LegendQuest.sync(h, false);
        try {
            String[][] stringArray = LegendQuest.steps();
            if (n2 >= 0 && n2 < stringArray.length) {
                e_0.B("Nhi\u1ec7m v\u1ee5 ti\u1ebfp theo: " + stringArray[n2][1]);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean empty(w_0 w_02) {
        try {
            return w_02 == null || w_02.av();
        }
        catch (Throwable throwable) {
            return true;
        }
    }

    private static int countItem(H h, int n2) {
        if (h == null || h.e == null) {
            return 0;
        }
        long l2 = 0L;
        for (int i = 0; i < h.e.length; ++i) {
            w_0 w_02 = h.e[i];
            if (LegendQuest.empty(w_02) || w_02.cG != n2 || w_02.xh <= 0 || (l2 += (long)w_02.xh) <= Integer.MAX_VALUE) continue;
            return Integer.MAX_VALUE;
        }
        return (int)l2;
    }

    private static void consume(H h, int n2, int n3) {
        if (h == null || h.e == null || n3 <= 0) {
            return;
        }
        for (int i = 0; i < h.e.length && n3 > 0; ++i) {
            w_0 w_02 = h.e[i];
            if (LegendQuest.empty(w_02) || w_02.cG != n2 || w_02.xh <= 0) continue;
            int n4 = w_02.xh < n3 ? w_02.xh : n3;
            w_02.xh -= n4;
            n3 -= n4;
            if (w_02.xh > 0) continue;
            w_02.clear();
        }
    }

    private static void show(int n2, String string, String[] stringArray) {
        try {
            bv_0 bv_02 = am.a((short)n2);
            if (bv_02 == null) {
                return;
            }
            am.a(stringArray, bv_02);
            d_0.a(string, bv_02);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean onNpcOpen(int n2, int n3) {
        H h;
        H h2 = LegendQuest.player();
        if (h2 != null && h2.yk == 29 && h2.an == 7 && n2 == 70 && n3 == 160) {
            int n4 = LegendQuest.countItem(h2, 993);
            h2.ao = (short)n4;
            LegendQuest.sync(h2, false);
            if (n4 < 99) {
                String string = "Ta c\u1ea7n 99 Gi\u1ecf th\u1ee9c \u0103n t\u1ea1i B\u00eca r\u1eebng nguy\u00ean th\u1ee7y. Hi\u1ec7n c\u00f3 " + n4 + "/99.";
                LegendQuest.show(70, string, new String[]{"OK"});
                return true;
            }
            LegendQuest.show(70, "\u0110\u00e3 \u0111\u1ee7 99 Gi\u1ecf th\u1ee9c \u0103n. H\u00e3y giao ch\u00fang cho Bardock.", new String[]{"Giao Gi\u1ecf th\u1ee9c \u0103n", "\u0110\u00f3ng"});
            return true;
        }
        h2 = LegendQuest.player();
        if (h2 != null && h2.yk == 29) {
            if (n2 == 70 && n3 == 160) {
                if (h2.an == 4) {
                    LegendQuest.removeBerry();
                    LegendQuest.setStep(h2, 5);
                    LegendQuest.show(70, "C\u1ea3m \u01a1n c\u1eadu. Berry \u0111\u00e3 \u0111i l\u1ea1c trong khu r\u1eebng. H\u00e3y t\u00ecm con b\u00e9 gi\u00fap t\u00f4i.", new String[]{"OK"});
                    return true;
                }
                if (h2.an == 6) {
                    LegendQuest.addBerryAtHang();
                    LegendQuest.setStep(h2, 7);
                    LegendQuest.show(70, "T\u1ed1t l\u1eafm, Berry \u0111\u00e3 v\u1ec1 r\u1ed3i. C\u1ea3m \u01a1n c\u1eadu. Gi\u1edd ta c\u1ea7n 99 Gi\u1ecf th\u1ee9c \u0103n t\u1ea1i B\u00eca r\u1eebng nguy\u00ean th\u1ee7y.", new String[]{"OK"});
                    return true;
                }
            }
            if (n2 == 71 && n3 == 162 && h2.an == 5) {
                LegendQuest.setStep(h2, 6);
                LegendQuest.show(71, "\u0110\u01b0a em \u0111i du \u0111\u01b0a \u0111i, \u0111\u01b0a em \u0111i du \u0111\u01b0a \u0111i", new String[]{"\u0110i theo ta"});
                return true;
            }
        }
        if ((h = LegendQuest.player()) == null || h.yk != 29) {
            return false;
        }
        short s = h.an;
        if (n2 == 70 && n3 == 160) {
            if (s == 2) {
                LegendQuest.setStep(h, 3);
                LegendQuest.show(n2, "T\u00f4i t\u00ean l\u00e0 Bardock, ng\u01b0\u1eddi Xayda.\nH\u00e0nh tinh c\u1ee7a t\u00f4i v\u1eeba b\u1ecb Fide ph\u00e1 h\u1ee7y.\nKh\u00f4ng bi\u1ebft t\u1ea1i sao t\u00f4i tho\u00e1t ch\u1ebft... v\u00e0 xu\u1ea5t hi\u1ec7n t\u1ea1i n\u01a1i n\u00e0y n\u1eefa.\nT\u00f4i \u0111ang b\u1ecb th\u01b0\u01a1ng, c\u1eadu c\u00f3 th\u1ec3 gi\u00fap t\u00f4i h\u1ea1 \u0111\u00e1m l\u00ednh ngo\u00e0i kia kh\u00f4ng?", new String[]{"OK", "T\u1eeb ch\u1ed1i"});
                return true;
            }
            if (s == 3) {
                LegendQuest.show(n2, "H\u00e3y gi\u00fap t\u00f4i h\u1ea1 5.000 Tobi v\u00e0 Cabira ngo\u00e0i kia.", new String[]{"OK"});
                return true;
            }
            if (s == 4) {
                LegendQuest.show(n2, "C\u1ea3m \u01a1n c\u1eadu. Berry \u0111\u00e3 \u0111i l\u1ea1c trong khu r\u1eebng. H\u00e3y t\u00ecm con b\u00e9 gi\u00fap t\u00f4i.", new String[]{"OK"});
                return true;
            }
            if (s == 5) {
                LegendQuest.removeBerry();
                LegendQuest.show(n2, "Berry v\u1eabn ch\u01b0a tr\u1edf v\u1ec1. H\u00e3y t\u00ecm con b\u00e9 \u1edf R\u1eebng nguy\u00ean th\u1ee7y.", new String[]{"OK"});
                return true;
            }
            if (s == 7) {
                LegendQuest.show(n2, "Ta c\u1ea7n 99 Gi\u1ecf th\u1ee9c \u0103n. H\u00e3y t\u00ecm ch\u00fang t\u1ea1i B\u00eca r\u1eebng nguy\u00ean th\u1ee7y.", new String[]{"OK"});
                return true;
            }
            if (s == 8) {
                LegendQuest.show(n2, "H\u00e3y h\u1ea1 10.000 Tobi v\u00e0 Cabira t\u1ea1i B\u00eca r\u1eebng nguy\u00ean th\u1ee7y.", new String[]{"OK"});
                return true;
            }
            if (s == 9) {
                LegendQuest.finish(h);
                return true;
            }
        }
        if (n2 == 71 && n3 == 162 && s == 5) {
            LegendQuest.show(n2, "\u0110\u01b0a em \u0111i du \u0111\u01b0a \u0111i, \u0111\u01b0a em \u0111i du \u0111\u01b0a \u0111i", new String[]{"\u0110i theo ta", "T\u1eeb ch\u1ed1i"});
            return true;
        }
        if (n2 == 71 && n3 == 160 && s >= 6) {
            LegendQuest.show(n2, "Em v\u1ec1 t\u1edbi hang r\u1ed3i!", new String[]{"OK"});
            return true;
        }
        return false;
    }

    public static boolean onNpcSelect(int n2, int n3, int n4) {
        H h = LegendQuest.player();
        if (h != null && h.yk == 29 && h.an == 7 && n2 == 70 && n3 == 160) {
            if (n4 != 0) {
                return true;
            }
            int n5 = LegendQuest.countItem(h, 993);
            if (n5 < 99) {
                h.ao = (short)n5;
                LegendQuest.sync(h, false);
                e_0.B("B\u1ea1n ch\u01b0a c\u00f3 \u0111\u1ee7 99 Gi\u1ecf th\u1ee9c \u0103n.");
                return true;
            }
            LegendQuest.consume(h, 993, n5);
            LegendQuest.sync(h, true);
            LegendQuest.setStep(h, 8);
            e_0.B("\u0110\u00e3 giao to\u00e0n b\u1ed9 Gi\u1ecf th\u1ee9c \u0103n cho Bardock. H\u00e3y h\u1ea1 10.000 Tobi v\u00e0 Cabira t\u1ea1i B\u00eca r\u1eebng nguy\u00ean th\u1ee7y.");
            return true;
        }
        h = LegendQuest.player();
        if (h != null && h.yk == 29 && n2 == 71 && n3 == 162 && h.an == 6) {
            LegendQuest.removeBerry();
            e_0.B("Berry \u0111ang \u0111i c\u00f9ng b\u1ea1n. H\u00e3y \u0111\u01b0a c\u00f4 b\u00e9 v\u1ec1 Khu hang \u0111\u1ed9ng g\u1eb7p Bardock.");
            return true;
        }
        H h2 = LegendQuest.player();
        if (h2 == null || h2.yk != 29) {
            return false;
        }
        short s = h2.an;
        if (n2 == 70 && n3 == 160) {
            if (s == 2) {
                if (n4 == 0) {
                    LegendQuest.setStep(h2, 3);
                }
                return true;
            }
            if (s == 3 || s == 5 || s == 7 || s == 8) {
                return true;
            }
            if (s == 4) {
                if (n4 == 0) {
                    LegendQuest.removeBerry();
                    LegendQuest.setStep(h2, 5);
                }
                return true;
            }
            if (s == 9) {
                if (n4 == 0) {
                    LegendQuest.finish(h2);
                }
                return true;
            }
        }
        if (n2 == 71 && n3 == 162 && s == 5) {
            if (n4 == 0) {
                LegendQuest.setStep(h2, 6);
                try {
                    e_0.B("Berry \u0111ang \u0111i c\u00f9ng b\u1ea1n. H\u00e3y \u0111\u01b0a c\u00f4 b\u00e9 v\u1ec1 Khu hang \u0111\u1ed9ng.");
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            return true;
        }
        return n2 == 71 && n3 == 160 && s >= 6;
    }

    public static void onItemPicked(int n2, int n3) {
        H h = LegendQuest.player();
        if (h != null && h.yk == 29 && h.an == 7 && n2 == 993) {
            int n4 = LegendQuest.countItem(h, 993);
            if (n3 < 1) {
                n3 = 1;
            }
            if ((n4 += n3) < 0) {
                n4 = 0;
            }
            if (n4 > Short.MAX_VALUE) {
                n4 = Short.MAX_VALUE;
            }
            h.ao = (short)n4;
            LegendQuest.sync(h, false);
            return;
        }
        h = LegendQuest.player();
        if (h == null || h.yk != 29) {
            return;
        }
        if (n3 < 1) {
            n3 = 1;
        }
        if (h.an == 0 && n2 == 992) {
            LegendQuest.setStep(h, 1);
            return;
        }
        if (h.an == 7 && n2 == 993) {
            int n5 = h.ao;
            if (n5 < 0) {
                n5 = 0;
            }
            if ((n5 += n3) >= 99) {
                h.ao = (short)99;
                LegendQuest.consume(h, 993, 99);
                LegendQuest.sync(h, true);
                LegendQuest.setStep(h, 8);
            } else {
                h.ao = (short)n5;
                LegendQuest.sync(h, false);
            }
        }
    }

    public static void onTimeRingUsed() {
        H h = LegendQuest.player();
        if (h == null || h.yk != 29 || h.an > 1) {
            return;
        }
        if (LegendQuest.countItem(h, 992) <= 0) {
            return;
        }
        LegendQuest.sync(h, true);
        LegendQuest.setStep(h, 2);
    }

    public static void onMobDefeated(m m2) {
        H h = LegendQuest.player();
        if (h == null || h.yk != 29 || m2 == null) {
            return;
        }
        int n2 = m2.cG;
        if (n2 != 81 && n2 != 80) {
            return;
        }
        int n3 = ba.pU;
        short s = h.an;
        if (s == 3 && n3 >= 160 && n3 <= 163) {
            int n4 = h.ao;
            if (n4 < 0) {
                n4 = 0;
            }
            if (++n4 >= 5000) {
                h.ao = (short)5000;
                LegendQuest.sync(h, false);
                LegendQuest.setStep(h, 4);
            } else {
                h.ao = (short)n4;
                LegendQuest.sync(h, false);
            }
            return;
        }
        if (s == 7 && n3 == 161) {
            try {
                int n5 = BGAccess.drop5(m2, 993, 1, -1, 0);
                if (n5 >= 0) {
                    DT.autoAttract(n5);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            return;
        }
        if (s == 8 && n3 == 161) {
            int n6 = h.ao;
            if (n6 < 0) {
                n6 = 0;
            }
            if (++n6 >= 10000) {
                h.ao = (short)10000;
                LegendQuest.sync(h, false);
                LegendQuest.setStep(h, 9);
            } else {
                h.ao = (short)n6;
                LegendQuest.sync(h, false);
            }
        }
    }

    public static boolean allowTimeRingFromBoss(c_0 c_02) {
        try {
            block4: {
                if (c_02 == null) break block4;
                if (DH23Access.z(c_02) != -30102) break;
                H h = LegendQuest.player();
                if (h == null) break;
                if (LegendQuest.countItem(h, 992) <= 0) {
                    return true;
                }
                break;
            }
        }
        finally {
            return false;
        }
    }

    private static void finish(H h) {
        if (h == null) {
            return;
        }
        h.bT += 10000000L;
        h.bU += 10000000L;
        try {
            c_0 c_02 = c_0.a_c_0_a();
            if (c_02 != null) {
                c_02.var_long_a = h.bT;
                c_02.var_long_i = h.bU;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        h.yk = 30;
        h.an = 0;
        h.ao = 0;
        LegendQuest.sync(h, false);
        try {
            e_0.B("Ho\u00e0n th\u00e0nh Truy\u1ec1n thuy\u1ebft v\u1ec1 Si\u00eau Xayda Huy\u1ec1n Tho\u1ea1i. Nh\u1eadn 10.000.000 s\u1ee9c m\u1ea1nh v\u00e0 10.000.000 ti\u1ec1m n\u0103ng.");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void onMapEntered(int n2) {
        H h = LegendQuest.player();
        if (n2 == 160) {
            if (h == null || h.yk <= 29 && (h.yk < 29 || h.an < 7)) {
                LegendQuest.removeBerry();
            }
        } else if (n2 == 162 && (h == null || h.yk != 29 || h.an != 5)) {
            LegendQuest.removeBerry();
        }
    }

    private static void removeBerry() {
        if (am.var_a_O_Y != null) {
            for (int i = am.var_a_O_Y.size() - 1; i >= 0; --i) {
                Object e2 = am.var_a_O_Y.elementAt(i);
                if (!(e2 instanceof bv_0) || ((bv_0)e2).var_a_o_0_a == null || ((bv_0)e2).var_a_o_0_a.cU != 71) continue;
                am.var_a_O_Y.o(i);
            }
        }
    }

    private static void addBerryAtHang() {
        LegendQuest.removeBerry();
        if (am.var_a_O_Y != null) {
            am.var_a_O_Y.b(new bv_0(0, 0, 1239, 435, 71, 9076));
        }
    }

    public static void syncFoodProgress() {
        H h = LegendQuest.player();
        if (h != null) {
            if (h.yk == 29) {
                short s = h.an;
                if (s == 3) {
                    if (h.ao >= 5000) {
                        LegendQuest.setStep(h, 4);
                        return;
                    }
                } else if (s == 8) {
                    if (h.ao >= 10000) {
                        LegendQuest.setStep(h, 9);
                        return;
                    }
                } else if (s == 7) {
                    int n2 = LegendQuest.countItem(h, 993);
                    if (n2 < 0) {
                        n2 = 0;
                    }
                    if (n2 > Short.MAX_VALUE) {
                        n2 = Short.MAX_VALUE;
                    }
                    if (h.ao != n2) {
                        h.ao = (short)n2;
                        LegendQuest.sync(h, false);
                        return;
                    }
                }
            } else if (h.yk == 30) {
                short s = h.an;
                if (s == 4) {
                    if (h.ao >= 20000) {
                        h.an = (short)5;
                        h.ao = 0;
                        LegendQuest.sync(h, false);
                        return;
                    }
                } else if (s == 7 && h.ao >= 100) {
                    h.an = (short)8;
                    h.ao = 0;
                    LegendQuest.sync(h, false);
                    return;
                }
            }
        }
    }

    public static boolean resetForTest() {
        x_0.Q(29);
        H h = LegendQuest.player();
        if (h == null) {
            return false;
        }
        LegendQuest.consume(h, 992, Integer.MAX_VALUE);
        LegendQuest.consume(h, 993, Integer.MAX_VALUE);
        LegendQuest.consume(h, 1016, Integer.MAX_VALUE);
        for (int i = 0; i < h.cS.length; ++i) {
            if (h.cS[i] != 1016) continue;
            h.cS[i] = -1;
            h.cT[i] = 0;
            h.p[i] = 0L;
            h.cU[i] = 0;
        }
        x.u(h);
        LegendQuest.removeBerry();
        CH.forceStage(0);
        LegendQuest.sync(h, false);
        aa.d(5, 200, 336);
        e_0.B("\u0110\u00e3 t\u00e1i kh\u1edfi \u0111\u1ed9ng nhi\u1ec7m v\u1ee5 29-30. H\u00e3y b\u1eaft \u0111\u1ea7u l\u1ea1i t\u1eeb Nh\u1eabn th\u1eddi kh\u00f4ng.");
        return true;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.H;
import a.a.W;
import a.a.Z;
import a.a.a.ab;
import a.a.a.d_0;
import a.a.a.y_0;
import a.a.aa;
import a.a.b_0;
import a.a.e_0;
import a.a.g_0;
import a.a.h_0;
import a.a.r_0;
import a.a.w_0;
import a.a.x;
import a.ba;
import a.c_0;
import a.m;
import patch.ChilledQuestProxy;
import patch.KarinStoryQuest;
import patch.LegendQuest;
import patch.ServerGameClock;

/*
 * Renamed from a.a.X
 */
public final class x_0 {
    private static boolean ha;
    private static long cA;

    private x_0() {
    }

    public static void fi() {
        ha = false;
        cA = 0L;
        b_0.fi();
        a.a.d_0.fi();
    }

    public static void gF() {
        KarinStoryQuest.migrateIfNeeded();
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        x_0.gL();
        W.C(h);
        x_0.gJ();
        if (h.yk == 0 && h.an == 0 && !ha) {
            ha = true;
            Z.D("Ch\u00e0o M\u1eebng " + h.r + " \u0110\u1ebfn V\u1edbi: Ng\u1ecdc R\u1ed3ng\n" + "Nhi\u1ec7m v\u1ee5 \u0111\u1ea7u ti\u00ean c\u1ee7a b\u1ea1n l\u00e0 di chuy\u1ec3n\n" + "B\u1ea1n h\u00e3y di chuy\u1ec3n nh\u00e2n v\u1eadt theo m\u0169i t\u00ean ch\u1ec9 h\u01b0\u1edbng");
        }
    }

    public static boolean P(int n2) {
        H h = r_0.a().var_a_a_H_b;
        if (h == null || h.yk >= 31) {
            return false;
        }
        int n3 = x_0.p(h);
        if (!x_0.boolean_n(h, n2) && n2 != n3) {
            return false;
        }
        int n4 = h.yk;
        short s = h.an;
        if (!x_0.l(h, 1)) {
            return false;
        }
        String string = a.a.a.aa.a(n4, s);
        if (string != null && string.length() > 0) {
            Z.c(n2, x_0.a(h, string));
        }
        return true;
    }

    public static void gG() {
        H h = r_0.a().var_a_a_H_b;
        if (x_0.c(h, 0, 3)) {
            x_0.l(h, 1);
        }
    }

    public static void gH() {
        H h = r_0.a().var_a_a_H_b;
        if (x_0.c(h, 0, 4)) {
            x_0.l(h, 1);
        }
    }

    public static void gI() {
        H h = r_0.a().var_a_a_H_b;
        if (x_0.c(h, 3, 0)) {
            x_0.l(h, 1);
        }
        if (x_0.c(h, 27, 0) && h.xz >= 10000) {
            x_0.l(h, 1);
        }
    }

    public static void gJ() {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        boolean bl2 = true;
        while (bl2) {
            bl2 = false;
            if (h.yk == 27 && h.an == 0 && h.xz >= 10000) {
                x_0.l(h, 1);
                bl2 = true;
                continue;
            }
            long l2 = x_0.a(h.yk, (int)h.an);
            if (l2 < 0L || h.bT < l2) continue;
            x_0.l(h, 1);
            bl2 = true;
        }
    }

    public static boolean aG() {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return false;
        }
        if (h.yk >= 31) {
            e_0.B("\u0110\u00e3 ho\u00e0n th\u00e0nh to\u00e0n b\u1ed9 nhi\u1ec7m v\u1ee5 ch\u00ednh");
            return true;
        }
        int n2 = h.yk;
        int n3 = 0;
        while (h.yk == n2 && n3++ < 256) {
            int n4;
            String[][] stringArray = y_0.a(h.yk);
            if (h.an < 0 || h.an >= stringArray.length) break;
            int n5 = d_0.b(stringArray[h.an][2], 1);
            if (n5 < 1) {
                n5 = 1;
            }
            if ((n4 = n5 - h.ao) < 1) {
                n4 = 1;
            }
            if (!x_0.l(h, n4)) break;
        }
        if (h.yk == n2) {
            e_0.B("Kh\u00f4ng th\u1ec3 skip nhi\u1ec7m v\u1ee5 hi\u1ec7n t\u1ea1i");
            return false;
        }
        e_0.B("\u0110\u00e3 skip nhi\u1ec7m v\u1ee5 " + (n2 + 1));
        return true;
    }

    public static boolean Q(int n2) {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return false;
        }
        if (n2 < 0 || n2 > 31 || y_0.f(n2) == null || y_0.a(n2).length == 0) {
            e_0.B("Nhi\u1ec7m v\u1ee5 kh\u00f4ng h\u1ee3p l\u1ec7");
            return true;
        }
        h.yk = n2;
        h.an = 0;
        h.ao = 0;
        x_0.O(h);
        a.a.d_0.fn();
        x_0.d(h, h.vP);
        x_0.e(h, h.vP);
        r_0.a().fL();
        String[] stringArray = y_0.f(n2);
        e_0.B("\u0110\u00e3 ch\u1ecdn NV " + n2 + ": " + x_0.a(h, stringArray[1]));
        System.out.println(">>>> OFFLINE CHEAT: selected task " + n2 + ":0");
        return true;
    }

    public static boolean aH() {
        int n2;
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return false;
        }
        if (h.yk >= 31) {
            e_0.B("\u0110\u00e3 ho\u00e0n th\u00e0nh to\u00e0n b\u1ed9 nhi\u1ec7m v\u1ee5 ch\u00ednh");
            return true;
        }
        String[][] stringArray = y_0.a(h.yk);
        if (h.an < 0 || h.an >= stringArray.length) {
            e_0.B("B\u01b0\u1edbc nhi\u1ec7m v\u1ee5 hi\u1ec7n t\u1ea1i kh\u00f4ng h\u1ee3p l\u1ec7");
            return true;
        }
        int n3 = h.yk;
        short s = h.an;
        int n4 = d_0.b(stringArray[s][2], 1);
        if (n4 < 1) {
            n4 = 1;
        }
        if ((n2 = n4 - h.ao) < 1) {
            n2 = 1;
        }
        if (!x_0.l(h, n2)) {
            e_0.B("Kh\u00f4ng th\u1ec3 skip b\u01b0\u1edbc nhi\u1ec7m v\u1ee5 hi\u1ec7n t\u1ea1i");
            return true;
        }
        r_0.a().fL();
        e_0.B("\u0110\u00e3 skip b\u01b0\u1edbc " + n3 + ":" + s);
        System.out.println(">>>> OFFLINE CHEAT: skipped step " + n3 + ":" + s);
        return true;
    }

    public static void ak(int n2) {
        KarinStoryQuest.onMapEntered(n2);
        ChilledQuestProxy.onMapEntered(n2);
        LegendQuest.onMapEntered(n2);
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        if (h.yk == 0 && h.an == 1 && n2 == 21 + h.aX && x_0.l(h, 1)) {
            Z.D(x_0.a(h, "\u00d4ng %2 \u0111ang \u0111\u1ee9ng \u0111\u1ee3i k\u00eca\nH\u00e3y nh\u1ea5n 2 l\u1ea7n v\u00e0o \u0111\u1ec3 n\u00f3i chuy\u1ec7n"));
        }
        if (x_0.boolean_m(h, n2)) {
            x_0.l(h, 1);
        }
        x_0.d(h, n2);
        a.a.d_0.ak(n2);
        x_0.e(h, n2);
        x_0.gJ();
    }

    public static void y(int n2, int n3) {
        LegendQuest.onItemPicked(n2, n3);
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        if (x_0.c(h, 2, 0) && n2 == 73 || x_0.c(h, 3, 1) && n2 == 78 || x_0.c(h, 8, 1) && n2 == 20 || x_0.c(h, 27, 1) && n2 == 380) {
            x_0.l(h, n3 < 1 ? 1 : n3);
        }
    }

    public static int W(int n2) {
        int n3;
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return -1;
        }
        if (x_0.c(h, 2, 0) && (n2 == 1 || n2 == 2 || n2 == 3)) {
            return 73;
        }
        int n4 = h.aX == 0 ? 11 : (n3 = h.aX == 1 ? 12 : 10);
        if (x_0.c(h, 8, 1) && n2 == n3) {
            return 20;
        }
        return -1;
    }

    public static void i(m m2) {
        ChilledQuestProxy.onMobDefeated(m2);
        LegendQuest.onMobDefeated(m2);
        H h = r_0.a().var_a_a_H_b;
        if (h != null && m2 != null && x_0.a(h, m2)) {
            x_0.l(h, 1);
        }
    }

    public static void z(int n2, int n3) {
        H h = r_0.a().var_a_a_H_b;
        if (h != null && h.yk == 11 && h.an == 3) {
            return;
        }
        h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        if (x_0.b(h, n2, n3)) {
            x_0.l(h, 1);
        }
    }

    static boolean b(H h, int n2, int n3) {
        if (h != null && n2 == -309 && !(h.yk != 9 ? h.yk != 10 || h.an != 1 : h.an != 1 && h.an != 2)) {
            return true;
        }
        if (h == null) {
            return false;
        }
        int n4 = h.yk;
        short s = h.an;
        if (n4 == 19) {
            return s == 0 && n2 == -20 || s == 1 && n2 == -21 || s == 2 && n2 == -22;
        }
        if (n4 == 20) {
            return s == 1 && n2 == -23 || s == 2 && n2 == -24 || s == 3 && n2 == -25 || s == 4 && n2 == -26 || s == 5 && n2 == -27;
        }
        if (n4 == 21 && n2 == -28) {
            return s == 1 && n3 == 0 || s == 2 && n3 == 1 || s == 3 && n3 == 2;
        }
        if (n4 == 23) {
            return s == 1 && n2 == -30 || s == 2 && n2 == -31;
        }
        if (n4 == 24) {
            return s == 1 && n2 == -34 || s == 2 && n2 == -33 || s == 3 && n2 == -32;
        }
        if (n4 == 25) {
            return s == 1 && n2 == -36 || s == 2 && n2 == -35 || s == 3 && n2 == -37;
        }
        if (n4 == 26 && n2 == -100) {
            return s == 1 && n3 == 0 || s == 2 && n3 == 1 || s == 3 && n3 == 2;
        }
        if (n4 == 27) {
            if (s == 3) {
                return n2 >= -108 && n2 <= -102;
            }
            return s == 4 && n2 == -101 && n3 == 1;
        }
        if (n4 == 28) {
            return s == 1 && n2 == -233 || s == 2 && n2 == -234 || s == 3 && n2 == -238 || s == 4 && n2 == -235 || s == 5 && n2 == -237 || s == 6 && n2 == -236;
        }
        return false;
    }

    public static boolean j(H h, int n2) {
        return h != null && n2 == x_0.r(h);
    }

    public static boolean k(H h, int n2) {
        if (h == null) {
            return true;
        }
        int n3 = -1;
        if (x_0.a(n2, new int[]{1, 8, 15})) {
            n3 = 1;
        } else if (x_0.a(n2, new int[]{42, 43, 44})) {
            n3 = 2;
        } else if (x_0.a(n2, new int[]{2, 9, 16})) {
            n3 = 3;
        } else if (x_0.a(n2, new int[]{24, 25, 26})) {
            n3 = 4;
        } else if (x_0.a(n2, new int[]{3, 11, 17})) {
            n3 = 7;
        } else if (x_0.a(n2, new int[]{27, 28, 31, 32, 35, 36})) {
            n3 = 13;
        } else if (x_0.a(n2, new int[]{30, 34, 38})) {
            n3 = 15;
        } else if (x_0.a(n2, new int[]{6, 10, 19})) {
            n3 = 16;
        } else if (x_0.a(n2, new int[]{64, 65, 68, 69, 70, 71, 72})) {
            n3 = 18;
        } else if (x_0.a(n2, new int[]{63, 66, 67, 73, 74, 75, 76, 77, 79, 81, 82, 83})) {
            n3 = 19;
        } else if (n2 == 80) {
            n3 = 20;
        } else if (x_0.a(n2, new int[]{92, 93, 94, 96, 102})) {
            n3 = 21;
        } else if (x_0.a(n2, new int[]{97, 98, 99, 100})) {
            n3 = 24;
        } else if (x_0.a(n2, new int[]{103, 105, 106, 107, 108, 109, 110, 154})) {
            n3 = 27;
        }
        if (n3 >= 0 && h.yk < n3) {
            long l2 = ServerGameClock.nowMillis();
            if (l2 - cA > 1500L) {
                cA = l2;
                e_0.B("H\u00e3y ho\u00e0n th\u00e0nh nhi\u1ec7m v\u1ee5 hi\u1ec7n t\u1ea1i tr\u01b0\u1edbc");
            }
            return false;
        }
        return n2 != 21 && n2 != 22 && n2 != 23 || n2 == 21 + h.aX;
    }

    public static void gK() {
        r_0 r_02 = r_0.a();
        if (!r_02.au()) {
            return;
        }
        H h = r_02.var_a_a_H_b;
        c_0 c_02 = c_0.a_c_0_a();
        h.vP = ba.pU;
        h.cp = c_02.var_int_p;
        h.cq = c_02.var_int_q;
        h.bS = c_02.var_long_l;
        h.xv = c_02.var_int_U;
        h.xw = c_02.var_int_V;
        h.xF = (int)c_02.var_long_c;
        h.xG = (int)c_02.var_long_b;
        h.bT = c_02.var_long_a;
        h.bU = c_02.var_long_i;
        if (aa.c(h, c_02)) {
            return;
        }
        if (x_0.c(h, 0, 0) && (h.vP == 39 || h.vP == 40 || h.vP == 41) && h.cp >= 635 && x_0.l(h, 1)) {
            Z.D(x_0.a(h, "L\u00e0m t\u1ed1t l\u1eafm..\nB\u00e2y gi\u1edd b\u1ea1n h\u00e3y v\u00e0o nh\u00e0 \u00f4ng %2 b\u00ean ph\u1ea3i \u0111\u1ec3 nh\u1eadn nhi\u1ec7m v\u1ee5 m\u1edbi nh\u00e9"));
        }
        x_0.gJ();
    }

    public static int int_m(H h, int n2) {
        if (n2 == -2) {
            return 21 + h.aX;
        }
        if (n2 == -3) {
            return h.aX == 0 ? 1 : (h.aX == 1 ? 8 : 15);
        }
        if (n2 == -4) {
            return 39 + h.aX;
        }
        if (n2 == -5) {
            return h.aX == 0 ? 2 : (h.aX == 1 ? 9 : 16);
        }
        if (n2 == -6) {
            return 24 + h.aX;
        }
        if (n2 == -7) {
            return h.aX == 0 ? 3 : (h.aX == 1 ? 11 : 17);
        }
        if (n2 == -8) {
            return h.aX == 0 ? 0 : (h.aX == 1 ? 7 : 14);
        }
        if (n2 == -9) {
            return h.aX == 0 ? 5 : (h.aX == 1 ? 13 : 20);
        }
        return n2;
    }

    public static int int_n(H h, int n2) {
        if (n2 == -2) {
            return x_0.r(h);
        }
        if (n2 == -3) {
            return h.aX == 0 ? 10 : (h.aX == 1 ? 11 : 12);
        }
        if (n2 == -4) {
            return h.aX == 0 ? 7 : (h.aX == 1 ? 8 : 9);
        }
        if (n2 == -5) {
            return x_0.s(h);
        }
        return n2;
    }

    public static int a(H h, int n2, int n3, int n4) {
        if (n2 == 127 && n3 <= 2) {
            return -1;
        }
        if (n2 == 127 && n3 == 3) {
            return x_0.s(h);
        }
        if (n2 == 13 && (n3 == 0 || n3 == 1)) {
            return x_0.s(h);
        }
        return x_0.int_n(h, n4);
    }

    public static int b(H h, int n2, int n3, int n4) {
        if (n2 == 3 && n3 == 1) {
            return 42 + h.aX;
        }
        if (n2 >= 4 && n2 <= 6 && n3 <= 2) {
            int[][] nArrayArray = new int[][]{{4, 5, 6}, {5, 4, 6}, {6, 4, 5}};
            int n5 = nArrayArray[n2 - 4][n3];
            return n5 == 4 ? 2 : (n5 == 5 ? 9 : 16);
        }
        if (n2 == 8 && n3 == 1) {
            return h.aX == 0 ? 12 : (h.aX == 1 ? 18 : 4);
        }
        if (n2 == 11 && n3 <= 2) {
            return -1;
        }
        if (n2 == 11 && n3 == 3) {
            return x_0.int_m(h, -9);
        }
        if (n2 == 13 && (n3 == 0 || n3 == 1)) {
            return x_0.int_m(h, -9);
        }
        if (n2 == 18 && n3 <= 4) {
            int[] nArray = new int[]{68, 69, 70, 71, 72};
            return nArray[n3];
        }
        if (n2 == 19 && n3 <= 2) {
            int[] nArray = new int[]{68, 63, 74};
            return nArray[n3];
        }
        if (n2 == 20 && n3 >= 1 && n3 <= 5) {
            return 79;
        }
        if (n2 == 21 && n3 >= 1 && n3 <= 3) {
            return 80;
        }
        if (n2 == 18 && n3 == 5 || n2 == 19 && n3 == 3 || n2 == 20 && n3 == 6 || n2 == 21 && n3 == 4) {
            return x_0.int_m(h, -9);
        }
        if (n2 == 22 && n3 == 1) {
            return 27;
        }
        if (n2 == 23 && n3 == 0) {
            return 93;
        }
        if (n2 == 23 && (n3 == 1 || n3 == 2)) {
            return 93;
        }
        if (n2 == 23 && n3 == 3) {
            return 94;
        }
        if (n2 == 24 && n3 >= 1 && n3 <= 3) {
            return 104;
        }
        if (n2 == 25 && n3 >= 1 && n3 <= 3) {
            return 97;
        }
        if (n2 == 26 && n3 >= 1 && n3 <= 3) {
            return 100;
        }
        if (n2 == 25 && n3 == 4) {
            return 97;
        }
        if (n2 == 26 && n3 == 4) {
            return 100;
        }
        if (n2 == 27 && (n3 == 3 || n3 == 4)) {
            return 103;
        }
        if (n2 == 27 && n3 == 1) {
            return 92;
        }
        if (n2 == 28) {
            int[] nArray = new int[]{52, 114, 115, 117, 118, 119, 120, 52};
            if (n3 >= 0 && n3 < nArray.length) {
                return nArray[n3];
            }
        }
        if (n2 == 25 && n3 == 0) {
            return 97;
        }
        if (n2 == 26 && n3 == 0) {
            return 100;
        }
        if (n2 == 27 && n3 == 2) {
            return 103;
        }
        if (n2 == 28 && n3 >= 0 && n3 <= 7) {
            return 52;
        }
        return x_0.int_m(h, n4);
    }

    public static String a(H h, String string) {
        if (string == null) {
            return "";
        }
        String[] stringArray = new String[]{"%14", "%13", "%10", "%11", "%12", "%1", "%2", "%4", "%3", "%5", "%6", "%7", "%9", "%8"};
        String[] stringArray2 = new String[14];
        String string2 = h.aX == 2 ? "th\u1eb1n l\u1eb1n m\u1eb9" : (stringArray2[0] = h.aX == 0 ? "phi long m\u1eb9" : "qu\u1ef7 bay m\u1eb9");
        String string3 = h.aX == 0 ? "R\u1eebng n\u1ea5m" : (stringArray2[1] = h.aX == 1 ? "Thung l\u0169ng Nam\u1ebfc" : "R\u1eebng nguy\u00ean sinh");
        String string4 = h.aX == 0 ? "Quy L\u00e3o Kame" : (stringArray2[2] = h.aX == 1 ? "Tr\u01b0\u1edfng l\u00e3o Guru" : "Vua Vegeta");
        String string5 = h.aX == 0 ? "\u0110\u1ea3o Kam\u00ea" : (stringArray2[3] = h.aX == 1 ? "\u0110\u1ea3o Guru" : "V\u00e1ch n\u00fai \u0111en");
        String string6 = h.aX == 0 ? "\u1ed1c m\u01b0\u1ee3n h\u1ed3n" : (stringArray2[4] = h.aX == 1 ? "\u1ed1c s\u00ean" : "heo Xayda m\u1eb9");
        String string7 = h.aX == 0 ? "L\u00e0ng Aru" : (stringArray2[5] = h.aX == 1 ? "L\u00e0ng Mori" : "L\u00e0ng Kakarot");
        String string8 = h.aX == 0 ? "\u00f4ng G\u00f4han" : (stringArray2[6] = h.aX == 1 ? "\u00f4ng Moori" : "\u00f4ng Paragus");
        String string9 = h.aX == 0 ? "kh\u1ee7ng long" : (stringArray2[7] = h.aX == 1 ? "l\u1ee3n l\u00f2i" : "qu\u1ef7 \u0111\u1ea5t");
        String string10 = h.aX == 0 ? "\u0110\u1ed3i hoa c\u00fac" : (stringArray2[8] = h.aX == 1 ? "\u0110\u1ed3i n\u1ea5m t\u00edm" : "\u0110\u1ed3i hoang");
        String string11 = h.aX == 0 ? "V\u00e1ch n\u00fai Aru" : (stringArray2[9] = h.aX == 1 ? "V\u00e1ch n\u00fai Moori" : "V\u00e1ch n\u00fai Kakarot");
        String string12 = h.aX == 0 ? "Thung l\u0169ng tre" : (stringArray2[10] = h.aX == 1 ? "Th\u1ecb tr\u1ea5n Moori" : "L\u00e0ng Plant");
        String string13 = h.aX == 0 ? "Dr. Brief" : (stringArray2[11] = h.aX == 1 ? "Cargo" : "Cui");
        String string14 = h.aX == 0 ? "th\u1eb1n l\u1eb1n bay" : (stringArray2[12] = h.aX == 1 ? "phi long" : "qu\u1ef7 bay");
        stringArray2[13] = h.aX == 0 ? "Bunma" : (h.aX == 1 ? "Dende" : "Appule");
        String[] stringArray3 = stringArray2;
        int n2 = 0;
        while (n2 < stringArray.length) {
            string = x_0.a(string, stringArray[n2], stringArray3[n2]);
            ++n2;
        }
        string = x_0.a(string, "\\r", "");
        string = x_0.a(string, "\\n", "\n");
        return string;
    }

    private static boolean l(H h, int n2) {
        int n3;
        if (h == null || h.yk >= 31) {
            return false;
        }
        String[][] stringArray = y_0.a(h.yk);
        if (h.an < 0 || h.an >= stringArray.length) {
            return false;
        }
        int n4 = d_0.b(stringArray[h.an][2], 1);
        if (n4 < 1) {
            n4 = 1;
        }
        if ((n3 = h.ao + (n2 < 1 ? 1 : n2)) < n4) {
            h.ao = (short)n3;
            W.N(h);
            x_0.f(h, n3, n4);
            return true;
        }
        int n5 = h.yk;
        short s = h.an;
        h.ao = 0;
        boolean bl2 = false;
        x_0.g(h, n5, s);
        h.an = (short)(h.an + 1);
        if (h.an >= stringArray.length) {
            x_0.c(h, n5);
            h.yk = x_0.a(n5, h.aX);
            h.an = 0;
            bl2 = true;
        }
        x_0.O(h);
        a.a.d_0.fn();
        if (bl2) {
            e_0.B("Nhi\u1ec7m v\u1ee5 ti\u1ebfp theo c\u1ee7a b\u1ea1n l\u00e0 " + x_0.f(h));
        }
        x_0.d(h, h.vP);
        r_0.a().fL();
        x_0.e(h, h.vP);
        System.out.println(">>>> OFFLINE TASK: " + n5 + " step -> " + h.yk + ":" + h.an);
        return true;
    }

    private static void f(H h, int n2, int n3) {
        if (h == null) {
            return;
        }
        int n4 = h.yk;
        short s = h.an;
        String string = null;
        if (n4 == 1 && s == 0) {
            string = "m\u1ed9c nh\u00e2n";
        } else if (n4 == 4 && s == 0 || n4 == 5 && s == 1 || n4 == 6 && s == 1) {
            string = "kh\u1ee7ng long m\u1eb9";
        } else if (n4 == 4 && s == 1 || n4 == 5 && s == 0 || n4 == 6 && s == 2) {
            string = "l\u1ee3n l\u00f2i m\u1eb9";
        } else if (n4 == 4 && s == 2 || n4 == 5 && s == 2 || n4 == 6 && s == 0) {
            string = "qu\u1ef7 \u0111\u1ea5t m\u1eb9";
        }
        if (string != null) {
            e_0.B("B\u1ea1n \u0111\u00e1nh \u0111\u01b0\u1ee3c " + n2 + "/" + n3 + " " + string);
        }
    }

    private static void c(H h, int n2) {
        long l2 = 0L;
        long l3 = 0L;
        switch (n2) {
            case 0: {
                l2 = 500L;
                l3 = 500L;
                break;
            }
            case 1: {
                l2 = 1000L;
                l3 = 1000L;
                break;
            }
            case 2: {
                l2 = 1200L;
                l3 = 1200L;
                break;
            }
            case 3: {
                l2 = 3000L;
                l3 = 3000L;
                break;
            }
            case 4: {
                l2 = 7000L;
                l3 = 7000L;
                break;
            }
            case 5: {
                l2 = 20000L;
                l3 = 20000L;
            }
        }
        if (n2 > 0 && n2 < 25) {
            long l4 = 500L * (long)(n2 + 1);
            l2 += l4;
            l3 += l4;
            h.bS = h.bS + (n2 < 5 ? 100000L * (long)(n2 + 1) : 500000L);
        }
        h.bT += l2;
        h.bU += l3;
        c_0 c_02 = c_0.a_c_0_a();
        c_02.var_long_a = h.bT;
        c_02.var_long_i = h.bU;
        c_02.var_long_l = h.bS;
        c_02.var_java_lang_String_e = String.valueOf(h.bS);
    }

    private static void g$legacy(H h, int n2, int n3) {
        if (n2 == 2 && n3 == 1) {
            x_0.i(h, 73, 10);
            x_0.h(h, 74, 1);
        }
        if (n2 == 3 && n3 == 2) {
            x_0.i(h, 78, 1);
        }
        if (n2 == 7 && n3 == 2) {
            x_0.h(h, 193, 75);
        }
        if (n2 == 10 && n3 == 2) {
            x_0.h(h, h.aX == 0 ? 94 : (h.aX == 1 ? 101 : 108), 1);
        }
        if (n2 == 25 && n3 == 5 && !x_0.o(h, 379)) {
            x_0.h(h, 379, 1);
        }
        if (n2 == 27 && n3 == 0 && !x_0.o(h, 379)) {
            x_0.h(h, 379, 1);
        }
    }

    private static boolean boolean_m(H h, int n2) {
        int n3 = KarinStoryQuest.specialMapMatch(h, n2);
        if (n3 != -1) {
            return n3 != 0;
        }
        n3 = h.yk;
        short s = h.an;
        if (n3 == 0 && s == 1) {
            return n2 == 21 + h.aX;
        }
        if (n3 == 8 && s == 0) {
            return n2 == (h.aX == 0 ? 0 : (h.aX == 1 ? 7 : 14));
        }
        if (n3 == 9 && s == 0) {
            return n2 == (h.aX == 0 ? 5 : (h.aX == 1 ? 13 : 20));
        }
        if (n3 == 12 && s == 0) {
            return n2 == 21 + h.aX;
        }
        if (n3 == 17 && s == 0) {
            return n2 == 19;
        }
        if (n3 == 23 && s == 0) {
            return n2 == 93;
        }
        if (n3 == 24 && s == 0) {
            return n2 == 104;
        }
        if (n3 == 25 && s == 0) {
            return n2 == 97;
        }
        if (n3 == 26 && s == 0) {
            return n2 == 100;
        }
        return n3 == 27 && s == 2 && n2 == 103;
    }

    private static void d(H h, int n2) {
        int n3;
        if (h.yk >= 3 && n2 == 21 + h.aX) {
            n3 = h.aX == 1 ? 56 : 633;
            int n4 = h.aX == 2 ? 320 : 315;
            h_0.k(74, 1, n3, n4);
        }
        if (x_0.c(h, 3, 1) && n2 == 42 + h.aX) {
            n3 = h.aX == 1 ? 264 : 288;
            h_0.k(78, 1, 70, n3);
        }
    }

    private static void e(H h, int n2) {
    }

    private static boolean a(H h, m m2) {
        if (h != null && m2 != null) {
            if (h.yk == 10 && h.an == 1) {
                return false;
            }
            if (h.yk == 11 && h.an == 3) {
                return m2.cG == x_0.s(h);
            }
        }
        int n2 = m2.cG;
        String cfr_ignored_0 = m2.s;
        int n3 = h.yk;
        short s = h.an;
        if (n3 == 1 && s == 0) {
            return n2 == 0;
        }
        if (n3 == 4) {
            return s == 0 && n2 == 4 || s == 1 && n2 == 5 || s == 2 && n2 == 6;
        }
        if (n3 == 5) {
            return s == 0 && n2 == 5 || s == 1 && n2 == 4 || s == 2 && n2 == 6;
        }
        if (n3 == 6) {
            return s == 0 && n2 == 6 || s == 1 && n2 == 4 || s == 2 && n2 == 5;
        }
        if (n3 == 7 && s == 1) {
            return n2 == (h.aX == 0 ? 7 : (h.aX == 1 ? 8 : 9));
        }
        if (n3 == 10 && s == 1) {
            return n2 == 13 || n2 == 14 || n2 == 15;
        }
        if (n3 == 14) {
            return s == 0 && n2 == 16 || s == 1 && n2 == 17 || s == 2 && n2 == 18;
        }
        if (n3 == 15) {
            return s == 0 && n2 == 22 || s == 1 && n2 == 23 || s == 2 && n2 == 24;
        }
        if (n3 == 16) {
            return s == 0 && n2 == 25 || s == 1 && n2 == 26 || s == 2 && n2 == 27;
        }
        if (n3 == 18) {
            return s == 0 && n2 == 39 || s == 1 && n2 == 40 || s == 2 && n2 == 41 || s == 3 && n2 == 42 || s == 4 && n2 == 43;
        }
        if (n3 == 22 && s == 4) {
            return n2 == 58;
        }
        if (n3 == 23 && s == 3) {
            return n2 == 60;
        }
        if (n3 == 25 && s == 4) {
            return n2 == 62;
        }
        if (n3 == 26 && s == 4) {
            return n2 == 65;
        }
        return false;
    }

    private static boolean boolean_n(H h, int n2) {
        if (h.yk == 127 && h.an == 3) {
            return n2 == x_0.s(h);
        }
        if (h.yk == 13 && (h.an == 0 || h.an == 1)) {
            return n2 == x_0.s(h);
        }
        return false;
    }

    private static long a(int n2, int n3) {
        if (n2 == 11) {
            switch (n3) {
                case 0: {
                    return -1L;
                }
                case 1: {
                    return -1L;
                }
                case 2: {
                    return 200000L;
                }
                case 3: {
                    return -1L;
                }
                case 4: {
                    return -1L;
                }
                case 5: {
                    return 500000L;
                }
                case 6: {
                    return 550000L;
                }
            }
            if (n3 == 7) {
                return 600000L;
            }
            return -1L;
        }
        if (n2 == 10 && n3 == 0) {
            return -1L;
        }
        if (n2 == 7 && n3 == 0) {
            return 16000L;
        }
        if (n2 == 8 && n3 == 0) {
            return 40000L;
        }
        if (n2 == 10 && n3 == 0) {
            return 200000L;
        }
        if (n2 == 11 && n3 == 0) {
            return 500000L;
        }
        if (n2 == 11 && n3 == 1) {
            return 550000L;
        }
        if (n2 == 11 && n3 == 2) {
            return 600000L;
        }
        if (n2 == 20 && n3 == 0) {
            return 600000000L;
        }
        if (n2 == 21 && n3 == 0) {
            return 2000000000L;
        }
        return -1L;
    }

    private static int p(H h) {
        String[] stringArray = x_0.a(h);
        return stringArray == null ? -1 : x_0.a(h, h.yk, h.an, d_0.b(stringArray[4], -1));
    }

    private static int q(H h) {
        String[] stringArray = x_0.a(h);
        return stringArray == null ? -1 : x_0.b(h, h.yk, h.an, d_0.b(stringArray[5], -1));
    }

    private static String[] a(H h) {
        String[][] stringArray = y_0.a(h.yk);
        return h.an >= 0 && h.an < stringArray.length ? stringArray[h.an] : null;
    }

    private static String f(H h) {
        String[] stringArray = x_0.a(h);
        return stringArray == null ? "\u0110\u00e3 ho\u00e0n th\u00e0nh" : x_0.a(h, stringArray[1]);
    }

    public static String g(H h) {
        return x_0.f(h);
    }

    private static boolean c(H h, int n2, int n3) {
        return h != null && h.yk == n2 && h.an == n3;
    }

    private static int r(H h) {
        return h.aX == 0 ? 0 : (h.aX == 1 ? 2 : 1);
    }

    private static int s(H h) {
        return h.aX == 0 ? 13 : (h.aX == 1 ? 14 : 15);
    }

    private static int a(int n2, byte by2) {
        if (n2 == 3) {
            return 4 + by2;
        }
        if (n2 >= 4 && n2 <= 6) {
            return 7;
        }
        return n2 < 31 ? n2 + 1 : 31;
    }

    private static boolean a(int n2, int[] nArray) {
        int n3 = 0;
        while (n3 < nArray.length) {
            if (nArray[n3] == n2) {
                return true;
            }
            ++n3;
        }
        return false;
    }

    private static int a(int n2) {
        return n2 < 0 ? -n2 : n2;
    }

    private static void O(H h) {
        W.C(h);
        x.b(h, false);
    }

    private static void h(H h, int n2, int n3) {
        w_0 w_02 = w_0.b(n2, n3, -1, 0);
        int n4 = g_0.a(h.e, w_02);
        w_0[] w_0Array = h.e;
        if (n4 < 0) {
            n4 = g_0.a(h.f, w_02);
            w_0Array = h.f;
        }
        if (n4 < 0) {
            h_0.k(n2, n3, c_0.a_c_0_a().var_int_p, c_0.a_c_0_a().var_int_q);
            e_0.B("H\u00e0nh trang \u0111\u1ea7y, ph\u1ea7n th\u01b0\u1edfng \u0111\u00e3 r\u01a1i d\u01b0\u1edbi \u0111\u1ea5t");
            return;
        }
        if (w_0Array[n4] != null && !w_0Array[n4].av()) {
            w_0Array[n4].xh += n3;
        } else {
            w_0Array[n4] = w_02;
        }
    }

    private static void i(H h, int n2, int n3) {
        int n4 = n3;
        int n5 = 0;
        while (n5 < h.e.length && n4 > 0) {
            w_0 w_02 = h.e[n5];
            if (w_02 != null && !w_02.av() && w_02.cG == n2) {
                int n6 = w_02.xh < n4 ? w_02.xh : n4;
                w_02.xh -= n6;
                n4 -= n6;
                if (w_02.xh <= 0) {
                    w_02.clear();
                }
            }
            ++n5;
        }
    }

    private static boolean o(H h, int n2) {
        if (h == null) {
            return false;
        }
        if (x_0.a(h.e, n2) || x_0.a(h.f, n2) || x_0.a(h.d, n2)) {
            return true;
        }
        return x.boolean_g(h, n2);
    }

    private static boolean a(w_0[] w_0Array, int n2) {
        if (w_0Array == null) {
            return false;
        }
        int n3 = 0;
        while (n3 < w_0Array.length) {
            w_0 w_02 = w_0Array[n3];
            if (w_02 != null && !w_02.av() && w_02.cG == n2) {
                return true;
            }
            ++n3;
        }
        return false;
    }

    private static String a(String string, String string2, String string3) {
        int n2 = string.indexOf(string2);
        if (n2 < 0) {
            return string;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int n3 = 0;
        while (n2 >= 0) {
            stringBuffer.append(string.substring(n3, n2));
            stringBuffer.append(string3);
            n3 = n2 + string2.length();
            n2 = string.indexOf(string2, n3);
        }
        stringBuffer.append(string.substring(n3));
        return stringBuffer.toString();
    }

    private static void gL() {
        int n2 = 0;
        int n3 = 0;
        while (n3 < a.a.a.Z.Ak) {
            if (y_0.a(n3).length == 0) {
                ++n2;
            }
            ++n3;
        }
        System.out.println(">>>> OFFLINE TASK ENGINE: mains=" + a.a.a.Z.Ak + " steps=" + ab.Ak + " missing=" + n2);
    }

    private static void g(H h, int n2, int n3) {
        if (n2 == 2 && n3 == 1) {
            x_0.i(h, 73, 10);
            x_0.h(h, 74, 1);
        }
        if (n2 == 3 && n3 == 2) {
            x_0.i(h, 78, 1);
        }
        if (n2 == 7 && n3 == 2) {
            x_0.h(h, 193, 75);
        }
        if (n2 == 10 && n3 == 2) {
            x_0.h(h, 19, 1);
            e_0.B("B\u1ea1n v\u1eeba nh\u1eadn \u0111\u01b0\u1ee3c Ng\u1ecdc R\u1ed3ng 6 sao");
        }
        if (n2 == 11 && n3 == 4) {
            int n4 = h.aX == 0 ? 94 : (h.aX == 1 ? 101 : 108);
            x_0.h(h, n4, 1);
        }
        if (n2 == 25 && n3 == 5 && !x_0.o(h, 379)) {
            x_0.h(h, 379, 1);
        }
        if (n2 == 27 && n3 == 0 && !x_0.o(h, 379)) {
            x_0.h(h, 379, 1);
        }
    }
}


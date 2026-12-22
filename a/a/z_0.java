/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.H;
import a.a.aa;
import a.a.e_0;
import a.a.l;
import a.a.r_0;
import a.a.x;
import a.am;
import a.bv_0;
import a.d_0;
import patch.ServerGameClock;

/*
 * Renamed from a.a.z
 */
public final class z_0 {
    private static final long bQ = 864000000L;
    private static final long bR = 1000000000L;
    private static final int xl = 0;
    private static final int xm = 1;
    private static final int xn = 2;
    private static int wV;

    private z_0() {
    }

    public static boolean ay() {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return false;
        }
        if (h.cl > 0L) {
            e_0.B("B\u1ea1n \u0111\u00e3 c\u00f3 qu\u1ea3 tr\u1ee9ng n\u00ean kh\u00f4ng th\u1ec3 s\u1eed d\u1ee5ng");
            return false;
        }
        h.cl = ServerGameClock.nowMillis() + 864000000L;
        aa.gR();
        e_0.B("Qu\u1ea3 tr\u1ee9ng Mab\u01b0 \u0111\u00e3 xu\u1ea5t hi\u1ec7n t\u1ea1i nh\u00e0");
        return true;
    }

    public static boolean boolean_a(bv_0 bv_02) {
        H h = r_0.a().var_a_a_H_b;
        if (h == null || h.cl <= 0L) {
            e_0.B("B\u1ea1n ch\u01b0a c\u00f3 tr\u1ee9ng Ma B\u01b0!");
            return true;
        }
        wV = 0;
        z_0.a(bv_02, h);
        return true;
    }

    public static boolean a(int n2, bv_0 bv_02) {
        boolean bl2;
        H h = r_0.a().var_a_a_H_b;
        if (h == null || h.cl <= 0L) {
            e_0.B("B\u1ea1n ch\u01b0a c\u00f3 tr\u1ee9ng Ma B\u01b0!");
            return true;
        }
        if (wV == 2) {
            if (n2 == 0) {
                h.cl = 0L;
                wV = 0;
                r_0.a().fL();
                aa.gR();
                e_0.B("\u0110\u00e3 h\u1ee7y b\u1ecf tr\u1ee9ng Mab\u01b0");
            }
            return true;
        }
        if (wV == 1) {
            if (n2 >= 0 && n2 <= 2 && l.boolean_w(n2)) {
                h.cl = 0L;
                wV = 0;
                r_0.a().fL();
                aa.gR();
            }
            return true;
        }
        boolean bl3 = bl2 = h.cl <= ServerGameClock.nowMillis();
        if (bl2) {
            if (n2 == 0) {
                wV = 1;
                z_0.a(bv_02, "B\u1ea1n c\u00f3 ch\u1eafc ch\u1eafn cho tr\u1ee9ng n\u1edf?\n\u0110\u1ec7 t\u1eed c\u1ee7a b\u1ea1n s\u1ebd \u0111\u01b0\u1ee3c thay th\u1ebf b\u1eb1ng \u0111\u1ec7 Mab\u01b0", new String[]{"\u0110\u1ec7 mab\u01b0\nTr\u00e1i \u0110\u1ea5t", "\u0110\u1ec7 mab\u01b0\nNam\u1ebfc", "\u0110\u1ec7 mab\u01b0\nXayda", "T\u1eeb ch\u1ed1i"});
            } else if (n2 == 1) {
                z_0.void_a(bv_02);
            }
            return true;
        }
        if (n2 == 0) {
            z_0.void_a(bv_02);
            return true;
        }
        if (n2 == 1) {
            if (h.bS < 1000000000L) {
                e_0.B("B\u1ea1n kh\u00f4ng \u0111\u1ee7 v\u00e0ng \u0111\u1ec3 th\u1ef1c hi\u1ec7n, c\u00f2n thi\u1ebfu " + (1000000000L - h.bS) + " v\u00e0ng");
                return true;
            }
            h.bS -= 1000000000L;
            h.cl = ServerGameClock.nowMillis();
            x.b(h, false);
            r_0.a().fL();
            aa.gR();
            e_0.B("Tr\u1ee9ng Mab\u01b0 \u0111\u00e3 s\u1eb5n s\u00e0ng n\u1edf");
        }
        return true;
    }

    private static void void_a(bv_0 bv_02) {
        wV = 2;
        z_0.a(bv_02, "B\u1ea1n c\u00f3 ch\u1eafc ch\u1eafn mu\u1ed1n h\u1ee7y b\u1ecf tr\u1ee9ng Mab\u01b0?", new String[]{"\u0110\u1ed3ng \u00fd", "T\u1eeb ch\u1ed1i"});
    }

    private static void a(bv_0 bv_02, H h) {
        String[] stringArray;
        boolean bl2;
        boolean bl3 = bl2 = h.cl <= ServerGameClock.nowMillis();
        if (bl2) {
            String[] stringArray2 = new String[3];
            stringArray2[0] = "N\u1edf";
            stringArray2[1] = "H\u1ee7y b\u1ecf\ntr\u1ee9ng";
            stringArray = stringArray2;
            stringArray2[2] = "\u0110\u00f3ng";
        } else {
            String[] stringArray3 = new String[3];
            stringArray3[0] = "H\u1ee7y b\u1ecf\ntr\u1ee9ng";
            stringArray3[1] = "\u1ea4p nhanh\n1.000.000.000 v\u00e0ng";
            stringArray = stringArray3;
            stringArray3[2] = "\u0110\u00f3ng";
        }
        z_0.a(bv_02, "B\u01b0 b\u01b0 b\u01b0...", stringArray);
    }

    private static void a(bv_0 bv_02, String string, String[] stringArray) {
        am.a(stringArray, bv_02);
        d_0.a_d_0_a(string, 100000, bv_02);
    }
}


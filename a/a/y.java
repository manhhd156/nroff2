/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.a.d_0;
import a.a.a.h_0;
import a.a.a.v_0;
import a.am;
import a.bK;
import a.bW;
import a.bu_0;
import patch.MuiItemNative;

public final class y {
    private static boolean gy;
    private static short[] t;
    private static short[] u;
    private static short[] v;

    private y() {
    }

    public static void fI() {
        if (gy) {
            return;
        }
        y.fV();
        int n2 = 0;
        int n3 = 0;
        while (n3 < h_0.b.length) {
            String[][] stringArray = h_0.b[n3];
            int n4 = 0;
            while (n4 < stringArray.length) {
                n2 = Math.max(n2, d_0.b(stringArray[n4][0], -1));
                ++n4;
            }
            ++n3;
        }
        t = new short[n2 + 1];
        u = new short[n2 + 1];
        v = new short[n2 + 1];
        n3 = 0;
        while (n3 <= n2) {
            y.t[n3] = -1;
            y.u[n3] = -1;
            y.v[n3] = -1;
            ++n3;
        }
        n3 = 0;
        int n5 = 0;
        while (n5 < h_0.b.length) {
            String[][] stringArray = h_0.b[n5];
            int n6 = 0;
            while (n6 < stringArray.length) {
                int n7;
                String[] stringArray2 = stringArray[n6];
                if (stringArray2.length >= 10 && (n7 = d_0.b(stringArray2[0], -1)) >= 0 && n7 <= Short.MAX_VALUE) {
                    bW.a(new bK((short)n7, (byte)d_0.b(stringArray2[1], 0), (byte)d_0.b(stringArray2[2], 0), stringArray2[3], stringArray2[4], (byte)d_0.b(stringArray2[5], 0), d_0.b(stringArray2[9], 0), (short)d_0.b(stringArray2[6], 0), (short)d_0.b(stringArray2[7], -1), d_0.b(stringArray2[8], 0) != 0));
                    if (stringArray2.length > 14) {
                        y.t[n7] = (short)d_0.b(stringArray2[12], -1);
                        y.u[n7] = (short)d_0.b(stringArray2[13], -1);
                        y.v[n7] = (short)d_0.b(stringArray2[14], -1);
                    }
                    ++n3;
                }
                ++n6;
            }
            ++n5;
        }
        gy = true;
        MuiItemNative.ensureTemplate();
        System.out.println(">>>> OFFLINE: loaded " + n3 + " item templates for native UI");
    }

    private static void fV() {
        String[][] stringArray = v_0.u;
        int n2 = -1;
        int n3 = 0;
        while (n3 < stringArray.length) {
            n2 = Math.max(n2, d_0.b(stringArray[n3][0], -1));
            ++n3;
        }
        am.a_am_a().var_a_bu_0_arr_a = new bu_0[n2 + 1];
        n3 = 0;
        while (n3 < stringArray.length) {
            int n4 = d_0.b(stringArray[n3][0], -1);
            if (n4 >= 0) {
                bu_0 bu_02 = new bu_0();
                bu_02.ui = n4;
                bu_02.hL = stringArray[n3][1];
                am.a_am_a().var_a_bu_0_arr_a[n4] = bu_02;
            }
            ++n3;
        }
    }

    public static int S(int n2) {
        int n3 = 0;
        while (n3 < h_0.b.length) {
            String[][] stringArray = h_0.b[n3];
            int n4 = 0;
            while (n4 < stringArray.length) {
                String[] stringArray2 = stringArray[n4];
                if (d_0.b(stringArray2[0], -1) == n2) {
                    return stringArray2.length > 10 ? d_0.b(stringArray2[10], 0) : 0;
                }
                ++n4;
            }
            ++n3;
        }
        return 0;
    }

    public static short a(int n2) {
        y.fI();
        return n2 >= 0 && n2 < t.length ? t[n2] : (short)-1;
    }

    public static short b(int n2) {
        y.fI();
        return n2 >= 0 && n2 < u.length ? u[n2] : (short)-1;
    }

    public static short c(int n2) {
        y.fI();
        return n2 >= 0 && n2 < v.length ? v[n2] : (short)-1;
    }

    public static boolean E(int n2) {
        return y.a(n2) != -1 && y.b(n2) == -1 && y.c(n2) == -1;
    }
}


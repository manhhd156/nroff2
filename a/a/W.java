/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.H;
import a.a.a.d_0;
import a.a.a.y_0;
import a.a.x_0;
import a.am;
import a.bv_0;
import a.c_0;
import a.q;

public final class W {
    private W() {
    }

    public static void C(H h) {
        short s;
        if (h == null) {
            return;
        }
        c_0 c_02 = c_0.a_c_0_a();
        a a2 = W.a(h);
        int n2 = h.an;
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 >= a2.aD.length) {
            n2 = a2.aD.length - 1;
        }
        if ((s = h.ao) < 0) {
            s = 0;
        }
        c_02.var_a_q_a = new q((short)h.yk, (byte)n2, a2.hS, a2.hT, a2.aD, a2.y, s, a2.aE);
        c_02.var_int_E = h.yk;
        c_02.var_int_D = h.aX;
        am.var_int_arr_aV = new int[a2.aD.length];
        am.var_int_arr_aW = new int[a2.aD.length];
        int n3 = 0;
        while (n3 < a2.aD.length) {
            am.var_int_arr_aV[n3] = a2.dd[n3];
            am.var_int_arr_aW[n3] = a2.de[n3];
            ++n3;
        }
        c_0.a(true);
        System.out.println(">>>> OFFLINE MENU READY task=" + h.yk + ":" + n2);
    }

    public static void N(H h) {
        if (h == null) {
            return;
        }
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null || c_02.var_a_q_a == null) {
            return;
        }
        if (c_02.var_a_q_a.u != h.yk || c_02.var_a_q_a.dr != h.an) {
            W.C(h);
            return;
        }
        short s = h.ao;
        if (s < 0) {
            s = 0;
        }
        c_02.var_a_q_a.v = s;
        if (c_02.var_a_bv_0_a != null) {
            bv_0.ff();
        }
    }

    private static a a(H h) {
        String[] stringArray = y_0.f(h.yk);
        String[][] stringArray2 = y_0.a(h.yk);
        if (stringArray == null || stringArray2.length == 0) {
            return new a("Nhi\u1ec7m v\u1ee5", "Kh\u00f4ng c\u00f3 d\u1eef li\u1ec7u nhi\u1ec7m v\u1ee5.", new String[]{"Ho\u00e0n th\u00e0nh"}, new short[]{-1}, new int[]{-1}, new int[]{-1}, new String[]{""});
        }
        String[] stringArray3 = new String[stringArray2.length];
        short[] sArray = new short[stringArray2.length];
        int[] nArray = new int[stringArray2.length];
        int[] nArray2 = new int[stringArray2.length];
        String[] stringArray4 = new String[stringArray2.length];
        int n2 = 0;
        while (n2 < stringArray2.length) {
            stringArray3[n2] = x_0.a(h, stringArray2[n2][1]);
            int n3 = d_0.b(stringArray2[n2][2], -1);
            sArray[n2] = (short)(n3 > Short.MAX_VALUE ? Short.MAX_VALUE : n3);
            nArray[n2] = x_0.a(h, h.yk, n2, d_0.b(stringArray2[n2][4], -1));
            nArray2[n2] = x_0.b(h, h.yk, n2, d_0.b(stringArray2[n2][5], -1));
            stringArray4[n2] = x_0.a(h, stringArray2[n2][3]);
            ++n2;
        }
        return new a(x_0.a(h, stringArray[1]), x_0.a(h, stringArray[2]), stringArray3, sArray, nArray, nArray2, stringArray4);
    }

    private static final class a {
        final String hS;
        final String hT;
        final String[] aD;
        final short[] y;
        final int[] dd;
        final int[] de;
        final String[] aE;

        a(String string, String string2, String[] stringArray, short[] sArray, int[] nArray, int[] nArray2, String[] stringArray2) {
            this.hS = string;
            this.hT = string2;
            this.aD = stringArray;
            this.y = sArray;
            this.dd = nArray;
            this.de = nArray2;
            this.aE = stringArray2;
        }
    }
}


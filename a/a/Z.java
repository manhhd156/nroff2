/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.a.B;
import a.a.a.d_0;
import a.a.e_0;
import a.ai_0;
import a.am;
import a.bv_0;
import a.c_0;

public final class Z {
    private static String hU = "C\u1ea3m \u01a1n base file c\u1ee7a KKR, v\u00e0 s\u1ef1 ph\u00e1t tri\u1ec3n m\u1ed9t ph\u1ea7n c\u1ee7a RILMM, phi\u00ean b\u1ea3n n\u00e0y \u0111\u01b0\u1ee3c Hollywood ph\u00e1t tri\u1ec3n v\u00e0 ho\u00e0n thi\u1ec7n ho\u00e0n to\u00e0n mi\u1ec5n ph\u00ed kh\u00f4ng mang t\u00ednh th\u01b0\u01a1ng m\u1ea1i, m\u1ecdi h\u00e0nh vi mua b\u00e1n file n\u00e0y \u0111\u1ec1u l\u00e0 ph\u1ea1m ph\u00e1p. C\u1ea3m \u01a1n c\u00e1c b\u1ea1n \u0111\u00e3 ch\u01a1i phi\u00ean b\u1ea3n n\u00e0y v\u00e0 l\u00e0m \u01a1n \u0111\u1eebng so s\u00e1nh n\u00f3 v\u1edbi c\u00e1c phi\u00ean b\u1ea3n kh\u00e1c \u0111\u1ecbnh h\u01b0\u1edbng ph\u00e1t tri\u1ec3n kh\u00e1c. Ch\u00e2n th\u00e0nh c\u1ea3m \u01a1n, ch\u00fac c\u00e1c b\u1ea1n ch\u01a1i game vui v\u1ebb.";

    private Z() {
    }

    public static void B(String string) {
        Z.b(string, null);
    }

    public static void D(String string) {
        bv_0 bv_02 = null;
        try {
            e_0.gb();
            int n2 = c_0.a_c_0_a().var_int_D;
            if (n2 < 0 || n2 >= am.var_a_R_a.g.length) {
                n2 = 0;
            }
            bv_02 = new bv_0(5, 0, -100, -100, 5, am.var_a_R_a.g[n2][2]);
            bv_02.y = 5;
            bv_02.W = am.var_a_R_a.g[n2][2];
        }
        catch (Exception exception) {}
        Z.b(string, bv_02);
    }

    public static void c(int n2, String string) {
        bv_0 bv_02 = null;
        try {
            int n3 = 0;
            while (n3 < am.var_a_O_Y.size()) {
                bv_0 bv_03 = (bv_0)am.var_a_O_Y.elementAt(n3);
                if (bv_03 != null && bv_03.var_a_o_0_a != null && bv_03.var_a_o_0_a.cU == n2) {
                    bv_02 = bv_03;
                    break;
                }
                ++n3;
            }
            if (bv_02 == null && bv_0.var_a_o_0_arr_a != null && n2 >= 0 && n2 < bv_0.var_a_o_0_arr_a.length) {
                String[] stringArray = d_0.a(B.u, n2);
                int n4 = stringArray == null || stringArray.length < 6 ? 0 : d_0.b(stringArray[5], 0);
                bv_02 = new bv_0(n2, 0, -100, 100, n2, n4);
            }
        }
        catch (Exception exception) {}
        Z.b(string, bv_02);
    }

    public static void E(String string) {
        hU = string == null ? "" : string;
        Z.d();
    }

    public static void d() {
        if (hU == null) {
            return;
        }
        if (ai_0.var_a_aa_0_a != null && ai_0.var_a_aa_0_a.br) {
            ai_0.var_a_aa_0_a.bJ();
            return;
        }
        if (ai_0.var_a_aD_a != null && ai_0.var_a_aD_a.ew) {
            return;
        }
        String string = hU;
        hU = null;
        Z.b(string, null);
    }

    private static void b(String string, bv_0 bv_02) {
        try {
            System.out.println(">>>> OFFLINE TUTORIAL: " + string);
            a.d_0.a(string == null ? "" : string, bv_02);
        }
        catch (Exception exception) {
            System.out.println(">> OFFLINE: tutorial popup failed");
            exception.printStackTrace();
        }
    }
}


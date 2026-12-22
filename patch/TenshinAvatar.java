/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.a.o_0;
import a.a.r_0;
import a.a.w_0;

public final class TenshinAvatar {
    private TenshinAvatar() {
    }

    public static void patchItemTemplate() {
        String[][] stringArray = o_0.u;
        if (stringArray != null) {
            for (int i = 0; i < stringArray.length; ++i) {
                String[] stringArray2 = stringArray[i];
                if (stringArray2 == null || stringArray2.length < 15 || !"972".equals(stringArray2[0])) continue;
                stringArray2[3] = "Avatar Thi\u00ean Xin H\u0103ng";
                stringArray2[4] = "X\u1ea5u trai nh\u1ea5t v\u0169 tr\u1ee5";
                stringArray2[7] = "1042";
                stringArray2[12] = "1042";
                stringArray2[13] = "-1";
                stringArray2[14] = "-1";
                return;
            }
        }
    }

    public static void patchShop() {
        String[][] stringArray = a.a.a.w_0.u;
        if (stringArray != null && stringArray.length > 829) {
            stringArray[829] = new String[]{"1201", "19", "972", "0", "1", "1", "1000", "1", "2026-09-12 23:43:00"};
        }
    }

    public static void ensureOptions(w_0 w_02) {
        if (w_02 != null && w_02.cG == 972) {
            for (int i = 0; i < 32; ++i) {
                w_02.cE[i] = -1;
                w_02.cF[i] = 0;
            }
            w_02.xk = 0;
            w_02.xi = -1;
            w_02.xj = 0;
            w_02.v(254, 50);
            w_02.v(77, 4);
            w_02.v(103, 4);
            w_02.v(147, 4);
        }
    }

    public static int adjustCooldown(int n2, int n3) {
        w_0[] w_0Array;
        H h;
        if (n3 == 6 && n2 > 0 && (h = r_0.a().var_a_a_H_b) != null && (w_0Array = h.d) != null) {
            for (int i = 0; i < w_0Array.length; ++i) {
                w_0 w_02 = w_0Array[i];
                if (w_02 == null || w_02.cG != 972 || w_02.xh <= 0) {
                    continue;
                }
                int n4 = n2 / 2;
                if (true < true) {
                    n4 = 1;
                }
                return n4;
            }
        }
        return n2;
    }
}


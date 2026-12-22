/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.W;
import a.aK;
import a.am;
import a.bH;
import a.bo_0;
import a.c_0;

public final class KarinCombatBridge {
    private KarinCombatBridge() {
    }

    public static void configure(c_0 c_02) {
        if (c_02 != null) {
            c_02.var_byte_e = (byte)5;
            c_02.var_int_H = 8;
        }
    }

    public static void forceTarget(c_0 c_02, c_0 c_03) {
        if (c_02 != null && c_03 != null) {
            c_02.var_a_c_0_a = c_03;
            c_03.var_a_c_0_a = c_02;
            c_03.var_a_c_0_arr_b = new c_0[]{c_02};
        }
    }

    public static void attack(c_0 c_02, c_0 c_03) {
        if (c_02 != null && c_03 != null) {
            c_02.var_a_c_0_a = c_03;
            c_02.var_a_c_0_arr_b = new c_0[]{c_03};
            bH[] bHArray = am.var_a_bH_arr_a;
            if (bHArray != null) {
                block0: for (int i = 0; i < bHArray.length; ++i) {
                    W[] wArray;
                    bH bH2 = bHArray[i];
                    if (bH2 == null || (wArray = bH2.a) == null) continue;
                    for (int j = 0; j < wArray.length; ++j) {
                        aK[] aKArray;
                        W w = wArray[j];
                        if (w == null || w.K != 4 || (aKArray = w.b) == null) continue;
                        for (int i2 = 0; i2 < aKArray.length; ++i2) {
                            aK aK2 = aKArray[i2];
                            if (aK2 == null || aK2.og != 1) continue;
                            short s = aK2.Q;
                            bo_0[] bo_0Array = am.var_a_bo_0_arr_a;
                            if (bo_0Array == null || s < 0 || s >= bo_0Array.length) break block0;
                            c_02.var_int_X = 4;
                            c_02.void_a(bo_0Array[s], 0);
                            break block0;
                        }
                    }
                }
            }
        }
    }
}


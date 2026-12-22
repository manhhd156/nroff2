/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.w_0;
import a.bK;
import a.bW;
import a.ba;
import a.c_0;

public final class DiscipleMountVisual {
    private DiscipleMountVisual() {
    }

    public static void sync(H h, c_0 c_02) {
        bK bK2;
        Object object;
        if (c_02 == null) {
            return;
        }
        int n2 = -1;
        boolean bl2 = false;
        if (!(h == null || (object = h.b) == null || ((w_0[])object).length <= 8 || (object = object[8]) == null || ((w_0)object).av() || (bK2 = bW.a((short)((w_0)object).cG)) == null || bK2.aK != 23 && bK2.aK != 24)) {
            bl2 = true;
            n2 = bK2.al >= 0 ? c_0.var_short_a + bK2.al : (int)bK2.aj;
        }
        c_02.var_boolean_z = false;
        c_02.var_boolean_A = false;
        c_02.var_boolean_B = false;
        c_02.var_short_b = (short)-1;
        if (bl2 && !ba.Q()) {
            c_02.var_boolean_y = true;
            if (n2 == 349 || n2 == 350 || n2 == 351) {
                c_02.var_boolean_z = true;
                return;
            }
            if (n2 == 396) {
                c_02.var_boolean_A = true;
                return;
            }
            if (n2 == 532) {
                c_02.var_boolean_B = true;
                return;
            }
            if (n2 >= c_0.var_short_a) {
                c_02.var_short_b = (short)n2;
            }
            return;
        }
        c_02.var_boolean_y = false;
    }
}


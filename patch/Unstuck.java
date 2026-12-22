/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.aY;
import a.ai_0;
import a.c_0;

public final class Unstuck {
    private Unstuck() {
    }

    public static void run() {
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null) {
            ai_0.f("Kh\u00f4ng th\u1ec3 tho\u00e1t k\u1eb9t l\u00fac n\u00e0y.");
            return;
        }
        c_02.var_int_q = 25;
        c_02.var_int_r = 0;
        c_02.var_int_s = 0;
        c_02.var_int_t = 0;
        c_02.var_int_w = 4;
        c_02.var_boolean_ac = false;
        aY.a().eb();
    }
}


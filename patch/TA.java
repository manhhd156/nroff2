/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.bv_0;
import a.o_0;

public final class TA {
    private TA() {
    }

    public static int npcId(bv_0 bv_02) {
        if (bv_02 == null) {
            return -1;
        }
        o_0 o_02 = bv_02.var_a_o_0_a;
        if (o_02 == null) {
            return -1;
        }
        return o_02.cU;
    }

    public static int npcX(bv_0 bv_02) {
        return bv_02.var_int_p;
    }

    public static int npcY(bv_0 bv_02) {
        return bv_02.var_int_q;
    }
}


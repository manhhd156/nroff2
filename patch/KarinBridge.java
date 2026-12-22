/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.aa;
import a.c_0;

public final class KarinBridge {
    public static boolean travel(int n2, int n3, int n4) {
        return aa.d(n2, n3, n4);
    }

    public static void initNative(c_0 c_02, long l2, long l3, int n2, int n3) {
        c_02.var_long_b = l2;
        c_02.var_long_e = l2;
        c_02.var_long_f = l3;
        c_02.var_byte_e = 0;
        c_02.var_int_B = (int)l3;
        c_02.var_int_g = n2;
        c_02.var_int_h = n3;
    }

    public static void setRenderX(c_0 c_02, int n2) {
        c_02.var_int_g = n2;
    }

    public static void setRenderY(c_0 c_02, int n2) {
        c_02.var_int_h = n2;
    }
}


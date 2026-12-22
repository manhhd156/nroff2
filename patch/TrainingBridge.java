/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.r_0;
import a.a.x_0;
import a.am;
import a.ba;
import a.c_0;
import patch.PowerLimit;

public final class TrainingBridge {
    private TrainingBridge() {
    }

    public static Object player() {
        r_0 r_02 = r_0.a();
        if (r_02 != null) {
            return r_02.var_a_a_H_b;
        }
        return null;
    }

    public static String name(Object object) {
        if (object instanceof H) {
            return ((H)object).r;
        }
        return null;
    }

    public static int map() {
        return ba.pU;
    }

    public static boolean ready() {
        String string;
        H h;
        r_0 r_02 = r_0.a();
        if (r_02 != null && (h = r_02.var_a_a_H_b) != null && (string = h.r) != null && string.length() != 0) {
            c_0 c_02 = c_0.a_c_0_a();
            String string2 = c_02.var_java_lang_String_h;
            if (string2 != null && string.equals(string2)) {
                return true;
            }
        }
        return false;
    }

    public static int gems(Object object) {
        if (object instanceof H) {
            return ((H)object).xv;
        }
        return 0;
    }

    public static void setGems(Object object, int n2) {
        if (object instanceof H) {
            ((H)object).xv = n2;
        }
    }

    public static long add(Object object, long l2, long l3) {
        if (object instanceof H) {
            return PowerLimit.addSelf((H)object, l2, l3);
        }
        return 0L;
    }

    public static void sync(Object object, boolean bl2) {
        block3: {
            if (!(object instanceof H)) break block3;
            c_0 c_02 = c_0.a_c_0_a();
            if (c_02 != null) {
                c_02.var_long_a = ((H)object).bT;
                c_02.var_long_i = ((H)object).bU;
                c_02.var_int_U = ((H)object).xv;
                c_02.void_m();
                x_0.gJ();
            }
            if (bl2) {
                r_0 r_02 = r_0.a();
                if (r_02 != null) {
                    r_02.fL();
                }
            }
        }
    }

    public static void showGain(long l2) {
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 != null) {
            int n2 = l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
            am.a("+" + n2, c_02.var_int_p, c_02.var_int_q - c_02.var_int_P, 0, -4, 2);
        }
    }
}


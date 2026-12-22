/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.B;
import a.bq_0;
import a.m;

/*
 * Renamed from a.a.C
 */
public final class c_0 {
    private c_0() {
    }

    public static boolean h(byte[] byArray) {
        int n2;
        block5: {
            block4: {
                try {
                    if (byArray != null && byArray.length >= 1) break block4;
                    return false;
                }
                catch (Exception exception) {
                    return false;
                }
            }
            n2 = byArray[0] & 0xFF;
            if (c_0.F(n2)) break block5;
            return false;
        }
        System.out.println(">>>> OFFLINE MOB DATA: served template " + n2);
        return true;
    }

    static boolean F(int n2) {
        if (m.var_a_A_arr_a == null || n2 < 0 || n2 >= m.var_a_A_arr_a.length) {
            return false;
        }
        if (m.var_a_A_arr_a[n2] == null) {
            return false;
        }
        if (m.var_a_A_arr_a[n2].d != null && m.var_a_A_arr_a[n2].d.bW != null) {
            return true;
        }
        m.var_a_A_arr_a[n2].d = new bq_0();
        return B.a(n2, m.var_a_A_arr_a[n2].d);
    }
}


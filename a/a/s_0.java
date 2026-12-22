/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.H;
import a.a.r_0;
import a.aK;
import a.am;
import a.c_0;

/*
 * Renamed from a.a.s
 */
public final class s_0 {
    private s_0() {
    }

    public static void fO() {
        c_0 c_02 = c_0.a_c_0_a();
        byte[] byArray = s_0.b();
        if (byArray != null) {
            am.a_am_a().c(byArray);
            am.a_am_a().b(byArray);
            am.a_am_a().d(byArray);
            H h = r_0.a().var_a_a_H_b;
            if (h != null && c_02.var_a_aK_a != null) {
                h.yi = c_02.var_a_aK_a.Q;
            }
        } else {
            am.var_a_aK_arr_d = s_0.a(c_02);
            am.var_a_aK_arr_c = s_0.a(c_02);
        }
    }

    private static byte[] b() {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return null;
        }
        byte[] byArray = new byte[10];
        boolean bl2 = false;
        int n2 = 0;
        while (n2 < 10) {
            byArray[n2] = h.y[n2];
            if (byArray[n2] != -1) {
                bl2 = true;
            }
            ++n2;
        }
        return (byte[])(bl2 ? byArray : null);
    }

    private static aK[] a(c_0 c_02) {
        aK[] aKArray = new aK[10];
        if (c_02.var_a_O_b == null) {
            return aKArray;
        }
        int n2 = c_02.var_a_O_b.size();
        if (n2 > aKArray.length) {
            n2 = aKArray.length;
        }
        int n3 = 0;
        while (n3 < n2) {
            aKArray[n3] = (aK)c_02.var_a_O_b.elementAt(n3);
            ++n3;
        }
        return aKArray;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.am;
import a.c_0;

/*
 * Renamed from a.a.E
 */
public final class e_0 {
    private e_0() {
    }

    public static void B(String string) {
        if (string == null || string.length() == 0) {
            return;
        }
        try {
            e_0.gb();
            am.var_a_R_a.a(string, 0);
        }
        catch (Exception exception) {
            System.out.println(">> OFFLINE NOTICE: " + string);
        }
    }

    public static void gb() {
        int[] nArray;
        int n2 = c_0.a_c_0_a().var_int_D;
        if (n2 < 0 || n2 >= am.var_a_R_a.g.length) {
            n2 = 0;
        }
        if ((nArray = am.var_a_R_a.g[n2])[0] == 0 && nArray[1] == 0 && nArray[2] == 0) {
            nArray[0] = 514;
            nArray[1] = 515;
            nArray[2] = 537;
            System.out.println(">> OFFLINE NOTICE: helper avatar 514/515/537 ready");
        }
    }
}


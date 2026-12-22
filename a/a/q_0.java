/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.a.W;
import a.a.a.d_0;
import a.aK;
import a.al;
import a.am;
import a.bH;

/*
 * Renamed from a.a.Q
 */
public final class q_0 {
    private static boolean gy;

    private q_0() {
    }

    public static void fI() {
        int n2;
        if (gy && al.e.size() > 0) {
            return;
        }
        int[] nArray = new int[3];
        int n3 = 0;
        while (n3 < W.u.length) {
            n2 = q_0.b(W.u[n3][0], 0);
            if (n2 >= 0 && n2 < nArray.length) {
                int n4 = n2;
                nArray[n4] = nArray[n4] + 1;
            }
            ++n3;
        }
        am.var_a_bH_arr_a = new bH[3];
        n3 = 0;
        while (n3 < 3) {
            bH bH2 = new bH();
            bH2.tE = n3;
            bH2.a = new a.W[nArray[n3]];
            am.var_a_bH_arr_a[n3] = bH2;
            ++n3;
        }
        int[] nArray2 = new int[3];
        al.e.clear();
        n2 = 0;
        while (n2 < W.u.length) {
            String[] stringArray = W.u[n2];
            int n5 = q_0.b(stringArray[0], 0);
            if (n5 >= 0 && n5 <= 2) {
                a.W w = new a.W();
                w.K = (byte)q_0.b(stringArray[1], 0);
                w.H = stringArray[2];
                w.gD = q_0.b(stringArray[3], 0);
                w.gE = q_0.b(stringArray[4], 0);
                w.gF = q_0.b(stringArray[5], 0);
                w.gG = q_0.b(stringArray[6], 0);
                w.I = stringArray[7];
                w.l = new String[]{stringArray[7]};
                w.b = q_0.a(stringArray[9], w);
                int n6 = n5;
                int n7 = nArray2[n6];
                nArray2[n6] = n7 + 1;
                am.var_a_bH_arr_a[n5].a[n7] = w;
            }
            ++n2;
        }
        gy = true;
        System.out.println(">>>> OFFLINE: loaded " + al.e.size() + " real skill templates");
    }

    private static aK[] a(String string, a.W w) {
        String string2 = q_0.e(string);
        int n2 = 0;
        int n3 = 0;
        while ((n3 = string2.indexOf(123, n3)) >= 0) {
            ++n2;
            ++n3;
        }
        aK[] aKArray = new aK[n2];
        int n4 = 0;
        int n5 = 0;
        while (n5 < n2) {
            int n6 = string2.indexOf(123, n4);
            int n7 = string2.indexOf(125, n6 + 1);
            if (n6 < 0 || n7 < 0) break;
            String string3 = string2.substring(n6 + 1, n7);
            aK aK2 = new aK();
            aK2.a = w;
            aK2.Q = (short)q_0.a(string3, "id", -1);
            aK2.og = q_0.a(string3, "point", n5 + 1);
            aK2.ay = q_0.a(string3, "power_require", 0L);
            aK2.ok = q_0.a(string3, "mana_use", 0);
            aK2.oh = q_0.a(string3, "cool_down", 500);
            aK2.oi = q_0.a(string3, "dx", 0);
            aK2.oj = q_0.a(string3, "dy", 0);
            aK2.R = (short)q_0.a(string3, "damage", 0);
            aK2.gZ = "";
            aKArray[n5] = aK2;
            if (aK2.Q >= 0) {
                al.b(aK2);
            }
            n4 = n7 + 1;
            ++n5;
        }
        return aKArray;
    }

    private static String e(String string) {
        StringBuffer stringBuffer = new StringBuffer(string.length());
        int n2 = 0;
        while (n2 < string.length()) {
            char c2 = string.charAt(n2);
            if (c2 != '\\' && c2 != '\"') {
                stringBuffer.append(c2);
            }
            ++n2;
        }
        return stringBuffer.toString();
    }

    private static int a(String string, String string2, int n2) {
        long l2 = q_0.a(string, string2, (long)n2);
        if (l2 > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        if (l2 < Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        return (int)l2;
    }

    private static long a(String string, String string2, long l2) {
        int n2 = string.indexOf(String.valueOf(string2) + ":");
        if (n2 < 0) {
            return l2;
        }
        int n3 = n2 += string2.length() + 1;
        while (n3 < string.length()) {
            char c2 = string.charAt(n3);
            if ((c2 < '0' || c2 > '9') && c2 != '-') break;
            ++n3;
        }
        try {
            return Long.parseLong(string.substring(n2, n3));
        }
        catch (Exception exception) {
            return l2;
        }
    }

    private static int b(String string, int n2) {
        return d_0.b(string, n2);
    }
}


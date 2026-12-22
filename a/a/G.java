/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.a.d_0;
import a.a.a.e_0;
import a.am;
import a.at;
import a.az_0;

public final class G {
    private static boolean gy;

    private G() {
    }

    public static void gc() {
        int n2;
        String[] stringArray;
        int n3;
        String[][] stringArray2;
        if (gy) {
            return;
        }
        String[][][] stringArray3 = e_0.b;
        int n4 = -1;
        int n5 = 0;
        while (n5 < stringArray3.length) {
            stringArray2 = stringArray3[n5];
            n3 = 0;
            while (n3 < stringArray2.length) {
                stringArray = stringArray2[n3];
                if (stringArray != null && stringArray.length >= 3 && (n2 = d_0.b(stringArray[0], -1)) > n4) {
                    n4 = n2;
                }
                ++n3;
            }
            ++n5;
        }
        if (n4 < 0) {
            am.var_a_az_0_arr_a = new az_0[0];
            gy = true;
            return;
        }
        am.var_a_az_0_arr_a = new az_0[n4 + 1];
        n5 = 0;
        while (n5 < stringArray3.length) {
            stringArray2 = stringArray3[n5];
            n3 = 0;
            while (n3 < stringArray2.length) {
                stringArray = stringArray2[n3];
                if (stringArray != null && stringArray.length >= 3) {
                    n2 = d_0.b(stringArray[0], -1);
                    int n6 = d_0.b(stringArray[1], -1);
                    if (n2 >= 0 && n2 < am.var_a_az_0_arr_a.length) {
                        az_0 az_02 = new az_0(n6);
                        if (az_02.a != null) {
                            int n7;
                            String string = stringArray[2];
                            int[] nArray = G.a(string);
                            int n8 = nArray.length / 3;
                            if (n8 < (n7 = az_02.a.length)) {
                                n7 = n8;
                            }
                            int n9 = 0;
                            while (n9 < n7) {
                                at at2 = new at();
                                at2.J = (short)nArray[n9 * 3];
                                at2.aq = (byte)nArray[n9 * 3 + 1];
                                at2.ar = (byte)nArray[n9 * 3 + 2];
                                az_02.a[n9] = at2;
                                ++n9;
                            }
                            am.var_a_az_0_arr_a[n2] = az_02;
                        }
                    }
                }
                ++n3;
            }
            ++n5;
        }
        gy = true;
        System.out.println(">>>> OFFLINE: NR_part loaded from Java data, count=" + am.var_a_az_0_arr_a.length);
    }

    private static int[] a(String string) {
        if (string == null) {
            return new int[0];
        }
        int[] nArray = new int[128];
        int n2 = 0;
        int n3 = 0;
        int n4 = 1;
        boolean bl2 = false;
        int n5 = 0;
        while (n5 < string.length()) {
            char c2 = string.charAt(n5);
            if (c2 == '-') {
                n4 = -1;
            } else if (c2 >= '0' && c2 <= '9') {
                if (n2 >= nArray.length) {
                    int[] nArray2 = new int[nArray.length * 2];
                    System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
                    nArray = nArray2;
                }
                if (!bl2) {
                    n3 = 0;
                    bl2 = true;
                }
                n3 = n3 * 10 + (c2 - 48);
            } else if (bl2) {
                nArray[n2++] = n3 * n4;
                n3 = 0;
                n4 = 1;
                bl2 = false;
            } else {
                n4 = 1;
            }
            ++n5;
        }
        if (bl2) {
            nArray[n2++] = n3 * n4;
        }
        int[] nArray3 = new int[n2];
        System.arraycopy(nArray, 0, nArray3, 0, n2);
        return nArray3;
    }
}


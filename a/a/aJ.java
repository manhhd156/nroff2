/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.H;
import a.a.a.A;
import a.a.a.B;
import a.a.a.d_0;
import a.a.a.z_0;
import a.a.e_0;
import a.a.r_0;
import a.a.x_0;
import a.ab;
import a.ai_0;
import a.ba;
import a.c_0;
import a.i_0;
import java.io.InputStream;
import patch.KKRBridge;
import patch.TB;
import patch.WukongMountain;
import patch.YardratRoamTravel;

public final class aJ {
    private static final int LI = 1;
    private static final int LJ = 2;
    private static final int LK = 192;
    private static final int[] en;
    private static final int[] dc;
    private static final int[] eo;
    private static final int[] ep;
    private static int Di;
    private static boolean hw;

    static {
        int[] nArray = new int[45];
        nArray[1] = 7;
        nArray[2] = 14;
        nArray[3] = 1;
        nArray[4] = 8;
        nArray[5] = 15;
        nArray[6] = 2;
        nArray[7] = 9;
        nArray[8] = 16;
        nArray[9] = 3;
        nArray[10] = 10;
        nArray[11] = 17;
        nArray[12] = 4;
        nArray[13] = 11;
        nArray[14] = 18;
        nArray[15] = 5;
        nArray[16] = 13;
        nArray[17] = 20;
        nArray[18] = 6;
        nArray[19] = 12;
        nArray[20] = 19;
        nArray[21] = 21;
        nArray[22] = 22;
        nArray[23] = 23;
        nArray[24] = 24;
        nArray[25] = 25;
        nArray[26] = 26;
        nArray[27] = 27;
        nArray[28] = 31;
        nArray[29] = 35;
        nArray[30] = 28;
        nArray[31] = 32;
        nArray[32] = 36;
        nArray[33] = 29;
        nArray[34] = 33;
        nArray[35] = 37;
        nArray[36] = 30;
        nArray[37] = 34;
        nArray[38] = 38;
        nArray[39] = 39;
        nArray[40] = 40;
        nArray[41] = 41;
        nArray[42] = 42;
        nArray[43] = 43;
        nArray[44] = 44;
        en = nArray;
        dc = new int[192];
        eo = new int[192];
        ep = new int[192];
    }

    private aJ() {
    }

    /*
     * Enabled aggressive block sorting
     */
    public static boolean a(ab item) {
        if (item == null) return false;
        if (item.a == null) {
            return false;
        }
        short s = item.a.aj;
        if (s >= 592 && s <= 594) {
            return true;
        }
        String string = item.a.hE;
        if (string != null) {
            if (string.indexOf("Yardrat") >= 0) return true;
        }
        String string2 = item.a.hF;
        if (string2 == null) return false;
        if (string2.indexOf("Yardrat") >= 0) return true;
        return false;
    }

    public static boolean by() {
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null || c_02.var_a_ab_arr_c == null) {
            return false;
        }
        int n2 = 0;
        while (n2 < c_02.var_a_ab_arr_c.length) {
            if (aJ.a(c_02.var_a_ab_arr_c[n2])) {
                return true;
            }
            ++n2;
        }
        return false;
    }

    public static void b(ab arg0) {
        String[] stringArray;
        if (!aJ.a(arg0) || !aJ.by()) {
            e_0.B("Y\u00eau c\u1ea7u trang b\u1ecb C\u1ea3i trang Yardrat");
            return;
        }
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        Di = 0;
        int n2 = 0;
        while (n2 < z_0.u.length) {
            int n3;
            stringArray = z_0.u[n2];
            if (stringArray != null && stringArray.length >= 13 && (n3 = d_0.b(stringArray[0], -1)) >= 0 && n3 != ba.pU && aJ.a(stringArray) && x_0.k(h, n3)) {
                int n4 = aJ.int_a(n3, stringArray[12]);
                if (n4 >= 0) {
                    aJ.n(n3, 1, n4);
                } else {
                    int n5 = aJ.d(stringArray[11]);
                    if (n5 >= 0) {
                        aJ.n(n3, 2, n5);
                    }
                }
            }
            ++n2;
        }
        aJ.addRoamTargets();
        if (Di <= 0) {
            e_0.B("Kh\u00f4ng c\u00f3 \u0111\u1ecba \u0111i\u1ec3m c\u00f3 th\u1ec3 d\u1ecbch chuy\u1ec3n");
            return;
        }
        aJ.kj();
        ai_0.var_a_aa_0_a.var_java_lang_String_arr_p = new String[Di];
        ai_0.var_a_aa_0_a.q = new String[Di];
        n2 = 0;
        while (n2 < Di) {
            String string;
            stringArray = d_0.a(z_0.u, dc[n2]);
            if (eo[n2] == 3) {
                string = "Tori-Bot";
            } else if (eo[n2] == 4) {
                string = "\u0110\u01b0\u1eddng T\u0103ng";
            } else {
                String string2 = string = eo[n2] == 1 ? d_0.a(B.u, ep[n2], 1) : d_0.a(A.u, ep[n2], 2);
            }
            if (string == null || string.length() == 0) {
                string = eo[n2] == 1 ? "NPC" : "Qu\u00e1i";
            }
            ai_0.var_a_aa_0_a.var_java_lang_String_arr_p[n2] = string;
            ai_0.var_a_aa_0_a.q[n2] = stringArray != null && stringArray.length > 1 ? stringArray[1] : "B\u1ea3n \u0111\u1ed3";
            ++n2;
        }
        hw = true;
        ai_0.var_a_aa_0_a.aW();
        ai_0.var_a_aa_0_a.bq();
    }

    public static boolean b(byte[] arg0) {
        int n2;
        if (!hw) {
            return false;
        }
        hw = false;
        if (!aJ.by()) {
            e_0.B("Y\u00eau c\u1ea7u trang b\u1ecb C\u1ea3i trang Yardrat");
            return true;
        }
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return true;
        }
        if (arg0 == null || arg0.length == 0) {
            e_0.B("Kh\u00f4ng th\u1ec3 th\u1ef1c hi\u1ec7n");
            return true;
        }
        int n3 = arg0[0] & 0xFF;
        if (n3 >= Di) {
            e_0.B("Kh\u00f4ng th\u1ec3 th\u1ef1c hi\u1ec7n");
            return true;
        }
        if (eo[n3] == 3) {
            YardratRoamTravel.go(3);
            return true;
        }
        if (eo[n3] == 4) {
            YardratRoamTravel.go(4);
            return true;
        }
        int n4 = dc[n3];
        String[] stringArray = d_0.a(z_0.u, n4);
        if (stringArray == null || !aJ.a(stringArray) || !x_0.k(h, n4)) {
            e_0.B("Kh\u00f4ng th\u1ec3 th\u1ef1c hi\u1ec7n");
            return true;
        }
        int[] nArray = aJ.a(stringArray, eo[n3], ep[n3]);
        if (nArray == null) {
            e_0.B("Kh\u00f4ng t\u00ecm th\u1ea5y m\u1ee5c ti\u00eau");
            return true;
        }
        int n5 = aJ.x(n4, nArray[0]);
        if (!KKRBridge.teleport(n4, n5, n2 = nArray[1])) {
            e_0.B("Kh\u00f4ng th\u1ec3 th\u1ef1c hi\u1ec7n");
        }
        return true;
    }

    static void hl() {
        hw = false;
        Di = 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    static boolean a(String[] arg0) {
        block6: {
            String string;
            int n2;
            block7: {
                if (arg0 == null || arg0.length < 13 || (n2 = d_0.b(arg0[0], -1)) < 0) {
                    return false;
                }
                if (d_0.b(arg0[5], 0) != 0) {
                    return false;
                }
                if (n2 >= 85 && n2 <= 91 || n2 >= 114 && n2 <= 120 || n2 >= 122 && n2 <= 124 || n2 >= 156 && n2 <= 160) break block6;
                if (n2 < 183) break block7;
                if (n2 <= 186) break block6;
            }
            if (n2 != 51 && n2 != 52 && n2 != 103 && n2 != 112 && n2 != 113 && n2 != 129 && n2 != 145 && n2 != 153 && n2 != 155 && n2 != 162 && n2 != 163 && n2 != 164 && n2 != 185 && n2 != 186 && ((string = arg0[1]) == null || string.indexOf("\u0110\u1ea1i h\u1ed9i v\u00f5 thu\u1eadt") < 0 && string.indexOf("V\u00f5 \u0111\u00e0i") < 0 && string.indexOf("\u0110\u1ea5u tr\u01b0\u1eddng") < 0)) {
                return true;
            }
        }
        return false;
    }

    private static void n(int n2, int n3, int n4) {
        aJ.dc[aJ.Di] = n2;
        aJ.eo[aJ.Di] = n3;
        aJ.ep[aJ.Di] = n4;
        ++Di;
    }

    private static int int_a(int arg0, String arg1) {
        int[][] nArray = aJ.int_arr_arr_a(arg1);
        int n2 = aJ.bj(arg0);
        if (n2 >= 0 && aJ.a(nArray, n2)) {
            return n2;
        }
        int n3 = 0;
        while (n3 < nArray.length) {
            int n4;
            String string;
            if (nArray[n3].length >= 3 && (string = d_0.a(B.u, n4 = nArray[n3][0], 1)) != null && string.length() > 0 && !aJ.boolean_a(n4, string)) {
                return n4;
            }
            ++n3;
        }
        return -1;
    }

    private static int bj(int arg0) {
        switch (arg0) {
            case 0: {
                return 7;
            }
            case 7: {
                return 8;
            }
            case 14: {
                return 9;
            }
            case 5: {
                return 13;
            }
            case 13: {
                return 14;
            }
            case 20: {
                return 15;
            }
        }
        return -1;
    }

    private static boolean a(int[][] arg0, int arg1) {
        int n2 = 0;
        while (n2 < arg0.length) {
            if (arg0[n2].length >= 3 && arg0[n2][0] == arg1) {
                return true;
            }
            ++n2;
        }
        return false;
    }

    private static boolean boolean_a(int arg0, String arg1) {
        if (arg0 == 3 || arg0 == 4 || arg0 == 5 || arg0 == 6 || arg0 == 24 || arg0 == 27 || arg0 == 50 || arg0 == 51 || arg0 == 66 || arg0 == 72 || arg0 == 77 || arg0 == 79 || arg0 == 82 || arg0 == 84) {
            return true;
        }
        return "Npc".equalsIgnoreCase(arg1) || "R\u01b0\u01a1ng \u0111\u1ed3".equals(arg1) || "Khu v\u1ef1c".equals(arg1);
    }

    private static void kj() {
        int n2 = 1;
        while (n2 < Di) {
            int n3 = dc[n2];
            int n4 = eo[n2];
            int n5 = ep[n2];
            int n6 = aJ.bk(n3);
            int n7 = n2 - 1;
            while (n7 >= 0 && aJ.bk(dc[n7]) > n6) {
                aJ.dc[n7 + 1] = dc[n7];
                aJ.eo[n7 + 1] = eo[n7];
                aJ.ep[n7 + 1] = ep[n7];
                --n7;
            }
            aJ.dc[n7 + 1] = n3;
            aJ.eo[n7 + 1] = n4;
            aJ.ep[n7 + 1] = n5;
            ++n2;
        }
    }

    private static int bk(int arg0) {
        int n2 = 0;
        while (n2 < en.length) {
            if (en[n2] == arg0) {
                return n2;
            }
            ++n2;
        }
        return en.length + 1000 + arg0;
    }

    private static int d(String arg0) {
        int[][] nArray = aJ.int_arr_arr_a(arg0);
        int n2 = -1;
        int n3 = 0;
        int n4 = 0;
        while (n4 < nArray.length) {
            if (nArray[n4].length >= 5) {
                int n5 = nArray[n4][0];
                int n6 = 0;
                String string = d_0.a(A.u, n5, 2);
                if (string != null && string.length() != 0) {
                    int n7 = 0;
                    while (n7 < nArray.length) {
                        if (nArray[n7].length >= 5 && nArray[n7][0] == n5) {
                            ++n6;
                        }
                        ++n7;
                    }
                    if (n6 > n3) {
                        n2 = n5;
                        n3 = n6;
                    }
                }
            }
            ++n4;
        }
        return n2;
    }

    private static int[] a(String[] arg0, int arg1, int arg2) {
        int[][] nArray = aJ.int_arr_arr_a(arg1 == 1 ? arg0[12] : arg0[11]);
        int n2 = 0;
        int n3 = 0;
        while (n3 < nArray.length) {
            if (nArray[n3].length >= (arg1 == 1 ? 3 : 5) && nArray[n3][0] == arg2) {
                ++n2;
            }
            ++n3;
        }
        if (n2 <= 0) {
            return null;
        }
        n3 = KKRBridge.random(n2);
        int n4 = 0;
        while (n4 < nArray.length) {
            if (nArray[n4].length >= (arg1 == 1 ? 3 : 5) && nArray[n4][0] == arg2 && n3-- == 0) {
                if (arg1 == 1) {
                    return new int[]{nArray[n4][1], nArray[n4][2]};
                }
                return new int[]{nArray[n4][3], nArray[n4][4]};
            }
            ++n4;
        }
        return null;
    }

    private static int x(int arg0, int arg1) {
        int n2 = KKRBridge.random(2) == 0 ? -28 : 28;
        int n3 = arg1 + n2;
        int n4 = aJ.y(arg0);
        if (n4 > 0) {
            if (n3 < 24) {
                n3 = arg1 + 28;
            }
            if (n3 > n4 - 24) {
                n3 = arg1 - 28;
            }
        }
        if (n3 < 24) {
            return 24;
        }
        return n3;
    }

    /*
     * Loose catch block
     */
    private static int y(int arg0) {
        int n2;
        InputStream inputStream;
        block17: {
            block15: {
                block16: {
                    inputStream = null;
                    inputStream = i_0.a("/mymap/" + arg0);
                    if (inputStream == null) {
                        inputStream = i_0.a("/map/tile_map_data/" + arg0);
                    }
                    if (inputStream != null) break block15;
                    if (inputStream == null) break block16;
                    try {
                        inputStream.close();
                    }
                    catch (Exception exception) {}
                }
                return -1;
            }
            n2 = inputStream.read() * 24;
            if (inputStream == null) break block17;
            try {
                inputStream.close();
            }
            catch (Exception exception) {}
        }
        return n2;
        catch (Exception exception) {
            block18: {
                try {
                    if (inputStream == null) break block18;
                }
                catch (Throwable throwable) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        }
                        catch (Exception exception2) {}
                    }
                    throw throwable;
                }
                try {
                    inputStream.close();
                }
                catch (Exception exception3) {}
            }
            return -1;
        }
    }

    private static int[][] int_arr_arr_a(String arg0) {
        if (arg0 == null || arg0.length() == 0) {
            return new int[0][];
        }
        int[][] nArrayArray = new int[16][];
        int n2 = 0;
        int n3 = 0;
        int n4 = -1;
        int n5 = 0;
        while (n5 < arg0.length()) {
            char c2 = arg0.charAt(n5);
            if (c2 == '[') {
                if (++n3 == 2) {
                    n4 = n5 + 1;
                }
            } else if (c2 == ']') {
                if (n3 == 2 && n4 >= 0) {
                    int[] nArray = aJ.int_arr_a(arg0.substring(n4, n5));
                    if (n2 >= nArrayArray.length) {
                        int[][] nArrayArray2 = new int[nArrayArray.length * 2][];
                        System.arraycopy(nArrayArray, 0, nArrayArray2, 0, nArrayArray.length);
                        nArrayArray = nArrayArray2;
                    }
                    nArrayArray[n2++] = nArray;
                    n4 = -1;
                }
                --n3;
            }
            ++n5;
        }
        int[][] nArrayArray3 = new int[n2][];
        System.arraycopy(nArrayArray, 0, nArrayArray3, 0, n2);
        return nArrayArray3;
    }

    private static int[] int_arr_a(String arg0) {
        int[] nArray = new int[8];
        int n2 = 0;
        int n3 = 0;
        int n4 = 1;
        boolean bl2 = false;
        int n5 = 0;
        while (n5 <= arg0.length()) {
            int n6;
            int n7 = n6 = n5 < arg0.length() ? (int)arg0.charAt(n5) : 44;
            if (n6 == 45 && !bl2) {
                n4 = -1;
            } else if (n6 >= 48 && n6 <= 57) {
                n3 = n3 * 10 + (n6 - 48);
                bl2 = true;
            } else if (bl2) {
                if (n2 >= nArray.length) {
                    int[] nArray2 = new int[nArray.length * 2];
                    System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
                    nArray = nArray2;
                }
                nArray[n2++] = n3 * n4;
                n3 = 0;
                n4 = 1;
                bl2 = false;
            }
            ++n5;
        }
        int[] nArray3 = new int[n2];
        System.arraycopy(nArray, 0, nArray3, 0, n2);
        return nArray3;
    }

    private static void addRoamTargets() {
        int n2;
        int n3 = TB.currentMap();
        if (n3 >= 0 && n3 <= 20) {
            aJ.n(n3, 3, 74);
        }
        if ((n2 = WukongMountain.currentRoamMap()) >= 0 && n2 <= 20 && n2 != n3) {
            aJ.n(n2, 4, 49);
        }
    }
}


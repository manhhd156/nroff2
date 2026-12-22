/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.H;
import a.a.Z;
import a.a.a.U;
import a.a.a.d_0;
import a.a.a.x_0;
import a.a.e_0;
import a.a.g_0;
import a.a.j_0;
import a.a.p_0;
import a.a.q_0;
import a.a.r_0;
import a.a.w_0;
import a.a.x;
import a.a.y;
import a.aA;
import a.aa_0;
import a.ab;
import a.ai_0;
import a.am;
import a.bK;
import a.bW;
import a.c_0;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import patch.CL;
import patch.MasterCostumeBonus;
import patch.MasterCostumeOwnership;
import patch.MidAutumnCarrotShop;
import patch.PlantInvasionQuest;

public final class O {
    private static final int zq = 10000;
    private static final int zr = 99;
    private static final int[][] H = new int[][]{{220, 221, 222, 223, 224, 225, 226, 987, 1423, 1438, 1439}, {441, 442, 443, 444, 445, 446, 447, 1416, 1417, 1418, 1419, 1420, 1421, 1422, 1426, 1427, 1428, 1429, 1430, 1431, 1432, 1433, 1434}, {14, 15, 16, 17, 18, 19, 20}};
    private static final String[] aC = new String[]{"C\u01b0\u1eddng<>ho\u00e1", "Sao<>pha l\u00ea", "Ng\u1ecdc<>R\u1ed3ng"};
    private static int zs = -1;
    private static boolean gO;

    private O() {
    }

    public static void gl() {
        y.fI();
        c_0 c_02 = c_0.a_c_0_a();
        c_02.var_a_ab_arr_arr_a = new ab[H.length][];
        boolean bl2 = ai_0.jZ > 2 * aa_0.id;
        ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e = new String[H.length + (bl2 ? 0 : 1)][2];
        if (!bl2) {
            ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e[O.H.length] = aA.Q;
        }
        int n2 = 0;
        while (n2 < H.length) {
            int n3 = aC[n2].indexOf("<>");
            ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e[n2][0] = aC[n2].substring(0, n3);
            ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e[n2][1] = aC[n2].substring(n3 + 2);
            int n4 = 0;
            int n5 = 0;
            while (n5 < H[n2].length) {
                if (bW.a((short)H[n2][n5]) != null) {
                    ++n4;
                }
                ++n5;
            }
            c_02.var_a_ab_arr_arr_a[n2] = new ab[n4];
            n5 = 0;
            int n6 = 0;
            while (n6 < H[n2].length) {
                int n7 = H[n2][n6];
                bK bK2 = bW.a((short)n7);
                if (bK2 != null) {
                    H[] hArray;
                    ab ab2 = new ab();
                    ab2.a = bK2;
                    ab2.jk = 99;
                    ab2.jo = 0;
                    ab2.jq = 0;
                    int n8 = j_0.H(n7);
                    int n9 = j_0.I(n7);
                    if (n8 >= 0 && n9 > 0) {
                        H[] hArray2 = new H[1];
                        hArray = hArray2;
                        hArray2[0] = new H(n8, n9);
                    } else {
                        hArray = new H[]{};
                    }
                    ab2.b = hArray;
                    c_02.var_a_ab_arr_arr_a[n2][n5++] = ab2;
                }
                ++n6;
            }
            ++n2;
        }
        zs = 10000;
        gO = false;
        aa_0.var_java_lang_String_W = aA.fc;
        O.au(0);
        ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_arr_a[1] = ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e;
        ai_0.var_a_aa_0_a.r(0);
        ai_0.var_a_aa_0_a.bq();
        System.out.println(">>>> OFFLINE CHEAT SHOP: upgrade items opened");
    }

    public static void ap(int n2) {
        if (n2 == 25) {
            O.gm();
            return;
        }
        y.fI();
        gO = false;
        int n3 = 0;
        int n4 = 0;
        while (n4 < x_0.u.length) {
            if (d_0.b(x_0.u[n4][1], -1) == n2) {
                ++n3;
            }
            ++n4;
        }
        if (n3 == 0) {
            Z.B("C\u1eeda h\u00e0ng\nHi\u1ec7n ch\u01b0a c\u00f3 m\u1eb7t h\u00e0ng offline.");
            return;
        }
        c_0 c_02 = c_0.a_c_0_a();
        c_02.var_a_ab_arr_arr_a = new ab[n3][];
        boolean bl2 = ai_0.jZ > 2 * aa_0.id;
        ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e = new String[n3 + (bl2 ? 0 : 1)][2];
        if (!bl2) {
            ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e[n3] = aA.Q;
        }
        int n5 = 0;
        int n6 = 0;
        while (n6 < x_0.u.length) {
            String[] stringArray = x_0.u[n6];
            if (d_0.b(stringArray[1], -1) == n2) {
                int n7 = d_0.b(stringArray[0], -1);
                String string = stringArray[2];
                int n8 = string.indexOf("<>");
                if (n8 >= 0) {
                    ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e[n5][0] = string.substring(0, n8);
                    ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e[n5][1] = string.substring(n8 + 2);
                } else {
                    ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e[n5][0] = string;
                    ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e[n5][1] = "";
                }
                a.a.H h = r_0.a().var_a_a_H_b;
                int n9 = O.b(n7, h);
                c_02.var_a_ab_arr_arr_a[n5] = new ab[n9];
                int n10 = 0;
                int n11 = 0;
                while (n11 < a.a.a.w_0.u.length) {
                    int n12;
                    String[] stringArray2 = a.a.a.w_0.u[n11];
                    if (d_0.b(stringArray2[1], -1) == n7 && d_0.b(stringArray2[4], 0) != 0 && (n12 = d_0.b(stringArray2[2], -1)) >= 0 && bW.a((short)n12) != null && O.b(n7, n12, h)) {
                        int n13;
                        ab ab2 = new ab();
                        ab2.a = bW.a((short)n12);
                        int n14 = d_0.b(stringArray2[6], 0);
                        int n15 = d_0.b(stringArray2[5], 0);
                        ab2.jo = n15 == 0 ? n14 : 0;
                        ab2.jq = n15 == 0 ? 0 : n14;
                        ab2.bW = d_0.b(stringArray2[3], 0) != 0;
                        O.a(ab2, d_0.b(stringArray2[0], -1));
                        MasterCostumeBonus.configurePreview(ab2, n12);
                        if (ab2.a.aK == 5) {
                            ab2.g(y.a(n12), y.b(n12), y.c(n12), -1);
                        }
                        if (O.I(n2) && ab2.a != null && ab2.a.aK == 13 && (n13 = x.int_g(h, n12)) > 0) {
                            int n16;
                            int n17 = n13 >= 1440 ? 63 : (n16 = n13 >= 60 ? 64 : 65);
                            int n18 = n13 >= 1440 ? n13 / 1440 : (n13 >= 60 ? n13 / 60 : n13);
                            ab2.b = new H[]{new H(n16, n18)};
                        }
                        c_02.var_a_ab_arr_arr_a[n5][n10++] = ab2;
                    }
                    ++n11;
                }
                ++n5;
            }
            ++n6;
        }
        zs = n2;
        O.au(0);
        ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_arr_a[1] = ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e;
        ai_0.var_a_aa_0_a.r(0);
        ai_0.var_a_aa_0_a.bq();
        System.out.println(">>>> OFFLINE SHOP: native UI opened shop=" + n2 + " tabs=" + n3);
    }

    public static void gm() {
        y.fI();
        q_0.fI();
        a.a.H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        int[] nArray = new int[]{10, 11, 12};
        String[] stringArray = new String[]{"S\u00e1ch<>V\u00f5", "S\u00e1ch<>Ch\u01b0\u1edfng", "S\u00e1ch<>\u0110\u1eb7c bi\u1ec7t"};
        c_0 c_02 = c_0.a_c_0_a();
        c_02.var_a_ab_arr_arr_a = new ab[nArray.length][];
        boolean bl2 = ai_0.jZ > 2 * aa_0.id;
        ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e = new String[nArray.length + (bl2 ? 0 : 1)][2];
        if (!bl2) {
            ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e[nArray.length] = aA.Q;
        }
        int n2 = 0;
        while (n2 < nArray.length) {
            int n3 = stringArray[n2].indexOf("<>");
            ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e[n2][0] = stringArray[n2].substring(0, n3);
            ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e[n2][1] = stringArray[n2].substring(n3 + 2);
            int n4 = O.a(nArray[n2], h);
            c_02.var_a_ab_arr_arr_a[n2] = new ab[n4];
            int n5 = 0;
            int n6 = 0;
            while (n6 < a.a.a.w_0.u.length) {
                int n7;
                String[] stringArray2 = a.a.a.w_0.u[n6];
                if (d_0.b(stringArray2[1], -1) == nArray[n2] && d_0.b(stringArray2[4], 0) != 0 && p_0.a(n7 = d_0.b(stringArray2[2], -1), h)) {
                    ab ab2 = new ab();
                    ab2.a = bW.a((short)n7);
                    ab2.M = p_0.long_a(n7);
                    ab2.b = new H[0];
                    c_02.var_a_ab_arr_arr_a[n2][n5++] = ab2;
                }
                ++n6;
            }
            ++n2;
        }
        zs = 25;
        gO = false;
        aa_0.var_java_lang_String_W = aA.fd;
        O.au(1);
        ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_arr_a[1] = ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e;
        ai_0.var_a_aa_0_a.r(1);
        ai_0.var_a_aa_0_a.bq();
        System.out.println(">>>> OFFLINE SKILL: native type-1 shop opened");
    }

    private static int a(int n2, a.a.H h) {
        int n3 = 0;
        int n4 = 0;
        while (n4 < a.a.a.w_0.u.length) {
            String[] stringArray = a.a.a.w_0.u[n4];
            if (d_0.b(stringArray[1], -1) == n2 && d_0.b(stringArray[4], 0) != 0 && p_0.a(d_0.b(stringArray[2], -1), h)) {
                ++n3;
            }
            ++n4;
        }
        return n3;
    }

    public static boolean x(byte[] byArray) {
        int n2;
        w_0 w_02;
        a.a.H h;
        int n3;
        block44: {
            int n4;
            int n5;
            block43: {
                block42: {
                    block41: {
                        block38: {
                            int n6;
                            block40: {
                                block39: {
                                    block36: {
                                        short s;
                                        block37: {
                                            block33: {
                                                w_0[] w_0Array;
                                                boolean bl2;
                                                block35: {
                                                    block34: {
                                                        int n7;
                                                        String[] stringArray;
                                                        block32: {
                                                            block31: {
                                                                if (zs < 0) {
                                                                    return false;
                                                                }
                                                                try {
                                                                    DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                                                                    n5 = dataInputStream.readUnsignedByte();
                                                                    n3 = dataInputStream.readUnsignedShort();
                                                                    if (zs == 10000) {
                                                                        return O.G(n3);
                                                                    }
                                                                    if (zs == 25) {
                                                                        return p_0.L(n3);
                                                                    }
                                                                    if (n5 == 1) {
                                                                        ai_0.cy();
                                                                    }
                                                                    if (gO) {
                                                                        return O.j(n3, n5);
                                                                    }
                                                                    stringArray = O.d(n3, n5);
                                                                    if (stringArray != null) break block31;
                                                                    return false;
                                                                }
                                                                catch (Exception exception) {
                                                                    System.out.println(">> OFFLINE SHOP: unreadable purchase");
                                                                    return false;
                                                                }
                                                            }
                                                            h = r_0.a().var_a_a_H_b;
                                                            if (h != null) break block32;
                                                            return false;
                                                        }
                                                        w_02 = O.a(n3, d_0.b(stringArray[0], -1));
                                                        n4 = d_0.b(stringArray[6], 0);
                                                        if (zs != 22 || n3 != 517 && n3 != 518) break block33;
                                                        bl2 = n3 == 517;
                                                        w_0Array = bl2 ? h.e : h.f;
                                                        int n8 = n7 = bl2 ? 80 : 100;
                                                        if (w_0Array.length < n7) break block34;
                                                        e_0.B(bl2 ? "H\u00e0nh trang c\u1ee7a b\u1ea1n \u0111\u00e3 \u0111\u1ea1t t\u1ed1i \u0111a" : "R\u01b0\u01a1ng \u0111\u1ed3 c\u1ee7a b\u1ea1n \u0111\u00e3 \u0111\u1ea1t t\u1ed1i \u0111a");
                                                        return true;
                                                    }
                                                    if (O.a(n5, n4, h)) break block35;
                                                    return true;
                                                }
                                                w_0[] w_0Array2 = O.a(w_0Array);
                                                if (bl2) {
                                                    h.e = w_0Array2;
                                                } else {
                                                    h.f = w_0Array2;
                                                }
                                                x.b(h, true);
                                                e_0.B(bl2 ? "H\u00e0nh trang c\u1ee7a b\u1ea1n \u0111\u00e3 \u0111\u01b0\u1ee3c m\u1edf r\u1ed9ng th\u00eam 1 \u00f4" : "R\u01b0\u01a1ng \u0111\u1ed3 c\u1ee7a b\u1ea1n \u0111\u00e3 \u0111\u01b0\u1ee3c m\u1edf r\u1ed9ng th\u00eam 1 \u00f4");
                                                return true;
                                            }
                                            if (zs != 5) break block36;
                                            s = y.a(n3);
                                            if (s >= 0) break block37;
                                            e_0.B("Ki\u1ec3u t\u00f3c kh\u00f4ng h\u1ee3p l\u1ec7");
                                            return true;
                                        }
                                        h.xu = s;
                                        x.b(h, true);
                                        e_0.B("\u0110\u1ed5i ki\u1ec3u t\u00f3c th\u00e0nh c\u00f4ng");
                                        return true;
                                    }
                                    if (zs != 30) break block38;
                                    n6 = g_0.a(h.e, w_02);
                                    if (n6 < 0) {
                                        n6 = O.int_i(h, 459);
                                    }
                                    if (n6 >= 0) break block39;
                                    e_0.B("T\u00fai \u0111\u1ed3 \u0111\u00e3 \u0111\u1ea7y");
                                    return true;
                                }
                                if (O.boolean_i(h, 459)) break block40;
                                e_0.B("B\u1ea1n kh\u00f4ng c\u00f3 phi\u1ebfu gi\u1ea3m gi\u00e1!");
                                return true;
                            }
                            if (h.e[n6] != null && !h.e[n6].av()) {
                                h.e[n6].xh += w_02.xh;
                            } else {
                                h.e[n6] = w_02;
                            }
                            x.b(h, true);
                            e_0.B("\u0110\u1ed5i th\u00e0nh c\u00f4ng " + bW.a((short)((short)n3)).hE);
                            return true;
                        }
                        if (n3 != 453) break block41;
                        if (O.a(n5, n4, h)) {
                            h.gK = true;
                            x.b(h, true);
                            e_0.B("\u0110\u00e3 mua Chi\u1ebfn thuy\u1ec1n Tennis");
                        }
                        return true;
                    }
                    bK bK2 = bW.a((short)n3);
                    if (bK2 == null || bK2.aK != 13) break block42;
                    int n9 = O.U(zs);
                    if (O.a(n5, n4, h)) {
                        h.x(n3, n9);
                        x.e(h, n3, n9);
                        x.x(h);
                        x.b(h, true);
                        r_0.a().fL();
                        e_0.B("\u0110\u00e3 s\u1eed d\u1ee5ng " + bK2.hE + " (" + n9 / 60 + " gi\u1edd)");
                        O.ap(zs);
                    }
                    return true;
                }
                n2 = g_0.a(h.e, w_02);
                if (n2 >= 0) break block43;
                e_0.B("T\u00fai \u0111\u1ed3 \u0111\u00e3 \u0111\u1ea7y");
                return true;
            }
            if (!CL.checkDestroyTicket(zs, n3, h)) {
                return true;
            }
            if (O.a(n5, n4, h)) break block44;
            return true;
        }
        CL.consumeTicketIfDestroy(zs, n3, h);
        CL.randomizeDestroyStatsAtPurchase(zs, n3, w_02);
        if (h.e[n2] != null && !h.e[n2].av()) {
            h.e[n2].xh += w_02.xh;
        } else {
            h.e[n2] = w_02;
        }
        x.b(h, true);
        int n10 = zs;
        int n11 = n3;
        PlantInvasionQuest.onShopPurchase(n10, n11);
        MasterCostumeOwnership.onShopPurchase(n10, n11);
        e_0.B("\u0110\u00e3 mua " + bW.a((short)((short)n3)).hE);
        return true;
    }

    private static boolean G(int n2) {
        if (!O.H(n2)) {
            return true;
        }
        a.a.H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return true;
        }
        w_0 w_02 = w_0.b(n2, 99, -1, 0);
        j_0.void_a(w_02);
        if (!w_02.aw()) {
            e_0.B("V\u1eadt ph\u1ea9m n\u00e0y kh\u00f4ng h\u1ed7 tr\u1ee3 g\u1ed9p 99");
            return true;
        }
        int n3 = -1;
        int n4 = 0;
        while (n4 < h.e.length) {
            w_0 w_03 = h.e[n4];
            if (w_03 != null && !w_03.av() && w_03.cG == w_02.cG && O.a(w_03, w_02) && w_03.xh <= 2147483548) {
                n3 = n4;
                break;
            }
            ++n4;
        }
        if (n3 < 0) {
            n4 = 0;
            while (n4 < h.e.length) {
                if (h.e[n4] == null || h.e[n4].av()) {
                    n3 = n4;
                    break;
                }
                ++n4;
            }
        }
        if (n3 < 0) {
            e_0.B("H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y");
            return true;
        }
        if (h.e[n3] != null && !h.e[n3].av()) {
            h.e[n3].xh += 99;
        } else {
            h.e[n3] = w_02;
        }
        x.b(h, true);
        r_0.a().fL();
        bK bK2 = bW.a((short)n2);
        e_0.B("\u0110\u00e3 nh\u1eadn 99 " + (bK2 == null ? "v\u1eadt ph\u1ea9m" : bK2.hE));
        return true;
    }

    private static boolean H(int n2) {
        int n3 = 0;
        while (n3 < H.length) {
            int n4 = 0;
            while (n4 < H[n3].length) {
                if (H[n3][n4] == n2) {
                    return true;
                }
                ++n4;
            }
            ++n3;
        }
        return false;
    }

    private static boolean a(w_0 w_02, w_0 w_03) {
        w_02.fU();
        w_03.fU();
        if (w_02.xk != w_03.xk) {
            return false;
        }
        int n2 = 0;
        while (n2 < w_02.xk) {
            if (w_02.cE[n2] != w_03.cE[n2] || w_02.cF[n2] != w_03.cF[n2]) {
                return false;
            }
            ++n2;
        }
        return true;
    }

    private static int U(int n2) {
        if (n2 == 7) {
            return 480;
        }
        if (n2 == 8) {
            return 43200;
        }
        return 60;
    }

    private static boolean I(int n2) {
        return n2 == 6 || n2 == 7 || n2 == 8;
    }

    private static boolean a(int n2, int n3, a.a.H h) {
        if (MidAutumnCarrotShop.takeNativePaymentBypass()) {
            return true;
        }
        if (n2 == 0) {
            if (h.bS < (long)n3) {
                e_0.B("Kh\u00f4ng \u0111\u1ee7 v\u00e0ng");
                return false;
            }
            h.bS -= (long)n3;
            c_0.a_c_0_a().var_long_l = h.bS;
            c_0.a_c_0_a().var_java_lang_String_e = String.valueOf(h.bS);
        } else if (n2 == 3) {
            if (h.xw < n3) {
                e_0.B("Kh\u00f4ng \u0111\u1ee7 h\u1ed3ng ng\u1ecdc");
                return false;
            }
            h.xw -= n3;
            c_0.a_c_0_a().var_int_V = h.xw;
        } else {
            if (h.xv < n3) {
                e_0.B("Kh\u00f4ng \u0111\u1ee7 ng\u1ecdc");
                return false;
            }
            h.xv -= n3;
            c_0.a_c_0_a().var_int_U = h.xv;
        }
        return true;
    }

    private static int b(int n2, a.a.H h) {
        int n3 = 0;
        int n4 = 0;
        while (n4 < a.a.a.w_0.u.length) {
            String[] stringArray = a.a.a.w_0.u[n4];
            int n5 = d_0.b(stringArray[2], -1);
            if (d_0.b(stringArray[1], -1) == n2 && d_0.b(stringArray[4], 0) != 0 && n5 >= 0 && bW.a((short)n5) != null && O.b(n2, n5, h)) {
                ++n3;
            }
            ++n4;
        }
        return n3;
    }

    private static boolean b(int n2, int n3, a.a.H h) {
        if (n2 != 10 && n2 != 11 && n2 != 12 && n2 != 13 && n2 != 17 && n2 != 19) {
            return true;
        }
        int n4 = U.ab(n3);
        if (n4 < 0) {
            return true;
        }
        if (n4 != O.C() && n4 != 3) {
            return false;
        }
        return !O.J(n3) || n3 == O.D();
    }

    private static boolean boolean_i(a.a.H h, int n2) {
        int n3 = 0;
        while (n3 < h.e.length) {
            w_0 w_02 = h.e[n3];
            if (w_02 != null && !w_02.av() && w_02.cG == n2) {
                --w_02.xh;
                if (w_02.xh <= 0) {
                    h.e[n3] = null;
                }
                return true;
            }
            ++n3;
        }
        return false;
    }

    private static int int_i(a.a.H h, int n2) {
        int n3 = 0;
        while (n3 < h.e.length) {
            w_0 w_02 = h.e[n3];
            if (w_02 != null && !w_02.av() && w_02.cG == n2 && w_02.xh == 1) {
                return n3;
            }
            ++n3;
        }
        return -1;
    }

    private static w_0[] a(w_0[] w_0Array) {
        w_0[] w_0Array2 = new w_0[w_0Array.length + 1];
        int n2 = 0;
        while (n2 < w_0Array.length) {
            w_0Array2[n2] = w_0Array[n2];
            ++n2;
        }
        w_0Array2[w_0Array.length] = w_0.a();
        return w_0Array2;
    }

    private static int C() {
        a.a.H h = r_0.a().var_a_a_H_b;
        return h == null ? (byte)0 : h.aX;
    }

    private static boolean J(int n2) {
        return n2 >= 293 && n2 <= 299 || n2 == 596 || n2 == 597 || n2 == 598;
    }

    private static int D() {
        int n2;
        a.a.H h = r_0.a().var_a_a_H_b;
        int n3 = n2 = h == null ? 0 : h.aY;
        if (n2 < 1) {
            return -1;
        }
        if (n2 > 10) {
            n2 = 10;
        }
        int[] nArray = new int[]{293, 294, 295, 296, 297, 298, 299, 596, 597, 598};
        return nArray[n2 == 10 ? 9 : n2];
    }

    private static String[] d(int n2, int n3) {
        int n4 = 0;
        while (n4 < a.a.a.w_0.u.length) {
            String[] stringArray = a.a.a.w_0.u[n4];
            if (O.K(d_0.b(stringArray[1], -1)) && d_0.b(stringArray[2], -1) == n2 && d_0.b(stringArray[5], 0) == n3 && d_0.b(stringArray[4], 0) != 0 && O.b(d_0.b(stringArray[1], -1), n2, r_0.a().var_a_a_H_b)) {
                return MasterCostumeBonus.filterPurchaseRow(stringArray, n2);
            }
            ++n4;
        }
        return MasterCostumeBonus.filterPurchaseRow(null, n2);
    }

    private static boolean K(int n2) {
        int n3 = 0;
        while (n3 < x_0.u.length) {
            String[] stringArray = x_0.u[n3];
            if (d_0.b(stringArray[0], -1) == n2 && d_0.b(stringArray[1], -1) == zs) {
                return true;
            }
            ++n3;
        }
        return false;
    }

    public static boolean aA() {
        return zs >= 0;
    }

    public static boolean j(a.a.H h) {
        if (h == null) {
            return false;
        }
        int n2 = 0;
        while (n2 < h.g.length) {
            if (h.g[n2] != null && !h.g[n2].av()) {
                return true;
            }
            ++n2;
        }
        return false;
    }

    public static void a(a.a.H h, w_0 w_02) {
        if (h == null || w_02 == null || w_02.av()) {
            return;
        }
        int n2 = -1;
        int n3 = 0;
        while (n3 < h.g.length) {
            if (h.g[n3] == null || h.g[n3].av()) {
                n2 = n3;
                break;
            }
            ++n3;
        }
        if (n2 < 0) {
            n3 = 1;
            while (n3 < h.g.length) {
                h.g[n3 - 1] = h.g[n3];
                ++n3;
            }
            n2 = h.g.length - 1;
        }
        h.g[n2] = w_02.b();
    }

    public static void gn() {
        String[][] stringArrayArray;
        boolean bl2;
        a.a.H h = r_0.a().var_a_a_H_b;
        if (!O.j(h)) {
            e_0.B("Ch\u01b0a c\u00f3 v\u1eadt ph\u1ea9m \u0111\u00e3 b\u00e1n");
            return;
        }
        y.fI();
        int n2 = 0;
        int n3 = 0;
        while (n3 < h.g.length) {
            if (h.g[n3] != null && !h.g[n3].av() && bW.a((short)h.g[n3].cG) != null) {
                ++n2;
            }
            ++n3;
        }
        c_0 c_02 = c_0.a_c_0_a();
        c_02.var_a_ab_arr_arr_a = new ab[1][];
        c_02.var_a_ab_arr_arr_a[0] = new ab[n2];
        boolean bl3 = bl2 = ai_0.jZ > 2 * aa_0.id;
        if (bl2) {
            String[][] stringArrayArray2 = new String[1][];
            stringArrayArray = stringArrayArray2;
            stringArrayArray2[0] = new String[]{"Mua l\u1ea1i", ""};
        } else {
            String[][] stringArrayArray3 = new String[2][];
            stringArrayArray3[0] = new String[]{"Mua l\u1ea1i", ""};
            stringArrayArray = stringArrayArray3;
            stringArrayArray3[1] = aA.Q;
        }
        ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e = stringArrayArray;
        int n4 = 0;
        int n5 = 0;
        while (n5 < h.g.length) {
            w_0 w_02 = h.g[n5];
            if (w_02 != null && !w_02.av() && bW.a((short)w_02.cG) != null) {
                ab ab2 = new ab();
                ab2.a = bW.a((short)w_02.cG);
                ab2.jk = w_02.xh;
                long l2 = O.b(w_02);
                ab2.jo = l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
                O.a(ab2, w_02);
                c_02.var_a_ab_arr_arr_a[0][n4++] = ab2;
            }
            ++n5;
        }
        zs = -2;
        gO = true;
        O.au(0);
        ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_arr_a[1] = ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e;
        ai_0.var_a_aa_0_a.r(0);
        ai_0.var_a_aa_0_a.bq();
        System.out.println(">>>> OFFLINE SHOP: buyback UI items=" + n2);
    }

    private static void au(int n2) {
        aa_0 aa_02;
        if (ai_0.jZ <= 2 * aa_0.id) {
            return;
        }
        ai_0.var_a_aa_0_b = aa_02 = new aa_0();
        if (n2 == 2) {
            aa_02.aZ();
        } else {
            aa_02.var_java_lang_String_arr_arr_arr_a[7] = new String[][]{{""}};
            aa_02.bb();
        }
        aa_02.bq();
    }

    private static boolean j(int n2, int n3) {
        a.a.H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return false;
        }
        int n4 = -1;
        int n5 = 0;
        while (n5 < h.g.length) {
            w_0 w_02 = h.g[n5];
            if (w_02 != null && !w_02.av() && w_02.cG == n2) {
                n4 = n5;
                break;
            }
            ++n5;
        }
        if (n4 < 0) {
            return true;
        }
        w_0 w_03 = h.g[n4];
        int n6 = g_0.a(h.e, w_03);
        if (n6 < 0) {
            e_0.B("T\u00fai \u0111\u1ed3 \u0111\u00e3 \u0111\u1ea7y");
            return true;
        }
        long l2 = O.b(w_03);
        if (n3 != 0 || h.bS < l2) {
            e_0.B("Kh\u00f4ng \u0111\u1ee7 v\u00e0ng");
            return true;
        }
        h.bS -= l2;
        c_0.a_c_0_a().var_long_l = h.bS;
        c_0.a_c_0_a().var_java_lang_String_e = String.valueOf(h.bS);
        if (h.e[n6] != null && !h.e[n6].av()) {
            h.e[n6].xh += w_03.xh;
        } else {
            h.e[n6] = w_03.b();
        }
        int n7 = n4 + 1;
        while (n7 < h.g.length) {
            h.g[n7 - 1] = h.g[n7];
            ++n7;
        }
        h.g[h.g.length - 1] = w_0.a();
        x.b(h, true);
        e_0.B("\u0110\u00e3 mua l\u1ea1i v\u1eadt ph\u1ea9m");
        if (O.j(h)) {
            O.gn();
        }
        return true;
    }

    private static long b(w_0 w_02) {
        long l2 = (long)y.S(w_02.cG) / 2L;
        if (l2 <= 0L) {
            l2 = (long)w_02.xh * 100L;
        }
        return l2;
    }

    private static void a(ab ab2, w_0 w_02) {
        int n2;
        w_02.fU();
        int n3 = 0;
        int n4 = 0;
        while (n4 < w_02.xk) {
            n2 = w_02.cE[n4];
            if (am.a_am_a().var_a_bu_0_arr_a != null && n2 >= 0 && n2 < am.a_am_a().var_a_bu_0_arr_a.length && am.a_am_a().var_a_bu_0_arr_a[n2] != null) {
                ++n3;
            }
            ++n4;
        }
        ab2.b = new H[n3];
        n4 = 0;
        n2 = 0;
        while (n2 < w_02.xk) {
            int n5 = w_02.cE[n2];
            if (am.a_am_a().var_a_bu_0_arr_a != null && n5 >= 0 && n5 < am.a_am_a().var_a_bu_0_arr_a.length && am.a_am_a().var_a_bu_0_arr_a[n5] != null) {
                H h = new H();
                h.a = am.a_am_a().var_a_bu_0_arr_a[n5];
                h.fq = w_02.cF[n2];
                ab2.b[n4++] = h;
            }
            ++n2;
        }
    }

    private static void a(ab ab2, int n2) {
        int n3;
        String[] stringArray = O.d(n2);
        if (stringArray == null || stringArray.length < 11) {
            ab2.b = null;
            return;
        }
        String[] stringArray2 = O.a(stringArray[10], '\u0001');
        ab2.b = new H[stringArray2.length];
        int n4 = 0;
        int n5 = 0;
        while (n5 < stringArray2.length) {
            n3 = stringArray2[n5].indexOf(47);
            if (n3 >= 0) {
                int n6 = O.a(stringArray2[n5].substring(0, n3), -1);
                int n7 = O.a(stringArray2[n5].substring(n3 + 1), 0);
                if (n6 >= 0 && am.a_am_a().var_a_bu_0_arr_a != null && n6 < am.a_am_a().var_a_bu_0_arr_a.length && am.a_am_a().var_a_bu_0_arr_a[n6] != null) {
                    H h = new H();
                    h.a = am.a_am_a().var_a_bu_0_arr_a[n6];
                    h.fq = n7;
                    ab2.b[n4++] = h;
                }
            }
            ++n5;
        }
        if (n4 == 0) {
            ab2.b = null;
        } else if (n4 != ab2.b.length) {
            H[] hArray = new H[n4];
            n3 = 0;
            while (n3 < n4) {
                hArray[n3] = ab2.b[n3];
                ++n3;
            }
            ab2.b = hArray;
        }
    }

    private static w_0 a(int n2, int n3) {
        w_0 w_02 = w_0.b(n2, 1, -1, 0);
        String[] stringArray = O.d(n3);
        if (stringArray == null || stringArray.length < 11) {
            w_0 w_03 = w_02;
            MasterCostumeBonus.ensureOptions(w_03);
            return w_03;
        }
        String[] stringArray2 = O.a(stringArray[10], '\u0001');
        int n4 = 0;
        while (n4 < stringArray2.length) {
            int n5 = stringArray2[n4].indexOf(47);
            if (n5 >= 0) {
                w_02.v(O.a(stringArray2[n4].substring(0, n5), -1), O.a(stringArray2[n4].substring(n5 + 1), 0));
            }
            ++n4;
        }
        w_0 w_04 = w_02;
        MasterCostumeBonus.ensureOptions(w_04);
        return w_04;
    }

    public static w_0 a(int n2) {
        int n3 = 0;
        while (n3 < a.a.a.x.aG.length) {
            String[] stringArray = O.a(a.a.a.x.aG[n3], '\u0002');
            if (stringArray.length >= 3 && O.a(stringArray[2], -1) == n2) {
                return O.a(n2, O.a(stringArray[0], -1));
            }
            ++n3;
        }
        return null;
    }

    private static String[] d(int n2) {
        int n3 = 0;
        while (n3 < a.a.a.x.aG.length) {
            String[] stringArray = O.a(a.a.a.x.aG[n3], '\u0002');
            if (stringArray.length > 0 && O.a(stringArray[0], -1) == n2) {
                return stringArray;
            }
            ++n3;
        }
        return null;
    }

    private static String[] a(String string, char c2) {
        if (string == null || string.length() == 0) {
            return new String[0];
        }
        int n2 = 1;
        int n3 = 0;
        while (n3 < string.length()) {
            if (string.charAt(n3) == c2) {
                ++n2;
            }
            ++n3;
        }
        String[] stringArray = new String[n2];
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        while (n6 <= string.length()) {
            if (n6 == string.length() || string.charAt(n6) == c2) {
                stringArray[n5++] = string.substring(n4, n6).trim();
                n4 = n6 + 1;
            }
            ++n6;
        }
        return stringArray;
    }

    private static int a(String string, int n2) {
        try {
            return Integer.parseInt(string.trim());
        }
        catch (Exception exception) {
            return n2;
        }
    }
}


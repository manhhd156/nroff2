/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.O;
import a.a.H;
import a.a.e_0;
import a.a.g_0;
import a.a.r_0;
import a.a.v_0;
import a.a.w_0;
import a.a.x_0;
import a.aE;
import a.ae_0;
import a.af;
import a.ai_0;
import a.am;
import a.bl_0;
import a.c_0;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import patch.ServerGameClock;

public final class A
implements aE {
    private static final A a = new A();
    private static final int xo = 1;
    private static final int xp = 2;
    private static final int xq = 3;
    private static final int xr = 4;
    private static final int xs = 5;
    private static final int[] cH = new int[]{13, 60, 61, 62, 63, 64, 65, 352, 523, 595};
    private static final int[] cI = new int[]{100, 500, 2, 4, 8, 16, 32, 64, 128, 256};
    private static final int[] cJ = new int[]{1, 2, 5, 7, 9, 12, 15, 20, 25, 30};
    private static final int[] cK = new int[]{20, 50, 120, 300, 800, 1500, 3000, 6000, 7500, 10000};
    private static final int[] cL;
    private static final int[][] G;
    private static final int[] cM;
    private static final int[] cN;
    private static final int[] cO;
    private static final int[][][] c;

    static {
        int[] nArray = new int[10];
        nArray[0] = 5;
        nArray[1] = 10;
        nArray[2] = 100;
        nArray[3] = 1;
        nArray[4] = 10;
        nArray[5] = 20;
        nArray[6] = 50;
        nArray[7] = 100;
        nArray[8] = 300;
        cL = nArray;
        int[][] nArrayArray = new int[10][];
        int[] nArray2 = new int[3];
        nArray2[2] = 10;
        nArrayArray[0] = nArray2;
        int[] nArray3 = new int[3];
        nArray3[1] = 1;
        nArray3[2] = 40;
        nArrayArray[1] = nArray3;
        int[] nArray4 = new int[3];
        nArray4[1] = 16;
        nArray4[2] = 40;
        nArrayArray[2] = nArray4;
        int[] nArray5 = new int[3];
        nArray5[0] = 6;
        nArray5[1] = 22;
        nArrayArray[3] = nArray5;
        int[] nArray6 = new int[3];
        nArray6[0] = 13;
        nArray6[1] = 21;
        nArrayArray[4] = nArray6;
        int[] nArray7 = new int[3];
        nArray7[0] = 27;
        nArray7[1] = 18;
        nArrayArray[5] = nArray7;
        int[] nArray8 = new int[3];
        nArray8[0] = 55;
        nArray8[1] = 13;
        nArrayArray[6] = nArray8;
        int[] nArray9 = new int[3];
        nArray9[0] = 69;
        nArray9[1] = 10;
        nArrayArray[7] = nArray9;
        int[] nArray10 = new int[3];
        nArray10[0] = 104;
        nArray10[1] = 4;
        nArrayArray[8] = nArray10;
        nArrayArray[9] = new int[3];
        G = nArrayArray;
        cM = new int[]{84, 85, 86, 87, 88, 89, 90, 90, 90, 90};
        cN = new int[]{371, 372, 373, 374, 375, 376, 377, 377, 377, 377};
        cO = new int[]{378, 379, 380, 381, 382, 383, 384, 384, 384, 384};
        int[][][] nArrayArray2 = new int[10][][];
        int[][] nArrayArray3 = new int[5][];
        nArrayArray3[0] = new int[]{19, 22};
        nArrayArray3[1] = new int[]{-1, 16};
        nArrayArray3[2] = new int[]{3, 10};
        nArrayArray3[3] = new int[]{19, 8};
        int[] nArray11 = new int[2];
        nArray11[0] = 9;
        nArrayArray3[4] = nArray11;
        nArrayArray2[0] = nArrayArray3;
        int[][] nArrayArray4 = new int[7][];
        nArrayArray4[0] = new int[]{-1, 27};
        nArrayArray4[1] = new int[]{22, 35};
        nArrayArray4[2] = new int[]{15, 24};
        int[] nArray12 = new int[2];
        nArray12[1] = 17;
        nArrayArray4[3] = nArray12;
        nArrayArray4[4] = new int[]{-1, 7};
        nArrayArray4[5] = new int[]{26, 5};
        int[] nArray13 = new int[2];
        nArray13[0] = 5;
        nArrayArray4[6] = nArray13;
        nArrayArray2[1] = nArrayArray4;
        nArrayArray2[2] = new int[][]{{25, 41}, {-1, 40}, {25, 34}, {3, 32}, {25, 23}, {10, 19}, {2, 12}, {17, 10}, {4, 5}};
        int[][] nArrayArray5 = new int[11][];
        nArrayArray5[0] = new int[]{3, 44};
        nArrayArray5[1] = new int[]{21, 49};
        nArrayArray5[2] = new int[]{25, 39};
        nArrayArray5[3] = new int[]{4, 30};
        nArrayArray5[4] = new int[]{29, 25};
        int[] nArray14 = new int[2];
        nArray14[1] = 18;
        nArrayArray5[5] = nArray14;
        nArrayArray5[6] = new int[]{21, 15};
        nArrayArray5[7] = new int[]{14, 39};
        nArrayArray5[8] = new int[]{18, 25};
        nArrayArray5[9] = new int[]{4, 7};
        int[] nArray15 = new int[2];
        nArray15[0] = 15;
        nArrayArray5[10] = nArray15;
        nArrayArray2[3] = nArrayArray5;
        int[][] nArrayArray6 = new int[13][];
        nArrayArray6[0] = new int[]{21, 58};
        int[] nArray16 = new int[2];
        nArray16[1] = 56;
        nArrayArray6[1] = nArray16;
        nArrayArray6[2] = new int[]{18, 48};
        int[] nArray17 = new int[2];
        nArray17[0] = 10;
        nArrayArray6[3] = nArray17;
        nArrayArray6[4] = new int[]{25, 38};
        int[] nArray18 = new int[2];
        nArray18[1] = 26;
        nArrayArray6[5] = nArray18;
        nArrayArray6[6] = new int[]{14, 28};
        nArrayArray6[7] = new int[]{25, 16};
        nArrayArray6[8] = new int[]{1, 14};
        nArrayArray6[9] = new int[]{22, 7};
        nArrayArray6[10] = new int[]{10, 14};
        nArrayArray6[11] = new int[]{28, 23};
        nArrayArray6[12] = new int[]{15, 16};
        nArrayArray2[4] = nArrayArray6;
        int[][] nArrayArray7 = new int[15][];
        nArrayArray7[0] = new int[]{25, 63};
        int[] nArray19 = new int[2];
        nArray19[1] = 66;
        nArrayArray7[1] = nArray19;
        nArrayArray7[2] = new int[]{21, 52};
        nArrayArray7[3] = new int[]{3, 55};
        nArrayArray7[4] = new int[]{14, 60};
        nArrayArray7[5] = new int[]{3, 45};
        nArrayArray7[6] = new int[]{22, 43};
        nArrayArray7[7] = new int[]{10, 35};
        nArrayArray7[8] = new int[]{22, 28};
        nArrayArray7[9] = new int[]{3, 28};
        nArrayArray7[10] = new int[]{18, 17};
        nArrayArray7[11] = new int[]{3, 14};
        nArrayArray7[12] = new int[]{17, 6};
        nArrayArray7[13] = new int[]{11, 22};
        nArrayArray7[14] = new int[]{6, 1};
        nArrayArray2[5] = nArrayArray7;
        int[][] nArrayArray8 = new int[17][];
        nArrayArray8[0] = new int[]{32, 86};
        nArrayArray8[1] = new int[]{5, 77};
        nArrayArray8[2] = new int[]{25, 77};
        nArrayArray8[3] = new int[]{8, 89};
        nArrayArray8[4] = new int[]{29, 68};
        nArrayArray8[5] = new int[]{4, 63};
        nArrayArray8[6] = new int[]{18, 61};
        nArrayArray8[7] = new int[]{33, 53};
        nArrayArray8[8] = new int[]{8, 48};
        nArrayArray8[9] = new int[]{26, 39};
        nArrayArray8[10] = new int[]{11, 36};
        nArrayArray8[11] = new int[]{33, 23};
        nArrayArray8[12] = new int[]{18, 25};
        nArrayArray8[13] = new int[]{4, 20};
        nArrayArray8[14] = new int[]{26, 12};
        nArrayArray8[15] = new int[]{12, 7};
        int[] nArray20 = new int[2];
        nArray20[0] = 19;
        nArrayArray8[16] = nArray20;
        nArrayArray2[6] = nArrayArray8;
        int[][] nArrayArray9 = new int[19][];
        nArrayArray9[0] = new int[]{32, 86};
        nArrayArray9[1] = new int[]{5, 77};
        nArrayArray9[2] = new int[]{25, 77};
        nArrayArray9[3] = new int[]{8, 89};
        nArrayArray9[4] = new int[]{29, 68};
        nArrayArray9[5] = new int[]{4, 63};
        nArrayArray9[6] = new int[]{18, 61};
        nArrayArray9[7] = new int[]{33, 53};
        nArrayArray9[8] = new int[]{8, 48};
        nArrayArray9[9] = new int[]{26, 39};
        nArrayArray9[10] = new int[]{11, 36};
        nArrayArray9[11] = new int[]{33, 23};
        nArrayArray9[12] = new int[]{18, 25};
        nArrayArray9[13] = new int[]{4, 20};
        nArrayArray9[14] = new int[]{26, 12};
        nArrayArray9[15] = new int[]{12, 7};
        int[] nArray21 = new int[2];
        nArray21[0] = 19;
        nArrayArray9[16] = nArray21;
        int[] nArray22 = new int[2];
        nArray22[0] = 19;
        nArrayArray9[17] = nArray22;
        int[] nArray23 = new int[2];
        nArray23[0] = 19;
        nArrayArray9[18] = nArray23;
        nArrayArray2[7] = nArrayArray9;
        int[][] nArrayArray10 = new int[21][];
        nArrayArray10[0] = new int[]{32, 86};
        nArrayArray10[1] = new int[]{5, 77};
        nArrayArray10[2] = new int[]{25, 77};
        nArrayArray10[3] = new int[]{8, 89};
        nArrayArray10[4] = new int[]{29, 68};
        nArrayArray10[5] = new int[]{4, 63};
        nArrayArray10[6] = new int[]{18, 61};
        nArrayArray10[7] = new int[]{33, 53};
        nArrayArray10[8] = new int[]{8, 48};
        nArrayArray10[9] = new int[]{26, 39};
        nArrayArray10[10] = new int[]{11, 36};
        nArrayArray10[11] = new int[]{33, 23};
        nArrayArray10[12] = new int[]{18, 25};
        nArrayArray10[13] = new int[]{4, 20};
        nArrayArray10[14] = new int[]{26, 12};
        nArrayArray10[15] = new int[]{12, 7};
        int[] nArray24 = new int[2];
        nArray24[0] = 19;
        nArrayArray10[16] = nArray24;
        int[] nArray25 = new int[2];
        nArray25[0] = 19;
        nArrayArray10[17] = nArray25;
        int[] nArray26 = new int[2];
        nArray26[0] = 19;
        nArrayArray10[18] = nArray26;
        int[] nArray27 = new int[2];
        nArray27[0] = 19;
        nArrayArray10[19] = nArray27;
        int[] nArray28 = new int[2];
        nArray28[0] = 19;
        nArrayArray10[20] = nArray28;
        nArrayArray2[8] = nArrayArray10;
        int[][] nArrayArray11 = new int[23][];
        nArrayArray11[0] = new int[]{32, 86};
        nArrayArray11[1] = new int[]{5, 77};
        nArrayArray11[2] = new int[]{25, 77};
        nArrayArray11[3] = new int[]{8, 89};
        nArrayArray11[4] = new int[]{29, 68};
        nArrayArray11[5] = new int[]{4, 63};
        nArrayArray11[6] = new int[]{18, 61};
        nArrayArray11[7] = new int[]{33, 53};
        nArrayArray11[8] = new int[]{8, 48};
        nArrayArray11[9] = new int[]{26, 39};
        nArrayArray11[10] = new int[]{11, 36};
        nArrayArray11[11] = new int[]{33, 23};
        nArrayArray11[12] = new int[]{18, 25};
        nArrayArray11[13] = new int[]{4, 20};
        nArrayArray11[14] = new int[]{26, 12};
        nArrayArray11[15] = new int[]{12, 7};
        int[] nArray29 = new int[2];
        nArray29[0] = 19;
        nArrayArray11[16] = nArray29;
        int[] nArray30 = new int[2];
        nArray30[0] = 19;
        nArrayArray11[17] = nArray30;
        int[] nArray31 = new int[2];
        nArray31[0] = 19;
        nArrayArray11[18] = nArray31;
        int[] nArray32 = new int[2];
        nArray32[0] = 19;
        nArrayArray11[19] = nArray32;
        int[] nArray33 = new int[2];
        nArray33[0] = 19;
        nArrayArray11[20] = nArray33;
        int[] nArray34 = new int[2];
        nArray34[0] = 19;
        nArrayArray11[21] = nArray34;
        int[] nArray35 = new int[2];
        nArray35[0] = 19;
        nArrayArray11[22] = nArray35;
        nArrayArray2[9] = nArrayArray11;
        c = nArrayArray2;
    }

    private A() {
    }

    public static int T(int n2) {
        int n3 = 0;
        while (n3 < cH.length) {
            if (cH[n3] == n2) {
                return n3;
            }
            ++n3;
        }
        return -1;
    }

    public static int g(w_0 w_02) {
        int n2;
        int n3 = w_02.L(2) * 1000;
        if (n3 <= 0) {
            n3 = w_02.L(48);
        }
        if (n3 <= 0 && (n2 = A.T(w_02.cG)) >= 0) {
            int n4 = n3 = n2 > 1 ? cI[n2] * 1000 : cI[n2];
        }
        if (n3 <= 0) {
            n3 = 1000;
        }
        return n3;
    }

    public static void m(int n2, int n3, int n4, int n5) {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        A.z(h);
        ae_0 ae_02 = new ae_0(n2, 0, n3, n4, 4, n5);
        A.a(ae_02, h);
        am.a_am_a().var_a_ae_0_a = ae_02;
        am.var_a_O_Y.b(ae_02);
    }

    public static void fr() {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        A.z(h);
        A.B(h);
        O o = new O("offline magic tree");
        if (h.gM) {
            byte by2 = h.aY;
            o.b(new bl_0("N\u00e2ng c\u1ea5p nhanh\n" + cK[by2 - 1] + " ng\u1ecdc", a, 4, null));
            o.b(new bl_0("H\u1ee7y n\u00e2ng c\u1ea5p\nho\u00e0n " + A.a(h) / 2L + " v\u00e0ng", a, 5, null));
        } else {
            o.b(new bl_0("Thu ho\u1ea1ch\n" + h.yp + "/" + A.m(h), a, 1, null));
            if (h.aY < 10) {
                o.b(new bl_0("N\u00e2ng c\u1ea5p\n" + A.d(h), a, 2, null));
            }
            if (h.yp < A.m(h)) {
                o.b(new bl_0("K\u1ebft h\u1ea1t nhanh\n" + cJ[h.aY - 1] + " ng\u1ecdc", a, 3, null));
            }
        }
        ai_0.var_a_aD_a.a(o);
    }

    public static boolean h(byte[] byArray) {
        int n2;
        block5: {
            try {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                n2 = dataInputStream.readUnsignedByte();
                if (n2 != 1) break block5;
                A.fr();
                return true;
            }
            catch (Exception exception) {}
        }
        if (n2 == 2) {
            H h = r_0.a().var_a_a_H_b;
            if (h != null) {
                A.z(h);
                A.B(h);
            }
            return true;
        }
        return true;
    }

    public void a(int n2, Object object) {
        if (n2 == 1) {
            A.fW();
        } else if (n2 == 2) {
            A.fY();
        } else if (n2 == 3) {
            A.fX();
        } else if (n2 == 4) {
            A.fZ();
        } else if (n2 == 5) {
            A.ga();
        }
    }

    private static void fW() {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        A.z(h);
        int n2 = h.yp;
        if (n2 <= 0) {
            e_0.B("C\u00e2y \u0111ang k\u1ebft h\u1ea1t");
            return;
        }
        int n3 = cH[h.aY - 1];
        int n4 = h.aY - 1;
        w_0 w_02 = w_0.b(n3, n2, n4 > 1 ? 2 : 48, cI[n4]);
        int n5 = g_0.a(h.e, w_02);
        if (n5 < 0) {
            e_0.B("T\u00fai \u0111\u1ed3 \u0111\u00e3 \u0111\u1ea7y");
            return;
        }
        if (h.e[n5] != null && !h.e[n5].av()) {
            h.e[n5].xh += n2;
        } else {
            h.e[n5] = w_02;
        }
        h.yp = 0;
        h.ch = ServerGameClock.nowMillis();
        v_0.m(h);
        x_0.gH();
        A.A(h);
        ae_0 ae_02 = am.a_am_a().var_a_ae_0_a;
        if (ae_02 != null) {
            ae_02.jF = n2;
            ae_02.jG = 0;
            ae_02.jI = A.n(h);
            ae_02.O = ae_02.N = ServerGameClock.nowMillis();
            ae_02.bY = true;
            ae_02.ca = true;
        }
        e_0.B("\u0110\u00e3 thu ho\u1ea1ch " + n2 + " \u0111\u1eadu th\u1ea7n");
    }

    private static void fX() {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        A.z(h);
        int n2 = cJ[h.aY - 1];
        if (h.xv < n2) {
            e_0.B("Kh\u00f4ng \u0111\u1ee7 ng\u1ecdc");
            return;
        }
        h.xv -= n2;
        h.yp = A.m(h);
        h.ch = ServerGameClock.nowMillis();
        c_0.a_c_0_a().var_int_U = h.xv;
        A.A(h);
        e_0.B("C\u00e2y \u0111\u00e3 k\u1ebft h\u1ea1t");
    }

    private static void fY() {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        A.z(h);
        if (h.aY >= 10 || h.gM) {
            return;
        }
        long l2 = A.a(h);
        if (h.bS < l2) {
            e_0.B("Kh\u00f4ng \u0111\u1ee7 v\u00e0ng");
            return;
        }
        h.bS -= l2;
        h.gM = true;
        h.ci = ServerGameClock.nowMillis();
        c_0.a_c_0_a().var_long_l = h.bS;
        c_0.a_c_0_a().var_java_lang_String_e = String.valueOf(h.bS);
        A.A(h);
        e_0.B("C\u00e2y \u0111ang \u0111\u01b0\u1ee3c n\u00e2ng c\u1ea5p");
    }

    private static void fZ() {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        A.z(h);
        if (!h.gM || h.aY >= 10) {
            return;
        }
        int n2 = cK[h.aY - 1];
        if (h.xv < n2) {
            e_0.B("Kh\u00f4ng \u0111\u1ee7 ng\u1ecdc \u0111\u1ec3 n\u00e2ng c\u1ea5p nhanh");
            return;
        }
        h.xv -= n2;
        h.aY = (byte)(h.aY + 1);
        h.gM = false;
        h.ci = 0L;
        c_0.a_c_0_a().var_int_U = h.xv;
        c_0.a_c_0_a().var_java_lang_String_f = af.d(h.xv);
        A.A(h);
        e_0.B("N\u00e2ng c\u1ea5p nhanh th\u00e0nh c\u00f4ng");
    }

    private static void ga() {
        H h = r_0.a().var_a_a_H_b;
        if (h == null || !h.gM) {
            return;
        }
        long l2 = A.a(h);
        h.bS += l2;
        h.gM = false;
        h.ci = 0L;
        c_0.a_c_0_a().var_long_l = h.bS;
        c_0.a_c_0_a().var_java_lang_String_e = String.valueOf(h.bS);
        A.A(h);
        e_0.B("\u0110\u00e3 h\u1ee7y n\u00e2ng c\u1ea5p");
    }

    private static void z(H h) {
        long l2;
        int n2;
        if (h.aY < 1) {
            h.aY = 1;
        }
        if (h.aY > 10) {
            h.aY = (byte)10;
        }
        long l3 = ServerGameClock.nowMillis();
        if (h.gM) {
            if (l3 - h.ci >= A.b(h)) {
                h.aY = (byte)(h.aY + 1);
                if (h.aY > 10) {
                    h.aY = (byte)10;
                }
                h.gM = false;
                h.ci = 0L;
            }
        } else if (h.yp < A.m(h) && (n2 = (int)((l3 - h.ch) / (l2 = (long)h.aY * 60000L))) > 0) {
            h.yp += n2;
            if (h.yp > A.m(h)) {
                h.yp = A.m(h);
            }
            h.ch += (long)n2 * l2;
        }
    }

    private static void A(H h) {
        A.B(h);
    }

    private static void B(H h) {
        ae_0 ae_02 = am.a_am_a().var_a_ae_0_a;
        if (ae_02 != null) {
            A.a(ae_02, h);
        }
    }

    private static void a(ae_0 ae_02, H h) {
        byte by2 = h.aY;
        ae_02.jE = A.b(h.aX, by2);
        ae_02.Z = "\u0110\u1eadu th\u1ea7n c\u1ea5p " + by2;
        ae_02.jF = h.yp;
        ae_02.jH = A.m(h);
        ae_02.bX = h.gM;
        ae_02.jI = A.n(h);
        ae_02.O = ae_02.N = ServerGameClock.nowMillis();
        ae_02.bY = true;
        ae_02.ca = false;
        int n2 = A.m(h);
        int[][] nArray = c[h.aY - 1];
        ae_02.aw = new int[n2];
        ae_02.ax = new int[n2];
        int n3 = 0;
        while (n3 < n2) {
            if (n3 < nArray.length) {
                ae_02.aw[n3] = nArray[n3][0];
                ae_02.ax[n3] = nArray[n3][1];
            } else {
                ae_02.aw[n3] = 0;
                ae_02.ax[n3] = 0;
            }
            ++n3;
        }
    }

    private static int m(H h) {
        return (h.aY - 1) * 2 + 5;
    }

    private static long a(H h) {
        int n2 = cL[h.aY - 1];
        return (long)n2 * (h.aY <= 3 ? 1000L : 1000000L);
    }

    private static long b(H h) {
        int[] nArray = G[h.aY - 1];
        return (long)nArray[0] * 24L * 60L * 60L * 1000L + (long)nArray[1] * 60L * 60L * 1000L + (long)nArray[2] * 60L * 1000L;
    }

    private static int n(H h) {
        long l2 = h.gM ? h.ci + A.b(h) : h.ch + (long)h.aY * 60000L;
        long l3 = (l2 - ServerGameClock.nowMillis()) / 1000L;
        return l3 < 0L ? 0 : (int)l3;
    }

    private static String d(H h) {
        long l2 = A.a(h);
        return String.valueOf(A.b(h) / 60000L) + " ph\u00fat\n" + l2 + " v\u00e0ng";
    }

    private static int b(byte by2, int n2) {
        if (by2 == 1) {
            return cN[n2 - 1];
        }
        if (by2 == 2) {
            return cO[n2 - 1];
        }
        return cM[n2 - 1];
    }
}


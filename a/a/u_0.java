/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.H;
import a.a.a.d_0;
import a.a.a.f_0;
import a.a.e_0;
import a.a.h_0;
import a.a.p_0;
import a.a.r_0;
import a.a.w_0;
import a.aK;
import a.aa_0;
import a.af;
import a.ai_0;
import a.al;
import a.am;
import a.bv_0;
import a.c_0;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import patch.AtomicSetBonus;
import patch.ServerGameClock;

/*
 * Renamed from a.a.u
 */
public final class u_0 {
    private static final int xa = 5;
    private static final int xb = 1;
    private static final int xc = 2;
    private static final int xd = 3;
    private static final int[] cD = new int[]{10, 20, 40, 80, 160, 320, 640, 1280};
    private static int xe;
    private static int xf;
    private static aK c;
    private static long bJ;

    static {
        bJ = Long.MIN_VALUE;
    }

    private u_0() {
    }

    public static boolean n(byte[] byArray) {
        try {
            if (byArray != null && byArray.length > 0 && new DataInputStream(new ByteArrayInputStream(byArray)).readByte() != 0) {
                return false;
            }
        }
        catch (Exception exception) {
            return false;
        }
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return true;
        }
        u_0.l(h);
        u_0.k(h);
        u_0.fP();
        return true;
    }

    public static boolean m(byte[] byArray) {
        int n2;
        int n3;
        block16: {
            block15: {
                block14: {
                    if (xe == 0) {
                        return false;
                    }
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                        int n4 = dataInputStream.readUnsignedShort();
                        n3 = dataInputStream.readUnsignedByte();
                        if (n4 == 5) break block14;
                        return false;
                    }
                    catch (Exception exception) {
                        xe = 0;
                        return true;
                    }
                }
                n2 = xe;
                xe = 0;
                if (n2 != 1) break block15;
                if (n3 == 0) {
                    u_0.fS();
                } else if (n3 == 1) {
                    u_0.fQ();
                } else if (n3 == 2) {
                    u_0.fR();
                }
                return true;
            }
            if (n2 != 2) break block16;
            if (n3 == 0) {
                u_0.r(false);
            }
            return true;
        }
        if (n2 == 3) {
            if (n3 == 0) {
                u_0.r(true);
            }
            return true;
        }
        return true;
    }

    private static void fP() {
        u_0.a(1, "N\u1ed9i t\u1ea1i l\u00e0 m\u1ed9t k\u1ef9 n\u0103ng b\u1ecb \u0111\u1ed9ng h\u1ed7 tr\u1ee3 \u0111\u1eb7c bi\u1ec7t\nB\u1ea1n c\u00f3 mu\u1ed1n m\u1edf ho\u1eb7c thay \u0111\u1ed5i n\u1ed9i t\u1ea1i kh\u00f4ng?", new String[]{"Xem\nt\u1ea5t c\u1ea3\nN\u1ed9i T\u1ea1i", "M\u1edf\nN\u1ed9i T\u1ea1i", "M\u1edf VIP", "T\u1eeb ch\u1ed1i"});
    }

    private static void fQ() {
        H h = r_0.a().var_a_a_H_b;
        int n2 = u_0.int_j(h);
        u_0.a(2, "B\u1ea1n mu\u1ed1n \u0111\u1ed5i N\u1ed9i T\u1ea1i kh\u00e1c\nv\u1edbi gi\u00e1 l\u00e0 " + cD[n2] + " Tr v\u00e0ng ?", new String[]{"M\u1edf\nN\u1ed9i T\u1ea1i", "T\u1eeb ch\u1ed1i"});
    }

    private static void fR() {
        u_0.a(3, "B\u1ea1n c\u00f3 mu\u1ed1n m\u1edf N\u1ed9i T\u1ea1i\nv\u1edbi gi\u00e1 l\u00e0 100 ng\u1ecdc v\u00e0\nt\u00e1i l\u1eadp gi\u00e1 v\u00e0ng quay l\u1ea1i ban \u0111\u1ea7u kh\u00f4ng?", new String[]{"M\u1edf\nN\u1ed9i VIP", "T\u1eeb ch\u1ed1i"});
    }

    private static void a(int n2, String string, String[] stringArray) {
        bv_0 bv_02 = u_0.c();
        xe = n2;
        am.a(stringArray, bv_02);
        a.d_0.a_d_0_a(string, 100000, bv_02);
    }

    private static bv_0 c() {
        int n2 = 0;
        try {
            n2 = am.var_a_R_a.g[c_0.a_c_0_a().var_int_D][2];
        }
        catch (Exception exception) {}
        bv_0 bv_02 = new bv_0(5, 0, -100, 100, 5, n2);
        bv_02.y = 5;
        return bv_02;
    }

    private static void r(boolean bl2) {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        u_0.l(h);
        if (h.bT < 10000000000L) {
            e_0.B("Y\u00eau c\u1ea7u s\u1ee9c m\u1ea1nh t\u1ed1i thi\u1ec3u 10 t\u1ef7");
            return;
        }
        if (bl2) {
            if (h.xv < 100) {
                e_0.B("B\u1ea1n kh\u00f4ng c\u00f3 \u0111\u1ee7 ng\u1ecdc, c\u00f2n thi\u1ebfu " + (100 - h.xv) + " ng\u1ecdc n\u1eefa");
                return;
            }
            h.xv -= 100;
            h.yo = 0;
        } else {
            int n2 = u_0.int_j(h);
            long l2 = (long)cD[n2] * 1000000L;
            if (h.bS < l2) {
                e_0.B("B\u1ea1n kh\u00f4ng \u0111\u1ee7 v\u00e0ng, c\u00f2n thi\u1ebfu " + (l2 - h.bS) + " v\u00e0ng n\u1eefa");
                return;
            }
            h.bS -= l2;
            if (h.yo < cD.length - 1) {
                ++h.yo;
            }
        }
        u_0.void_j(h);
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 != null) {
            c_02.var_long_l = h.bS;
            c_02.var_java_lang_String_e = String.valueOf(h.bS);
            c_02.var_int_U = h.xv;
            c_02.var_java_lang_String_f = af.d(h.xv);
        }
        u_0.k(h);
        r_0.a().fL();
    }

    private static void void_j(H h) {
        int[] nArray = new int[16];
        int n2 = 0;
        int n3 = 1;
        while (n3 <= 25) {
            String[] stringArray = u_0.c(n3);
            if (stringArray != null && (u_0.a(stringArray, 7, 3) == 3 || u_0.a(stringArray, 7, 3) == h.aX)) {
                nArray[n2++] = n3;
            }
            ++n3;
        }
        if (n2 == 0) {
            return;
        }
        h.yl = nArray[h_0.w(n2)];
        String[] stringArray = u_0.c(h.yl);
        int n4 = u_0.a(stringArray, 2, 0);
        int n5 = u_0.a(stringArray, 3, n4);
        int n6 = u_0.a(stringArray, 4, 0);
        int n7 = u_0.a(stringArray, 5, n6);
        h.ym = u_0.l(n4, n5);
        h.yn = u_0.l(n6, n7);
        String string = u_0.c(h);
        int n8 = string.indexOf(" [");
        if (n8 >= 0) {
            string = string.substring(0, n8);
        }
        e_0.B("B\u1ea1n nh\u1eadn \u0111\u01b0\u1ee3c N\u1ed9i t\u1ea1i:\n" + string);
        System.out.println(">>>> OFFLINE INTRINSIC: id=" + h.yl + " p1=" + h.ym + " p2=" + h.yn + " count=" + h.yo);
    }

    public static void k(H h) {
        if (h == null) {
            return;
        }
        u_0.l(h);
        String[] stringArray = u_0.c(h.yl);
        if (stringArray == null) {
            stringArray = u_0.c(0);
        }
        aa_0.var_short_C = (short)u_0.a(stringArray, 6, 5223);
        aa_0.var_java_lang_String_T = u_0.c(h);
    }

    private static void fS() {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        int n2 = 0;
        int n3 = 1;
        while (n3 <= 25) {
            String[] stringArray = u_0.c(n3);
            if (stringArray != null && (u_0.a(stringArray, 7, 3) == 3 || u_0.a(stringArray, 7, 3) == h.aX)) {
                ++n2;
            }
            ++n3;
        }
        c_0 c_02 = c_0.a_c_0_a();
        c_02.var_java_lang_String_arr_arr_a = new String[1][n2];
        c_02.var_short_arr_arr_a = new short[1][n2];
        int n4 = 0;
        int n5 = 1;
        while (n5 <= 25) {
            String[] stringArray = u_0.c(n5);
            if (stringArray != null && (u_0.a(stringArray, 7, 3) == 3 || u_0.a(stringArray, 7, 3) == h.aX)) {
                c_02.var_short_arr_arr_a[0][n4] = (short)u_0.a(stringArray, 6, 0);
                c_02.var_java_lang_String_arr_arr_a[0][n4++] = u_0.b(stringArray);
            }
            ++n5;
        }
        String[][] stringArrayArray = new String[][]{{"N\u1ed9i t\u1ea1i", ""}};
        ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_m = stringArrayArray;
        ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_arr_a[25] = stringArrayArray;
        ai_0.var_a_aa_0_a.cj();
        ai_0.var_a_aa_0_a.bq();
    }

    public static void d(aK aK2) {
        int n2;
        if (aK2 == null || aK2.a == null) {
            return;
        }
        if (c == aK2 && bJ == aK2.az) {
            return;
        }
        c = aK2;
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        byte by2 = aK2.a.K;
        int n3 = h.yl;
        if (n3 == 6 && by2 == 20 || n3 == 7 && by2 == 22 || n3 == 14 && by2 == 18 || n3 == 22 && by2 == 23) {
            xf = h.ym;
        }
        int n4 = 0;
        if (n3 == 10 && by2 == 7) {
            n4 = h.ym;
        } else if (n3 == 3 && by2 == 6) {
            n4 = h.ym;
        } else if (n3 == 4 && by2 == 10) {
            n4 = h.ym;
        } else if ((n3 == 5 || n3 == 15 || n3 == 20) && by2 == 19) {
            n4 = h.ym;
        } else if (n3 == 11 && by2 == 11) {
            n4 = h.ym;
        } else if (n3 == 12 && by2 == 12) {
            n4 = h.ym;
        } else if (n3 == 19 && by2 == 14) {
            n4 = h.ym;
        } else if (n3 == 21 && by2 == 21) {
            n4 = h.ym;
        } else if (n3 == 9 && by2 == 3) {
            n4 = h.ym;
        }
        n4 = w_0.combineCooldownPct(n4, h, aK2);
        if (n4 > 0 && aK2.oh > 0) {
            long l2 = ServerGameClock.nowMillis();
            aK2.az = l2 - (long)aK2.oh * (long)n4 / 100L;
            n2 = u_0.d(h, by2);
            if (n2 >= 0) {
                h.m[n2] = aK2.az + (long)aK2.oh;
            }
            p_0.void_a(aK2, aK2.az + (long)aK2.oh);
        }
        if (AtomicSetBonus.extendAtomicCooldown(h, aK2, n4)) {
            n2 = u_0.d(h, by2);
            if (n2 >= 0) {
                h.m[n2] = aK2.az + (long)aK2.oh;
            }
            p_0.void_a(aK2, aK2.az + (long)aK2.oh);
        }
        bJ = aK2.az;
    }

    public static long a(long l2, int n2, aK aK2, boolean bl2) {
        if (bl2 || aK2 == null || aK2.a == null) {
            return l2;
        }
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return l2;
        }
        byte by2 = aK2.a.K;
        int n3 = h.yl;
        int n4 = h.ym;
        if (n3 == 9 && by2 == 3) {
            int n5 = aK2.R > 0 ? (int)aK2.R : 100;
            l2 = (long)n2 * (long)(n5 + n4) / 100L;
        } else if (n3 == 1 && by2 == 0 || n3 == 2 && by2 == 1 || n3 == 8 && by2 == 2 || n3 == 13 && by2 == 17 || n3 == 16 && by2 == 4 || n3 == 17 && by2 == 5) {
            l2 = u_0.c(l2, n4);
        }
        if (n3 == 18 && c_0.a_c_0_a() != null && c_0.a_c_0_a().var_byte_n != 0) {
            l2 = u_0.c(l2, n4);
        }
        if (xf > 0) {
            l2 = u_0.c(l2, xf);
            xf = 0;
        }
        return l2;
    }

    public static long b(long l2, int n2) {
        return l2;
    }

    public static boolean f(c_0 c_02) {
        H h = r_0.a().var_a_a_H_b;
        return h != null && h.yl == 25 && c_02 != null && c_02.var_long_d > 0L && c_02.var_long_c * 100L / c_02.var_long_d <= (long)h.ym;
    }

    public static long b(long l2) {
        H h = r_0.a().var_a_a_H_b;
        return h != null && h.yl == 24 ? u_0.c(l2, h.ym) : l2;
    }

    public static void fT() {
        xe = 0;
        xf = 0;
        c = null;
        bJ = Long.MIN_VALUE;
    }

    public static void l(H h) {
        int n2;
        if (h == null) {
            return;
        }
        if (h.yo < 0) {
            h.yo = 0;
        } else if (h.yo >= cD.length) {
            h.yo = cD.length - 1;
        }
        String[] stringArray = u_0.c(h.yl);
        int n3 = n2 = stringArray == null ? 99 : u_0.a(stringArray, 7, 3);
        if (stringArray == null || n2 != 3 && n2 != h.aX) {
            h.yn = 0;
            h.ym = 0;
            h.yl = 0;
            return;
        }
        int n4 = u_0.a(stringArray, 2, 0);
        int n5 = u_0.a(stringArray, 3, n4);
        int n6 = u_0.a(stringArray, 4, 0);
        int n7 = u_0.a(stringArray, 5, n6);
        if (h.ym < n4) {
            h.ym = n4;
        } else if (h.ym > n5) {
            h.ym = n5;
        }
        if (h.yn < n6) {
            h.yn = n6;
        } else if (h.yn > n7) {
            h.yn = n7;
        }
    }

    private static int int_j(H h) {
        u_0.l(h);
        return h == null ? 0 : h.yo;
    }

    private static int d(H h, int n2) {
        int n3 = 0;
        while (n3 < h.cP.length) {
            aK aK2 = al.a((short)h.cP[n3]);
            if (aK2 != null && aK2.a != null && aK2.a.K == n2) {
                return n3;
            }
            ++n3;
        }
        return -1;
    }

    private static long c(long l2, int n2) {
        if (n2 <= 0) {
            return l2;
        }
        long l3 = l2 > Long.MAX_VALUE / (long)n2 ? Long.MAX_VALUE : l2 * (long)n2 / 100L;
        return l3 == Long.MAX_VALUE || l2 > Long.MAX_VALUE - l3 ? Long.MAX_VALUE : l2 + l3;
    }

    private static int l(int n2, int n3) {
        if (n3 < n2) {
            int n4 = n2;
            n2 = n3;
            n3 = n4;
        }
        return n2 + h_0.w(n3 - n2 + 1);
    }

    private static String[] c(int n2) {
        return d_0.a(f_0.u, n2);
    }

    private static int a(String[] stringArray, int n2, int n3) {
        return stringArray == null || n2 >= stringArray.length ? n3 : d_0.b(stringArray[n2], n3);
    }

    private static String b(String[] stringArray) {
        String string = u_0.c(stringArray[1]);
        string = u_0.a(string, "p0", String.valueOf(u_0.a(stringArray, 2, 0)));
        string = u_0.a(string, "p1", String.valueOf(u_0.a(stringArray, 3, 0)));
        string = u_0.a(string, "p2", String.valueOf(u_0.a(stringArray, 4, 0)));
        return u_0.a(string, "p3", String.valueOf(u_0.a(stringArray, 5, 0)));
    }

    private static String c(H h) {
        String[] stringArray = u_0.c(h.yl);
        if (stringArray == null) {
            stringArray = u_0.c(0);
        }
        String string = u_0.c(stringArray[1]);
        string = u_0.a(string, "p0% \u0111\u1ebfn p1", "p0");
        string = u_0.a(string, "p2% \u0111\u1ebfn p3", "p1");
        string = u_0.a(string, "p0", String.valueOf(h.ym));
        string = u_0.a(string, "p1", String.valueOf(h.yn));
        if (h.yl != 0) {
            string = String.valueOf(string) + " [" + u_0.a(stringArray, 2, 0) + " \u0111\u1ebfn " + u_0.a(stringArray, 3, 0) + "]";
        }
        return string;
    }

    private static String c(String string) {
        return u_0.a(string, "\\n", "\n");
    }

    private static String a(String string, String string2, String string3) {
        int n2;
        if (string == null || string2.length() == 0) {
            return string;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int n3 = 0;
        while ((n2 = string.indexOf(string2, n3)) >= 0) {
            stringBuffer.append(string.substring(n3, n2));
            stringBuffer.append(string3);
            n3 = n2 + string2.length();
        }
        stringBuffer.append(string.substring(n3));
        return stringBuffer.toString();
    }

    public static long reduceTdhsKiCost(long l2) {
        int n2;
        H h;
        aK aK2;
        if (l2 <= 0L) {
            return l2;
        }
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 != null && (aK2 = c_02.var_a_aK_a) != null && aK2.a != null && aK2.a.K == 6 && (h = r_0.a().var_a_a_H_b) != null && h.yl == 3 && (n2 = h.yn) > 0) {
            if (n2 >= 100) {
                return 0L;
            }
            long l3 = l2 / 100L * (long)n2;
            long l4 = l2 % 100L * (long)n2 / 100L;
            return l2 - l3 - l4;
        }
        return l2;
    }

    public static int applyGoldIntrinsic(int n2, int n3) {
        int n4;
        H h;
        if (n2 >= 188 && n2 <= 190 && n3 > 0 && (h = r_0.a().var_a_a_H_b) != null && h.yl == 23 && (n4 = h.ym) > 0) {
            long l2 = (long)n3 + (long)n3 * (long)n4 / 100L;
            if (l2 > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            return (int)l2;
        }
        return n3;
    }
}


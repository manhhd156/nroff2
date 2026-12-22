/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.D;
import a.a.A;
import a.a.H;
import a.a.V;
import a.a.d_0;
import a.a.e_0;
import a.a.p_0;
import a.a.r_0;
import a.a.v_0;
import a.a.w_0;
import a.a.x;
import a.a.y;
import a.aK;
import a.ab;
import a.al;
import a.am;
import a.ap_0;
import a.av_0;
import a.ax_0;
import a.bE;
import a.bK;
import a.bW;
import a.ba;
import a.bo_0;
import a.c_0;
import a.g_0;
import a.l_0;
import a.m;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import patch.CL;
import patch.CollectionOptionRuntime;
import patch.DH23;
import patch.DiscipleCharm;
import patch.DiscipleMountVisual;
import patch.DiscipleStatParity;
import patch.GTLFix;
import patch.KakarotDamageBridge;
import patch.MasterEquipCompound;
import patch.NamekPermanentFusion;
import patch.NappaSetBonus;
import patch.NewDisciple;
import patch.NewDisciple2;
import patch.PassiveTNSM;
import patch.PowerLimit;
import patch.RewardLootFix;
import patch.ServerGameClock;
import patch.StatSync;
import patch.VegetaDiscipleSet;

public final class l {
    public static final byte aP = 0;
    public static final byte aQ = 1;
    public static final byte aR = 2;
    public static final byte aS = 3;
    public static final byte aT = 4;
    private static final byte aU = 6;
    private static final byte aV = 8;
    private static final byte var_byte_aW = 9;
    private static final long bm = 600000L;
    private static final long bn = 5000L;
    private static final long bo = 20000L;
    private static final long bp = 10000L;
    private static int wp = (int)(ServerGameClock.nowMillis() ^ ServerGameClock.nowMillis() >>> 32);
    private static long var_long_aW;
    private static long bk;
    private static long bq;
    private static long br;
    private static long bs;
    private static long bt;
    private static int wC;
    private static int wD;
    private static int wE;
    private static int wF;
    private static long bu;
    private static final long bv = 2500L;
    private static final int wG = 500;
    private static long bw;
    private static int wH;
    private static int wI;
    private static long bx;
    private static long by;
    private static m i;
    private static c_0 x;
    private static m j;
    private static c_0 y;
    private static int wJ;
    private static boolean gz;
    private static boolean gA;
    private static boolean gB;
    private static long bz;
    private static long bA;
    private static int wK;
    private static long bB;
    private static int wL;
    private static m k;
    private static long bC;
    private static long bD;
    private static int wM;
    private static boolean gC;
    private static boolean gD;
    private static long bE;
    private static final long[] l;
    private static final String[][] s;
    private static c_0 zzTdhsChar;
    private static long zzTdhsUntil;
    public static int zzDiscCombatMode;
    private static long zzDiscNextAutoScan;
    private static long zzDiscNextCharScan;
    private static boolean zzDiscQueuedMelee;
    private static long zzDiscSkill4RecoverAt;

    static {
        wC = Integer.MIN_VALUE;
        wD = Integer.MIN_VALUE;
        wE = Integer.MIN_VALUE;
        wF = Integer.MIN_VALUE;
        wH = Integer.MIN_VALUE;
        wI = Integer.MIN_VALUE;
        l = new long[]{3000L, 15000L, 40000L, 90000L, 170000L, 340000L, 700000L, 1500000L, 15000000L, 150000000L, 1500000000L, 5000000000L, 10000000000L, 40000000000L, 50010000000L, 60010000000L, 70010000000L, 80010000000L, 100010000000L, 11100010000000L};
        s = new String[][]{a.a.l.java_lang_String_arr_a(0), a.a.l.java_lang_String_arr_a(1), a.a.l.java_lang_String_arr_a(2)};
    }

    private l() {
    }

    public static boolean am() {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return false;
        }
        if (h.gN) {
            e_0.B("B\u1ea1n \u0111\u00e3 c\u00f3 \u0111\u1ec7 t\u1eed");
            return false;
        }
        a.a.l.a(h, (byte)0, (byte)a.a.l.int_w(3));
        r_0.a().fL();
        e_0.B("B\u1ea1n \u0111\u00e3 nh\u1eadn \u0111\u1ec7 t\u1eed");
        return true;
    }

    public static boolean an() {
        return a.a.l.am();
    }

    public static boolean ao() {
        H h = r_0.a().var_a_a_H_b;
        if (h == null || !h.gN) {
            e_0.B("Kh\u00f4ng th\u1ec3 th\u1ef1c hi\u1ec7n");
            return false;
        }
        byte by2 = (byte)(h.ba + 1);
        if (by2 > 2) {
            by2 = 0;
        }
        a.a.l.a(h, (byte)0, by2);
        e_0.B("\u0110\u00e3 \u0111\u1ed5i \u0111\u1ec7 t\u1eed");
        return true;
    }

    public static boolean boolean_w(int n2) {
        H h = r_0.a().var_a_a_H_b;
        if (h == null || !h.gN) {
            e_0.B("Y\u00eau c\u1ea7u ph\u1ea3i c\u00f3 \u0111\u1ec7 t\u1eed");
            return false;
        }
        if (n2 < 0 || n2 > 2) {
            return false;
        }
        a.a.l.a(h, (byte)1, (byte)n2);
        e_0.B("B\u1ea1n \u0111\u00e3 nh\u1eadn \u0111\u1ec7 t\u1eed Mab\u01b0");
        return true;
    }

    private static void a(H h, byte by2, byte by3) {
        a.a.l.fC();
        bx = 0L;
        gA = false;
        gB = false;
        gD = false;
        h.gf();
        h.gN = true;
        h.aZ = by2;
        h.hQ = by2 == 1 ? "Mab\u01b0" : "\u0110\u1ec7 t\u1eed";
        h.ba = by3;
        h.cj = by2 == 1 ? 1500000L : 2000L;
        h.ck = 0L;
        h.yq = (40 + a.a.l.int_w(66)) * 20;
        h.yr = (40 + a.a.l.int_w(66)) * 20;
        h.ys = (by2 == 1 ? 50 : 20) + a.a.l.int_w(by2 == 1 ? 71 : 26);
        h.yt = 9 + a.a.l.int_w(42);
        h.yu = a.a.l.int_w(3);
        h.yv = h.yq;
        h.yw = h.yr;
        h.yy = 1000;
        h.yx = 1000;
        int n2 = a.a.l.int_w(3);
        h.cV[0] = n2 == 0 ? 0 : (n2 == 1 ? 14 : 28);
        h.cW[0] = 1;
        gC = true;
        a.a.l.a_c_0_b(h);
        System.out.println(">>>> OFFLINE DISCIPLE: created type=" + h.aZ + " gender=" + h.ba + " hp=" + h.yq + " ki=" + h.yr + " damage=" + h.ys);
    }

    public static boolean i(byte[] byArray) {
        H h;
        String string;
        block7: {
            try {
                string = new DataInputStream(new ByteArrayInputStream(byArray)).readUTF().trim();
                h = r_0.a().var_a_a_H_b;
                if (h != null) break block7;
                return true;
            }
            catch (Exception exception) {}
        }
        if (string.equalsIgnoreCase("bien hinh")) {
            a.a.l.void_e(h);
        } else if (string.startsWith("ten con la ")) {
            a.a.l.a(h, string.substring(11));
        } else {
            c_0.a_c_0_a().a(string);
        }
        return true;
    }

    private static void a(H h, String string) {
        String string2;
        if (!h.gN) {
            e_0.B("B\u1ea1n ch\u01b0a c\u00f3 \u0111\u1ec7 t\u1eed");
            return;
        }
        int n2 = -1;
        w_0[] w_0Array = h.e;
        int n3 = 0;
        while (n3 < h.e.length) {
            if (h.e[n3] != null && !h.e[n3].av() && h.e[n3].cG == 400) {
                n2 = n3;
                break;
            }
            ++n3;
        }
        if (n2 < 0) {
            w_0Array = h.c;
            n3 = 0;
            while (n3 < h.c.length) {
                if (h.c[n3] != null && !h.c[n3].av() && h.c[n3].cG == 400) {
                    n2 = n3;
                    break;
                }
                ++n3;
            }
        }
        if (n2 < 0) {
            e_0.B("B\u1ea1n c\u1ea7n th\u1ebb \u0111\u1eb7t t\u00ean \u0111\u1ec7 t\u1eed, mua t\u1ea1i Santa");
            return;
        }
        String string3 = string2 = string == null ? "" : string.trim();
        if (string2.length() == 0) {
            e_0.B("T\u00ean kh\u00f4ng h\u1ee3p l\u1ec7");
            return;
        }
        if (string2.length() > 10) {
            e_0.B("T\u00ean qu\u00e1 d\u00e0i");
            return;
        }
        int n4 = 0;
        while (n4 < string2.length()) {
            char c2 = string2.charAt(n4);
            if (!(c2 >= 'a' && c2 <= 'z' || c2 >= 'A' && c2 <= 'Z' || c2 >= '0' && c2 <= '9')) {
                e_0.B("T\u00ean kh\u00f4ng \u0111\u01b0\u1ee3c ch\u1ee9a k\u00fd t\u1ef1 \u0111\u1eb7c bi\u1ec7t");
                return;
            }
            ++n4;
        }
        h.hQ = string2.toLowerCase();
        w_0 w_02 = w_0Array[n2];
        --w_02.xh;
        if (w_02.xh <= 0) {
            w_02.clear();
        }
        gA = false;
        a.a.l.a_c_0_b(h);
        v_0.m(h);
        r_0.a().fL();
        a.a.l.A("C\u1ea3m \u01a1n s\u01b0 ph\u1ee5 \u0111\u00e3 \u0111\u1eb7t cho con t\u00ean " + string2);
    }

    private static void void_e(H h) {
        if (h == null || !h.gN || h.aZ != 1) {
            return;
        }
        gD = !gD;
        a.a.l.c(h, c_0.a_c_0_b());
        a.a.l.A("B\u1ed1 M\u00e0y L\u00e0 B\u01b0 N\u00e8 !! B\u01b0..B\u01b0..B\u01b0..Ma..Nh\u00e2n..B\u01b0....");
    }

    public static boolean j(byte[] byArray) {
        H h = r_0.a().var_a_a_H_b;
        if (h == null || !h.gN) {
            c_0.a_c_0_a().var_boolean_J = false;
            return true;
        }
        a.a.l.void_h(h);
        a.a.l.a_c_0_b(h);
        a.a.l.void_i(h);
        return true;
    }

    public static boolean k(byte[] byArray) {
        int n2;
        H h;
        block16: {
            block15: {
                block14: {
                    block13: {
                        block12: {
                            if (NamekPermanentFusion.tryHandle(byArray)) {
                                return true;
                            }
                            h = r_0.a().var_a_a_H_b;
                            if (h == null || !h.gN) {
                                return true;
                            }
                            try {
                                n2 = new DataInputStream(new ByteArrayInputStream(byArray)).readUnsignedByte();
                                if (n2 >= 0 && n2 <= 5) break block12;
                                return true;
                            }
                            catch (Exception exception) {}
                        }
                        if (h.bc == 0) break block13;
                        e_0.B("Kh\u00f4ng th\u1ec3 th\u1ef1c hi\u1ec7n khi \u0111ang h\u1ee3p th\u1ec3");
                        return true;
                    }
                    if (n2 != 4) break block14;
                    a.a.l.a(h, (byte)4);
                    return true;
                }
                if (n2 != 5) break block15;
                e_0.B("H\u00e3y ch\u1ecdn H\u1ee3p th\u1ec3 ho\u1eb7c s\u1eed d\u1ee5ng B\u00f4ng tai Porata");
                return true;
            }
            h.bb = (byte)n2;
            c_0 c_02 = c_0.a_c_0_b();
            a.a.l.m(c_02);
            if (h.yv > 0) break block16;
            c_02.var_byte_b = (byte)3;
            if (n2 == 3) {
                a.a.l.fC();
            }
            r_0.a().fL();
            return true;
        }
        c_02.var_byte_b = (byte)n2;
        if (n2 == 3) {
            a.a.l.fC();
        } else {
            a.a.l.a_c_0_a(h);
        }
        r_0.a().fL();
        a.a.l.A(n2 == 0 ? "Ok con theo s\u01b0 ph\u1ee5" : (n2 == 1 ? "Ok con s\u1ebd b\u1ea3o v\u1ec7 s\u01b0 ph\u1ee5" : (n2 == 2 ? "Ok s\u01b0 ph\u1ee5 \u0111\u1ec3 con lo cho" : "OK con v\u1ec1, bibi s\u01b0 ph\u1ee5")));
        return true;
    }

    public static boolean l(byte[] byArray) {
        return true;
    }

    public static boolean x(int n2) {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return false;
        }
        if (!h.gN) {
            e_0.B("Y\u00eau c\u1ea7u ph\u1ea3i c\u00f3 \u0111\u1ec7 t\u1eed");
            return true;
        }
        if (h.bc != 0) {
            if (h.bc == 4) {
                e_0.B("Kh\u00f4ng th\u1ec3 th\u1ef1c hi\u1ec7n");
                return true;
            }
            a.a.l.a(h, false);
            return true;
        }
        if (h.yv <= 0) {
            e_0.B("Y\u00eau c\u1ea7u ph\u1ea3i c\u00f3 \u0111\u1ec7 t\u1eed v\u00e0 \u0111\u1ec7 t\u1eed c\u00f2n s\u1ed1ng");
            return true;
        }
        byte by2 = n2 == 921 ? (byte)8 : (n2 == 1819 ? (byte)9 : 6);
        a.a.l.a(h, by2);
        return true;
    }

    private static boolean a(H h, byte by2) {
        long l2 = ServerGameClock.nowMillis();
        if (h == null || !h.gN || h.yv <= 0) {
            e_0.B("Y\u00eau c\u1ea7u ph\u1ea3i c\u00f3 \u0111\u1ec7 t\u1eed v\u00e0 \u0111\u1ec7 t\u1eed c\u00f2n s\u1ed1ng");
            return false;
        }
        if (h.bc != 0) {
            e_0.B("Kh\u00f4ng th\u1ec3 th\u1ef1c hi\u1ec7n");
            return false;
        }
        if (l2 - bE < 5000L) {
            int n2 = (int)((5000L - (l2 - bE) + 999L) / 1000L);
            e_0.B("Vui l\u00f2ng \u0111\u1ee3i " + n2 + " gi\u00e2y n\u1eefa");
            return false;
        }
        h.bc = by2;
        h.cm = by2 == 4 ? l2 + 600000L : 0L;
        h.bb = (byte)4;
        c_0 c_02 = c_0.a_c_0_b();
        c_02.var_byte_b = (byte)4;
        c_02.var_byte_n = 0;
        c_02.var_boolean_ad = false;
        bB = 0L;
        bA = 0L;
        bz = 0L;
        wL = 0;
        wK = 0;
        a.a.l.fB();
        a.a.l.fC();
        a.a.x.b(h, true);
        c_0 c_03 = c_0.a_c_0_a();
        c_03.var_long_c = c_03.var_long_d;
        c_03.var_long_b = c_03.var_long_e;
        h.xF = (int)c_03.var_long_c;
        h.xG = (int)c_03.var_long_b;
        a.a.l.o(by2 == 8 || by2 == 9 ? (byte)6 : by2);
        a.a.l.void_f(h);
        r_0.a().fL();
        e_0.B(by2 == 4 ? "L\u01b0\u1ee1ng Long Nh\u1ea5t Th\u1ec3" : "H\u1ee3p th\u1ec3 b\u1eb1ng B\u00f4ng tai Porata");
        System.out.println(">>>> OFFLINE DISCIPLE: fusion type=" + by2);
        return true;
    }

    private static void a(H h, boolean bl2) {
        if (h == null || h.bc == 0) {
            return;
        }
        h.bc = 0;
        h.cm = 0L;
        h.bb = 1;
        c_0.a_c_0_b().var_byte_b = 1;
        bE = ServerGameClock.nowMillis();
        a.a.x.b(h, true);
        a.a.l.o((byte)0);
        a.a.l.void_f(h);
        r_0.a().fL();
        e_0.B(bl2 ? "\u0110\u00e3 h\u1ebft th\u1eddi gian h\u1ee3p th\u1ec3" : "\u0110\u00e3 t\u00e1ch h\u1ee3p th\u1ec3");
        System.out.println(">>>> OFFLINE DISCIPLE: unfused");
    }

    private static void o(byte by2) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(by2);
            dataOutputStream.writeInt(c_0.a_c_0_a().var_int_y);
            dataOutputStream.flush();
            g_0.a().b(new av_0(125, byteArrayOutputStream.toByteArray()));
        }
        catch (Exception exception) {
            System.out.println(">> OFFLINE DISCIPLE: fusion effect failed");
        }
    }

    private static void void_f(H h) {
        bE bE2;
        bE bE3 = a.bE.a(3790);
        bE bE4 = a.bE.a(3901);
        if (h == null || h.bc != 4 || h.cm <= ServerGameClock.nowMillis()) {
            if (bE3 != null) {
                c_0.var_java_util_Vector_a.removeElement(bE3);
            }
            if (bE4 != null) {
                c_0.var_java_util_Vector_a.removeElement(bE4);
            }
            return;
        }
        int n2 = h.aX == 1 ? 3901 : 3790;
        bE bE5 = bE2 = n2 == 3901 ? bE3 : bE4;
        if (bE2 != null) {
            c_0.var_java_util_Vector_a.removeElement(bE2);
        }
        int n3 = (int)((h.cm - ServerGameClock.nowMillis() + 999L) / 1000L);
        bE bE6 = a.bE.a(n2);
        if (bE6 == null) {
            c_0.var_java_util_Vector_a.addElement(new bE((short)n2, n3));
        } else {
            int n4 = bE6.tj * 60 + bE6.ti;
            if (a.a.l.int_a(n4 - n3) > 2) {
                bE6.c(n3, false);
            }
        }
    }

    public static boolean i(int n2, int n3) {
        H h = r_0.a().var_a_a_H_b;
        if (h == null || !h.gN) {
            return true;
        }
        if (n2 == 6) {
            if (!a.a.l.a(h, h.e, n3)) {
                return true;
            }
        } else if (n2 == 7) {
            if (n3 < 0 || n3 >= h.b.length) {
                return true;
            }
            w_0 w_02 = h.b[n3];
            if (w_02 == null || w_02.av()) {
                return true;
            }
            int n4 = a.a.l.int_i(h);
            if (n4 < 0) {
                e_0.B("H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y");
                return true;
            }
            h.e[n4] = w_02;
            h.b[n3] = w_0.a();
        } else {
            return false;
        }
        a.a.x.b(h, true);
        a.a.l.a_c_0_b(h);
        r_0.a().fL();
        return true;
    }

    public static void t(int n2, int n3) {
        if (NewDisciple2.tryUseAtIndex(n2, n3)) {
            return;
        }
        H h = r_0.a().var_a_a_H_b;
        if (h == null || !h.gN || n3 < 0 || n3 >= h.c.length) {
            return;
        }
        w_0 w_02 = h.c[n3];
        if (w_02 == null || w_02.av()) {
            return;
        }
        boolean bl2 = false;
        boolean bl3 = false;
        if (n2 == 0) {
            int n4;
            bK bK2 = bW.a((short)w_02.cG);
            int n5 = n4 = bK2 == null ? -1 : a.a.l.K(bK2.aK);
            if (n4 >= 0) {
                bl3 = bl2 = a.a.l.a(h, h.c, n3);
            } else if (bK2 != null && bK2.aK == 6) {
                int n6 = A.g(w_02);
                int n7 = A.T(w_02.cG) + 1;
                if (n7 < 1) {
                    n7 = 1;
                }
                h.yv = (int)Math.min((long)a.a.l.int_a(h), (long)h.yv + (long)n6);
                h.yw = (int)Math.min((long)a.a.l.int_b(h), (long)h.yw + (long)n6);
                h.yx = a.a.l.a(h.yx + 100 * n7, 0, h.yy);
                --w_02.xh;
                if (w_02.xh <= 0) {
                    w_02.clear();
                }
                c_0 c_02 = c_0.a_c_0_b();
                a.a.l.b(h, c_02);
                a.a.l.n(c_02);
                bl2 = true;
            } else if (a.a.l.a(h, w_02)) {
                bl2 = true;
            } else {
                e_0.B("\u0110\u1ec7 t\u1eed kh\u00f4ng th\u1ec3 s\u1eed d\u1ee5ng v\u1eadt ph\u1ea9m n\u00e0y");
            }
        } else if (n2 == 1) {
            int n8 = a.a.g_0.a(h.e, w_02);
            if (n8 < 0) {
                e_0.B("H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y");
                return;
            }
            if (h.e[n8] != null && !h.e[n8].av()) {
                h.e[n8].xh += w_02.xh;
            } else {
                h.e[n8] = w_02;
            }
            h.c[n3] = w_0.a();
            bl2 = true;
        } else if (n2 == 2) {
            h.c[n3] = w_0.a();
            bl2 = true;
            e_0.B("\u0110\u00e3 b\u1ecf v\u1eadt ph\u1ea9m");
        }
        if (!bl2) {
            return;
        }
        a.a.x.b(h, bl3);
        a.a.l.a_c_0_b(h);
        r_0.a().fL();
    }

    public static boolean y(int n2) {
        if (NewDisciple2.isSpecialIndex(n2)) {
            return true;
        }
        H h = r_0.a().var_a_a_H_b;
        if (h == null || !h.gN || n2 < 0 || n2 >= h.c.length) {
            return false;
        }
        w_0 w_02 = h.c[n2];
        if (w_02 == null || w_02.av()) {
            return false;
        }
        bK bK2 = bW.a((short)w_02.cG);
        if (bK2 == null) {
            return false;
        }
        if (bK2.aK == 6) {
            return true;
        }
        if (a.a.l.K(bK2.aK) >= 0) {
            return a.a.l.a(h, w_02, bK2);
        }
        switch (w_02.cG) {
            case 400: 
            case 401: 
            case 402: 
            case 403: 
            case 404: 
            case 759: 
            case 1628: 
            case 1758: 
            case 1759: 
            case 1760: {
                return true;
            }
        }
        return false;
    }

    public static void aq(int n2) {
    }

    private static boolean a(H h, w_0[] w_0Array, int n2) {
        if (h.cj < 1500000L) {
            e_0.B("\u0110\u1ec7 t\u1eed ph\u1ea3i \u0111\u1ea1t 1tr5 s\u1ee9c m\u1ea1nh m\u1edbi c\u00f3 th\u1ec3 m\u1eb7c");
            return false;
        }
        if (w_0Array == null || n2 < 0 || n2 >= w_0Array.length) {
            return false;
        }
        w_0 w_02 = w_0Array[n2];
        if (w_02 == null || w_02.av()) {
            return false;
        }
        bK bK2 = bW.a((short)w_02.cG);
        if (bK2 == null) {
            return false;
        }
        if (bK2.aL < 3 && bK2.aL != h.ba && !NewDisciple.isNew(h)) {
            e_0.B("Trang b\u1ecb kh\u00f4ng ph\u00f9 h\u1ee3p!");
            return false;
        }
        long l2 = CL.requiredPower(bK2);
        w_02.fU();
        int n3 = 0;
        while (n3 < w_02.xk) {
            if (w_02.cE[n3] == 21) {
                l2 = (long)w_02.cF[n3] * 1000000000L;
                break;
            }
            ++n3;
        }
        if (h.cj < l2) {
            e_0.B("S\u1ee9c m\u1ea1nh kh\u00f4ng \u0111\u1ee7 y\u00eau c\u1ea7u!");
            return false;
        }
        n3 = a.a.l.K(bK2.aK);
        if (n3 < 0 || n3 >= h.b.length) {
            e_0.B("\u0110\u1ec7 t\u1eed kh\u00f4ng th\u1ec3 m\u1eb7c v\u1eadt ph\u1ea9m n\u00e0y");
            return false;
        }
        if ((w_02.cG == 691 || w_02.cG == 692 || w_02.cG == 693) && a.a.l.d(h, 0) && a.a.l.d(h, 5)) {
            e_0.B("Vui l\u00f2ng c\u1edfi \u00e1o \u0111\u1ec3 c\u00f3 th\u1ec3 s\u1eed d\u1ee5ng!");
            return false;
        }
        w_0 w_03 = h.b[n3];
        h.b[n3] = w_02;
        w_0Array[n2] = w_03 == null ? w_0.a() : w_03;
        return true;
    }

    private static boolean a(H h, w_0 w_02, bK bK2) {
        if (h.cj < 1500000L) {
            return false;
        }
        if (bK2.aL < 3 && bK2.aL != h.ba && !NewDisciple.isNew(h)) {
            return false;
        }
        long l2 = CL.requiredPower(bK2);
        w_02.fU();
        int n2 = 0;
        while (n2 < w_02.xk) {
            if (w_02.cE[n2] == 21) {
                l2 = (long)w_02.cF[n2] * 1000000000L;
                break;
            }
            ++n2;
        }
        if (h.cj < l2) {
            return false;
        }
        n2 = a.a.l.K(bK2.aK);
        if (n2 < 0 || n2 >= h.b.length) {
            return false;
        }
        return w_02.cG != 691 && w_02.cG != 692 && w_02.cG != 693 || !a.a.l.d(h, 0) || !a.a.l.d(h, 5);
    }

    private static boolean a(H h, w_0 w_02) {
        if (NewDisciple2.isItem(w_02)) {
            return NewDisciple2.use(h, w_02);
        }
        boolean bl2 = false;
        switch (w_02.cG) {
            case 400: {
                e_0.B("H\u00e3y chat: ten con la [t\u00ean mu\u1ed1n \u0111\u1eb7t]");
                return true;
            }
            case 401: {
                bl2 = a.a.l.ao();
                break;
            }
            case 402: 
            case 403: 
            case 404: 
            case 759: {
                bl2 = a.a.l.A(w_02.cG);
                break;
            }
            case 1628: {
                a.a.x.t(h);
                bl2 = true;
                break;
            }
            case 1758: 
            case 1759: 
            case 1760: {
                bl2 = a.a.l.B(w_02.cG);
                break;
            }
            default: {
                return false;
            }
        }
        if (bl2) {
            --w_02.xh;
            if (w_02.xh <= 0) {
                w_02.clear();
            }
        }
        return bl2;
    }

    public static void fA() {
        by = 0L;
        bt = 0L;
        var_long_aW = 0L;
        br = 0L;
        bq = 0L;
        wF = Integer.MIN_VALUE;
        wE = Integer.MIN_VALUE;
        wD = Integer.MIN_VALUE;
        wC = Integer.MIN_VALUE;
        bw = 0L;
        bu = 0L;
        wI = Integer.MIN_VALUE;
        wH = Integer.MIN_VALUE;
        i = null;
        x = null;
        j = null;
        y = null;
        bB = 0L;
        bA = 0L;
        bz = 0L;
        wL = 0;
        wK = 0;
        a.a.l.fB();
        gA = false;
        gB = false;
        a.a.l.fC();
    }

    public static void d() {
        boolean bl2;
        Object object;
        if (DH23.isRuntimeActive() && (object = r_0.a().var_a_a_H_b) != null && ((H)object).gN && ((H)object).bc == 0) {
            ((H)object).bb = (byte)3;
            c_0 c_02 = c_0.a_c_0_b();
            if (c_02 != null) {
                c_02.var_byte_b = (byte)3;
            }
            a.a.l.fC();
            return;
        }
        a.a.l.zzDiscUpdateTdhsChar();
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            c_0.a_c_0_a().var_boolean_J = false;
            return;
        }
        c_0.a_c_0_a().var_boolean_J = h.gN;
        if (!h.gN) {
            return;
        }
        a.a.l.void_h(h);
        boolean bl3 = a.a.l.boolean_a(h);
        if (h.bc != 0) {
            if (h.bc == 4 && h.cm > 0L && ServerGameClock.nowMillis() >= h.cm) {
                a.a.l.a(h, true);
                return;
            }
            h.bb = (byte)4;
            c_0 c_03 = c_0.a_c_0_b();
            c_03.var_byte_b = (byte)4;
            c_0.a_c_0_a().var_boolean_j = true;
            a.a.l.fC();
            a.a.l.void_f(h);
            if (bl3) {
                a.a.x.b(h, true);
            }
            return;
        }
        a.a.l.void_f(h);
        if (h.yv <= 0) {
            c_0.a_c_0_b().var_byte_b = (byte)3;
        }
        if (h.yv <= 0) {
            long l2;
            long l3 = ServerGameClock.nowMillis();
            if (bx == 0L) {
                bx = l3 + 20000L + 10000L;
            }
            if (l3 < (l2 = bx - 10000L)) {
                return;
            }
            a.a.l.fC();
            if (l3 < bx) {
                return;
            }
            bx = 0L;
            h.yv = h.yq;
            h.yw = h.yr;
            c_0 c_04 = c_0.a_c_0_b();
            c_0 c_05 = c_0.a_c_0_a();
            c_04.var_int_p = c_05.var_int_p;
            c_04.var_int_q = c_05.var_int_q;
            c_04.var_int_g = c_04.var_int_p;
            c_04.var_int_h = c_04.var_int_q;
            c_04.var_a_bT_a = null;
            c_04.var_a_O_f.aL();
            c_04.var_int_s = 0;
            c_04.var_int_r = 0;
            a.a.l.a_c_0_b(h);
            c_04.Z();
            c_04.var_long_c = h.yv;
            c_04.var_long_b = h.yw;
            a.a.l.A("S\u01b0 ph\u1ee5 \u01a1i, con \u0111\u00e2y n\u00e8!");
            return;
        }
        if (h.bb == 3) {
            a.a.l.fC();
            return;
        }
        c_0 c_06 = a.a.l.a_c_0_a(h);
        c_0 c_07 = c_0.a_c_0_a();
        long l4 = ServerGameClock.nowMillis();
        a.a.l.void_a(h, c_06, l4);
        a.a.l.d(h, l4);
        a.a.l.b(h, c_06, l4);
        a.a.l.b(h, c_06);
        if (zzDiscSkill4RecoverAt > 0L && l4 >= zzDiscSkill4RecoverAt) {
            zzDiscSkill4RecoverAt = 0L;
            c_06.var_a_bo_0_a = null;
            c_06.var_a_bx_0_a = null;
            c_06.var_a_aK_a = null;
        }
        if (h.bb == 0) {
            c_06.var_a_m_a = null;
            c_06.var_a_c_0_a = null;
            c_06.var_a_c_0_arr_b = null;
            c_06.var_a_aK_a = null;
            c_06.var_a_bo_0_a = null;
            c_06.var_a_bx_0_a = null;
            i = null;
            j = null;
            x = null;
            y = null;
            a.a.l.a(c_06, c_07, 50);
            return;
        }
        if (a.a.l.zzDiscTryRegen(h, c_06, l4)) {
            return;
        }
        a.a.l.c(h, c_06);
        a.a.l.g(l4);
        if (a.a.l.a(h, c_06, c_07)) {
            return;
        }
        if (a.a.l.boolean_a(c_06, c_07, l4)) {
            return;
        }
        if (c_06.var_a_bo_0_a != null || c_06.var_a_bx_0_a != null) {
            return;
        }
        int n2 = a.a.l.b(c_06.var_int_p, c_06.var_int_q, c_07.var_int_p, c_07.var_int_q);
        if (h.bb == 1 && n2 > 500 || h.bb == 2 && n2 > 500) {
            c_06.var_a_m_a = null;
            a.a.l.a(c_06, c_07, 50);
            return;
        }
        if (a.a.l.boolean_a(h, c_06, l4)) {
            return;
        }
        c_0 c_08 = a.a.l.a_c_0_a(h, c_06);
        m m2 = a.a.l.a_m_a(h, c_06);
        if (c_08 != null && (m2 == null || a.a.l.b(c_06.var_int_p, c_06.var_int_q, c_08.var_int_p, c_08.var_int_q) <= a.a.l.b(c_06.var_int_p, c_06.var_int_q, m2.cp, m2.cq))) {
            boolean bl4;
            c_06.var_a_m_a = null;
            int n3 = a.a.l.b(c_06.var_int_p, c_06.var_int_q, c_08.var_int_p, c_08.var_int_q);
            object = a.a.l.a_aK_a(c_06, n3, l4);
            boolean bl5 = bl4 = object != null && c_06.var_a_aK_arr_a != null && c_06.var_a_aK_arr_a.length > 1 && object == c_06.var_a_aK_arr_a[1];
            if (n3 > 50 && !bl4) {
                a.a.l.c(c_06, c_08.var_int_p, c_08.var_int_q);
                return;
            }
            if (!bl4 && a.a.l.a(c_06, c_08.var_int_p, c_08.var_int_q, n3)) {
                return;
            }
            if (!a.a.l.zzDiscInRange(c_06.var_int_p, c_06.var_int_q, c_08.var_int_p, c_08.var_int_q, (aK)object)) {
                a.a.l.c(c_06, c_08.var_int_p, c_08.var_int_q);
                return;
            }
            a.a.l.a(h, c_06, c_08, (aK)object, l4);
            return;
        }
        if (m2 == null) {
            c_06.var_a_m_a = null;
            c_06.var_a_c_0_a = null;
            c_06.var_a_c_0_arr_b = null;
            if (a.a.l.b(c_06.var_int_p, c_06.var_int_q, c_07.var_int_p, c_07.var_int_q) >= 45) {
                a.a.l.a(c_06, c_07, 50);
            } else if (h.bb == 0) {
                a.a.l.a(c_06, c_07, 50);
            } else {
                a.a.l.void_a(c_06, c_07, l4);
            }
            return;
        }
        c_06.var_a_c_0_a = null;
        c_06.var_a_c_0_arr_b = null;
        c_06.var_a_m_a = m2;
        int n4 = a.a.l.b(c_06.var_int_p, c_06.var_int_q, m2.cp, m2.cq);
        object = a.a.l.a_aK_a(c_06, n4, l4);
        boolean bl6 = bl2 = object != null && c_06.var_a_aK_arr_a != null && c_06.var_a_aK_arr_a.length > 1 && object == c_06.var_a_aK_arr_a[1];
        if (n4 > 50 && !bl2) {
            if (h.bb == 1) {
                return;
            }
            a.a.l.c(c_06, m2.cp, m2.cq);
            return;
        }
        if (!bl2 && a.a.l.a(c_06, m2.cp, m2.cq, n4)) {
            return;
        }
        if (!a.a.l.zzDiscInRange(c_06.var_int_p, c_06.var_int_q, m2.cp, m2.cq, (aK)object)) {
            a.a.l.c(c_06, m2.cp, m2.cq);
            return;
        }
        a.a.l.a(h, c_06, m2, (aK)object, l4);
    }

    public static c_0 f() {
        H h = r_0.a().var_a_a_H_b;
        if (h == null || !h.gN || h.yv <= 0 || h.bb == 3 || h.bb == 4 || h.bc != 0) {
            return null;
        }
        c_0 c_02 = c_0.a_c_0_b();
        int n2 = 0;
        while (n2 < am.U.size()) {
            if (am.U.elementAt(n2) == c_02) {
                return c_02;
            }
            ++n2;
        }
        return null;
    }

    public static boolean boolean_a(long l2) {
        if (DH23.isRuntimeActive()) {
            return false;
        }
        H h = r_0.a().var_a_a_H_b;
        return h != null && h.gN && a.a.l.c(h, 105) && l2 >= var_long_aW + 5000L;
    }

    public static void g(m m2) {
        H h = r_0.a().var_a_a_H_b;
        if (h == null || m2 == null || h.yv <= 0) {
            return;
        }
        if (h.bb != 1 && h.bb != 2) {
            return;
        }
        y = null;
        j = m2;
    }

    public static void l(c_0 c_02) {
        H h = r_0.a().var_a_a_H_b;
        if (h == null || c_02 == null || h.yv <= 0) {
            return;
        }
        if (h.bb != 1 && h.bb != 2) {
            return;
        }
        j = null;
        y = c_02;
    }

    public static boolean h(m m2) {
        return a.a.l.a(m2, 110);
    }

    public static boolean a(m m2, int n2) {
        H h = r_0.a().var_a_a_H_b;
        c_0 c_02 = c_0.a_c_0_b();
        return h != null && h.gN && h.bb != 0 && h.bb != 3 && h.yv > 0 && c_02.var_a_m_a == m2 && a.a.l.int_a(c_02.var_int_p - m2.cp) <= n2 && a.a.l.int_a(c_02.var_int_q - m2.cq) <= 80;
    }

    public static boolean z(int n2) {
        boolean bl2;
        H h = r_0.a().var_a_a_H_b;
        c_0 c_02 = c_0.a_c_0_a();
        if (h == null || !h.gN || c_02 == null) {
            return false;
        }
        c_0 c_03 = c_0.a_c_0_b();
        if (c_02.var_a_c_0_a != c_03) {
            return false;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        int n3 = a.a.l.int_a(h);
        int n4 = a.a.l.int_b(h);
        int n5 = (int)((long)n3 * (long)n2 / 100L);
        int n6 = (int)((long)n4 * (long)n2 / 100L);
        if (n5 < 1) {
            n5 = 1;
        }
        if (n6 < 1) {
            n6 = 1;
        }
        boolean bl3 = bl2 = h.yv <= 0;
        if (bl2) {
            h.yv = n5 > n3 ? n3 : n5;
            h.yw = n6 > n4 ? n4 : n6;
            bx = 0L;
            c_03 = a.a.l.a_c_0_a(h);
            c_03.Z();
            c_03.var_long_c = h.yv;
            c_03.var_long_b = h.yw;
            c_03.var_int_w = (byte)(ba.c(c_03.var_int_p, c_03.var_int_q, 2) ? 1 : 4);
            a.a.l.m(c_03);
            System.out.println(">>>> OFFLINE DISCIPLE: revived by Tri Thuong hp=" + h.yv + " ki=" + h.yw);
        } else {
            long l2 = (long)h.yv + (long)n5;
            long l3 = (long)h.yw + (long)n6;
            h.yv = (int)(l2 > (long)n3 ? (long)n3 : l2);
            h.yw = (int)(l3 > (long)n4 ? (long)n4 : l3);
            a.a.l.b(h, c_03);
        }
        return true;
    }

    public static void b(m m2, long l2) {
        long l3;
        int n2;
        H h = r_0.a().var_a_a_H_b;
        if (h == null || !h.gN || h.yv <= 0) {
            return;
        }
        c_0 c_02 = c_0.a_c_0_b();
        if (ServerGameClock.nowMillis() < bz) {
            if (l2 > (long)a.a.l.int_a(h)) {
                bz = 0L;
                c_02.var_boolean_ad = false;
            }
            l2 = 1L;
        }
        if ((n2 = a.a.l.b(h, 108) + a.a.l.b(h, 111)) > 90) {
            n2 = 90;
        }
        if (n2 > 0 && a.a.l.int_w(100) < n2) {
            c_02.a(0L, 0L, false, true);
            return;
        }
        int n3 = a.a.l.b(h, 94);
        if (n3 > 86) {
            n3 = 86;
        }
        if (n3 > 0) {
            l2 -= l2 / 100L * (long)n3;
        }
        long l4 = l2;
        l2 = a.a.l.zzDiscBuaIncoming(h, l2);
        l2 = l4 - (long)a.a.l.d(h);
        if (l2 < 1L) {
            l2 = 1L;
        }
        if (l2 > (long)h.yv) {
            l2 = h.yv;
        }
        c_02.a(l2, 0L, false, true);
        h.yv = (int)c_02.var_long_c;
        int n4 = a.a.l.b(h, 97);
        if (n4 > 0 && m2 != null && m2.var_long_B > 0L && (l3 = l2 * (long)n4 / 100L) > 0L) {
            GTLFix.discipleHit(m2.cF, a.a.l.int_a(l3), false);
        }
        if (h.yv <= 0) {
            h.yv = 0;
            if (h.bc != 0) {
                a.a.l.a(h, false);
            }
            bx = ServerGameClock.nowMillis() + 20000L + 10000L;
            c_02.var_byte_b = (byte)3;
            c_02.a((short)c_02.var_int_p, (short)c_02.var_int_q);
            a.a.l.A("S\u01b0 ph\u1ee5 \u01a1i c\u1ee9u con");
        }
    }

    public static void ar(int n2) {
        a.a.l.e(n2, false);
    }

    public static void e(int n2, boolean bl2) {
        c_0 c_02;
        long l2;
        long l3;
        H h = r_0.a().var_a_a_H_b;
        if (h == null || !h.gN) {
            return;
        }
        long l4 = n2 < 1 ? 1 : n2;
        l4 = RewardLootFix.applyDiscipleReward(h, l4);
        l4 = a.a.l.zzDiscBuaDouble(h, l4);
        if (h.xV > 0) {
            l4 = a.a.l.a(l4, h.xV);
        }
        if (a.a.x.h(h)) {
            l4 = l4 <= 0x3FFFFFFFFFFFFFFFL ? (l4 *= 2L) : Long.MAX_VALUE;
        }
        if (bl2) {
            l4 = 1L;
        }
        if ((l3 = (l2 = RewardLootFix.awardDiscipleCombat(h, l4, l4)) / 2L) > 0L) {
            V.a(h, l3, l3);
            c_02 = c_0.a_c_0_a();
            c_02.var_long_a = h.bT;
            c_02.var_long_i = h.bU;
        }
        a.a.l.void_h(h);
        c_02 = c_0.a_c_0_b();
        c_02.var_long_i = h.ck;
        a.a.l.d(h, c_02);
        if (l2 > 0L && c_02 != null) {
            am.a("+" + l2, c_02.var_int_p, c_02.var_int_q - c_02.var_int_P, 0, -4, 2);
        }
    }

    public static void f(long l2) {
        H h = r_0.a().var_a_a_H_b;
        if (h == null || !h.gN) {
            e_0.B("B\u1ea1n ch\u01b0a c\u00f3 \u0111\u1ec7 t\u1eed");
            return;
        }
        V.L(h);
        long l3 = V.b(h, l2, l2);
        if (l3 <= 0L) {
            e_0.B("S\u1ee9c m\u1ea1nh \u0111\u1ec7 t\u1eed \u0111\u00e3 \u0111\u1ea1t t\u1ed1i \u0111a 1.000 t\u1ef7");
            return;
        }
        a.a.l.void_h(h);
        a.a.l.a_c_0_b(h);
        r_0.a().fL();
        e_0.B("\u0110\u00e3 c\u1ed9ng " + l3 + " TNSM cho \u0111\u1ec7 t\u1eed" + (l3 < l2 ? " (\u0111\u1ea1t t\u1ed1i \u0111a 1.000 t\u1ef7)" : ""));
    }

    public static void u(int n2, int n3) {
        H h = r_0.a().var_a_a_H_b;
        if (h == null || !h.gN || h.bb == 3 || h.yv <= 0) {
            return;
        }
        long l2 = (long)h.yv + (long)n2;
        long l3 = (long)h.yw + (long)n2;
        int n4 = a.a.l.int_a(h);
        int n5 = a.a.l.int_b(h);
        h.yv = (int)(l2 > (long)n4 ? (long)n4 : l2);
        h.yw = (int)(l3 > (long)n5 ? (long)n5 : l3);
        h.yx = a.a.l.a(h.yx + 100 * (n3 < 1 ? 1 : n3), 0, h.yy);
        c_0 c_02 = c_0.a_c_0_b();
        a.a.l.b(h, c_02);
        a.a.l.n(c_02);
        a.a.l.A("C\u00e1m \u01a1n s\u01b0 ph\u1ee5");
    }

    public static boolean A(int n2) {
        int n3;
        H h = r_0.a().var_a_a_H_b;
        if (h == null || !h.gN) {
            e_0.B("Kh\u00f4ng th\u1ec3 th\u1ef1c hi\u1ec7n");
            return false;
        }
        int n4 = n2 == 402 ? 0 : (n2 == 403 ? 1 : (n2 == 404 ? 2 : (n3 = n2 == 759 ? 3 : -1)));
        if (n3 < 0 || n3 >= h.cV.length || h.cV[n3] < 0) {
            e_0.B("Kh\u00f4ng th\u1ec3 th\u1ef1c hi\u1ec7n");
            return false;
        }
        aK aK2 = al.a((short)h.cV[n3]);
        if (aK2 == null || aK2.a == null || aK2.og >= 7) {
            e_0.B("Kh\u00f4ng th\u1ec3 th\u1ef1c hi\u1ec7n");
            return false;
        }
        aK[] aKArray = aK2.a.b;
        if (aKArray == null || aK2.og >= aKArray.length || aKArray[aK2.og] == null) {
            e_0.B("Kh\u00f4ng th\u1ec3 th\u1ef1c hi\u1ec7n");
            return false;
        }
        aK aK3 = aKArray[aK2.og];
        h.cV[n3] = aK3.Q;
        h.cW[n3] = aK3.og;
        a.a.l.void_a(h, c_0.a_c_0_b());
        a.a.l.A("C\u00e1m \u01a1n s\u01b0 ph\u1ee5");
        return true;
    }

    public static boolean B(int n2) {
        int n3;
        H h = r_0.a().var_a_a_H_b;
        if (h == null || !h.gN) {
            e_0.B("Ng\u01b0\u01a1i l\u00e0m g\u00ec c\u00f3 \u0111\u1ec7 t\u1eed?");
            return false;
        }
        int n4 = n2 == 1758 ? 1 : (n2 == 1759 ? 2 : (n3 = n2 == 1760 ? 3 : -1));
        if (n3 < 0) {
            return false;
        }
        if (h.cV[n3] < 0) {
            e_0.B("\u00cdt nh\u1ea5t \u0111\u1ec7 t\u1eed ng\u01b0\u01a1i ph\u1ea3i c\u00f3 chi\u00eau " + (n3 + 1) + " ch\u1ee9!");
            return true;
        }
        int n5 = h.cV[n3];
        int n6 = a.a.l.J(n3);
        if (n3 == 1) {
            while (n6 == n5) {
                n6 = a.a.l.J(n3);
            }
        }
        h.cV[n3] = n6;
        h.cW[n3] = 1;
        a.a.l.void_a(h, c_0.a_c_0_b());
        a.a.l.A("C\u00e1m \u01a1n s\u01b0 ph\u1ee5");
        return true;
    }

    public static boolean ap() {
        H h = r_0.a().var_a_a_H_b;
        if (h == null || !h.gN) {
            e_0.B("Ng\u01b0\u01a1i l\u00e0m g\u00ec c\u00f3 \u0111\u1ec7 t\u1eed?");
            return false;
        }
        if (h.cV[1] < 0) {
            e_0.B("\u00cdt nh\u1ea5t \u0111\u1ec7 t\u1eed ng\u01b0\u01a1i ph\u1ea3i c\u00f3 chi\u00eau 2 ch\u1ee9!");
            return false;
        }
        int n2 = h.cV[1];
        int n3 = a.a.l.J(1);
        while (n3 == n2) {
            n3 = a.a.l.J(1);
        }
        h.cV[1] = n3;
        h.cW[1] = 1;
        if (h.cV[2] >= 0) {
            h.cV[2] = a.a.l.J(2);
            h.cW[2] = 1;
        }
        a.a.l.void_a(h, c_0.a_c_0_b());
        return true;
    }

    static void void_g(H h) {
        if (h != null && h.gN) {
            a.a.l.a_c_0_b(h);
        }
    }

    private static void void_h(H h) {
        int n2;
        boolean bl2 = false;
        if (NewDisciple.unlockSkill5(h)) {
            bl2 = true;
        }
        if (h.cj >= 150000000L && h.cV[1] < 0) {
            h.cV[1] = n2 = a.a.l.J(1);
            h.cW[1] = 1;
            bl2 = true;
        }
        if (h.cj >= 1500000000L && h.cV[2] < 0) {
            h.cV[2] = n2 = a.a.l.J(2);
            h.cW[2] = 1;
            bl2 = true;
        }
        if (h.cj >= 20000000000L && h.cV[3] < 0) {
            h.cV[3] = n2 = a.a.l.J(3);
            h.cW[3] = 1;
            bl2 = true;
        }
        if (bl2) {
            a.a.l.void_a(h, c_0.a_c_0_b());
            r_0.a().fL();
            System.out.println(">>>> OFFLINE DISCIPLE: power skill unlocked at " + h.cj);
        }
    }

    private static void void_a(H h, c_0 c_02) {
        aK[] aKArray = c_02.var_a_aK_arr_a;
        c_02.var_a_aK_arr_a = new aK[5];
        int n2 = 0;
        while (n2 < c_02.var_a_aK_arr_a.length) {
            if (h.cV[n2] >= 0) {
                aK aK2 = al.a((short)h.cV[n2]);
                int n3 = h.cW[n2];
                if (aK2 != null && aK2.a != null && aK2.a.b != null && n3 > 0 && n3 <= aK2.a.b.length && aK2.a.b[n3 - 1] != null) {
                    aK aK3 = aK2.a.b[n3 - 1];
                    if (aK3.og == n3) {
                        aK2 = aK3;
                        h.cV[n2] = aK3.Q;
                    }
                }
                c_02.var_a_aK_arr_a[n2] = a.a.l.a(aK2);
            }
            if (c_02.var_a_aK_arr_a[n2] == null) {
                c_02.var_a_aK_arr_a[n2] = new aK();
                c_02.var_a_aK_arr_a[n2].gZ = NewDisciple.lockedSkillText(h, n2);
            }
            if (n2 == 1 && h.cV[n2] >= 0) {
                c_02.var_a_aK_arr_a[n2].oh = 1000;
            }
            if (aKArray != null && n2 < aKArray.length && aKArray[n2] != null && c_02.var_a_aK_arr_a[n2] != null && aKArray[n2].Q == c_02.var_a_aK_arr_a[n2].Q) {
                c_02.var_a_aK_arr_a[n2].az = aKArray[n2].az;
            }
            ++n2;
        }
    }

    private static aK a(aK aK2) {
        if (aK2 == null) {
            return null;
        }
        aK aK3 = new aK();
        aK3.a = aK2.a;
        aK3.Q = aK2.Q;
        aK3.og = aK2.og;
        aK3.ay = aK2.ay;
        aK3.oh = aK2.oh;
        aK3.oi = aK2.oi;
        aK3.oj = aK2.oj;
        aK3.ok = aK2.ok;
        aK3.R = aK2.R;
        aK3.gZ = aK2.gZ;
        return aK3;
    }

    private static aK a_aK_a(c_0 c_02, int n2, long l2) {
        aK aK2;
        block13: {
            block14: {
                if (zzDiscCombatMode != 0) {
                    return a.a.l.zzDiscModeSelect(c_02, n2, l2);
                }
                if (c_02.var_a_aK_arr_a == null) {
                    return null;
                }
                if (c_02.var_a_aK_arr_a.length == 0) {
                    return null;
                }
                if (c_02.var_a_aK_arr_a.length > 2 && (aK2 = c_02.var_a_aK_arr_a[2]) != null && aK2.a != null && aK2.a.K == 9 && l2 - aK2.az >= (long)aK2.oh) {
                    return aK2;
                }
                Object object = r_0.a();
                if (object == null || (object = ((r_0)object).var_a_a_H_b) == null || !((H)object).gN || ((H)object).aZ < 2 || ((H)object).aZ > 4 || ((H)object).cV == null || ((H)object).cV.length <= 4 || ((H)object).cV[4] < 0 || c_02.var_a_aK_arr_a.length <= 4 || (aK2 = c_02.var_a_aK_arr_a[4]) == null || aK2.a == null || aK2.Q < 156 || aK2.Q > 185) break block13;
                int n3 = aK2.oh;
                if (n3 < 200) {
                    n3 = 200;
                }
                if ((n3 = w_0.applyDiscipleCooldownMillis(n3, (H)object, aK2)) < 200) {
                    n3 = 200;
                }
                if (l2 - var_long_aW < 100L || l2 - aK2.az < (long)n3 || ((H)object).yx <= 0) break block13;
                n3 = aK2.a.gE == 1 ? a.a.l.zzSafePercentCost(a.a.l.int_b((H)object), aK2.ok) : aK2.ok;
                if (n3 < 0) {
                    n3 = 0;
                }
                if (((H)object).yw < (n3 = w_0.scaleKaioDiscipleCost(n3, (H)object, aK2))) break block13;
                if (aK2.a.K != 9) break block14;
                n3 = a.a.l.int_a((H)object) / 10;
                if (n3 <= 0) {
                    n3 = 1;
                }
                if (((H)object).yv <= (n3 = w_0.scaleKaioDiscipleCost(n3, (H)object, aK2))) break block13;
            }
            return aK2;
        }
        if (n2 > 50 && c_02.var_a_aK_arr_a.length > 1 && (aK2 = c_02.var_a_aK_arr_a[1]) != null && aK2.a != null) {
            return aK2;
        }
        aK2 = c_02.var_a_aK_arr_a[0];
        if (aK2 != null && aK2.a != null) {
            return aK2;
        }
        return null;
    }

    private static boolean boolean_a(H h, c_0 c_02, long l2) {
        byte by2;
        aK aK2;
        if (c_02.var_a_aK_arr_a == null) {
            return false;
        }
        if (c_02.var_a_aK_arr_a.length > 2 && (aK2 = c_02.var_a_aK_arr_a[2]) != null && aK2.a != null) {
            by2 = aK2.a.K;
            if (by2 == 6 && a.a.l.a(h, aK2, l2) && a.a.l.zzDiscTdhsHasTarget(c_02, aK2)) {
                if (!a.a.l.a(h, c_02, aK2, l2)) {
                    return false;
                }
                int n2 = 120 + aK2.og * 30;
                int n3 = aK2.og + 2;
                n3 = w_0.applyDiscipleTdhsDuration(h, n3);
                a.a.l.zzDiscApplyTdhs(c_02, aK2, n3, l2);
                return true;
            }
            if (by2 == 8 && a.a.l.a(h, aK2, l2) && ((long)h.yv * 100L <= (long)a.a.l.int_a(h) * 20L || (long)h.yw * 100L <= (long)a.a.l.int_b(h) * 20L)) {
                if (!a.a.l.a(h, c_02, aK2, l2)) {
                    return false;
                }
                wL = 0;
                bB = l2 + 1000L;
                return true;
            }
        }
        if (c_02.var_a_aK_arr_a.length > 3 && (aK2 = c_02.var_a_aK_arr_a[3]) != null && aK2.a != null && a.a.l.a(h, aK2, l2)) {
            by2 = aK2.a.K;
            if (by2 == 19 && l2 >= bz) {
                if (!a.a.l.zzDiscHasCombat(h, c_02)) {
                    return false;
                }
                if (!a.a.l.a(h, c_02, aK2, l2)) {
                    return false;
                }
                bz = l2 + (long)(aK2.og + 2) * 5000L;
                c_02.var_boolean_ad = true;
                zzDiscSkill4RecoverAt = l2 + 1200L;
                return true;
            }
            if (by2 == 13 && l2 >= bA) {
                if (!a.a.l.zzDiscHasCombat(h, c_02)) {
                    return false;
                }
                if (!a.a.l.a(h, c_02, aK2, l2)) {
                    return false;
                }
                wK = aK2.og;
                if (wK < 1) {
                    wK = 1;
                }
                if (wK > 7) {
                    wK = 7;
                }
                bA = l2 + (long)(wK + 5) * 10000L;
                bA = w_0.applyDiscipleMonkeyEnd(h, l2, bA);
                c_02.var_byte_n = 1;
                a.a.l.zzSafeDoubleHp(h, a.a.l.int_a(h));
                zzDiscSkill4RecoverAt = l2 + 1200L;
                return true;
            }
            if (by2 == 12 && k == null) {
                if (!a.a.l.zzDiscHasCombat(h, c_02)) {
                    return false;
                }
                if (!a.a.l.a(h, c_02, aK2, l2)) {
                    return false;
                }
                a.a.l.void_a(c_02, aK2.og, l2);
                wM = w_0.applyDiscipleEggSpawn(h, wM, c_02.var_a_m_b);
                zzDiscSkill4RecoverAt = l2 + 1200L;
                return true;
            }
        }
        return false;
    }

    private static boolean a(H h, aK aK2, long l2) {
        if (aK2 == null || aK2.a == null || l2 - aK2.az < (long)aK2.oh || h.yx <= 0) {
            return false;
        }
        int n2 = aK2.a.gE == 1 ? a.a.l.zzSafePercentCost(a.a.l.int_b(h), aK2.ok) : aK2.ok;
        return h.yw >= (n2 < 0 ? 0 : n2);
    }

    private static boolean a(H h, c_0 c_02, aK aK2, long l2) {
        int n2;
        short s = aK2.Q;
        if (am.var_a_bo_0_arr_a == null || s < 0 || s >= am.var_a_bo_0_arr_a.length || am.var_a_bo_0_arr_a[s] == null) {
            return false;
        }
        int n3 = n2 = aK2.a.gE == 1 ? a.a.l.zzSafePercentCost(a.a.l.int_b(h), aK2.ok) : aK2.ok;
        if (n2 < 0) {
            n2 = 0;
        }
        if (h.yw < n2) {
            return false;
        }
        a.a.l.m(c_02);
        c_02.var_a_m_a = null;
        c_02.var_a_aK_a = aK2;
        c_02.var_int_X = aK2.a.K;
        h.yw -= n2;
        --h.yx;
        c_02.var_long_b = h.yw;
        c_02.var_int_ab = h.yx;
        aK2.az = l2;
        VegetaDiscipleSet.applyAtomicCooldown(h, aK2, l2);
        var_long_aW = l2;
        c_02.b(am.var_a_bo_0_arr_a[s], ba.c(c_02.var_int_p, c_02.var_int_q, 2) ? 0 : 1);
        return true;
    }

    private static void void_a(H h, c_0 c_02, long l2) {
        w_0.keepDiscipleEggImmortal(h, k);
        if (bz > 0L && l2 >= bz) {
            bz = 0L;
            c_02.var_boolean_ad = false;
            c_02.ac();
        }
        if (bA > 0L && l2 >= bA) {
            bA = 0L;
            wK = 0;
            c_02.var_byte_n = 0;
        }
        if (bB > 0L && l2 >= bB) {
            int n2 = c_02.var_a_aK_arr_a != null && c_02.var_a_aK_arr_a.length > 2 && c_02.var_a_aK_arr_a[2] != null ? c_02.var_a_aK_arr_a[2].og : 1;
            int n3 = n2 < 1 ? 4 : n2 + 3;
            a.a.l.zzSafeHealHp(h, a.a.l.int_a(h), n3);
            a.a.l.zzSafeHealKi(h, a.a.l.int_b(h), n3);
            long l3 = bB = ++wL >= 10 ? 0L : l2 + 1000L;
        }
        if (k != null) {
            m m2;
            if (l2 >= bC || a.a.l.k.var_long_B <= 0L) {
                a.a.l.fB();
            } else if (l2 - bD >= 1000L && (m2 = a.a.l.a_m_a(h, c_02)) != null && a.a.l.b(a.a.l.k.cp, a.a.l.k.cq, m2.cp, m2.cq) <= 300) {
                bD = l2;
                GTLFix.discipleHit(m2.cF, wM, false);
            }
        }
    }

    private static void b(H h, c_0 c_02, long l2) {
        int n2 = a.a.l.b(h, 8);
        if (n2 <= 0 || c_02 == null || h.yv <= 0 || l2 < br + 5000L) {
            return;
        }
        br = l2;
        long l3 = 0L;
        int n3 = 0;
        while (n3 < am.var_a_O_X.size()) {
            m m2 = (m)am.var_a_O_X.elementAt(n3);
            if (m2 != null && m2.var_long_B > 1L && !m2.aJ && a.a.l.b(c_02.var_int_p, c_02.var_int_q, m2.cp, m2.cq) <= 200) {
                int n4;
                long l4 = m2.var_long_C * (long)n2 / 100L;
                if (l4 < 1L) {
                    l4 = 1L;
                }
                if (l4 >= m2.var_long_B) {
                    l4 = m2.var_long_B - 1L;
                }
                if ((n4 = a.a.l.int_a(l4)) > 0 && PassiveTNSM.hit(m2.cF, n4, false, false)) {
                    l3 += (long)n4;
                }
            }
            ++n3;
        }
        if (l3 > 0L) {
            long l5 = (long)h.yv + l3;
            n3 = a.a.l.int_a(h);
            h.yv = (int)(l5 > (long)n3 ? (long)n3 : l5);
            c_02.var_long_c = h.yv;
        }
    }

    private static void d(H h, long l2) {
        long l3;
        if (l2 < bq + 30000L) {
            return;
        }
        bq = l2;
        if (h == null || h.yv <= 0) {
            return;
        }
        int n2 = a.a.l.int_a(h);
        int n3 = a.a.l.int_b(h);
        long l4 = (long)n2 / 100L + (long)a.a.l.b(h, 27);
        long l5 = (long)n3 / 100L + (long)a.a.l.b(h, 28);
        int n4 = a.a.l.b(h, 80) + a.a.l.b(h, 173);
        int n5 = a.a.l.b(h, 81) + a.a.l.b(h, 173);
        if (n4 != 0) {
            l4 += (long)n2 * (long)n4 / 100L;
        }
        if (n5 != 0) {
            l5 += (long)n3 * (long)n5 / 100L;
        }
        if (l4 > 0L) {
            l3 = (long)h.yv + l4;
            h.yv = (int)(l3 > (long)n2 ? (long)n2 : l3);
        }
        if (l5 > 0L) {
            l3 = (long)h.yw + l5;
            h.yw = (int)(l3 > (long)n3 ? (long)n3 : l3);
        }
    }

    private static void void_a(c_0 c_02, int n2, long l2) {
        if (n2 < 1) {
            n2 = 1;
        }
        if (n2 > 7) {
            n2 = 7;
        }
        int[] nArray = new int[]{8, 11, 32, 25, 43, 49, 50};
        int[] nArray2 = new int[]{30, 40, 50, 60, 70, 80, 90};
        long l3 = c_02.var_long_d * (long)nArray2[n2 - 1] / 100L;
        if (l3 < 1L) {
            l3 = 1L;
        }
        k = new m(c_02.var_int_y, false, false, false, false, false, nArray[n2 - 1], 1, l3, 0, l3, (short)(c_02.var_int_p + (c_02.var_int_x == 1 ? 40 : -40)), (short)c_02.var_int_q, 4, 0);
        a.a.l.k.aJ = true;
        c_02.var_a_m_b = k;
        c_02.var_int_Y = 30;
        am.var_a_O_X.b(k);
        wM = (int)Math.min(Integer.MAX_VALUE, c_02.var_long_f * (long)nArray2[n2 - 1] / 100L);
        bC = l2 + (long)(n2 + 5) * 20000L;
        bD = 0L;
    }

    private static void fB() {
        if (k == null) {
            return;
        }
        int n2 = am.var_a_O_X.size() - 1;
        while (n2 >= 0) {
            if (am.var_a_O_X.elementAt(n2) == k) {
                am.var_a_O_X.o(n2);
                break;
            }
            --n2;
        }
        c_0 c_02 = c_0.a_c_0_b();
        if (c_02 != null && c_02.var_a_m_b == k) {
            c_02.var_a_m_b = null;
        }
        k = null;
        bD = 0L;
        bC = 0L;
        wM = 0;
    }

    private static boolean boolean_a(H h) {
        boolean bl2 = false;
        int n2 = 0;
        while (n2 < 20) {
            int n3 = a.a.l.int_w(5);
            if (PowerLimit.canDiscipleAutoUpgrade(h, n3, 1L)) {
                long l2;
                if (n3 == 0) {
                    l2 = (long)h.yq + 1000L;
                    if (h.ck >= l2) {
                        h.ck -= l2;
                        h.yq += 20;
                        bl2 = true;
                    }
                } else if (n3 == 1) {
                    l2 = (long)h.yr + 1000L;
                    if (h.ck >= l2) {
                        h.ck -= l2;
                        h.yr += 20;
                        bl2 = true;
                    }
                } else if (n3 == 2) {
                    l2 = (long)h.ys * 100L;
                    if (h.ck >= l2) {
                        h.ck -= l2;
                        ++h.ys;
                        bl2 = true;
                    }
                } else if (n3 == 3) {
                    l2 = (long)(h.yt + 5) * 100000L;
                    if (h.ck >= l2) {
                        h.ck -= l2;
                        ++h.yt;
                        bl2 = true;
                    }
                } else if (h.yu < 100) {
                    l2 = 50000000L;
                    int n4 = 0;
                    while (n4 < h.yu && l2 <= 0x1999999999999999L) {
                        l2 *= 5L;
                        ++n4;
                    }
                    if (h.ck >= l2) {
                        h.ck -= l2;
                        ++h.yu;
                        bl2 = true;
                    }
                }
            }
            ++n2;
        }
        return bl2;
    }

    private static c_0 a_c_0_a(H h) {
        c_0 c_02 = c_0.a_c_0_b();
        boolean bl2 = false;
        int n2 = 0;
        while (n2 < am.U.size()) {
            if (am.U.elementAt(n2) == c_02) {
                bl2 = true;
                break;
            }
            ++n2;
        }
        if (!bl2) {
            a.a.l.a_c_0_b(h);
            c_0 c_03 = c_0.a_c_0_a();
            c_02.var_int_p = c_03.var_int_p;
            c_02.var_int_q = c_03.var_int_q;
            c_02.var_int_g = c_02.var_int_p;
            c_02.var_int_h = c_02.var_int_q;
            c_02.var_a_bT_a = null;
            c_02.var_a_O_f.aL();
            c_02.var_int_s = 0;
            c_02.var_int_r = 0;
            c_02.var_int_w = (byte)(ba.c(c_02.var_int_p, c_02.var_int_q, 2) ? 1 : 4);
            am.U.b(c_02);
        }
        return c_02;
    }

    private static c_0 a_c_0_b(H h) {
        c_0.a_c_0_a().var_boolean_J = h.gN;
        c_0 c_02 = c_0.a_c_0_b();
        c_02.var_int_y = -10001;
        if (!gA) {
            c_02.var_java_lang_String_h = "$" + a.a.l.java_lang_String_b(h);
        }
        c_02.var_int_D = h.ba;
        c_02.aA = a.a.l.short_a(h);
        c_02.aE = -1;
        a.a.l.c(h, c_02);
        a.a.l.b(h, c_02);
        c_02.var_byte_b = (byte)(h.yv <= 0 ? 3 : (int)h.bb);
        c_02.var_int_H = 4;
        c_02.var_boolean_f = true;
        c_02.var_a_ab_arr_c = a.a.l.a_ab_arr_a(h);
        c_02.var_a_ab_arr_a = v_0.a(h.c);
        a.a.l.void_a(h, c_02);
        c_02.bg = StatSync.syncAndReduction(h);
        a.a.l.d(h, c_02);
        gA = true;
        return c_02;
    }

    private static ab[] a_ab_arr_a(H h) {
        return v_0.a(h.b);
    }

    private static void void_i(H h) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(2);
            dataOutputStream.writeShort(a.a.l.short_a(h));
            dataOutputStream.writeByte(h.b.length);
            int n2 = 0;
            while (n2 < h.b.length) {
                w_0 w_02 = h.b[n2];
                if (w_02 == null || w_02.av()) {
                    dataOutputStream.writeShort(-1);
                } else {
                    w_02.fU();
                    dataOutputStream.writeShort(w_02.cG);
                    dataOutputStream.writeInt(w_02.xh);
                    dataOutputStream.writeUTF("");
                    dataOutputStream.writeUTF("");
                    dataOutputStream.writeByte(w_02.xk);
                    int n3 = 0;
                    while (n3 < w_02.xk) {
                        dataOutputStream.writeShort(w_02.cE[n3]);
                        dataOutputStream.writeShort(w_02.cF[n3]);
                        ++n3;
                    }
                }
                ++n2;
            }
            dataOutputStream.writeLong(h.yv);
            dataOutputStream.writeLong(a.a.l.int_a(h));
            dataOutputStream.writeLong(h.yw);
            dataOutputStream.writeLong(a.a.l.int_b(h));
            dataOutputStream.writeLong(a.a.l.c(h));
            dataOutputStream.writeUTF(a.a.l.java_lang_String_b(h));
            dataOutputStream.writeUTF(a.a.l.java_lang_String_a(h));
            dataOutputStream.writeLong(h.cj);
            dataOutputStream.writeLong(h.ck);
            dataOutputStream.writeByte(h.yv <= 0 ? 3 : (int)h.bb);
            dataOutputStream.writeShort(h.yx);
            dataOutputStream.writeShort(h.yy);
            dataOutputStream.writeByte(a.a.l.int_e(h));
            dataOutputStream.writeLong(a.a.l.d(h));
            dataOutputStream.writeByte(5);
            n2 = 0;
            while (n2 < 5) {
                if (h.cV[n2] >= 0) {
                    dataOutputStream.writeShort(h.cV[n2]);
                } else {
                    dataOutputStream.writeShort(-1);
                    dataOutputStream.writeUTF(NewDisciple.lockedSkillText(h, n2));
                }
                ++n2;
            }
            dataOutputStream.writeByte(h.ba);
            dataOutputStream.writeShort(0);
            dataOutputStream.flush();
            g_0.a().b(new av_0(-107, byteArrayOutputStream.toByteArray()));
            a.a.l.a_c_0_b(h);
        }
        catch (Exception exception) {
            System.out.println(">> OFFLINE DISCIPLE: native info failed");
            exception.printStackTrace();
        }
    }

    private static void a(c_0 c_02, c_0 c_03, int n2) {
        int n3 = c_03.var_int_p - c_03.var_int_x * n2;
        int n4 = a.a.l.b(c_02.var_int_p, c_02.var_int_q, c_03.var_int_p, c_03.var_int_q);
        if (n4 >= 500) {
            a.a.l.a(c_02, c_03);
            return;
        }
        if (a.a.l.b(c_02.var_int_p, c_02.var_int_q, n3, c_03.var_int_q) > 18) {
            a.a.l.c(c_02, n3, c_03.var_int_q);
        } else if (c_02.var_a_bo_0_a == null && ba.c(c_03.var_int_p, c_03.var_int_q, 2)) {
            a.a.l.a(c_02, n3);
        }
    }

    private static boolean a(H h, c_0 c_02, c_0 c_03) {
        boolean bl2 = c_03.var_int_p != wC || c_03.var_int_q != wD;
        wC = c_03.var_int_p;
        wD = c_03.var_int_q;
        if (!bl2) {
            return false;
        }
        int n2 = a.a.l.b(c_02.var_int_p, c_02.var_int_q, c_03.var_int_p, c_03.var_int_q);
        if (h.bb == 0 || h.bb == 1) {
            if (n2 >= 60) {
                a.a.l.a(c_02, c_03, 50);
                return n2 >= 500;
            }
            return false;
        }
        if (h.bb == 2) {
            boolean bl3;
            boolean bl4 = c_02.var_a_m_a != null && c_02.var_a_m_a.var_long_B > 0L && !c_02.var_a_m_a.aJ;
            boolean bl5 = bl3 = c_02.var_a_c_0_a != null && d_0.c(c_02.var_a_c_0_a);
            if (!bl4 && !bl3 && n2 >= 60 || n2 > 500) {
                a.a.l.a(c_02, c_03, 50);
                return n2 >= 500;
            }
        }
        return false;
    }

    private static boolean boolean_a(c_0 c_02, c_0 c_03, long l2) {
        boolean bl2;
        boolean bl3;
        if (c_02.var_a_bo_0_a != null || c_02.var_a_bx_0_a != null) {
            wE = c_02.var_int_p;
            wF = c_02.var_int_q;
            bu = l2;
            return false;
        }
        boolean bl4 = bl3 = c_02.var_a_bT_a != null || c_02.var_a_O_f.size() > 0;
        if (!bl3) {
            wE = c_02.var_int_p;
            wF = c_02.var_int_q;
            bu = l2;
            return false;
        }
        if (wE == Integer.MIN_VALUE || wF == Integer.MIN_VALUE || a.a.l.int_a(c_02.var_int_p - wE) > 2 || a.a.l.int_a(c_02.var_int_q - wF) > 2) {
            wE = c_02.var_int_p;
            wF = c_02.var_int_q;
            bu = l2;
            if (bw != 0L && (a.a.l.int_a(c_02.var_int_p - wH) > 24 || a.a.l.int_a(c_02.var_int_q - wI) > 24)) {
                bw = 0L;
                wI = Integer.MIN_VALUE;
                wH = Integer.MIN_VALUE;
            }
            return false;
        }
        if (bu == 0L) {
            bu = l2;
            return false;
        }
        if (l2 - bu < 2500L) {
            return false;
        }
        int n2 = a.a.l.b(c_02.var_int_p, c_02.var_int_q, c_03.var_int_p, c_03.var_int_q);
        if (n2 >= 500) {
            a.a.l.a(c_02, c_03);
            bw = 0L;
            wI = Integer.MIN_VALUE;
            wH = Integer.MIN_VALUE;
            return true;
        }
        boolean bl5 = bl2 = bw != 0L && l2 - bw <= 6000L && a.a.l.int_a(c_02.var_int_p - wH) <= 12 && a.a.l.int_a(c_02.var_int_q - wI) <= 12;
        if (bl2 && n2 >= 120) {
            a.a.l.a(c_02, c_03);
            bw = 0L;
            wI = Integer.MIN_VALUE;
            wH = Integer.MIN_VALUE;
            return true;
        }
        a.a.l.m(c_02);
        bw = l2;
        wH = c_02.var_int_p;
        wI = c_02.var_int_q;
        wE = c_02.var_int_p;
        wF = c_02.var_int_q;
        bu = l2;
        return true;
    }

    private static void a(c_0 c_02, c_0 c_03) {
        c_02.a(c_02.var_int_p, c_02.var_int_q, 10);
        c_02.var_int_p = c_03.var_int_p;
        c_02.var_int_q = c_03.var_int_q;
        c_02.var_int_g = c_02.var_int_p;
        c_02.var_int_h = c_02.var_int_q;
        a.a.l.m(c_02);
        wE = c_02.var_int_p;
        wF = c_02.var_int_q;
        bu = ServerGameClock.nowMillis();
    }

    private static void void_a(c_0 c_02, c_0 c_03, long l2) {
        if (a.a.l.b(c_02.var_int_p, c_02.var_int_q, c_03.var_int_p, c_03.var_int_q) >= 60) {
            a.a.l.a(c_02, c_03, 50);
            return;
        }
        if (l2 - bt < 5000L + (long)(c_02.var_int_y & 3) * 1000L) {
            return;
        }
        bt = l2;
        int n2 = c_02.var_int_p < c_03.var_int_p ? 1 : -1;
        a.a.l.c(c_02, c_03.var_int_p + n2 * 50, c_03.var_int_q);
    }

    private static boolean a(c_0 c_02, int n2, int n3, int n4) {
        if (c_02 == null || n4 <= 24) {
            return false;
        }
        int n5 = c_02.var_int_p <= n2 ? -1 : 1;
        int n6 = n2 + n5 * 18;
        if (a.a.l.b(c_02.var_int_p, c_02.var_int_q, n6, n3) <= 10) {
            return false;
        }
        a.a.l.c(c_02, n6, n3);
        return true;
    }

    private static void c(c_0 c_02, int n2, int n3) {
        if (c_02.var_a_bo_0_a != null || c_02.var_a_bx_0_a != null) {
            return;
        }
        if (ba.pM > 24) {
            if (n2 < 12) {
                n2 = 12;
            } else if (n2 > ba.pM - 12) {
                n2 = ba.pM - 12;
            }
        }
        if (n3 < 0) {
            n3 = 0;
        } else if (ba.pN > 4 && n3 > ba.pN - 4) {
            n3 = ba.pN - 4;
        }
        int n4 = n2 - c_02.var_int_p;
        int n5 = n3 - c_02.var_int_q;
        if (a.a.l.int_a(n4) <= 8 && a.a.l.int_a(n5) <= 12) {
            return;
        }
        if (c_02.var_a_bT_a != null || c_02.var_a_O_f.size() > 0) {
            return;
        }
        if (c_02.var_int_w == 3 || c_02.var_int_w == 10) {
            return;
        }
        int n6 = c_02.var_int_p + (n4 > 96 ? 96 : (n4 < -96 ? -96 : n4));
        int n7 = c_02.var_int_q + (n5 > 288 ? 288 : (n5 < -288 ? -288 : n5));
        c_02.b(n6, n7, 0);
    }

    private static void a(c_0 c_02, int n2) {
        c_02.var_a_bT_a = null;
        c_02.var_a_O_f.aL();
        c_02.var_int_s = 0;
        c_02.var_int_r = 0;
        if (c_02.var_int_w != 5 && c_02.var_int_w != 14) {
            c_02.var_int_w = (byte)(ba.c(c_02.var_int_p, c_02.var_int_q, 2) ? 1 : 4);
            if (c_02.var_int_w == 4) {
                c_02.var_int_S = 7;
            }
        }
        if (n2 != c_02.var_int_p) {
            c_02.var_int_x = (byte)(n2 > c_02.var_int_p ? 1 : -1);
        }
    }

    private static void m(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        c_02.var_a_bT_a = null;
        c_02.var_a_O_f.aL();
        c_02.var_int_s = 0;
        c_02.var_int_r = 0;
        if (c_02.var_int_w != 5 && c_02.var_int_w != 14) {
            c_02.var_int_w = (byte)(ba.c(c_02.var_int_p, c_02.var_int_q, 2) ? 1 : 4);
            if (c_02.var_int_w == 4) {
                c_02.var_int_S = 7;
            }
        }
    }

    private static void a(H h, c_0 c_02, m m2, aK aK2, long l2) {
        boolean bl2;
        bo_0 bo_02;
        int n2;
        if (aK2 == null || aK2.a == null) {
            return;
        }
        int n3 = c_02.var_a_aK_arr_a != null && c_02.var_a_aK_arr_a.length > 1 && aK2 == c_02.var_a_aK_arr_a[1] ? 500 : (aK2.oh < 200 ? 200 : aK2.oh);
        n3 = w_0.applyDiscipleCooldownMillis(n3, h, aK2);
        if (l2 - var_long_aW < 100L || l2 - aK2.az < (long)n3 || h.yx <= 0) {
            return;
        }
        int n4 = n2 = aK2.a.gE == 1 ? a.a.l.zzSafePercentCost(a.a.l.int_b(h), aK2.ok) : aK2.ok;
        if (n2 < 0) {
            n2 = 0;
        }
        if (h.yw < (n2 = w_0.scaleKaioDiscipleCost(n2, h, aK2))) {
            a.a.l.c(h, c_02, l2);
            return;
        }
        short s = aK2.Q;
        if (s >= 156 && s <= 185) {
            bo_02 = null;
        } else {
            if (am.var_a_bo_0_arr_a == null || s < 0 || s >= am.var_a_bo_0_arr_a.length) {
                return;
            }
            bo_02 = am.var_a_bo_0_arr_a[s];
            if (bo_02 == null) {
                return;
            }
        }
        if (!a.a.l.zzDiscKaiokenCost(h, c_02, aK2)) {
            return;
        }
        if (!(c_02.var_a_aK_arr_a != null && c_02.var_a_aK_arr_a.length > 1 && aK2 == c_02.var_a_aK_arr_a[1] || a.a.l.zzDiscMeleeFinalRange(c_02, m2.cp, m2.cq, aK2))) {
            return;
        }
        a.a.l.a(c_02, m2.cp);
        c_02.var_a_aK_a = aK2;
        c_02.var_int_X = aK2.a.K;
        c_02.var_a_m_a = m2;
        c_02.var_a_m_arr_a = new m[]{m2};
        c_02.var_int_x = (byte)(m2.cp >= c_02.var_int_p ? 1 : -1);
        h.yw -= n2;
        --h.yx;
        c_02.var_long_b = h.yw;
        c_02.var_int_ab = h.yx;
        if (s >= 156 && s <= 185) {
            ap_0 ap_02 = new ap_0();
            ap_02.oU = m2.cp;
            ap_02.oV = m2.cq;
            ap_0 ap_03 = new ap_0();
            ap_03.av = 0;
            ap_03.pe = m2.cF;
            ap_0[] ap_0Array = new ap_0[]{ap_03};
            c_02.a(aK2.a.K, false, (byte)((s - 156) / 10 + 1), (byte)0, (byte)-1, (short)2000, (byte)0);
            c_02.a(1, aK2.a.K, ap_02, (short)2000, (short)Math.max(80, aK2.oj), (byte)0, ap_0Array, (byte)0);
            if (s >= 176 && s <= 185) {
                p_0.b(m2, aK2.og);
            }
        } else {
            c_02.b(bo_02, ba.c(c_02.var_int_p, c_02.var_int_q, 2) ? 0 : 1);
        }
        int n5 = a.a.l.c(h);
        int n6 = aK2.R <= 0 ? 100 : (int)aK2.R;
        long l3 = (long)n5 * (long)n6 / 100L;
        l3 = a.a.l.a(h, l3, 19);
        l3 = KakarotDamageBridge.applyDiscipleOutgoingDamage(h, l3, aK2);
        if (s >= 176 && s <= 185) {
            l3 = 0L;
        }
        l3 = DiscipleCharm.applyMobDamage(h, l3);
        boolean bl3 = bl2 = a.a.l.int_w(100) < KakarotDamageBridge.applyDiscipleCritChance(h, a.a.l.int_e(h));
        if (bl2) {
            l3 *= 2L;
            l3 += l3 * (long)a.a.l.b(h, 5) / 100L;
        }
        l3 = w_0.applyDiscipleCriticalBonus(h, l3, bl2);
        l3 = l3 * (long)(95 + a.a.l.int_w(11)) / 100L;
        n5 = a.a.l.int_a(l3);
        var_long_aW = l2;
        aK2.az = l2;
        i = m2;
        zzDiscQueuedMelee = a.a.l.zzDiscIsMelee(c_02, aK2);
        wJ = n5;
        gz = bl2;
        by = l2 + 300L;
    }

    private static void a(H h, c_0 c_02, c_0 c_03, aK aK2, long l2) {
        boolean bl2;
        bo_0 bo_02;
        int n2;
        if (aK2 == null || aK2.a == null || c_03 == null) {
            return;
        }
        int n3 = c_02.var_a_aK_arr_a != null && c_02.var_a_aK_arr_a.length > 1 && aK2 == c_02.var_a_aK_arr_a[1] ? 500 : (aK2.oh < 200 ? 200 : aK2.oh);
        n3 = w_0.applyDiscipleCooldownMillis(n3, h, aK2);
        if (l2 - var_long_aW < 100L || l2 - aK2.az < (long)n3 || h.yx <= 0) {
            return;
        }
        int n4 = n2 = aK2.a.gE == 1 ? a.a.l.zzSafePercentCost(a.a.l.int_b(h), aK2.ok) : aK2.ok;
        if (n2 < 0) {
            n2 = 0;
        }
        if (h.yw < (n2 = w_0.scaleKaioDiscipleCost(n2, h, aK2))) {
            a.a.l.c(h, c_02, l2);
            return;
        }
        short s = aK2.Q;
        if (s >= 156 && s <= 185) {
            bo_02 = null;
        } else {
            if (am.var_a_bo_0_arr_a == null || s < 0 || s >= am.var_a_bo_0_arr_a.length) {
                return;
            }
            bo_02 = am.var_a_bo_0_arr_a[s];
            if (bo_02 == null) {
                return;
            }
        }
        if (!a.a.l.zzDiscKaiokenCost(h, c_02, aK2)) {
            return;
        }
        if (!(c_02.var_a_aK_arr_a != null && c_02.var_a_aK_arr_a.length > 1 && aK2 == c_02.var_a_aK_arr_a[1] || a.a.l.zzDiscMeleeFinalRange(c_02, c_03.var_int_p, c_03.var_int_q, aK2))) {
            return;
        }
        a.a.l.a(c_02, c_03.var_int_p);
        c_02.var_a_aK_a = aK2;
        c_02.var_int_X = aK2.a.K;
        c_02.var_a_m_a = null;
        c_02.var_a_c_0_a = c_03;
        c_02.var_a_c_0_arr_b = new c_0[]{c_03};
        c_02.var_int_x = (byte)(c_03.var_int_p >= c_02.var_int_p ? 1 : -1);
        h.yw -= n2;
        --h.yx;
        c_02.var_long_b = h.yw;
        c_02.var_int_ab = h.yx;
        if (s >= 156 && s <= 185) {
            ap_0 ap_02 = new ap_0();
            ap_02.oU = c_03.var_int_p;
            ap_02.oV = c_03.var_int_q;
            ap_0 ap_03 = new ap_0();
            ap_03.av = 1;
            ap_03.pe = c_03.var_int_y;
            ap_0[] ap_0Array = new ap_0[]{ap_03};
            c_02.a(aK2.a.K, false, (byte)((s - 156) / 10 + 1), (byte)0, (byte)-1, (short)2000, (byte)0);
            c_02.a(1, aK2.a.K, ap_02, (short)2000, (short)Math.max(80, aK2.oj), (byte)0, ap_0Array, (byte)0);
            if (s >= 176 && s <= 185) {
                p_0.c(c_03, aK2.og);
            }
        } else {
            c_02.b(bo_02, ba.c(c_02.var_int_p, c_02.var_int_q, 2) ? 0 : 1);
        }
        long l3 = (long)a.a.l.c(h) * (long)(aK2.R <= 0 ? 100 : (int)aK2.R) / 100L;
        l3 = KakarotDamageBridge.applyDiscipleOutgoingDamage(h, l3, aK2);
        if (s >= 176 && s <= 185) {
            l3 = 0L;
        }
        boolean bl3 = bl2 = a.a.l.int_w(100) < KakarotDamageBridge.applyDiscipleCritChance(h, a.a.l.int_e(h));
        if (bl2) {
            l3 *= 2L;
            l3 += l3 * (long)a.a.l.b(h, 5) / 100L;
        }
        l3 = w_0.applyDiscipleCriticalBonus(h, l3, bl2);
        l3 = w_0.applyChampaDiscipleBossDamage(h, l3, c_03);
        l3 = l3 * (long)(95 + a.a.l.int_w(11)) / 100L;
        var_long_aW = l2;
        aK2.az = l2;
        x = c_03;
        zzDiscQueuedMelee = a.a.l.zzDiscIsMelee(c_02, aK2);
        i = null;
        wJ = a.a.l.int_a(l3);
        gz = bl2;
        by = l2 + 300L;
        d_0.i(c_03);
    }

    private static void g(long l2) {
        if (i == null && x == null) {
            return;
        }
        if (l2 < by) {
            return;
        }
        if (!a.a.l.zzDiscQueuedRangeOK()) {
            x = null;
            i = null;
            by = 0L;
            zzDiscQueuedMelee = false;
            return;
        }
        if (x != null) {
            c_0 c_02 = x;
            int n2 = wJ;
            boolean bl2 = gz;
            x = null;
            by = 0L;
            wJ = 0;
            gz = false;
            if (d_0.c(c_02)) {
                d_0.b(c_02.var_int_y, (long)n2, bl2);
            }
            return;
        }
        m m2 = i;
        int n3 = wJ;
        boolean bl3 = gz;
        i = null;
        by = 0L;
        wJ = 0;
        gz = false;
        if (m2.var_long_B > 0L && d_0.d(m2)) {
            long l3 = (long)n3 > m2.var_long_B ? m2.var_long_B : (long)n3;
            GTLFix.discipleHit(m2.cF, n3, bl3);
            H h = r_0.a().var_a_a_H_b;
            if (h != null && l3 > 0L) {
                int n4;
                long l4;
                int n5 = a.a.l.b(h, 95) + a.a.l.b(h, 104);
                int n6 = a.a.l.b(h, 96);
                long l5 = l3 * (long)n5 / 100L;
                long l6 = l3 * (long)n6 / 100L;
                if (l5 > 0L) {
                    l4 = (long)h.yv + l5;
                    n4 = a.a.l.int_a(h);
                    h.yv = (int)(l4 > (long)n4 ? (long)n4 : l4);
                }
                if (l6 > 0L) {
                    l4 = (long)h.yw + l6;
                    n4 = a.a.l.int_b(h);
                    h.yw = (int)(l4 > (long)n4 ? (long)n4 : l4);
                }
                if (l5 > 0L || l6 > 0L) {
                    try {
                        l_0.b(new D(37, m2.cp, m2.cq, 3, 1, -1));
                    }
                    catch (Exception exception) {}
                }
            }
        }
    }

    private static void c(H h, c_0 c_02, long l2) {
        if (h != null && c_02 != null && a.a.l.zzDiscBuaActive(h) && h.e != null) {
            w_0 w_02 = null;
            for (int i = 0; i < h.e.length; ++i) {
                int n2;
                w_02 = h.e[i];
                if (w_02 == null || w_02.av() || w_02.xh <= 0 || (n2 = w_02.cG) != 13 && (n2 < 60 || n2 > 65) && n2 != 352 && n2 != 523 && n2 != 595 && n2 != 1715) {
                    continue;
                }
                int n3 = A.g(w_02);
                int n4 = A.T(w_02.cG) + 1;
                if (n4 < 1) {
                    n4 = 1;
                }
                h.yv = (int)Math.min((long)a.a.l.int_a(h), (long)h.yv + (long)n3);
                h.yw = (int)Math.min((long)a.a.l.int_b(h), (long)h.yw + (long)n3);
                h.yx = a.a.l.a(h.yx + 100 * n4, 0, h.yy);
                --w_02.xh;
                if (w_02.xh <= 0) {
                    w_02.clear();
                }
                a.a.l.b(h, c_02);
                a.a.l.n(c_02);
                a.a.x.b(h, true);
                r_0.a().fL();
                bB = l2 + 1000L;
                break;
            }
        }
    }

    private static void fC() {
        c_0 c_02 = c_0.a_c_0_b();
        int n2 = am.U.size() - 1;
        while (n2 >= 0) {
            if (am.U.elementAt(n2) == c_02) {
                am.U.a(c_02);
            }
            --n2;
        }
    }

    private static void b(H h, c_0 c_02) {
        int n2 = a.a.l.int_a(h);
        int n3 = a.a.l.int_b(h);
        if (h.yv > n2) {
            h.yv = n2;
        }
        if (h.yw > n3) {
            h.yw = n3;
        }
        c_02.bc = h.yq;
        c_02.bd = h.yr;
        c_02.bb = h.ys;
        c_02.var_long_d = n2;
        c_02.var_long_e = n3;
        c_02.var_long_c = h.yv;
        c_02.var_long_b = h.yw;
        c_02.var_long_f = a.a.l.c(h);
        c_02.var_long_g = a.a.l.d(h);
        c_02.var_int_I = a.a.l.int_e(h);
        c_02.var_long_i = h.ck;
        c_02.var_int_ab = h.yx;
        c_02.var_short_j = (short)h.yy;
        c_02.var_byte_b = (byte)(h.yv <= 0 ? 3 : (int)h.bb);
        a.a.l.d(h, c_02);
    }

    private static void disciple$appearanceBase(H h, c_0 c_02) {
        bK bK2;
        if (bA > ServerGameClock.nowMillis() && wK > 0) {
            int[] nArray = new int[]{192, 195, 196, 199, 197, 200, 198};
            int n2 = wK - 1;
            if (n2 < 0) {
                n2 = 0;
            }
            if (n2 >= nArray.length) {
                n2 = nArray.length - 1;
            }
            c_02.aB = nArray[n2];
            c_02.aD = 193;
            c_02.aC = 194;
            c_02.var_byte_n = 1;
            return;
        }
        c_02.var_byte_n = 0;
        if (!NewDisciple.applyBaseAppearance(h, c_02)) {
            boolean bl2;
            if (h.aZ == 1 && !gD) {
                c_02.aB = 297;
                c_02.aD = 298;
                c_02.aC = 299;
                return;
            }
            boolean bl3 = bl2 = h.cj >= 1500000L;
            if (bl2 && !gB) {
                gB = true;
                System.out.println(">>>> OFFLINE DISCIPLE: adult appearance unlocked");
            }
            int n3 = h.aZ == 1 ? 297 : (c_02.aB = bl2 ? (int)a.a.l.a(h.ba) : (int)a.a.l.a(h.ba, 0));
            c_02.aD = bl2 ? (short)(h.ba == 1 ? 59 : 57) : a.a.l.a(h.ba, 1);
            c_02.aC = bl2 ? (short)(h.ba == 1 ? 60 : 58) : a.a.l.a(h.ba, 2);
        }
        if (h.b[0] != null && !h.b[0].av() && (bK2 = bW.a((short)h.b[0].cG)) != null) {
            c_02.aD = bK2.al;
        }
        if (h.b[1] != null && !h.b[1].av() && (bK2 = bW.a((short)h.b[1].cG)) != null) {
            c_02.aC = bK2.al;
        }
        if (h.b[5] != null && !h.b[5].av()) {
            int n4 = h.b[5].cG;
            short s = a.a.y.a(n4);
            short s2 = a.a.y.b(n4);
            short s3 = a.a.y.c(n4);
            if (s != -1 && h.aZ != 1) {
                c_02.aB = s;
            }
            if (s2 != -1) {
                c_02.aD = s2;
            }
            if (s3 != -1) {
                c_02.aC = s3;
            }
        }
    }

    private static void n(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        ax_0.a(11, c_02, 5);
        ax_0.a(104, c_02, 4);
    }

    private static String[] java_lang_String_arr_a(int n2) {
        String string = n2 == 1 ? "Nam\u1ebfc" : (n2 == 2 ? "Xayda" : "Tr\u00e1i \u0110\u1ea5t");
        String string2 = n2 == 0 ? "nh\u00e2n" : string;
        return new String[]{"T\u00e2n th\u1ee7", "T\u1eadp s\u1ef1 s\u01a1 c\u1ea5p", "T\u1eadp s\u1ef1 trung c\u1ea5p", "T\u1eadp s\u1ef1 cao c\u1ea5p", "T\u00e2n binh", "Chi\u1ebfn binh", "Chi\u1ebfn binh cao c\u1ea5p", "V\u1ec7 binh", "V\u1ec7 binh ho\u00e0ng gia", "Si\u00eau " + string2 + " c\u1ea5p 1", "Si\u00eau " + string2 + " c\u1ea5p 2", "Si\u00eau " + string2 + " c\u1ea5p 3", "Si\u00eau " + string2 + " c\u1ea5p 4", "Th\u1ea7n " + string + " c\u1ea5p 1", "Th\u1ea7n " + string + " c\u1ea5p 2", "Th\u1ea7n " + string + " c\u1ea5p 3", "Gi\u1edbi V\u01b0\u01a1ng Th\u1ea7n c\u1ea5p 1", "Gi\u1edbi V\u01b0\u01a1ng Th\u1ea7n c\u1ea5p 2", "Gi\u1edbi V\u01b0\u01a1ng Th\u1ea7n c\u1ea5p 3", "Th\u1ea7n h\u1ee7y di\u1ec7t c\u1ea5p 1", "Th\u1ea7n h\u1ee7y di\u1ec7t c\u1ea5p 2", "Ng\u1ecdc R\u1ed3ng Online Si\u00eau C\u1ea5p"};
    }

    private static String java_lang_String_a(H h) {
        int n2;
        long l2 = h.cj;
        if (l2 >= 160000000000L) {
            return "Mr. Hollywood c\u1ea5p 3";
        }
        if (l2 >= 120000000000L) {
            return "Mr. Hollywood c\u1ea5p 2";
        }
        if (l2 >= 100000000000L) {
            return "Mr. Hollywood c\u1ea5p 1";
        }
        for (n2 = 0; n2 < l.length && l2 >= l[n2]; ++n2) {
        }
        byte by2 = h.ba;
        if (by2 < 0 || by2 >= s.length) {
            by2 = 0;
        }
        return s[by2][n2];
    }

    private static void d(H h, c_0 c_02) {
        if (h == null || c_02 == null) {
            return;
        }
        byte by2 = h.ba;
        if (by2 < 0 || by2 >= s.length) {
            by2 = 0;
        }
        c_02.var_long_a = h.cj;
        c_02.var_java_lang_String_arr_a = s[by2];
        if (am.var_long_arr_c != null && am.var_long_arr_c.length > 0) {
            c_02.void_m();
        }
        c_02.var_java_lang_String_i = a.a.l.java_lang_String_a(h);
    }

    private static String java_lang_String_b(H h) {
        String string = h.hQ;
        if (string == null || string.length() == 0) {
            return "\u0110\u1ec7 t\u1eed";
        }
        return string.charAt(0) == '$' ? string.substring(1) : string;
    }

    private static int int_a(H h) {
        int n2 = a.a.l.a(h, 0);
        if (wK > 0 && bA > ServerGameClock.nowMillis()) {
            n2 = a.a.l.int_a((long)n2 * (long)(100 + (wK + 3) * 10) / 100L);
        }
        if (V.O(h.vP) && !a.a.l.c(h, 106)) {
            n2 /= 2;
        }
        return (n2 = NappaSetBonus.applyDiscipleHp(h, n2)) < 1 ? 1 : n2;
    }

    private static int int_b(H h) {
        return a.a.l.a(h, 1);
    }

    private static int c(H h) {
        int n2 = a.a.l.a(h, 2);
        if (wK > 0 && bA > ServerGameClock.nowMillis()) {
            n2 = a.a.l.int_a((long)n2 * (long)(103 + wK) / 100L);
        }
        if (V.O(h.vP) && !a.a.l.c(h, 106)) {
            n2 /= 2;
        }
        return CL.boostDiscipleAttack(n2 < 1 ? 1 : n2);
    }

    private static int d(H h) {
        return a.a.l.a(h, 3);
    }

    private static int int_e(H h) {
        if (wK > 0 && bA > ServerGameClock.nowMillis()) {
            return 110;
        }
        return a.a.l.a(h, 4);
    }

    public static int int_f(H h) {
        return a.a.l.a(h, 0) * 1;
    }

    public static int int_g(H h) {
        return a.a.l.a(h, 1) * 1;
    }

    public static int int_h(H h) {
        return a.a.l.a(h, 2) * 1;
    }

    static void a(c_0 c_02, H h) {
        byte by2;
        if (c_02 == null || h == null || h.bc == 0) {
            return;
        }
        short[][] sArrayArray = new short[][]{{380, 381, 382}, {383, 384, 385}, {391, 392, 393}, {870, 871, 872}, {873, 874, 875}, {867, 868, 869}, {1866, 1859, 1860}, {1861, 1864, 1865}, {1856, 1859, 1860}};
        byte by3 = by2 = h.aX < 0 || h.aX > 2 ? (byte)0 : h.aX;
        int n2 = h.bc == 4 ? (by2 == 1 ? 2 : 0) : (h.bc == 6 ? (by2 == 1 ? 2 : 1) : (h.bc == 8 ? 3 + by2 : 6 + by2));
        c_02.aB = sArrayArray[n2][0];
        c_02.aD = sArrayArray[n2][1];
        c_02.aC = sArrayArray[n2][2];
    }

    private static int a(H h, int n2) {
        byte cfr_ignored_0 = h.aZ;
        if (h.aZ <= 5) {
            return a.a.l.zzLegacyEquipStat(h, n2);
        }
        return DiscipleStatParity.compute(h, n2);
    }

    private static long a(H h, long l2) {
        if (h == null || l2 <= 0L) {
            return l2;
        }
        int n2 = 0;
        while (n2 < h.b.length) {
            w_0 w_02 = h.b[n2];
            if (w_02 != null && !w_02.av()) {
                w_02.fU();
                int n3 = 0;
                while (n3 < w_02.xk) {
                    int n4 = w_02.cE[n3];
                    if (n4 == 88 || n4 == 101 || n4 == 160) {
                        l2 = a.a.l.a(l2, w_02.cF[n3]);
                    }
                    ++n3;
                }
            }
            ++n2;
        }
        return l2;
    }

    private static long a(long l2, int n2) {
        if (l2 <= 0L || n2 == 0) {
            return l2;
        }
        if (n2 < 0) {
            long l3 = l2 * -((long)n2) / 100L;
            return l3 >= l2 ? 0L : l2 - l3;
        }
        long l4 = l2 > Long.MAX_VALUE / (long)n2 ? Long.MAX_VALUE : l2 * (long)n2 / 100L;
        return l2 > Long.MAX_VALUE - l4 ? Long.MAX_VALUE : l2 + l4;
    }

    private static long a(H h, long l2, int n2) {
        int n3 = 0;
        while (n3 < h.b.length) {
            w_0 w_02 = h.b[n3];
            if (w_02 != null && !w_02.av()) {
                w_02.fU();
                int n4 = 0;
                while (n4 < w_02.xk) {
                    if (w_02.cE[n4] == n2) {
                        l2 += l2 * (long)w_02.cF[n4] / 100L;
                    }
                    ++n4;
                }
            }
            ++n3;
        }
        return l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : l2;
    }

    private static int b(H h, int n2) {
        int n3 = 0;
        int n4 = 0;
        while (n4 < h.b.length) {
            w_0 w_02 = h.b[n4];
            if (w_02 != null && !w_02.av()) {
                w_02.fU();
                int n5 = 0;
                while (n5 < w_02.xk) {
                    if (w_02.cE[n5] == n2) {
                        n3 += w_02.cF[n5];
                    }
                    ++n5;
                }
            }
            ++n4;
        }
        return n3;
    }

    private static boolean c(H h, int n2) {
        if (h == null || h.b == null) {
            return false;
        }
        int n3 = 0;
        while (n3 < h.b.length) {
            w_0 w_02 = h.b[n3];
            if (w_02 != null && !w_02.av()) {
                w_02.fU();
                int n4 = 0;
                while (n4 < w_02.xk) {
                    if (w_02.cE[n4] == n2) {
                        return true;
                    }
                    ++n4;
                }
            }
            ++n3;
        }
        return false;
    }

    private static int J(int n2) {
        int n3 = a.a.l.int_w(100);
        if (n2 == 1) {
            return n3 < 33 ? 7 : (n3 < 66 ? 21 : 35);
        }
        if (n2 == 2) {
            return n3 < 30 ? 42 : (n3 < 70 ? 56 : 63);
        }
        return n3 < 10 ? 91 : (n3 < 80 ? 84 : 121);
    }

    private static boolean d(H h, int n2) {
        return n2 >= 0 && n2 < h.b.length && h.b[n2] != null && !h.b[n2].av();
    }

    private static int int_i(H h) {
        int n2 = 0;
        while (n2 < h.e.length) {
            if (h.e[n2] == null || h.e[n2].av()) {
                return n2;
            }
            ++n2;
        }
        return -1;
    }

    private static void A(String string) {
        c_0 c_02 = c_0.a_c_0_b();
        if (c_02 != null) {
            c_02.a(string);
        }
    }

    private static int K(int n2) {
        return NewDisciple.slotForType(n2);
    }

    private static short short_a(H h) {
        return NewDisciple.avatarForUi(h);
    }

    private static short a(byte by2) {
        return (short)(by2 == 0 ? 304 : (by2 == 1 ? 305 : 303));
    }

    private static short a(byte by2, int n2) {
        short[][] sArrayArray = new short[][]{{285, 286, 287}, {288, 289, 290}, {282, 283, 284}};
        return sArrayArray[by2 < 0 || by2 > 2 ? 0 : (int)by2][n2];
    }

    private static String j(int n2) {
        if (n2 == 1) {
            return "C\u1ea7n \u0111\u1ea1t s\u1ee9c m\u1ea1nh 150tr \u0111\u1ec3 m\u1edf";
        }
        if (n2 == 2) {
            return "C\u1ea7n \u0111\u1ea1t s\u1ee9c m\u1ea1nh 1t\u1ef75 \u0111\u1ec3 m\u1edf";
        }
        if (n2 == 3) {
            return "C\u1ea7n \u0111\u1ea1t s\u1ee9c m\u1ea1nh 20t\u1ef7 \u0111\u1ec3 m\u1edf";
        }
        return n2 == 4 ? "Kh\u00f4ng th\u1ec3 m\u1edf k\u1ef9 n\u0103ng n\u00e0y" : "C\u1ea7n \u0111\u1ea1t s\u1ee9c m\u1ea1nh 60t\u1ef7 \u0111\u1ec3 m\u1edf";
    }

    private static int int_w(int n2) {
        wp = wp * 1103515245 + 12345;
        int n3 = wp >>> 1 & Integer.MAX_VALUE;
        return n2 <= 1 ? 0 : n3 % n2;
    }

    private static int int_a(int n2) {
        return n2 < 0 ? -n2 : n2;
    }

    private static int b(int n2, int n3, int n4, int n5) {
        return a.a.l.int_a(n2 - n4) + a.a.l.int_a(n3 - n5);
    }

    private static int a(int n2, int n3, int n4) {
        return n2 < n3 ? n3 : (n2 > n4 ? n4 : n2);
    }

    private static int int_a(long l2) {
        return l2 < 1L ? 1 : (l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2);
    }

    private static void c(H h, c_0 c_02) {
        if (bB <= 0L && h != null && c_02 != null && a.a.l.zzDiscBuaActive(h)) {
            long l2 = ServerGameClock.nowMillis();
            int n2 = a.a.l.int_a(h);
            int n3 = a.a.l.int_b(h);
            if ((long)h.yv * 100L <= (long)n2 * 20L || (long)h.yw * 100L <= (long)n3 * 20L || (long)h.yx * 100L <= (long)h.yy) {
                a.a.l.c(h, c_02, l2);
            }
        }
        a.a.l.disciple$appearanceBase(h, c_02);
        DiscipleMountVisual.sync(h, c_02);
    }

    private static boolean zzDiscInRange(int n2, int n3, int n4, int n5, aK aK2) {
        return true;
    }

    private static boolean zzDiscHasCombat(H h, c_0 c_02) {
        if (a.a.l.a_c_0_a(h, c_02) != null) {
            return true;
        }
        return a.a.l.a_m_a(h, c_02) != null;
    }

    private static boolean zzDiscTdhsHasTarget(c_0 c_02, aK aK2) {
        if (c_02 != null && aK2 != null) {
            for (int i = 0; i < am.var_a_O_X.size(); ++i) {
                m m2 = (m)am.var_a_O_X.elementAt(i);
                if (m2 == null || m2.var_long_B <= 0L || m2.aJ || !d_0.d(m2) || Math.abs(c_02.var_int_p - m2.cp) > aK2.oi || Math.abs(c_02.var_int_q - m2.cq) > aK2.oj) continue;
                return true;
            }
            c_0 c_03 = d_0.a(c_02.var_int_p, c_02.var_int_q, Math.max(aK2.oi, aK2.oj));
            if (c_03 != null && d_0.c(c_03) && Math.abs(c_02.var_int_p - c_03.var_int_p) <= aK2.oi && Math.abs(c_02.var_int_q - c_03.var_int_q) <= aK2.oj) {
                return true;
            }
        }
        return false;
    }

    private static void zzDiscApplyTdhs(c_0 c_02, aK aK2, int n2, long l2) {
        if (c_02 != null && aK2 != null) {
            for (int i = 0; i < am.var_a_O_X.size(); ++i) {
                m m2 = (m)am.var_a_O_X.elementAt(i);
                if (m2 == null || m2.var_long_B <= 0L || m2.aJ || !d_0.d(m2) || Math.abs(c_02.var_int_p - m2.cp) > aK2.oi || Math.abs(c_02.var_int_q - m2.cq) > aK2.oj) continue;
                m2.var_boolean_v = true;
                m2.ad = n2;
                m2.o = l2;
            }
            c_0 c_03 = d_0.a(c_02.var_int_p, c_02.var_int_q, Math.max(aK2.oi, aK2.oj));
            if (c_03 != null && d_0.c(c_03) && Math.abs(c_02.var_int_p - c_03.var_int_p) <= aK2.oi && Math.abs(c_02.var_int_q - c_03.var_int_q) <= aK2.oj) {
                c_03.var_boolean_ai = true;
                c_03.var_boolean_v = true;
                CollectionOptionRuntime.setBlindDuration(c_03, n2);
                CollectionOptionRuntime.setBlindStart(c_03, l2);
                c_03.var_boolean_I = true;
                zzTdhsChar = c_03;
                zzTdhsUntil = l2 + (long)n2 * 1000L;
            }
        }
    }

    private static void zzDiscUpdateTdhsChar() {
        if (zzTdhsChar != null && ServerGameClock.nowMillis() >= zzTdhsUntil) {
            zzTdhsChar.void_k();
            zzTdhsChar = null;
            zzTdhsUntil = 0L;
        }
    }

    private static boolean zzDiscKaiokenCost(H h, c_0 c_02, aK aK2) {
        if (aK2 != null && aK2.a != null && aK2.a.K == 9) {
            int n2 = a.a.l.int_a(h) / 10;
            if (n2 <= 0) {
                n2 = 1;
            }
            if (h.yv <= (n2 = w_0.scaleKaioDiscipleCost(n2, h, aK2))) {
                return false;
            }
            h.yv -= n2;
            c_02.var_long_c = h.yv;
        }
        return true;
    }

    private static boolean zzDiscTryRegen(H h, c_0 c_02, long l2) {
        aK aK2;
        if (h != null && c_02 != null && c_02.var_a_aK_arr_a != null && c_02.var_a_aK_arr_a.length > 2 && (aK2 = c_02.var_a_aK_arr_a[2]) != null && aK2.a != null && aK2.a.K == 8 && bB <= 0L && ((long)h.yv * 100L <= (long)a.a.l.int_a(h) * 20L || (long)h.yw * 100L <= (long)a.a.l.int_b(h) * 20L) && a.a.l.a(h, aK2, l2) && a.a.l.a(h, c_02, aK2, l2)) {
            wL = 0;
            bB = l2 + 1000L;
            return true;
        }
        return false;
    }

    private static boolean zzDiscBuaActive(H h) {
        return h != null && h.ce > ServerGameClock.nowMillis();
    }

    private static long zzDiscBuaDouble(H h, long l2) {
        if (a.a.l.zzDiscBuaActive(h) && l2 > 0L) {
            if (l2 > 0x3FFFFFFFFFFFFFFFL) {
                return Long.MAX_VALUE;
            }
            return l2 * 2L;
        }
        return l2;
    }

    private static long zzDiscBuaIncoming(H h, long l2) {
        if (a.a.l.zzDiscBuaActive(h) && l2 > 1L) {
            long l3 = l2 / 2L;
            if (l3 >= 1L) {
                return l3;
            }
            return 1L;
        }
        return l2;
    }

    private static aK zzDiscModeSelect(c_0 c_02, int n2, long l2) {
        if (c_02 != null && c_02.var_a_aK_arr_a != null && c_02.var_a_aK_arr_a.length != 0) {
            if (zzDiscCombatMode == 1) {
                aK aK2;
                if (c_02.var_a_aK_arr_a.length > 1 && (aK2 = c_02.var_a_aK_arr_a[1]) != null && aK2.a != null) {
                    return aK2;
                }
            } else if (zzDiscCombatMode == 2) {
                aK aK3;
                if (c_02.var_a_aK_arr_a.length > 2 && (aK3 = c_02.var_a_aK_arr_a[2]) != null && aK3.a != null && aK3.a.K == 9 && l2 - aK3.az >= (long)aK3.oh) {
                    return aK3;
                }
                aK3 = c_02.var_a_aK_arr_a[0];
                if (aK3 != null && aK3.a != null) {
                    return aK3;
                }
            }
        }
        return null;
    }

    private static boolean zzDiscMeleeFinalRange(c_0 c_02, int n2, int n3, aK aK2) {
        return c_02 != null && aK2 != null && a.a.l.zzDiscInRange(c_02.var_int_p, c_02.var_int_q, n2, n3, aK2) && a.a.l.b(c_02.var_int_p, c_02.var_int_q, n2, n3) <= w_0.scaleCadicDiscipleExplosionRange(80, aK2);
    }

    private static boolean zzDiscMobAllowed(m m2, c_0 c_02, c_0 c_03, int n2, boolean bl2) {
        return m2 != null && c_02 != null && c_03 != null && m2.var_long_B > 0L && !m2.aJ && d_0.d(m2) && (!bl2 || m2.var_a_c_0_f == c_02) && a.a.l.b(c_02.var_int_p, c_02.var_int_q, m2.cp, m2.cq) <= n2 && a.a.l.b(c_03.var_int_p, c_03.var_int_q, m2.cp, m2.cq) <= 380;
    }

    private static boolean zzDiscCharAllowed(c_0 c_02, c_0 c_03, c_0 c_04, int n2, boolean bl2) {
        return c_02 != null && c_03 != null && c_04 != null && c_02 != c_03 && c_02 != c_04 && d_0.c(c_02) && (!bl2 || c_02.var_a_c_0_a == c_03) && a.a.l.b(c_03.var_int_p, c_03.var_int_q, c_02.var_int_p, c_02.var_int_q) <= n2 && a.a.l.b(c_04.var_int_p, c_04.var_int_q, c_02.var_int_p, c_02.var_int_q) <= 380;
    }

    private static boolean zzDiscIsMelee(c_0 c_02, aK aK2) {
        return c_02 == null || aK2 == null || c_02.var_a_aK_arr_a == null || c_02.var_a_aK_arr_a.length <= 1 || aK2 != c_02.var_a_aK_arr_a[1];
    }

    private static boolean zzDiscQueuedRangeOK() {
        return true;
    }

    private static m a_m_a(H h, c_0 c_02) {
        m m2;
        if (h.bb == 0) {
            return null;
        }
        if (y != null && d_0.c(y) && a.a.l.b(c_02.var_int_p, c_02.var_int_q, a.a.l.y.var_int_p, a.a.l.y.var_int_q) <= 500) {
            return null;
        }
        if (j != null) {
            if (a.a.l.j.var_long_B > 0L && !a.a.l.j.aJ && d_0.d(j) && a.a.l.b(c_02.var_int_p, c_02.var_int_q, a.a.l.j.cp, a.a.l.j.cq) <= 500) {
                return j;
            }
            j = null;
            m2 = c_02.var_a_m_a;
            if (m2 != null && m2.var_long_B > 0L && !m2.aJ && d_0.d(m2) && a.a.l.b(c_02.var_int_p, c_02.var_int_q, m2.cp, m2.cq) <= 500) {
                return m2;
            }
        }
        m2 = null;
        int n2 = 999999;
        for (int i = 0; i < am.var_a_O_X.size(); ++i) {
            int n3;
            m m3 = (m)am.var_a_O_X.elementAt(i);
            if (m3 == null || m3.var_long_B <= 0L || m3.aJ || !d_0.d(m3) || (n3 = a.a.l.b(c_02.var_int_p, c_02.var_int_q, m3.cp, m3.cq)) >= n2 || n3 > 200) continue;
            n2 = n3;
            m2 = m3;
        }
        return m2;
    }

    private static c_0 a_c_0_a(H h, c_0 c_02) {
        if (h.bb == 0) {
            return null;
        }
        if (j != null && a.a.l.j.var_long_B > 0L && a.a.l.b(c_02.var_int_p, c_02.var_int_q, a.a.l.j.cp, a.a.l.j.cq) <= 500) {
            return null;
        }
        if (y != null) {
            if (d_0.c(y) && a.a.l.b(c_02.var_int_p, c_02.var_int_q, a.a.l.y.var_int_p, a.a.l.y.var_int_q) <= 500) {
                return y;
            }
            y = null;
        }
        return d_0.a(c_02.var_int_p, c_02.var_int_q, 200);
    }

    public static void zzNewDiscipleCreate(H h, int n2, int n3) {
        a.a.l.a(h, (byte)n2, (byte)n3);
    }

    public static void zzNewDiscipleRefresh(H h) {
        a.a.l.a_c_0_b(h);
        r_0.a().fL();
    }

    private static int zzLegacyEquipStat(H h, int n2) {
        long l2 = n2 == 0 ? (long)h.yq : (n2 == 1 ? (long)h.yr : (n2 == 2 ? (long)h.ys : (n2 == 3 ? (long)h.yt * 4L : (long)h.yu)));
        int[] nArray = new int[h.b.length * 16];
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        while (n5 < h.b.length) {
            w_0 w_02 = h.b[n5];
            if (w_02 != null && !w_02.av()) {
                w_02.fU();
                int n6 = 0;
                while (n6 < w_02.xk) {
                    int n7 = w_02.cE[n6];
                    int n8 = w_02.cF[n6];
                    n8 = MasterEquipCompound.adjustSpecialPct(w_02.cG, n7, n8);
                    if (n2 == 0 && (n7 == 6 || n7 == 48)) {
                        l2 += (long)n8;
                    } else if (n2 == 0 && (n7 == 2 || n7 == 22)) {
                        l2 += (long)n8 * 1000L;
                    } else if (n2 == 1 && (n7 == 7 || n7 == 48)) {
                        l2 += (long)n8;
                    } else if (n2 == 1 && (n7 == 2 || n7 == 23)) {
                        l2 += (long)n8 * 1000L;
                    } else if (n2 == 2 && n7 == 0) {
                        l2 += (long)n8;
                    } else if (n2 == 3 && n7 == 47) {
                        l2 += (long)n8;
                    } else if (n2 == 4 && n7 == 14) {
                        l2 += (long)n8;
                    }
                    if (n2 == 0 && n7 == 77 || n2 == 1 && n7 == 103 || n2 == 2 && (n7 == 49 || n7 == 50 || n7 == 117 || n7 == 147)) {
                        nArray[n3++] = n8;
                    }
                    if (n2 <= 2 && n7 == 155) {
                        n4 += 50;
                    }
                    ++n6;
                }
            }
            ++n5;
        }
        n5 = 0;
        while (n5 < n3) {
            l2 += l2 * (long)nArray[n5] / 100L;
            ++n5;
        }
        if (n4 != 0) {
            l2 -= l2 * (long)n4 / 100L;
        }
        if (l2 < 1L) {
            return 1;
        }
        if (l2 > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int)l2;
    }

    private static int zzSafeClamp(long l2, int n2) {
        return (int)Math.max(Math.min(l2, n2 < 0 ? 0L : (long)n2), 0L);
    }

    private static void zzSafeDoubleHp(H h, int n2) {
        h.yv = a.a.l.zzSafeClamp((long)h.yv * 2L, n2);
    }

    private static void zzSafeHealHp(H h, int n2, int n3) {
        int n4 = n3 < 0 ? 0 : n3;
        h.yv = a.a.l.zzSafeClamp((long)h.yv + (long)n2 * (long)n4 / 100L, n2);
    }

    private static void zzSafeHealKi(H h, int n2, int n3) {
        int n4 = n3 < 0 ? 0 : n3;
        h.yw = a.a.l.zzSafeClamp((long)h.yw + (long)n2 * (long)n4 / 100L, n2);
    }

    private static int zzSafePercentCost(int n2, int n3) {
        if (n2 > 0 && n3 > 0) {
            return a.a.l.zzSafeClamp((long)n2 * (long)n3 / 100L, Integer.MAX_VALUE);
        }
        return 0;
    }
}


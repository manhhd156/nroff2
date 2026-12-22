/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.H;
import a.a.O;
import a.a.S;
import a.a.V;
import a.a.Z;
import a.a.aa;
import a.a.b_0;
import a.a.d_0;
import a.a.e;
import a.a.e_0;
import a.a.f_0;
import a.a.j_0;
import a.a.l;
import a.a.p_0;
import a.a.r_0;
import a.a.u_0;
import a.a.v_0;
import a.a.w_0;
import a.a.x;
import a.aK;
import a.aV;
import a.ab;
import a.af;
import a.am;
import a.ax_0;
import a.bK;
import a.bW;
import a.ba;
import a.bk_0;
import a.c_0;
import a.m;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import patch.BadgeSystem;
import patch.CDRDTMBridge;
import patch.CL;
import patch.CollectionAttractHook;
import patch.CollectionFragmentDrop;
import patch.DBFix;
import patch.DH23;
import patch.DR;
import patch.DT;
import patch.DailyQuest;
import patch.GemDailyLimit;
import patch.GreenDragonLeech;
import patch.HiruBridge;
import patch.HiruMobFactory;
import patch.KakarotDamageBridge;
import patch.KakarotSetBonus;
import patch.NappaSetBonus;
import patch.PT;
import patch.PassiveTNSM;
import patch.PlantDrop;
import patch.PorataCraft;
import patch.ServerGameClock;
import patch.SuperMobCycle;
import patch.TempleGateX;
import patch.WhiteCostumeFix;
import patch.WolfHerculeBoss;

/*
 * Renamed from a.a.h
 */
public final class h_0 {
    private static final long[] var_long_arr_i;
    private static final long[] var_long_arr_j;
    private static final boolean[] h;
    private static final byte[] w;
    private static final boolean[] var_boolean_arr_i;
    private static final int[] cv;
    private static final int[] cw;
    private static final int[] cx;
    private static final int wn = 6;
    private static final byte[] x;
    private static final boolean[] var_boolean_arr_j;
    private static final int[] cy;
    private static final int[] cz;
    private static final long[] k;
    private static int wo;
    private static long bg;
    private static int wp;
    private static final long bh = 2000L;
    private static long bi;
    private static long bj;
    private static long bk;

    static {
        var_long_arr_i = new long[256];
        var_long_arr_j = new long[256];
        h = new boolean[256];
        w = new byte[256];
        var_boolean_arr_i = new boolean[256];
        cv = new int[2048];
        cw = new int[2048];
        cx = new int[2048];
        x = new byte[2048];
        var_boolean_arr_j = new boolean[2048];
        cy = new int[12288];
        cz = new int[12288];
        k = new long[2048];
        wo = 1000;
        wp = 324478056;
    }

    private h_0() {
    }

    public static void fv() {
        p_0.fA();
        l.fA();
        int n2 = 0;
        while (n2 < 256) {
            h_0.var_long_arr_i[n2] = 0L;
            h_0.var_long_arr_j[n2] = 0L;
            h_0.h[n2] = false;
            h_0.w[n2] = 0;
            h_0.var_boolean_arr_i[n2] = false;
            ++n2;
        }
        n2 = 0;
        while (n2 < cv.length) {
            GemDailyLimit.onGroundRemoved(n2);
            ++n2;
        }
        wo = 1000;
        bg = 0L;
        SuperMobCycle.resetZone();
    }

    public static void c(m m2) {
        if (m2 == null) {
            return;
        }
        int n2 = m2.cF & 0xFF;
        h_0.var_long_arr_i[n2] = 0L;
        h_0.h[n2] = false;
        h_0.w[n2] = 0;
        h_0.var_boolean_arr_i[n2] = false;
        h_0.var_long_arr_j[n2] = ServerGameClock.nowMillis() + 500L + (long)(n2 % 4) * 150L;
    }

    public static void tm$mobDead(m m2) {
        if (m2 == null) {
            return;
        }
        if (w_0.rollDrop(125, 1)) {
            DT.autoAttract(h_0.tm$drop5(m2, 191, 1, m2.cp - 12, m2.cq));
        }
        if (w_0.rollDrop(125, 1)) {
            DT.autoAttract(h_0.tm$drop5(m2, 192, 1, m2.cp, m2.cq));
        }
        if (w_0.rollDrop(125, 1)) {
            DT.autoAttract(h_0.tm$drop5(m2, 74, 1, m2.cp + 12, m2.cq));
        }
        if (m2 == null) {
            return;
        }
        int n2 = m2.cF & 0xFF;
        h_0.var_boolean_arr_i[n2] = false;
        if (!d_0.c(m2)) {
            long l2 = b_0.a(m2);
            h_0.var_long_arr_i[n2] = l2 > 0L ? ServerGameClock.nowMillis() + l2 : Long.MAX_VALUE;
        }
    }

    static boolean boolean_f(m m2) {
        return m2 != null && var_long_arr_i[m2.cF & 0xFF] != 0L;
    }

    static boolean ae() {
        int n2 = 0;
        while (n2 < var_boolean_arr_i.length) {
            if (var_boolean_arr_i[n2]) {
                return true;
            }
            ++n2;
        }
        return false;
    }

    static void e(m m2) {
        if (m2 != null) {
            int n2 = m2.cF & 0xFF;
            h_0.h[n2] = true;
            h_0.w[n2] = 2;
        }
    }

    static boolean g(m m2) {
        return m2 != null && h[m2.cF & 0xFF];
    }

    public static boolean aj() {
        return ServerGameClock.nowMillis() < bi;
    }

    private static void fw() {
        bi = ServerGameClock.nowMillis() + 2000L;
    }

    public static boolean a(int n2, byte[] byArray) {
        if (n2 == -15) {
            return h_0.al();
        }
        if (n2 == -16) {
            return h_0.ak();
        }
        if (n2 == -20) {
            return h_0.g(byArray);
        }
        if (n2 == -60) {
            return h_0.d(byArray);
        }
        if (n2 != -4 && n2 != 67 && n2 != 54) {
            return false;
        }
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 != null && c_02.var_int_w != 5 && c_02.var_long_c > 0L && c_02.var_int_ab > 0 && !p_0.boolean_a(c_02.var_a_aK_a)) {
            return true;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (n2 == 54) {
                int n3 = byArray.length - 1;
                int n4 = 0;
                while (n4 < n3) {
                    h_0.u(dataInputStream.readUnsignedByte());
                    ++n4;
                }
            } else {
                int n5 = dataInputStream.readUnsignedByte();
                int n6 = 0;
                while (n6 < n5) {
                    h_0.u(dataInputStream.readUnsignedByte());
                    ++n6;
                }
            }
            return true;
        }
        catch (Exception exception) {
            System.out.println(">> OFFLINE COMBAT: unreadable command=" + n2);
            return true;
        }
    }

    private static boolean d(byte[] byArray) {
        block8: {
            block7: {
                block6: {
                    if (!p_0.aD()) break block6;
                    return true;
                }
                if (byArray != null && byArray.length >= 5) break block7;
                return true;
            }
            c_0 c_02 = c_0.a_c_0_a();
            if (c_02 == null || c_02.var_int_w == 5 || c_02.var_long_c <= 0L || c_02.var_int_ab <= 0 || p_0.boolean_a(c_02.var_a_aK_a)) break block8;
            return true;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            int n2 = (byArray.length - 1) / 4;
            int n3 = 0;
            while (n3 < n2) {
                h_0.t(dataInputStream.readInt());
                ++n3;
            }
            return true;
        }
        catch (Exception exception) {
            System.out.println(">> OFFLINE COMBAT: unreadable native boss attack");
            return true;
        }
    }

    private static boolean t(int n2) {
        return h_0.a(n2, null, false);
    }

    static boolean a(int n2, aK aK2) {
        return h_0.a(n2, aK2, true);
    }

    static boolean b(int n2, aK aK2) {
        return h_0.a(n2, aK2, true);
    }

    private static boolean dh$attackChar0(int n2, aK aK2, boolean bl2) {
        boolean bl3;
        aK aK3;
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null || c_02.var_int_w == 5 || c_02.var_long_c <= 0L) {
            return true;
        }
        H h = r_0.a().var_a_a_H_b;
        if (c_02.var_int_ab <= 0) {
            e_0.B("Th\u1ec3 l\u1ef1c \u0111\u00e3 c\u1ea1n ki\u1ec7t, h\u00e3y ngh\u1ec9 ng\u01a1i \u0111\u1ec3 l\u1ea5y l\u1ea1i s\u1ee9c");
            return true;
        }
        int n3 = (int)c_02.var_long_f;
        if (n3 < 1 && h != null) {
            n3 = h.xz;
        }
        if (n3 < 1) {
            n3 = 1;
        }
        aK aK4 = aK3 = aK2 == null ? c_02.var_a_aK_a : aK2;
        if (!bl2 && p_0.b(aK3, n2)) {
            return true;
        }
        if (p_0.d(aK3)) {
            p_0.q(h_0.d(n2));
            u_0.d(aK3);
            return true;
        }
        int n4 = h_0.a(aK3);
        boolean bl4 = h_0.v(n4);
        long l2 = h_0.a(c_02, aK3, n3);
        l2 = u_0.a(l2, n3, aK3, bl4);
        if (!bl4) {
            l2 = a.a.x.a(h, l2, false, n4);
        }
        if (l2 < 1L) {
            l2 = 1L;
        }
        boolean bl5 = bl3 = !bl4 && (u_0.f(c_02) || p_0.aC() || h_0.w(100) < KakarotDamageBridge.applyKaioPlayerCritChance(h, c_02.var_int_I));
        if (bl3) {
            l2 *= 2L;
            l2 = w_0.applyCriticalBonus(h, l2);
        }
        if (!bl4) {
            l2 = u_0.b(l2, n4);
        }
        if (!bl4) {
            l2 = h_0.a(l2);
        }
        l2 = a.a.x.b(h, l2, n4);
        l2 = KakarotDamageBridge.applyOutgoingDamage(h, l2, aK3);
        if (h != null && a.a.x.boolean_h(h, 217) && c_02.var_long_c <= 1L) {
            l2 = 0L;
            e_0.B("B\u1ea1n \u0111ang \u0111\u01b0\u1ee3c b\u00f9a b\u1ea5t t\u1eed b\u1ea3o v\u1ec7 kh\u00f4ng th\u1ec3 t\u1ea5n c\u00f4ng!");
        }
        if (h != null && a.a.x.boolean_h(h, 214)) {
            l2 += l2 * 150L / 100L;
        }
        c_0 c_03 = h_0.d(n2);
        l2 = w_0.applyChampaPlayerBossDamage(h, l2, c_03);
        long l3 = c_03 == null ? 0L : c_03.var_long_c;
        boolean bl6 = d_0.a(n2, l2, bl3, n4);
        if (bl6) {
            long l4;
            long l5 = l4 = c_03 == null ? l2 : l3 - c_03.var_long_c;
            if (l4 < 0L) {
                l4 = 0L;
            }
            a.a.x.a(h, l4, c_03 == null ? c_02.var_int_p : c_03.var_int_p, c_03 == null ? c_02.var_int_q : c_03.var_int_q);
            GreenDragonLeech.onConfirmedHit(h, l4, c_03);
            p_0.q(c_03);
            int n5 = l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
            p_0.a(c_03, n5, bl3, aK3);
            p_0.b(c_03, n4);
            p_0.void_e(aK3);
        }
        return bl6;
    }

    private static c_0 d(int n2) {
        int n3 = 0;
        while (n3 < am.U.size()) {
            c_0 c_02 = (c_0)am.U.elementAt(n3);
            if (c_02 != null && c_02.var_int_y == n2) {
                return c_02;
            }
            ++n3;
        }
        return null;
    }

    public static boolean e(byte[] byArray) {
        c_0 c_02;
        short s;
        block5: {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            s = dataInputStream.readShort();
            c_02 = c_0.a_c_0_a();
            if (c_02 != null && c_02.var_a_O_b != null) break block5;
            return true;
        }
        try {
            int n2 = 0;
            while (n2 < c_02.var_a_O_b.size()) {
                aK aK2 = (aK)c_02.var_a_O_b.elementAt(n2);
                if (aK2 != null && aK2.Q == s) {
                    c_02.var_a_aK_a = aK2;
                    c_02.var_int_X = aK2.a.K;
                    H h = r_0.a().var_a_a_H_b;
                    if (h == null) break;
                    h.yi = s;
                    break;
                }
                ++n2;
            }
            return true;
        }
        catch (Exception exception) {
            return true;
        }
    }

    public static boolean f(byte[] byArray) {
        try {
            byte[] byArray2 = new byte[10];
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            int n2 = 0;
            while (n2 < 10) {
                try {
                    byArray2[n2] = dataInputStream.readByte();
                }
                catch (IOException iOException) {
                    byArray2[n2] = -1;
                }
                ++n2;
            }
            am.a_am_a().c(byArray2);
            am.a_am_a().b(byArray2);
            am.a_am_a().d(byArray2);
            H h = r_0.a().var_a_a_H_b;
            if (h != null) {
                System.arraycopy(byArray2, 0, h.y, 0, 10);
                c_0 c_02 = c_0.a_c_0_a();
                if (c_02 != null && c_02.var_a_aK_a != null) {
                    h.yi = c_02.var_a_aK_a.Q;
                }
            }
            return true;
        }
        catch (Exception exception) {
            return true;
        }
    }

    private static boolean u(int n2) {
        return h_0.b(n2, null, false);
    }

    static boolean c(int n2, aK aK2) {
        return h_0.b(n2, aK2, true);
    }

    static boolean d(int n2, aK aK2) {
        return h_0.b(n2, aK2, true);
    }

    private static boolean b(int n2, aK aK2, boolean bl2) {
        int n3;
        boolean bl3;
        boolean bl4;
        aK aK3;
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02.var_int_w == 5 || c_02.var_long_c <= 0L) {
            return true;
        }
        H h = r_0.a().var_a_a_H_b;
        if (c_02.var_int_ab <= 0) {
            e_0.B("Th\u1ec3 l\u1ef1c \u0111\u00e3 c\u1ea1n ki\u1ec7t, h\u00e3y ngh\u1ec9 ng\u01a1i \u0111\u1ec3 l\u1ea5y l\u1ea1i s\u1ee9c");
            return true;
        }
        int n4 = (int)c_02.var_long_f;
        if (n4 < 1 && h != null) {
            n4 = h.xz;
        }
        if (n4 < 1) {
            n4 = 1;
        }
        aK aK4 = aK3 = aK2 == null ? c_02.var_a_aK_a : aK2;
        if (!bl2 && p_0.a(aK3, n2)) {
            return true;
        }
        if (p_0.d(aK3)) {
            p_0.h(h_0.b(n2));
            u_0.d(aK3);
            return true;
        }
        int n5 = h_0.a(aK3);
        boolean bl5 = h_0.v(n5);
        long l2 = h_0.a(c_02, aK3, n4);
        l2 = u_0.a(l2, n4, aK3, bl5);
        if (!bl5) {
            l2 = a.a.x.a(h, l2, true, n5);
        }
        if (l2 < 1L) {
            l2 = 1L;
        }
        boolean bl6 = bl4 = !bl5 && (u_0.f(c_02) || p_0.aC() || h_0.w(100) < KakarotDamageBridge.applyKaioPlayerCritChance(h, c_02.var_int_I));
        if (bl4) {
            l2 *= 2L;
            l2 = w_0.applyCriticalBonus(h, l2);
        }
        if (!bl5) {
            l2 = u_0.b(l2, n5);
        }
        if (!bl5) {
            l2 = h_0.a(l2);
        }
        l2 = a.a.x.b(h, l2, n5);
        l2 = KakarotDamageBridge.applyOutgoingDamage(h, l2, aK3);
        if (h != null && a.a.x.boolean_h(h, 217) && c_02.var_long_c <= 1L) {
            if (c_02.var_long_c < 1L) {
                c_02.var_long_c = 1L;
                h.xF = 1;
            }
            l2 = 0L;
            e_0.B("B\u1ea1n \u0111ang \u0111\u01b0\u1ee3c b\u00f9a b\u1ea5t t\u1eed b\u1ea3o v\u1ec7 kh\u00f4ng th\u1ec3 t\u1ea5n c\u00f4ng!");
        }
        if (h != null && a.a.x.boolean_h(h, 214)) {
            l2 += l2 * 150L / 100L;
        }
        if (bl3 = aa.a(n2, n3 = l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2, bl4)) {
            int n6 = n2 & 0xFF;
            h_0.h[n6] = true;
            h_0.w[n6] = 1;
            if (h != null && h.gI) {
                h_0.var_boolean_arr_i[n6] = true;
            }
            m m2 = h_0.b(n2);
            p_0.h(m2);
            p_0.a(m2, n3, bl4, aK3);
            p_0.a(m2, n5);
            p_0.void_e(aK3);
        }
        return bl3;
    }

    private static boolean v(int n2) {
        return n2 == 10 || n2 == 11 || n2 == 20;
    }

    private static int a(aK aK2) {
        return aK2 == null || aK2.a == null ? -1 : (int)aK2.a.K;
    }

    private static long a(c_0 c_02, aK aK2, int n2) {
        int n3;
        int n4 = h_0.a(aK2);
        if (n4 == 11) {
            return c_02.var_long_e * (long)aK2.R / 100L;
        }
        if (n4 == 10) {
            aV aV2;
            long l2 = c_02.var_long_c;
            int n5 = 0;
            while (n5 < am.var_a_O_X.size()) {
                aV2 = (m)am.var_a_O_X.elementAt(n5);
                if (aV2 != null && aV2.var_long_B > 0L) {
                    l2 = h_0.a(l2, aV2.var_long_B);
                }
                ++n5;
            }
            n5 = 0;
            while (n5 < am.U.size()) {
                aV2 = (c_0)am.U.elementAt(n5);
                if (aV2 != null && aV2 != c_02 && ((c_0)aV2).var_long_c > 0L) {
                    l2 = h_0.a(l2, ((c_0)aV2).var_long_c);
                }
                ++n5;
            }
            long l3 = h_0.a(l2 / 10L, (long)n2 * 10L);
            if (h_0.a(r_0.a().var_a_a_H_b, 128, 140)) {
                l3 = l3 > 0x2AAAAAAAAAAAAAAAL ? Long.MAX_VALUE : l3 * 3L;
            }
            return l3;
        }
        if (n4 == 20) {
            return h_0.a((long)n2 * 2L);
        }
        int n6 = n3 = aK2 == null ? 100 : (int)aK2.R;
        if (n3 <= 0) {
            n3 = 100;
        }
        return (long)n2 * (long)n3 / 100L;
    }

    private static long a(long l2, long l3) {
        return l3 > 0L && l2 > Long.MAX_VALUE - l3 ? Long.MAX_VALUE : l2 + l3;
    }

    private static boolean a(H h, int n2, int n3) {
        if (h == null || h.d == null || h.d.length < 5) {
            return false;
        }
        int n4 = 0;
        while (n4 < 5) {
            w_0 w_02 = h.d[n4];
            if (w_02 == null || w_02.av()) {
                return false;
            }
            w_02.fU();
            boolean bl2 = false;
            int n5 = 0;
            while (n5 < w_02.xk) {
                if (w_02.cE[n5] == n2 || w_02.cE[n5] == n3) {
                    bl2 = true;
                    break;
                }
                ++n5;
            }
            if (!bl2) {
                return false;
            }
            ++n4;
        }
        return true;
    }

    private static m b(int n2) {
        int n3 = 0;
        while (n3 < am.var_a_O_X.size()) {
            m m2 = (m)am.var_a_O_X.elementAt(n3);
            if (m2 != null && m2.cF == n2) {
                return m2;
            }
            ++n3;
        }
        return null;
    }

    public static void tm$tick() {
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null || c_02.var_long_b <= 0L) {
            return;
        }
        if (h_0.a(c_02) >= 0) {
            return;
        }
        if (ba.g(c_02.var_int_p / ba.aA, c_02.var_int_q / ba.aA) != 0) {
            return;
        }
        long l2 = c_02.var_long_e / (c_02.var_byte_n == 1 ? 200L : 100L);
        c_02.var_long_b = l2 >= c_02.var_long_b ? 0L : (c_02.var_long_b -= l2);
    }

    private static int a(c_0 c_02) {
        ab[] abArray = c_02.var_a_ab_arr_c;
        if (abArray == null) {
            return -1;
        }
        int n2 = 0;
        while (n2 < abArray.length) {
            byte by2;
            if (abArray[n2] != null && abArray[n2].a != null && ((by2 = abArray[n2].a.aK) == 23 || by2 == 24)) {
                return abArray[n2].a.aj;
            }
            ++n2;
        }
        return -1;
    }

    private static void a(c_0 c_02, long l2) {
        H h;
        long l3;
        boolean bl2;
        int n2 = h_0.a(c_02);
        if (n2 == -1) {
            return;
        }
        boolean bl3 = n2 == 396 || n2 == 532;
        boolean bl4 = bl2 = bl3 || n2 == 349 || n2 == 350 || n2 == 351;
        if (!bl3 && !bl2) {
            return;
        }
        if (ba.g(c_02.var_int_p / ba.aA, c_02.var_int_q / ba.aA) != 0) {
            return;
        }
        if (l2 < bj + 1000L) {
            return;
        }
        bj = l2;
        boolean bl5 = false;
        if (bl3 && c_02.var_long_c < c_02.var_long_d) {
            l3 = c_02.var_long_d / 100L;
            if (l3 < 1L) {
                l3 = 1L;
            }
            c_02.var_long_c += l3;
            if (c_02.var_long_c > c_02.var_long_d) {
                c_02.var_long_c = c_02.var_long_d;
            }
            bl5 = true;
        }
        if (bl2 && c_02.var_long_b < c_02.var_long_e) {
            l3 = c_02.var_long_e / 100L;
            if (l3 < 1L) {
                l3 = 1L;
            }
            c_02.var_long_b += l3;
            if (c_02.var_long_b > c_02.var_long_e) {
                c_02.var_long_b = c_02.var_long_e;
            }
            bl5 = true;
        }
        if (bl5 && (h = r_0.a().var_a_a_H_b) != null) {
            h.xF = (int)c_02.var_long_c;
            h.xG = (int)c_02.var_long_b;
        }
    }

    public static void d() {
        H h;
        Z.d();
        r_0.a().fM();
        if (!r_0.a().gE) {
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        h_0.e(l2);
        j_0.d();
        a.a.m.d();
        d_0.d();
        p_0.d();
        l.d();
        c_0 c_02 = c_0.a_c_0_a();
        H h2 = r_0.a().var_a_a_H_b;
        if (PorataCraft.shouldRegen(h2)) {
            int n2 = PorataCraft.regenHpPct(h2);
            if (n2 != 0) {
                c_02.var_long_c = PorataCraft.heal(c_02.var_long_c, c_02.var_long_d, n2);
                h2.xF = (int)c_02.var_long_c;
            }
            if ((n2 = PorataCraft.regenKiPct(h2)) != 0) {
                c_02.var_long_b = PorataCraft.heal(c_02.var_long_b, c_02.var_long_e, n2);
                h2.xG = (int)c_02.var_long_b;
            }
        }
        HiruMobFactory.tick();
        a.a.x.g(r_0.a().var_a_a_H_b, l2);
        if (c_02.var_long_c <= 0L && !c_02.var_boolean_ab) {
            h_0.j(c_02);
        }
        if (c_02.var_long_c <= 0L || c_02.var_int_w == 5) {
            h_0.k(c_02);
            h_0.d(l2);
            return;
        }
        H h3 = r_0.a().var_a_a_H_b;
        if (h3 != null) {
            h3.xF = (int)c_02.var_long_c;
            h3.xG = (int)c_02.var_long_b;
        }
        a.a.x.y(r_0.a().var_a_a_H_b);
        h_0.a(c_02, l2);
        a.a.x.void_d(r_0.a().var_a_a_H_b, l2);
        a.a.x.f(r_0.a().var_a_a_H_b, l2);
        if (l2 >= bk + 60000L) {
            bk = l2;
            h = r_0.a().var_a_a_H_b;
            if (h != null && c_02.var_int_ab < h.yh) {
                ++c_02.var_int_ab;
                h.yg = c_02.var_int_ab;
            }
        }
        h = r_0.a().var_a_a_H_b;
        boolean bl2 = a.a.x.boolean_c(h, l2);
        boolean bl3 = l.boolean_a(l2);
        int n3 = 0;
        while (n3 < am.var_a_O_X.size()) {
            block21: {
                boolean bl4;
                boolean bl5;
                c_0 c_03;
                m m2;
                block23: {
                    int n4;
                    boolean bl6;
                    block25: {
                        int n5;
                        block26: {
                            block24: {
                                int n6;
                                block22: {
                                    m2 = (m)am.var_a_O_X.elementAt(n3);
                                    n5 = m2.cF & 0xFF;
                                    if (HiruBridge.skipNormalAI(m2)) break block21;
                                    if (m2.cG == 117) {
                                        h_0.b(m2, c_02);
                                    }
                                    if (var_long_arr_i[n5] == 0L) break block22;
                                    if (l2 >= var_long_arr_i[n5]) {
                                        if (b_0.boolean_b(m2)) {
                                            h_0.a(m2, l2);
                                        } else {
                                            h_0.var_long_arr_i[n5] = Long.MAX_VALUE;
                                        }
                                    }
                                    break block21;
                                }
                                if (m2.var_long_B <= 0L || d_0.c(m2) && !d_0.d(m2) || (n6 = m2.cG) == 0 || n6 == 76 || n6 == 103 || n6 == 117 || !p_0.i(m2) || !(bl6 = h_0.h[n5]) && n6 <= 18 || l2 < var_long_arr_j[n5]) break block21;
                                n4 = bl6 ? 300 : 100;
                                c_03 = l.f();
                                bl5 = c_03 != null && !bl3 && h_0.a(m2.cp - c_03.var_int_p) <= n4 && h_0.a(m2.cq - c_03.var_int_q) <= 80;
                                boolean bl7 = bl4 = !bl2 && h_0.a(m2.cp - c_02.var_int_p) <= n4 && h_0.a(m2.cq - c_02.var_int_q) <= 80;
                                if (!bl6) break block23;
                                if (w[n5] != 2 || !bl5) break block24;
                                h_0.var_long_arr_j[n5] = l2 + 1000L;
                                h_0.void_f(m2);
                                break block21;
                            }
                            if (w[n5] != 1) break block25;
                            if (!bl4) break block26;
                            h_0.var_long_arr_j[n5] = l2 + 1000L;
                            h_0.a(m2, c_02);
                            break block21;
                        }
                        if (var_boolean_arr_i[n5]) break block21;
                    }
                    h_0.h[n5] = false;
                    h_0.w[n5] = 0;
                    bl6 = false;
                    n4 = 100;
                    bl5 = c_03 != null && !bl3 && h_0.a(m2.cp - c_03.var_int_p) <= n4 && h_0.a(m2.cq - c_03.var_int_q) <= 80;
                    boolean bl8 = bl4 = !bl2 && h_0.a(m2.cp - c_02.var_int_p) <= n4 && h_0.a(m2.cq - c_02.var_int_q) <= 80;
                }
                if (bl5 || bl4) {
                    h_0.var_long_arr_j[n5] = l2 + 2000L;
                    if (bl5 && (!bl4 || h_0.long_a(m2.cp, m2.cq, c_03.var_int_p, c_03.var_int_q) <= h_0.long_a(m2.cp, m2.cq, c_02.var_int_p, c_02.var_int_q))) {
                        h_0.void_f(m2);
                    } else {
                        h_0.a(m2, c_02);
                    }
                    if (c_02.var_long_c <= 0L) break;
                }
            }
            ++n3;
        }
    }

    private static void d(long l2) {
        H h = r_0.a().var_a_a_H_b;
        if (h == null || !h.gN || h.yv <= 0 || h.bb == 3 || h.bb == 4 || h.bc != 0) {
            return;
        }
        if (l.boolean_a(l2)) {
            return;
        }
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
            return;
        }
        n2 = 0;
        while (n2 < am.var_a_O_X.size()) {
            m m2 = (m)am.var_a_O_X.elementAt(n2);
            int n3 = m2.cF & 0xFF;
            if (!HiruBridge.skipNormalAI(m2)) {
                int n4;
                if (m2.cG == 117) {
                    h_0.b(m2, c_0.a_c_0_a());
                }
                if (var_long_arr_i[n3] != 0L) {
                    if (l2 >= var_long_arr_i[n3]) {
                        if (b_0.boolean_b(m2)) {
                            h_0.a(m2, l2);
                        } else {
                            h_0.var_long_arr_i[n3] = Long.MAX_VALUE;
                        }
                    }
                } else if (m2.var_long_B > 0L && (!d_0.c(m2) || d_0.d(m2)) && (n4 = m2.cG) != 0 && n4 != 76 && n4 != 103 && n4 != 117 && p_0.i(m2)) {
                    boolean bl3 = h_0.h[n3];
                    if (bl3 && w[n3] == 1) {
                        h_0.h[n3] = false;
                        h_0.w[n3] = 0;
                        bl3 = false;
                    }
                    if ((bl3 || n4 > 18) && l2 >= var_long_arr_j[n3]) {
                        int n5;
                        int n6 = n5 = bl3 ? 300 : 100;
                        if (h_0.a(m2.cp - c_02.var_int_p) <= n5 && h_0.a(m2.cq - c_02.var_int_q) <= 80) {
                            h_0.var_long_arr_j[n3] = l2 + (bl3 ? 1000L : 2000L);
                            h_0.void_f(m2);
                            if (h.yv <= 0) break;
                        }
                    }
                }
            }
            ++n2;
        }
    }

    private static void a(m m2, c_0 c_02) {
        long l2;
        boolean bl2;
        long l3;
        l.g(m2);
        int n2 = h_0.b(m2);
        if (d_0.c(m2)) {
            l3 = d_0.a(m2);
        } else {
            l3 = b_0.long_b(m2);
            if (l3 < 0L) {
                l3 = m2.var_long_C * (long)(n2 + h_0.w(3) - 1) / 100L;
                int n3 = m2.cI * 10;
                if (n3 > 0) {
                    l3 += (long)(h_0.w(n3 * 2 + 1) - n3);
                    l3 = CDRDTMBridge.adjustTreasureMobDamage(m2, l3);
                    l3 = p_0.skill$chocolateMobDamage(m2, l3);
                }
            }
        }
        H h = r_0.a().var_a_a_H_b;
        if (h != null && a.a.x.boolean_h(h, 215)) {
            l3 /= 2L;
        }
        if ((bl2 = KakarotSetBonus.dodgeForTarget(h, c_02)) || f_0.ah() || h_0.aj()) {
            l3 = 0L;
        } else {
            l3 = a.a.x.long_b(h, l3);
            l3 -= c_02.var_long_g;
            l3 = a.a.x.long_e(h, l3);
            if (a.a.x.boolean_g(h, 638)) {
                l3 /= 10L;
            }
            if (l3 < 1L) {
                l3 = 1L;
            }
            if (h != null) {
                if (a.a.x.boolean_h(h, 215)) {
                    l3 /= 2L;
                }
                if (l3 < 1L) {
                    l3 = 1L;
                }
            }
            l3 = p_0.d(l3);
            if (h != null && a.a.x.boolean_h(h, 217) && l3 >= c_02.var_long_c) {
                l3 = c_02.var_long_c - 1L;
            }
        }
        long l4 = l2 = l3 > c_02.var_long_c ? c_02.var_long_c : l3;
        if (m2.aK) {
            c_02.a(l3, 0L, false, true);
        } else {
            m2.D = l3;
            m2.E = 0L;
            m2.a(c_02);
        }
        long l5 = NappaSetBonus.reflectionForTarget(h, c_02, l2);
        if (l5 > 0L && PassiveTNSM.hit(m2.cF, l5 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l5, false, false)) {
            a.a.x.w(m2.cp, m2.int_b());
        }
        if (c_02.var_long_c <= 0L) {
            h_0.j(c_02);
        }
    }

    private static void void_f(m m2) {
        long l2;
        c_0 c_02 = c_0.a_c_0_b();
        m2.a(c_02);
        int n2 = h_0.b(m2);
        if (d_0.c(m2)) {
            l2 = d_0.a(m2);
        } else {
            l2 = b_0.long_b(m2);
            if (l2 < 0L) {
                l2 = m2.var_long_C * (long)(n2 + h_0.w(3) - 1) / 100L;
                l2 = CDRDTMBridge.adjustTreasureMobDamage(m2, l2);
                l2 = p_0.skill$chocolateMobDamage(m2, l2);
            }
        }
        l.b(m2, l2);
    }

    static void j(c_0 c_02) {
        bi = 0L;
        int n2 = 0;
        while (n2 < var_boolean_arr_i.length) {
            h_0.var_boolean_arr_i[n2] = false;
            ++n2;
        }
        d_0.fq();
        if (c_02 == null) {
            return;
        }
        p_0.gv();
        c_02.var_boolean_ab = true;
        if (c_02.var_int_w != 5) {
            c_02.a((short)c_02.var_int_p, (short)c_02.var_int_q);
        }
        h_0.k(c_02);
        H h = r_0.a().var_a_a_H_b;
        if (h != null) {
            h.xF = 0;
        }
        am.a_am_a().cS();
        System.out.println(">> OFFLINE COMBAT: player defeated; exhausted menu ready");
    }

    private static void k(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        int n2 = 0;
        while (n2 < am.var_a_O_X.size()) {
            m m2 = (m)am.var_a_O_X.elementAt(n2);
            if (m2 != null) {
                m2.c(c_02);
            }
            ++n2;
        }
    }

    private static void a(m m2, long l2) {
        int n2 = m2.cF & 0xFF;
        m2.cp = m2.cC;
        m2.cq = m2.cD;
        m2.var_long_B = m2.var_long_C;
        m2.cy = 5;
        m2.aL = false;
        m2.aq();
        h_0.var_long_arr_i[n2] = 0L;
        h_0.h[n2] = false;
        h_0.w[n2] = 0;
        h_0.var_boolean_arr_i[n2] = false;
        h_0.var_long_arr_j[n2] = l2 + 600L;
        ax_0.h(60, m2.cp, m2.cq, 1);
        System.out.println(">> OFFLINE COMBAT: mob respawn runtime=" + m2.cF);
        SuperMobCycle.onRespawn(m2);
    }

    private static boolean ak() {
        H h = r_0.a().var_a_a_H_b;
        c_0 c_02 = c_0.a_c_0_a();
        if (h == null || !h_0.e(c_02)) {
            return true;
        }
        if (h.xv < 1) {
            e_0.B("Kh\u00f4ng \u0111\u1ee7 ng\u1ecdc \u0111\u1ec3 h\u1ed3i sinh");
            return true;
        }
        --h.xv;
        c_02.var_int_U = h.xv;
        c_02.var_java_lang_String_f = af.d(h.xv);
        h_0.a(c_02, h, true);
        if (h.n != null && h.n.length > 13) {
            h.n[13] = h.n[13] + 1L;
        }
        r_0.a().fL();
        System.out.println(">> OFFLINE COMBAT: player respawned with 1 gem");
        return true;
    }

    private static boolean al() {
        H h = r_0.a().var_a_a_H_b;
        c_0 c_02 = c_0.a_c_0_a();
        if (h != null && h_0.e(c_02)) {
            h_0.a(c_02, h, false);
            int n2 = 21 + h.aX;
            S.i(n2, e.v(n2), 5);
        }
        return true;
    }

    private static void a(c_0 c_02, H h, boolean bl2) {
        V.d(h, true);
        c_02.Z();
        if (bl2) {
            c_02.var_long_c = c_02.var_long_d;
            c_02.var_long_b = c_02.var_long_e;
        } else {
            c_02.var_long_c = 1L;
            c_02.var_long_b = 1L;
        }
        c_02.var_boolean_I = false;
        c_02.var_boolean_ab = false;
        h.xF = (int)c_02.var_long_c;
        h.xG = (int)c_02.var_long_b;
        h_0.fw();
        am.a_am_a().cS();
    }

    private static boolean e(c_0 c_02) {
        return c_02.var_long_c <= 0L || c_02.var_int_w == 5 || c_02.var_boolean_ab;
    }

    public static int a(m m2, int n2, int n3) {
        if (!DT.allowCampGroundItem(n2)) {
            return -1;
        }
        if (!(n2 != 18 || ba.pU >= 53 && ba.pU <= 62 || ba.pU >= 135 && ba.pU <= 138)) {
            return -1;
        }
        return h_0.a(m2, n2, n3, -1, 0);
    }

    public static int tm$drop5(m m2, int n2, int n3, int n4, int n5) {
        if (!DT.allowCampGroundItem(n2)) {
            int n6 = -1;
            return CollectionAttractHook.onDrop(n2, n6);
        }
        if (m2 == null || n2 < 0) {
            int n7 = -1;
            return CollectionAttractHook.onDrop(n2, n7);
        }
        int n8 = h_0.B();
        if (n8 < 0) {
            int n9 = -1;
            return CollectionAttractHook.onDrop(n2, n9);
        }
        h_0.cv[n8] = n2;
        h_0.cw[n8] = n3 < 1 ? 1 : n3;
        h_0.cx[n8] = m2.cI;
        h_0.l(n8, 0, n4, n5);
        h_0.k[n8] = ServerGameClock.nowMillis() + 50000L;
        am.V.b(new bk_0(-1, (short)n8, (short)n2, m2.cp, m2.cq, (short)cw[n8]));
        int n10 = n8;
        return CollectionAttractHook.onDrop(n2, n10);
    }

    public static int a(m m2, int n2, int n3, int[] nArray, int[] nArray2) {
        if (!DT.allowCampGroundItem(n2)) {
            return -1;
        }
        if (m2 == null || n2 < 0) {
            return -1;
        }
        int n4 = h_0.B();
        if (n4 < 0) {
            return -1;
        }
        h_0.cv[n4] = n2;
        h_0.cw[n4] = n3 < 1 ? 1 : n3;
        h_0.cx[n4] = m2.cI;
        h_0.var_boolean_arr_j[n4] = true;
        int n5 = nArray == null ? 0 : nArray.length;
        int n6 = 0;
        while (n6 < n5 && n6 < 6) {
            int n7 = nArray2 != null && n6 < nArray2.length ? nArray2[n6] : 0;
            h_0.l(n4, n6, nArray[n6], n7);
            ++n6;
        }
        h_0.k[n4] = ServerGameClock.nowMillis() + 50000L;
        am.V.b(new bk_0(-1, (short)n4, (short)n2, m2.cp, m2.cq, (short)cw[n4]));
        return n4;
    }

    public static void g(int n2, int n3, int n4) {
        h_0.k(n2, 1, n3, n4);
    }

    public static void k(int n2, int n3, int n4, int n5) {
        if (!DT.allowCampGroundItem(n2)) {
            return;
        }
        if (n2 < 0) {
            return;
        }
        int n6 = h_0.B();
        if (n6 < 0) {
            return;
        }
        if (n3 < 1) {
            n3 = 1;
        }
        h_0.cv[n6] = n2;
        h_0.cw[n6] = n3;
        h_0.cx[n6] = 1;
        h_0.ao(n6);
        h_0.k[n6] = 0L;
        am.V.b(new bk_0(-1, (short)n6, (short)n2, n4, n5, (short)n3));
        System.out.println(">>>> OFFLINE QUEST ITEM: template=" + n2 + " map=" + ba.pU);
    }

    private static boolean g(byte[] byArray) {
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            short s = dataInputStream.readShort();
            h_0.d((int)s, true);
            return true;
        }
        catch (Exception exception) {
            return true;
        }
    }

    public static void d(int n2, boolean bl2) {
        if (WolfHerculeBoss.blockPickup(n2)) {
            return;
        }
        if (n2 < 0 || n2 >= cv.length || cv[n2] < 0) {
            return;
        }
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        int n3 = cv[n2];
        if (n3 == 74) {
            h_0.a(h, n2);
            return;
        }
        if (n3 == 191) {
            h_0.a(h, n2);
            return;
        }
        if (n3 == 192) {
            h_0.a(h, n2);
            return;
        }
        if (n3 == 74 && ba.pU == 21 + h.aX) {
            h_0.a(h, n2);
            return;
        }
        if (n3 == 516) {
            h_0.a(h, n2);
            return;
        }
        int n4 = h_0.x(n3);
        if (n4 >= 0) {
            h_0.a(h, n2, bl2, n4);
            return;
        }
        if (!h_0.a(h, n3, cw[n2], cx[n2], n2)) {
            e_0.B("H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y");
            return;
        }
        int n5 = 0;
        while (n5 < am.V.size()) {
            bk_0 bk_02 = (bk_0)am.V.elementAt(n5);
            if (bk_02.qW == n2) {
                bk_02.s(c_0.a_c_0_a().var_int_p, c_0.a_c_0_a().var_int_q - 10);
                break;
            }
            ++n5;
        }
        n5 = cw[n2];
        GemDailyLimit.onGroundRemoved(n2);
        GemDailyLimit.onGroundPicked(n3, n5);
        BadgeSystem.onGroundItemPicked(n3, n5);
        PT.onGroundItemPicked(n3);
        v_0.m(h);
        r_0.a().fL();
        if (bl2) {
            e_0.B("\u0110\u00e3 nh\u1eb7t v\u1eadt ph\u1ea9m");
        }
    }

    public static void am(int n2) {
    }

    private static void a(H h, int n2) {
        int n3 = cv[n2];
        c_0 c_02 = c_0.a_c_0_a();
        for (int i = 0; i < am.V.size(); ++i) {
            bk_0 bk_02 = (bk_0)am.V.elementAt(i);
            if (bk_02.qW != n2) continue;
            bk_02.s(c_02.var_int_p, c_02.var_int_q - 10);
            break;
        }
        GemDailyLimit.onGroundRemoved(n2);
        if (n3 == 191) {
            c_02.var_long_c = c_02.var_long_d;
            h.xF = (int)c_02.var_long_c;
            e_0.B("B\u1ea1n \u0111\u00e3 \u0103n C\u00e0 chua");
        } else if (n3 == 192) {
            c_02.var_long_b = c_02.var_long_e;
            h.xG = (int)c_02.var_long_b;
            e_0.B("B\u1ea1n \u0111\u00e3 \u0103n C\u00e0 r\u1ed1t");
        } else if (n3 == 516) {
            long l2 = c_02.var_long_c + c_02.var_long_d * (long)30 / (long)100;
            if (l2 > c_02.var_long_d) {
                l2 = c_02.var_long_d;
            }
            c_02.var_long_c = l2;
            long l3 = c_02.var_long_b + c_02.var_long_e * (long)30 / (long)100;
            if (l3 > c_02.var_long_e) {
                l3 = c_02.var_long_e;
            }
            c_02.var_long_b = l3;
            h.xF = (int)c_02.var_long_c;
            h.xG = (int)c_02.var_long_b;
            e_0.B("B\u1ea1n \u0111\u00e3 \u0103n S\u00f4c\u00f4la, h\u1ed3i 30% HP v\u00e0 KI");
        } else {
            c_02.var_long_c = c_02.var_long_d;
            c_02.var_long_b = c_02.var_long_e;
            h.xF = (int)c_02.var_long_c;
            h.xG = (int)c_02.var_long_b;
            e_0.B("B\u1ea1n \u0111\u00e3 \u0103n \u0110\u00f9i g\u00e0");
        }
        r_0.a().fL();
    }

    private static void a(H h, int n2, boolean bl2, int n3) {
        c_0 c_02 = c_0.a_c_0_a();
        int n4 = cw[n2];
        if (n3 == 9) {
            n4 = a.a.x.int_e(h, n4);
        }
        int n5 = 0;
        while (n5 < am.V.size()) {
            bk_0 bk_02 = (bk_0)am.V.elementAt(n5);
            if (bk_02.qW == n2) {
                bk_02.s(c_02.var_int_p, c_02.var_int_q - 10);
                break;
            }
            ++n5;
        }
        if (n3 == 9) {
            h.bS += (long)n4;
            c_02.var_long_l = h.bS;
            c_02.var_java_lang_String_e = String.valueOf(h.bS);
        } else if (n3 == 10) {
            long l2 = (long)h.xv + (long)n4;
            c_02.var_int_U = h.xv = l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
            c_02.var_java_lang_String_f = String.valueOf(h.xv);
        } else {
            long l3 = (long)h.xw + (long)n4;
            h.xw = l3 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l3;
        }
        GemDailyLimit.onGroundRemoved(n2);
        r_0.a().fL();
        if (bl2) {
            e_0.B("B\u1ea1n v\u1eeba nh\u1eadn \u0111\u01b0\u1ee3c " + n4 + (n3 == 9 ? " v\u00e0ng" : (n3 == 10 ? " ng\u1ecdc" : " h\u1ed3ng ng\u1ecdc")));
        }
        BadgeSystem.onGroundCurrency(n3, n4);
        DailyQuest.onPickup(n3, n4);
    }

    private static boolean a(H h, int n2, int n3, int n4, int n5) {
        return h_0.a(h.e, n2, n3, n4, n5);
    }

    private static boolean a(w_0[] arg0, int arg1, int arg2, int arg3, int arg4) {
        DBFix.prepare(arg0);
        w_0 w_02 = h_0.a_a_w_0_a(arg1, arg2, arg3, arg4);
        if (arg1 == 590) {
            return h_0.yardratTryAdd(arg0, w_02, arg1, arg2);
        }
        int n2 = -1;
        int n3 = 0;
        while (n3 < arg0.length) {
            w_0 w_03 = arg0[n3];
            if (w_03 == null || w_03.av()) {
                if (n2 < 0) {
                    n2 = n3;
                }
            } else if (w_02.aw() && w_03.cG == arg1 && h_0.a(w_03, w_02)) {
                w_03.xh += arg2;
                return true;
            }
            ++n3;
        }
        if (n2 < 0) {
            return false;
        }
        arg0[n2] = w_02;
        return true;
    }

    private static w_0 a_a_w_0_a(int n2, int n3, int n4, int n5) {
        int n6;
        w_0 w_02;
        if (n2 >= 14 && n2 <= 20) {
            return WhiteCostumeFix.onPickup(DBFix.newClean(n2, n3), n2, n5);
        }
        w_0 w_03 = w_02 = n5 >= 0 && var_boolean_arr_j[n5] ? w_0.b(n2, n3, -1, 0) : O.a(n2);
        if (w_02 == null) {
            w_02 = w_0.b(n2, n3, -1, 0);
        }
        w_02.xh = n3;
        bK bK2 = bW.a((short)n2);
        int n7 = n6 = n4 < 1 ? 1 : n4;
        if (bK2 == null) {
            return WhiteCostumeFix.onPickup(w_02, n2, n5);
        }
        if (w_02.xk == 0 && !var_boolean_arr_j[n5]) {
            switch (bK2.aK) {
                case 0: {
                    w_02.v(47, 1 + n6);
                    break;
                }
                case 1: {
                    w_02.v(6, 20 + n6 * 10);
                    break;
                }
                case 2: {
                    w_02.v(0, 4 + n6 * 2);
                    break;
                }
                case 3: {
                    w_02.v(7, 10 + n6 * 10);
                    break;
                }
                case 4: {
                    w_02.v(14, 1 + n6 / 3);
                    break;
                }
                case 6: {
                    w_02.v(2, 1);
                }
            }
        }
        int n8 = n5 * 6;
        int n9 = n5 >= 0 ? x[n5] : 0;
        int n10 = 0;
        while (n10 < n9) {
            w_02.v(cy[n8 + n10], cz[n8 + n10]);
            ++n10;
        }
        return WhiteCostumeFix.onPickup(w_02, n2, n5);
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

    public static int a(byte by2, int n2) {
        byte by3 = by2 < 0 || by2 > 2 ? (byte)0 : by2;
        switch (n2) {
            case 0: {
                return by3;
            }
            case 1: {
                return 6 + by3;
            }
            case 2: {
                return 21 + by3;
            }
            case 3: {
                return 27 + by3;
            }
        }
        return 12;
    }

    public static int w(int n2) {
        wp = wp * 1103515245 + 12345;
        int n3 = wp >>> 16 & Short.MAX_VALUE;
        return n2 <= 1 ? 0 : n3 % n2;
    }

    private static int x(int n2) {
        bK bK2 = bW.a((short)n2);
        return bK2 == null ? -1 : (bK2.aK == 9 ? 9 : (bK2.aK == 10 ? 10 : (bK2.aK == 34 ? 34 : -1)));
    }

    private static int B() {
        int n2 = wo;
        do {
            int n3;
            if (++wo >= cv.length) {
                wo = 1000;
            }
            if (cv[n3] >= 0) continue;
            return n3;
        } while (wo != n2);
        System.out.println(">> OFFLINE ITEMMAP: map drop capacity reached");
        return -1;
    }

    private static void an(int n2) {
        h_0.cv[n2] = -1;
        h_0.cw[n2] = 0;
        h_0.cx[n2] = 0;
        h_0.ao(n2);
        h_0.k[n2] = 0L;
    }

    private static void l(int n2, int n3, int n4, int n5) {
        if (n2 < 0 || n2 >= cv.length || n3 < 0 || n3 >= 6 || n4 < 0) {
            return;
        }
        int n6 = n2 * 6 + n3;
        h_0.cy[n6] = n4;
        h_0.cz[n6] = n5;
        if (x[n2] <= n3) {
            h_0.x[n2] = (byte)(n3 + 1);
        }
    }

    private static void ao(int n2) {
        h_0.x[n2] = 0;
        h_0.var_boolean_arr_j[n2] = false;
        int n3 = n2 * 6;
        int n4 = 0;
        while (n4 < 6) {
            h_0.cy[n3 + n4] = -1;
            h_0.cz[n3 + n4] = 0;
            ++n4;
        }
    }

    private static void e(long l2) {
        if (l2 - bg < 1000L) {
            return;
        }
        bg = l2;
        int n2 = 1000;
        while (n2 < cv.length) {
            if (cv[n2] >= 0 && k[n2] != 0L && l2 >= k[n2]) {
                int n3 = 0;
                while (n3 < am.V.size()) {
                    bk_0 bk_02 = (bk_0)am.V.elementAt(n3);
                    if (bk_02.qW == n2) {
                        am.V.o(n3);
                        break;
                    }
                    ++n3;
                }
                GemDailyLimit.onGroundRemoved(n2);
            }
            ++n2;
        }
    }

    private static int b(m m2) {
        byte by2;
        if (m.var_a_A_arr_a != null && m2.cG >= 0 && m2.cG < m.var_a_A_arr_a.length && m.var_a_A_arr_a[m2.cG] != null && (by2 = m.var_a_A_arr_a[m2.cG].A) > 0) {
            return by2;
        }
        return 1;
    }

    private static long a(long l2) {
        long l3 = l2 / 100L * 5L;
        if (l3 < 1L) {
            return l2;
        }
        int n2 = l3 > 0x3FFFFFFFL ? Integer.MAX_VALUE : (int)(l3 * 2L + 1L);
        return l2 - l3 + (long)h_0.w(n2);
    }

    private static void b(m m2, c_0 c_02) {
        m2.cp = m2.cC;
        m2.cq = m2.cD;
        m2.cy = 5;
        m2.cz = 0;
        m2.cA = 0;
        m2.cB = 0;
        m2.cw = c_02.var_int_p >= m2.cp ? 1 : -1;
    }

    private static long long_a(int n2, int n3, int n4, int n5) {
        long l2 = (long)n2 - (long)n4;
        long l3 = (long)n3 - (long)n5;
        return l2 * l2 + l3 * l3;
    }

    private static int a(int n2) {
        return n2 < 0 ? -n2 : n2;
    }

    public static void skhAdd(int n2, int n3, int n4) {
        byte by2 = x[n2];
        h_0.l(n2, by2, n3, n4);
    }

    public static int a(m m2, int n2, int n3, int n4, int n5) {
        n3 = w_0.scaleGoldQty(m2, n2, n3);
        return h_0.tm$drop5(m2, n2, n3, n4, n5);
    }

    public static void d(m m2) {
        CollectionFragmentDrop.onMobDefeated(m2);
        SuperMobCycle.onMobDefeated(m2);
        DailyQuest.onMobDefeated(m2);
        h_0.tm$mobDead(m2);
        DR.onMobDefeated(m2);
        PlantDrop.onMobDefeated(m2);
        if (CDRDTMBridge.preventRespawn(m2)) {
            h_0.var_long_arr_i[m2.cF & 0xFF] = Long.MAX_VALUE;
        }
        CDRDTMBridge.onMobDefeated(m2);
    }

    public static void tmResetRespawn() {
        for (int i = 0; i < 256; ++i) {
            h_0.var_long_arr_i[i] = 0L;
        }
    }

    public static void fx() {
        PassiveTNSM.tick();
        HiruBridge.tickAndDT();
        CL.tick();
        CDRDTMBridge.tick();
        h_0.tm$tick();
        TempleGateX.syncFoodProgress();
    }

    private static boolean a(int n2, aK aK2, boolean bl2) {
        if (DH23.blockBossDamage(n2)) {
            return true;
        }
        return h_0.dh$attackChar0(n2, aK2, bl2);
    }

    public static boolean tmRespawnMarked(m m2) {
        return m2 != null && var_long_arr_i[m2.cF & 0xFF] != 0L;
    }

    public static int tm$dropBossOpt(int item, int qty, int x2, int y2, int opt, int val) {
        if (item < 0) {
            return -1;
        }
        int n2 = h_0.B();
        if (n2 < 0) {
            return -1;
        }
        if (qty < 1) {
            qty = 1;
        }
        h_0.cv[n2] = item;
        h_0.cw[n2] = qty;
        h_0.cx[n2] = 1;
        h_0.ao(n2);
        h_0.l(n2, 0, opt, val);
        h_0.k[n2] = 0L;
        am.V.b(new bk_0(-1, (short)n2, (short)item, x2, y2, (short)qty));
        return n2;
    }

    private static boolean yardratTryAdd(w_0[] bag, w_0 incoming, int itemId, int qty) {
        int n2;
        if (itemId != 590) {
            return false;
        }
        if (bag == null || incoming == null) {
            return false;
        }
        int n3 = incoming.L(31);
        if (n3 < (n2 = incoming.xh)) {
            n3 = n2;
        }
        if (n3 <= 0 && (n3 = qty) <= 0) {
            n3 = 1;
        }
        int n4 = -1;
        int n5 = 0;
        while (n5 < bag.length) {
            w_0 w_02 = bag[n5];
            if (w_02 == null || w_02.av()) {
                if (n4 < 0) {
                    n4 = n5;
                }
            } else if (w_02.cG == 590) {
                long l2;
                int n6 = w_02.L(31);
                if (n6 < (n2 = w_02.xh)) {
                    n6 = n2;
                }
                if (n6 <= 0) {
                    n6 = 1;
                }
                int n7 = (l2 = (long)n6 + (long)n3) > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
                w_02.fU();
                int n8 = 0;
                while (n8 < w_02.xk) {
                    if (w_02.cE[n8] == 31) {
                        w_02.cF[n8] = n7;
                        if (n8 == 0) {
                            w_02.xi = 31;
                            w_02.xj = n7;
                        }
                        w_02.xh = 1;
                        return true;
                    }
                    ++n8;
                }
                w_02.v(31, n7);
                w_02.xh = 1;
                return true;
            }
            ++n5;
        }
        if (n4 < 0) {
            return false;
        }
        if (incoming.L(31) <= 0) {
            incoming.v(31, n3);
        }
        incoming.xh = 1;
        bag[n4] = incoming;
        return true;
    }

    public static int tm$cdrdDropAt(int n2, int n3, int n4, int n5) {
        if (n2 < 0) {
            return -1;
        }
        if (!DT.allowCampGroundItem(n2)) {
            return -1;
        }
        int n6 = h_0.B();
        if (n6 < 0) {
            return -1;
        }
        if (n3 < 0) {
            n3 = 1;
        }
        h_0.cv[n6] = n2;
        h_0.cw[n6] = n3;
        h_0.cx[n6] = 1;
        h_0.ao(n6);
        h_0.k[n6] = ServerGameClock.nowMillis() + 50000L;
        am.V.b(new bk_0(-1, (short)n6, (short)n2, n4, n5, (short)n3));
        return n6;
    }

    public static int tm$cdrdCouponAt(int n2, int n3) {
        if (!DT.allowCampGroundItem(459)) {
            return -1;
        }
        int n4 = h_0.B();
        if (n4 < 0) {
            return -1;
        }
        h_0.cv[n4] = 459;
        h_0.cw[n4] = 1;
        h_0.cx[n4] = 1;
        h_0.var_boolean_arr_j[n4] = true;
        h_0.l(n4, 0, 112, 80);
        h_0.l(n4, 1, 93, 90);
        h_0.l(n4, 2, 20, h_0.w(10000));
        h_0.k[n4] = ServerGameClock.nowMillis() + 50000L;
        am.V.b(new bk_0(-1, (short)n4, (short)459, n2, n3, (short)1));
        return n4;
    }
}


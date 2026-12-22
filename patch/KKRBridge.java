/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.C;
import a.O;
import a.a.H;
import a.a.J;
import a.a.S;
import a.a.aa;
import a.a.b_0;
import a.a.e_0;
import a.a.h_0;
import a.a.r_0;
import a.a.w_0;
import a.a.x;
import a.ai_0;
import a.bv_0;
import a.c_0;
import a.d_0;
import a.k_0;
import a.m;
import a.q;
import a.u_0;
import a.x_0;
import patch.ClanHollywoodBean;
import patch.ClanHollywoodBot;
import patch.GroundAttract;

public final class KKRBridge {
    private KKRBridge() {
    }

    public static byte[] rmsRead(String string) {
        return x_0.byte_arr_a(string);
    }

    public static Object player() {
        if (r_0.a() == null) {
            return null;
        }
        return r_0.a().var_a_a_H_b;
    }

    public static long playerPower(Object object) {
        return ((H)object).bT;
    }

    public static String playerName(Object object) {
        return ((H)object).r;
    }

    public static long playerGold(Object object) {
        return ((H)object).bS;
    }

    public static void setPlayerGold(Object object, long l2) {
        ((H)object).bS = l2;
    }

    public static int playerGem(Object object) {
        return ((H)object).xv;
    }

    public static void setPlayerGem(Object object, int n2) {
        ((H)object).xv = n2;
    }

    public static boolean hasItem(Object object, int n2) {
        if (object != null) {
            H h = (H)object;
            if (h.e != null) {
                for (int i = 0; i < h.e.length; ++i) {
                    w_0 w_02 = h.e[i];
                    if (w_02 == null || w_02.av() || w_02.cG != n2 || w_02.xh <= 0) continue;
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean consumeItem(Object object, int n2) {
        if (object != null) {
            H h = (H)object;
            if (h.e != null) {
                for (int i = 0; i < h.e.length; ++i) {
                    w_0 w_02 = h.e[i];
                    if (w_02 == null || w_02.av() || w_02.cG != n2 || w_02.xh <= 0) continue;
                    --w_02.xh;
                    if (w_02.xh <= 0) {
                        w_02.clear();
                    }
                    KKRBridge.savePlayer();
                    return true;
                }
            }
        }
        return false;
    }

    public static void savePlayer() {
        r_0.a().fL();
    }

    public static void msg(String string) {
        e_0.B(string);
    }

    public static boolean teleport(int n2, int n3, int n4) {
        return aa.d(n2, n3, n4);
    }

    public static void prompt(String string, String string2) {
        J.tmPrompt(string, string2);
    }

    public static int random(int n2) {
        return h_0.w(n2);
    }

    public static int dropGround(m m2, int n2, int n3) {
        return h_0.a(m2, n2, n3);
    }

    public static c_0 playerChar() {
        return c_0.a_c_0_a();
    }

    public static int charId(c_0 c_02) {
        return c_02.var_int_y;
    }

    public static String charName(c_0 c_02) {
        return c_02.var_java_lang_String_h;
    }

    public static int charHead(c_0 c_02) {
        return c_02.aB;
    }

    public static int charBody(c_0 c_02) {
        return c_02.aC;
    }

    public static int charLeg(c_0 c_02) {
        return c_02.aD;
    }

    public static long charPower(c_0 c_02) {
        return c_02.var_long_d;
    }

    public static long charHp(c_0 c_02) {
        return c_02.var_long_c;
    }

    public static int charX(c_0 c_02) {
        return c_02.var_int_p;
    }

    public static int charY(c_0 c_02) {
        return c_02.var_int_q;
    }

    public static int charBossId(c_0 c_02) {
        return c_02.var_int_z;
    }

    public static void damageChar(c_0 c_02, long l2) {
        c_02.a(l2, 0L, false, false);
    }

    public static void clearClan(c_0 c_02) {
        c_02.var_a_k_0_a = null;
        c_02.var_int_N = -1;
        c_02.var_byte_c = (byte)2;
    }

    public static void setClan(c_0 c_02, k_0 k_02, int n2) {
        c_02.var_a_k_0_a = k_02;
        c_02.var_int_N = 1;
        c_02.var_byte_c = 0;
        c_02.aE = n2;
    }

    public static void setClanList(O o) {
        ClanHollywoodBot.decorateRoster(o);
        ClanHollywoodBean.decorateRoster(o);
        if (ai_0.var_a_aa_0_a != null) {
            ai_0.var_a_aa_0_a.A = o;
        }
    }

    public static C makeMember(int n2, int n3, int n4, int n5, String string, byte by2, long l2, int n6) {
        C c2 = new C();
        c2.ev = n2;
        c2.var_short_w = (short)n3;
        c2.var_short_x = (short)-1;
        c2.var_short_y = (short)n4;
        c2.z = (short)n5;
        c2.var_java_lang_String_w = string;
        c2.B = by2;
        c2.var_java_lang_String_x = u_0.c(l2);
        c2.ew = 0;
        c2.ex = 0;
        c2.ey = 0;
        c2.ez = 0;
        c2.var_java_lang_String_y = q.a(n6);
        return c2;
    }

    public static long mobHp(m m2) {
        return m2.var_long_B;
    }

    public static void setMobHp(m m2, long l2) {
        m2.var_long_B = l2;
        m2.var_long_C = l2;
    }

    public static void setMobSpecial(m m2, byte by2) {
        m2.var_byte_v = by2;
    }

    public static int dropGroundAt(m m2, int n2, int n3, int n4, int n5) {
        return w_0.drop5WithGold(m2, n2, n3, n4, n5);
    }

    public static void rmsWrite(String string, byte[] byArray) {
        x_0.a(string, byArray);
    }

    public static void campEnterRuntime() {
        b_0.fj();
    }

    public static void campResetRuntime() {
        b_0.fi();
    }

    public static boolean campAllDead() {
        return b_0.aa();
    }

    public static int campHomeMap() {
        r_0 r_02 = r_0.a();
        if (r_02 == null) {
            return 21;
        }
        H h = r_02.var_a_a_H_b;
        if (h == null) {
            return 21;
        }
        return h.aX + 21;
    }

    public static void campShipHome() {
        S.i(KKRBridge.campHomeMap(), 200, 5);
    }

    public static void campAutoAttract(int n2) {
        block2: {
            if (n2 < 0) break block2;
            r_0 r_02 = r_0.a();
            if (r_02 != null) {
                H h = r_02.var_a_a_H_b;
                if (h != null && x.boolean_h(h, 219)) {
                    h_0.d(n2, true);
                }
            }
        }
    }

    public static int countItem(int n2) {
        w_0[] w_0Array = r_0.a();
        if (w_0Array != null && (w_0Array = w_0Array.var_a_a_H_b) != null) {
            w_0Array = w_0Array.e;
            if (w_0Array.e != null) {
                w_0[] w_0Array2 = w_0Array;
                int n3 = 0;
                for (int i = 0; i < w_0Array2.length; ++i) {
                    w_0 w_02 = w_0Array2[i];
                    if (w_02 == null || w_02.av() || w_02.cG != n2 || w_02.xh <= 0) continue;
                    n3 += w_02.xh;
                }
                return n3;
            }
        }
        return 0;
    }

    public static void setCharPos(c_0 c_02, int n2, int n3) {
        c_02.var_int_p = n2;
        c_02.var_int_q = n3;
    }

    public static void capsuleTravel(int n2, int n3, int n4) {
        S.i(n2, n3, n4);
    }

    public static void npcMenuText(String string, bv_0 bv_02) {
        d_0.a_d_0_a(string, 100000, bv_02);
    }

    public static void cdrdFullRestore() {
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null) {
            return;
        }
        c_0 c_03 = c_02;
        c_03.var_long_c = c_03.var_long_d;
        c_03.var_long_b = c_03.var_long_e;
    }

    public static int cdrdDropCoupon(m m2) {
        return GroundAttract.cdrd(h_0.a(m2, 459, 1, new int[]{112, 93, 20}, new int[]{80, 90, KKRBridge.random(10000)}));
    }

    public static int cdrdDropAt(int n2, int n3, int n4, int n5) {
        return GroundAttract.cdrd(h_0.tm$cdrdDropAt(n2, n3, n4, n5));
    }

    public static int cdrdDropCouponAt(int n2, int n3) {
        return GroundAttract.cdrd(h_0.tm$cdrdCouponAt(n2, n3));
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.e_0;
import a.a.h_0;
import a.am;
import a.c_0;
import patch.CollectionOptionRuntime;

public final class SuperLeagueAccess {
    private SuperLeagueAccess() {
    }

    public static long hp(c_0 c_02) {
        return c_02.var_long_c;
    }

    public static long maxHp(c_0 c_02) {
        return c_02.var_long_d;
    }

    public static int x(c_0 c_02) {
        return c_02.var_int_p;
    }

    public static int ypos(c_0 c_02) {
        return c_02.var_int_q;
    }

    public static int id(c_0 c_02) {
        return c_02.var_int_y;
    }

    public static int z(c_0 c_02) {
        return c_02.var_int_z;
    }

    public static boolean alive(c_0 c_02) {
        return c_02.var_long_c > 0L && c_02.var_int_w != 5;
    }

    public static long attack(c_0 c_02) {
        return c_02.var_long_f;
    }

    public static int head(c_0 c_02) {
        return c_02.aB;
    }

    public static int body(c_0 c_02) {
        return c_02.aD;
    }

    public static int leg(c_0 c_02) {
        return c_02.aC;
    }

    public static void setHp(c_0 c_02, long l2) {
        c_02.var_long_c = l2;
    }

    public static void setMaxHp(c_0 c_02, long l2) {
        c_02.var_long_d = l2;
    }

    public static void setT(c_0 c_02, long l2) {
        c_02.var_long_t = l2;
    }

    public static void setX(c_0 c_02, int n2) {
        c_02.var_int_p = n2;
    }

    public static void setY(c_0 c_02, int n2) {
        c_02.var_int_q = n2;
    }

    public static void setAs(c_0 c_02, int n2) {
        c_02.as = n2;
    }

    public static void setId(c_0 c_02, int n2) {
        c_02.var_int_y = n2;
    }

    public static void setZ(c_0 c_02, int n2) {
        c_02.var_int_z = n2;
    }

    public static void setCIndex(c_0 c_02, int n2) {
        c_02.var_int_C = n2;
    }

    public static void setAlive(c_0 c_02, boolean bl2) {
        c_02.var_boolean_k = bl2;
    }

    public static void setName(c_0 c_02, String string) {
        c_02.var_java_lang_String_h = string;
    }

    public static void setHead(c_0 c_02, int n2) {
        c_02.aB = n2;
    }

    public static void setHeadA(c_0 c_02, int n2) {
        c_02.aA = n2;
    }

    public static void setBody(c_0 c_02, int n2) {
        c_02.aD = n2;
    }

    public static void setLeg(c_0 c_02, int n2) {
        c_02.aC = n2;
    }

    public static void setAE(c_0 c_02, int n2) {
        c_02.aE = n2;
    }

    public static void setW(c_0 c_02, int n2) {
        c_02.var_int_w = n2;
    }

    public static void setH(c_0 c_02, int n2) {
        c_02.var_int_H = n2;
    }

    public static void setJ(c_0 c_02, int n2) {
        c_02.var_int_J = n2;
    }

    public static void setF(c_0 c_02, boolean bl2) {
        c_02.var_boolean_f = bl2;
    }

    public static void setD(c_0 c_02, int n2) {
        c_02.var_int_D = n2;
    }

    public static void setDir(c_0 c_02, int n2) {
        c_02.var_int_x = n2;
    }

    public static void setI(c_0 c_02, boolean bl2) {
        c_02.var_boolean_I = bl2;
    }

    public static void setV(c_0 c_02, boolean bl2) {
        c_02.var_boolean_v = bl2;
    }

    public static void setAd(c_0 c_02, int n2) {
        CollectionOptionRuntime.setBlindDuration(c_02, n2);
    }

    public static void setO(c_0 c_02, long l2) {
        CollectionOptionRuntime.setBlindStart(c_02, l2);
    }

    public static void setAc(c_0 c_02, int n2) {
        c_02.var_int_ac = n2;
    }

    public static void setAi(c_0 c_02, boolean bl2) {
        c_02.var_boolean_ai = bl2;
    }

    public static c_0 player() {
        return c_0.a_c_0_a();
    }

    public static void message(String string) {
        e_0.B(string);
    }

    public static int random(int n2) {
        return h_0.w(n2);
    }

    public static void setScreenLock(boolean bl2) {
        am.a_am_a().dD = bl2;
    }

    public static void damage(c_0 c_02, long l2) {
        c_02.a(l2, 0L, false, false);
    }

    public static boolean controlV(c_0 c_02) {
        return c_02.var_boolean_v;
    }

    public static int controlAd(c_0 c_02) {
        return c_02.var_int_ad;
    }

    public static long controlO(c_0 c_02) {
        return c_02.var_long_o;
    }

    public static String name(c_0 c_02) {
        if (c_02 == null) {
            return null;
        }
        return c_02.var_java_lang_String_h;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.ai_0;
import a.bd_0;
import a.bl_0;
import a.bw_0;
import a.d_0;
import a.q_0;
import patch.GodWheel;

public class aG {
    public bl_0 M;
    public bl_0 N;
    public bl_0 O;
    public static int nV;
    public static int nW;
    public static int nX;
    public static int nY;

    static {
        nW = 68;
        nX = 26;
        nY = -1;
    }

    public void al() {
        ai_0.cw();
        ai_0.cx();
        ai_0.var_a_aG_a = this;
        ai_0.var_a_ai_0_b.setFullScreenMode(true);
    }

    public void j(int n2) {
    }

    public void void_d() {
    }

    public void ak() {
        if (ai_0.var_boolean_arr_d[5] || aG.a(ai_0.var_a_aG_a.N)) {
            ai_0.var_boolean_arr_d[5] = false;
            nY = -1;
            ai_0.co = false;
            if (this.N != null) {
                this.N.eY();
            }
        }
        if (ai_0.var_boolean_arr_d[12] || aG.a(ai_0.var_a_aG_a.M)) {
            ai_0.var_boolean_arr_d[12] = false;
            nY = -1;
            ai_0.co = false;
            if (bw_0.a().fO) {
                if (bw_0.a().Z != null) {
                    bw_0.a().Z.eY();
                }
            } else if (this.M != null) {
                this.M.eY();
            }
        }
        if (ai_0.var_boolean_arr_d[13] || aG.a(ai_0.var_a_aG_a.O)) {
            ai_0.var_boolean_arr_d[13] = false;
            nY = -1;
            ai_0.co = false;
            if (bw_0.a().fO) {
                if (bw_0.a().aa != null) {
                    bw_0.a().aa.eY();
                    return;
                }
            } else if (this.O != null) {
                this.O.eY();
            }
        }
    }

    public static boolean a(bl_0 bl_02) {
        if (bl_02 == null) {
            return false;
        }
        if (bl_02.tH >= 0 && bl_02.tI != 0) {
            return bl_02.Z();
        }
        if (ai_0.var_a_ak_0_a != null) {
            if (ai_0.var_a_ak_0_a.s != null && ai_0.a(ai_0.jZ - nW >> 1, ai_0.ka - nX - 5, nW, nX + 10)) {
                nY = 1;
                if (bl_02 == ai_0.var_a_ak_0_a.s && ai_0.cn && ai_0.co) {
                    return true;
                }
            }
            if (ai_0.var_a_ak_0_a.r != null && ai_0.a(0, ai_0.ka - nX - 5, nW, nX + 10)) {
                nY = 0;
                if (bl_02 == ai_0.var_a_ak_0_a.r && ai_0.cn && ai_0.co) {
                    return true;
                }
            }
            if (ai_0.var_a_ak_0_a.t != null && ai_0.a(ai_0.jZ - nW, ai_0.ka - nX - 5, nW, nX + 10)) {
                nY = 2;
                if ((bl_02 == ai_0.var_a_ak_0_a.t || bl_02 == bw_0.a().aa) && ai_0.cn && ai_0.co) {
                    return true;
                }
            }
        } else {
            if (bl_02 == ai_0.var_a_aG_a.M && ai_0.a(0, ai_0.ka - nX - 5, nW, nX + 10)) {
                nY = 0;
                if (ai_0.cn && ai_0.co) {
                    return true;
                }
            }
            if (bl_02 == ai_0.var_a_aG_a.O && ai_0.a(ai_0.jZ - nW, ai_0.ka - nX - 5, nW, nX + 10)) {
                nY = 2;
                if (ai_0.cn && ai_0.co) {
                    return true;
                }
            }
            if ((bl_02 == ai_0.var_a_aG_a.N || d_0.var_a_d_0_b != null) && ai_0.a(ai_0.jZ - nW >> 1, ai_0.ka - nX - 5, nW, nX + 10)) {
                nY = 1;
                if (ai_0.cn && ai_0.co) {
                    return true;
                }
            }
        }
        return false;
    }

    public void a(q_0 q_02) {
        if (GodWheel.isActive()) {
            return;
        }
        q_02.e(-q_02.i(), -q_02.j());
        q_02.f(0, 0, ai_0.jZ, ai_0.ka + 1);
        if (!bw_0.a().fO && ai_0.var_a_ak_0_a == null && !ai_0.var_a_aD_a.ew) {
            bd_0.a(q_02, this.M, this.N, this.O);
        }
    }
}


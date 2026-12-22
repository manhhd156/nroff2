/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.aA;
import a.aE;
import a.aG;
import a.aY;
import a.af;
import a.ai_0;
import a.am;
import a.at_0;
import a.bP;
import a.bj;
import a.bl_0;
import a.bw_0;
import a.q_0;
import a.u_0;

public final class U
extends aG
implements aE {
    private static U var_a_U_a;
    public bj[] var_a_bj_arr_a;
    private int gl;
    private int gm;
    private int gn;
    private int go;
    private String[] k;
    private String G;
    private bw_0 var_a_bw_0_a;
    private int gp;
    private int gq;

    public static U a() {
        if (var_a_U_a == null) {
            var_a_U_a = new U();
        }
        return var_a_U_a;
    }

    public final void al() {
        if (af.jK == 5 && this.var_a_bj_arr_a.length == 1 || af.jK == 3 && this.var_a_bj_arr_a.length == 1) {
            this.var_a_bw_0_a = new bw_0();
            this.var_a_bw_0_a.hA = this.G;
            this.var_a_bw_0_a.p.hv = this.var_a_bj_arr_a[0].hr;
            this.var_a_bw_0_a.hz = "";
            this.var_a_bw_0_a.fO = true;
            this.var_a_bw_0_a.p.ag(0);
            if (ai_0.cj) {
                return;
            }
        } else {
            this.gp = 0;
            super.al();
        }
    }

    public final void a(int n2, String string) {
        this.gq = n2;
        U u = this;
        this.G = string;
        this.gn = ai_0.jZ - 20;
        if (this.gn > 320) {
            this.gn = 320;
        }
        u_0.c("title= " + string);
        this.k = bP.f.a(string, this.gn - 20);
        this.gl = (ai_0.jZ - this.gn) / 2;
        this.var_a_bj_arr_a = new bj[this.gq];
        this.go = this.var_a_bj_arr_a.length * 35 + (this.k.length - 1) * 20 + 40;
        this.gm = ai_0.ka - this.go - 40 - (this.k.length - 1) * 20;
        int n3 = 0;
        while (n3 < u.var_a_bj_arr_a.length) {
            u.var_a_bj_arr_a[n3] = new bj();
            u.var_a_bj_arr_a[n3].hv = "";
            u.var_a_bj_arr_a[n3].qx = u.gl + 10;
            u.var_a_bj_arr_a[n3].qy = u.gm + 35 + (u.k.length - 1) * 20 + n3 * 35;
            u.var_a_bj_arr_a[n3].qz = u.gn - 20;
            u.var_a_bj_arr_a[n3].qA = aG.nV + 2;
            u.var_a_bj_arr_a[0].fw = !ai_0.cj;
            if (!ai_0.cj) {
                u.O = u.var_a_bj_arr_a[0].Y;
            }
            ++n3;
        }
        u.M = new bl_0(aA.cj, u, 1, null);
        u.N = new bl_0(aA.cs, u, 2, null);
        if (ai_0.cj) {
            u.N.tH = ai_0.jZ / 2 + 18;
            u.M.tH = ai_0.jZ / 2 - 85;
            u.N.tI = u.M.tI = u.gm + u.go + 5;
        }
        this.al();
    }

    public final void a(q_0 q_02) {
        am.a_am_a().a(q_02);
        at_0.a(q_02, this.gl, this.gm, this.gn, this.go, -1, true);
        int n2 = 0;
        while (n2 < this.k.length) {
            bP.g.a(q_02, this.k[n2], ai_0.jZ / 2, this.gm + 15 + n2 * 20, 2);
            ++n2;
        }
        n2 = 0;
        while (n2 < this.var_a_bj_arr_a.length) {
            this.var_a_bj_arr_a[n2].aE(q_02);
            ++n2;
        }
        super.a(q_02);
    }

    public final void void_d() {
        am.a_am_a().void_d();
        int n2 = 0;
        while (n2 < this.var_a_bj_arr_a.length) {
            this.var_a_bj_arr_a[n2].eI();
            ++n2;
        }
    }

    public final void j(int n2) {
        int n3 = 0;
        while (n3 < this.var_a_bj_arr_a.length) {
            if (this.var_a_bj_arr_a[n3].fw) {
                this.var_a_bj_arr_a[n3].i(n2);
                break;
            }
            ++n3;
        }
        super.j(n2);
    }

    public final void ak() {
        if (ai_0.var_boolean_arr_d[2]) {
            --this.gp;
            if (this.gp < 0) {
                this.gp = this.var_a_bj_arr_a.length - 1;
            }
        } else if (ai_0.var_boolean_arr_d[8]) {
            ++this.gp;
            if (this.gp > this.var_a_bj_arr_a.length - 1) {
                this.gp = 0;
            }
        }
        if (ai_0.var_boolean_arr_d[2] || ai_0.var_boolean_arr_d[8]) {
            ai_0.cw();
            int n2 = 0;
            while (n2 < this.var_a_bj_arr_a.length) {
                if (this.gp == n2) {
                    this.var_a_bj_arr_a[n2].fw = true;
                    if (!ai_0.cj) {
                        this.O = this.var_a_bj_arr_a[n2].Y;
                    }
                } else {
                    this.var_a_bj_arr_a[n2].fw = false;
                }
                if (ai_0.co && ai_0.a(this.var_a_bj_arr_a[n2].qx, this.var_a_bj_arr_a[n2].qy, this.var_a_bj_arr_a[n2].qz, this.var_a_bj_arr_a[n2].qA)) {
                    this.gp = n2;
                    break;
                }
                ++n2;
            }
        }
        super.ak();
        ai_0.cw();
    }

    public final void a(int n2, Object object) {
        if (n2 == 1) {
            am.var_a_am_a.al();
            var_a_U_a = null;
        }
        if (n2 == 2) {
            if (af.jK == 5 && this.var_a_bj_arr_a.length == 1 || af.jK == 3 && this.var_a_bj_arr_a.length == 1) {
                if (this.var_a_bw_0_a.p.d() != null && !this.var_a_bw_0_a.p.d().equals("")) {
                    this.var_a_bj_arr_a[0].t(this.var_a_bw_0_a.p.d());
                    aY.a().a(this.var_a_bj_arr_a);
                    am.var_a_am_a.al();
                    return;
                }
                ai_0.f(aA.gR);
                return;
            }
            int n3 = 0;
            while (n3 < this.var_a_bj_arr_a.length) {
                if (this.var_a_bj_arr_a[n3].d() == null || this.var_a_bj_arr_a[n3].d().equals("")) {
                    ai_0.f(aA.gR);
                    return;
                }
                ++n3;
            }
            aY.a().a(this.var_a_bj_arr_a);
            am.var_a_am_a.al();
        }
    }
}


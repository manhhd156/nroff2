/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.O;
import a.aV;
import a.aZ;
import a.ai_0;
import a.am;
import a.aq_0;
import a.bd;
import a.bo_0;
import a.c_0;
import a.n;
import a.q_0;
import a.u_0;
import a.z_0;

public final class aO {
    private c_0 r;
    private bd b;
    private O af = new O("vDARTS");
    private int oL;
    private int oM;
    private int oN;
    private int oO;
    private int oP;
    private int oQ;
    private int oR;
    private int oS = 0;
    private int oT = 0;
    private boolean eM = false;
    private boolean eN = true;
    public bo_0 c;

    public aO(c_0 c_02, int n2, bo_0 bo_02, int n3, int n4) {
        this.c = bo_02;
        this.r = c_02;
        this.b = am.var_a_bd_arr_a[n2];
        this.oO = this.b.qh;
        this.oP = n3;
        this.oQ = n4;
        aV aV2 = c_02.var_a_m_a == null ? c_02.var_a_c_0_a : c_02.var_a_m_a;
        this.oL = n2 = u_0.a(aV2.int_a() - n3, aV2.int_b() - n4);
        this.oM = this.oO * u_0.e(n2) >> 10;
        this.oN = this.oO * u_0.d(n2) >> 10;
    }

    public final void ds() {
        if (this.eN) {
            if (this.r.var_a_m_a == null && this.r.var_a_c_0_a == null) {
                this.dt();
            } else {
                aV aV2 = this.r.var_a_m_a == null ? this.r.var_a_c_0_a : this.r.var_a_m_a;
                int n2 = 0;
                while (n2 < this.b.ac) {
                    if (this.b.m.length > 0) {
                        this.af.b(new z_0(this.oP, this.oQ));
                    }
                    int n3 = this.r.int_a() > aV2.int_a() ? 10 : -10;
                    this.oS = aV2.int_a() + n3 - this.oP;
                    this.oT = aV2.int_b() - aV2.int_c() / 2 - this.oQ;
                    ++this.oR;
                    if (u_0.j(this.oS) < 20 && u_0.j(this.oT) < 20) {
                        if (this.r.var_a_c_0_a != null && this.r.var_a_c_0_a.var_boolean_q) {
                            this.r.var_a_c_0_a.a(this.r.var_a_c_0_a.var_long_k, 0L, this.r.var_a_c_0_a.var_boolean_m, this.r.var_a_c_0_a.var_boolean_l);
                        }
                        this.dt();
                        return;
                    }
                    n3 = u_0.a(this.oS, this.oT);
                    if (Math.abs(n3 - this.oL) < 90 || this.oS * this.oS + this.oT * this.oT > 4096) {
                        this.oL = Math.abs(n3 - this.oL) < 15 ? n3 : ((n3 - this.oL < 0 || n3 - this.oL >= 180) && n3 - this.oL >= -180 ? u_0.f(this.oL - 15) : u_0.f(this.oL + 15));
                    }
                    if (this.oO < 8192) {
                        this.oO += 1024;
                    }
                    this.oM = this.oO * u_0.e(this.oL) >> 10;
                    this.oN = this.oO * u_0.d(this.oL) >> 10;
                    this.oS += this.oM;
                    n3 = this.oS >> 10;
                    this.oP += n3;
                    this.oS &= 0x3FF;
                    this.oT += this.oN;
                    n3 = this.oT >> 10;
                    this.oQ += n3;
                    this.oT &= 0x3FF;
                    ++n2;
                }
                n2 = 0;
                while (n2 < this.af.size()) {
                    z_0 z_02 = (z_0)this.af.elementAt(n2);
                    ++z_02.en;
                    if (z_02.en >= this.b.m.length) {
                        this.af.o(n2);
                    }
                    ++n2;
                }
            }
        }
    }

    private void dt() {
        u_0.c("END ME!");
        if (!this.r.var_boolean_P && this.oP >= am.kZ && this.oP <= am.kZ + ai_0.jZ) {
            aZ.a();
        }
        this.r.S();
        if (this.r.var_boolean_P) {
            this.r.var_boolean_P = false;
            if (this.r.var_boolean_I && this.r.var_boolean_q && this.r.var_int_w != 14 && this.r.var_int_w != 5) {
                this.r.var_boolean_I = false;
            }
            if (this.r.var_int_D == 2) {
                int n2 = this.r.var_boolean_q ? c_0.a_c_0_a().var_a_aK_a.Q : this.r.var_int_X;
                if (n2 < 77 || n2 > 83) {
                    am.a_am_a().n(this.oP, this.oQ);
                }
            } else {
                am.a_am_a().n(this.oP, this.oQ);
            }
        }
        this.r.var_a_aO_a = null;
        this.r.var_boolean_O = false;
        this.r.var_a_bo_0_a = null;
        this.r.var_a_bo_0_b = null;
        this.r.R();
    }

    public final void ay(q_0 q_02) {
        if (this.eN) {
            z_0 z_02;
            int n2 = n.c(360 - this.oL);
            byte by2 = n.g[n2];
            n2 = n.A[n2];
            int n3 = this.af.size() / 2;
            while (n3 < this.af.size()) {
                z_0 z_03 = (z_0)this.af.elementAt(n3);
                aq_0.b(q_02, this.b.n[z_03.en], z_03.eo, z_03.ep, 0, 3);
                ++n3;
            }
            n3 = ai_0.jW % this.b.c.length;
            aq_0.b(q_02, this.b.c[n3][by2], this.oP, this.oQ, n2, 3);
            int n4 = 0;
            while (n4 < this.af.size()) {
                z_02 = (z_0)this.af.elementAt(n4);
                aq_0.b(q_02, this.b.m[z_02.en], z_02.eo, z_02.ep, 0, 3);
                ++n4;
            }
            aq_0.b(q_02, this.b.b[n3][by2], this.oP, this.oQ, n2, 3);
            n4 = 0;
            while (n4 < this.af.size()) {
                z_02 = (z_0)this.af.elementAt(n4);
                if (u_0.j(n.b.nextInt(100)) < this.b.ab) {
                    aq_0.b(q_02, ai_0.jW % 2 == 0 ? this.b.o[z_02.en] : this.b.p[z_02.en], z_02.eo, z_02.ep, 0, 3);
                }
                ++n4;
            }
            q_02.p(0xFF0000);
        }
    }
}


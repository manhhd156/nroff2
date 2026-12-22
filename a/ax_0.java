/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.ai_0;
import a.am;
import a.aq_0;
import a.bj_0;
import a.bv;
import a.c_0;
import a.m;
import a.q_0;
import patch.BlackRoseBoss;
import patch.RoseZAssistFx;

/*
 * Renamed from a.ax
 */
public final class ax_0
extends bj_0 {
    private bv f;
    private int nt;
    private int nu;
    private int nv;
    private c_0 q;
    private m g;
    private short L = 0;
    private long at = 0L;
    private int nw;

    public static void h(int n2, int n3, int n4, int n5) {
        ax_0 ax_02 = new ax_0();
        new ax_0().f = am.var_a_bv_arr_a[n2 - 1];
        ax_02.nu = n3;
        ax_02.nv = n4;
        ax_02.L = (short)n5;
        bj_0.as.b(ax_02);
    }

    public static void b(int n2, int n3, int n4, int n5, int n6) {
        ax_0 ax_02 = new ax_0();
        new ax_0().f = am.var_a_bv_arr_a[n2 - 1];
        ax_02.nu = n3;
        ax_02.nv = n4;
        ax_02.L = 1;
        ax_02.nw = n6;
        bj_0.as.b(ax_02);
    }

    public static void a(int n2, m m2, int n3) {
        ax_0 ax_02 = new ax_0();
        new ax_0().f = am.var_a_bv_arr_a[n2 - 1];
        ax_02.g = m2;
        ax_02.L = 1;
        bj_0.as.b(ax_02);
    }

    public static void a(int n2, c_0 c_02, int n3) {
        ax_0 ax_02 = new ax_0();
        new ax_0().f = am.var_a_bv_arr_a[n2 - 1];
        ax_02.q = c_02;
        ax_02.L = (short)n3;
        bj_0.as.b(ax_02);
    }

    public final void k(q_0 q_02) {
        if (RoseZAssistFx.isSuppressing() && (this.f == am.var_a_bv_arr_a[69] || this.f == am.var_a_bv_arr_a[153] || this.f == am.var_a_bv_arr_a[113])) {
            return;
        }
        if (BlackRoseBoss.hideNativeSpiritBombParticle() && this.f == am.var_a_bv_arr_a[152]) {
            return;
        }
        if (q_0.fT == 1) {
            ++am.ly;
        }
        if (am.ly < 11) {
            int n2;
            int n3;
            if (this.q != null) {
                this.nu = this.q.var_int_p;
                this.nv = this.q.var_int_q + ai_0.ko;
            }
            if (this.g != null) {
                this.nu = this.g.cp;
                this.nv = this.g.cq + ai_0.ko;
            }
            if (ai_0.a(n3 = this.nu + this.f.a[this.nt].gi, n2 = this.nv + this.f.a[this.nt].gj)) {
                aq_0.b(q_02, this.f.a[this.nt].gk, n3, n2, this.nw, 3);
            }
        }
    }

    public final void d() {
        ++this.nt;
        if (this.nt >= this.f.a.length) {
            this.L = (short)(this.L - 1);
            if (this.L <= 0) {
                bj_0.as.a(this);
            } else {
                this.nt = 0;
            }
        }
        if (ai_0.jW % 11 == 0 && this.q != null && this.q != c_0.a_c_0_a() && !am.U.contains(this.q)) {
            bj_0.as.a(this);
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.am;
import a.aq_0;
import a.bj_0;
import a.bv;
import a.q_0;

/*
 * Renamed from a.aB
 */
public final class ab_0
extends bj_0 {
    private bv g;
    private int nB;
    private int nC;
    private int nD;
    private short O = 0;
    private long aw = 0L;

    public static void i(int n2, int n3, int n4, int n5) {
        ab_0 ab_02 = new ab_0();
        new ab_0().g = am.var_a_bv_arr_a[n2 - 1];
        ab_02.nC = n3;
        ab_02.nD = n4;
        ab_02.O = (short)2;
        bj_0.ar.b(ab_02);
    }

    public final void k(q_0 q_02) {
        if (q_0.fT == 1) {
            ++am.ly;
        }
        if (am.ly < 8) {
            int n2 = this.nC + this.g.a[this.nB].gi;
            int n3 = this.nD + this.g.a[this.nB].gj;
            aq_0.b(q_02, this.g.a[this.nB].gk, n2, n3, 0, 3);
        }
    }

    public final void d() {
        ++this.nB;
        if (this.nB >= this.g.a.length) {
            this.O = (short)(this.O - 1);
            if (this.O <= 0) {
                bj_0.ar.a(this);
                return;
            }
            this.nB = 0;
        }
    }
}


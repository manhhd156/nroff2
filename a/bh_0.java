/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.O;
import a.aA;
import a.aE;
import a.ai_0;
import a.bP;
import a.q;
import a.q_0;
import patch.ServerGameClock;

/*
 * Renamed from a.bh
 */
public final class bh_0
implements aE {
    public int qj;
    public int qk;
    public int ql;
    public String hq;
    public long aJ;
    public String[] an;
    public byte aD;
    public byte aE;
    private int qm;
    public int qn;
    public int qo;
    public String[] ao;
    public static O am = new O("v Message");

    public static void a(bh_0 bh_02, int n2, boolean bl2) {
        int n3 = 0;
        while (n3 < am.size()) {
            bh_0 bh_03 = (bh_0)am.elementAt(n3);
            if (bh_03.qj == bh_02.qj) {
                am.a(bh_03);
                if (!bl2) {
                    am.a(bh_02, n3);
                    return;
                }
                am.a(bh_02, 0);
                return;
            }
            if (bh_03.qo != 0 && bh_03.qn == bh_03.qo) {
                am.a(bh_03);
            }
            ++n3;
        }
        if (n2 == -1) {
            am.b(bh_02);
        } else {
            am.a(bh_02, 0);
        }
        if (am.size() > 20) {
            am.o(am.size() - 1);
        }
    }

    public final void h(q_0 q_02, int n2, int n3) {
        bP bP2 = bP.f;
        if (this.aE == 0) {
            bP2 = bP.a;
        } else if (this.aE == 1) {
            bP2 = bP.h;
        } else if (this.aE == 2) {
            bP2 = bP.g;
        }
        if (this.qk == 0) {
            bP2.a(q_02, this.hq, n2 + 3, n3 + 1, 0);
            if (this.aD == 0) {
                bP.o.a(q_02, String.valueOf(this.an[0]) + (this.an.length > 1 ? "..." : ""), n2 + 3, n3 + 11, 0);
            } else {
                bP.p.a(q_02, String.valueOf(this.an[0]) + (this.an.length > 1 ? "..." : ""), n2 + 3, n3 + 11, 0);
            }
            bP.o.a(q_02, String.valueOf(q.c(this.qm)) + " " + aA.et, n2 + ai_0.var_a_aa_0_a.ii - 3, n3 + 1, 1);
        }
        if (this.qk == 1) {
            bP2.a(q_02, String.valueOf(this.hq) + " (" + this.qn + "/" + this.qo + ")", n2 + 3, n3 + 1, 0);
            bP.var_a_bP_q.a(q_02, String.valueOf(aA.dQ) + " " + q.c(this.qm) + " " + aA.et, n2 + 3, n3 + 11, 0);
        }
        if (this.qk == 2) {
            bP2.a(q_02, this.hq, n2 + 3, n3 + 1, 0);
            bP.var_a_bP_q.a(q_02, aA.ek, n2 + 3, n3 + 11, 0);
        }
    }

    public final void a(int n2, Object object) {
    }

    public final void eC() {
        if (this.aJ != 0L) {
            this.qm = (int)(ServerGameClock.nowMillis() / 1000L - this.aJ);
        }
    }
}


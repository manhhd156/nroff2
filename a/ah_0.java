/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.aA;
import a.af;
import a.ai_0;
import a.ak_0;
import a.au_0;
import a.bP;
import a.bd_0;
import a.bl_0;
import a.q_0;

/*
 * Renamed from a.aH
 */
public final class ah_0
extends ak_0 {
    private String[] af;
    public boolean eE;
    private int nZ;
    private int oa = 35;
    private long ax = -1L;

    public ah_0() {
        if (ai_0.jZ <= 176) {
            this.oa = 10;
        }
        if (ai_0.jZ > 320) {
            this.oa = 80;
        }
    }

    public final void cfr_renamed_0() {
        this.a(aA.bO, null, null, null);
        ai_0.var_a_ak_0_a = this;
        this.ax = a.af.a() + 5000L;
    }

    public final void dp() {
        ai_0.var_a_ak_0_a = this;
        this.ax = -1L;
    }

    public final void k(String string) {
        this.af = bP.t.a(string, ai_0.jZ - ((this.oa << 1) + 20));
        this.nZ = 80;
        if (this.af.length >= 5) {
            this.nZ = this.af.length * bP.t.z() + 20;
        }
    }

    public final void a(String string, bl_0 bl_02, bl_0 bl_03, bl_0 bl_04) {
        this.af = bP.t.a(string, ai_0.jZ - ((this.oa << 1) + 20));
        this.r = bl_02;
        this.s = bl_03;
        this.t = bl_04;
        this.nZ = 80;
        if (this.af.length >= 5) {
            this.nZ = this.af.length * bP.t.z() + 20;
        }
        if (ai_0.cj) {
            if (bl_02 != null) {
                this.r.tH = ai_0.jZ / 2 - 68 - 5;
                this.r.tI = ai_0.ka - 50;
            }
            if (bl_04 != null) {
                this.t.tH = ai_0.jZ / 2 + 5;
                this.t.tI = ai_0.ka - 50;
            }
            if (bl_03 != null) {
                this.s.tH = ai_0.jZ / 2 - 35;
                this.s.tI = ai_0.ka - 50;
            }
        }
        this.eE = false;
        this.ax = -1L;
    }

    public final void ak(q_0 q_02) {
        q_02.f(0, 0, ai_0.jZ, ai_0.ka);
        if (!au_0.el) {
            int n2 = ai_0.ka - this.nZ - 38;
            int n3 = ai_0.jZ - (this.oa << 1);
            bd_0.a(this.oa, n2, n3, this.nZ, q_02);
            n2 = n2 + (this.nZ - this.af.length * bP.t.z()) / 2 - 2;
            if (this.eE) {
                ai_0.a(ai_0.kb, (n2 += 8) - 12, q_02);
            }
            n3 = 0;
            int n4 = n2;
            while (n3 < this.af.length) {
                bP.f.a(q_02, this.af[n3], ai_0.kb, n4, 2);
                ++n3;
                n4 += bP.t.z();
            }
            super.ak(q_02);
        }
    }

    public final void co() {
        super.co();
        if (this.ax != -1L && a.af.a() > this.ax) {
            ai_0.cy();
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.aA;
import a.aG;
import a.ai_0;
import a.ak_0;
import a.bP;
import a.bj;
import a.bl_0;
import a.q_0;

/*
 * Renamed from a.ad
 */
public final class ad_0
extends ak_0 {
    private String[] z;
    public bj c;
    private int jD = 40;

    public ad_0() {
        if (ai_0.jZ <= 176) {
            this.jD = 10;
        }
        this.c = new bj();
        this.c.qx = this.jD + 10;
        this.c.qy = ai_0.ka - aG.nV - 43;
        this.c.qz = ai_0.jZ - 2 * (this.jD + 10);
        this.c.qA = aG.nV + 2;
        this.c.fw = true;
        this.t = this.c.Y;
    }

    public final void a(String string, bl_0 bl_02, int n2) {
        this.c.t("");
        this.c.ag(n2);
        this.z = bP.t.a(string, ai_0.jZ - (this.jD << 1));
        this.r = new bl_0(aA.cj, ai_0.a(), 8882, null);
        this.s = bl_02;
        ai_0.var_a_ak_0_a = this;
    }

    public final void ak(q_0 q_02) {
        ai_0.var_a_bd_0_a.a(q_02, this.jD, ai_0.ka - 77 - aG.nX, ai_0.jZ - (this.jD << 1), 69, this.z);
        this.c.aE(q_02);
        super.ak(q_02);
    }

    public final void v(int n2) {
        this.c.i(n2);
        super.v(n2);
    }

    public final void co() {
        this.c.eI();
        super.co();
    }
}


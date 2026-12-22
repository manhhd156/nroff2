/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.aA;
import a.aE;
import a.aG;
import a.af;
import a.ai_0;
import a.at_0;
import a.bP;
import a.bc;
import a.bd_0;
import a.bj;
import a.bl_0;
import a.q_0;
import a.u_0;
import patch.ServerGameClock;

/*
 * Renamed from a.bw
 */
public final class bw_0
implements aE {
    private static bw_0 c;
    public bj p;
    public boolean fO = false;
    public bc a;
    private long aM = 0L;
    public bl_0 Z;
    public bl_0 aa;
    public bl_0 ab = null;
    private int sP;
    private int sQ;
    private int sR;
    private int sS;
    public String hz;
    public String hA = String.valueOf(aA.cq) + " ";

    public final void eT() {
        this.Z = new bl_0(aA.cs, this, 8000, null, 1, ai_0.ka - aG.nX + 1);
        this.aa = new bl_0(aA.ck, this, 8001, null, ai_0.jZ - 70, ai_0.ka - aG.nX + 1);
        this.ab = null;
        this.sR = this.p.qz + 28;
        this.sS = this.p.qA + 26;
        this.sP = ai_0.jZ / 2 - this.sR / 2;
        this.sQ = this.p.qy - 18;
        if (this.sR > 320) {
            this.sR = 320;
        }
        this.Z.tH = this.sP;
        this.aa.tH = this.sP + this.sR - 68;
        if (ai_0.cj) {
            this.p.qy -= 5;
            this.sQ -= 20;
            this.sS += 30;
            this.Z.tH = ai_0.jZ / 2 - 68 - 5;
            this.aa.tH = ai_0.jZ / 2 + 5;
            this.Z.tI = ai_0.ka - 30;
            this.aa.tI = ai_0.ka - 30;
        }
    }

    public final void ah(int n2) {
        if (this.fO) {
            this.p.i(n2);
        }
        this.aa.hG = this.p.d().equals("") ? aA.cj : aA.ck;
    }

    public static bw_0 a() {
        return c == null ? (c = new bw_0()) : c;
    }

    public bw_0() {
        this.p = new bj();
        this.p.hv = aA.cq;
        this.p.qz = ai_0.jZ - 32;
        if (this.p.qz > 250) {
            this.p.qz = 250;
        }
        this.p.qA = aG.nV + 2;
        this.p.qx = ai_0.jZ / 2 - this.p.qz / 2;
        this.p.fw = true;
        this.p.af(80);
    }

    public final void a(int n2, bc bc2, String string) {
        this.aa.hG = aA.cj;
        this.hz = string;
        this.p.i(n2);
        if (!this.p.d().equals("") && ai_0.var_a_ak_0_a == null) {
            this.a = bc2;
            this.fO = true;
        }
    }

    public final void w(String string) {
        this.aa.hG = aA.cj;
        this.hz = string;
        if (ai_0.var_a_ak_0_a == null) {
            this.fO = true;
            if (ai_0.cj) {
                this.p.eE();
            }
        }
    }

    public final void eU() {
        if (this.fO) {
            if (af.jK != 5 && af.jK != 3) {
                this.p.eI();
            }
            if (this.p.fz) {
                this.p.fz = false;
                this.a.b(this.p.d(), this.hz);
                this.p.t("");
                this.aa.hG = aA.cj;
            }
        }
    }

    public final void aJ(q_0 q_02) {
        if (this.fO && af.jK != 5 && af.jK != 3) {
            at_0.a(q_02, this.sP, this.sQ, this.sR, this.sS, -1, true);
            bP.g.a(q_02, String.valueOf(this.hA) + this.hz, this.p.qx, this.p.qy - (ai_0.cj ? 17 : 12), 0);
            bd_0.a(q_02, this.Z, this.ab, this.aa);
            this.p.aE(q_02);
        }
    }

    public final void a(int n2, Object object) {
        switch (n2) {
            case 8000: {
                u_0.c("perform chat 1");
                if (this.a == null) break;
                long l2 = ServerGameClock.nowMillis();
                if (l2 - this.aM < 1000L) {
                    return;
                }
                this.aM = l2;
                this.a.b(this.p.d(), this.hz);
                this.p.t("");
                this.aa.hG = aA.cj;
                return;
            }
            case 8001: {
                u_0.c("perform chat 2");
                if (this.p.d().equals("")) {
                    this.fO = false;
                    this.a.cc();
                }
                this.p.eF();
            }
        }
    }
}


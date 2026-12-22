/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.e_0;
import a.a.m_0;
import a.aE;
import a.aG;
import a.aZ;
import a.ai_0;
import a.am;
import a.at_0;
import a.bP;
import a.bj;
import a.bl_0;
import a.q_0;

/*
 * Renamed from a.a.L
 */
public final class l_0
extends aG
implements aE {
    private static final int za = 1;
    private static final int zb = 2;
    private static final int zc = 30000;
    private final bj r;
    private int zd;
    private int ze;
    private int zf = ai_0.jZ >= 200 ? 180 : ai_0.jZ - 16;

    private l_0(String string) {
        this.zd = (ai_0.jZ - this.zf) / 2;
        this.ze = (ai_0.ka - 35 - 110) / 2;
        if (this.ze < 12) {
            this.ze = 12;
        }
        this.r = new bj();
        this.r.ag(3);
        this.r.af(30000);
        this.r.hv = "M\u00e3 save";
        this.r.qx = this.zd + 10;
        this.r.qy = this.ze + 50;
        this.r.qz = this.zf - 20;
        this.r.qA = aG.nV + 2;
        this.r.fw = !ai_0.cj;
        this.r.t(string == null ? "" : string);
        this.N = new bl_0("Kh\u00f4i ph\u1ee5c", this, 1, null);
        this.M = new bl_0("\u0110\u00f3ng", this, 2, null);
    }

    public static void B(String string) {
        if (string != null && string.length() > 30000) {
            e_0.B("M\u00e3 save qu\u00e1 d\u00e0i \u0111\u1ec3 hi\u1ec3n th\u1ecb");
            return;
        }
        new l_0(string).al();
    }

    public void al() {
        aZ.a();
        this.r.fw = !ai_0.cj;
        super.al();
    }

    public void void_d() {
        this.r.eI();
        if (++am.kZ > ai_0.jZ * 3 + 100) {
            am.kZ = 100;
        }
    }

    public void j(int n2) {
        if (this.r.fw) {
            this.r.i(n2);
        }
        super.j(n2);
    }

    public void ak() {
        if (!ai_0.cj) {
            this.O = this.r.Y;
        }
        super.ak();
        ai_0.cw();
    }

    public void a(q_0 q_02) {
        ai_0.aq(q_02);
        at_0.a(q_02, this.zd, this.ze, this.zf, 110, -1, true);
        bP.c.a(q_02, "M\u00c3 SAVE OFFLINE", ai_0.jZ / 2, this.ze + 10, 2);
        bP.g.a(q_02, "Sao ch\u00e9p ho\u1eb7c thay m\u00e3", ai_0.jZ / 2, this.ze + 29, 2);
        this.r.aE(q_02);
        bP.g.a(q_02, "\u0110\u1ed9 d\u00e0i: " + this.r.d().length(), ai_0.jZ / 2, this.ze + 84, 2);
        super.a(q_02);
    }

    public void a(int n2, Object object) {
        if (n2 == 1) {
            m_0.C(this.r.d());
            return;
        }
        if (n2 == 2) {
            ai_0.var_a_aX_a.dO();
        }
    }
}


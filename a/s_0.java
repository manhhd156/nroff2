/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.aA;
import a.aE;
import a.aG;
import a.aY;
import a.ai_0;
import a.am;
import a.at_0;
import a.bP;
import a.bj;
import a.bl_0;
import a.q_0;
import main.GameMidlet;

/*
 * Renamed from a.s
 */
public final class s_0
extends aG
implements aE {
    public static s_0 var_a_s_0_a;
    private bj var_a_bj_a;
    private bj b;
    private int du;
    private int dv;
    private int dw = ai_0.jZ - 20;
    private int dx;
    private String[] h;
    private int dy;

    public s_0() {
        if (this.dw > 320) {
            this.dw = 320;
        }
        this.h = bP.g.a(aA.cc, this.dw - 20);
        this.du = (ai_0.jZ - this.dw) / 2;
        this.dv = ai_0.ka - 150 - (this.h.length - 1) * 20;
        this.dx = 110 + (this.h.length - 1) * 20;
        this.var_a_bj_a = new bj();
        this.var_a_bj_a.hv = aA.ca;
        this.var_a_bj_a.qx = this.du + 10;
        this.var_a_bj_a.qy = this.dv + 35 + (this.h.length - 1) * 20;
        this.var_a_bj_a.qz = this.dw - 20;
        this.var_a_bj_a.qA = aG.nV + 2;
        this.var_a_bj_a.fw = !ai_0.cj;
        this.var_a_bj_a.ag(0);
        if (!ai_0.cj) {
            this.O = this.var_a_bj_a.Y;
        }
        this.b = new bj();
        this.b.hv = aA.cb;
        this.b.qx = this.du + 10;
        this.b.qy = this.var_a_bj_a.qy + 35;
        this.b.qz = this.dw - 20;
        this.b.qA = aG.nV + 2;
        this.b.fw = false;
        this.b.ag(0);
        this.M = new bl_0(aA.cj, this, 1, null);
        this.N = new bl_0(aA.cd, this, 2, null);
        if (ai_0.cj) {
            this.N.tH = ai_0.jZ / 2 + 18;
            this.M.tH = ai_0.jZ / 2 - 85;
            this.N.tI = this.M.tI = this.dv + this.dx + 5;
        }
    }

    public static s_0 a() {
        if (var_a_s_0_a == null) {
            var_a_s_0_a = new s_0();
        }
        return var_a_s_0_a;
    }

    public final void al() {
        this.dy = 0;
        try {
            if (aA.var_byte_au == 0) {
                GameMidlet.var_main_GameMidlet_a.platformRequest("http://ngocrongonline.com/");
            }
            if (aA.var_byte_au == 2) {
                GameMidlet.var_main_GameMidlet_a.platformRequest("http://dragonball.indonaga.com/");
            }
            if (aA.var_byte_au == 1) {
                GameMidlet.var_main_GameMidlet_a.platformRequest("http://world.teamobi.com/games-page-0.html");
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public final void a(q_0 q_02) {
        am.a_am_a().a(q_02);
        at_0.a(q_02, this.du, this.dv, this.dw, this.dx, -1, true);
        int n2 = 0;
        while (n2 < this.h.length) {
            bP.g.a(q_02, this.h[n2], ai_0.jZ / 2, this.dv + 15 + n2 * 20, 2);
            ++n2;
        }
        this.var_a_bj_a.aE(q_02);
        this.b.aE(q_02);
        super.a(q_02);
    }

    public final void void_d() {
        am.a_am_a().void_d();
        this.var_a_bj_a.eI();
        this.b.eI();
    }

    public final void j(int n2) {
        if (this.var_a_bj_a.fw) {
            this.var_a_bj_a.i(n2);
        } else if (this.b.fw) {
            this.b.i(n2);
        }
        super.j(n2);
    }

    public final void ak() {
        if (ai_0.var_boolean_arr_d[2]) {
            --this.dy;
            if (this.dy < 0) {
                this.dy = 1;
            }
        } else if (ai_0.var_boolean_arr_d[8]) {
            ++this.dy;
            if (this.dy > 1) {
                this.dy = 1;
            }
        }
        if (ai_0.var_boolean_arr_d[2] || ai_0.var_boolean_arr_d[8]) {
            ai_0.cw();
            if (this.dy == 1) {
                this.var_a_bj_a.fw = false;
                this.b.fw = true;
                if (!ai_0.cj) {
                    this.O = this.b.Y;
                }
            } else if (this.dy == 0) {
                this.var_a_bj_a.fw = true;
                this.b.fw = false;
                if (!ai_0.cj) {
                    this.O = this.var_a_bj_a.Y;
                }
            } else {
                this.var_a_bj_a.fw = false;
                this.b.fw = false;
            }
        }
        if (ai_0.co) {
            if (ai_0.a(this.var_a_bj_a.qx, this.var_a_bj_a.qy, this.var_a_bj_a.qz, this.var_a_bj_a.qA)) {
                this.dy = 0;
            } else if (ai_0.a(this.b.qx, this.b.qy, this.b.qz, this.b.qA)) {
                this.dy = 1;
            }
        }
        super.ak();
        ai_0.cw();
    }

    public final void a(int n2, Object object) {
        if (n2 == 1) {
            am.var_a_am_a.al();
            var_a_s_0_a = null;
        }
        if (n2 == 2) {
            if (this.var_a_bj_a.d() == null || this.var_a_bj_a.d().equals("")) {
                ai_0.f(aA.ce);
                return;
            }
            if (this.b.d() == null || this.b.d().equals("")) {
                ai_0.f(aA.cf);
                return;
            }
            aY.a().d(this.var_a_bj_a.d(), this.b.d());
            am.var_a_am_a.al();
            var_a_s_0_a = null;
        }
    }
}


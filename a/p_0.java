/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.aA;
import a.aG;
import a.aX;
import a.aZ;
import a.af;
import a.ai_0;
import a.am;
import a.au_0;
import a.aw_0;
import a.bP;
import a.bp_0;
import a.q_0;
import a.u_0;
import a.x_0;
import javax.microedition.lcdui.Image;

/*
 * Renamed from a.P
 */
public final class p_0
extends aG {
    private static int fQ;
    private boolean bi = false;
    private static int fR;
    private static int fS;
    public static p_0 a;
    public static Image X;

    static {
        fR = -1;
        fS = -1;
        X = af.b("/gamelogo.png");
    }

    public p_0() {
        a = this;
    }

    public static void aM() {
        fQ = 0;
    }

    public final void void_d() {
        if (++fQ == 30 && !this.bi) {
            this.bi = true;
            if (x_0.int_a("serverchat") != -1) {
                boolean bl2 = am.dW = x_0.int_a("serverchat") == 0;
            }
            if (x_0.int_a("isPlaySound") != -1) {
                boolean bl3 = ai_0.cz = x_0.int_a("isPlaySound") == 1;
            }
            if (ai_0.cz) {
                aZ.a();
            }
            aZ.a();
            aZ.ex();
            aX.dN();
        }
        if (fQ >= 150) {
            if (aw_0.a().P()) {
                aX.fh = true;
            } else {
                af.k(true);
                if (ai_0.var_a_aX_a == null) {
                    ai_0.var_a_aX_a = new aX();
                }
            }
            ai_0.var_a_aX_a.al();
        }
        aX.dL();
    }

    public static void aN() {
        u_0.b(">>>>>loadIP:  svselect == " + x_0.int_a(aX.hn));
        aX.b(x_0.int_a(aX.hn), false);
        if (aX.pw == -1) {
            u_0.b(">>>loadIP:  svselect == -1");
            aX.b(aX.az, true);
        }
        aX.dT();
    }

    public final void a(q_0 q_02) {
        if (X != null && fQ < 30) {
            q_02.p(0);
            q_02.e(0, 0, ai_0.jZ, ai_0.ka);
            q_02.a(X, ai_0.jZ / 2, ai_0.ka / 2, 3);
        }
        if (fR != -1) {
            q_02.p(0);
            q_02.e(0, 0, ai_0.jZ, ai_0.ka);
            q_02.a(au_0.bx, ai_0.jZ / 2, ai_0.ka / 2 - 24, bp_0.sb);
            ai_0.a(ai_0.kb, ai_0.ka / 2 + 24, q_02);
            bP.c.a(q_02, String.valueOf(aA.bQ) + fR * 100 / fS + "%", ai_0.jZ / 2, ai_0.ka / 2, 2);
        } else if (fQ >= 30) {
            q_02.p(0);
            q_02.e(0, 0, ai_0.jZ, ai_0.ka);
            ai_0.a(ai_0.kb, ai_0.kc, q_02);
            aX.aB(q_02);
        }
    }

    public static void aO() {
        X = af.b("/gamelogo.png");
    }
}


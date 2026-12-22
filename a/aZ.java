/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.a.q;
import a.aA;
import a.aa_0;
import a.ai_0;
import a.am;
import a.aw_0;
import a.c_0;
import a.x_0;
import patch.AuraConfig;
import patch.SF;

public final class aZ {
    public static boolean fk = false;
    private static aZ a;
    public static float d;
    public static int pB;
    public static int pC;
    public static int pD;
    public static int pE;
    public static int pF;
    public static int pG;
    public static int pH;
    public static int pI;
    public static int pJ;

    static {
        d = 0.5f;
        pB = 30;
        pC = 31;
        pD = 32;
        pE = 33;
        pF = 34;
        pG = 35;
        pH = 36;
        pI = 37;
        pJ = 38;
    }

    public static aZ a() {
        if (a == null) {
            a = new aZ();
        }
        return a;
    }

    public final void es() {
        if (c_0.var_boolean_am) {
            x_0.b("isPaintAura", 0);
            c_0.var_boolean_am = false;
        } else {
            x_0.b("isPaintAura", 1);
            c_0.var_boolean_am = true;
        }
        aZ.ex();
    }

    public final void et() {
        if (!ai_0.cj) {
            if (am.dW = !am.dW) {
                x_0.b("serverchat", 0);
            } else {
                x_0.b("serverchat", 1);
            }
            aZ.ex();
        } else {
            if (am.lz == 0) {
                am.lz = 1;
                x_0.b("analog", am.lz);
                am.cQ();
            } else {
                am.lz = 0;
                x_0.b("analog", am.lz);
                am.cQ();
            }
            aZ.ex();
        }
    }

    public final void eu() {
        if (ai_0.cg) {
            x_0.b("lowGraphic", 0);
            ai_0.a(aA.dF, 8885, null);
        } else {
            x_0.b("lowGraphic", 1);
            ai_0.a(aA.dF, 8885, null);
        }
        aZ.ex();
    }

    public final void ev() {
        if (c_0.var_boolean_an) {
            x_0.b("isPaintAura2", 0);
            c_0.var_boolean_an = false;
        } else {
            x_0.b("isPaintAura2", 1);
            c_0.var_boolean_an = true;
        }
        aZ.ex();
    }

    public static void ew() {
        if (ai_0.var_a_au_0_a != null && ai_0.var_a_au_0_a.et && c_0.a_c_0_a().var_a_q_a != null && c_0.a_c_0_a().var_a_q_a.u >= 2) {
            aa_0.r = new String[]{aA.av, aA.cT, aA.cS, aA.cR, aA.bS, aA.cQ, aA.bC, aA.cU, aA.bg, aA.aV};
            if (c_0.a_c_0_a().var_boolean_J) {
                aa_0.r = new String[]{aA.av, aA.cT, aA.cS, aA.aJ, aA.cR, aA.bS, aA.cQ, aA.bC, aA.cU, aA.bg, aA.aV};
            }
        } else {
            aa_0.r = new String[]{aA.av, aA.cT, aA.cS, aA.cR, aA.bS, aA.cQ, aA.bC, aA.cU, aA.bg};
            if (c_0.a_c_0_a().var_boolean_J) {
                aa_0.r = new String[]{aA.av, aA.cT, aA.cS, aA.aJ, aA.cR, aA.bS, aA.cQ, aA.bC, aA.cU, aA.bg};
            }
        }
        aa_0.r = q.a(aa_0.r);
        aa_0.r = SF.prepend(aa_0.r);
        if (fk) {
            String[] stringArray = new String[aa_0.r.length + 1];
            int n2 = 0;
            while (n2 < aa_0.r.length) {
                stringArray[n2] = aa_0.r[n2];
                ++n2;
            }
            stringArray[aa_0.r.length] = "L\u01b0u v\u00e0 tho\u00e1t";
            aa_0.r = stringArray;
        }
    }

    public static void ex() {
        String string;
        String string2 = "[x]   ";
        String string3 = "[  ]   ";
        String string4 = string = am.lz == 0 ? String.valueOf(string3) + aA.aS : String.valueOf(string2) + aA.aT;
        if (!ai_0.cj) {
            string = !am.dW ? String.valueOf(string3) + aA.cX : String.valueOf(string2) + aA.cX;
        }
        aa_0.s = new String[]{c_0.var_boolean_am ? String.valueOf(string2) + aA.db.trim() : String.valueOf(string3) + aA.db.trim(), c_0.var_boolean_an ? String.valueOf(string2) + aA.dc.trim() : String.valueOf(string3) + aA.dc.trim(), ai_0.cz ? String.valueOf(string2) + aA.gk.trim() : String.valueOf(string3) + aA.gk.trim(), ai_0.cg ? String.valueOf(string2) + aA.aL.trim() : String.valueOf(string3) + aA.aL.trim(), string};
        aa_0.s = AuraConfig.append(aa_0.s);
    }

    public static void ey() {
        aw_0.a().dG();
        ai_0.var_a_aa_0_a.bJ();
        ai_0.var_a_au_0_a.di();
        ai_0.var_a_au_0_a.al();
    }
}


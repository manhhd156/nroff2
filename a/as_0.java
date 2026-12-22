/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.ai_0;
import a.am;
import a.at_0;
import a.bk_0;
import a.c_0;
import a.m;

/*
 * Renamed from a.as
 */
public final class as_0 {
    public static int mW;
    public static int mX;
    public static int mY;
    public static int mZ;
    public static boolean ed;
    public static boolean ee;
    public static boolean ef;
    public static boolean eg;
    public static boolean eh;
    public static boolean ei;
    public static int na;
    public static boolean ej;
    public static boolean ek;

    public static boolean d(int n2, int n3) {
        return c_0.a_c_0_a().var_a_q_a != null && c_0.a_c_0_a().var_a_q_a.u == n2 && c_0.a_c_0_a().var_a_q_a.dr == 0;
    }

    public static void dd() {
        if (ai_0.var_a_aa_0_a.br) {
            eh = false;
        }
        if (am.a_bv_0_a() != null) {
            mW = am.a_bv_0_a().p;
            mX = am.a_bv_0_a().q;
            na = 0;
            ei = true;
            mY = ai_0.cj ? 1 : 0;
        }
    }

    public static void A(int n2) {
        if (!ai_0.var_a_aa_0_a.br && at_0.ai.size() - 1 >= n2) {
            at_0 at_02 = (at_0)at_0.ai.elementAt(n2);
            mW = at_02.pj + at_02.ph / 2;
            mX = at_02.pk + 30;
            eh = !at_02.eT && at_02.eS;
            mY = 0;
            ei = true;
            na = 0;
            if (!ai_0.cj) {
                eh = false;
            }
        }
    }

    public static void de() {
        mY = 1;
        if (ai_0.var_a_aa_0_a.br) {
            eh = false;
        }
        boolean bl2 = false;
        int n2 = 0;
        while (n2 < am.var_a_O_X.size()) {
            if (((m)am.var_a_O_X.elementAt((int)n2)).aE) {
                bl2 = true;
                break;
            }
            ++n2;
        }
        n2 = 0;
        while (n2 < am.var_a_O_X.size()) {
            m m2 = (m)am.var_a_O_X.elementAt(n2);
            if (m2.aE) {
                mW = m2.cp;
                mX = m2.cq + 5;
                ei = true;
                if (m2.cy != 0) break;
                m2.aE = false;
                return;
            }
            if (!bl2) {
                if (m2.cy != 0) {
                    m2.aE = true;
                    return;
                }
                m2.aE = false;
            }
            ++n2;
        }
    }

    public static boolean N() {
        if (ai_0.var_a_aa_0_a.br) {
            eh = false;
        }
        int n2 = 0;
        while (n2 < am.V.size()) {
            bk_0 bk_02 = (bk_0)am.V.elementAt(n2);
            if (bk_02.qV == c_0.a_c_0_a().var_int_y && bk_02.b.aj == 73) {
                mY = 1;
                mW = bk_02.qP;
                mX = bk_02.qQ + 5;
                ei = true;
                return true;
            }
            ++n2;
        }
        return false;
    }
}


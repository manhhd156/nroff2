/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.ai_0;
import a.bP;
import a.bd_0;
import a.q_0;

public final class aU {
    public static boolean eU;
    private static String hb;
    private static String hc;
    private static int pp;
    public static boolean eV;

    public static void a(String string, String string2, int n2) {
        if (string != null) {
            eU = true;
            hb = string;
            hc = string2;
            pp = n2;
        }
    }

    public static void dC() {
    }

    public static void aA(q_0 q_02) {
        if (eU && (!eV || pp <= 4990)) {
            bd_0.a(ai_0.kb - 75, 10, 150, 55, q_02);
            if (eV) {
                ai_0.a(ai_0.kb - bP.t.b(hb) / 2 - 10, 38, q_02);
                bP.t.a(q_02, hb, ai_0.kb + 5, 31, 2);
            } else if (hc != null) {
                bP.t.a(q_02, hb, ai_0.kb, 23, 2);
                bP.m.a(q_02, hc, ai_0.kb, 40, 2);
            } else {
                bP.t.a(q_02, hb, ai_0.kb, 31, 2);
            }
        }
    }

    public static void dD() {
        if (eU && pp > 0 && --pp <= 0) {
            aU.dE();
        }
    }

    public static void dE() {
        hb = "";
        hc = null;
        eV = false;
        pp = 0;
        eU = false;
    }
}


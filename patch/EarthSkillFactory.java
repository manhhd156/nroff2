/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.W;
import a.aK;

public final class EarthSkillFactory {
    private EarthSkillFactory() {
    }

    public static aK make(aK aK2) {
        if (aK2 == null) {
            return null;
        }
        W w = new W();
        w.K = (byte)24;
        w.H = "Super Kamejoko";
        w.gD = 9;
        w.gE = 1;
        w.gF = 4;
        w.gG = 11162;
        w.I = "Super Kamejoko";
        w.l = new String[]{"Super Kamejoko"};
        aK aK3 = new aK();
        aK3.a = w;
        aK3.Q = aK2.Q;
        aK3.og = aK2.og;
        aK3.ay = aK2.ay;
        aK3.oh = aK2.oh;
        aK3.az = aK2.az;
        aK3.oi = aK2.oi;
        aK3.oj = aK2.oj;
        aK3.ok = aK2.ok;
        aK3.eF = aK2.eF;
        aK3.R = aK2.R;
        aK3.S = aK2.S;
        aK3.gZ = "Super Kamejoko";
        w.b = new aK[]{aK3};
        return aK3;
    }
}


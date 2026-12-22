/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.W;
import a.aK;

public final class Skill9TempFactory {
    private Skill9TempFactory() {
    }

    public static aK make(W w) {
        if (w == null) {
            return null;
        }
        aK[] aKArray = w.b;
        if (aKArray == null) {
            return null;
        }
        if (aKArray.length <= 0) {
            return null;
        }
        aK aK2 = aKArray[0];
        if (aK2 == null) {
            return null;
        }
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
        aK3.gZ = aK2.gZ;
        aK3.S = aK2.S;
        return aK3;
    }
}


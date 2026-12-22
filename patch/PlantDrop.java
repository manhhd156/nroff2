/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.h_0;
import a.a.r;
import a.a.w;
import a.am;
import a.ba;
import a.m;
import patch.BGAccess;
import patch.DT;
import patch.OsinKilisBuff;

public final class PlantDrop {
    private PlantDrop() {
    }

    private static void dropAndAttract(m arg0, int arg1, int arg2) {
        int n = BGAccess.drop5(arg0, arg1, arg2, -1, 0);
        DT.autoAttract(n);
    }

    private static void maybeGainKilis(m arg0) {
        if (arg0 == null) {
            return;
        }
        if (arg0.cG != 95 && arg0.cG != 118) {
            return;
        }
        if (!am.dL) {
            return;
        }
        r r2 = r.a();
        if (r2 == null || r2.b == null) {
            return;
        }
        H h = r2.b;
        if (!h.gL || h.e == null) {
            return;
        }
        w[] wArray = h.e;
        for (int i2 = 0; i2 < wArray.length; ++i2) {
            w w2 = wArray[i2];
            if (w2 == null || w2.av() || w2.cG != 1795) continue;
            w2.fU();
            for (int i3 = 0; i3 < w2.xk; ++i3) {
                if (w2.cE[i3] != 250) continue;
                int n = OsinKilisBuff.kilisChancePercent();
                if (h_0.w(100) >= n) {
                    return;
                }
                if (w2.cF[i3] < Integer.MAX_VALUE) {
                    int n2 = i3;
                    w2.cF[n2] = w2.cF[n2] + 1000;
                    w2.fU();
                    r2.fL();
                }
                return;
            }
        }
    }

    public static void onMobDefeated(m arg0) {
        if (arg0 == null) {
            return;
        }
        PlantDrop.maybeGainKilis(arg0);
        int n = ba.pU;
        if ((n >= 53 && n <= 62 || n >= 135 && n <= 138) && w.rollDrop(100, 20)) {
            PlantDrop.dropAndAttract(arg0, 1070, 1);
        }
        if (n >= 160 && n <= 163) {
            if (w.rollDrop(100, 70)) {
                PlantDrop.dropAndAttract(arg0, 933, 1);
            }
            return;
        }
        if (n == 156 || n == 157) {
            if (w.rollDrop(100, 70)) {
                PlantDrop.dropAndAttract(arg0, 1820, 1);
            }
            return;
        }
        if ((n == 158 || n == 159) && w.rollDrop(100, 20)) {
            PlantDrop.dropAndAttract(arg0, 934, 1);
        }
    }

    public static int scaleGold(m arg0, int arg1, int arg2) {
        int n = ba.pU;
        if (n >= 160 && n <= 163 && arg1 >= 188 && arg1 <= 190 && arg2 > 0) {
            long l = (long)arg2 * 100L;
            return l > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l;
        }
        return arg2;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.am;
import a.ba;
import a.m;

public final class WMMobHP {
    private static int lastMap = -999;
    private static final O boosted = new O("wm_hp20");

    private WMMobHP() {
    }

    private static boolean seen(m m2) {
        int n2 = boosted.size();
        for (int i = 0; i < n2; ++i) {
            if (boosted.elementAt(i) != m2) continue;
            return true;
        }
        return false;
    }

    public static void tick() {
        O o;
        int n2 = ba.pU;
        if (n2 < 122 || n2 > 124) {
            if (lastMap != n2) {
                boosted.aL();
                lastMap = n2;
            }
            return;
        }
        if (lastMap != n2) {
            boosted.aL();
            lastMap = n2;
        }
        if ((o = am.var_a_O_X) == null) {
            return;
        }
        int n3 = o.size();
        for (int i = 0; i < n3; ++i) {
            m m2;
            Object e2 = o.elementAt(i);
            if (!(e2 instanceof m) || WMMobHP.seen(m2 = (m)e2)) continue;
            long l2 = m2.var_long_C;
            long l3 = m2.var_long_B;
            if (l2 > 0L) {
                l2 = l2 > 0x666666666666666L ? Long.MAX_VALUE : (l2 *= 20L);
                if (l3 > 0x666666666666666L) {
                    l3 = Long.MAX_VALUE;
                } else if (l3 > 0L) {
                    l3 *= 20L;
                }
                m2.var_long_C = l2;
                m2.var_long_B = l3;
            }
            boosted.b(m2);
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.ba;
import a.bv_0;
import a.c_0;
import a.m;
import patch.BGAccess;
import patch.NamekCycle;

public final class NamekSpawn {
    private static int failMap;
    private static int failCount;

    private static void fail(int n2) {
        failCount = 0;
        failMap = ba.pU;
    }

    public static boolean choose(int n2) {
        int n3;
        int n4;
        int n5;
        for (int i = 0; i < 120 && (n5 = (n4 = am.var_a_O_X != null ? am.var_a_O_X.size() : 0) + (n3 = am.var_a_O_Y != null ? am.var_a_O_Y.size() : 0)) > 0; ++i) {
            int n6;
            int n7;
            int n8;
            int n9;
            int n10;
            Object object;
            int n11 = BGAccess.random(n5);
            if (n11 < n4) {
                object = am.var_a_O_X.elementAt(n11);
                if (!(object instanceof m)) continue;
                object = (m)object;
                n10 = ((m)object).cp;
                n9 = ((m)object).cq;
            } else {
                object = am.var_a_O_Y.elementAt(n11 - n4);
                if (!(object instanceof bv_0)) continue;
                object = (bv_0)object;
                n10 = ((c_0)object).var_int_p;
                n9 = ((c_0)object).var_int_q;
            }
            int n12 = BGAccess.random(4);
            n10 = n12 == 0 ? (n10 -= 48) : (n12 == 1 ? (n10 -= 24) : (n12 == 2 ? (n10 += 24) : (n10 += 48)));
            if (n10 < 24 || ba.pM >= 160 && n10 > ba.pM - 24) continue;
            int n13 = ba.aA & 0xFF;
            if (n13 <= 0) {
                n13 = 24;
            }
            if ((n8 = ba.pN) <= 0) {
                n8 = ba.pL * n13;
            }
            if ((n7 = n9 + 120) < n8) {
                n8 = n7;
            }
            if ((n6 = n9 - 72) < 0) {
                n6 = 0;
            }
            while (n6 < n8) {
                if (ba.c(n10, n6, 2)) {
                    NamekCycle.xs[n2] = n10;
                    NamekCycle.ys[n2] = ba.n(n6);
                    failCount = 0;
                    failMap = 0;
                    NamekCycle.save();
                    return true;
                }
                n6 += n13;
            }
        }
        return NamekSpawn.fallbackChoose(n2);
    }

    private static boolean fallbackChoose(int n2) {
        int n3;
        int n4 = ba.aA & 0xFF;
        if (n4 <= 0) {
            n4 = 24;
        }
        if ((n3 = ba.pM) > 72) {
            int n5 = ba.pN;
            if (n5 <= 0) {
                n5 = ba.pL * n4;
            }
            int n6 = 0;
            while (n6 < 96) {
                int n7;
                int n8;
                block8: {
                    int n9 = n3 - 48;
                    n8 = BGAccess.random(n9) + 24;
                    n7 = 0;
                    while (n7 < n5) {
                        block7: {
                            try {
                                if (!ba.c(n8, n7, 2)) break block7;
                                break block8;
                            }
                            catch (Throwable throwable) {
                                break;
                            }
                        }
                        n7 += n4;
                    }
                    ++n6;
                    continue;
                }
                NamekCycle.xs[n2] = n8;
                NamekCycle.ys[n2] = ba.n(n7);
                failCount = 0;
                failMap = 0;
                NamekCycle.save();
                return true;
            }
        }
        return false;
    }
}


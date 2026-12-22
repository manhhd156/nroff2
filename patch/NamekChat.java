/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.am;
import a.ba;
import a.bk_0;
import a.c_0;
import patch.NamekCycle;

public final class NamekChat {
    private static int lastMap;
    private static int seen;

    public static void fossil(String string) {
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 != null) {
            c_02.a(string);
        }
    }

    public static void nearby() {
        int n2 = ba.pU;
        if (n2 != lastMap) {
            lastMap = n2;
            seen = 0;
        }
        if (n2 != 7 && n2 != 22 && seen == 0 && NamekCycle.phase == 3) {
            O o;
            int n3;
            int n4;
            int n5;
            int n6 = -1;
            for (n5 = 0; n5 < 7; ++n5) {
                if (NamekCycle.maps[n5] != n2) continue;
                n6 = n5;
                break;
            }
            if (n6 >= 0 && (NamekCycle.collectedMask & (n4 = 1 << (n3 = NamekCycle.stars[n6]) - 1)) == 0 && (NamekCycle.deliveredMask & n4) == 0 && (o = am.V) != null) {
                for (n5 = 0; n5 < o.size(); ++n5) {
                    int n7;
                    if (!(o.elementAt(n5) instanceof bk_0)) continue;
                    bk_0 bk_02 = (bk_0)o.elementAt(n5);
                    if (bk_02.b == null || (n7 = bk_02.b.aj & 0xFFFFFFFF) != 352 + n3) continue;
                    c_0 c_02 = c_0.a_c_0_a();
                    if (c_02 == null) break;
                    seen = 1;
                    c_02.a("M\u1ed9t vi\u00ean ng\u1ecdc r\u1ed3ng \u1edf g\u1ea7n \u0111\u00e2y");
                    return;
                }
            }
        }
    }
}


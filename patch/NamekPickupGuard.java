/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.am;
import a.bk_0;
import patch.NamekCycle;

public final class NamekPickupGuard {
    private NamekPickupGuard() {
    }

    public static boolean block(int n2) {
        try {
            O o = am.V;
            if (o == null) {
                return false;
            }
            for (int i = 0; i < o.size(); ++i) {
                Object e2 = o.elementAt(i);
                if (!(e2 instanceof bk_0)) continue;
                bk_0 bk_02 = (bk_0)e2;
                if (bk_02.qW != n2 || bk_02.b == null) continue;
                int n3 = bk_02.b.aj & 0xFFFF;
                if (n3 == 362 || n3 >= 353 && n3 <= 359) {
                    try {
                        NamekCycle.handlePickup(bk_02);
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                    return true;
                }
                return false;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }
}


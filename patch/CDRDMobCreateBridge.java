/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.m;
import patch.CDRD;
import patch.TM;

public final class CDRDMobCreateBridge {
    private CDRDMobCreateBridge() {
    }

    private static boolean cdrdMap() {
        int n2 = ba.pU;
        return n2 >= 141 && n2 <= 144;
    }

    public static void dropCampMobLoot(m m2) {
        TM.dropCampMobLoot(m2);
    }

    public static void scaleMob(m m2) {
        TM.scaleMob(m2);
        if (!CDRDMobCreateBridge.cdrdMap()) {
            return;
        }
        try {
            CDRD.scaleMob(m2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


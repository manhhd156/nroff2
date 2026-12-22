/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.W;
import a.a.r_0;
import a.m;
import patch.PlantInvasionQuest;

public final class ChilledQuestProxy {
    private ChilledQuestProxy() {
    }

    private static H player() {
        try {
            r_0 r_02 = r_0.a();
            return r_02 == null ? null : r_02.var_a_a_H_b;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void sync(H h) {
        if (h == null) {
            return;
        }
        try {
            W.N(h);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            r_0 r_02 = r_0.a();
            if (r_02 != null) {
                r_02.fL();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void onMapEntered(int n2) {
        PlantInvasionQuest.onMapEntered(n2);
    }

    public static void onMobDefeated(m m2) {
        PlantInvasionQuest.onMobDefeated(m2);
    }
}


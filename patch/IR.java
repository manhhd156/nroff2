/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.r_0;
import a.a.v_0;
import a.m;
import patch.ServerGameClock;
import patch.TM;

public final class IR {
    private static long lastInventoryRefresh = 0L;

    private IR() {
    }

    public static long adjustTreasureMobDamage(m m2, long l2) {
        return TM.adjustTreasureMobDamage(m2, l2);
    }

    public static boolean preventRespawn(m m2) {
        return TM.preventRespawn(m2);
    }

    public static void onMobDefeated(m m2) {
        TM.onMobDefeated(m2);
    }

    public static void tick() {
        TM.tick();
        long l2 = ServerGameClock.nowMillis();
        if (l2 - lastInventoryRefresh < 1000L) {
            return;
        }
        lastInventoryRefresh = l2;
        try {
            r_0 r_02 = r_0.a();
            if (r_02 == null || r_02.var_a_a_H_b == null) {
                return;
            }
            v_0.m(r_02.var_a_a_H_b);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


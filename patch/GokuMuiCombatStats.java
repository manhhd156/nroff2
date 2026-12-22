/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.util.Random;
import patch.DH23Access;
import patch.GokuMuiDamageBridge;

public final class GokuMuiCombatStats {
    public static final long MAX_HP = 5000000000L;
    private static final long STEP_HP = 500000000L;
    private static final int BASE_DEF = 8000;
    private static final Random RNG = new Random();

    private GokuMuiCombatStats() {
    }

    public static synchronized long rollDamage() {
        return 200000L + (long)RNG.nextInt(200001);
    }

    public static void hit(c_0 c_02, long l2) {
        GokuMuiDamageBridge.hit(c_02, l2);
    }

    public static long reduceDamage(long l2, c_0 c_02) {
        if (l2 <= 0L) {
            return l2;
        }
        long l3 = 5000000000L;
        try {
            l3 = DH23Access.hp(c_02);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return GokuMuiCombatStats.reduceAtHp(l2, l3);
    }

    public static long reduceAtHp(long l2, long l3) {
        long l4;
        int n2;
        long l5;
        if (l2 <= 0L) {
            return l2;
        }
        if (l3 < 0L || l3 > 5000000000L) {
            l3 = 5000000000L;
        }
        if ((l5 = l2 - 8000L) < 1L) {
            l5 = 1L;
        }
        if ((n2 = (int)((l4 = 5000000000L - l3) / 500000000L)) > 10) {
            n2 = 10;
        }
        for (int i = 0; i < n2 && l5 > 1L; ++i) {
            if ((l5 = l5 * 65L / 100L) >= 1L) continue;
            l5 = 1L;
        }
        return l5;
    }
}


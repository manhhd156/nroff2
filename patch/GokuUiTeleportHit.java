/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import patch.DH23Access;
import patch.GokuMuiCombatStats;

public final class GokuUiTeleportHit {
    private GokuUiTeleportHit() {
    }

    public static void hit(c_0 c_02, c_0 c_03, int n2, int n3, int n4, int n5) {
        if (c_02 == null || c_03 == null || c_02 == c_03) {
            return;
        }
        try {
            if (DH23Access.hp(c_02) <= 0L || DH23Access.hp(c_03) <= 0L) {
                return;
            }
            if (Math.abs(n2 - n4) > 66 || Math.abs(n3 - n5) > 67) {
                return;
            }
            GokuMuiCombatStats.hit(c_03, 1L);
            if (DH23Access.hp(c_03) > 0L) {
                c_03.blackRoseSpecialStunPulse();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


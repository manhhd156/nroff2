/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import patch.DH23Access;
import patch.GokuUiHeavyCombat;
import patch.GokuUiMediumCombat;
import patch.GokuUiSpecialCombat;

public final class GokuMuiContinueLife {
    private GokuMuiContinueLife() {
    }

    public static long duringAttack(c_0 c_02) {
        if (c_02 == null) {
            return 0L;
        }
        long l2 = DH23Access.hp(c_02);
        return l2 <= 0L ? 1L : l2;
    }

    public static boolean canHit(c_0 c_02) {
        return c_02 != null && DH23Access.hp(c_02) > 0L;
    }

    public static boolean waitMedium(c_0 c_02) {
        return c_02 != null && DH23Access.hp(c_02) <= 0L && GokuUiMediumCombat.ownsTurn() && GokuUiMediumCombat.activeMoveForTest() < 0;
    }

    public static boolean waitHeavy(c_0 c_02) {
        return c_02 != null && DH23Access.hp(c_02) <= 0L && GokuUiHeavyCombat.ownsTurn() && GokuUiHeavyCombat.activeMoveForTest() < 0 && !GokuUiSpecialCombat.ownsTurn();
    }
}


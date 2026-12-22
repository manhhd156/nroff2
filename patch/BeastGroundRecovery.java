/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.BeastFlight;
import patch.BeastGroundHeavy;
import patch.BeastGroundMedium;
import patch.BeastHeavyMotion;
import patch.BeastHitKillCharge;
import patch.BeastKiCharge;
import patch.BeastLight;
import patch.BeastReaction;
import patch.BeastSkillFiveCombat;
import patch.BeastSkillFourCombat;
import patch.BeastSkillOneCombat;
import patch.BeastSkillSevenCombat;
import patch.BeastSkillSixCombat;
import patch.BeastSkillThreeCombat;
import patch.BeastSkillTwoCombat;
import patch.BeastSpecialCombat;

public final class BeastGroundRecovery {
    private static Object tracked;
    private static boolean remembered;
    private static int lastGroundX;
    private static int lastGroundY;
    private static long lastWideSearch;

    private BeastGroundRecovery() {
    }

    private static void observe(Object object) {
        if (tracked != object) {
            tracked = object;
            remembered = false;
            lastWideSearch = 0L;
        }
        if (BeastFlight.groundedForLanding(object)) {
            lastGroundX = BeastFlight.xForLanding(object);
            lastGroundY = BeastFlight.yForLanding(object);
            remembered = true;
        }
    }

    private static boolean specialActive(Object object) {
        if (BeastSpecialCombat.activeFor(object)) {
            return true;
        }
        return BeastSkillOneCombat.activeOrMedium(object) || BeastSkillTwoCombat.activeFor(object) || BeastSkillThreeCombat.activeFor(object) || BeastSkillFourCombat.activeFor(object) || BeastSkillFiveCombat.activeFor(object) || BeastSkillSixCombat.activeFor(object) || BeastSkillSevenCombat.activeFor(object) || BeastGroundMedium.activeFor(object) || BeastGroundHeavy.activeFor(object) || BeastKiCharge.activeFor(object) || BeastHitKillCharge.activeFor(object) || BeastReaction.activeFor(object) || BeastHeavyMotion.active() || BeastLight.activeMoveForTest() >= 0;
    }

    public static synchronized boolean beforeChase(Object object) {
        if (object == null || BeastFlight.modeForTest() != 0) {
            return false;
        }
        if (BeastGroundRecovery.specialActive(object)) {
            return false;
        }
        BeastGroundRecovery.observe(object);
        if (BeastFlight.groundedForLanding(object)) {
            return false;
        }
        return BeastGroundRecovery.recover(object);
    }

    private static boolean recover(Object object) {
        int n2;
        int n3 = BeastFlight.xForLanding(object);
        int n4 = BeastFlight.groundBelowForLanding(n3, n2 = BeastFlight.yForLanding(object));
        if (n4 > n2) {
            BeastFlight.descendForLanding(object, n4);
            return true;
        }
        if (remembered && BeastFlight.groundedAtForLanding(lastGroundX, lastGroundY)) {
            BeastFlight.putForLanding(object, lastGroundX, lastGroundY);
            BeastFlight.landForLanding(object);
            return true;
        }
        long l2 = System.currentTimeMillis();
        if (lastWideSearch != 0L && l2 - lastWideSearch < 600L) {
            BeastFlight.landForLanding(object);
            return true;
        }
        lastWideSearch = l2;
        for (int i = 16; i <= 512; i += 32) {
            for (int j = -1; j <= 1; j += 2) {
                int n5 = n3 + j * i;
                if (!BeastFlight.clearForLanding(n5, n2) || (n4 = BeastFlight.groundBelowForLanding(n5, n2)) <= n2 || !BeastFlight.clearForLanding(n5, n4)) continue;
                BeastFlight.putForLanding(object, n5, n2);
                BeastFlight.descendForLanding(object, n4);
                return true;
            }
        }
        BeastFlight.landForLanding(object);
        return true;
    }

    public static synchronized boolean validateLanding(Object object) {
        if (object == null) {
            return false;
        }
        BeastGroundRecovery.observe(object);
        if (BeastFlight.groundedForLanding(object)) {
            return false;
        }
        return BeastGroundRecovery.recover(object);
    }
}


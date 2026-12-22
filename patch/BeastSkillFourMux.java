/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.util.Random;
import patch.BeastControlPause;
import patch.BeastSkillEightCombat;
import patch.BeastSkillFiveCombat;
import patch.BeastSkillFourCombat;
import patch.BeastSkillSevenCombat;
import patch.BeastSkillSixCombat;
import patch.BeastSkillThreeCombat;
import patch.BeastUltimateHitKill;

public final class BeastSkillFourMux {
    private static final Random SPECIAL_CHOICE = new Random();

    private BeastSkillFourMux() {
    }

    public static void reset() {
        BeastSkillEightCombat.reset();
        BeastSkillSevenCombat.reset();
        BeastSkillSixCombat.reset();
        BeastSkillFiveCombat.reset();
        BeastSkillFourCombat.reset();
        BeastSkillThreeCombat.reset();
    }

    public static void onLightFinished() {
        BeastSkillEightCombat.onLightFinished();
        BeastSkillSevenCombat.onLightFinished();
        BeastSkillSixCombat.onLightFinished();
        BeastSkillFiveCombat.onLightFinished();
        BeastSkillFourCombat.onLightFinished();
        BeastSkillThreeCombat.onLightFinished();
    }

    public static boolean activeFor(Object object) {
        if (BeastSkillEightCombat.activeFor(object)) {
            return true;
        }
        return BeastSkillSevenCombat.activeFor(object) || BeastSkillSixCombat.activeFor(object) || BeastSkillFiveCombat.activeFor(object) || BeastSkillFourCombat.activeFor(object) || BeastSkillThreeCombat.activeFor(object);
    }

    public static boolean renderActive(Object object) {
        if (BeastControlPause.renderCurrent(object)) {
            return true;
        }
        if (BeastSkillEightCombat.isActive()) {
            return BeastSkillEightCombat.renderActive(object);
        }
        if (BeastSkillSevenCombat.isActive()) {
            return BeastSkillSevenCombat.renderActive(object);
        }
        if (BeastSkillSixCombat.isActive()) {
            return BeastSkillSixCombat.renderActive(object);
        }
        if (BeastSkillFiveCombat.isActive()) {
            return BeastSkillFiveCombat.renderActive(object);
        }
        if (BeastSkillFourCombat.isActive()) {
            return BeastSkillFourCombat.renderActive(object);
        }
        return BeastSkillThreeCombat.renderActive(object);
    }

    public static boolean tryStart(c_0 c_02, c_0 c_03, long l2) {
        if (BeastUltimateHitKill.activeFor(c_02)) {
            return true;
        }
        if (BeastSkillEightCombat.activeFor(c_02)) {
            return true;
        }
        if (BeastSkillEightCombat.tryStart(c_02, c_03, l2)) {
            return true;
        }
        if (BeastSkillSevenCombat.activeFor(c_02)) {
            return true;
        }
        if (BeastSkillSevenCombat.tryStart(c_02, c_03, l2)) {
            return true;
        }
        if (BeastSkillSixCombat.activeFor(c_02) || BeastSkillFiveCombat.activeFor(c_02)) {
            return true;
        }
        if (BeastSkillFourCombat.tryStart(c_02, c_03, l2)) {
            return true;
        }
        if (BeastSkillSixCombat.lightsForTest() >= 30 && BeastSkillFiveCombat.lightProgressForTest() >= 30 && (SPECIAL_CHOICE.nextInt() & 1) == 0) {
            if (BeastSkillSixCombat.tryStart(c_02, c_03, l2)) {
                return true;
            }
            if (BeastSkillFiveCombat.tryStart(c_02, c_03, l2)) {
                return true;
            }
            return BeastSkillThreeCombat.tryStart(c_02, c_03, l2);
        }
        if (BeastSkillFiveCombat.tryStart(c_02, c_03, l2)) {
            return true;
        }
        if (BeastSkillSixCombat.tryStart(c_02, c_03, l2)) {
            return true;
        }
        return BeastSkillThreeCombat.tryStart(c_02, c_03, l2);
    }
}


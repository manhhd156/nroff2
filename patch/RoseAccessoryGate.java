/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.lang.reflect.Field;
import patch.BlackRoseBoss;
import patch.BlackRoseIntroSupport;
import patch.RoseBossAura;

public final class RoseAccessoryGate {
    private RoseAccessoryGate() {
    }

    private static boolean auraWaitingIntro() {
        try {
            Field field = RoseBossAura.class.getDeclaredField("gateWaitIntro");
            field.setAccessible(true);
            return field.getBoolean(null);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static boolean canDrawBack(c_0 c_02) {
        if (c_02 == null || !BlackRoseBoss.hasRoseCostume(c_02)) {
            return false;
        }
        if (BlackRoseIntroSupport.isActive(c_02)) {
            return false;
        }
        return !RoseAccessoryGate.auraWaitingIntro();
    }
}


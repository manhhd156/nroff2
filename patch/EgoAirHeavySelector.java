/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import patch.DH23Access;
import patch.EgoAirMedium;
import patch.EgoFlight;
import patch.EgoLightCombat;

public final class EgoAirHeavySelector {
    private static c_0 lastOwner;
    private static int airStarts;
    private static int nextHeavyAt;
    private static long nextHeavyAllowed;

    private EgoAirHeavySelector() {
    }

    public static synchronized int mapStart(c_0 c_02, int n2) {
        if (n2 != 5 || EgoFlight.modeForTest() != 4) {
            return n2;
        }
        if (lastOwner != c_02) {
            lastOwner = c_02;
            airStarts = 0;
            nextHeavyAt = 4 + DH23Access.random(3);
            nextHeavyAllowed = 0L;
        }
        long l2 = System.currentTimeMillis();
        if (++airStarts >= nextHeavyAt && l2 >= nextHeavyAllowed) {
            airStarts = 0;
            nextHeavyAt = 4 + DH23Access.random(3);
            nextHeavyAllowed = l2 + 4000L;
            return 8;
        }
        return n2;
    }

    public static synchronized void cancelIfFar(c_0 c_02, c_0 c_03) {
        if (EgoLightCombat.currentMoveForTest() != 8) {
            return;
        }
        if (c_02 == null || c_03 == null || DH23Access.hp(c_03) <= 0L) {
            EgoLightCombat.reset();
            return;
        }
        int n2 = Math.abs(DH23Access.x(c_03) - DH23Access.x(c_02));
        int n3 = Math.abs(DH23Access.ypos(c_03) - DH23Access.ypos(c_02));
        if (n2 > 90 || n3 > 75) {
            EgoLightCombat.reset();
            if (EgoFlight.modeForTest() == 4) {
                EgoFlight.setDivePhase(3, System.currentTimeMillis());
            }
        }
    }

    public static synchronized void onFinish(c_0 c_02, c_0 c_03, long l2) {
        if (EgoLightCombat.currentMoveForTest() == 8) {
            if (EgoFlight.modeForTest() == 4) {
                EgoFlight.setDivePhase(4, l2);
            }
        } else {
            EgoAirMedium.onLightFinish(c_02, c_03, l2);
        }
    }

    static {
        nextHeavyAt = 4;
    }
}


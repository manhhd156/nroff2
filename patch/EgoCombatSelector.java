/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.util.Random;
import patch.DH23Access;
import patch.EgoDragonLightHit;
import patch.EgoHeavyCombat;
import patch.EgoIntro;
import patch.EgoKiSelector;
import patch.EgoLightCombat;
import patch.EgoMediumCombat;
import patch.EgoStoneCombat;

public final class EgoCombatSelector {
    private static final Random RANDOM = new Random();
    private static c_0 boss;
    private static int slot;
    private static int mediumAt;
    private static int heavyAt;
    private static int chosenLight;
    private static int previousLight;
    private static int repeatCount;

    private EgoCombatSelector() {
    }

    public static synchronized void reset() {
        boss = null;
        slot = 0;
        mediumAt = 4 + RANDOM.nextInt(3);
        heavyAt = 7 + RANDOM.nextInt(3);
        chosenLight = 0;
        previousLight = -1;
        repeatCount = 0;
    }

    private static int chooseLight() {
        int n2 = RANDOM.nextInt(5);
        if (repeatCount >= 2 && n2 == previousLight) {
            n2 = (previousLight + 1 + RANDOM.nextInt(4)) % 5;
        }
        if (n2 == previousLight) {
            ++repeatCount;
        } else {
            previousLight = n2;
            repeatCount = 1;
        }
        return n2;
    }

    public static synchronized void begin(c_0 c_02, c_0 c_03, long l2, boolean bl2) {
        int n2;
        if (bl2) {
            EgoLightCombat.begin(c_02, c_03, l2, true);
            return;
        }
        if (c_02 == null || c_03 == null) {
            return;
        }
        if (EgoLightCombat.active(c_02) || EgoMediumCombat.active(c_02) || EgoHeavyCombat.active(c_02)) {
            return;
        }
        if (DH23Access.hp(c_02) <= 0L || DH23Access.hp(c_03) <= 0L || EgoIntro.playing()) {
            return;
        }
        if (boss != c_02) {
            EgoCombatSelector.reset();
            boss = c_02;
        }
        if ((n2 = slot + 1) == mediumAt) {
            if (EgoMediumCombat.begin(c_02, c_03, l2)) {
                slot = n2;
                return;
            }
        } else if (n2 == heavyAt && EgoHeavyCombat.begin(c_02, c_03, l2)) {
            EgoCombatSelector.reset();
            boss = c_02;
            return;
        }
        chosenLight = EgoStoneCombat.overrideChosenMove(EgoKiSelector.maybeCharge(c_02, EgoDragonLightHit.mapChoice(EgoCombatSelector.chooseLight())));
        EgoLightCombat.begin(c_02, c_03, l2, false);
        if (EgoLightCombat.active(c_02)) {
            slot = EgoKiSelector.onStarted(c_02, n2);
        }
    }

    public static synchronized boolean endStandaloneLight(int n2, long l2) {
        int n3 = EgoLightCombat.currentMoveForTest();
        if (n3 == 0 && n2 == 1 || n3 == 1 && n2 == 2) {
            EgoLightCombat.reset();
            return true;
        }
        return false;
    }

    public static synchronized int mapLightStart(int n2) {
        if (n2 == 0 && EgoLightCombat.currentMoveForTest() < 0) {
            return chosenLight;
        }
        return n2;
    }

    public static boolean skipAutomaticMedium(c_0 c_02, c_0 c_03, long l2) {
        return false;
    }

    public static boolean skipAutomaticHeavy(c_0 c_02, c_0 c_03, long l2) {
        return false;
    }

    public static synchronized int slotForTest() {
        return slot;
    }

    public static synchronized int mediumSlotForTest() {
        return mediumAt;
    }

    public static synchronized int heavySlotForTest() {
        return heavyAt;
    }

    static {
        mediumAt = 5;
        heavyAt = 8;
        previousLight = -1;
    }
}


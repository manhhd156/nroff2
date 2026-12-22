/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.util.Random;
import patch.BrolyGiganticCharge362;
import patch.BrolyGiganticFury363;
import patch.BrolyGiganticHeave369;
import patch.BrolyGiganticImpact374;
import patch.BrolyLight214;

public final class BrolyHeaveChoice372 {
    private static final int REQUIRED_LIGHTS = 20;
    private static final long SHARED_COOLDOWN_MS = 35000L;
    private static final int CHOICE_COUNT = 3;
    private static final Random RANDOM = new Random();
    private static int lastSharedLight;
    private static long sharedCooldownUntil;

    private BrolyHeaveChoice372() {
    }

    public static synchronized void reset() {
        lastSharedLight = 0;
        sharedCooldownUntil = 0L;
    }

    private static void consumed(long l2) {
        lastSharedLight = BrolyLight214.completedCountForTest();
        sharedCooldownUntil = l2 + 35000L;
    }

    public static synchronized boolean flightMux(c_0 c_02, c_0 c_03, long l2, long l3, int n2) {
        if (BrolyGiganticImpact374.activeFor(c_02)) {
            return BrolyGiganticImpact374.flightMux(c_02, c_03, l2, l3, n2);
        }
        if (BrolyGiganticFury363.activeFor(c_02)) {
            return BrolyGiganticFury363.flightMux(c_02, c_03, l2, l3, n2);
        }
        if (BrolyGiganticHeave369.activeFor(c_02)) {
            return BrolyGiganticHeave369.flightMux(c_02, c_03, l2, l3, n2);
        }
        int n3 = BrolyLight214.completedCountForTest();
        if (n3 - lastSharedLight < 20 || l2 < sharedCooldownUntil) {
            return BrolyGiganticCharge362.flightMux(c_02, c_03, l2, l3, n2);
        }
        int n4 = RANDOM.nextInt(3);
        for (int i = 0; i < 3; ++i) {
            int n5 = (n4 + i) % 3;
            boolean bl2 = n5 == 0 ? BrolyGiganticFury363.flightMux(c_02, c_03, l2, l3, n2) : (n5 == 1 ? BrolyGiganticHeave369.flightMux(c_02, c_03, l2, l3, n2) : BrolyGiganticImpact374.flightMux(c_02, c_03, l2, l3, n2));
            if (!bl2) continue;
            BrolyHeaveChoice372.consumed(l2);
            return true;
        }
        return BrolyGiganticCharge362.flightMux(c_02, c_03, l2, l3, n2);
    }

    public static synchronized int lastSharedLightForTest() {
        return lastSharedLight;
    }

    public static synchronized long sharedCooldownUntilForTest() {
        return sharedCooldownUntil;
    }

    public static int requiredLightsForTest() {
        return 20;
    }

    public static long sharedCooldownMsForTest() {
        return 35000L;
    }

    public static int choicesForTest() {
        return 3;
    }

    public static int choiceAtForTest(int n2, int n3) {
        if (n2 < 0 || n2 >= 3 || n3 < 0 || n3 >= 3) {
            throw new IllegalArgumentException("invalid shared-choice index");
        }
        return (n2 + n3) % 3;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.util.Random;
import patch.BrolyZChase215;

public final class BrolyZSpecialChoice215 {
    public static final int NONE = -1;
    public static final int GROUND = 0;
    public static final int AERIAL = 1;
    private static final long COOLDOWN_MS = 30000L;
    private final Random random;
    private int consumedLights;
    private long nextReadyAt;
    private int pendingChoice = -1;

    public BrolyZSpecialChoice215(Random random) {
        if (random == null) {
            throw new IllegalArgumentException("random");
        }
        this.random = random;
    }

    public void reset() {
        this.consumedLights = 0;
        this.nextReadyAt = 0L;
        this.pendingChoice = -1;
    }

    public int offer(int n2, int n3, long l2, boolean bl2, int n4) {
        if (!BrolyZChase215.specialEligibleForTest(n2, this.consumedLights, n3, l2, this.nextReadyAt, bl2, n4)) {
            return -1;
        }
        if (this.pendingChoice == -1) {
            this.pendingChoice = BrolyZChase215.chooseAerialSpecial(this.random) ? 1 : 0;
        }
        return this.pendingChoice;
    }

    public boolean commit(int n2, int n3, long l2) {
        if (this.pendingChoice == -1 || n2 != this.pendingChoice) {
            return false;
        }
        this.consumedLights = n3;
        this.nextReadyAt = l2 + 30000L;
        this.pendingChoice = -1;
        return true;
    }

    public int consumedLightsForTest() {
        return this.consumedLights;
    }

    public long nextReadyAtForTest() {
        return this.nextReadyAt;
    }

    public int pendingChoiceForTest() {
        return this.pendingChoice;
    }
}


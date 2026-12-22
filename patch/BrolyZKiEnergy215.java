/*
 * Decompiled with CFR 0.152.
 */
package patch;

public final class BrolyZKiEnergy215 {
    private static final int MAX_KI = 700;
    private static final int INITIAL_KI = 100;
    private static final int PHYSICAL_CONTACT_GAIN = 25;
    private static final int TELEPORT_COST = 100;
    private static final int DASH_COST_PER_100MS = 2;
    private static int current = 100;

    private BrolyZKiEnergy215() {
    }

    public static synchronized int currentKi() {
        return current;
    }

    public static int maximumKi() {
        return 700;
    }

    public static synchronized void gain(int n2) {
        if (n2 <= 0) {
            return;
        }
        current += Math.min(n2, 700 - current);
    }

    public static synchronized void physicalContact() {
        BrolyZKiEnergy215.gain(25);
    }

    public static int physicalContactGainForTest() {
        return 25;
    }

    public static int teleportCost() {
        return 100;
    }

    public static int dashCostPer100ms() {
        return 2;
    }

    public static synchronized boolean spend(int n2) {
        if (n2 < 0 || n2 > current) {
            return false;
        }
        current -= n2;
        return true;
    }

    public static synchronized void reset() {
        current = 100;
    }
}


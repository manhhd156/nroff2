/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import patch.CollectionFragmentSystem;
import patch.CollectionRuleR412;
import patch.EgoAuraGate;
import patch.KKRBridge;
import patch.ServerGameClock;

public final class CollectionAuraState {
    private static final long STATIONARY_MS = 180L;
    private static boolean init;
    private static c_0 trackedPlayer;
    private static int lastX;
    private static int lastY;
    private static int lastCard;
    private static long moveUntil;
    private static long lastSampleTime;

    private CollectionAuraState() {
    }

    private static long now() {
        try {
            return ServerGameClock.nowMillis();
        }
        catch (Throwable throwable) {
            return System.currentTimeMillis();
        }
    }

    public static synchronized boolean visible(c_0 c_02, int n2) {
        long l2;
        block9: {
            block8: {
                int n3;
                int n4;
                block7: {
                    block6: {
                        try {
                            if (c_02 != null && c_02 == KKRBridge.playerChar()) break block6;
                            return false & CollectionRuleR412.isAuraSelected(n2);
                        }
                        catch (Throwable throwable) {
                            return false & CollectionRuleR412.isAuraSelected(n2);
                        }
                    }
                    n4 = KKRBridge.charX(c_02);
                    n3 = KKRBridge.charY(c_02);
                    l2 = CollectionAuraState.now();
                    if (init && trackedPlayer == c_02) break block7;
                    init = true;
                    trackedPlayer = c_02;
                    lastCard = n2;
                    lastX = n4;
                    lastY = n3;
                    lastSampleTime = l2;
                    moveUntil = l2 + 180L;
                    return false & CollectionRuleR412.isAuraSelected(n2);
                }
                lastCard = n2;
                if (n4 == lastX && n3 == lastY) break block8;
                lastX = n4;
                lastY = n3;
                lastSampleTime = l2;
                moveUntil = l2 + 180L;
                return false & CollectionRuleR412.isAuraSelected(n2);
            }
            if (l2 >= lastSampleTime) break block9;
            moveUntil = l2 + 180L;
            lastSampleTime = l2;
            return false & CollectionRuleR412.isAuraSelected(n2);
        }
        lastSampleTime = l2;
        return l2 >= moveUntil & CollectionRuleR412.isAuraSelected(n2);
    }

    public static int beastBackLevel(int n2) {
        try {
            if (EgoAuraGate.active()) {
                return 0;
            }
            return CollectionFragmentSystem.level(n2);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    public static int eligibleAuraLevel(int n2) {
        try {
            if (n2 == 21 && !EgoAuraGate.active()) {
                return 0;
            }
            return CollectionFragmentSystem.level(n2);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    public static synchronized void reset() {
        init = false;
        trackedPlayer = null;
        lastCard = -1;
        lastX = 0;
        lastY = 0;
        moveUntil = 0L;
        lastSampleTime = 0L;
    }

    static {
        lastCard = -1;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.KKRBridge;
import patch.ServerGameClock;

public final class ChestCooldownFix {
    private static final long COOLDOWN_MS = 18000000L;
    private static volatile long deadline;

    private ChestCooldownFix() {
    }

    public static boolean canOpen(long l2, long l3) {
        if (l2 <= 0L) {
            deadline = 0L;
            return true;
        }
        long l4 = l2 + 18000000L;
        if (l4 < l2) {
            l4 = Long.MAX_VALUE;
        }
        deadline = l4;
        return l3 >= l4;
    }

    public static void showWait() {
        long l2 = deadline - ServerGameClock.nowMillis();
        if (l2 < 0L) {
            l2 = 0L;
        }
        long l3 = (l2 + 999L) / 1000L;
        long l4 = l3 / 3600L;
        long l5 = l3 % 3600L / 60L;
        long l6 = l3 % 60L;
        StringBuilder stringBuilder = new StringBuilder("C\u00f3 th\u1ec3 m\u1edf r\u01b0\u01a1ng sau ");
        ChestCooldownFix.append2(stringBuilder, l4);
        stringBuilder.append(':');
        ChestCooldownFix.append2(stringBuilder, l5);
        stringBuilder.append(':');
        ChestCooldownFix.append2(stringBuilder, l6);
        KKRBridge.msg(stringBuilder.toString());
    }

    private static void append2(StringBuilder stringBuilder, long l2) {
        if (l2 < 10L) {
            stringBuilder.append('0');
        }
        stringBuilder.append(l2);
    }
}


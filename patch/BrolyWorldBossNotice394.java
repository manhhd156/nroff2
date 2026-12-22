/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import patch.BrolyState393;
import patch.BrolyWorldBoss214;
import patch.GokuMuiWorldBoss;

public final class BrolyWorldBossNotice394 {
    private static final String NAME = "Broly DBS";
    private static final int NATIVE_HEAD = 291;

    private BrolyWorldBossNotice394() {
    }

    private static long respawnAt() {
        try {
            Field field = BrolyWorldBoss214.class.getDeclaredField("respawnAt");
            field.setAccessible(true);
            return field.getLong(null);
        }
        catch (Throwable throwable) {
            return 0L;
        }
    }

    private static String remaining(long l2) {
        long l3 = l2 - System.currentTimeMillis();
        if (l3 <= 0L) {
            return "\u0111\u00e3 h\u1ed3i sinh";
        }
        long l4 = (l3 + 999L) / 1000L;
        long l5 = l4 / 60L;
        long l6 = l4 % 60L;
        return "h\u1ed3i sinh sau " + l5 + "p" + (l6 < 10L ? "0" : "") + l6 + "s";
    }

    public static String appendAfterMui(String string) {
        String string2;
        String string3 = GokuMuiWorldBoss.append(string);
        if (string3 == null) {
            string3 = "";
        }
        try {
            BrolyState393.beforeTick();
            string2 = BrolyWorldBoss214.isDefeated() ? BrolyWorldBossNotice394.remaining(BrolyWorldBossNotice394.respawnAt()) : (BrolyWorldBoss214.actorForHud() != null ? "\u0111ang chi\u1ebfn \u0111\u1ea5u \u1edf H\u00e0nh tinh Vampa" : (BrolyWorldBoss214.hasEverSpawned() ? "\u0111ang \u1edf H\u00e0nh tinh Vampa" : "H\u00e0nh tinh Vampa (map 214)"));
        }
        catch (Throwable throwable) {
            string2 = "H\u00e0nh tinh Vampa (map 214)";
        }
        return string3 + "\n" + NAME + " - " + string2;
    }

    public static int muiOrBrolyNativeHead(String string) {
        if (string != null && string.startsWith(NAME)) {
            return 291;
        }
        return GokuMuiWorldBoss.headPart(string);
    }
}


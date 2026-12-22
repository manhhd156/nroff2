/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.BillVegetaEgoSave;
import patch.DH23Access;
import patch.WorldBossNativeClock;

public final class BossNativeStatusBridge {
    private static Method load;
    private static Field known;
    private static Field alive;
    private static Field zone;
    private static Field respawnAt;

    private BossNativeStatusBridge() {
    }

    private static void resolve() throws Exception {
        if (load != null) {
            return;
        }
        Class<BillVegetaEgoSave> clazz = BillVegetaEgoSave.class;
        load = clazz.getDeclaredMethod("load", new Class[0]);
        load.setAccessible(true);
        known = clazz.getDeclaredField("known");
        known.setAccessible(true);
        alive = clazz.getDeclaredField("alive");
        alive.setAccessible(true);
        zone = clazz.getDeclaredField("zone");
        zone.setAccessible(true);
        respawnAt = clazz.getDeclaredField("respawnAt");
        respawnAt.setAccessible(true);
    }

    public static String append(String string) {
        if (string == null) {
            string = "";
        }
        try {
            String string2;
            if (DH23Access.player() == null) {
                return string;
            }
            BossNativeStatusBridge.resolve();
            load.invoke(null, new Object[0]);
            if (!known.getBoolean(null)) {
                string2 = "ch\u01b0a th\u00e1ch \u0111\u1ea5u";
            } else if (alive.getBoolean(null)) {
                int n2 = zone.getInt(null);
                string2 = "\u0111ang chi\u1ebfn \u0111\u1ea5u \u1edf khu " + n2;
            } else {
                long l2;
                long l3 = respawnAt.getLong(null);
                if (l3 > (l2 = WorldBossNativeClock.nowMillis())) {
                    long l4 = (l3 - l2 + 999L) / 1000L;
                    long l5 = l4 / 60L;
                    long l6 = l4 % 60L;
                    string2 = "h\u1ed3i sinh sau " + l5 + "p " + (l6 < 10L ? "0" : "") + l6 + "s";
                } else {
                    string2 = "\u0111\u00e3 h\u1ed3i sinh - n\u00f3i chuy\u1ec7n v\u1edbi Bill";
                }
            }
            return string + "\nVegeta Ultra Ego - " + string2;
        }
        catch (Throwable throwable) {
            return string;
        }
    }
}


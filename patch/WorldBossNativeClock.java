/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.af;
import java.lang.reflect.Field;
import patch.ServerGameClock;

public final class WorldBossNativeClock {
    private static Field deltaField;
    private static boolean deltaResolved;

    private WorldBossNativeClock() {
    }

    private static long nativeDelta() {
        try {
            if (!deltaResolved) {
                deltaResolved = true;
                Field[] fieldArray = Class.forName("a.am").getFields();
                for (int i = 0; i < fieldArray.length; ++i) {
                    Field field = fieldArray[i];
                    if (!"Z".equals(field.getName()) || field.getType() != Long.TYPE) continue;
                    deltaField = field;
                    break;
                }
            }
            if (deltaField != null) {
                return deltaField.getLong(null);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return 0L;
    }

    public static long nowMillis() {
        try {
            return af.a() - WorldBossNativeClock.nativeDelta();
        }
        catch (Throwable throwable) {
            return ServerGameClock.nowMillis();
        }
    }
}


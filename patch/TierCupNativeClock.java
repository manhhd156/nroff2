/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.af;
import java.lang.reflect.Field;
import java.util.Calendar;
import java.util.Date;
import patch.ServerGameClock;

public final class TierCupNativeClock {
    private static final long VN_OFFSET_MS = 25200000L;
    private static Field deltaField;
    private static boolean deltaResolved;

    private TierCupNativeClock() {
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

    public static Calendar now() {
        long l2;
        try {
            l2 = af.a() - TierCupNativeClock.nativeDelta();
        }
        catch (Throwable throwable) {
            l2 = ServerGameClock.nowMillis();
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(l2 + 25200000L));
        return calendar;
    }

    public static long slotCode() {
        Calendar calendar = TierCupNativeClock.now();
        long l2 = calendar.get(1);
        long l3 = calendar.get(6);
        long l4 = calendar.get(11);
        return l2 * 100000L + l3 * 100L + l4;
    }
}


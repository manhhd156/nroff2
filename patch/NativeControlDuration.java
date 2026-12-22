/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.lang.reflect.Field;

public final class NativeControlDuration {
    private NativeControlDuration() {
    }

    private static int skillPoint(c_0 c_02) {
        if (c_02 == null) {
            return 1;
        }
        try {
            for (Field field : c_02.getClass().getFields()) {
                if (!"a".equals(field.getName()) || !"a.aK".equals(field.getType().getName())) continue;
                Object object = field.get(c_02);
                if (object == null) {
                    return 1;
                }
                int n2 = object.getClass().getField("og").getInt(object);
                return Math.max(1, Math.min(7, n2));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return 1;
    }

    static long millisForLevel(int n2, int n3) {
        int n4 = Math.max(1, Math.min(7, n3));
        switch (n2) {
            case 1: {
                return ((long)n4 + 2L) * 1000L;
            }
            case 2: {
                return ((long)n4 + 1L) * 500L;
            }
            case 3: {
                return ((long)n4 + 4L) * 1000L;
            }
            case 4: {
                return (long)n4 * 5000L;
            }
        }
        return 0L;
    }

    public static long millis(c_0 c_02, int n2) {
        return NativeControlDuration.millisForLevel(n2, NativeControlDuration.skillPoint(c_02));
    }
}


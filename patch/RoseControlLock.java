/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;

public final class RoseControlLock {
    private static Class cls;
    private static Field fAi;
    private static Field fAk;
    private static Field fAl;
    private static Field fAc;
    private static Field fBi;
    private static Object bound;
    private static long pauseStarted;
    private static long pausedTotal;
    private static long frozenNow;
    private static long lastReal;

    private RoseControlLock() {
    }

    private static Field field(Class clazz, String string, Class clazz2) throws Exception {
        Field field;
        int n2;
        Field[] fieldArray = clazz.getFields();
        for (n2 = 0; n2 < fieldArray.length; ++n2) {
            field = fieldArray[n2];
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            field.setAccessible(true);
            return field;
        }
        fieldArray = clazz.getDeclaredFields();
        for (n2 = 0; n2 < fieldArray.length; ++n2) {
            field = fieldArray[n2];
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            field.setAccessible(true);
            return field;
        }
        throw new NoSuchFieldException(string + ":" + clazz2);
    }

    private static void bind(Object object) throws Exception {
        Class<?> clazz = object.getClass();
        if (cls == clazz && fAi != null) {
            return;
        }
        cls = clazz;
        fAi = RoseControlLock.field(clazz, "ai", Boolean.TYPE);
        fAk = RoseControlLock.field(clazz, "ak", Boolean.TYPE);
        fAl = RoseControlLock.field(clazz, "al", Boolean.TYPE);
        fAc = RoseControlLock.field(clazz, "ac", Boolean.TYPE);
        fBi = RoseControlLock.field(clazz, "bi", Integer.TYPE);
    }

    public static boolean active(Object object) {
        if (object == null) {
            return false;
        }
        try {
            RoseControlLock.bind(object);
            return fAi.getBoolean(object) || fAk.getBoolean(object) || fAl.getBoolean(object) || fAc.getBoolean(object) || fBi.getInt(object) != 0;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized long effectiveNow(Object object, long l2) {
        if (object == null) {
            RoseControlLock.reset();
            return l2;
        }
        if (bound != object || lastReal != 0L && l2 < lastReal) {
            bound = object;
            pauseStarted = 0L;
            pausedTotal = 0L;
            frozenNow = l2;
        }
        lastReal = l2;
        if (RoseControlLock.active(object)) {
            if (pauseStarted == 0L) {
                pauseStarted = l2;
                frozenNow = l2 - pausedTotal;
            }
            return frozenNow;
        }
        if (pauseStarted != 0L) {
            long l3 = l2 - pauseStarted;
            if (l3 > 0L) {
                pausedTotal += l3;
            }
            pauseStarted = 0L;
        }
        return l2 - pausedTotal;
    }

    public static synchronized void reset() {
        bound = null;
        pauseStarted = 0L;
        pausedTotal = 0L;
        frozenNow = 0L;
        lastReal = 0L;
    }
}


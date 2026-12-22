/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ax_0;
import a.c_0;
import java.lang.reflect.Field;

public final class TierCupNativeRecovery {
    private static c_0 actor;
    private static int beans;
    private static int beanLevel;
    private static long lastUse;
    private static final int[] HEAL;
    private static final long BEAN_COOLDOWN_MS = Long.MIN_VALUE;
    private static final int MAX_USES = 10;

    private TierCupNativeRecovery() {
    }

    public static synchronized boolean tick(c_0 c_02, long l2) {
        boolean bl2;
        if (c_02 == null) {
            return false;
        }
        if (actor != c_02) {
            actor = c_02;
            beans = 10;
            beanLevel = TierCupNativeRecovery.levelFor(Math.max(1L, TierCupNativeRecovery.maxHp(c_02)));
            lastUse = 0L;
        }
        if (beans <= 0) {
            return false;
        }
        long l3 = TierCupNativeRecovery.hp(c_02);
        long l4 = Math.max(1L, TierCupNativeRecovery.maxHp(c_02));
        long l5 = TierCupNativeRecovery.ki(c_02);
        long l6 = Math.max(1L, TierCupNativeRecovery.maxKi(c_02));
        boolean bl3 = bl2 = l3 * 100L <= l4 * 20L || l5 * 100L <= l6 * 20L;
        if (!bl2) {
            return false;
        }
        if (lastUse != 0L && l2 - lastUse < Long.MIN_VALUE) {
            return false;
        }
        lastUse = l2;
        --beans;
        long l7 = HEAL[Math.max(1, Math.min(10, beanLevel))];
        long l8 = Math.min(l7, Math.max(1L, l4 / 2L));
        long l9 = Math.min(l7, Math.max(1L, l6 / 2L));
        TierCupNativeRecovery.setLong(c_02, "c", Math.min(l4, l3 + l8));
        TierCupNativeRecovery.setLong(c_02, "b", Math.min(l6, l5 + l9));
        try {
            ax_0.a(11, c_02, 5);
            ax_0.a(104, c_02, 4);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    public static synchronized void reset() {
        actor = null;
        beans = 0;
        beanLevel = 1;
        lastUse = 0L;
    }

    private static int levelFor(long l2) {
        for (int i = 1; i <= 10; ++i) {
            if ((long)HEAL[i] < l2) continue;
            return i;
        }
        return 10;
    }

    private static long hp(Object object) {
        return TierCupNativeRecovery.getLong(object, "c", 0L);
    }

    private static long maxHp(Object object) {
        return TierCupNativeRecovery.getLong(object, "d", 1L);
    }

    private static long ki(Object object) {
        return TierCupNativeRecovery.getLong(object, "b", 0L);
    }

    private static long maxKi(Object object) {
        return TierCupNativeRecovery.getLong(object, "e", 1L);
    }

    private static Field f(Object object, String string, Class<?> clazz) throws Exception {
        for (Class<?> clazz2 = object.getClass(); clazz2 != null; clazz2 = clazz2.getSuperclass()) {
            Field[] fieldArray = clazz2.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!string.equals(field.getName()) || field.getType() != clazz) continue;
                field.setAccessible(true);
                return field;
            }
        }
        throw new NoSuchFieldException(string + ":" + clazz.getName());
    }

    private static long getLong(Object object, String string, long l2) {
        try {
            return TierCupNativeRecovery.f(object, string, Long.TYPE).getLong(object);
        }
        catch (Throwable throwable) {
            return l2;
        }
    }

    private static void setLong(Object object, String string, long l2) {
        try {
            TierCupNativeRecovery.f(object, string, Long.TYPE).setLong(object, l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        HEAL = new int[]{0, 100, 500, 2000, 4000, 8000, 16000, 32000, 64000, 128000, 256000};
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.c_0;
import java.lang.reflect.Field;
import patch.DH23Access;
import patch.EgoFlight;

public final class BeastKnockback {
    private static final int DISTANCE = 150;
    private static final int FLIGHT_MS = 270;
    private static final int STUN_TAIL_MS = 150;
    private static Object victim;
    private static int startX;
    private static int endX;
    private static long startedAt;
    private static Field stunUntil;

    private BeastKnockback() {
    }

    private static int get(Object object, String string) {
        if (object == null) {
            return 0;
        }
        try {
            return object.getClass().getField(string).getInt(object);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static long hp(Object object) {
        if (object == null) {
            return 0L;
        }
        try {
            return DH23Access.hp((c_0)object);
        }
        catch (Throwable throwable) {
            return 0L;
        }
    }

    private static void nativeSetX(Object object, int n2) {
        try {
            EgoFlight.put((c_0)object, n2, BeastKnockback.get(object, "q"));
        }
        catch (Throwable throwable) {
            try {
                object.getClass().getField("p").setInt(object, n2);
                object.getClass().getField("g").setInt(object, n2);
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
        }
    }

    private static void holdNativeStun(long l2) {
        if (victim == null || BeastKnockback.hp(victim) <= 0L) {
            return;
        }
        try {
            if (stunUntil == null) {
                stunUntil = Class.forName("a.c").getDeclaredField("blackRoseStunUntil");
                stunUntil.setAccessible(true);
            }
            long l3 = stunUntil.getLong(victim);
            ((c_0)victim).blackRoseSpecialStunPulse();
            long l4 = System.currentTimeMillis() + Math.max(0L, l2) + 150L;
            stunUntil.setLong(victim, Math.max(l3, l4));
        }
        catch (Throwable throwable) {
            try {
                ((c_0)victim).blackRoseSpecialStunPulse();
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
        }
    }

    public static synchronized void start(Object object, int n2) {
        BeastKnockback.startAt(object, n2, System.currentTimeMillis());
    }

    public static synchronized void startAt(Object object, int n2, long l2) {
        if (object == null || BeastKnockback.hp(object) <= 0L) {
            return;
        }
        victim = object;
        startX = BeastKnockback.get(object, "p");
        int n3 = ba.pM;
        int n4 = startX + (n2 < 0 ? -150 : 150);
        endX = n3 > 80 ? Math.max(34, Math.min(n3 - 34, n4)) : n4;
        startedAt = l2;
        BeastKnockback.holdNativeStun(270L);
    }

    public static synchronized void tick() {
        BeastKnockback.tickAt(System.currentTimeMillis());
    }

    public static synchronized void tickAt(long l2) {
        if (victim == null) {
            return;
        }
        if (BeastKnockback.hp(victim) <= 0L) {
            victim = null;
            return;
        }
        long l3 = Math.max(0L, Math.min(270L, l2 - startedAt));
        int n2 = startX + (int)((long)(endX - startX) * l3 / 270L);
        BeastKnockback.nativeSetX(victim, n2);
        BeastKnockback.holdNativeStun(270L - l3);
        if (l3 >= 270L) {
            victim = null;
        }
    }

    public static synchronized boolean activeForTest() {
        return victim != null;
    }

    public static synchronized int targetXForTest() {
        return endX;
    }

    public static synchronized long startedAtForTest() {
        return startedAt;
    }

    public static synchronized void reset() {
        victim = null;
    }
}


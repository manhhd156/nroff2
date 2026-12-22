/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.c_0;
import java.lang.reflect.Field;
import patch.DH23Access;

public final class BrolyKnockback214 {
    private static final int MAP = 214;
    private static final int LINE_MS = 320;
    private static final int ARC_MS = 480;
    private static final int ARC_HEIGHT = 42;
    private static final int STUN_TAIL_MS = 180;
    private static c_0 victim;
    private static int startX;
    private static int startY;
    private static int endX;
    private static boolean arc;
    private static long beganAt;
    private static int duration;
    private static Field anchorX;
    private static Field anchorY;
    private static Field stunUntil;

    private BrolyKnockback214() {
    }

    public static synchronized void reset() {
        victim = null;
        beganAt = 0L;
        duration = 0;
        arc = false;
    }

    public static synchronized boolean activeForTest() {
        return victim != null;
    }

    public static synchronized int targetXForTest() {
        return endX;
    }

    private static void writePosition(c_0 c_02, int n2, int n3) {
        DH23Access.setX(c_02, n2);
        DH23Access.setY(c_02, n3);
        try {
            if (anchorX == null || anchorY == null) {
                for (Field field : c_0.class.getDeclaredFields()) {
                    if (field.getType() != Integer.TYPE) continue;
                    if ("g".equals(field.getName())) {
                        field.setAccessible(true);
                        anchorX = field;
                        continue;
                    }
                    if (!"h".equals(field.getName())) continue;
                    field.setAccessible(true);
                    anchorY = field;
                }
            }
            if (anchorX != null) {
                anchorX.setInt(c_02, n2);
            }
            if (anchorY != null) {
                anchorY.setInt(c_02, n3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void holdStun(long l2, long l3) {
        if (victim == null || !DH23Access.alive(victim) || DH23Access.hp(victim) <= 0L) {
            return;
        }
        try {
            victim.blackRoseSpecialStunPulse();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (stunUntil == null) {
                stunUntil = c_0.class.getDeclaredField("blackRoseStunUntil");
                stunUntil.setAccessible(true);
            }
            long l4 = stunUntil.getLong(victim);
            stunUntil.setLong(victim, Math.max(l4, l2 + l3 + 180L));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void start(c_0 c_02, int n2, int n3, boolean bl2, long l2) {
        if (ba.pU != 214 || c_02 == null || !DH23Access.alive(c_02) || DH23Access.hp(c_02) <= 0L) {
            return;
        }
        victim = c_02;
        startX = DH23Access.x(c_02);
        startY = DH23Access.ypos(c_02);
        int n4 = startX + (n2 < 0 ? -1 : 1) * n3;
        endX = ba.pM > 80 ? Math.max(34, Math.min(ba.pM - 34, n4)) : n4;
        arc = bl2;
        beganAt = l2;
        duration = bl2 ? 480 : 320;
        BrolyKnockback214.holdStun(l2, duration);
    }

    private static int yAt(long l2) {
        if (!arc) {
            return startY;
        }
        double d2 = (double)l2 / (double)duration;
        double d3 = 168.0 * d2 * (1.0 - d2);
        return Math.max(72, startY - (int)Math.round(d3));
    }

    public static synchronized void tick(long l2) {
        if (victim == null) {
            return;
        }
        if (ba.pU != 214 || !DH23Access.alive(victim) || DH23Access.hp(victim) <= 0L) {
            BrolyKnockback214.reset();
            return;
        }
        long l3 = Math.max(0L, Math.min((long)duration, l2 - beganAt));
        int n2 = startX + (int)((long)(endX - startX) * l3 / (long)duration);
        int n3 = BrolyKnockback214.yAt(l3);
        BrolyKnockback214.writePosition(victim, n2, n3);
        BrolyKnockback214.holdStun(l2, (long)duration - l3);
        if (l3 >= (long)duration) {
            victim = null;
        }
    }

    public static int lineDurationForTest() {
        return 320;
    }

    public static int arcDurationForTest() {
        return 480;
    }

    public static int arcHeightForTest() {
        return 42;
    }
}


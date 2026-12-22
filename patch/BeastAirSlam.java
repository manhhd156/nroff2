/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.c_0;
import java.lang.reflect.Field;
import patch.DH23Access;
import patch.EgoFlight;

public final class BeastAirSlam {
    private static final int MAX_SIDE_SEARCH = 120;
    private static Object victim;
    private static int fromX;
    private static int fromY;
    private static int landX;
    private static int landY;
    private static long began;
    private static boolean landed;
    private static Field stunUntil;

    private BeastAirSlam() {
    }

    private static int get(Object object, String string) {
        try {
            return object.getClass().getField(string).getInt(object);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static long hp(Object object) {
        try {
            return DH23Access.hp((c_0)object);
        }
        catch (Throwable throwable) {
            return 0L;
        }
    }

    private static boolean solid(int n2, int n3) {
        if (n2 < 0 || n2 >= ba.pM || n3 < 0 || n3 >= ba.pN) {
            return true;
        }
        try {
            return ba.c(n2, n3, 2);
        }
        catch (Throwable throwable) {
            return true;
        }
    }

    private static boolean standable(int n2, int n3) {
        if (n2 < 35 || n2 >= ba.pM - 35 || n3 < 68 || n3 > ba.pN - 72) {
            return false;
        }
        if (!BeastAirSlam.solid(n2 - 6, n3 + 2) || !BeastAirSlam.solid(n2 + 6, n3 + 2)) {
            return false;
        }
        for (int i = -8; i <= 8; i += 8) {
            for (int j = 3; j <= 63; j += 6) {
                if (!BeastAirSlam.solid(n2 + i, n3 - j)) continue;
                return false;
            }
        }
        return !BeastAirSlam.solid(n2, n3);
    }

    private static int floorAt(int n2, int n3) {
        int n4;
        for (int i = n4 = Math.max(68, n3); i <= ba.pN - 72; ++i) {
            if (!BeastAirSlam.standable(n2, i)) continue;
            return i;
        }
        return -1;
    }

    private static void place(int n2, int n3) {
        if (victim == null) {
            return;
        }
        try {
            EgoFlight.put((c_0)victim, n2, n3);
        }
        catch (Throwable throwable) {
            try {
                victim.getClass().getField("p").setInt(victim, n2);
                victim.getClass().getField("g").setInt(victim, n2);
                victim.getClass().getField("q").setInt(victim, n3);
                victim.getClass().getField("h").setInt(victim, n3);
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
        }
    }

    public static synchronized void holdFor(long l2) {
        if (victim == null || BeastAirSlam.hp(victim) <= 0L) {
            return;
        }
        try {
            if (stunUntil == null) {
                stunUntil = c_0.class.getDeclaredField("blackRoseStunUntil");
                stunUntil.setAccessible(true);
            }
            long l3 = stunUntil.getLong(victim);
            ((c_0)victim).blackRoseSpecialStunPulse();
            long l4 = System.currentTimeMillis() + Math.max(0L, l2);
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

    public static synchronized boolean startAt(Object object, long l2) {
        if (object == null || BeastAirSlam.hp(object) <= 0L) {
            return false;
        }
        int n2 = BeastAirSlam.get(object, "p");
        int n3 = BeastAirSlam.get(object, "q");
        int n4 = n2;
        int n5 = BeastAirSlam.floorAt(n2, n3);
        if (n5 < 0) {
            for (int i = 12; i <= 120 && n5 < 0; i += 12) {
                int n6 = BeastAirSlam.floorAt(n2 + i, n3);
                int n7 = BeastAirSlam.floorAt(n2 - i, n3);
                if (n6 >= 0) {
                    n4 = n2 + i;
                    n5 = n6;
                    continue;
                }
                if (n7 < 0) continue;
                n4 = n2 - i;
                n5 = n7;
            }
        }
        if (n5 < 0) {
            return false;
        }
        victim = object;
        fromX = n2;
        fromY = n3;
        landX = n4;
        landY = n5;
        began = l2;
        landed = n3 >= n5 && n2 == n4;
        BeastAirSlam.holdFor(650L);
        return true;
    }

    public static synchronized void tickAt(long l2) {
        if (victim == null || landed) {
            return;
        }
        if (BeastAirSlam.hp(victim) <= 0L) {
            BeastAirSlam.reset();
            return;
        }
        long l3 = Math.max(0L, Math.min(5000L, l2 - began));
        long l4 = 300L * l3 / 1000L + 800L * l3 * l3 / 1000000L;
        int n2 = (int)Math.min((long)landY, (long)fromY + l4);
        int n3 = landY == fromY ? landX : fromX + (int)((long)(landX - fromX) * (long)(n2 - fromY) / (long)(landY - fromY));
        BeastAirSlam.place(n3, n2);
        if (n2 >= landY) {
            BeastAirSlam.place(landX, landY);
            landed = true;
            BeastAirSlam.holdFor(600L);
        } else {
            BeastAirSlam.holdFor(300L);
        }
    }

    public static synchronized boolean active() {
        return victim != null;
    }

    public static synchronized boolean landed() {
        return victim != null && landed;
    }

    public static synchronized int landingXForTest() {
        return landX;
    }

    public static synchronized int landingYForTest() {
        return landY;
    }

    public static synchronized void reset() {
        victim = null;
        landed = false;
    }
}


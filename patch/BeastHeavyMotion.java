/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.c_0;
import java.lang.reflect.Field;
import patch.BeastHeavyFinishDamage;
import patch.DH23Access;
import patch.EgoFlight;

public final class BeastHeavyMotion {
    private static final int NONE = 0;
    private static final int LAUNCH = 1;
    private static final int CARRY = 2;
    private static final int MAX_DISTANCE = 200;
    private static final int STUN_TAIL_MS = 320;
    private static Object victim;
    private static int mode;
    private static int fromX;
    private static int fromY;
    private static int landX;
    private static int landY;
    private static int arc;
    private static int duration;
    private static int carryX;
    private static int direction;
    private static Object holder;
    private static int holderX;
    private static int holderGroundY;
    private static long holdBegan;
    private static long releaseBegan;
    private static boolean released;
    private static long begun;
    private static Field stunField;

    private BeastHeavyMotion() {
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
        try {
            return DH23Access.hp((c_0)object);
        }
        catch (Throwable throwable) {
            return 0L;
        }
    }

    private static int clamp(int n2, int n3, int n4) {
        return Math.max(n3, Math.min(n4, n2));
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
        if (!BeastHeavyMotion.solid(n2 - 6, n3 + 2) || !BeastHeavyMotion.solid(n2 + 6, n3 + 2)) {
            return false;
        }
        for (int i = -8; i <= 8; i += 8) {
            for (int j = 3; j <= 63; j += 6) {
                if (!BeastHeavyMotion.solid(n2 + i, n3 - j)) continue;
                return false;
            }
        }
        return !BeastHeavyMotion.solid(n2, n3);
    }

    private static int floorAt(int n2, int n3) {
        for (int i = Math.max(68, n3 - 110); i <= ba.pN - 72; ++i) {
            if (!BeastHeavyMotion.standable(n2, i)) continue;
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

    private static void placeHolder(int n2, int n3) {
        if (holder == null) {
            return;
        }
        try {
            EgoFlight.put((c_0)holder, n2, n3);
        }
        catch (Throwable throwable) {
            try {
                holder.getClass().getField("p").setInt(holder, n2);
                holder.getClass().getField("g").setInt(holder, n2);
                holder.getClass().getField("q").setInt(holder, n3);
                holder.getClass().getField("h").setInt(holder, n3);
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
        }
    }

    private static void hold(long l2) {
        if (victim == null || BeastHeavyMotion.hp(victim) <= 0L) {
            return;
        }
        try {
            c_0 c_02 = (c_0)victim;
            c_02.blackRoseSpecialStunPulse();
            if (stunField == null) {
                stunField = c_0.class.getDeclaredField("blackRoseStunUntil");
                stunField.setAccessible(true);
            }
            long l3 = stunField.getLong(c_02);
            long l4 = System.currentTimeMillis() + Math.max(0L, l2);
            stunField.setLong(c_02, Math.max(l3, l4));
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

    public static synchronized void beginCarry(Object object, Object object2, int n2, long l2) {
        if (object == null || object2 == null || BeastHeavyMotion.hp(object2) <= 0L || BeastHeavyMotion.hp(object) <= 0L) {
            return;
        }
        holder = object;
        holderX = BeastHeavyMotion.get(object, "p");
        holderGroundY = BeastHeavyMotion.get(object, "q");
        holdBegan = l2;
        releaseBegan = 0L;
        released = false;
        victim = object2;
        mode = 2;
        direction = n2 < 0 ? -1 : 1;
        fromX = BeastHeavyMotion.get(object2, "p");
        fromY = BeastHeavyMotion.get(object2, "q");
        carryX = BeastHeavyMotion.clamp(holderX + direction * 20, 35, Math.max(35, ba.pM - 35));
        begun = l2;
        BeastHeavyMotion.hold(3000L);
    }

    public static synchronized void releaseCarry(long l2) {
        if (holder == null || released) {
            return;
        }
        released = true;
        BeastHeavyFinishDamage.apply(victim);
        releaseBegan = l2;
    }

    public static synchronized boolean launch(Object object, int n2, int n3, int n4, int n5, long l2) {
        if (object == null || BeastHeavyMotion.hp(object) <= 0L) {
            return false;
        }
        int n6 = BeastHeavyMotion.get(object, "p");
        int n7 = BeastHeavyMotion.get(object, "q");
        int n8 = n2 < 0 ? -1 : 1;
        int n9 = BeastHeavyMotion.clamp(n6 + n8 * BeastHeavyMotion.clamp(n3, 0, 200), 35, Math.max(35, ba.pM - 35));
        int n10 = -1;
        int n11 = -1;
        block0: for (int i = 0; i <= 200 && n11 < 0; i += 10) {
            for (int j = 0; j < (i == 0 ? 1 : 2); ++j) {
                int n12;
                int n13 = n9 + (j == 0 ? i : -i);
                if (n13 < 35 || n13 >= ba.pM - 35 || Math.abs(n13 - n6) > 200 || (n12 = BeastHeavyMotion.floorAt(n13, n7)) < 0) continue;
                n10 = n13;
                n11 = n12;
                continue block0;
            }
        }
        if (n11 < 0) {
            if (!BeastHeavyMotion.standable(n6, n7)) {
                return false;
            }
            n10 = n6;
            n11 = n7;
        }
        victim = object;
        mode = 1;
        fromX = n6;
        fromY = n7;
        landX = n10;
        landY = n11;
        arc = BeastHeavyMotion.clamp(n4, 0, 140);
        duration = BeastHeavyMotion.clamp(n5, 180, 900);
        begun = l2;
        BeastHeavyMotion.hold(duration + 320);
        return true;
    }

    public static synchronized void tickAt(long l2) {
        long l3;
        int n2;
        long l4;
        if (holder != null) {
            l4 = Math.max(0L, l2 - holdBegan);
            if (!released) {
                n2 = (int)(50L * Math.max(0L, Math.min(350L, l4 - 1100L)) / 350L);
            } else {
                l3 = Math.max(0L, Math.min(450L, l2 - releaseBegan));
                n2 = 50 - (int)(50L * l3 / 450L);
            }
            BeastHeavyMotion.placeHolder(holderX, holderGroundY - n2);
            if (released && l2 - releaseBegan >= 450L) {
                holder = null;
            }
        }
        if (mode == 0 || victim == null) {
            return;
        }
        if (BeastHeavyMotion.hp(victim) <= 0L) {
            BeastHeavyMotion.reset();
            return;
        }
        l4 = Math.max(0L, l2 - begun);
        if (mode == 2) {
            n2 = fromX + (int)((long)(carryX - fromX) * Math.min(l4, 220L) / 220L);
            l3 = Math.max(0L, Math.min(350L, l4 - 1100L));
            int n3 = fromY - (int)(66L * l3 / 350L);
            BeastHeavyMotion.place(n2, n3);
            BeastHeavyMotion.hold(500L);
            return;
        }
        long l5 = Math.min(l4, (long)duration);
        int n4 = fromX + (int)((long)(landX - fromX) * l5 / (long)duration);
        long l6 = 4L * (long)arc * l5 * ((long)duration - l5) / ((long)duration * (long)duration);
        int n5 = fromY + (int)((long)(landY - fromY) * l5 / (long)duration - l6);
        BeastHeavyMotion.place(n4, n5);
        BeastHeavyMotion.hold((long)duration - l5 + 320L);
        if (l5 == (long)duration) {
            BeastHeavyMotion.place(landX, landY);
            mode = 0;
            victim = null;
        }
    }

    public static synchronized void tick() {
        BeastHeavyMotion.tickAt(System.currentTimeMillis());
    }

    public static synchronized boolean active() {
        return mode != 0 || holder != null;
    }

    public static synchronized boolean carrying() {
        return mode == 2;
    }

    public static synchronized int landingXForTest() {
        return landX;
    }

    public static synchronized int landingYForTest() {
        return landY;
    }

    public static synchronized int modeForTest() {
        return mode;
    }

    public static synchronized void reset() {
        if (holder != null) {
            BeastHeavyMotion.placeHolder(holderX, holderGroundY);
        }
        holder = null;
        victim = null;
        mode = 0;
        released = false;
    }
}


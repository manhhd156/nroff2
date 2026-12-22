/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.ba;
import a.c_0;
import a.q_0;
import java.lang.reflect.Field;
import java.util.Random;
import javax.microedition.lcdui.Image;
import patch.BrolyChase214;
import patch.BrolyFlight214;
import patch.BrolyIntro214;
import patch.BrolyLight214;
import patch.BrolyWorldBoss214;
import patch.DH23Access;
import patch.EgoGroundReaction;

public final class BrolyLightReaction392 {
    private static final int MAP = 214;
    private static final int HURT_GROUND_1 = 0;
    private static final int HURT_GROUND_2 = 1;
    private static final int GUARD_GROUND = 2;
    private static final int HURT_AIR_1 = 3;
    private static final int HURT_AIR_2 = 4;
    private static final int GUARD_AIR = 5;
    private static final String[] POSES = new String[]{"Dano_Chao1", "Dano_Chao2", "Defesa_Chao", "Dano_Aereo1", "Dano_Aereo2", "Defesa_Ar"};
    private static final int[] PIVOT_X = new int[]{28, 16, 18, 19, 21, 16};
    private static final int[] PIVOT_Y = new int[]{58, 56, 60, 59, 57, 57};
    private static final Image[] FRAMES = new Image[6];
    private static final Random RNG = new Random();
    private static final long MIN_MS = 180L;
    private static final long AFTER_HIT_MS = 180L;
    private static final long MAX_MS = 1800L;
    private static boolean active;
    private static c_0 owner;
    private static int pose;
    private static int face;
    private static boolean aerial;
    private static long startedAt;
    private static long lastHitAt;

    private BrolyLightReaction392() {
    }

    private static boolean valid(c_0 c_02) {
        return c_02 != null && ba.pU == 214 && BrolyWorldBoss214.isBossActor(c_02) && DH23Access.alive(c_02) && BrolyIntro214.isFinished();
    }

    private static boolean isAirLight(c_0 c_02) {
        return BrolyFlight214.activeFor(c_02) && BrolyFlight214.modeForTest() == 7;
    }

    private static boolean lightActive(c_0 c_02) {
        return BrolyLight214.activeFor(c_02) || BrolyLightReaction392.isAirLight(c_02);
    }

    private static boolean guarding() {
        return pose == 2 || pose == 5;
    }

    private static void begin(c_0 c_02, long l2) {
        aerial = BrolyLightReaction392.isAirLight(c_02);
        int n2 = RNG.nextInt(10);
        pose = n2 == 0 ? (aerial ? 5 : 2) : (aerial ? (n2 % 2 == 0 ? 3 : 4) : (n2 % 2 == 0 ? 0 : 1));
        active = true;
        owner = c_02;
        face = BrolyChase214.direction(c_02) < 0 ? -1 : 1;
        startedAt = lastHitAt = l2;
    }

    public static synchronized boolean nativeIncomingOrEgo(c_0 c_02, long l2, long l3) {
        if (BrolyLightReaction392.valid(c_02) && (l2 > 0L || l3 > 0L) && BrolyLightReaction392.lightActive(c_02)) {
            long l4 = System.currentTimeMillis();
            if (!active || owner != c_02) {
                BrolyLightReaction392.begin(c_02, l4);
            } else {
                lastHitAt = l4;
            }
            return BrolyLightReaction392.guarding();
        }
        return EgoGroundReaction.nativeIncoming(c_02, l2, l3);
    }

    private static void shiftClock(String string, String string2, long l2) {
        try {
            Class<?> clazz = Class.forName(string);
            Field field = clazz.getDeclaredField(string2);
            field.setAccessible(true);
            long l3 = field.getLong(null);
            if (l3 > 0L) {
                field.setLong(null, l3 + l2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void resumeClocks(long l2) {
        long l3 = Math.max(0L, l2 - startedAt);
        if (l3 <= 0L) {
            return;
        }
        if (aerial) {
            BrolyLightReaction392.shiftClock("patch.BrolyFlight214", "modeSince", l3);
            BrolyLightReaction392.shiftClock("patch.BrolyFlight214", "airborneSince", l3);
            BrolyLightReaction392.shiftClock("patch.BrolyFlight214", "playerGroundedSince", l3);
            BrolyLightReaction392.shiftClock("patch.BrolyFlight214", "airLightRestUntil", l3);
        } else {
            BrolyLightReaction392.shiftClock("patch.BrolyLight214", "startedAt", l3);
            BrolyLightReaction392.shiftClock("patch.BrolyLight214", "restUntil", l3);
        }
        BrolyLightReaction392.shiftClock("patch.BrolyChase214", "stateSince", l3);
        try {
            Field field = BrolyChase214.class.getDeclaredField("lastTick");
            field.setAccessible(true);
            field.setLong(null, l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void finish(long l2) {
        BrolyLightReaction392.resumeClocks(l2);
        active = false;
        owner = null;
    }

    public static synchronized void tickOrChase(c_0 c_02) {
        if (!active || owner != c_02) {
            BrolyChase214.tick(c_02);
            return;
        }
        long l2 = System.currentTimeMillis();
        if (!BrolyLightReaction392.valid(c_02)) {
            BrolyLightReaction392.reset();
            BrolyChase214.tick(c_02);
            return;
        }
        long l3 = Math.max(0L, l2 - startedAt);
        long l4 = Math.max(0L, l2 - lastHitAt);
        if (l3 >= 1800L || l3 >= 180L && l4 >= 180L) {
            BrolyLightReaction392.finish(l2);
            BrolyChase214.tick(c_02);
        }
    }

    private static Image image(int n2) {
        if (FRAMES[n2] != null) {
            return FRAMES[n2];
        }
        try {
            BrolyLightReaction392.FRAMES[n2] = Image.createImage((String)("/broly214/reaction/" + POSES[n2] + "/frame_000.png"));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return FRAMES[n2];
    }

    private static boolean draw(q_0 q_02, c_0 c_02) {
        Image image = BrolyLightReaction392.image(pose);
        if (image == null) {
            return false;
        }
        int n2 = DH23Access.x(c_02);
        int n3 = DH23Access.ypos(c_02);
        int n4 = PIVOT_X[pose];
        int n5 = PIVOT_Y[pose];
        int n6 = image.getWidth();
        int n7 = image.getHeight();
        try {
            if (face < 0) {
                q_02.a(image, 0, 0, n6, n7, 2, n2 - (n6 - n4), n3 - n5, 20);
            } else {
                q_02.a(image, n2 - n4, n3 - n5, 20);
            }
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized boolean renderOrChase(q_0 q_02, c_0 c_02) {
        if (active && owner == c_02 && BrolyLightReaction392.valid(c_02) && BrolyLightReaction392.draw(q_02, c_02)) {
            return true;
        }
        return BrolyChase214.render(q_02, c_02);
    }

    public static synchronized void reset() {
        active = false;
        owner = null;
        pose = 0;
        lastHitAt = 0L;
        startedAt = 0L;
    }

    public static synchronized void resetOrChase() {
        BrolyLightReaction392.reset();
        BrolyChase214.reset();
    }

    public static synchronized int poseForTest() {
        return active ? pose : -1;
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return active && owner == c_02;
    }
}


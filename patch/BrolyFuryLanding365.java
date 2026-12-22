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
import javax.microedition.lcdui.Image;
import patch.BrolyFuryDust380;
import patch.BrolyGiganticFury363;
import patch.BrolyHeavyVictim214;
import patch.DH23Access;
import patch.EgoFlight;

public final class BrolyFuryLanding365 {
    private static final int MAP = 214;
    private static final int THROW_DISTANCE = 150;
    private static final long FLIGHT_MS = 560L;
    private static final int ARC_RISE = 48;
    private static final int FLOOR_FALLBACK_DELTA = 23;
    private static final int FIXED_GROUND_FRAME = 11;
    private static final int GROUND_FRAMES = 13;
    private static final int ROCKS_FRAMES = 18;
    private static final String GROUND_ROOT = "/broly214/fury/Ground/frame_";
    private static final String ROCKS_ROOT = "/broly214/fury/Rochas/frame_";
    private static c_0 victim;
    private static int fromX;
    private static int fromY;
    private static int toX;
    private static int toY;
    private static long startedAt;
    private static long landedAt;
    private static int landedX;
    private static int landedY;
    private static int originalPlayerGroundY;
    private static boolean hasOriginalGround;
    private static Field anchorX;
    private static Field anchorY;
    private static Field stunUntil;
    private static final Image[] groundImages;
    private static final Image[] rockImages;

    private BrolyFuryLanding365() {
    }

    private static boolean alive(c_0 c_02) {
        return c_02 != null && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L;
    }

    public static synchronized void reset() {
        victim = null;
        startedAt = 0L;
        landedAt = 0L;
        hasOriginalGround = false;
    }

    public static synchronized void rememberBeforeGrab(c_0 c_02) {
        if (ba.pU != 214 || !BrolyFuryLanding365.alive(c_02)) {
            return;
        }
        originalPlayerGroundY = DH23Access.ypos(c_02);
        hasOriginalGround = true;
    }

    private static int clampX(int n2) {
        if (ba.pM > 80) {
            return Math.max(34, Math.min(ba.pM - 34, n2));
        }
        return n2;
    }

    private static boolean solid(int n2, int n3) {
        try {
            if (n2 < 0 || n3 < 0 || n2 >= ba.pM || n3 >= ba.pN) {
                return false;
            }
            return ba.c(n2, n3, 2);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static int findFloor(int n2, int n3) {
        int n4 = ba.pN > 0 ? ba.pN - 12 : n3 + 260;
        for (int i = n3 + 9; i < n4; i += 3) {
            if (!BrolyFuryLanding365.solid(n2, i) && (!BrolyFuryLanding365.solid(n2 - 5, i) || !BrolyFuryLanding365.solid(n2 + 5, i))) continue;
            return Math.max(n3 + 6, i - 9);
        }
        return n3 + 23;
    }

    private static int landingGround(int n2, int n3, int n4, boolean bl2) {
        int n5 = Math.max(68, n3 - 18);
        try {
            int n6 = EgoFlight.groundAt(n2, n5);
            if (n6 >= 0) {
                return n6;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (bl2) {
            return n4;
        }
        return BrolyFuryLanding365.findFloor(n2, n3);
    }

    private static void position(c_0 c_02, int n2, int n3) {
        DH23Access.setX(c_02, n2);
        DH23Access.setY(c_02, n3);
        try {
            if (anchorX == null) {
                anchorX = c_0.class.getDeclaredField("g");
                anchorX.setAccessible(true);
                anchorY = c_0.class.getDeclaredField("h");
                anchorY.setAccessible(true);
            }
            anchorX.setInt(c_02, n2);
            anchorY.setInt(c_02, n3);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void stun(long l2) {
        if (!BrolyFuryLanding365.alive(victim)) {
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
            long l3 = stunUntil.getLong(victim);
            stunUntil.setLong(victim, Math.max(l3, l2 + 160L));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void beginIfFury(c_0 c_02, int n2, long l2) {
        if (BrolyGiganticFury363.phaseForTest() != 2 || BrolyGiganticFury363.frameForTest() != 20 || ba.pU != 214 || !BrolyFuryLanding365.alive(c_02)) {
            return;
        }
        victim = c_02;
        fromX = DH23Access.x(c_02);
        fromY = DH23Access.ypos(c_02);
        toX = BrolyFuryLanding365.clampX(fromX + (n2 < 0 ? -150 : 150));
        toY = BrolyFuryLanding365.landingGround(toX, fromY, originalPlayerGroundY, hasOriginalGround);
        hasOriginalGround = false;
        startedAt = l2;
        landedAt = 0L;
        BrolyHeavyVictim214.reset();
        BrolyFuryLanding365.stun(l2);
    }

    public static int arcYForTest(int n2, int n3, long l2) {
        long l3 = Math.max(0L, Math.min(560L, l2));
        long l4 = 313600L;
        long l5 = (long)(n3 - n2) * l3 * l3 / l4;
        long l6 = 192L * l3 * (560L - l3) / l4;
        return n2 + (int)l5 - (int)l6;
    }

    public static synchronized void tick(long l2) {
        if (victim == null) {
            return;
        }
        if (ba.pU != 214 || !BrolyFuryLanding365.alive(victim)) {
            BrolyFuryLanding365.reset();
            return;
        }
        long l3 = Math.max(0L, Math.min(560L, l2 - startedAt));
        int n2 = fromX + (int)((long)(toX - fromX) * l3 / 560L);
        int n3 = BrolyFuryLanding365.arcYForTest(fromY, toY, l3);
        BrolyFuryLanding365.position(victim, n2, n3);
        BrolyFuryLanding365.stun(l2);
        if (l3 >= 560L) {
            BrolyFuryLanding365.position(victim, toX, toY);
            landedX = toX;
            landedY = toY;
            landedAt = l2;
            BrolyFuryDust380.spawnAtLanding(landedX, landedY, l2);
            victim = null;
        }
    }

    private static Image sprite(Image[] imageArray, String string, int n2) {
        if (n2 < 0 || n2 >= imageArray.length) {
            return null;
        }
        if (imageArray[n2] == null) {
            String string2 = n2 < 10 ? "00" : "0";
            try {
                imageArray[n2] = Image.createImage((String)(string + string2 + n2 + ".png"));
            }
            catch (Throwable throwable) {
                return null;
            }
        }
        return imageArray[n2];
    }

    public static synchronized void renderEffects(q_0 q_02) {
        if (q_02 == null || landedAt == 0L || ba.pU != 214) {
            return;
        }
        long l2 = System.currentTimeMillis() - landedAt;
        if (l2 < 0L || l2 >= 1000L) {
            landedAt = 0L;
            return;
        }
        int n2 = 11;
        int n3 = Math.min(17, (int)(l2 * 18L / 1000L));
        Image image = BrolyFuryLanding365.sprite(groundImages, GROUND_ROOT, n2);
        Image image2 = BrolyFuryLanding365.sprite(rockImages, ROCKS_ROOT, n3);
        try {
            if (image != null) {
                q_02.a(image, landedX - image.getWidth() / 2, landedY - image.getHeight() / 2 + 8, 20);
            }
            if (image2 != null) {
                q_02.a(image2, landedX - image2.getWidth() / 2, landedY - image2.getHeight() + 8, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static int throwDistanceForTest() {
        return 150;
    }

    public static long flightMsForTest() {
        return 560L;
    }

    public static int fixedGroundFrameForTest() {
        return 11;
    }

    public static int finalGroundYForTest(int n2, int n3) {
        return n2 >= 0 ? n2 : n3;
    }

    public static int overrideGroundFrame(int n2, int n3) {
        return n3 == 9 ? 11 : n2;
    }

    static {
        groundImages = new Image[13];
        rockImages = new Image[18];
    }
}


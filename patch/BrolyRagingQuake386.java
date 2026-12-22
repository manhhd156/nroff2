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
import javax.microedition.lcdui.Image;
import patch.BrolyBattleStats395;
import patch.BrolyFlight214;
import patch.BrolyGiganticCharge362;
import patch.BrolyGiganticFury363;
import patch.BrolyGiganticHeave369;
import patch.BrolyGiganticImpact374;
import patch.BrolyHeavy214;
import patch.BrolyKnockback214;
import patch.BrolyLight214;
import patch.BrolyMedium214;
import patch.BrolyMeteorShower381;
import patch.BrolySparking214;
import patch.BrolySpecial214;
import patch.DH23Access;

public final class BrolyRagingQuake386 {
    private static final int MAP = 214;
    private static final long COOLDOWN_MS = 5000L;
    private static final int[] FRAME_END_MS = new int[]{59, 176, 235, 412, 529, 588};
    private static final int[] ACTOR_OX = new int[]{21, 21, 32, 25, 22, 21};
    private static final int[] ACTOR_OY = new int[]{54, 59, 45, 51, 37, 54};
    private static final int[] DUST_OX = new int[]{13, 14, 17, 39, 33, 33, 29, 35, -25};
    private static final int[] DUST_OY = new int[]{24, 30, 40, 82, 82, 79, 74, 79, 79};
    private static final int[] ROCK_OX = new int[]{20, 21, 18, 19, 17, 19, 22, 24, 27, 24, 25, 21, 18, 18, 15, 13, 34, 34};
    private static final int[] ROCK_OY = new int[]{7, 16, 19, 26, 33, 43, 50, 50, 53, 53, 48, 44, 40, 37, 35, 33, 72, 72};
    private static final int ROCK_COUNT = 18;
    private static final int ROCK_SPACING = 25;
    private static final int ROCK_START = 20;
    private static final long ROCK_STEP_MS = 9L;
    private static final int WAVE_REACH = 465;
    private static final Image[] ACTOR = new Image[6];
    private static final Image[] DUST = new Image[9];
    private static final Image[] ROCKS = new Image[18];
    private static Image GROUND;
    private static c_0 owner;
    private static c_0 target;
    private static int actorX;
    private static int floorY;
    private static int face;
    private static long startedAt;
    private static long cooldownUntil;
    private static long impactAt;
    private static int lightsAtLastUse;
    private static boolean active;
    private static boolean hitDelivered;

    private BrolyRagingQuake386() {
    }

    public static synchronized void reset() {
        owner = null;
        target = null;
        active = false;
        startedAt = 0L;
        cooldownUntil = 0L;
        impactAt = -1L;
        lightsAtLastUse = 0;
        hitDelivered = false;
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return c_02 != null && owner == c_02 && active && ba.pU == 214;
    }

    private static boolean alive(c_0 c_02) {
        return c_02 != null && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L;
    }

    private static boolean busy(c_0 c_02) {
        return BrolyLight214.activeFor(c_02) || BrolyMedium214.activeFor(c_02) || BrolyHeavy214.activeFor(c_02) || BrolyFlight214.activeFor(c_02) || BrolyGiganticImpact374.activeFor(c_02) || BrolyGiganticFury363.activeFor(c_02) || BrolyGiganticHeave369.activeFor(c_02) || BrolyGiganticCharge362.activeFor(c_02) || BrolySpecial214.activeFor(c_02) || BrolySparking214.burstActiveFor(c_02);
    }

    private static int frameFor(long l2) {
        for (int i = 0; i < FRAME_END_MS.length; ++i) {
            if (l2 >= (long)FRAME_END_MS[i]) continue;
            return i;
        }
        return 5;
    }

    private static void begin(c_0 c_02, c_0 c_03, long l2, int n2, int n3) {
        owner = c_02;
        target = c_03;
        actorX = DH23Access.x(c_02);
        floorY = DH23Access.ypos(c_02);
        face = n2 < 0 ? -1 : 1;
        startedAt = l2;
        cooldownUntil = l2 + 5000L;
        lightsAtLastUse = n3;
        impactAt = -1L;
        hitDelivered = false;
        active = true;
    }

    public static synchronized boolean flightMux(c_0 c_02, c_0 c_03, long l2, long l3, int n2) {
        if (ba.pU != 214 || !BrolyRagingQuake386.alive(c_02)) {
            if (owner != null) {
                BrolyRagingQuake386.reset();
            }
            return false;
        }
        if (owner != null && owner != c_02) {
            BrolyRagingQuake386.reset();
        }
        if (active) {
            BrolyRagingQuake386.advance(l2);
            return true;
        }
        return BrolyMeteorShower381.flightMux(c_02, c_03, l2, l3, n2);
    }

    private static int airborneHeight(long l2) {
        if (l2 < 59L || l2 >= 235L) {
            return 0;
        }
        if (l2 < 176L) {
            return (int)(70L * (l2 - 59L) / 117L);
        }
        return (int)(70L * (235L - l2) / 59L);
    }

    private static void damage(c_0 c_02, int n2, long l2) {
        if (!BrolyRagingQuake386.alive(c_02)) {
            return;
        }
        BrolyBattleStats395.quake(c_02, 1L);
        BrolyKnockback214.start(c_02, n2, 100, true, l2);
    }

    private static void advance(long l2) {
        long l3;
        if (owner == null || ba.pU != 214) {
            return;
        }
        if (active) {
            l3 = Math.max(0L, l2 - startedAt);
            DH23Access.setX(owner, actorX);
            DH23Access.setY(owner, floorY - BrolyRagingQuake386.airborneHeight(l3));
            if (l3 >= 235L && impactAt < 0L) {
                impactAt = startedAt + 235L;
            }
            if (l3 >= 588L) {
                DH23Access.setY(owner, floorY);
                active = false;
            }
        }
        if (impactAt >= 0L && target != null && !hitDelivered && (l3 = l2 - impactAt) >= 0L && l3 <= 540L && BrolyRagingQuake386.alive(target)) {
            int n2 = 65 + (int)(Math.min(l3, 170L) * 400L / 170L);
            int n3 = (DH23Access.x(target) - actorX) * face;
            if (n3 >= -55 && n3 <= n2 && Math.abs(DH23Access.ypos(target) - floorY) <= 65) {
                hitDelivered = true;
                BrolyRagingQuake386.damage(target, face, l2);
            }
        }
    }

    private static Image image(Image[] imageArray, int n2, String string) {
        if (n2 < 0 || n2 >= imageArray.length) {
            return null;
        }
        if (imageArray[n2] == null) {
            try {
                imageArray[n2] = Image.createImage((String)("/broly214/ragingquake/" + string + "/frame_" + (n2 < 10 ? "00" : "0") + n2 + ".png"));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return imageArray[n2];
    }

    private static Image ground() {
        if (GROUND == null) {
            try {
                GROUND = Image.createImage((String)"/broly214/ragingquake/fx/ground/frame_011.png");
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return GROUND;
    }

    private static void draw(q_0 q_02, Image image, int n2, int n3, int n4, int n5, boolean bl2) {
        if (q_02 == null || image == null) {
            return;
        }
        try {
            if (bl2) {
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), 2, n2 - image.getWidth() + n4, n3 - n5, 20);
            } else {
                q_02.a(image, n2 - n4, n3 - n5, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean render(q_0 q_02, c_0 c_02) {
        if (!BrolyRagingQuake386.activeFor(c_02) || q_02 == null) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        BrolyRagingQuake386.advance(l2);
        if (!active) {
            return false;
        }
        int n2 = BrolyRagingQuake386.frameFor(l2 - startedAt);
        BrolyRagingQuake386.draw(q_02, BrolyRagingQuake386.image(ACTOR, n2, "actor"), DH23Access.x(c_02), DH23Access.ypos(c_02), ACTOR_OX[n2], ACTOR_OY[n2], face < 0);
        return true;
    }

    public static synchronized void renderEffects(q_0 q_02, c_0 c_02) {
        int n2;
        long l2;
        int n3;
        if (owner == null || owner != c_02 || ba.pU != 214 || impactAt < 0L || q_02 == null) {
            return;
        }
        long l3 = System.currentTimeMillis();
        BrolyRagingQuake386.advance(l3);
        Image image = BrolyRagingQuake386.ground();
        for (n3 = 0; n3 < 5; ++n3) {
            l2 = l3 - impactAt - (long)n3 * 4L * 9L;
            if (l2 < 0L || l2 >= 720L) continue;
            BrolyRagingQuake386.draw(q_02, image, actorX + face * (n3 * 100), floorY + 10, 65, 16, false);
        }
        for (n3 = 0; n3 < 18; n3 += 2) {
            l2 = l3 - impactAt - (long)n3 * 9L;
            if (l2 < 0L || (n2 = (int)(l2 * 18L / 1000L)) < 0 || n2 >= ROCKS.length) continue;
            BrolyRagingQuake386.draw(q_02, BrolyRagingQuake386.image(ROCKS, n2, "fx/rocks"), actorX + face * (20 + n3 * 25 + 11), floorY + 3, ROCK_OX[n2], ROCK_OY[n2], face < 0);
        }
        for (n3 = 0; n3 < 18; ++n3) {
            l2 = l3 - impactAt - (long)n3 * 9L;
            if (l2 < 0L || (n2 = (int)(l2 * 18L / 1000L)) < 0 || n2 >= ROCKS.length) continue;
            BrolyRagingQuake386.draw(q_02, BrolyRagingQuake386.image(ROCKS, n2, "fx/rocks"), actorX + face * (20 + n3 * 25), floorY + 10, ROCK_OX[n2], ROCK_OY[n2], face < 0);
        }
        for (n3 = 0; n3 < 6; ++n3) {
            l2 = l3 - impactAt - (long)n3 * 3L * 9L;
            if (l2 < 0L || (n2 = (int)(l2 * 21L / 1000L)) < 0 || n2 >= DUST.length) continue;
            BrolyRagingQuake386.draw(q_02, BrolyRagingQuake386.image(DUST, n2, "fx/dust"), actorX + face * (20 + n3 * 3 * 25), floorY + 10, DUST_OX[n2], DUST_OY[n2], face < 0);
        }
    }

    public static synchronized int frameForTest(long l2) {
        return BrolyRagingQuake386.frameFor(l2);
    }

    public static synchronized long cooldownForTest() {
        return cooldownUntil;
    }

    public static synchronized int lightThresholdForTest() {
        return 8;
    }

    public static synchronized int waveCountForTest() {
        return 1;
    }

    public static synchronized int nativeRockPiecesForTest() {
        return 18;
    }

    public static synchronized int hitboxReachForTest() {
        return 465;
    }

    static {
        face = 1;
        impactAt = -1L;
    }

    public static synchronized boolean competeOnHeavyTurn(c_0 c_02, c_0 c_03, long l2, int n2) {
        if (ba.pU == 214 && BrolyRagingQuake386.alive(c_02) && BrolyRagingQuake386.alive(c_03) && !active && !BrolyRagingQuake386.busy(c_02) && !BrolyMeteorShower381.activeFor(c_02) && l2 >= cooldownUntil && ((l2 ^ l2 >>> 7) & 3L) == 0L) {
            BrolyRagingQuake386.begin(c_02, c_03, l2, n2, BrolyLight214.completedCountForTest());
            return true;
        }
        return false;
    }

    public static int heavyChoiceCountForTest() {
        return 4;
    }
}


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
import patch.BrolyBattleStats395;
import patch.BrolyFlight214;
import patch.BrolyHeavyFx214;
import patch.BrolyHeavyVictim214;
import patch.BrolyIntro214;
import patch.BrolyKnockback214;
import patch.BrolyRagingQuake386;
import patch.BrolyTeleStep351;
import patch.BrolyWorldBoss214;
import patch.DH23Access;

public final class BrolyHeavy214 {
    private static final int MAP = 214;
    private static final int TELE = 0;
    private static final int NORMAL = 1;
    private static final int CROUCH = 2;
    private static final int FRONT = 3;
    private static final int FRONT_HIT = 4;
    private static final int AIR = 5;
    private static final String ROOT = "/broly214/player/";
    private static final String[] NAME = new String[]{"Teletransporte_Chao", "Attack_Heavy", "Attack_Heavy_Agachado", "Attack_Heavy_Frente", "Attack_Heavy_Frente_Acertou", "Attack_Heavy_Aereo"};
    private static final int[] FPS = new int[]{18, 19, 18, 17, 17, 17};
    private static final int[][] HOLDS = new int[][]{{1, 1, 1, 1}, {4, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 1}, {3, 5, 1}, {5, 1, 1}, {1, 1, 1, 1, 1}};
    private static final int[][] PIVOT_X = new int[][]{{21, 21, 15, 10}, {22, 28, 28, 28, 28, 36, 34, 28, 22}, {20, 22, 24, 24, 24, 24}, {25, 28, 28}, {28, 28, 28}, {22, 27, 19, 19, 19}};
    private static final int[][] PIVOT_Y = new int[][]{{68, 69, 63, 60}, {55, 49, 52, 56, 50, 57, 51, 60, 55}, {56, 54, 57, 74, 74, 65}, {55, 57, 57}, {54, 66, 64}, {57, 55, 37, 30, 30}};
    private static final int[] FRONT_GRIP_PX = new int[]{40, 39, 39};
    private static final int[] FRONT_GRIP_PY = new int[]{24, 24, 24};
    private static final Image[][] IMAGES = new Image[NAME.length][];
    private static c_0 owner;
    private static int mode;
    private static int frame;
    private static int face;
    private static long since;
    private static long lastMovement;
    private static long restUntil;
    private static int observedLights;
    private static int lightStreak;
    private static int queued;
    private static int nextVariant;
    private static int teleportTargetX;
    private static boolean teleMoved;
    private static boolean hitDone;
    private static boolean windSpawned;
    private static boolean grabbed;
    private static Field anchorX;

    private BrolyHeavy214() {
    }

    public static synchronized void reset() {
        owner = null;
        mode = -1;
        frame = -1;
        since = 0L;
        lastMovement = 0L;
        restUntil = 0L;
        observedLights = 0;
        lightStreak = 0;
        queued = 0;
        nextVariant = 0;
        teleMoved = false;
        hitDone = false;
        windSpawned = false;
        grabbed = false;
    }

    public static synchronized void observeLightCount(int n2) {
        if (n2 < observedLights) {
            observedLights = n2;
            lightStreak = 0;
            queued = 0;
        }
        while (observedLights < n2) {
            ++observedLights;
            if (++lightStreak < 8) continue;
            lightStreak = 0;
            if (queued >= 2) continue;
            ++queued;
        }
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return c_02 != null && c_02 == owner && mode >= 0;
    }

    private static long duration(int n2) {
        long l2 = 0L;
        for (int n3 : HOLDS[n2]) {
            l2 += (long)n3 * 1000L / (long)FPS[n2];
        }
        return l2;
    }

    private static int frameAt(int n2, long l2) {
        long l3 = 0L;
        for (int i = 0; i < HOLDS[n2].length; ++i) {
            if (l2 >= (l3 += (long)HOLDS[n2][i] * 1000L / (long)FPS[n2])) continue;
            return i;
        }
        return HOLDS[n2].length;
    }

    private static void setBossX(c_0 c_02, int n2) {
        if (1920 > 90) {
            n2 = Math.max(40, Math.min(1920 - 40, n2));
        }
        DH23Access.setX(c_02, n2);
        try {
            if (anchorX == null) {
                anchorX = c_0.class.getDeclaredField("g");
                anchorX.setAccessible(true);
            }
            anchorX.setInt(c_02, n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void enter(int n2, long l2) {
        mode = n2;
        frame = -1;
        since = l2;
        lastMovement = l2;
        hitDone = false;
        windSpawned = false;
    }

    private static void finish(long l2) {
        mode = -1;
        frame = -1;
        restUntil = l2 + 170L;
        grabbed = false;
    }

    private static void moveToward(c_0 c_02, c_0 c_03, long l2, int n2, int n3) {
        if (c_03 == null) {
            return;
        }
        long l3 = Math.max(0L, Math.min(100L, l2 - lastMovement));
        lastMovement = l2;
        int n4 = DH23Access.x(c_03) - DH23Access.x(c_02);
        if (Math.abs(n4) <= n3 || l3 <= 0L) {
            return;
        }
        int n5 = Math.max(1, (int)((long)n2 * l3 / 1000L));
        n5 = Math.min(n5, Math.abs(n4) - n3);
        BrolyHeavy214.setBossX(c_02, DH23Access.x(c_02) + (n4 < 0 ? -n5 : n5));
    }

    private static boolean inReach(c_0 c_02, c_0 c_03, int n2, int n3) {
        if (c_03 == null || !DH23Access.alive(c_03) || DH23Access.hp(c_03) <= 0L) {
            return false;
        }
        int n4 = DH23Access.x(c_03) - DH23Access.x(c_02);
        int n5 = DH23Access.ypos(c_03) - DH23Access.ypos(c_02);
        return Math.abs(n4) <= n2 && Math.abs(n5) <= n3 && n4 * face >= -15;
    }

    private static void grip(c_0 c_02, c_0 c_03, int n2, int n3, long l2) {
        int n4;
        int n5;
        if (!grabbed || c_03 == null) {
            return;
        }
        if (n2 == 3) {
            n5 = FRONT_GRIP_PX[n3] - PIVOT_X[3][n3];
            n4 = FRONT_GRIP_PY[n3] - PIVOT_Y[3][n3] + 28;
        } else {
            n5 = 39 - PIVOT_X[4][n3];
            n4 = 25 - PIVOT_Y[4][n3] + 28;
        }
        BrolyHeavyVictim214.followHand(c_03, DH23Access.x(c_02) + face * n5, DH23Access.ypos(c_02) + n4, l2);
    }

    private static void normalHit(c_0 c_02, c_0 c_03, int n2, long l2) {
        if (hitDone || n2 < 1 || n2 > 7 || !BrolyHeavy214.inReach(c_02, c_03, 67, 66)) {
            return;
        }
        hitDone = true;
        int n3 = DH23Access.x(c_03);
        int n4 = DH23Access.ypos(c_03);
        BrolyBattleStats395.heavy(c_03, 1L);
        BrolyHeavy214.BrolyHeavyKnock(c_02, c_03, 100, l2);
        BrolyHeavyFx214.spawnHeavyHit(n3, n4, face, l2);
    }

    private static void BrolyHeavyKnock(c_0 c_02, c_0 c_03, int n2, long l2) {
        BrolyKnockback214.start(c_03, face, n2, true, l2);
    }

    private static void crouchHit(c_0 c_02, c_0 c_03, long l2) {
        if (hitDone || !BrolyHeavy214.inReach(c_02, c_03, 66, 70)) {
            return;
        }
        hitDone = true;
        int n2 = DH23Access.x(c_03);
        int n3 = DH23Access.ypos(c_03);
        BrolyBattleStats395.heavy(c_03, 1L);
        BrolyHeavy214.BrolyHeavyKnock(c_02, c_03, 100, l2);
        BrolyHeavyFx214.spawnHeavyHit(n2, n3, face, l2);
    }

    public static synchronized boolean tick(c_0 c_02, c_0 c_03, long l2, int n2) {
        if (BrolyRagingQuake386.activeFor(c_02)) {
            return true;
        }
        if (!(ba.pU == 214 && c_02 != null && BrolyWorldBoss214.isBossActor(c_02) && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L && BrolyIntro214.isFinished())) {
            BrolyHeavy214.reset();
            return false;
        }
        if (owner != null && owner != c_02) {
            BrolyHeavy214.reset();
        }
        if (mode >= 0) {
            int n3 = BrolyHeavy214.frameAt(mode, Math.max(0L, l2 - since));
            if (mode == 0) {
                if (n3 >= 2 && !teleMoved) {
                    BrolyTeleStep351.step(c_02, face);
                    teleMoved = true;
                }
                if (n3 >= HOLDS[0].length) {
                    BrolyHeavy214.enter(1, l2);
                    return true;
                }
            } else if (mode == 1) {
                BrolyHeavy214.moveToward(c_02, c_03, l2, 610, 10);
                if (!windSpawned && n3 >= 1) {
                    windSpawned = true;
                    BrolyHeavyFx214.spawnRush(DH23Access.x(c_02), DH23Access.ypos(c_02), face, l2);
                }
                for (int i = frame + 1; i <= Math.min(n3, HOLDS[1].length - 1); ++i) {
                    BrolyHeavy214.normalHit(c_02, c_03, i, l2);
                }
                if (!hitDone && n3 >= 1 && n3 <= 7) {
                    BrolyHeavy214.normalHit(c_02, c_03, n3, l2);
                }
                if (n3 >= HOLDS[1].length) {
                    BrolyHeavy214.finish(l2);
                    return false;
                }
            } else if (mode == 2) {
                if (!hitDone && n3 >= 3 && n3 < HOLDS[2].length) {
                    BrolyHeavy214.crouchHit(c_02, c_03, l2);
                }
                if (n3 >= HOLDS[2].length) {
                    BrolyHeavy214.finish(l2);
                    return false;
                }
            } else if (mode == 3) {
                if (!grabbed) {
                    BrolyHeavy214.moveToward(c_02, c_03, l2, 470, 18);
                    if (n3 <= 1 && BrolyHeavy214.inReach(c_02, c_03, 42, 62)) {
                        grabbed = true;
                        BrolyHeavyFx214.spawnHeavyHit(DH23Access.x(c_03), DH23Access.ypos(c_03), face, l2);
                        BrolyBattleStats395.heavy(c_03, 1L);
                        int n4 = DH23Access.x(c_02) + face * (FRONT_GRIP_PX[0] - PIVOT_X[3][0]);
                        int n5 = DH23Access.ypos(c_02) + FRONT_GRIP_PY[0] - PIVOT_Y[3][0] + 28;
                        BrolyHeavyVictim214.grab(c_03, n4, n5, l2);
                    }
                }
                if (grabbed) {
                    BrolyHeavy214.grip(c_02, c_03, 3, Math.min(n3, 2), l2);
                }
                if (n3 >= HOLDS[3].length) {
                    if (grabbed && BrolyHeavyVictim214.holding(c_03)) {
                        BrolyHeavy214.enter(4, l2);
                        return true;
                    }
                    BrolyHeavy214.finish(l2);
                    return false;
                }
            } else if (mode == 4) {
                if (n3 < 1) {
                    BrolyHeavy214.grip(c_02, c_03, 4, 0, l2);
                }
                if (!hitDone && n3 >= 1) {
                    int n6;
                    hitDone = true;
                    int n7 = c_03 != null ? DH23Access.x(c_03) : DH23Access.x(c_02);
                    int n8 = n6 = c_03 != null ? DH23Access.ypos(c_03) : DH23Access.ypos(c_02);
                    if (c_03 != null && DH23Access.alive(c_03) && DH23Access.hp(c_03) > 0L) {
                        BrolyBattleStats395.heavy(c_03, 1L);
                    }
                    BrolyHeavyVictim214.headbuttRelease(face, l2);
                    BrolyHeavyFx214.spawnHeadbutt(n7, n6, DH23Access.ypos(c_02), face, l2);
                }
                if (n3 >= HOLDS[4].length) {
                    BrolyHeavy214.finish(l2);
                    return false;
                }
            }
            frame = n3;
            return true;
        }
        if (queued == 0 || c_03 == null || l2 < restUntil || BrolyHeavyVictim214.busy() || BrolyKnockback214.activeForTest()) {
            return false;
        }
        if (!DH23Access.alive(c_03) || DH23Access.hp(c_03) <= 0L) {
            return false;
        }
        int n9 = DH23Access.x(c_03) - DH23Access.x(c_02);
        int n10 = DH23Access.ypos(c_03) - DH23Access.ypos(c_02);
        if (Math.abs(n10) > 66 || Math.abs(n9) > 200) {
            return false;
        }
        int n11 = nextVariant;
        if (n11 != 1 && Math.abs(n9) > 65) {
            return false;
        }
        --queued;
        owner = c_02;
        int n12 = n9 < 0 ? -1 : (face = n9 > 0 ? 1 : n2);
        int n13 = nextVariant == 1 ? 2 : (nextVariant = nextVariant == 2 ? 3 : 1);
        if (BrolyRagingQuake386.competeOnHeavyTurn(c_02, c_03, l2, n2)) {
            return true;
        }
        grabbed = false;
        if (n11 == 1) {
            teleportTargetX = DH23Access.x(c_02) - face * 100;
            teleMoved = false;
            BrolyHeavy214.enter(0, l2);
        } else {
            BrolyHeavy214.enter(n11, l2);
        }
        return true;
    }

    public static synchronized void onAerialHit(c_0 c_02, c_0 c_03, int n2, long l2) {
        if (ba.pU != 214 || !BrolyHeavy214.inReachAir(c_02, c_03, n2)) {
            return;
        }
        int n3 = DH23Access.x(c_03);
        int n4 = DH23Access.ypos(c_03);
        BrolyBattleStats395.heavy(c_03, 1L);
        BrolyHeavyFx214.spawnHeavyHit(n3, n4, n2, l2);
        BrolyHeavyVictim214.launchDown(c_03, n2, BrolyFlight214.safeGroundYForHeavy(), l2);
    }

    private static boolean inReachAir(c_0 c_02, c_0 c_03, int n2) {
        if (c_02 == null || c_03 == null || !DH23Access.alive(c_03) || DH23Access.hp(c_03) <= 0L) {
            return false;
        }
        int n3 = DH23Access.x(c_03) - DH23Access.x(c_02);
        int n4 = DH23Access.ypos(c_03) - DH23Access.ypos(c_02);
        return Math.abs(n3) <= 56 && Math.abs(n4) <= 63 && n3 * n2 >= -12;
    }

    private static Image image(int n2, int n3) {
        Image image;
        if (IMAGES[n2] == null) {
            BrolyHeavy214.IMAGES[n2] = new Image[HOLDS[n2].length];
        }
        if ((image = IMAGES[n2][n3]) != null) {
            return image;
        }
        String string = n3 < 10 ? "00" + n3 : "0" + n3;
        try {
            BrolyHeavy214.IMAGES[n2][n3] = image = Image.createImage((String)(ROOT + NAME[n2] + "/frame_" + string + ".png"));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return image;
    }

    public static synchronized boolean render(q_0 q_02, c_0 c_02) {
        if (q_02 == null || c_02 == null || c_02 != owner || mode < 0) {
            return false;
        }
        int n2 = Math.min(BrolyHeavy214.frameAt(mode, Math.max(0L, System.currentTimeMillis() - since)), HOLDS[mode].length - 1);
        Image image = BrolyHeavy214.image(mode, n2);
        if (image == null) {
            return false;
        }
        int n3 = image.getWidth();
        int n4 = image.getHeight();
        int n5 = DH23Access.x(c_02);
        int n6 = DH23Access.ypos(c_02);
        int n7 = PIVOT_X[mode][n2];
        int n8 = PIVOT_Y[mode][n2];
        try {
            if (face < 0) {
                q_02.a(image, 0, 0, n3, n4, 2, n5 - (n3 - n7), n6 - n8, 20);
            } else {
                q_02.a(image, n5 - n7, n6 - n8, 20);
            }
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized int pendingForTest() {
        return queued;
    }

    public static synchronized int modeForTest() {
        return mode;
    }

    public static int frameAtForTest(int n2, long l2) {
        return BrolyHeavy214.frameAt(n2, l2);
    }

    public static long durationForTest(int n2) {
        return BrolyHeavy214.duration(n2);
    }

    public static int normalDistanceForTest() {
        return 100;
    }

    public static int crouchDistanceForTest() {
        return 100;
    }

    static {
        mode = -1;
        face = 1;
    }
}


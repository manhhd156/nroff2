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
import patch.BrolyIntro214;
import patch.BrolyKnockback214;
import patch.BrolyMediumFx214;
import patch.BrolyWorldBoss214;
import patch.DH23Access;

public final class BrolyMedium214 {
    private static final int MAP = 214;
    private static final int NORMAL = 0;
    private static final int CROUCH = 1;
    private static final int FPS = 17;
    private static final int START_X = 43;
    private static final int START_Y = 57;
    private static final long REST_MS = 150L;
    private static final String ROOT = "/broly214/player/";
    private static final String[] NAMES = new String[]{"Attack_Medium", "Attack_Medium_Agachado"};
    private static final int[][] HOLDS = new int[][]{{1, 1, 2, 1}, {1, 2, 3, 1, 2, 3, 1}};
    private static final int[][] PIVOT_X = new int[][]{{24, 23, 34, 34}, {15, 17, 25, 20, 28, 24, 24}};
    private static final int[][] PIVOT_Y = new int[][]{{63, 59, 55, 57}, {65, 66, 58, 59, 61, 55, 55}};
    private static final Image[][] SPRITES = new Image[NAMES.length][];
    private static c_0 owner;
    private static int move;
    private static int lastFrame;
    private static int face;
    private static long beganAt;
    private static long restUntil;
    private static int observedLights;
    private static int lightStreak;
    private static int queuedMediums;
    private static int nextVariant;
    private static boolean hitDone;
    private static int initialX;
    private static int slideDistance;
    private static Field anchorX;

    private BrolyMedium214() {
    }

    public static synchronized void reset() {
        owner = null;
        move = -1;
        lastFrame = -1;
        beganAt = 0L;
        restUntil = 0L;
        observedLights = 0;
        lightStreak = 0;
        queuedMediums = 0;
        nextVariant = 0;
        hitDone = false;
    }

    public static synchronized void observeLightCount(int n2) {
        if (n2 < observedLights) {
            observedLights = n2;
            lightStreak = 0;
            queuedMediums = 0;
        }
        while (observedLights < n2) {
            ++observedLights;
            if (++lightStreak < 5) continue;
            lightStreak = 0;
            if (queuedMediums >= 2) continue;
            ++queuedMediums;
        }
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return c_02 != null && c_02 == owner && move >= 0;
    }

    private static int frameAt(int n2, long l2) {
        long l3 = 0L;
        for (int i = 0; i < HOLDS[n2].length; ++i) {
            if (l2 >= (l3 += (long)HOLDS[n2][i] * 1000L / 17L)) continue;
            return i;
        }
        return HOLDS[n2].length;
    }

    private static void setBossX(c_0 c_02, int n2) {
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

    private static void advanceCrouch(c_0 c_02, long l2) {
        if (move != 1 || slideDistance <= 0) {
            return;
        }
        long l3 = Math.min(410L, Math.max(0L, l2));
        int n2 = initialX + face * (int)((long)slideDistance * l3 / 410L);
        if (ba.pM > 80) {
            n2 = Math.max(34, Math.min(ba.pM - 34, n2));
        }
        BrolyMedium214.setBossX(c_02, n2);
    }

    private static void applyHit(c_0 c_02, c_0 c_03, int n2, long l2) {
        boolean bl2;
        if (hitDone || c_03 == null || !DH23Access.alive(c_03) || DH23Access.hp(c_03) <= 0L) {
            return;
        }
        boolean bl3 = move == 0 ? n2 == 2 : (bl2 = n2 >= 2 && n2 <= 5);
        if (!bl2) {
            return;
        }
        int n3 = DH23Access.x(c_03) - DH23Access.x(c_02);
        int n4 = DH23Access.ypos(c_03) - DH23Access.ypos(c_02);
        if (Math.abs(n3) > (move == 0 ? 63 : 70) || Math.abs(n4) > 67 || n3 * face < -14) {
            return;
        }
        hitDone = true;
        int n5 = DH23Access.x(c_03);
        int n6 = DH23Access.ypos(c_03);
        BrolyBattleStats395.medium(c_03, 1L);
        if (move == 0) {
            BrolyKnockback214.start(c_03, face, 100, false, l2);
            BrolyMediumFx214.spawnNormal(n5, n6, face, l2);
        } else {
            BrolyKnockback214.start(c_03, face, 70, true, l2);
            BrolyMediumFx214.spawnCrouch(n5, n6, face, l2);
        }
    }

    public static synchronized boolean tick(c_0 c_02, c_0 c_03, long l2, int n2) {
        if (!(ba.pU == 214 && c_02 != null && BrolyWorldBoss214.isBossActor(c_02) && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L && BrolyIntro214.isFinished())) {
            BrolyMedium214.reset();
            return false;
        }
        if (owner != null && owner != c_02) {
            BrolyMedium214.reset();
        }
        if (move >= 0) {
            long l3 = Math.max(0L, l2 - beganAt);
            BrolyMedium214.advanceCrouch(c_02, l3);
            int n3 = BrolyMedium214.frameAt(move, l3);
            for (int i = lastFrame + 1; i <= Math.min(n3, HOLDS[move].length - 1); ++i) {
                BrolyMedium214.applyHit(c_02, c_03, i, l2);
            }
            if (move == 1 && !hitDone && n3 >= 2 && n3 <= 5) {
                BrolyMedium214.applyHit(c_02, c_03, n3, l2);
            }
            lastFrame = n3;
            if (n3 >= HOLDS[move].length) {
                move = -1;
                restUntil = l2 + 150L;
                return false;
            }
            return true;
        }
        if (queuedMediums <= 0 || l2 < restUntil || c_03 == null || !DH23Access.alive(c_03) || DH23Access.hp(c_03) <= 0L) {
            return false;
        }
        int n4 = DH23Access.x(c_03) - DH23Access.x(c_02);
        int n5 = DH23Access.ypos(c_03) - DH23Access.ypos(c_02);
        if (Math.abs(n4) > 43 || Math.abs(n5) > 57) {
            return false;
        }
        --queuedMediums;
        owner = c_02;
        move = nextVariant;
        nextVariant = (nextVariant + 1) % NAMES.length;
        face = n4 < 0 ? -1 : (n4 > 0 ? 1 : n2);
        beganAt = l2;
        lastFrame = 0;
        hitDone = false;
        initialX = DH23Access.x(c_02);
        slideDistance = move == 1 ? Math.min(36, Math.abs(n4) + 12) : 0;
        return true;
    }

    public static synchronized void onAerialHit(c_0 c_02, c_0 c_03, int n2, long l2) {
        if (ba.pU != 214 || c_03 == null || !DH23Access.alive(c_03) || DH23Access.hp(c_03) <= 0L) {
            return;
        }
        int n3 = DH23Access.x(c_03) - DH23Access.x(c_02);
        int n4 = DH23Access.ypos(c_03) - DH23Access.ypos(c_02);
        if (Math.abs(n3) > 52 || Math.abs(n4) > 58 || n3 * n2 < -10) {
            return;
        }
        int n5 = DH23Access.x(c_03);
        int n6 = DH23Access.ypos(c_03);
        BrolyBattleStats395.medium(c_03, 1L);
        BrolyMediumFx214.spawnAerial(n5, n6, n2, l2);
    }

    private static Image image(int n2, int n3) {
        Image image;
        if (SPRITES[n2] == null) {
            BrolyMedium214.SPRITES[n2] = new Image[HOLDS[n2].length];
        }
        if ((image = SPRITES[n2][n3]) != null) {
            return image;
        }
        String string = n3 < 10 ? "00" + n3 : "0" + n3;
        try {
            BrolyMedium214.SPRITES[n2][n3] = image = Image.createImage((String)(ROOT + NAMES[n2] + "/frame_" + string + ".png"));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return image;
    }

    public static synchronized boolean render(q_0 q_02, c_0 c_02) {
        if (q_02 == null || c_02 == null || c_02 != owner || move < 0) {
            return false;
        }
        int n2 = Math.min(BrolyMedium214.frameAt(move, System.currentTimeMillis() - beganAt), HOLDS[move].length - 1);
        Image image = BrolyMedium214.image(move, n2);
        if (image == null) {
            return false;
        }
        int n3 = image.getWidth();
        int n4 = image.getHeight();
        int n5 = DH23Access.x(c_02);
        int n6 = DH23Access.ypos(c_02);
        int n7 = PIVOT_X[move][n2];
        int n8 = PIVOT_Y[move][n2];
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

    public static synchronized int activeMoveForTest() {
        return move;
    }

    public static synchronized int pendingForTest() {
        return queuedMediums;
    }

    public static int frameForElapsedForTest(int n2, long l2) {
        return BrolyMedium214.frameAt(n2, l2);
    }

    public static int durationForTest(int n2) {
        long l2 = 0L;
        for (int n3 : HOLDS[n2]) {
            l2 += (long)n3 * 1000L / 17L;
        }
        return (int)l2;
    }

    static {
        move = -1;
        face = 1;
    }
}


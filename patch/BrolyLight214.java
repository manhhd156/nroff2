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
import java.util.Random;
import javax.microedition.lcdui.Image;
import patch.BrolyBattleStats395;
import patch.BrolyIntro214;
import patch.BrolyLightKiOnHit353;
import patch.BrolyWorldBoss214;
import patch.DH23Access;

public final class BrolyLight214 {
    private static final int MAP = 214;
    private static final int START_X = 30;
    private static final int START_Y = 57;
    private static final int CANCEL_X = 125;
    private static final int CANCEL_Y = 95;
    private static final long REST_MS = 50L;
    private static final String ROOT = "/broly214/player/";
    private static final String[] NAMES = new String[]{"Attack_Light_1", "Attack_Light_2", "Attack_Light_3", "Dragon_Rush_Pt2", "Dragon_Rush_Pt3", "Attack_Light_Agachado"};
    private static final int[] SELECTABLE = new int[]{0, 2, 3, 4, 5};
    private static final int[] FPS = new int[]{17, 19, 17, 17, 17, 17};
    private static final int[] COUNTS = new int[]{4, 10, 16, 7, 4, 3};
    private static final int[][] TIMING = new int[][]{{1, 2, 1, 1}, {1, 1, 1, 1, 3, 1, 1, 1, 1, 1}, {2, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 5, 1, 1}, {1, 1, 1, 1, 1, 1, 1}, {2, 5, 1, 1}, {1, 1, 1}};
    private static final int[][] PIVOT_X = new int[][]{{15, 23, 21, 22}, {24, 30, 24, 24, 24, 28, 40, 47, 61, 24}, {21, 40, 51, 45, 51, 45, 37, 21, 21, 21, 21, 21, 21, 22, 22, 22}, {21, 21, 25, 31, 21, 37, 23}, {23, 21, 21, 21}, {24, 21, 21}};
    private static final int[][] PIVOT_Y = new int[][]{{61, 60, 57, 56}, {56, 54, 57, 57, 84, 85, 91, 98, 114, 61}, {66, 66, 104, 111, 104, 111, 82, 57, 64, 67, 68, 67, 57, 72, 71, 63}, {55, 54, 74, 62, 62, 55, 60}, {52, 67, 67, 67}, {52, 67, 67}};
    private static final int[] HIT_RANGE_X = new int[]{55, 60, 70, 60, 60, 55};
    private static final int[] HIT_RANGE_Y = new int[]{57, 60, 65, 57, 57, 50};
    private static final Image[][] IMAGES = new Image[NAMES.length][];
    private static final Random RANDOM = new Random();
    private static c_0 owner;
    private static int move;
    private static int frame;
    private static int face;
    private static int previous;
    private static int repeated;
    private static long startedAt;
    private static long restUntil;
    private static int completedCount;

    private BrolyLight214() {
    }

    public static synchronized void reset() {
        owner = null;
        move = -1;
        frame = -1;
        previous = -1;
        repeated = 0;
        startedAt = 0L;
        restUntil = 0L;
        completedCount = 0;
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return owner == c_02 && move >= 0;
    }

    private static int choose() {
        int n2 = SELECTABLE[RANDOM.nextInt(SELECTABLE.length)];
        if (n2 == previous && repeated >= 2) {
            while ((n2 = SELECTABLE[RANDOM.nextInt(SELECTABLE.length)]) == previous) {
            }
        }
        if (n2 == previous) {
            ++repeated;
        } else {
            previous = n2;
            repeated = 1;
        }
        return n2;
    }

    private static int timeOfFrame(int n2, int n3) {
        int n4 = 0;
        for (int i = 0; i < n3; ++i) {
            n4 += TIMING[n2][i] * 1000 / FPS[n2];
        }
        return n4;
    }

    private static int frameAt(int n2, long l2) {
        if (l2 < 0L) {
            return 0;
        }
        long l3 = 0L;
        for (int i = 0; i < COUNTS[n2]; ++i) {
            if (l2 >= (l3 += (long)TIMING[n2][i] * 1000L / (long)FPS[n2])) continue;
            return i;
        }
        return COUNTS[n2];
    }

    private static void finish(long l2, boolean bl2) {
        if (bl2) {
            ++completedCount;
        }
        move = -1;
        frame = -1;
        restUntil = l2 + 50L;
    }

    private static void hit(c_0 c_02, c_0 c_03, int n2) {
        boolean bl2;
        if (c_03 == null || !DH23Access.alive(c_03) || DH23Access.hp(c_03) <= 0L) {
            return;
        }
        boolean bl3 = bl2 = move == 0 && n2 == 1 || move == 1 && n2 == 2 || move == 2 && (n2 == 8 || n2 == 13) || move == 3 && n2 == 5 || move == 4 && n2 == 1 || move == 5 && n2 == 1;
        if (!bl2) {
            return;
        }
        int n3 = DH23Access.x(c_03) - DH23Access.x(c_02);
        int n4 = DH23Access.ypos(c_03) - DH23Access.ypos(c_02);
        if (Math.abs(n3) > HIT_RANGE_X[move] || Math.abs(n4) > HIT_RANGE_Y[move] || n3 * face < -8) {
            return;
        }
        BrolyBattleStats395.light(c_03, 1L);
        BrolyLightKiOnHit353.onGroundHit(move);
    }

    public static synchronized boolean tick(c_0 c_02, c_0 c_03, long l2, int n2) {
        if (!(ba.pU == 214 && c_02 != null && BrolyWorldBoss214.isBossActor(c_02) && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L && BrolyIntro214.isFinished())) {
            BrolyLight214.reset();
            return false;
        }
        if (owner != null && owner != c_02) {
            BrolyLight214.reset();
        }
        if (move >= 0) {
            if (c_03 == null || !DH23Access.alive(c_03) || DH23Access.hp(c_03) <= 0L || Math.abs(DH23Access.x(c_03) - DH23Access.x(c_02)) > 125 || Math.abs(DH23Access.ypos(c_03) - DH23Access.ypos(c_02)) > 95) {
                BrolyLight214.finish(l2, false);
                return false;
            }
            int n3 = BrolyLight214.frameAt(move, l2 - startedAt);
            for (int i = frame + 1; i <= Math.min(n3, COUNTS[move] - 1); ++i) {
                BrolyLight214.hit(c_02, c_03, i);
            }
            frame = n3;
            if (n3 >= COUNTS[move]) {
                BrolyLight214.finish(l2, true);
                return false;
            }
            return true;
        }
        if (l2 < restUntil || c_03 == null || !DH23Access.alive(c_03) || DH23Access.hp(c_03) <= 0L) {
            return false;
        }
        int n4 = DH23Access.x(c_03) - DH23Access.x(c_02);
        int n5 = DH23Access.ypos(c_03) - DH23Access.ypos(c_02);
        if (Math.abs(n4) > 30 || Math.abs(n5) > 57) {
            return false;
        }
        owner = c_02;
        face = n4 < 0 ? -1 : (n4 > 0 ? 1 : n2);
        move = BrolyLight214.choose();
        frame = 0;
        startedAt = l2;
        return true;
    }

    private static Image image(int n2, int n3) {
        Image image;
        if (IMAGES[n2] == null) {
            BrolyLight214.IMAGES[n2] = new Image[COUNTS[n2]];
        }
        if ((image = IMAGES[n2][n3]) != null) {
            return image;
        }
        String string = n3 < 10 ? "00" + n3 : "0" + n3;
        try {
            BrolyLight214.IMAGES[n2][n3] = image = Image.createImage((String)(ROOT + NAMES[n2] + "/frame_" + string + ".png"));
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
        int n2 = Math.min(BrolyLight214.frameAt(move, System.currentTimeMillis() - startedAt), COUNTS[move] - 1);
        Image image = BrolyLight214.image(move, n2);
        if (image == null) {
            return false;
        }
        int n3 = image.getWidth();
        int n4 = image.getHeight();
        int n5 = PIVOT_X[move][n2];
        int n6 = PIVOT_Y[move][n2];
        int n7 = DH23Access.x(c_02);
        int n8 = DH23Access.ypos(c_02);
        try {
            if (face < 0) {
                q_02.a(image, 0, 0, n3, n4, 2, n7 - (n3 - n5), n8 - n6, 20);
            } else {
                q_02.a(image, n7 - n5, n8 - n6, 20);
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

    public static synchronized int frameForTest() {
        return frame;
    }

    public static synchronized int completedCountForTest() {
        return completedCount;
    }

    public static synchronized int selectMoveForTest() {
        return BrolyLight214.choose();
    }

    public static int durationForTest(int n2) {
        return BrolyLight214.timeOfFrame(n2, COUNTS[n2]);
    }

    public static int frameForElapsedForTest(int n2, long l2) {
        return BrolyLight214.frameAt(n2, l2);
    }

    static {
        move = -1;
        frame = -1;
        face = 1;
        previous = -1;
    }
}


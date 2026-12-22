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
import patch.BrolyFlight214;
import patch.BrolyHeavy214;
import patch.BrolyHeavyVictim214;
import patch.BrolyKiEnergy214;
import patch.BrolyLight214;
import patch.BrolyMedium214;
import patch.DH23Access;

public final class BrolyKiCharge214 {
    private static final int MAP = 214;
    private static final int THRESHOLD = 150;
    private static final int MAX_KI = 700;
    private static final int INTERRUPT_HITS = 8;
    private static final long HIT_GAP_MS = 120L;
    private static final long RETRY_AFTER_HIT_MS = 4000L;
    private static final long STAGE1_MS = 200L;
    private static final long STAGE3_MS = 200L;
    private static final long GAIN_INTERVAL_MS = 100L;
    private static final String ROOT = "/broly214/player/";
    private static final String[] NAMES = new String[]{"CarregandoKi_Stage1", "CarregandoKi_Stage2", "CarregandoKi_Stage3"};
    private static final int[] FPS = new int[]{10, 15, 10};
    private static final int[] COUNTS = new int[]{2, 4, 2};
    private static final int[][] PIVOT_X = new int[][]{{18, 39}, {54, 54, 42, 47}, {38, 38}};
    private static final int[][] PIVOT_Y = new int[][]{{67, 67}, {81, 79, 80, 79}, {72, 75}};
    private static final Image[][] IMAGES = new Image[3][];
    private static c_0 owner;
    private static int stage;
    private static int frame;
    private static int face;
    private static long beganAt;
    private static long lastGainAt;
    private static long finishAt;
    private static long lastHitAt;
    private static long retryAfter;
    private static int hits;

    private BrolyKiCharge214() {
    }

    private static void clearCurrent() {
        owner = null;
        stage = -1;
        frame = 0;
        beganAt = 0L;
        lastGainAt = 0L;
        finishAt = 0L;
        lastHitAt = 0L;
        hits = 0;
    }

    public static synchronized void reset() {
        BrolyKiCharge214.clearCurrent();
        face = 1;
        retryAfter = 0L;
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return c_02 != null && owner == c_02 && stage >= 0;
    }

    private static boolean attacking(c_0 c_02) {
        return BrolyHeavy214.activeFor(c_02) || BrolyMedium214.activeFor(c_02) || BrolyLight214.activeFor(c_02) || BrolyHeavyVictim214.busy() || BrolyFlight214.modeForTest() == 7;
    }

    private static void begin(c_0 c_02, c_0 c_03, long l2, int n2) {
        int n3;
        owner = c_02;
        stage = 0;
        frame = 0;
        beganAt = l2;
        lastGainAt = l2 + 200L;
        finishAt = 0L;
        lastHitAt = 0L;
        hits = 0;
        int n4 = face = n2 < 0 ? -1 : 1;
        if (c_03 != null && (n3 = DH23Access.x(c_03) - DH23Access.x(c_02)) != 0) {
            face = n3 < 0 ? -1 : 1;
        }
    }

    private static void finish(long l2, boolean bl2) {
        if (stage < 0 || stage == 2) {
            return;
        }
        stage = 2;
        frame = 0;
        finishAt = l2;
        if (bl2) {
            retryAfter = l2 + 4000L;
        }
    }

    private static void update(long l2) {
        if (stage < 0) {
            return;
        }
        long l3 = Math.max(0L, l2 - beganAt);
        if (stage == 2) {
            long l4 = Math.max(0L, l2 - finishAt);
            if (l4 >= 200L) {
                BrolyKiCharge214.clearCurrent();
            } else {
                frame = Math.min(1, (int)(l4 * (long)FPS[2] / 1000L));
            }
            return;
        }
        if (l3 < 200L) {
            stage = 0;
            frame = Math.min(1, (int)(l3 * (long)FPS[0] / 1000L));
            return;
        }
        stage = 1;
        if (lastGainAt + 100L <= l2 && BrolyKiEnergy214.currentKi() < 700) {
            int n2;
            long l5 = (l2 - lastGainAt) / 100L;
            int n3 = 0;
            for (long i = 0L; i < l5 && n3 < 700; n3 += 10 + n2 * 5, ++i) {
                long l6 = lastGainAt + (i + 1L) * 100L;
                n2 = (int)Math.min(5L, Math.max(0L, (l6 - beganAt - 200L) / 1500L));
            }
            lastGainAt += l5 * 100L;
            BrolyKiEnergy214.gain(n3);
        }
        if (BrolyKiEnergy214.currentKi() >= 700) {
            BrolyKiCharge214.finish(l2, false);
            return;
        }
        frame = (int)((l2 - beganAt - 200L) * (long)FPS[1] / 1000L % (long)COUNTS[1]);
    }

    public static synchronized boolean tick(c_0 c_02, c_0 c_03, long l2, int n2) {
        if (c_02 == null) {
            return false;
        }
        if (owner != null && owner != c_02) {
            BrolyKiCharge214.clearCurrent();
        }
        if (BrolyKiCharge214.activeFor(c_02)) {
            if (!DH23Access.alive(c_02) || DH23Access.hp(c_02) <= 0L) {
                BrolyKiCharge214.clearCurrent();
                return false;
            }
            BrolyKiCharge214.update(l2);
            return BrolyKiCharge214.activeFor(c_02);
        }
        if (ba.pU != 214 || c_03 == null || l2 < retryAfter || BrolyKiEnergy214.currentKi() >= 150 || BrolyKiCharge214.attacking(c_02)) {
            return false;
        }
        BrolyKiCharge214.begin(c_02, c_03, l2, n2);
        return true;
    }

    public static boolean flightMux(c_0 c_02, c_0 c_03, long l2, long l3, int n2) {
        if (BrolyKiCharge214.tick(c_02, c_03, l2, n2)) {
            return true;
        }
        return BrolyFlight214.tick(c_02, c_03, l2, l3, n2);
    }

    public static synchronized long reduceIncoming(long l2, c_0 c_02) {
        if (l2 <= 0L || !BrolyKiCharge214.activeFor(c_02) || stage == 2) {
            return l2;
        }
        long l3 = System.currentTimeMillis();
        if (lastHitAt == 0L || l3 - lastHitAt >= 120L) {
            lastHitAt = l3;
            if (++hits >= 8) {
                BrolyKiCharge214.finish(l3, true);
            }
        }
        return Math.max(1L, (l2 + 99L) / 100L);
    }

    private static Image image(int n2, int n3) {
        Image image;
        if (IMAGES[n2] == null) {
            BrolyKiCharge214.IMAGES[n2] = new Image[COUNTS[n2]];
        }
        if ((image = IMAGES[n2][n3]) != null) {
            return image;
        }
        try {
            String string = n3 < 10 ? "00" + n3 : "0" + n3;
            BrolyKiCharge214.IMAGES[n2][n3] = image = Image.createImage((String)(ROOT + NAMES[n2] + "/frame_" + string + ".png"));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return image;
    }

    public static synchronized boolean render(c_0 c_02, q_0 q_02) {
        if (q_02 == null || !BrolyKiCharge214.activeFor(c_02)) {
            return false;
        }
        int n2 = stage;
        int n3 = Math.max(0, Math.min(frame, COUNTS[n2] - 1));
        Image image = BrolyKiCharge214.image(n2, n3);
        if (image == null) {
            return false;
        }
        int n4 = DH23Access.x(c_02);
        int n5 = DH23Access.ypos(c_02);
        int n6 = PIVOT_X[n2][n3];
        int n7 = PIVOT_Y[n2][n3];
        try {
            if (face < 0) {
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), 2, n4 - (image.getWidth() - n6), n5 - n7, 20);
            } else {
                q_02.a(image, n4 - n6, n5 - n7, 20);
            }
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static boolean renderFlightMux(q_0 q_02, c_0 c_02, int n2) {
        if (BrolyKiCharge214.activeFor(c_02)) {
            return BrolyKiCharge214.render(c_02, q_02);
        }
        return BrolyFlight214.render(q_02, c_02, n2);
    }

    public static synchronized int stageForTest() {
        return stage;
    }

    public static synchronized int frameForTest() {
        return frame;
    }

    public static synchronized int hitsForTest() {
        return hits;
    }

    public static synchronized long retryAfterForTest() {
        return retryAfter;
    }

    static {
        stage = -1;
        face = 1;
    }
}


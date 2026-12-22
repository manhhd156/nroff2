/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.c_0;
import a.q_0;
import javax.microedition.lcdui.Image;
import patch.BrolyZAerialBaixo215;
import patch.BrolyZAerialHeavy215;
import patch.BrolyZHeavy215;
import patch.BrolyZKiEnergy215;
import patch.BrolyZLight215;
import patch.BrolyZMedium215;
import patch.BrolyZShellPowered215;
import patch.DH23Access;

public final class BrolyZKiCharge215 {
    private static final int START = 0;
    private static final int LOOP = 1;
    private static final int END = 2;
    private static final int THRESHOLD = 150;
    private static final int[] FRAMES = new int[]{2, 4, 2};
    private static final int[] FPS = new int[]{10, 15, 10};
    private static final String[] NAMES = new String[]{"CarregandoKi_Stage1", "CarregandoKi_Stage2", "CarregandoKi_Stage3"};
    private static final int[][] ORIGIN_X = new int[][]{{21, 41}, {52, 53, 46, 47}, {52, 55}};
    private static final int[][] ORIGIN_Y = new int[][]{{75, 88}, {88, 94, 97, 97}, {100, 106}};
    private static final Image[][] images = new Image[3][];
    private static c_0 owner;
    private static int stage;
    private static int frame;
    private static int face;
    private static long stageAt;
    private static long lastGainAt;
    private static long startedAt;
    private static long retryAfter;
    private static long lastHitAt;
    private static int hits;

    private BrolyZKiCharge215() {
    }

    public static synchronized void reset() {
        owner = null;
        stage = 0;
        frame = 0;
        face = 1;
        stageAt = 0L;
        lastGainAt = 0L;
        startedAt = 0L;
        retryAfter = 0L;
        lastHitAt = 0L;
        hits = 0;
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return c_02 != null && c_02 == owner;
    }

    private static boolean busy(c_0 c_02) {
        return BrolyZAerialHeavy215.activeFor(c_02) || BrolyZAerialBaixo215.activeFor(c_02) || BrolyZHeavy215.activeFor(c_02) || BrolyZMedium215.activeFor(c_02) || BrolyZLight215.activeFor(c_02);
    }

    private static void begin(c_0 c_02, c_0 c_03, long l2, int n2) {
        owner = c_02;
        face = c_03 != null && DH23Access.x(c_03) != DH23Access.x(c_02) ? (DH23Access.x(c_03) > DH23Access.x(c_02) ? 1 : -1) : n2;
        stage = 0;
        frame = 0;
        stageAt = l2;
        startedAt = l2;
        lastGainAt = l2 + 200L;
        hits = 0;
        lastHitAt = 0L;
    }

    private static void finish(long l2, boolean bl2) {
        owner = null;
        stage = 0;
        frame = 0;
        hits = 0;
        if (bl2) {
            retryAfter = l2 + 4000L;
        }
    }

    private static void advance(long l2) {
        if (l2 < stageAt) {
            stageAt = l2;
        }
        long l3 = l2 - stageAt;
        if (stage == 0 && l3 >= 200L) {
            stage = 1;
            l3 = l2 - (stageAt += 200L);
        }
        if (stage == 1) {
            int n2 = 0;
            while (l2 >= lastGainAt && n2++ < 16) {
                int n3 = (int)Math.min(5L, Math.max(0L, (lastGainAt - startedAt) / 1500L));
                BrolyZKiEnergy215.gain(10 + 5 * n3);
                lastGainAt += 100L;
            }
            if (BrolyZKiEnergy215.currentKi() >= BrolyZKiEnergy215.maximumKi()) {
                stage = 2;
                stageAt = l2;
                l3 = 0L;
            }
        }
        if (stage == 2 && l2 - stageAt >= 200L) {
            BrolyZKiCharge215.finish(l2, false);
            return;
        }
        frame = stage == 1 ? (int)((l2 - stageAt) * (long)FPS[stage] / 1000L % (long)FRAMES[stage]) : (int)Math.min((long)(FRAMES[stage] - 1), (l2 - stageAt) * (long)FPS[stage] / 1000L);
    }

    public static synchronized boolean tick(c_0 c_02, c_0 c_03, long l2, int n2) {
        if (c_02 == null) {
            return false;
        }
        if (owner != null && owner != c_02) {
            BrolyZKiCharge215.reset();
        }
        if (BrolyZKiCharge215.activeFor(c_02)) {
            if (!DH23Access.alive(c_02) || DH23Access.hp(c_02) <= 0L) {
                BrolyZKiCharge215.reset();
                return false;
            }
            BrolyZKiCharge215.advance(l2);
            return BrolyZKiCharge215.activeFor(c_02);
        }
        if (c_03 == null || l2 < retryAfter || BrolyZKiCharge215.busy(c_02) || BrolyZKiEnergy215.currentKi() >= 150) {
            return false;
        }
        BrolyZKiCharge215.begin(c_02, c_03, l2, n2);
        return true;
    }

    public static synchronized long reduceIncomingBase(long l2, c_0 c_02) {
        if (l2 <= 0L || !BrolyZKiCharge215.activeFor(c_02) || stage == 2) {
            return l2;
        }
        long l3 = System.currentTimeMillis();
        if (lastHitAt == 0L || l3 - lastHitAt >= 120L) {
            lastHitAt = l3;
            if (++hits >= 8) {
                BrolyZKiCharge215.finish(l3, true);
            }
        }
        return Math.max(1L, l2 / 100L + (l2 % 100L > 0L ? 1L : 0L));
    }

    private static Image image(int n2, int n3) {
        if (images[n2] == null) {
            BrolyZKiCharge215.images[n2] = new Image[FRAMES[n2]];
        }
        if (images[n2][n3] != null) {
            return images[n2][n3];
        }
        try {
            String string = n3 < 10 ? "00" + n3 : "0" + n3;
            BrolyZKiCharge215.images[n2][n3] = Image.createImage((String)("/brolyz215/player/" + NAMES[n2] + "/frame_" + string + ".png"));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return images[n2][n3];
    }

    public static synchronized boolean render(q_0 q_02, c_0 c_02) {
        if (q_02 == null || !BrolyZKiCharge215.activeFor(c_02)) {
            return false;
        }
        int n2 = Math.max(0, Math.min(FRAMES[stage] - 1, frame));
        Image image = BrolyZKiCharge215.image(stage, n2);
        if (image == null) {
            return true;
        }
        int n3 = DH23Access.x(c_02);
        int n4 = DH23Access.ypos(c_02);
        int n5 = ORIGIN_X[stage][n2];
        int n6 = ORIGIN_Y[stage][n2];
        try {
            if (face < 0) {
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), 2, n3 - image.getWidth() + n5, n4 - n6, 20);
            } else {
                q_02.a(image, n3 - n5, n4 - n6, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    static int stageForTest() {
        return stage;
    }

    static int frameForTest() {
        return frame;
    }

    public static synchronized long reduceIncoming(long l2, c_0 c_02) {
        if (BrolyZShellPowered215.blocksDamage(c_02)) {
            return 0L;
        }
        return BrolyZKiCharge215.reduceIncomingBase(l2, c_02);
    }
}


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
import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.io.InputStream;
import java.util.Arrays;
import javax.microedition.lcdui.Image;
import patch.BrolyBattleStats395;
import patch.BrolyFuryDust380;
import patch.BrolyFuryLanding365;
import patch.BrolyGiganticCharge362;
import patch.BrolyGiganticHeave369;
import patch.BrolyGiganticImpact374;
import patch.BrolyHeaveChoice372;
import patch.BrolyHeavy214;
import patch.BrolyHeavyVictim214;
import patch.BrolyKiCharge214;
import patch.BrolyKiEnergy214;
import patch.BrolyKnockback214;
import patch.BrolyLight214;
import patch.BrolyMedium214;
import patch.BrolySparking214;
import patch.BrolySpecial214;
import patch.BrolyWorldBoss214;
import patch.DH23Access;

public final class BrolyGiganticFury363 {
    private static final int MAP = 214;
    private static final int LIGHTS_REQUIRED = 20;
    private static final long COOLDOWN_MS = 35000L;
    private static final int COST_KI = 150;
    private static final int OFF = 0;
    private static final int PT1 = 1;
    private static final int FINAL = 2;
    private static final int GRAB_DISTANCE_X = 65;
    private static final int GRAB_DISTANCE_Y = 75;
    private static final int PT1_GROUP = 0;
    private static final int FINAL_GROUP = 1;
    private static final int QUAKE = 2;
    private static final int GRAB_HIT = 3;
    private static final int STRONG_HIT = 4;
    private static final int TRAIL_DOWN = 5;
    private static final int TRAIL_UP = 6;
    private static final int ROCKS = 7;
    private static final int EXTREME = 8;
    private static final int GROUND = 9;
    private static final String ROOT = "/broly214/fury/";
    private static final String[] NAMES = new String[]{"Pt1", "Final", "Queda", "GrabHit", "HitStrong", "TrailDown", "TrailUp", "Rochas", "Extreme", "Ground"};
    private static final int GROUP_COUNT = NAMES.length;
    private static final int[] FPS = new int[GROUP_COUNT];
    private static final int[] COUNT = new int[GROUP_COUNT];
    private static final int[][] W = new int[GROUP_COUNT][];
    private static final int[][] H = new int[GROUP_COUNT][];
    private static final int[][] ORIGIN_X = new int[GROUP_COUNT][];
    private static final int[][] ORIGIN_Y = new int[GROUP_COUNT][];
    private static final int[][] GRIP_X = new int[GROUP_COUNT][];
    private static final int[][] GRIP_Y = new int[GROUP_COUNT][];
    private static final int[][] DURATION = new int[GROUP_COUNT][];
    private static final Image[] CACHED = new Image[GROUP_COUNT];
    private static final int[] CACHE_FRAME = new int[GROUP_COUNT];
    private static boolean metadataLoaded;
    private static c_0 owner;
    private static c_0 victim;
    private static int phase;
    private static int face;
    private static int frame;
    private static int lastProcessed;
    private static long phaseStarted;
    private static long cooldownUntil;
    private static int lightsAtLastUse;
    private static boolean catchChecked;
    private static boolean grabbed;
    private static boolean released;
    private static final int FX_SLOTS = 18;
    private static final int[] fxKind;
    private static final int[] fxX;
    private static final int[] fxY;
    private static final long[] fxBorn;
    private static int fxNext;

    private BrolyGiganticFury363() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void loadMeta() {
        if (metadataLoaded) {
            return;
        }
        FilterInputStream filterInputStream = null;
        try {
            InputStream inputStream = BrolyGiganticFury363.class.getResourceAsStream("/broly214/fury/meta.bin");
            if (inputStream == null) {
                return;
            }
            filterInputStream = new DataInputStream(inputStream);
            if (((DataInputStream)filterInputStream).readInt() != 1179996761) return;
            if (((DataInputStream)filterInputStream).readUnsignedShort() != GROUP_COUNT) {
                return;
            }
            for (int i = 0; i < GROUP_COUNT; ++i) {
                BrolyGiganticFury363.FPS[i] = ((DataInputStream)filterInputStream).readUnsignedShort();
                BrolyGiganticFury363.COUNT[i] = ((DataInputStream)filterInputStream).readUnsignedShort();
                if (COUNT[i] == 0) return;
                if (COUNT[i] > 100) return;
                if (FPS[i] == 0) {
                    return;
                }
                BrolyGiganticFury363.W[i] = new int[COUNT[i]];
                BrolyGiganticFury363.H[i] = new int[COUNT[i]];
                BrolyGiganticFury363.ORIGIN_X[i] = new int[COUNT[i]];
                BrolyGiganticFury363.ORIGIN_Y[i] = new int[COUNT[i]];
                BrolyGiganticFury363.GRIP_X[i] = new int[COUNT[i]];
                BrolyGiganticFury363.GRIP_Y[i] = new int[COUNT[i]];
                BrolyGiganticFury363.DURATION[i] = new int[COUNT[i]];
                for (int j = 0; j < COUNT[i]; ++j) {
                    BrolyGiganticFury363.W[i][j] = ((DataInputStream)filterInputStream).readShort();
                    BrolyGiganticFury363.H[i][j] = ((DataInputStream)filterInputStream).readShort();
                    BrolyGiganticFury363.ORIGIN_X[i][j] = ((DataInputStream)filterInputStream).readShort();
                    BrolyGiganticFury363.ORIGIN_Y[i][j] = ((DataInputStream)filterInputStream).readShort();
                    BrolyGiganticFury363.GRIP_X[i][j] = ((DataInputStream)filterInputStream).readShort();
                    BrolyGiganticFury363.GRIP_Y[i][j] = ((DataInputStream)filterInputStream).readShort();
                    BrolyGiganticFury363.DURATION[i][j] = ((DataInputStream)filterInputStream).readShort();
                }
            }
            metadataLoaded = true;
            return;
        }
        catch (Throwable throwable) {
            metadataLoaded = false;
            return;
        }
        finally {
            if (filterInputStream != null) {
                try {
                    filterInputStream.close();
                }
                catch (Throwable throwable) {}
            }
        }
    }

    private static int frameAt(int n2, long l2) {
        if (n2 < 0 || n2 >= GROUP_COUNT || COUNT[n2] <= 0) {
            return 0;
        }
        long l3 = 0L;
        for (int i = 0; i < COUNT[n2]; ++i) {
            if (l2 >= (l3 += ((long)DURATION[n2][i] * 1000L + (long)(FPS[n2] / 2)) / (long)FPS[n2])) continue;
            return i;
        }
        return COUNT[n2];
    }

    private static long durationMs(int n2) {
        long l2 = 0L;
        if (COUNT[n2] <= 0) {
            return 0L;
        }
        for (int i = 0; i < COUNT[n2]; ++i) {
            l2 += ((long)DURATION[n2][i] * 1000L + (long)(FPS[n2] / 2)) / (long)FPS[n2];
        }
        return l2;
    }

    private static boolean alive(c_0 c_02) {
        return c_02 != null && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L;
    }

    public static synchronized void reset() {
        if (grabbed && victim != null && BrolyHeavyVictim214.holding(victim)) {
            BrolyHeavyVictim214.reset();
        }
        owner = null;
        victim = null;
        phase = 0;
        frame = 0;
        lastProcessed = -1;
        grabbed = false;
        released = false;
        catchChecked = false;
        cooldownUntil = 0L;
        lightsAtLastUse = 0;
        Arrays.fill(fxBorn, 0L);
        for (int i = 0; i < GROUP_COUNT; ++i) {
            BrolyGiganticFury363.CACHED[i] = null;
            BrolyGiganticFury363.CACHE_FRAME[i] = -1;
        }
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return phase != 0 && owner == c_02;
    }

    private static void emit(int n2, int n3, int n4, long l2) {
        int n5 = fxNext++ % 18;
        BrolyGiganticFury363.fxKind[n5] = n2;
        BrolyGiganticFury363.fxX[n5] = n3;
        BrolyGiganticFury363.fxY[n5] = n4;
        BrolyGiganticFury363.fxBorn[n5] = l2 == 0L ? 1L : l2;
    }

    private static void end() {
        if (grabbed && !released && victim != null && BrolyHeavyVictim214.holding(victim)) {
            BrolyHeavyVictim214.headbuttRelease(face, System.currentTimeMillis());
        }
        owner = null;
        victim = null;
        phase = 0;
        frame = 0;
        grabbed = false;
        released = false;
        catchChecked = false;
    }

    private static boolean available(c_0 c_02, c_0 c_03, long l2, int n2) {
        if (!metadataLoaded || c_02 == null || c_03 == null || c_02 == c_03) {
            return false;
        }
        if (ba.pU != 214 || !BrolyWorldBoss214.isBossActor(c_02)) {
            return false;
        }
        if (!BrolyGiganticFury363.alive(c_02) || !BrolyGiganticFury363.alive(c_03) || l2 < cooldownUntil) {
            return false;
        }
        if (n2 < 20 || n2 - lightsAtLastUse < 20) {
            return false;
        }
        if (BrolyKiEnergy214.currentKi() < 150) {
            return false;
        }
        if (BrolyGiganticCharge362.activeFor(c_02) || BrolySpecial214.activeFor(c_02) || BrolyHeavy214.activeFor(c_02) || BrolyMedium214.activeFor(c_02) || BrolyLight214.activeFor(c_02) || BrolyKiCharge214.activeFor(c_02) || BrolySparking214.burstActiveFor(c_02) || BrolyHeavyVictim214.busy() || BrolyKnockback214.activeForTest()) {
            return false;
        }
        int n3 = Math.abs(DH23Access.x(c_02) - DH23Access.x(c_03));
        int n4 = Math.abs(DH23Access.ypos(c_02) - DH23Access.ypos(c_03));
        return n3 <= 100 && n4 <= 90;
    }

    private static void begin(c_0 c_02, c_0 c_03, long l2, int n2, int n3) {
        if (!BrolyKiEnergy214.spend(150)) {
            return;
        }
        owner = c_02;
        victim = c_03;
        face = n3 < 0 ? -1 : 1;
        phase = 1;
        phaseStarted = l2;
        frame = 0;
        lastProcessed = -1;
        catchChecked = false;
        grabbed = false;
        released = false;
        lightsAtLastUse = n2;
        cooldownUntil = l2 + 35000L;
    }

    private static int gripX(int n2, int n3) {
        if (n3 < 0 || n3 >= COUNT[n2] || GRIP_X[n2][n3] == Short.MAX_VALUE) {
            return DH23Access.x(owner);
        }
        int n4 = GRIP_X[n2][n3] - ORIGIN_X[n2][n3];
        return DH23Access.x(owner) + face * n4;
    }

    private static int gripY(int n2, int n3) {
        if (n3 < 0 || n3 >= COUNT[n2] || GRIP_Y[n2][n3] == Short.MAX_VALUE) {
            return DH23Access.ypos(owner);
        }
        return DH23Access.ypos(owner) + GRIP_Y[n2][n3] - ORIGIN_Y[n2][n3];
    }

    private static void follow(int n2, int n3, long l2) {
        if (!grabbed || released || !BrolyGiganticFury363.alive(victim)) {
            return;
        }
        if (GRIP_X[n2][n3] == Short.MAX_VALUE) {
            return;
        }
        BrolyHeavyVictim214.followHand(victim, BrolyGiganticFury363.gripX(n2, n3), BrolyGiganticFury363.gripY(n2, n3), l2);
    }

    private static void grab(long l2) {
        catchChecked = true;
        if (!BrolyGiganticFury363.alive(victim) || !BrolyGiganticFury363.alive(owner)) {
            return;
        }
        int n2 = Math.abs(DH23Access.x(owner) - DH23Access.x(victim));
        int n3 = Math.abs(DH23Access.ypos(owner) - DH23Access.ypos(victim));
        if (n2 > 65 || n3 > 75) {
            return;
        }
        grabbed = true;
        int n4 = BrolyGiganticFury363.gripX(0, Math.min(1, COUNT[0] - 1));
        int n5 = BrolyGiganticFury363.gripY(0, Math.min(1, COUNT[0] - 1));
        BrolyFuryLanding365.rememberBeforeGrab(victim);
        BrolyHeavyVictim214.grab(victim, n4, n5, l2);
        BrolyGiganticFury363.emit(3, n4, n5, l2);
        BrolyGiganticFury363.emit(2, DH23Access.x(owner), DH23Access.ypos(owner), l2);
    }

    private static boolean strongFrame(int n2) {
        return n2 == 2 || n2 == 7 || n2 == 10 || n2 == 13 || n2 == 17;
    }

    private static void strongImpact(int n2, long l2) {
        int n3;
        if (!grabbed || !BrolyGiganticFury363.alive(victim)) {
            return;
        }
        int n4 = BrolyGiganticFury363.gripX(1, n2);
        int n5 = BrolyGiganticFury363.gripY(1, n2);
        BrolyHeavyVictim214.followHand(victim, n4, n5, l2);
        BrolyBattleStats395.fury(victim, 1L);
        BrolyGiganticFury363.emit(4, n4, n5, l2);
        BrolyGiganticFury363.emit(n2 == 10 ? 5 : 6, n4, n5, l2);
        if ((n2 == 7 || n2 == 13 || n2 == 2 || n2 == 10 || n2 == 17) && Math.abs(n5 - (n3 = n5 + 8)) <= Short.MAX_VALUE) {
            BrolyGiganticFury363.emit(9, n4, n3, l2);
            BrolyFuryDust380.spawnAtImpact(n4, n3, l2);
            BrolyGiganticFury363.emit(7, n4, n3, l2);
        }
    }

    private static void update(long l2) {
        if (!BrolyGiganticFury363.alive(owner)) {
            BrolyGiganticFury363.end();
            return;
        }
        if (victim == null || !BrolyGiganticFury363.alive(victim)) {
            BrolyGiganticFury363.end();
            return;
        }
        if (phase == 1) {
            int n2 = BrolyGiganticFury363.frameAt(0, Math.max(0L, l2 - phaseStarted));
            frame = Math.min(n2, COUNT[0] - 1);
            if (frame >= 1 && !catchChecked) {
                BrolyGiganticFury363.grab(l2);
            }
            if (grabbed) {
                BrolyGiganticFury363.follow(0, frame, l2);
            }
            if (n2 >= COUNT[0]) {
                if (!grabbed) {
                    BrolyGiganticFury363.end();
                    return;
                }
                phase = 2;
                phaseStarted = l2;
                frame = 0;
                lastProcessed = -1;
            }
            return;
        }
        if (phase == 2) {
            int n3 = BrolyGiganticFury363.frameAt(1, Math.max(0L, l2 - phaseStarted));
            frame = Math.min(n3, COUNT[1] - 1);
            if (n3 >= COUNT[1]) {
                BrolyGiganticFury363.end();
                return;
            }
            for (int i = lastProcessed + 1; i <= frame; ++i) {
                if (BrolyGiganticFury363.strongFrame(i)) {
                    BrolyGiganticFury363.strongImpact(i, l2);
                }
                if (i == 20 && !released) {
                    released = true;
                    if (BrolyHeavyVictim214.holding(victim)) {
                        BrolyHeavyVictim214.headbuttRelease(face, l2);
                    }
                }
                if (i != 21) continue;
                BrolyGiganticFury363.emit(8, DH23Access.x(victim), DH23Access.ypos(victim), l2);
            }
            lastProcessed = frame;
            if (frame <= 19) {
                BrolyGiganticFury363.follow(1, frame, l2);
            }
        }
    }

    public static synchronized boolean flightMux(c_0 c_02, c_0 c_03, long l2, long l3, int n2) {
        BrolyGiganticFury363.loadMeta();
        if (phase != 0) {
            if (c_02 != owner) {
                BrolyGiganticFury363.end();
                return false;
            }
            BrolyGiganticFury363.update(l2);
            return true;
        }
        int n3 = BrolyLight214.completedCountForTest();
        if (!BrolyGiganticFury363.available(c_02, c_03, l2, n3)) {
            return false;
        }
        BrolyGiganticFury363.begin(c_02, c_03, l2, n3, n2);
        return phase != 0;
    }

    private static Image image(int n2, int n3) {
        if (n3 < 0 || n3 >= COUNT[n2]) {
            return null;
        }
        if (CACHE_FRAME[n2] == n3 && CACHED[n2] != null) {
            return CACHED[n2];
        }
        BrolyGiganticFury363.CACHE_FRAME[n2] = n3;
        BrolyGiganticFury363.CACHED[n2] = null;
        String string = n3 < 10 ? "00" : (n3 < 100 ? "0" : "");
        try {
            BrolyGiganticFury363.CACHED[n2] = Image.createImage((String)(ROOT + NAMES[n2] + "/frame_" + string + n3 + ".png"));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return CACHED[n2];
    }

    private static void draw(q_0 q_02, int n2, int n3, int n4, int n5, boolean bl2) {
        if (q_02 == null || n3 < 0 || n3 >= COUNT[n2]) {
            return;
        }
        Image image = BrolyGiganticFury363.image(n2, n3);
        if (image == null) {
            return;
        }
        int n6 = ORIGIN_X[n2][n3];
        int n7 = ORIGIN_Y[n2][n3];
        try {
            if (bl2) {
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), 2, n4 - image.getWidth() + n6, n5 - n7, 20);
            } else {
                q_02.a(image, n4 - n6, n5 - n7, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean render(q_0 q_02, c_0 c_02) {
        BrolyGiganticFury363.loadMeta();
        if (!metadataLoaded || q_02 == null || !BrolyGiganticFury363.activeFor(c_02)) {
            return false;
        }
        int n2 = phase == 1 ? 0 : 1;
        BrolyGiganticFury363.draw(q_02, n2, frame, DH23Access.x(c_02), DH23Access.ypos(c_02), face < 0);
        return true;
    }

    public static synchronized void renderEffects(q_0 q_02, c_0 c_02) {
        BrolyGiganticFury363.loadMeta();
        if (q_02 == null || !metadataLoaded || ba.pU != 214) {
            return;
        }
        long l2 = System.currentTimeMillis();
        for (int i = 0; i < 18; ++i) {
            if (fxBorn[i] == 0L) continue;
            int n2 = fxKind[i];
            long l3 = l2 - fxBorn[i];
            if (l3 < 0L || l3 >= BrolyGiganticFury363.durationMs(n2)) {
                BrolyGiganticFury363.fxBorn[i] = 0L;
                continue;
            }
            int n3 = BrolyGiganticFury363.frameAt(n2, l3);
            n3 = BrolyFuryLanding365.overrideGroundFrame(n3, n2);
            BrolyGiganticFury363.draw(q_02, n2, n3, fxX[i], fxY[i], false);
        }
    }

    public static boolean renderWithChargeMux(q_0 q_02, c_0 c_02) {
        if (!(BrolyGiganticImpact374.render(q_02, c_02) || BrolyGiganticFury363.render(q_02, c_02) || BrolyGiganticHeave369.render(q_02, c_02))) {
            return BrolyGiganticCharge362.render(q_02, c_02);
        }
        return true;
    }

    public static void renderEffectsWithChargeMux(q_0 q_02, c_0 c_02) {
        BrolyGiganticFury363.renderEffects(q_02, c_02);
        BrolyGiganticHeave369.renderEffects(q_02, c_02);
        BrolyGiganticImpact374.renderEffects(q_02, c_02);
        BrolyGiganticCharge362.renderEffects(q_02, c_02);
    }

    public static void resetWithChargeMux() {
        BrolyGiganticFury363.reset();
        BrolyGiganticHeave369.reset();
        BrolyHeaveChoice372.reset();
        BrolyGiganticImpact374.reset();
        BrolyGiganticCharge362.reset();
    }

    public static int requiredLightsForTest() {
        return 20;
    }

    public static long cooldownMsForTest() {
        return 35000L;
    }

    public static int kiCostForTest() {
        return 150;
    }

    public static synchronized int phaseForTest() {
        return phase;
    }

    public static synchronized int frameForTest() {
        return frame;
    }

    public static synchronized int lastLightForTest() {
        return lightsAtLastUse;
    }

    public static synchronized long cooldownUntilForTest() {
        return cooldownUntil;
    }

    public static synchronized int groupFrameCountForTest(int n2) {
        BrolyGiganticFury363.loadMeta();
        return COUNT[n2];
    }

    public static synchronized int imagePointXForTest(int n2, int n3) {
        BrolyGiganticFury363.loadMeta();
        return GRIP_X[n2][n3];
    }

    public static synchronized int imagePointYForTest(int n2, int n3) {
        BrolyGiganticFury363.loadMeta();
        return GRIP_Y[n2][n3];
    }

    static {
        fxKind = new int[18];
        fxX = new int[18];
        fxY = new int[18];
        fxBorn = new long[18];
    }

    public static boolean flightWithChargeMux(c_0 c_02, c_0 c_03, long l2, long l3, int n2) {
        return BrolyHeaveChoice372.flightMux(c_02, c_03, l2, l3, n2);
    }
}


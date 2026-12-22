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
import java.lang.reflect.Field;
import java.util.Random;
import javax.microedition.lcdui.Image;
import patch.BrolyBattleStats395;
import patch.BrolyChargeDust380;
import patch.BrolyChargeGroundDust379;
import patch.BrolyFlight214;
import patch.BrolyHeavy214;
import patch.BrolyHeavyVictim214;
import patch.BrolyKiCharge214;
import patch.BrolyKiEnergy214;
import patch.BrolyKnockback214;
import patch.BrolyLight214;
import patch.BrolyMedium214;
import patch.BrolySparking214;
import patch.BrolySpecial214;
import patch.DH23Access;

public final class BrolyGiganticCharge362 {
    private static final int MAP = 214;
    private static final int REQUIRED_LIGHTS = 20;
    private static final long COOLDOWN_MS = 30000L;
    private static final int COST_KI = 200;
    private static final int TELE_DISTANCE = 150;
    private static final int DASH_SPEED = 610;
    private static final long DASH_MAX_MS = 1450L;
    private static final int DASH_MAX_DISTANCE = 900;
    private static final long TELE_FRAME_MS = 60L;
    private static final int NONE = 0;
    private static final int TELE = 1;
    private static final int PT1 = 2;
    private static final int PT2 = 3;
    private static final int FINAL = 4;
    private static final int CHARGE = 0;
    private static final int RUSH = 1;
    private static final int END = 2;
    private static final int ENERGY = 3;
    private static final int BOOM = 4;
    private static final int WALL = 5;
    private static final String ROOT = "/broly214/gigantic_charge/";
    private static final String[] DIRS = new String[]{"pt1", "pt2", "final", "energy", "explosion", "terrain"};
    private static final int[] FALLBACK_FPS = new int[]{17, 17, 17, 24, 17, 12};
    private static final int[] COUNTS = new int[]{15, 2, 6, 20, 18, 3};
    private static final Image[][] FRAMES = new Image[][]{new Image[15], new Image[2], new Image[6], new Image[20], new Image[18], new Image[3]};
    private static final Image[] TELE_FRAMES = new Image[4];
    private static final int[][] PIVOT_X = new int[][]{new int[15], new int[2], new int[6], new int[20], new int[18], new int[3]};
    private static final int[][] PIVOT_Y = new int[][]{new int[15], new int[2], new int[6], new int[20], new int[18], new int[3]};
    private static final int[][] DURATIONS = new int[][]{new int[15], new int[2], new int[6], new int[20], new int[18], new int[3]};
    private static final int[] FPS = new int[6];
    private static final boolean[] META_LOADED = new boolean[6];
    private static final Random RANDOM = new Random();
    private static c_0 owner;
    private static c_0 victim;
    private static int phase;
    private static int face;
    private static long phaseStarted;
    private static long lastDashTick;
    private static int frame;
    private static int dashDistance;
    private static int dashEndX;
    private static int impactX;
    private static int impactY;
    private static boolean teleMoved;
    private static boolean exploded;
    private static boolean knocked;
    private static boolean impactWasPlayer;
    private static boolean energySpawned;
    private static long energyStarted;
    private static long explosionStarted;
    private static long terrainStarted;
    private static int energyX;
    private static int energyY;
    private static int explosionX;
    private static int explosionY;
    private static int terrainX;
    private static int terrainY;
    private static int lightsAtLastUse;
    private static long cooldownUntil;
    private static Field anchorX;

    private BrolyGiganticCharge362() {
    }

    public static synchronized void reset() {
        owner = null;
        victim = null;
        phase = 0;
        frame = 0;
        terrainStarted = 0L;
        explosionStarted = 0L;
        energyStarted = 0L;
        lightsAtLastUse = 0;
        cooldownUntil = 0L;
        anchorX = null;
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return phase != 0 && owner == c_02;
    }

    private static boolean alive(c_0 c_02) {
        return c_02 != null && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L;
    }

    private static void moveX(c_0 c_02, int n2) {
        DH23Access.setX(c_02, n2);
        try {
            if (anchorX == null) {
                for (Field field : c_0.class.getDeclaredFields()) {
                    if (field.getType() != Integer.TYPE || !field.getName().equals("g")) continue;
                    field.setAccessible(true);
                    anchorX = field;
                    break;
                }
            }
            if (anchorX != null) {
                anchorX.setInt(c_02, n2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void teleport150(c_0 c_02) {
        int n2 = DH23Access.x(c_02);
        int n3 = n2 - face * 150;
        if (n3 < 40 || n3 > 1880) {
            n3 = n2 + face * 150;
        }
        n3 = Math.max(40, Math.min(1880, n3));
        BrolyGiganticCharge362.moveX(c_02, n3);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void loadMeta(int n2) {
        if (META_LOADED[n2]) {
            return;
        }
        BrolyGiganticCharge362.META_LOADED[n2] = true;
        BrolyGiganticCharge362.FPS[n2] = FALLBACK_FPS[n2];
        for (int i = 0; i < COUNTS[n2]; ++i) {
            BrolyGiganticCharge362.DURATIONS[n2][i] = 1;
        }
        InputStream inputStream = null;
        FilterInputStream filterInputStream = null;
        try {
            inputStream = BrolyGiganticCharge362.class.getResourceAsStream(ROOT + DIRS[n2] + "/meta.bin");
            if (inputStream == null) {
                return;
            }
            filterInputStream = new DataInputStream(inputStream);
            int n3 = ((DataInputStream)filterInputStream).readUnsignedByte();
            int n4 = ((DataInputStream)filterInputStream).readUnsignedByte();
            if (n4 != COUNTS[n2]) return;
            if (n3 <= 0) {
                return;
            }
            BrolyGiganticCharge362.FPS[n2] = n3;
            int n5 = 0;
            while (n5 < n4) {
                BrolyGiganticCharge362.DURATIONS[n2][n5] = Math.max(1, ((DataInputStream)filterInputStream).readUnsignedShort());
                BrolyGiganticCharge362.PIVOT_X[n2][n5] = ((DataInputStream)filterInputStream).readShort();
                BrolyGiganticCharge362.PIVOT_Y[n2][n5] = ((DataInputStream)filterInputStream).readShort();
                ++n5;
            }
            return;
        }
        catch (Throwable throwable) {
            return;
        }
        finally {
            block23: {
                try {
                    if (filterInputStream != null) {
                        filterInputStream.close();
                        break block23;
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                }
                catch (Throwable throwable) {}
            }
        }
    }

    private static Image image(int n2, int n3) {
        BrolyGiganticCharge362.loadMeta(n2);
        if (n3 < 0 || n3 >= COUNTS[n2]) {
            return null;
        }
        Image image = FRAMES[n2][n3];
        if (image != null) {
            return image;
        }
        try {
            String string = n3 < 10 ? "00" : (n3 < 100 ? "0" : "");
            BrolyGiganticCharge362.FRAMES[n2][n3] = image = Image.createImage((String)(ROOT + DIRS[n2] + "/frame_" + string + n3 + ".png"));
            return image;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static long durationMs(int n2) {
        BrolyGiganticCharge362.loadMeta(n2);
        long l2 = 0L;
        for (int i = 0; i < COUNTS[n2]; ++i) {
            l2 += (long)DURATIONS[n2][i];
        }
        return l2 * 1000L / (long)FPS[n2];
    }

    private static int frameAt(int n2, long l2, boolean bl2) {
        BrolyGiganticCharge362.loadMeta(n2);
        long l3 = Math.max(0L, l2) * (long)FPS[n2] / 1000L;
        int n3 = 0;
        for (int n4 : DURATIONS[n2]) {
            n3 += n4;
        }
        if (bl2 && n3 > 0) {
            l3 %= (long)n3;
        }
        for (int i = 0; i < COUNTS[n2]; ++i) {
            if (l3 < (long)DURATIONS[n2][i]) {
                return i;
            }
            l3 -= (long)DURATIONS[n2][i];
        }
        return COUNTS[n2] - 1;
    }

    private static void start(c_0 c_02, c_0 c_03, long l2, int n2, int n3) {
        owner = c_02;
        victim = c_03;
        face = n2 < 0 ? -1 : 1;
        phase = 1;
        phaseStarted = l2;
        lastDashTick = l2;
        frame = 0;
        energySpawned = false;
        impactWasPlayer = false;
        knocked = false;
        exploded = false;
        teleMoved = false;
        dashDistance = 0;
        terrainStarted = 0L;
        explosionStarted = 0L;
        energyStarted = 0L;
        lightsAtLastUse = n3;
        cooldownUntil = l2 + 30000L;
    }

    private static boolean available(c_0 c_02, c_0 c_03, long l2, int n2) {
        if (ba.pU != 214 || !BrolyGiganticCharge362.alive(c_02) || !BrolyGiganticCharge362.alive(c_03)) {
            return false;
        }
        if (l2 < cooldownUntil || n2 - lightsAtLastUse < 20) {
            return false;
        }
        if (BrolyKiEnergy214.currentKi() < 200) {
            return false;
        }
        return !BrolySpecial214.activeFor(c_02) && !BrolySparking214.burstActiveFor(c_02) && !BrolyKiCharge214.activeFor(c_02) && !BrolyFlight214.activeFor(c_02) && !BrolyLight214.activeFor(c_02) && !BrolyMedium214.activeFor(c_02) && !BrolyHeavy214.activeFor(c_02) && !BrolyHeavyVictim214.busy();
    }

    private static void enterRush(c_0 c_02, c_0 c_03, long l2) {
        phase = 3;
        phaseStarted = lastDashTick = l2;
        dashDistance = 0;
        int n2 = DH23Access.x(c_02);
        dashEndX = c_03 != null ? DH23Access.x(c_03) : n2 + face * 400;
        face = dashEndX >= n2 ? 1 : -1;
    }

    private static void enterFinal(c_0 c_02, c_0 c_03, long l2, boolean bl2, boolean bl3) {
        phase = 4;
        phaseStarted = l2;
        impactWasPlayer = bl2;
        knocked = false;
        exploded = false;
        impactX = bl2 && c_03 != null ? DH23Access.x(c_03) : DH23Access.x(c_02);
        int n2 = impactY = bl2 && c_03 != null ? DH23Access.ypos(c_03) : DH23Access.ypos(c_02);
        if (bl2 && c_03 != null) {
            BrolyBattleStats395.charge(c_03, 1L);
        }
        if (bl3) {
            terrainStarted = l2;
            terrainX = impactX;
            terrainY = impactY;
        }
    }

    private static void finish() {
        phase = 0;
        victim = null;
    }

    private static void update(c_0 c_02, c_0 c_03, long l2) {
        if (!BrolyGiganticCharge362.alive(c_02)) {
            BrolyGiganticCharge362.finish();
            return;
        }
        long l3 = Math.max(0L, l2 - phaseStarted);
        if (phase == 1) {
            frame = (int)Math.min(3L, l3 / 60L);
            if (frame >= 2 && !teleMoved) {
                BrolyGiganticCharge362.teleport150(c_02);
                teleMoved = true;
            }
            if (l3 >= 240L) {
                if (!BrolyKiEnergy214.spend(200)) {
                    BrolyGiganticCharge362.finish();
                    return;
                }
                phase = 2;
                phaseStarted = l2;
                frame = 0;
            }
            return;
        }
        if (phase == 2) {
            frame = BrolyGiganticCharge362.frameAt(0, l3, false);
            if (frame >= 10 && !energySpawned) {
                energySpawned = true;
                energyStarted = l2;
                energyX = DH23Access.x(c_02);
                energyY = DH23Access.ypos(c_02);
            }
            if (l3 >= BrolyGiganticCharge362.durationMs(0)) {
                BrolyGiganticCharge362.enterRush(c_02, c_03, l2);
            }
            return;
        }
        if (phase == 3) {
            boolean bl2;
            frame = BrolyGiganticCharge362.frameAt(1, l3, true);
            if (c_03 == null || !BrolyGiganticCharge362.alive(c_03)) {
                BrolyGiganticCharge362.finish();
                return;
            }
            int n2 = DH23Access.x(c_02);
            long l4 = Math.max(0L, Math.min(100L, l2 - lastDashTick));
            lastDashTick = l2;
            int n3 = (int)Math.max(1L, l4 * 610L / 1000L);
            int n4 = Math.max(40, Math.min(1880, n2 + n3 * face));
            BrolyGiganticCharge362.moveX(c_02, n4);
            dashDistance += Math.abs(n4 - n2);
            int n5 = DH23Access.x(c_03);
            int n6 = DH23Access.ypos(c_03);
            boolean bl3 = Math.abs(n6 - DH23Access.ypos(c_02)) <= 65;
            boolean bl4 = bl2 = Math.min(n2, n4) - 42 <= n5 && n5 <= Math.max(n2, n4) + 42;
            if (bl3 && bl2) {
                BrolyGiganticCharge362.enterFinal(c_02, c_03, l2, true, false);
            } else if (n4 <= 40 || n4 >= 1880) {
                BrolyGiganticCharge362.enterFinal(c_02, c_03, l2, false, true);
            } else if (l3 >= 1450L || dashDistance >= 900) {
                BrolyGiganticCharge362.finish();
            }
            return;
        }
        if (phase == 4) {
            frame = BrolyGiganticCharge362.frameAt(2, l3, false);
            if (frame >= 2 && !exploded) {
                exploded = true;
                explosionX = impactX;
                explosionY = impactY;
                explosionStarted = l2;
            }
            if (frame >= 3 && !knocked) {
                knocked = true;
                if (impactWasPlayer && BrolyGiganticCharge362.alive(victim)) {
                    BrolyKnockback214.start(victim, face, 100, true, l2);
                }
            }
            if (l3 >= BrolyGiganticCharge362.durationMs(2)) {
                BrolyGiganticCharge362.finish();
            }
        }
    }

    public static synchronized boolean flightMux(c_0 c_02, c_0 c_03, long l2, long l3, int n2) {
        boolean bl2;
        boolean bl3;
        if (owner != null && (owner != c_02 || ba.pU != 214)) {
            BrolyGiganticCharge362.reset();
        }
        if (BrolyGiganticCharge362.activeFor(c_02)) {
            BrolyGiganticCharge362.update(c_02, c_03, l2);
            return true;
        }
        int n3 = BrolyLight214.completedCountForTest();
        if (!BrolyGiganticCharge362.available(c_02, c_03, l2, n3)) {
            return false;
        }
        boolean bl4 = bl3 = l2 >= BrolySpecial214.eraserCooldownUntilForTest() && n3 - BrolySpecial214.lightsAtLastEraserForTest() >= 18;
        if (bl3 && RANDOM.nextBoolean()) {
            return false;
        }
        boolean bl5 = bl2 = l2 >= BrolySparking214.cooldownUntilForTest() && n3 - BrolySparking214.lightsAtLastUseForTest() >= 12 && Math.abs(DH23Access.x(c_02) - DH23Access.x(c_03)) <= 55 && Math.abs(DH23Access.ypos(c_02) - DH23Access.ypos(c_03)) <= 35;
        if (bl2 && RANDOM.nextBoolean()) {
            return false;
        }
        BrolyGiganticCharge362.start(c_02, c_03, l2, n2, n3);
        return true;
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

    private static void drawGroup(q_0 q_02, int n2, int n3, int n4, int n5, boolean bl2) {
        Image image = BrolyGiganticCharge362.image(n2, n3);
        if (image != null) {
            BrolyGiganticCharge362.draw(q_02, image, n4, n5, PIVOT_X[n2][n3], PIVOT_Y[n2][n3], bl2);
        }
    }

    public static synchronized boolean render(q_0 q_02, c_0 c_02) {
        if (q_02 == null || !BrolyGiganticCharge362.activeFor(c_02)) {
            return false;
        }
        int n2 = DH23Access.x(c_02);
        int n3 = DH23Access.ypos(c_02);
        if (phase == 1) {
            try {
                int n4 = Math.min(3, frame);
                Image image = TELE_FRAMES[n4];
                if (image == null) {
                    BrolyGiganticCharge362.TELE_FRAMES[n4] = image = Image.createImage((String)("/broly214/player/Teletransporte_Chao/frame_00" + n4 + ".png"));
                }
                BrolyGiganticCharge362.draw(q_02, image, n2, n3, image.getWidth() / 2, image.getHeight(), face < 0);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            return true;
        }
        int n5 = phase == 2 ? 0 : (phase == 3 ? 1 : 2);
        BrolyGiganticCharge362.drawGroup(q_02, n5, Math.max(0, Math.min(COUNTS[n5] - 1, frame)), n2, n3, face < 0);
        return true;
    }

    private static boolean effectAlive(long l2, int n2, long l3) {
        return l2 > 0L && l3 - l2 >= 0L && l3 - l2 < BrolyGiganticCharge362.durationMs(n2);
    }

    public static synchronized void renderEffects(q_0 q_02, c_0 c_02) {
        if (q_02 == null || ba.pU != 214 || owner != c_02) {
            return;
        }
        long l2 = System.currentTimeMillis();
        if (BrolyGiganticCharge362.effectAlive(energyStarted, 3, l2)) {
            int n2 = BrolyGiganticCharge362.frameAt(3, l2 - energyStarted, false);
            int n3 = phase == 2 || phase == 3 ? DH23Access.x(c_02) : energyX;
            int n4 = phase == 2 || phase == 3 ? DH23Access.ypos(c_02) : energyY;
            n4 = BrolyChargeGroundDust379.groundYPlus30(n3, n4);
            BrolyChargeDust380.skipLegacyDustGroup(q_02, 3, n2, n3 - 10 * face, n4 - 30, false);
            BrolyChargeDust380.skipLegacyDustGroup(q_02, 3, n2, n3 + 10 * face, n4 - 30, true);
        }
        BrolyChargeDust380.render(q_02, c_02, phase, face, l2, energyStarted);
        if (BrolyGiganticCharge362.effectAlive(terrainStarted, 5, l2)) {
            BrolyGiganticCharge362.drawGroup(q_02, 5, BrolyGiganticCharge362.frameAt(5, l2 - terrainStarted, false), terrainX, terrainY, false);
        }
        if (BrolyGiganticCharge362.effectAlive(explosionStarted, 4, l2)) {
            BrolyGiganticCharge362.drawGroup(q_02, 4, BrolyGiganticCharge362.frameAt(4, l2 - explosionStarted, false), explosionX, explosionY, false);
        }
    }

    public static synchronized int phaseForTest() {
        return phase;
    }

    public static synchronized long cooldownUntilForTest() {
        return cooldownUntil;
    }

    public static synchronized int lightsAtLastUseForTest() {
        return lightsAtLastUse;
    }

    public static int requiredLightsForTest() {
        return 20;
    }

    public static long cooldownMsForTest() {
        return 30000L;
    }

    public static int teleDistanceForTest() {
        return 150;
    }
}


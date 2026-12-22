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
import patch.BrolyGiganticCharge362;
import patch.BrolyGiganticFury363;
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
import patch.EgoFlight;

public final class BrolyGiganticHeave369 {
    private static final int MAP = 214;
    private static final int OFF = 0;
    private static final int PT1 = 1;
    private static final int FINAL = 2;
    private static final int LANDING = 3;
    private static final int LIGHTS = 20;
    private static final long COOLDOWN_MS = 35000L;
    private static final int COST_KI = 150;
    private static final int DRAG_PX = 150;
    private static final int[] PT1_D = new int[]{2, 2, 1};
    private static final int[] FINAL_D = new int[]{1, 1, 3, 3, 1, 3, 1, 1, 2, 2, 1};
    private static final int[] PT1_OX = new int[]{18, 18, 18};
    private static final int[] PT1_OY = new int[]{60, 57, 57};
    private static final int[] FINAL_OX = new int[]{20, 45, 30, 28, 34, 22, 26, 34, 27, 23, 15};
    private static final int[] FINAL_OY = new int[]{56, 66, 47, 61, 62, 50, 51, 47, 52, 70, 69};
    private static final int[] FINAL_GX = new int[]{22, -34, -34, -5, -26, -26, -10, 4, -20, -15, -15};
    private static final int[] FINAL_GY = new int[]{-36, -1, -1, -30, 0, 0, -12, 0, -7, -50, -50};
    private static final int[] FINAL_TIMES = BrolyGiganticHeave369.cumulative(FINAL_D, 17);
    private static final int[] PT1_TIMES = BrolyGiganticHeave369.cumulative(PT1_D, 15);
    private static final int PT1_MS = PT1_TIMES[PT1_TIMES.length - 1];
    private static final int FINAL_MS = FINAL_TIMES[FINAL_TIMES.length - 1];
    private static final int FALL_MS = 400;
    private static final Image[][] IMAGES = new Image[][]{new Image[3], new Image[11]};
    private static final Image[] HIT = new Image[9];
    private static final Image[] DUST = new Image[6];
    private static final Image[] WIND = new Image[7];
    private static final Image[] GROUND = new Image[12];
    private static final Image[] ROCKS = new Image[18];
    private static final int IMPACT_SLOTS = 2;
    private static final long IMPACT_MS = 1000L;
    private static final int[] HIT_OX = new int[]{209, 210, 208, 211, 210, 206, 138, 134, 97};
    private static final int[] HIT_OY = new int[]{191, 193, 191, 193, 193, 189, 92, 88, 88};
    private static final int[] DUST_OX = new int[]{149, 148, 153, 156, 159, 160};
    private static final int[] DUST_OY = new int[]{42, 43, 44, 42, 42, 44};
    private static final int[] WIND_OX = new int[]{58, 80, 99, 121, 131, 141, 140};
    private static final int[] WIND_OY = new int[]{33, 35, 39, 42, 46, 47, -17};
    private static c_0 boss;
    private static c_0 victim;
    private static int phase;
    private static int frame;
    private static int face;
    private static int lastProcessed;
    private static long startedAt;
    private static long cooldownUntil;
    private static int lightAtLastUse;
    private static boolean grabbed;
    private static int startBossX;
    private static int startVictimY;
    private static int floorY;
    private static int dragStartX;
    private static int dragEndX;
    private static int victimThrowX;
    private static int victimThrowY;
    private static long hitBorn;
    private static long windBorn;
    private static int hitX;
    private static int hitY;
    private static int windX;
    private static int windY;
    private static final long[] impactBorn;
    private static final int[] impactX;
    private static final int[] impactY;
    private static Field stunField;
    private static Field nativeX;
    private static Field nativeY;

    private BrolyGiganticHeave369() {
    }

    private static int[] cumulative(int[] nArray, int n2) {
        int[] nArray2 = new int[nArray.length + 1];
        int n3 = 0;
        for (int i = 0; i < nArray.length; ++i) {
            nArray2[i + 1] = ((n3 += nArray[i]) * 1000 + n2 / 2) / n2;
        }
        return nArray2;
    }

    private static int index(int[] nArray, long l2) {
        if (l2 < 0L) {
            return 0;
        }
        for (int i = 0; i < nArray.length - 1; ++i) {
            if (l2 >= (long)nArray[i + 1]) continue;
            return i;
        }
        return nArray.length - 1;
    }

    private static boolean alive(c_0 c_02) {
        try {
            return c_02 != null && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void position(c_0 c_02, int n2, int n3) {
        if (c_02 == null) {
            return;
        }
        try {
            DH23Access.setX(c_02, n2);
            DH23Access.setY(c_02, n3);
            if (nativeX == null) {
                nativeX = c_0.class.getDeclaredField("g");
                nativeY = c_0.class.getDeclaredField("h");
                nativeX.setAccessible(true);
                nativeY.setAccessible(true);
            }
            nativeX.setInt(c_02, n2);
            nativeY.setInt(c_02, n3);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void stun(long l2) {
        if (!grabbed || !BrolyGiganticHeave369.alive(victim)) {
            return;
        }
        try {
            victim.blackRoseSpecialStunPulse();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (stunField == null) {
                stunField = c_0.class.getDeclaredField("blackRoseStunUntil");
                stunField.setAccessible(true);
            }
            stunField.setLong(victim, Math.max(stunField.getLong(victim), l2 + 230L));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void release(long l2) {
        if (!grabbed || victim == null) {
            return;
        }
        try {
            long l3;
            if (stunField != null && (l3 = stunField.getLong(victim)) >= l2 && l3 <= l2 + 280L) {
                stunField.setLong(victim, l2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int groundAt(int n2, int n3) {
        try {
            int n4 = EgoFlight.groundAt(n2, Math.max(68, n3 - 18));
            if (n4 >= 0) {
                return n4;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return n3;
    }

    private static int clamp(int n2) {
        int n3 = ba.pM;
        return Math.max(24, Math.min(n3 > 70 ? n3 - 24 : 1920, n2));
    }

    private static boolean flipped(int n2, int n3) {
        return n2 == 0 ? n3 < 0 : n3 > 0;
    }

    public static synchronized void reset() {
        BrolyGiganticHeave369.release(System.currentTimeMillis());
        boss = null;
        victim = null;
        phase = 0;
        frame = 0;
        grabbed = false;
        startedAt = 0L;
        cooldownUntil = 0L;
        lightAtLastUse = 0;
        windBorn = 0L;
        hitBorn = 0L;
        for (int i = 0; i < 2; ++i) {
            BrolyGiganticHeave369.impactBorn[i] = 0L;
        }
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return phase != 0 && boss == c_02;
    }

    private static boolean available(c_0 c_02, c_0 c_03, long l2, int n2) {
        if (c_02 == null || c_03 == null || c_02 == c_03 || ba.pU != 214 || !BrolyWorldBoss214.isBossActor(c_02)) {
            return false;
        }
        if (!BrolyGiganticHeave369.alive(c_02) || !BrolyGiganticHeave369.alive(c_03) || l2 < cooldownUntil || n2 < 20 || n2 - lightAtLastUse < 20) {
            return false;
        }
        if (BrolyKiEnergy214.currentKi() < 150) {
            return false;
        }
        if (BrolyGiganticFury363.activeFor(c_02) || BrolyGiganticCharge362.activeFor(c_02) || BrolySpecial214.activeFor(c_02) || BrolyHeavy214.activeFor(c_02) || BrolyMedium214.activeFor(c_02) || BrolyLight214.activeFor(c_02) || BrolyKiCharge214.activeFor(c_02) || BrolySparking214.burstActiveFor(c_02) || BrolyHeavyVictim214.busy() || BrolyKnockback214.activeForTest()) {
            return false;
        }
        return Math.abs(DH23Access.x(c_02) - DH23Access.x(c_03)) <= 100 && Math.abs(DH23Access.ypos(c_02) - DH23Access.ypos(c_03)) <= 90;
    }

    private static boolean begin(c_0 c_02, c_0 c_03, long l2, int n2, int n3) {
        if (!BrolyKiEnergy214.spend(150)) {
            return false;
        }
        boss = c_02;
        victim = c_03;
        face = n3 < 0 ? -1 : 1;
        phase = 1;
        frame = 0;
        lastProcessed = -1;
        startedAt = l2;
        grabbed = false;
        lightAtLastUse = n2;
        startBossX = DH23Access.x(c_02);
        cooldownUntil = l2 + 35000L;
        startVictimY = DH23Access.ypos(c_03);
        floorY = BrolyGiganticHeave369.groundAt(DH23Access.x(c_03), startVictimY);
        dragStartX = startBossX;
        dragEndX = BrolyGiganticHeave369.clamp(startBossX + face * 150);
        return true;
    }

    private static void end(long l2) {
        BrolyGiganticHeave369.release(l2);
        boss = null;
        victim = null;
        phase = 0;
        frame = 0;
        grabbed = false;
    }

    private static void grab(long l2) {
        if (grabbed || !BrolyGiganticHeave369.alive(victim) || !BrolyGiganticHeave369.alive(boss)) {
            return;
        }
        if (Math.abs(DH23Access.x(boss) - DH23Access.x(victim)) > 65 || Math.abs(DH23Access.ypos(boss) - DH23Access.ypos(victim)) > 75) {
            BrolyGiganticHeave369.end(l2);
            return;
        }
        grabbed = true;
        BrolyGiganticHeave369.stun(l2);
        BrolyGiganticHeave369.position(victim, DH23Access.x(boss) + face * 25, DH23Access.ypos(boss) - 5);
    }

    private static void impact(int n2, long l2) {
        if (!grabbed) {
            return;
        }
        int n3 = DH23Access.x(victim);
        int n4 = DH23Access.ypos(victim);
        BrolyGiganticHeave369.stun(l2);
        try {
            BrolyBattleStats395.heave(victim, 1L);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        int n5 = n2 == 1 ? 0 : 1;
        BrolyGiganticHeave369.impactX[n5] = n3;
        BrolyGiganticHeave369.impactY[n5] = n4;
        BrolyGiganticHeave369.impactBorn[n5] = l2;
        if (n2 == 1) {
            hitX = n3;
            hitY = n4 - 12;
            hitBorn = l2;
        }
    }

    private static void tick(long l2) {
        if (!BrolyGiganticHeave369.alive(boss) || !BrolyGiganticHeave369.alive(victim) || ba.pU != 214) {
            BrolyGiganticHeave369.end(l2);
            return;
        }
        if (phase == 1) {
            int n2 = BrolyGiganticHeave369.index(PT1_TIMES, l2 - startedAt);
            frame = Math.min(2, n2);
            if (n2 >= 1 && !grabbed) {
                BrolyGiganticHeave369.grab(l2);
            }
            if (phase == 0) {
                return;
            }
            if (grabbed) {
                BrolyGiganticHeave369.position(victim, DH23Access.x(boss) + face * 25, DH23Access.ypos(boss) - 5);
                BrolyGiganticHeave369.stun(l2);
            }
            if (n2 >= 3) {
                if (!grabbed) {
                    BrolyGiganticHeave369.end(l2);
                    return;
                }
                phase = 2;
                frame = 0;
                lastProcessed = -1;
                startedAt = l2;
            }
            return;
        }
        if (phase == 2) {
            long l3 = Math.max(0L, l2 - startedAt);
            int n3 = BrolyGiganticHeave369.index(FINAL_TIMES, l3);
            frame = Math.min(10, n3);
            if (n3 >= 11) {
                phase = 3;
                frame = 10;
                startedAt = l2;
                victimThrowX = DH23Access.x(victim);
                victimThrowY = DH23Access.ypos(victim);
                return;
            }
            boolean bl2 = lastProcessed < 1 && frame >= 1;
            boolean bl3 = lastProcessed < 7 && frame >= 7;
            boolean bl4 = lastProcessed < 9 && frame >= 9;
            lastProcessed = frame;
            if (frame >= 7 && frame < 9) {
                long l4 = FINAL_TIMES[7];
                long l5 = Math.max(1L, (long)FINAL_TIMES[9] - l4);
                int n4 = (int)(150L * Math.min(l5, Math.max(0L, l3 - l4)) / l5);
                int n5 = BrolyGiganticHeave369.clamp(dragStartX + face * n4);
                BrolyGiganticHeave369.position(boss, n5, DH23Access.ypos(boss));
                floorY = BrolyGiganticHeave369.groundAt(n5, floorY);
                BrolyGiganticHeave369.position(victim, n5 - face * 4, floorY);
            } else if (frame == 9 || frame == 10) {
                long l6 = FINAL_TIMES[9];
                long l7 = Math.max(1L, (long)FINAL_TIMES[11] - l6);
                int n6 = (int)(1000L * Math.min(l7, Math.max(0L, l3 - l6)) / l7);
                int n7 = BrolyGiganticHeave369.clamp(dragEndX - face * 4 + face * (46 * n6 / 1000));
                int n8 = floorY - 90 * n6 / 1000;
                BrolyGiganticHeave369.position(victim, n7, n8);
            } else if (frame == 1 || frame == 4 || frame == 5 || frame == 6) {
                BrolyGiganticHeave369.position(victim, DH23Access.x(boss) - face * FINAL_GX[frame], floorY);
            } else {
                BrolyGiganticHeave369.position(victim, DH23Access.x(boss) - face * FINAL_GX[frame], Math.min(floorY, DH23Access.ypos(boss) + FINAL_GY[frame]));
            }
            if (bl2) {
                BrolyGiganticHeave369.impact(1, l2);
            }
            if (bl3) {
                BrolyGiganticHeave369.impact(7, l2);
            }
            if (bl4) {
                windBorn = l2;
                windX = DH23Access.x(victim);
                windY = DH23Access.ypos(victim) - 45;
            }
            BrolyGiganticHeave369.stun(l2);
            return;
        }
        if (phase == 3) {
            long l8 = l2 - startedAt;
            if (l8 >= 400L) {
                BrolyGiganticHeave369.position(victim, victimThrowX, BrolyGiganticHeave369.groundAt(victimThrowX, floorY));
                BrolyGiganticHeave369.end(l2);
                return;
            }
            int n9 = victimThrowY + (int)((long)(floorY - victimThrowY) * l8 * l8 / 160000L);
            BrolyGiganticHeave369.position(victim, victimThrowX, Math.min(floorY, n9));
            BrolyGiganticHeave369.stun(l2);
        }
    }

    public static synchronized boolean flightMux(c_0 c_02, c_0 c_03, long l2, long l3, int n2) {
        if (phase != 0) {
            if (c_02 != boss) {
                BrolyGiganticHeave369.end(l2);
                return false;
            }
            BrolyGiganticHeave369.tick(l2);
            return phase != 0;
        }
        int n3 = BrolyLight214.completedCountForTest();
        if (!BrolyGiganticHeave369.available(c_02, c_03, l2, n3)) {
            return false;
        }
        return BrolyGiganticHeave369.begin(c_02, c_03, l2, n3, n2);
    }

    private static Image load(Image[] imageArray, String string, int n2) {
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
        if (q_02 == null || c_02 == null || !BrolyGiganticHeave369.activeFor(c_02)) {
            return false;
        }
        int n2 = phase == 1 ? 0 : 1;
        Image image = BrolyGiganticHeave369.load(IMAGES[n2], n2 == 0 ? "/broly214/heave/pt1/frame_" : "/broly214/heave/final/frame_", frame);
        BrolyGiganticHeave369.draw(q_02, image, DH23Access.x(c_02), DH23Access.ypos(c_02), n2 == 0 ? PT1_OX[frame] : FINAL_OX[frame], n2 == 0 ? PT1_OY[frame] : FINAL_OY[frame], BrolyGiganticHeave369.flipped(n2, face));
        return true;
    }

    public static synchronized void renderEffects(q_0 q_02, c_0 c_02) {
        Image image;
        int n2;
        if (q_02 == null || ba.pU != 214) {
            return;
        }
        long l2 = System.currentTimeMillis();
        for (n2 = 0; n2 < 2; ++n2) {
            int n3;
            Image image2;
            int n4;
            Image image3;
            long l3 = l2 - impactBorn[n2];
            if (impactBorn[n2] <= 0L || l3 < 0L || l3 >= 1000L) continue;
            int n5 = impactX[n2];
            int n6 = impactY[n2];
            Image image4 = BrolyGiganticHeave369.load(GROUND, "/broly214/fury/Ground/frame_", 11);
            if (image4 != null) {
                try {
                    q_02.a(image4, n5 - image4.getWidth() / 2, n6 - image4.getHeight() / 2 + 8, 20);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            if ((image3 = BrolyGiganticHeave369.load(ROCKS, "/broly214/fury/Rochas/frame_", n4 = Math.min(17, (int)(l3 * 18L / 1000L)))) != null) {
                try {
                    q_02.a(image3, n5 - image3.getWidth() / 2, n6 - image3.getHeight() + 8, 20);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            if (l3 >= 400L || (image2 = BrolyGiganticHeave369.load(DUST, "/broly214/heave/dust/frame_", n3 = Math.min(5, (int)(l3 * 15L / 1000L)))) == null) continue;
            BrolyGiganticHeave369.draw(q_02, image2, n5, n6, image2.getWidth() / 2, image2.getHeight(), face > 0);
        }
        if (hitBorn > 0L && l2 - hitBorn < 360L) {
            n2 = Math.min(8, (int)((l2 - hitBorn) * 25L / 1000L));
            BrolyGiganticHeave369.draw(q_02, BrolyGiganticHeave369.load(HIT, "/broly214/heave/hit/frame_", n2), hitX, hitY, HIT_OX[n2], HIT_OY[n2], false);
        }
        if (windBorn > 0L && l2 - windBorn < 390L && (image = BrolyGiganticHeave369.load(WIND, "/broly214/heave/wind85/frame_", n2 = Math.min(6, (int)((l2 - windBorn) * 18L / 1000L)))) != null) {
            BrolyGiganticHeave369.draw(q_02, image, windX, windY, image.getWidth() / 2, image.getHeight() / 2, face > 0);
        }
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

    public static int dragDistanceForTest() {
        return 150;
    }

    public static int pt1DurationForTest() {
        return PT1_MS;
    }

    public static int finalDurationForTest() {
        return FINAL_MS;
    }

    public static boolean finalMirroredForTest(int n2) {
        return BrolyGiganticHeave369.flipped(1, n2);
    }

    public static int dragDeltaForTest(int n2) {
        return n2 < 0 ? -150 : 150;
    }

    public static int impactSlotsForTest() {
        return 2;
    }

    public static synchronized int phaseForTest() {
        return phase;
    }

    static {
        impactBorn = new long[2];
        impactX = new int[2];
        impactY = new int[2];
    }
}


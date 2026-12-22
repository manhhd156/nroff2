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
import patch.BrolyGiganticHeave369;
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

public final class BrolyGiganticImpact374 {
    private static final int MAP = 214;
    private static final int OFF = 0;
    private static final int TELE = 1;
    private static final int PT1 = 2;
    private static final int FINAL = 3;
    private static final int REQUIRED_LIGHTS = 20;
    private static final long COOLDOWN_MS = 35000L;
    private static final int KI_COST = 150;
    private static final int TELE_DISTANCE = 150;
    private static final int[] TELE_D = new int[]{1, 1, 1, 1};
    private static final int[] TELE_OX = new int[]{21, 21, 15, 10};
    private static final int[] TELE_OY = new int[]{68, 69, 63, 60};
    private static final int[] PT1_D = new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 3, 1};
    private static final int[] FINAL_D = new int[]{1, 1, 1, 1, 1, 1, 6, 3, 1, 1, 1, 1, 4, 1};
    private static final int[] PT1_OX = new int[]{17, 28, 26, 25, 29, 25, 30, 25, 28, 64, 64, 72, 64, 64};
    private static final int[] PT1_OY = new int[]{55, 56, 56, 56, 56, 56, 58, 59, 59, 100, 104, 100, 100, 100};
    private static final int[] FINAL_OX = new int[]{73, 84, 72, 52, 38, 27, 28, 52, 99, 126, 131, 56, 32, 26};
    private static final int[] FINAL_OY = new int[]{98, 118, 96, 75, 62, 46, 45, 74, 128, 157, 136, 84, 64, 70};
    private static final int[] TELE_TIMES = BrolyGiganticImpact374.cumulative(TELE_D, 18);
    private static final int[] PT1_TIMES = BrolyGiganticImpact374.cumulative(PT1_D, 18);
    private static final int[] FINAL_TIMES = BrolyGiganticImpact374.finalTimes();
    private static final int TELE_MS = TELE_TIMES[4];
    private static final int PT1_MS = PT1_TIMES[14];
    private static final int FINAL_MS = FINAL_TIMES[14];
    private static final int DASH_MS = PT1_TIMES[13] - PT1_TIMES[12];
    private static final long SMOKE_MS = 1067L;
    private static final Image[] TELE_SPRITES = new Image[4];
    private static final Image[] PT1_SPRITES = new Image[14];
    private static final Image[] FINAL_SPRITES = new Image[14];
    private static final Image[] DASH_FX = new Image[3];
    private static final Image[] SHIELD_FX = new Image[5];
    private static final Image[] HIT_FX = new Image[9];
    private static final Image[] WIND_FX = new Image[7];
    private static Image smokeSprite;
    private static int smokeCachedIndex;
    private static c_0 boss;
    private static c_0 victim;
    private static int phase;
    private static int frame;
    private static int face;
    private static int lightLastUse;
    private static long startedAt;
    private static long cooldownUntil;
    private static boolean locked;
    private static boolean teleMoved;
    private static boolean dashStarted;
    private static boolean firstHit;
    private static boolean secondHit;
    private static int lockedX;
    private static int lockedY;
    private static int floorY;
    private static int teleX;
    private static int teleY;
    private static int dashStartX;
    private static int dashEndX;
    private static int secondStartX;
    private static int secondFloorY;
    private static long firstBorn;
    private static long secondBorn;
    private static long dashBorn;
    private static long windBorn;
    private static long guardBorn;
    private static long smokeBorn;
    private static int firstX;
    private static int firstY;
    private static int secondX;
    private static int secondY;
    private static int smokeX;
    private static int smokeY;
    private static int guardX;
    private static int guardY;
    private static Field stunField;
    private static Field nativeX;
    private static Field nativeY;

    private BrolyGiganticImpact374() {
    }

    private static int[] cumulative(int[] nArray, int n2) {
        int[] nArray2 = new int[nArray.length + 1];
        int n3 = 0;
        for (int i = 0; i < nArray.length; ++i) {
            nArray2[i + 1] = ((n3 += nArray[i]) * 1000 + n2 / 2) / n2;
        }
        return nArray2;
    }

    private static int[] finalTimes() {
        int[] nArray = new int[FINAL_D.length + 1];
        double d2 = 0.0;
        for (int i = 0; i < FINAL_D.length; ++i) {
            int n2 = i >= 2 && i < 7 ? 15 : 17;
            nArray[i + 1] = (int)Math.round(d2 += 1000.0 * (double)FINAL_D[i] / (double)n2);
        }
        return nArray;
    }

    private static int index(int[] nArray, long l2) {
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

    private static int clamp(int n2) {
        int n3 = ba.pM;
        return Math.max(24, Math.min(n3 > 70 ? n3 - 24 : 1920, n2));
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

    private static void pulse(long l2) {
        if (!locked || !BrolyGiganticImpact374.alive(victim)) {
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
            stunField.setLong(victim, Math.max(stunField.getLong(victim), l2 + 240L));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void release(long l2) {
        if (!locked || victim == null || stunField == null) {
            return;
        }
        try {
            long l3 = stunField.getLong(victim);
            if (l3 >= l2 && l3 <= l2 + 300L) {
                stunField.setLong(victim, l2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void reset() {
        BrolyGiganticImpact374.release(System.currentTimeMillis());
        victim = null;
        boss = null;
        phase = 0;
        frame = 0;
        face = 1;
        secondHit = false;
        firstHit = false;
        dashStarted = false;
        teleMoved = false;
        locked = false;
        lightLastUse = 0;
        startedAt = 0L;
        cooldownUntil = 0L;
        smokeBorn = 0L;
        guardBorn = 0L;
        windBorn = 0L;
        dashBorn = 0L;
        secondBorn = 0L;
        firstBorn = 0L;
        smokeSprite = null;
        smokeCachedIndex = -1;
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return phase != 0 && boss == c_02;
    }

    private static boolean available(c_0 c_02, c_0 c_03, long l2, int n2) {
        if (!(c_02 != null && c_03 != null && c_02 != c_03 && ba.pU == 214 && BrolyWorldBoss214.isBossActor(c_02) && BrolyGiganticImpact374.alive(c_02) && BrolyGiganticImpact374.alive(c_03))) {
            return false;
        }
        if (n2 < 20 || n2 - lightLastUse < 20 || l2 < cooldownUntil || BrolyKiEnergy214.currentKi() < 150) {
            return false;
        }
        if (BrolyGiganticFury363.activeFor(c_02) || BrolyGiganticHeave369.activeFor(c_02) || BrolyGiganticCharge362.activeFor(c_02) || BrolySpecial214.activeFor(c_02) || BrolyHeavy214.activeFor(c_02) || BrolyMedium214.activeFor(c_02) || BrolyLight214.activeFor(c_02) || BrolyKiCharge214.activeFor(c_02) || BrolySparking214.burstActiveFor(c_02) || BrolyHeavyVictim214.busy() || BrolyKnockback214.activeForTest()) {
            return false;
        }
        return Math.abs(DH23Access.x(c_02) - DH23Access.x(c_03)) <= 190 && Math.abs(DH23Access.ypos(c_02) - DH23Access.ypos(c_03)) <= 95;
    }

    private static boolean begin(c_0 c_02, c_0 c_03, long l2, int n2) {
        if (!BrolyKiEnergy214.spend(150)) {
            return false;
        }
        boss = c_02;
        victim = c_03;
        face = DH23Access.x(c_03) < DH23Access.x(c_02) ? -1 : 1;
        startedAt = l2;
        phase = 1;
        frame = 0;
        locked = true;
        secondHit = false;
        firstHit = false;
        dashStarted = false;
        teleMoved = false;
        lockedX = DH23Access.x(c_03);
        lockedY = DH23Access.ypos(c_03);
        floorY = BrolyGiganticImpact374.groundAt(lockedX, lockedY);
        int n3 = BrolyGiganticImpact374.clamp(lockedX - face * 150);
        if (Math.abs(n3 - lockedX) < 120) {
            face = -face;
            n3 = BrolyGiganticImpact374.clamp(lockedX - face * 150);
        }
        teleX = n3;
        teleY = BrolyGiganticImpact374.groundAt(teleX, DH23Access.ypos(c_02));
        face = lockedX < teleX ? -1 : 1;
        BrolyGiganticImpact374.position(c_03, lockedX, lockedY);
        BrolyGiganticImpact374.pulse(l2);
        lightLastUse = n2;
        cooldownUntil = l2 + 35000L;
        return true;
    }

    private static void end(long l2) {
        if (locked && victim != null && BrolyGiganticImpact374.alive(victim)) {
            int n2 = DH23Access.x(victim);
            BrolyGiganticImpact374.position(victim, n2, BrolyGiganticImpact374.groundAt(n2, floorY));
        }
        BrolyGiganticImpact374.release(l2);
        victim = null;
        boss = null;
        phase = 0;
        frame = 0;
        dashStarted = false;
        teleMoved = false;
        locked = false;
    }

    private static void damage(int n2, long l2, int n3, int n4) {
        if (victim == null) {
            return;
        }
        long l3 = 0L;
        long l4 = 0L;
        try {
            l3 = DH23Access.hp(victim);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (BrolyGiganticImpact374.alive(victim)) {
            try {
                BrolyBattleStats395.impact(victim, 1L);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        try {
            l4 = DH23Access.hp(victim);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (n2 == 0) {
            firstBorn = l2;
            firstX = n3;
            firstY = n4;
            dashBorn = l2;
            windBorn = l2;
        } else {
            secondBorn = l2;
            secondX = n3;
            secondY = n4;
            smokeBorn = l2;
            smokeX = n3;
            smokeY = floorY;
        }
        if (l3 > 0L && l4 >= l3) {
            guardBorn = l2;
            guardX = n3;
            guardY = n4;
        }
    }

    private static void tick(long l2) {
        if (!BrolyGiganticImpact374.alive(boss) || ba.pU != 214) {
            BrolyGiganticImpact374.end(l2);
            return;
        }
        if (phase == 1) {
            long l3 = Math.max(0L, l2 - startedAt);
            int n2 = BrolyGiganticImpact374.index(TELE_TIMES, l3);
            frame = Math.min(3, n2);
            if (locked && BrolyGiganticImpact374.alive(victim)) {
                BrolyGiganticImpact374.position(victim, lockedX, lockedY);
                BrolyGiganticImpact374.pulse(l2);
            }
            if (n2 >= 2 && !teleMoved) {
                BrolyGiganticImpact374.position(boss, teleX, teleY);
                teleMoved = true;
            }
            if (n2 >= 4) {
                if (!teleMoved) {
                    BrolyGiganticImpact374.position(boss, teleX, teleY);
                }
                phase = 2;
                frame = 0;
                startedAt = l2;
            }
            return;
        }
        if (phase == 2) {
            long l4 = Math.max(0L, l2 - startedAt);
            int n3 = BrolyGiganticImpact374.index(PT1_TIMES, l4);
            frame = Math.min(13, n3);
            if (n3 >= 1 && !locked) {
                locked = true;
            }
            if (locked && !dashStarted && victim != null && BrolyGiganticImpact374.alive(victim)) {
                BrolyGiganticImpact374.position(victim, lockedX, lockedY);
                BrolyGiganticImpact374.pulse(l2);
            }
            if (n3 >= 12 && !dashStarted) {
                dashStarted = true;
                dashStartX = DH23Access.x(boss);
                if (victim != null) {
                    face = DH23Access.x(victim) < dashStartX ? -1 : 1;
                    dashEndX = BrolyGiganticImpact374.clamp(DH23Access.x(victim) - face * 25);
                } else {
                    dashEndX = dashStartX;
                }
            }
            if (dashStarted) {
                long l5 = Math.max(0L, l4 - (long)PT1_TIMES[12]);
                int n4 = (int)Math.min((long)DASH_MS, l5);
                int n5 = BrolyGiganticImpact374.clamp(dashStartX + (dashEndX - dashStartX) * n4 / Math.max(1, DASH_MS));
                BrolyGiganticImpact374.position(boss, n5, DH23Access.ypos(boss));
                if (!(firstHit || n4 < DASH_MS * 3 / 4 && n3 < 13)) {
                    firstHit = true;
                    int n6 = DH23Access.x(victim);
                    if (Math.abs(n5 - n6) <= 88 && Math.abs(DH23Access.ypos(boss) - DH23Access.ypos(victim)) <= 100) {
                        int n7 = BrolyGiganticImpact374.clamp(n6 + face * 32);
                        BrolyGiganticImpact374.position(victim, n7, floorY - 25);
                        BrolyGiganticImpact374.damage(0, l2, n7, floorY - 36);
                    }
                }
                BrolyGiganticImpact374.pulse(l2);
            }
            if (n3 >= 14) {
                BrolyGiganticImpact374.position(boss, dashEndX, DH23Access.ypos(boss));
                phase = 3;
                frame = 0;
                startedAt = l2;
            }
        } else if (phase == 3) {
            int n8;
            long l6 = Math.max(0L, l2 - startedAt);
            int n9 = BrolyGiganticImpact374.index(FINAL_TIMES, l6);
            frame = Math.min(13, n9);
            if (n9 >= 14) {
                BrolyGiganticImpact374.end(l2);
                return;
            }
            if (!secondHit && n9 >= 8) {
                secondHit = true;
                n8 = victim == null ? DH23Access.x(boss) + face * 40 : DH23Access.x(victim);
                secondStartX = BrolyGiganticImpact374.clamp(n8);
                secondFloorY = BrolyGiganticImpact374.groundAt(n8, floorY);
                BrolyGiganticImpact374.damage(1, l2, n8, secondFloorY - 25);
            }
            if (locked && victim != null && BrolyGiganticImpact374.alive(victim)) {
                if (secondHit) {
                    n8 = FINAL_MS - FINAL_TIMES[8];
                    long l7 = Math.min(Math.max(0L, l6 - (long)FINAL_TIMES[8]), (long)n8);
                    int n10 = BrolyGiganticImpact374.clamp(secondStartX + face * (int)(100L * l7 / (long)Math.max(1, n8)));
                    int n11 = (int)(220L * l7 * ((long)n8 - l7) / Math.max(1L, (long)n8 * (long)n8));
                    int n12 = secondFloorY - 25 * (n8 - (int)l7) / Math.max(1, n8) - n11;
                    BrolyGiganticImpact374.position(victim, n10, n12);
                } else if (firstHit) {
                    BrolyGiganticImpact374.position(victim, BrolyGiganticImpact374.clamp(DH23Access.x(boss) + face * 45), floorY - 25);
                } else {
                    BrolyGiganticImpact374.position(victim, lockedX, lockedY);
                }
                BrolyGiganticImpact374.pulse(l2);
            }
        }
    }

    public static synchronized boolean flightMux(c_0 c_02, c_0 c_03, long l2, long l3, int n2) {
        if (phase != 0) {
            if (c_02 != boss) {
                BrolyGiganticImpact374.end(l2);
                return false;
            }
            BrolyGiganticImpact374.tick(l2);
            return phase != 0;
        }
        int n3 = BrolyLight214.completedCountForTest();
        return BrolyGiganticImpact374.available(c_02, c_03, l2, n3) && BrolyGiganticImpact374.begin(c_02, c_03, l2, n3);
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

    private static Image smoke(int n2) {
        if (n2 < 0 || n2 >= 16) {
            return null;
        }
        if (smokeCachedIndex != n2) {
            smokeSprite = null;
            smokeCachedIndex = n2;
            String string = n2 < 10 ? "00" : "0";
            try {
                smokeSprite = Image.createImage((String)("/broly214/impact/smoke6/frame_" + string + n2 + ".png"));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return smokeSprite;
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
        int n2;
        int n3;
        Image image;
        if (q_02 == null || c_02 == null || !BrolyGiganticImpact374.activeFor(c_02)) {
            return false;
        }
        if (phase == 1) {
            image = BrolyGiganticImpact374.load(TELE_SPRITES, "/broly214/impact/tele/frame_", frame);
            n3 = TELE_OX[frame];
            n2 = TELE_OY[frame];
        } else if (phase == 2) {
            image = BrolyGiganticImpact374.load(PT1_SPRITES, "/broly214/impact/pt1/frame_", frame);
            n3 = PT1_OX[frame];
            n2 = PT1_OY[frame];
        } else {
            image = BrolyGiganticImpact374.load(FINAL_SPRITES, "/broly214/impact/final/frame_", frame);
            n3 = FINAL_OX[frame];
            n2 = FINAL_OY[frame];
        }
        BrolyGiganticImpact374.draw(q_02, image, DH23Access.x(c_02), DH23Access.ypos(c_02), n3, n2, face < 0);
        return true;
    }

    public static synchronized void renderEffects(q_0 q_02, c_0 c_02) {
        Image image;
        int n2;
        if (q_02 == null || ba.pU != 214) {
            return;
        }
        long l2 = System.currentTimeMillis();
        for (int i = 0; i < 2; ++i) {
            long l3 = i == 0 ? firstBorn : secondBorn;
            long l4 = l2 - l3;
            if (l3 <= 0L || l4 < 0L || l4 >= 360L) continue;
            int n3 = Math.min(8, (int)(l4 * 25L / 1000L));
            n2 = i == 0 ? firstX : secondX;
            int n4 = i == 0 ? firstY : secondY;
            Image image2 = BrolyGiganticImpact374.load(HIT_FX, "/broly214/heave/hit/frame_", n3);
            BrolyGiganticImpact374.draw(q_02, image2, n2, n4, image2 == null ? 0 : image2.getWidth() / 2, image2 == null ? 0 : image2.getHeight() / 2, false);
        }
        long l5 = l2 - dashBorn;
        if (dashBorn > 0L && l5 >= 0L && l5 < 300L) {
            int n5 = Math.min(2, (int)(l5 * 10L / 1000L));
            BrolyGiganticImpact374.draw(q_02, BrolyGiganticImpact374.load(DASH_FX, "/broly214/impact/impact6/frame_", n5), firstX, firstY, (new int[]{10, 24, 31})[n5], (new int[]{15, 37, 44})[n5], face < 0);
        }
        long l6 = l2 - windBorn;
        if (windBorn > 0L && l6 >= 0L && l6 < 390L) {
            Image image3;
            int n6 = Math.min(6, (int)(l6 * 18L / 1000L));
            BrolyGiganticImpact374.draw(q_02, image3, firstX, firstY, (image3 = BrolyGiganticImpact374.load(WIND_FX, "/broly214/heave/wind85/frame_", n6)) == null ? 0 : image3.getWidth() / 2, image3 == null ? 0 : image3.getHeight() / 2, face > 0);
        }
        long l7 = l2 - smokeBorn;
        if (smokeBorn > 0L && l7 >= 0L && l7 < 1067L && (image = BrolyGiganticImpact374.smoke(n2 = Math.min(15, (int)(l7 * 15L / 1000L)))) != null) {
            BrolyGiganticImpact374.draw(q_02, image, smokeX - 115, smokeY + 0, image.getWidth() / 2, image.getHeight() * 15 / 16, false);
            BrolyGiganticImpact374.draw(q_02, image, smokeX + 115, smokeY + 0, image.getWidth() / 2, image.getHeight() * 15 / 16, true);
        }
        long l8 = l2 - guardBorn;
        if (guardBorn > 0L && l8 >= 0L && l8 < 340L) {
            Image image4;
            int n7 = Math.min(4, (int)(l8 * 15L / 1000L));
            BrolyGiganticImpact374.draw(q_02, image4, guardX, guardY, (image4 = BrolyGiganticImpact374.load(SHIELD_FX, "/broly214/impact/guard/frame_", n7)) == null ? 0 : image4.getWidth() / 2, image4 == null ? 0 : image4.getHeight() / 2, false);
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

    public static int pt1MsForTest() {
        return PT1_MS;
    }

    public static int finalMsForTest() {
        return FINAL_MS;
    }

    public static int teleMsForTest() {
        return TELE_MS;
    }

    public static int teleDistanceForTest() {
        return 150;
    }

    public static int teleOldFramesForTest() {
        return 2;
    }

    public static int hitFramesForTest() {
        return 2;
    }

    public static boolean mirroredForTest(int n2) {
        return n2 < 0;
    }

    public static synchronized int phaseForTest() {
        return phase;
    }

    static {
        smokeCachedIndex = -1;
    }
}


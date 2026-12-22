/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.ai_0;
import a.ba;
import a.c_0;
import a.q_0;
import java.lang.reflect.Field;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import patch.BeastFlight;
import patch.BeastGroundHeavy;
import patch.BeastGroundMedium;
import patch.BeastHeavyMotion;
import patch.BeastHitKillCharge;
import patch.BeastIntro;
import patch.BeastKiCharge;
import patch.BeastKiEnergy;
import patch.BeastLight;
import patch.BeastReaction;
import patch.BeastSkillEightCombat;
import patch.BeastSkillFiveCombat;
import patch.BeastSkillFourCombat;
import patch.BeastSkillOneCombat;
import patch.BeastSkillSevenCombat;
import patch.BeastSkillSixCombat;
import patch.BeastSkillThreeCombat;
import patch.BeastSkillTwoCombat;
import patch.BeastSparking;
import patch.BeastSpecialCombat;
import patch.DH23Access;

public final class BeastUltimateHitKill {
    private static final int OFF = -1;
    private static final int PT1 = 0;
    private static final int PT2 = 1;
    private static final int PT3 = 2;
    private static final int PT4 = 3;
    private static final int MISS = 4;
    private static final int PT5 = 5;
    private static final int PT6 = 6;
    private static final int PT7 = 7;
    private static final int PT8 = 8;
    private static final int PT9 = 9;
    private static final int PT10 = 10;
    private static final int PLANET = 12;
    private static final int TELE_NEAR = 13;
    private static final int TELE_AWAY = 14;
    private static final int PICCOLO_APPEAR = 15;
    private static final int PICCOLO_FINAL = 16;
    private static final int TELE_RETURN = 17;
    private static final int REAPPEAR = 18;
    private static final long COOLDOWN_MS = 180000L;
    private static final int KI_COST = 350;
    private static final String ROOT = "/x1/beast_intro/ultimate_hitkill/";
    private static final String TELE_ROOT = "/x1/beast_intro/special/Teletransporte_Chao/";
    private static final String[] NAMES = new String[]{"UltimateAttack_HitKill_Pt1", "UltimateAttack_HitKill_Pt2", "UltimateAttack_HitKill_Pt3", "UltimateAttack_HitKill_Pt4", "UltimateAttack_HitKill_Errou", "UltimateAttack_HitKill_Pt5", "UltimateAttack_HitKill_Pt6", "UltimateAttack_HitKill_Pt7", "UltimateAttack_HitKill_Pt8", "UltimateAttack_HitKill_Pt9", "UltimateAttack_HitKill_Pt10"};
    private static final int[] COUNTS = new int[]{3, 3, 4, 3, 4, 12, 61, 3, 55, 3, 3};
    private static final int[][] OX = new int[][]{{19, 18, 37}, {40, 40, 43}, {48, 53, 45, 58}, {88, 92, 83}, {101, 121, 18, 15}, {53, 55, 58, 53, 55, 58, 53, 55, 58, 53, 55, 58}, {17, 38, 60, 95, 98, 122, 122, 122, 122, 122, 122, 122, 122, 122, 122, 122, 122, 122, 122, 122, 122, 122, 122, 122, 122, 122, 122, 122, 122, 122, 122, 122, 122, 127, 113, 101, 73, 52, 52, 56, 65, 74, 56, 52, 52, 52, 58, 70, 64, 58, 65, 70, 58, 31, 15, 15, 15, 15, 15, 15, 15}, {15, 15, 15}, {105, 108, 70, 23, 32, 33, 39, 40, 49, 32, 47, 41, 48, 39, 40, 68, 65, 39, 45, 46, 44, 52, 51, 49, 44, 44, 37, 35, 36, 36, 38, 36, 36, 38, 36, 36, 38, 41, 37, 38, 36, 36, 38, 36, 36, 44, 41, 24, 56, 42, 39, 36, 42, 39, 36}, {84, 89, 88}, {84, 89, 88}};
    private static final int[][] OY = new int[][]{{62, 59, 56}, {80, 89, 86}, {71, 80, 59, 86}, {70, 67, 70}, {66, 68, 56, 55}, {73, 84, 81, 73, 84, 81, 73, 84, 81, 73, 84, 81}, {58, 68, 88, 119, 120, 117, 117, 117, 117, 117, 117, 117, 117, 117, 117, 117, 117, 117, 115, 107, 117, 117, 117, 117, 117, 117, 117, 117, 117, 117, 117, 117, 117, 170, 126, 97, 95, 96, 97, 95, 96, 97, 95, 96, 97, 97, 108, 107, 123, 125, 130, 103, 108, 65, 62, 57, 57, 57, 57, 57, 58}, {66, 62, 64}, {134, 135, 114, 72, 92, 86, 79, 76, 89, 75, 83, 85, 86, 89, 93, 79, 80, 87, 84, 109, 128, 129, 127, 127, 91, 91, 82, 73, 76, 76, 75, 76, 78, 78, 78, 76, 75, 101, 76, 75, 76, 76, 75, 76, 76, 83, 90, 94, 98, 85, 86, 81, 85, 86, 81}, {113, 115, 114}, {113, 115, 114}};
    private static final int[] PICCOLO_P1_X = new int[]{23, 27, 31, 35, 38};
    private static final int[] PICCOLO_P1_Y = new int[]{45, 51, 49, 49, 49};
    private static final int[] PICCOLO_FINAL_X = new int[]{34, 36, 38, 35, 37, 56, 68, 68, 68, 68, 68, 68, 68, 68, 68, 68, 68, 68, 68, 20, 20, 20};
    private static final int[] PICCOLO_FINAL_Y = new int[]{61, 61, 61, 61, 61, 68, 73, 84, 84, 84, 84, 84, 84, 84, 84, 84, 84, 84, 84, 61, 61, 61};
    private static c_0 boss;
    private static c_0 victim;
    private static int phase;
    private static int frame;
    private static int face;
    private static int caughtX;
    private static int caughtY;
    private static int airX;
    private static int airY;
    private static int piccoloX;
    private static int piccoloY;
    private static int rushX;
    private static int prevX;
    private static long phaseAt;
    private static long lastUsed;
    private static long lastStunAt;
    private static boolean caught;
    private static boolean damaged;
    private static boolean piccoloReturned;
    private static boolean stunStarted;
    private static Field stunField;
    private static final String[] cachedPaths;
    private static final Image[] cachedImages;
    private static int cacheNext;
    private static Image lastFullSource;
    private static Image lastFullImage;
    private static int lastFullW;
    private static int lastFullH;
    private static Image spaceBackground;
    private static Image planetBackground;
    private static int planetW;
    private static int planetH;
    private static int spaceW;
    private static int spaceH;
    private static long piccoloStartAt;

    private BeastUltimateHitKill() {
    }

    public static synchronized boolean activeFor(Object object) {
        return phase != -1 && boss == object;
    }

    public static synchronized boolean isActive() {
        return phase != -1;
    }

    public static synchronized int phaseForTest() {
        return phase;
    }

    public static synchronized int frameForTest() {
        return frame;
    }

    public static synchronized long lastUsedForTest() {
        return lastUsed;
    }

    public static int chargeThreshold() {
        return BeastHitKillCharge.ultimateLevelForTest() >= 7 ? 350 : 150;
    }

    public static synchronized void reset() {
        if (stunStarted) {
            BeastUltimateHitKill.unstun();
        }
        boss = null;
        victim = null;
        phase = -1;
        frame = 0;
        caught = false;
        damaged = false;
        piccoloReturned = false;
        stunStarted = false;
        lastFullSource = null;
        lastFullImage = null;
        piccoloStartAt = 0L;
    }

    private static int clampX(int n2) {
        return Math.max(25, Math.min(1900, n2));
    }

    private static boolean alive() {
        return boss != null && victim != null && DH23Access.alive(boss) && DH23Access.alive(victim);
    }

    private static boolean busy(c_0 c_02) {
        return BeastHitKillCharge.activeFor(c_02) || BeastKiCharge.activeFor(c_02) || BeastSparking.activeFor(c_02) || BeastReaction.activeFor(c_02) || BeastSpecialCombat.activeFor(c_02) || BeastSkillOneCombat.activeFor(c_02) || BeastSkillTwoCombat.activeFor(c_02) || BeastSkillThreeCombat.activeFor(c_02) || BeastSkillFourCombat.activeFor(c_02) || BeastSkillFiveCombat.activeFor(c_02) || BeastSkillSixCombat.activeFor(c_02) || BeastSkillSevenCombat.activeFor(c_02) || BeastSkillEightCombat.activeFor(c_02) || BeastGroundMedium.activeFor(c_02) || BeastGroundHeavy.activeFor(c_02) || BeastHeavyMotion.active() || BeastLight.activeMoveForTest() >= 0 || BeastFlight.modeForTest() != 0;
    }

    private static boolean start(c_0 c_02, c_0 c_03, long l2) {
        if (!(phase == -1 && c_02 != null && c_03 != null && ba.pU == 213 && BeastIntro.readyForChase(c_02) && DH23Access.alive(c_02) && DH23Access.alive(c_03))) {
            return false;
        }
        if (BeastHitKillCharge.ultimateLevelForTest() < 7 || BeastKiEnergy.currentKi() < 350 || l2 - lastUsed < 180000L || BeastUltimateHitKill.busy(c_02)) {
            return false;
        }
        int n2 = DH23Access.x(c_03) - DH23Access.x(c_02);
        int n3 = DH23Access.ypos(c_03) - DH23Access.ypos(c_02);
        if (Math.abs(n2) > 180 || Math.abs(n3) > 65) {
            return false;
        }
        if (!BeastKiEnergy.spend(350)) {
            return false;
        }
        BeastHitKillCharge.consumeUltimateLevel();
        boss = c_02;
        victim = c_03;
        face = n2 < 0 ? -1 : 1;
        caughtX = DH23Access.x(c_03);
        caughtY = DH23Access.ypos(c_03);
        caught = false;
        damaged = false;
        piccoloReturned = false;
        stunStarted = false;
        lastUsed = l2;
        lastStunAt = 0L;
        BeastUltimateHitKill.enter(13, l2);
        return true;
    }

    private static void enter(int n2, long l2) {
        phase = n2;
        phaseAt = l2;
        frame = 0;
    }

    private static long duration(int n2) {
        if (phase == 19) {
            return 267L;
        }
        if (n2 == 12) {
            return 3350L;
        }
        if (n2 == 13 || n2 == 14 || n2 == 17) {
            return 267L;
        }
        if (n2 == 18) {
            return 67L;
        }
        if (n2 == 15) {
            return 72L;
        }
        if (n2 == 16) {
            return 1467L;
        }
        return ((long)COUNTS[n2] * 1000L + 14L) / 15L;
    }

    private static void stun(long l2) {
        if (victim == null || !DH23Access.alive(victim)) {
            return;
        }
        try {
            if (stunField == null) {
                stunField = c_0.class.getDeclaredField("blackRoseStunUntil");
                stunField.setAccessible(true);
            }
            victim.blackRoseSpecialStunPulse();
            long l3 = stunField.getLong(victim);
            if (l3 < l2 + 500L) {
                stunField.setLong(victim, l2 + 500L);
            }
        }
        catch (Throwable throwable) {
            try {
                victim.blackRoseSpecialStunPulse();
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
        }
    }

    private static void unstun() {
        if (victim == null) {
            return;
        }
        try {
            if (stunField == null) {
                stunField = c_0.class.getDeclaredField("blackRoseStunUntil");
                stunField.setAccessible(true);
            }
            stunField.setLong(victim, 0L);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void moveVictim(int n2, int n3) {
        if (victim == null) {
            return;
        }
        DH23Access.setX(victim, BeastUltimateHitKill.clampX(n2));
        DH23Access.setY(victim, n3);
    }

    private static void hitTest(long l2) {
        if (!BeastUltimateHitKill.alive()) {
            BeastUltimateHitKill.reset();
            return;
        }
        int n2 = BeastUltimateHitKill.clampX(rushX + face * (30 + frame * 65));
        DH23Access.setX(boss, n2);
        int n3 = DH23Access.x(victim);
        int n4 = DH23Access.ypos(victim);
        int n5 = Math.min(prevX, n2) - 22;
        int n6 = Math.max(prevX, n2) + 22;
        prevX = n2;
        if (n3 >= n5 && n3 <= n6 && Math.abs(n4 - DH23Access.ypos(boss)) <= 55) {
            caught = true;
            caughtX = n3;
            caughtY = n4;
            DH23Access.setX(boss, BeastUltimateHitKill.clampX(n3 - face * 35));
            BeastUltimateHitKill.enter(5, l2);
            BeastUltimateHitKill.stun(l2);
        }
    }

    private static void finish() {
        int n2;
        if (caught && victim != null && DH23Access.alive(victim)) {
            BeastUltimateHitKill.moveVictim(caughtX, caughtY);
        }
        BeastUltimateHitKill.unstun();
        if (boss != null && DH23Access.alive(boss) && (n2 = BeastFlight.groundBelowForLanding(DH23Access.x(boss), Math.max(60, DH23Access.ypos(boss) - 60))) >= 0) {
            DH23Access.setY(boss, n2);
        }
        BeastUltimateHitKill.reset();
    }

    private static void next(int n2, long l2) {
        if (n2 == 13) {
            DH23Access.setX(boss, BeastUltimateHitKill.clampX(DH23Access.x(victim) - face * 35));
            BeastUltimateHitKill.stun(l2);
            BeastUltimateHitKill.enter(14, l2);
        } else if (n2 == 14) {
            rushX = BeastUltimateHitKill.clampX(DH23Access.x(victim) - face * 150);
            DH23Access.setX(boss, rushX);
            BeastUltimateHitKill.enter(0, l2);
        } else if (n2 == 0) {
            BeastUltimateHitKill.enter(2, l2);
        } else if (n2 == 2) {
            prevX = rushX = DH23Access.x(boss);
            BeastUltimateHitKill.enter(3, l2);
        } else if (n2 == 3) {
            BeastUltimateHitKill.enter(4, l2);
        } else if (n2 == 4) {
            BeastUltimateHitKill.finish();
        } else if (n2 == 5) {
            airX = BeastUltimateHitKill.clampX(caughtX + face * 70);
            airY = Math.max(30, caughtY - 60);
            piccoloX = airX + face * 55;
            piccoloY = Math.max(25, airY - 10);
            piccoloStartAt = 0L;
            BeastUltimateHitKill.enter(17, l2);
        } else if (n2 == 15) {
            BeastUltimateHitKill.enter(16, l2);
        } else if (n2 == 16) {
            BeastUltimateHitKill.moveVictim(caughtX, caughtY);
            piccoloReturned = true;
            BeastUltimateHitKill.enter(17, l2);
        } else if (n2 == 17) {
            BeastUltimateHitKill.enter(18, l2);
        } else if (n2 == 18) {
            piccoloStartAt = l2;
            BeastUltimateHitKill.enter(6, l2);
        } else {
            if (n2 == 19) {
                BeastUltimateHitKill.enter(6, l2 - 200L);
                return;
            }
            if (n2 == 6) {
                BeastUltimateHitKill.enter(7, l2);
            } else if (n2 == 7) {
                BeastUltimateHitKill.enter(8, l2);
            } else if (n2 == 8) {
                BeastUltimateHitKill.enter(9, l2);
            } else if (n2 == 9) {
                BeastUltimateHitKill.enter(10, l2);
            } else if (n2 == 10) {
                BeastUltimateHitKill.enter(12, l2);
            } else if (n2 == 12) {
                BeastUltimateHitKill.finish();
            }
        }
    }

    private static void advance(long l2) {
        if (phase == -1) {
            return;
        }
        if (!BeastUltimateHitKill.aliveDuringFinisher() || ba.pU != 213) {
            BeastUltimateHitKill.finish();
            return;
        }
        BeastUltimateHitKill.parallelPiccoloTick(l2);
        if (phase == 19 && l2 - phaseAt >= 134L) {
            DH23Access.setX(boss, BeastUltimateHitKill.clampX(caughtX - face * 150));
            DH23Access.setY(boss, caughtY);
        }
        if (phase == 6 && !piccoloReturned) {
            frame = (int)((l2 - piccoloStartAt) / 130L) % 2;
            return;
        }
        for (int i = 0; i < 20 && phase != -1; ++i) {
            long l3 = Math.max(0L, l2 - phaseAt);
            frame = phase <= 10 ? (int)Math.min((long)(COUNTS[phase] - 1), l3 * 15L / 1000L) : (phase == 16 ? (int)Math.min(21L, l3 * 15L / 1000L) : (phase == 15 || phase == 18 ? 0 : (phase == 12 ? (int)Math.min(19L, l3 * 6L / 1000L) : (int)Math.min(3L, l3 * 15L / 1000L))));
            if (phase == 13 && frame >= 2) {
                DH23Access.setX(boss, BeastUltimateHitKill.clampX(DH23Access.x(victim) - face * 35));
                stunStarted = true;
            }
            if (phase == 14 && frame >= 2) {
                DH23Access.setX(boss, BeastUltimateHitKill.clampX(DH23Access.x(victim) - face * 150));
            }
            if (phase == 17 && frame >= 2) {
                DH23Access.setX(boss, BeastUltimateHitKill.clampX(caughtX - face * 40));
                DH23Access.setY(boss, caughtY);
            }
            int n2 = phase;
            if (phase == 3 && !caught) {
                BeastUltimateHitKill.hitTest(l2);
            }
            if (n2 != phase) continue;
            if (stunStarted && l2 - lastStunAt >= 80L) {
                BeastUltimateHitKill.stun(l2);
                lastStunAt = l2;
            }
            if (phase == 15 || phase == 16) {
                if (!piccoloReturned) {
                    if (phase == 16 && frame >= 19) {
                        BeastUltimateHitKill.moveVictimIfNotRising(caughtX, caughtY);
                        piccoloReturned = true;
                    } else {
                        BeastUltimateHitKill.moveVictim(airX, airY);
                    }
                }
            } else if (caught && phase >= 17 && phase != 12) {
                BeastUltimateHitKill.moveVictimIfNotRising(caughtX, caughtY);
            }
            if (phase == 12 && !damaged && frame >= 2 && caught) {
                DH23Access.damage(victim, BeastUltimateHitKill.finisherDamage());
                damaged = true;
            }
            if (l3 < BeastUltimateHitKill.duration(phase)) break;
            long l4 = phaseAt + BeastUltimateHitKill.duration(n2);
            BeastUltimateHitKill.next(n2, l4);
        }
    }

    public static synchronized boolean renderOrStart(Object object, Object object2) {
        long l2;
        if (phase != -1) {
            if (boss != object) {
                return false;
            }
            BeastUltimateHitKill.advance(System.currentTimeMillis());
            if (phase != -1) {
                BeastUltimateHitKill.renderActor(object2);
            }
            return true;
        }
        if (!(object instanceof c_0)) {
            return false;
        }
        c_0 c_02 = (c_0)object;
        c_0 c_03 = DH23Access.player();
        if (!BeastUltimateHitKill.start(c_02, c_03, l2 = System.currentTimeMillis())) {
            return false;
        }
        BeastUltimateHitKill.renderActor(object2);
        return true;
    }

    private static String path(String string, int n2) {
        String string2 = n2 < 10 ? "00" + n2 : (n2 < 100 ? "0" + n2 : "" + n2);
        return ROOT + string + "/frame_" + string2 + ".png";
    }

    private static Image image(String string, int n2) throws Exception {
        return BeastUltimateHitKill.load(BeastUltimateHitKill.path(string, n2));
    }

    private static Image load(String string) throws Exception {
        for (int i = 0; i < cachedPaths.length; ++i) {
            if (!string.equals(cachedPaths[i])) continue;
            return cachedImages[i];
        }
        Image image = Image.createImage((String)string);
        BeastUltimateHitKill.cachedPaths[BeastUltimateHitKill.cacheNext] = string;
        BeastUltimateHitKill.cachedImages[BeastUltimateHitKill.cacheNext] = image;
        cacheNext = (cacheNext + 1) % cachedPaths.length;
        return image;
    }

    private static void draw(q_0 q_02, Image image, int n2, int n3, int n4) {
        if (image == null) {
            return;
        }
        q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), n4 < 0 ? 2 : 0, n2, n3, 20);
    }

    private static void drawAt(q_0 q_02, Image image, int n2, int n3, int n4, int n5, int n6) {
        BeastUltimateHitKill.draw(q_02, image, n2 - (n6 < 0 ? image.getWidth() - n4 : n4), n3 - n5, n6);
    }

    private static void drawBeast(q_0 q_02, int n2, int n3) throws Exception {
        Image image = BeastUltimateHitKill.image(NAMES[n2], n3);
        BeastUltimateHitKill.drawAt(q_02, image, DH23Access.x(boss), DH23Access.ypos(boss), OX[n2][n3], OY[n2][n3], face);
    }

    private static void drawTele(q_0 q_02) throws Exception {
        String string = frame < 10 ? "00" + frame : "0" + frame;
        Image image = BeastUltimateHitKill.load("/x1/beast_intro/special/Teletransporte_Chao/frame_" + string + ".png");
        BeastUltimateHitKill.drawAt(q_02, image, DH23Access.x(boss), DH23Access.ypos(boss), image.getWidth() / 2, image.getHeight(), face);
    }

    private static void drawPiccolo(q_0 q_02, String string, int n2) throws Exception {
        Image image = BeastUltimateHitKill.image(string, n2);
        int n3 = string.equals("PiccoloOrange_Pt1") ? PICCOLO_P1_X[n2] : PICCOLO_FINAL_X[n2];
        int n4 = string.equals("PiccoloOrange_Pt1") ? PICCOLO_P1_Y[n2] : PICCOLO_FINAL_Y[n2];
        BeastUltimateHitKill.drawAt(q_02, image, piccoloX, piccoloY, n3, n4, face);
    }

    private static boolean isFullScreen() {
        return phase == 5 || phase == 6 && frame >= 3 || phase == 8 && frame >= 45 && frame <= 54;
    }

    private static void renderActor(Object object) {
        if (!(object instanceof q_0) || phase == -1 || phase == 12 || BeastUltimateHitKill.isFullScreen()) {
            return;
        }
        try {
            q_0 q_02 = (q_0)object;
            if (phase == 13 || phase == 14 || phase == 19 || phase == 17) {
                BeastUltimateHitKill.drawTele(q_02);
                return;
            }
            if (phase == 18) {
                BeastUltimateHitKill.drawBeast(q_02, 0, 0);
                return;
            }
            if (phase == 15) {
                BeastUltimateHitKill.drawPiccolo(q_02, "PiccoloOrange_Pt1", 0);
                return;
            }
            if (phase == 16) {
                BeastUltimateHitKill.drawPiccolo(q_02, "PiccoloOrange_Final", frame);
                return;
            }
            if (phase <= 10) {
                BeastUltimateHitKill.drawBeast(q_02, phase, frame);
                BeastUltimateHitKill.parallelPiccoloDraw(q_02);
                BeastUltimateHitKill.drawPiccoloHit(q_02);
                BeastUltimateHitKill.drawPiccoloExplosion(q_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Image scale(Image image, int n2, int n3, boolean bl2) throws Exception {
        if (image == null || n2 <= 0 || n3 <= 0) {
            return image;
        }
        int n4 = image.getWidth();
        int n5 = image.getHeight();
        if (n4 <= 0 || n5 <= 0) {
            return image;
        }
        int[] nArray = new int[n4 * n5];
        image.getRGB(nArray, 0, n4, 0, 0, n4, n5);
        int[] nArray2 = new int[n2 * n3];
        int n6 = n2;
        int n7 = n3;
        if (bl2) {
            if ((long)n4 * (long)n3 < (long)n5 * (long)n2) {
                n7 = (int)(((long)n5 * (long)n2 + (long)n4 - 1L) / (long)n4);
            } else {
                n6 = (int)(((long)n4 * (long)n3 + (long)n5 - 1L) / (long)n5);
            }
        }
        int n8 = (n6 - n2) / 2;
        int n9 = (n7 - n3) / 2;
        for (int i = 0; i < n3; ++i) {
            int n10 = (int)((long)(i + n9) * (long)n5 / (long)n7);
            if (n10 >= n5) {
                n10 = n5 - 1;
            }
            int n11 = i * n2;
            int n12 = n10 * n4;
            for (int j = 0; j < n2; ++j) {
                int n13 = (int)((long)(j + n8) * (long)n4 / (long)n6);
                if (n13 >= n4) {
                    n13 = n4 - 1;
                }
                nArray2[n11 + j] = nArray[n12 + n13];
            }
        }
        return Image.createRGBImage((int[])nArray2, (int)n2, (int)n3, (boolean)true);
    }

    private static Image fullscreen(Image image, int n2, int n3) throws Exception {
        if (image.getWidth() == n2 && image.getHeight() == n3) {
            return image;
        }
        if (image == lastFullSource && n2 == lastFullW && n3 == lastFullH && lastFullImage != null) {
            return lastFullImage;
        }
        lastFullSource = image;
        lastFullW = n2;
        lastFullH = n3;
        lastFullImage = BeastUltimateHitKill.scale(image, n2, n3, true);
        return lastFullImage;
    }

    private static void drawScreen(q_0 q_02, Image image, int n2, int n3) {
        BeastUltimateHitKill.draw(q_02, image, (n2 - image.getWidth()) / 2, (n3 - image.getHeight()) / 2, 1);
    }

    private static void planet(q_0 q_02, int n2, int n3, long l2) throws Exception {
        Image image = BeastUltimateHitKill.image("DestructFinish_Space", 0);
        if (spaceBackground == null || spaceW != n2 || spaceH != n3) {
            spaceBackground = BeastUltimateHitKill.scale(image, n2, n3, true);
            spaceW = n2;
            spaceH = n3;
        }
        BeastUltimateHitKill.drawScreen(q_02, spaceBackground, n2, n3);
        int n4 = n2 * 7 / 10;
        int n5 = n3 * 7 / 10;
        Image image2 = BeastUltimateHitKill.image("DestructFinish_Planet_1", 0);
        if (planetBackground == null || planetW != n4 || planetH != n5) {
            planetBackground = BeastUltimateHitKill.scale(image2, n4, n5, false);
            planetW = n4;
            planetH = n5;
        }
        BeastUltimateHitKill.draw(q_02, planetBackground, 0, n3 - n5, 1);
        if (l2 >= 240L) {
            int n6 = (int)Math.min(19L, (l2 - 240L) * 6L / 1000L);
            Image image3 = BeastUltimateHitKill.image("282_Makankosappo", n6);
            int n7 = n2 * 37 / 100;
            int n8 = n3 * 51 / 100;
            BeastUltimateHitKill.draw(q_02, image3, n7, n8, 1);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static synchronized void paintCinematic(Object object) {
        if (phase == -1 || !(object instanceof q_0)) {
            return;
        }
        long l2 = System.currentTimeMillis();
        BeastUltimateHitKill.advance(l2);
        if (phase == -1 || !BeastUltimateHitKill.isFullScreen() && phase != 12) {
            return;
        }
        q_0 q_02 = (q_0)object;
        int n2 = q_02.i();
        int n3 = q_02.j();
        try {
            if (n2 != 0 || n3 != 0) {
                q_02.e(-n2, -n3);
            }
            int n4 = ai_0.jZ;
            int n5 = ai_0.ka;
            q_02.f(0, 0, n4, n5);
            Graphics graphics = q_02.a;
            graphics.setColor(460567);
            graphics.fillRect(0, 0, n4, n5);
            if (BeastUltimateHitKill.isFullScreen()) {
                Image image = BeastUltimateHitKill.image("HitKillFullscreen_Pt" + phase, frame);
                BeastUltimateHitKill.drawScreen(q_02, BeastUltimateHitKill.fullscreen(image, n4, n5), n4, n5);
            } else if (phase == 12) {
                BeastUltimateHitKill.planet(q_02, n4, n5, l2 - phaseAt);
            }
        }
        catch (Throwable throwable) {
        }
        finally {
            if (n2 != 0 || n3 != 0) {
                q_02.e(n2, n3);
            }
        }
    }

    static {
        phase = -1;
        frame = 0;
        face = 1;
        cachedPaths = new String[12];
        cachedImages = new Image[12];
    }

    private static void parallelPiccoloTick(long l2) {
        block5: {
            block9: {
                block8: {
                    long l3;
                    block7: {
                        block6: {
                            block4: {
                                block3: {
                                    block2: {
                                        if (phase == 19) {
                                            BeastUltimateHitKill.moveVictim(caughtX, caughtY);
                                            BeastUltimateHitKill.stun(l2);
                                            return;
                                        }
                                        if (phase == 17) break block2;
                                        if (phase == 18 || phase == 19) break block3;
                                        break block4;
                                    }
                                    int n2 = (int)(l2 - phaseAt);
                                    n2 = Math.min(Math.max(n2, 0), 165);
                                    BeastUltimateHitKill.moveVictim(caughtX + (airX - caughtX) * n2 / 165, caughtY + (airY - caughtY) * n2 / 165);
                                    BeastUltimateHitKill.stun(l2);
                                    return;
                                }
                                BeastUltimateHitKill.moveVictim(airX, airY);
                                BeastUltimateHitKill.stun(l2);
                                return;
                            }
                            if (phase != 6 || piccoloReturned) break block5;
                            l3 = l2 - piccoloStartAt;
                            if (l3 < 1330L) break block6;
                            if (l3 < 1570L) break block7;
                            if (l3 >= 1900L) {
                                BeastUltimateHitKill.moveVictim(caughtX, caughtY);
                                piccoloReturned = true;
                                BeastUltimateHitKill.enter(19, l2);
                                return;
                            }
                            break block8;
                        }
                        BeastUltimateHitKill.moveVictim(airX, airY);
                        break block9;
                    }
                    int n3 = (int)(l3 - 1330L);
                    n3 = Math.min(Math.max(n3, 0), 240);
                    BeastUltimateHitKill.moveVictim(airX + (caughtX - airX) * n3 / 240, airY + (caughtY - airY) * n3 / 240);
                    break block9;
                }
                BeastUltimateHitKill.moveVictim(caughtX, caughtY);
            }
            BeastUltimateHitKill.stun(l2);
        }
    }

    private static void parallelPiccoloDraw(q_0 q_02) throws Exception {
        if (phase != 6 || piccoloStartAt == 0L) {
            return;
        }
        long l2 = System.currentTimeMillis() - piccoloStartAt;
        if (l2 < 0L) {
            return;
        }
        if (l2 < 72L) {
            BeastUltimateHitKill.drawPiccolo(q_02, "PiccoloOrange_Pt1", 0);
            return;
        }
        int n2 = (int)((l2 - 72L) * 15L / 1000L);
        if (n2 >= 0 && n2 < 22) {
            BeastUltimateHitKill.drawPiccolo(q_02, "PiccoloOrange_Final", n2);
        }
        if (l2 >= 1540L && l2 < 1620L) {
            BeastUltimateHitKill.drawPiccolo(q_02, "PiccoloOrange_Pt1", 0);
        }
    }

    private static void drawPiccoloExplosion(q_0 q_02) throws Exception {
        long l2;
        if (phase == 6 && (l2 = System.currentTimeMillis() - piccoloStartAt - 1330L) >= 0L && l2 < 545L) {
            int n2 = (int)(l2 * 22L / 1000L);
            Image image = BeastUltimateHitKill.load(BeastUltimateHitKill.path("Explosao1_2x", n2));
            BeastUltimateHitKill.drawAt(q_02, image, DH23Access.x(victim), DH23Access.ypos(victim) - 23, image.getWidth() / 2, image.getHeight() / 2, face);
        }
    }

    private static void drawPiccoloHit(q_0 q_02) throws Exception {
        long l2;
        if (phase == 6 && (l2 = System.currentTimeMillis() - piccoloStartAt - 1255L) >= 0L && l2 < 333L) {
            int n2 = (int)(l2 * 18L / 1000L);
            Image image = BeastUltimateHitKill.load(BeastUltimateHitKill.path("Hit3", n2));
            BeastUltimateHitKill.drawAt(q_02, image, DH23Access.x(victim), DH23Access.ypos(victim) - 23, image.getWidth() / 2, image.getHeight() / 2, face);
        }
    }

    private static void moveVictimIfNotRising(int n2, int n3) {
        if (phase != 17 && phase != 18 && phase != 19) {
            BeastUltimateHitKill.moveVictim(n2, n3);
        }
    }

    private static long finisherDamage() {
        long l2 = DH23Access.maxHp(victim);
        return Math.max(l2 > 0x3FFFFFFFFFFFFFFFL ? Long.MAX_VALUE : l2 * 2L, 2000000000L);
    }

    private static boolean aliveDuringFinisher() {
        if (BeastUltimateHitKill.alive()) {
            return true;
        }
        return phase == 12 && boss != null && DH23Access.alive(boss);
    }

    public static Image sbcScale(Image image, int n2, int n3) throws Exception {
        return BeastUltimateHitKill.fullscreen((Image)image, (int)n2, (int)n3, (boolean)true);
    }

    public static void sbcPlanet(q_0 q_02, long l2) throws Exception {
        BeastUltimateHitKill.planet(q_02, ai_0.jZ, ai_0.ka, l2);
    }

    public static synchronized boolean busyForSbc(c_0 c_02) {
        return BeastUltimateHitKill.busy(c_02);
    }

    public static synchronized void markSharedUse(long l2) {
        lastUsed = l2;
    }
}


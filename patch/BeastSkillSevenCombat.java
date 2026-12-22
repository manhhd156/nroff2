/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.ai_0;
import a.ba;
import a.c_0;
import a.q_0;
import java.lang.reflect.Field;
import javax.microedition.lcdui.Image;
import patch.BeastControlPause;
import patch.BeastFlight;
import patch.BeastGroundHeavy;
import patch.BeastGroundMedium;
import patch.BeastHitKillCharge;
import patch.BeastKiCharge;
import patch.BeastKiEnergy;
import patch.BeastKnockback;
import patch.BeastReaction;
import patch.BeastSkillFiveCombat;
import patch.BeastSkillFourCombat;
import patch.BeastSkillOneCombat;
import patch.BeastSkillSevenVisuals;
import patch.BeastSkillSixCinematicDraw;
import patch.BeastSkillSixCombat;
import patch.BeastSkillThreeCombat;
import patch.BeastSkillTwoCombat;
import patch.DH23Access;
import patch.EgoFlight;
import patch.GohanBeastWorldBoss;

public final class BeastSkillSevenCombat {
    private static final int TELE = 0;
    private static final int PREP = 1;
    private static final int WAIT = 2;
    private static final int MISS = 3;
    private static final int CAUGHT = 4;
    private static final int CINE1 = 5;
    private static final int REPOSITION = 6;
    private static final int STRIKE = 7;
    private static final int CINE2 = 8;
    private static final int FINISH = 9;
    private static final int KI_COST = 150;
    private static final long COUNTER_MS = 3000L;
    private static final long SUCCESS_COOLDOWN = 55000L;
    private static final long MISS_COOLDOWN = 25000L;
    private static final int[][] ORIG_X = new int[][]{{21, 21, 15, 8}, {20, 30}, {37, 37, 36, 37}, {41, 45}, {37, 37, 36, 37, 37, 37, 36, 37, 37, 37}, new int[0], {41, 45, 35}, {28, 27, 27, 83, 140, 145, 125, 149, 162, 270, 325, 316, 27, 27}, new int[0], {25, 19, 15}};
    private static final int[][] ORIG_Y = new int[][]{{63, 63, 59, 64}, {63, 64}, {89, 87, 90, 89}, {92, 98}, {89, 87, 90, 89, 89, 87, 90, 89, 89, 87}, new int[0], {92, 98, 73}, {47, 57, 57, 59, 68, 62, 53, 83, 47, 153, 169, 164, 57, 57}, new int[0], {58, 60, 60}};
    private static final int[] COUNTS = new int[]{4, 2, 4, 2, 10, 9, 3, 14, 11, 3};
    private static final String[] NAMES = new String[]{"Teletransporte_Chao", "Skill7_Pt1", "Skill7_Pt2", "Skill7_Errou", "Skill7_Acertou", "GohanBeast_Counter_Pt1", "Skill7_Pt3", "Skill7_Pt4", "GohanBeast_Counter_Pt2", "Skill7_Final"};
    private static final int[][] FRAME_UNITS = new int[][]{{1, 1, 1, 1}, {1, 1}, {1, 1, 1, 1}, {1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new int[0], {1, 1, 1}, {1, 6, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 4, 1}, new int[0], {2, 1, 1}};
    private static final int[][] FX_X = new int[][]{{155, 170, 206, 44, 46}, {209, 210, 208, 211, 210, 206, 138, 134, 97}, {10, 13, 20, 24, 26, 24}};
    private static final int[][] FX_Y = new int[][]{{92, 120, 141, 79, 85}, {191, 193, 191, 193, 193, 189, 92, 88, 88}, {51, 55, 52, 41, 31, 26}};
    private static final String[] FX_NAMES = new String[]{"Hit_Initial", "Hit_Strong", "Gohan_Beast_4"};
    private static final Image[][] IMAGES = new Image[10][];
    private static final Image[][] FX_IMAGES = new Image[3][];
    private static final Image[][] CINEMATICS = new Image[2][];
    private static Image BLACK_FLASH;
    private static c_0 boss;
    private static c_0 player;
    private static int phase;
    private static int frame;
    private static int lightCount;
    private static int face;
    private static int startX;
    private static int startY;
    private static int teleX;
    private static int teleY;
    private static int hitX;
    private static int hitY;
    private static int hitFace;
    private static int victimFloor;
    private static long phaseAt;
    private static long waitBegan;
    private static long lastFinished;
    private static long cooldown;
    private static long impactOneAt;
    private static long impactTwoAt;
    private static long throwAt;
    private static long protectedHp;
    private static long lastApproachTick;
    private static long aftermathAt;
    private static int aftermathX;
    private static int aftermathY;
    private static int aftermathFace;
    private static boolean reservation;
    private static boolean countered;
    private static boolean firstHit;
    private static boolean strongHit;
    private static boolean launched;
    private static Field stunUntil;

    private BeastSkillSevenCombat() {
    }

    public static synchronized void reset() {
        if (reservation && !countered) {
            BeastKiEnergy.gain(150);
        }
        BeastSkillSevenCombat.clear();
        lightCount = 0;
        lastFinished = 0L;
        cooldown = 0L;
        aftermathAt = -1L;
    }

    private static void clear() {
        boss = null;
        player = null;
        phase = -1;
        frame = 0;
        reservation = false;
        countered = false;
        firstHit = false;
        strongHit = false;
        launched = false;
        impactOneAt = -1L;
        impactTwoAt = -1L;
        throwAt = -1L;
    }

    public static synchronized boolean isActive() {
        return phase >= 0 && boss != null;
    }

    public static synchronized boolean activeFor(Object object) {
        return phase >= 0 && boss == object;
    }

    public static synchronized int phaseForTest() {
        return phase;
    }

    public static synchronized int frameForTest() {
        return frame;
    }

    public static synchronized int lightCountForTest() {
        return lightCount;
    }

    public static synchronized void onLightFinished() {
        if (lightCount < 35) {
            ++lightCount;
        }
    }

    private static boolean valid() {
        return boss != null && player != null && DH23Access.alive(boss) && DH23Access.alive(player);
    }

    private static int clampX(int n2) {
        return Math.max(25, Math.min(ba.pM - 25, n2));
    }

    private static void put(c_0 c_02, int n2, int n3) {
        EgoFlight.put(c_02, BeastSkillSevenCombat.clampX(n2), n3);
    }

    private static boolean otherBusy(c_0 c_02) {
        return BeastSkillOneCombat.activeFor(c_02) || BeastSkillTwoCombat.activeFor(c_02) || BeastSkillThreeCombat.activeFor(c_02) || BeastSkillFourCombat.activeFor(c_02) || BeastSkillFiveCombat.activeFor(c_02) || BeastSkillSixCombat.activeFor(c_02) || BeastGroundMedium.activeFor(c_02) || BeastGroundHeavy.activeFor(c_02) || BeastKiCharge.activeFor(c_02) || BeastHitKillCharge.activeFor(c_02) || BeastReaction.activeFor(c_02) || BeastFlight.modeForTest() != 0;
    }

    public static synchronized boolean tryStart(c_0 c_02, c_0 c_03, long l2) {
        if (BeastSkillSevenCombat.isActive() || c_02 == null || c_03 == null || lightCount < 35 || !DH23Access.alive(c_02) || !DH23Access.alive(c_03) || lastFinished > 0L && l2 - lastFinished < cooldown || BeastKiEnergy.currentKi() < 150 || BeastSkillSevenCombat.otherBusy(c_02)) {
            return false;
        }
        if (!BeastKiEnergy.spend(150)) {
            return false;
        }
        boss = c_02;
        player = c_03;
        reservation = true;
        countered = false;
        firstHit = false;
        strongHit = false;
        launched = false;
        impactOneAt = -1L;
        impactTwoAt = -1L;
        throwAt = -1L;
        protectedHp = DH23Access.hp(c_02);
        startX = DH23Access.x(c_02);
        startY = DH23Access.ypos(c_02);
        face = DH23Access.x(c_03) >= startX ? 1 : -1;
        teleX = BeastSkillSevenCombat.clampX(DH23Access.x(c_03) - face * 120);
        teleY = DH23Access.ypos(c_03);
        victimFloor = Math.max(teleY, DH23Access.ypos(c_03));
        lightCount = 0;
        phase = 0;
        frame = 0;
        phaseAt = l2;
        return true;
    }

    public static synchronized boolean absorbAndCounter(Object object, long l2, long l3) {
        if (BeastControlPause.isPaused(object)) {
            return false;
        }
        if (!BeastSkillSevenCombat.activeFor(object) || l2 <= 0L && l3 <= 0L) {
            return false;
        }
        long l4 = System.currentTimeMillis();
        if (phase == 1 || phase == 2) {
            int n2;
            if (l4 - waitBegan >= 3000L) {
                BeastSkillSevenCombat.enter(3, l4);
                return false;
            }
            countered = true;
            reservation = false;
            hitX = DH23Access.x(player);
            hitY = DH23Access.ypos(player);
            face = BeastSkillSevenVisuals.direction(DH23Access.x(player), DH23Access.x(boss));
            victimFloor = Math.max(DH23Access.ypos(boss), hitY);
            int n3 = DH23Access.x(boss) - hitX;
            boolean bl2 = (long)n3 * (long)n3 + (long)(n2 = DH23Access.ypos(boss) - hitY) * (long)n2 <= 19600L;
            BeastSkillSevenCombat.holdStun(l4 + 600L);
            BeastSkillSevenCombat.enter(bl2 ? 4 : 6, l4);
            return true;
        }
        return phase != 0 && phase != 3;
    }

    public static synchronized void protectHp(Object object) {
        if (BeastControlPause.isPaused(object)) {
            return;
        }
        if (BeastSkillSevenCombat.activeFor(object) && phase != 0 && phase != 3 && protectedHp > 0L && DH23Access.hp(boss) < protectedHp) {
            DH23Access.setHp(boss, protectedHp);
        }
    }

    private static void holdStun(long l2) {
        if (!BeastSkillSevenCombat.valid()) {
            return;
        }
        try {
            if (stunUntil == null) {
                stunUntil = Class.forName("a.c").getDeclaredField("blackRoseStunUntil");
                stunUntil.setAccessible(true);
            }
            player.blackRoseSpecialStunPulse();
            stunUntil.setLong(player, Math.max(stunUntil.getLong(player), l2));
        }
        catch (Throwable throwable) {
            try {
                player.blackRoseSpecialStunPulse();
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
        }
    }

    private static long duration(int n2) {
        if (n2 == 0) {
            return 222L;
        }
        if (n2 == 5) {
            return 900L;
        }
        if (n2 == 8) {
            return 1100L;
        }
        int n3 = 0;
        for (int n4 : FRAME_UNITS[n2]) {
            n3 += n4;
        }
        return (long)n3 * 1000L / 15L;
    }

    private static int frameAt(int n2, long l2) {
        if (n2 == 2) {
            return (int)(Math.max(0L, l2) * 15L / 1000L) % 4;
        }
        if (n2 == 5 || n2 == 8) {
            return (int)Math.min((long)(COUNTS[n2] - 1), Math.max(0L, l2) * 10L / 1000L);
        }
        if (n2 == 0) {
            return (int)Math.min(3L, Math.max(0L, l2) * 18L / 1000L);
        }
        long l3 = Math.max(0L, l2) * 15L / 1000L;
        for (int i = 0; i < FRAME_UNITS[n2].length; ++i) {
            if (l3 < (long)FRAME_UNITS[n2][i]) {
                return i;
            }
            l3 -= (long)FRAME_UNITS[n2][i];
        }
        return COUNTS[n2] - 1;
    }

    private static void enter(int n2, long l2) {
        phase = n2;
        phaseAt = l2;
        frame = 0;
        if (n2 == 1) {
            waitBegan = l2;
            protectedHp = DH23Access.hp(boss);
        }
        if (n2 == 6) {
            face = DH23Access.x(player) >= DH23Access.x(boss) ? 1 : -1;
            hitX = DH23Access.x(player);
            hitY = DH23Access.ypos(player);
        }
        if (n2 == 7) {
            face = DH23Access.x(player) >= DH23Access.x(boss) ? 1 : -1;
            BeastSkillSevenCombat.put(boss, DH23Access.x(player) - face * 120, DH23Access.ypos(player));
            lastApproachTick = l2;
        }
        if (n2 == 3) {
            // empty if block
        }
        if (n2 == 9) {
            throwAt = l2;
            aftermathAt = l2;
            aftermathX = DH23Access.x(boss);
            aftermathY = DH23Access.ypos(boss) - 18;
            aftermathFace = face;
            if (!launched && BeastSkillSevenCombat.valid()) {
                launched = true;
                BeastKnockback.start(player, face);
                BeastSkillSevenCombat.holdStun(l2 + 350L);
            }
        }
    }

    private static void end(long l2, boolean bl2) {
        if (!bl2 && reservation) {
            BeastKiEnergy.gain(150);
        }
        lastFinished = l2;
        cooldown = bl2 ? 55000L : 25000L;
        BeastSkillSevenCombat.clear();
    }

    private static void advance(long l2) {
        if (!BeastSkillSevenCombat.valid()) {
            BeastSkillSevenCombat.end(l2, countered);
            return;
        }
        if (phase != 0 && phase != 3) {
            BeastSkillSevenCombat.protectHp(boss);
        }
        for (int i = 0; i < 12 && BeastSkillSevenCombat.isActive(); ++i) {
            if (phase == 0 && l2 - phaseAt >= BeastSkillSevenCombat.duration(0)) {
                BeastSkillSevenCombat.put(boss, teleX, teleY);
                BeastSkillSevenCombat.enter(1, phaseAt + BeastSkillSevenCombat.duration(0));
                continue;
            }
            if (phase == 1 && l2 - phaseAt >= BeastSkillSevenCombat.duration(1)) {
                BeastSkillSevenCombat.enter(2, phaseAt + BeastSkillSevenCombat.duration(1));
                continue;
            }
            if (phase == 2 && l2 - waitBegan >= 3000L) {
                BeastSkillSevenCombat.enter(3, waitBegan + 3000L);
                continue;
            }
            if (phase == 3 && l2 - phaseAt >= BeastSkillSevenCombat.duration(3)) {
                BeastSkillSevenCombat.end(l2, false);
                return;
            }
            if (phase == 4 && l2 - phaseAt >= BeastSkillSevenCombat.duration(4)) {
                BeastSkillSevenCombat.enter(5, phaseAt + BeastSkillSevenCombat.duration(4));
                continue;
            }
            if (phase == 5 && l2 - phaseAt >= BeastSkillSevenCombat.duration(5)) {
                BeastSkillSevenCombat.enter(6, phaseAt + BeastSkillSevenCombat.duration(5));
                continue;
            }
            if (phase == 6 && l2 - phaseAt >= BeastSkillSevenCombat.duration(6)) {
                BeastSkillSevenCombat.enter(7, phaseAt + BeastSkillSevenCombat.duration(6));
                continue;
            }
            if (phase == 7 && l2 - phaseAt >= BeastSkillSevenCombat.duration(7)) {
                BeastSkillSevenCombat.enter(8, phaseAt + BeastSkillSevenCombat.duration(7));
                continue;
            }
            if (phase == 8 && l2 - phaseAt >= BeastSkillSevenCombat.duration(8)) {
                BeastSkillSevenCombat.enter(9, phaseAt + BeastSkillSevenCombat.duration(8));
                continue;
            }
            if (phase != 9 || l2 - phaseAt < BeastSkillSevenCombat.duration(9)) break;
            BeastSkillSevenCombat.end(l2, true);
            return;
        }
        if (!BeastSkillSevenCombat.isActive()) {
            return;
        }
        long l3 = Math.max(0L, l2 - phaseAt);
        frame = BeastSkillSevenCombat.frameAt(phase, l3);
        if (phase == 0) {
            BeastSkillSevenCombat.put(boss, frame < 2 ? startX : teleX, frame < 2 ? startY : teleY);
        } else if (phase == 1 || phase == 2 || phase == 3 || phase == 4) {
            BeastSkillSevenCombat.put(boss, teleX, teleY);
        } else if (phase == 6) {
            BeastSkillSevenCombat.put(boss, DH23Access.x(player) - face * 120, DH23Access.ypos(player));
        } else if (phase == 7) {
            BeastSkillSevenCombat.strikeMotion(l2);
        }
        if (countered && phase != 9 && (phase == 7 || phase == 8 || phase == 4 || phase == 5 || phase == 6)) {
            BeastSkillSevenCombat.put(player, hitX, hitY);
            BeastSkillSevenCombat.holdStun(l2 + 350L);
        }
        if (phase == 9) {
            BeastKnockback.tick();
        }
    }

    private static void strikeMotion(long l2) {
        if (!BeastSkillSevenCombat.valid()) {
            return;
        }
        if (frame == 1) {
            long l3 = Math.max(0L, Math.min(100L, l2 - lastApproachTick));
            int n2 = DH23Access.x(boss);
            int n3 = DH23Access.x(player) - face * 26;
            int n4 = Math.max(1, (int)(500L * l3 / 1000L));
            int n5 = n3 > n2 ? Math.min(n3, n2 + n4) : Math.max(n3, n2 - n4);
            BeastSkillSevenCombat.put(boss, n5, DH23Access.ypos(player));
            lastApproachTick = l2;
            if (!firstHit && Math.abs(n5 - n3) <= 8) {
                firstHit = true;
                impactOneAt = l2;
                DH23Access.damage(player, GohanBeastWorldBoss.rollBaseDamage());
                BeastSkillSevenCombat.holdStun(l2 + 700L);
            }
        } else {
            lastApproachTick = l2;
            if (frame > 1 && !firstHit) {
                firstHit = true;
                impactOneAt = l2;
                BeastSkillSevenCombat.put(boss, DH23Access.x(player) - face * 26, DH23Access.ypos(player));
                DH23Access.damage(player, GohanBeastWorldBoss.rollBaseDamage());
            }
        }
        if (frame >= 9 && !strongHit) {
            strongHit = true;
            impactTwoAt = l2;
            DH23Access.damage(player, GohanBeastWorldBoss.rollBaseDamage());
            BeastSkillSevenCombat.holdStun(l2 + 800L);
        }
    }

    private static Image image(int n2, int n3) throws Exception {
        if (IMAGES[n2] == null) {
            BeastSkillSevenCombat.IMAGES[n2] = new Image[COUNTS[n2]];
        }
        if (IMAGES[n2][n3] == null) {
            String string = n2 == 0 ? "/x1/beast_intro/teleport/Teletransporte_Chao/frame_" : "/x1/beast_intro/skill7/" + NAMES[n2] + "/frame_";
            BeastSkillSevenCombat.IMAGES[n2][n3] = Image.createImage((String)(string + String.valueOf(n3 / 100) + String.valueOf(n3 / 10 % 10) + String.valueOf(n3 % 10) + ".png"));
        }
        return IMAGES[n2][n3];
    }

    private static Image cine(int n2, int n3) throws Exception {
        int n4;
        int n5 = n4 = n2 == 5 ? 0 : 1;
        if (CINEMATICS[n4] == null) {
            BeastSkillSevenCombat.CINEMATICS[n4] = new Image[COUNTS[n2]];
        }
        if (CINEMATICS[n4][n3] == null) {
            BeastSkillSevenCombat.CINEMATICS[n4][n3] = Image.createImage((String)("/x1/beast_intro/skill7/cinematic/" + NAMES[n2] + "/frame_" + String.valueOf(n3 / 100) + String.valueOf(n3 / 10 % 10) + String.valueOf(n3 % 10) + ".png"));
        }
        return CINEMATICS[n4][n3];
    }

    private static Image effect(int n2, int n3) throws Exception {
        if (FX_IMAGES[n2] == null) {
            BeastSkillSevenCombat.FX_IMAGES[n2] = new Image[FX_X[n2].length];
        }
        if (FX_IMAGES[n2][n3] == null) {
            BeastSkillSevenCombat.FX_IMAGES[n2][n3] = Image.createImage((String)("/x1/beast_intro/skill7/effects/" + FX_NAMES[n2] + "/frame_00" + n3 + ".png"));
        }
        return FX_IMAGES[n2][n3];
    }

    private static void sprite(q_0 q_02, Image image, int n2, int n3, int n4, int n5, int n6) {
        int n7 = image.getWidth();
        int n8 = image.getHeight();
        q_02.a(image, 0, 0, n7, n8, n6 < 0 ? 2 : 0, n2 - (n6 < 0 ? n7 - n4 : n4), n3 - n5, 20);
    }

    private static void drawActor(q_0 q_02) throws Exception {
        if (phase == 5 || phase == 8) {
            return;
        }
        Image image = BeastSkillSevenCombat.image(phase, frame);
        BeastSkillSevenCombat.sprite(q_02, image, DH23Access.x(boss), DH23Access.ypos(boss), ORIG_X[phase][frame], ORIG_Y[phase][frame], face);
    }

    private static void drawFx(q_0 q_02, int n2, long l2, int n3, int n4, int n5) throws Exception {
        int n6;
        int n7 = n2 == 0 ? 22 : (n6 = n2 == 1 ? 25 : 10);
        if (l2 < 0L || l2 >= 1000L * (long)FX_X[n2].length / (long)n6) {
            return;
        }
        int n8 = (int)Math.min((long)(FX_X[n2].length - 1), l2 * (long)n6 / 1000L);
        BeastSkillSevenCombat.sprite(q_02, BeastSkillSevenVisuals.opacity70IfThird(BeastSkillSevenCombat.effect(n2, n8), n2, n8), n3, n4, FX_X[n2][n8], FX_Y[n2][n8], n5);
    }

    private static void drawFlash(q_0 q_02) throws Exception {
        BeastSkillSevenVisuals.drawFlash(q_02, phase, frame, System.currentTimeMillis(), hitX, hitY);
    }

    private static void drawEffects(q_0 q_02, long l2) throws Exception {
        BeastSkillSevenCombat.drawFx(q_02, 0, l2 - impactOneAt, hitX, hitY - 25, face);
        BeastSkillSevenCombat.drawFx(q_02, 1, l2 - impactTwoAt, hitX, hitY - 30, face);
    }

    private static void drawAftermath(q_0 q_02, long l2) throws Exception {
        if (aftermathAt < 0L || l2 - aftermathAt >= 850L) {
            return;
        }
        BeastSkillSevenCombat.drawFx(q_02, 2, l2 - aftermathAt, aftermathX + aftermathFace * 200, aftermathY, -aftermathFace);
        BeastSkillSevenCombat.drawFx(q_02, 2, l2 - aftermathAt - 100L, aftermathX + aftermathFace * 400, aftermathY, -aftermathFace);
        BeastSkillSevenCombat.drawFx(q_02, 2, l2 - aftermathAt - 200L, aftermathX + aftermathFace * 600, aftermathY, -aftermathFace);
    }

    public static synchronized boolean renderActive(Object object) {
        if (BeastControlPause.renderCurrent(object)) {
            return true;
        }
        if (!BeastSkillSevenCombat.isActive()) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        BeastSkillSevenCombat.advance(l2);
        if (!BeastSkillSevenCombat.isActive()) {
            return false;
        }
        try {
            q_0 q_02 = (q_0)object;
            BeastSkillSevenCombat.drawFlash(q_02);
            BeastSkillSevenCombat.drawActor(q_02);
            BeastSkillSevenCombat.drawEffects(q_02, l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    public static synchronized void renderForeground(q_0 q_02) {
        if (q_02 == null) {
            return;
        }
        try {
            if (phase == 7 && BeastSkillSevenCombat.valid() && frame >= 6) {
                BeastSkillSevenCombat.drawActor(q_02);
                BeastSkillSevenCombat.drawEffects(q_02, System.currentTimeMillis());
            }
            BeastSkillSevenCombat.drawAftermath(q_02, System.currentTimeMillis());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static synchronized void paintCinematic(Object object) {
        if (!BeastSkillSevenCombat.isActive()) {
            return;
        }
        BeastSkillSevenCombat.advance(System.currentTimeMillis());
        if (phase != 5 && phase != 8 || object == null) {
            return;
        }
        try {
            q_0 q_02 = (q_0)object;
            int n2 = q_02.i();
            int n3 = q_02.j();
            if (n2 != 0 || n3 != 0) {
                q_02.e(-n2, -n3);
            }
            try {
                q_02.f(0, 0, ai_0.jZ, ai_0.ka);
                BeastSkillSixCinematicDraw.draw(q_02, BeastSkillSevenCombat.cine(phase, frame), ai_0.jZ / 2, ai_0.ka / 2, 3, -face);
            }
            finally {
                if (n2 != 0 || n3 != 0) {
                    q_02.e(n2, n3);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        phase = -1;
        impactOneAt = -1L;
        impactTwoAt = -1L;
        throwAt = -1L;
        aftermathAt = -1L;
    }
}


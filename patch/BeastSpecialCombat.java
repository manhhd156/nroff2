/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.c_0;
import a.q_0;
import java.util.Random;
import javax.microedition.lcdui.Image;
import patch.BeastChase;
import patch.BeastControlPause;
import patch.BeastFlight;
import patch.BeastGroundHeavy;
import patch.BeastGroundMedium;
import patch.BeastHeavyMotion;
import patch.BeastHitKillCharge;
import patch.BeastKiCharge;
import patch.BeastKiEnergy;
import patch.BeastKnockback;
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
import patch.BeastUltimateHitKill;
import patch.DH23Access;
import patch.GohanBeastWorldBoss;

public final class BeastSpecialCombat {
    private static final int OFF = -1;
    private static final int NORMAL = 0;
    private static final int CROUCH = 1;
    private static final int AERIAL = 2;
    private static final int TELE = 0;
    private static final int ATTACK = 1;
    private static final int LAND = 2;
    private static final int READY_LIGHTS = 12;
    private static final int KI_COST = 100;
    private static final long COOLDOWN_MS = 25000L;
    private static final long TELE_MS = 222L;
    private static final long LAND_MS = 350L;
    private static final String ROOT = "/x1/beast_intro/special/";
    private static final String[] NAMES = new String[]{"Special", "Special_Agachado", "Special_Aereo", "Teletransporte_Chao", "Pulando", "FX322_Animation4", "FX322_Animation3", "FX329_Pulo"};
    private static final int[] COUNTS = new int[]{16, 8, 13, 4, 4, 11, 20, 10};
    private static final int[] FPS = new int[]{17, 17, 17, 18, 12, 24, 24, 12};
    private static final int[][] OX = new int[][]{{16, 19, 26, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 14}, {16, 26, 36, 23, 23, 22, 22, 22}, {16, 14, 12, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11}, {21, 21, 15, 8}, {17, 11, 15, 18}, {27, 50, 57, 65, 70, 71, 72, 74, 75, 77, 76}, {27, 28, 50, 57, 65, 70, 71, 72, 74, 68, 76, 80, 87, 91, 97, 103, 108, 118, 122, 127}, {80, 80, 80, 80, 80, 80, 80, 80, 80, 80}};
    private static final int[][] OY = new int[][]{{57, 56, 57, 54, 54, 54, 70, 68, 69, 70, 68, 69, 59, 59, 62, 63}, {51, 67, 80, 59, 72, 75, 57, 54}, {60, 61, 63, 64, 64, 64, 64, 64, 64, 64, 64, 64, 64}, {63, 63, 59, 64}, {64, 54, 56, 65}, {11, 17, 24, 37, 45, 45, 47, 50, 8, 4, 49}, {11, 11, 17, 24, 37, 45, 45, 47, 50, 19, 13, 13, 14, 14, 12, 12, 8, 8, 4, 4}, {75, 75, 75, 75, 75, 75, 75, 75, 75, 75}};
    private static final Image[][] IMAGES = new Image[NAMES.length][];
    private static final Random RNG = new Random();
    private static c_0 boss;
    private static c_0 victim;
    private static int move;
    private static int phase;
    private static int frame;
    private static int face;
    private static int lightCount;
    private static int startX;
    private static int startY;
    private static int teleX;
    private static int teleY;
    private static int groundY;
    private static long phaseAt;
    private static long lastUsed;
    private static long lastHitAt;
    private static boolean hitDone;
    private static boolean teleMoved;

    private BeastSpecialCombat() {
    }

    public static synchronized void reset() {
        BeastSpecialCombat.clear();
        lightCount = 0;
        lastUsed = -1L;
    }

    private static void clear() {
        boss = null;
        victim = null;
        move = -1;
        phase = 0;
        frame = 0;
        lastHitAt = -1L;
        hitDone = false;
        teleMoved = false;
    }

    public static synchronized void onLightFinished() {
        if (lightCount < 10000) {
            ++lightCount;
        }
    }

    public static synchronized int lightCountForTest() {
        return lightCount;
    }

    public static synchronized int variationForTest() {
        return move;
    }

    public static synchronized int phaseForTest() {
        return move == -1 ? -1 : phase;
    }

    public static synchronized int frameForTest() {
        return frame;
    }

    public static synchronized boolean activeFor(Object object) {
        return move != -1 && object == boss;
    }

    private static int clampX(int n2) {
        return Math.max(25, Math.min(1900, n2));
    }

    private static boolean valid() {
        return boss != null && victim != null && DH23Access.alive(boss) && DH23Access.alive(victim) && DH23Access.z(boss) == -30118;
    }

    private static void put(int n2, int n3) {
        DH23Access.setX(boss, n2);
        DH23Access.setY(boss, n3);
    }

    private static boolean otherBusy(c_0 c_02) {
        if (BeastUltimateHitKill.activeFor(c_02)) {
            return true;
        }
        return BeastSkillOneCombat.activeFor(c_02) || BeastSkillTwoCombat.activeFor(c_02) || BeastSkillThreeCombat.activeFor(c_02) || BeastSkillFourCombat.activeFor(c_02) || BeastSkillFiveCombat.activeFor(c_02) || BeastSkillSixCombat.activeFor(c_02) || BeastSkillSevenCombat.activeFor(c_02) || BeastSkillEightCombat.activeFor(c_02) || BeastGroundMedium.activeFor(c_02) || BeastGroundHeavy.activeFor(c_02) || BeastKiCharge.activeFor(c_02) || BeastHitKillCharge.activeFor(c_02) || BeastReaction.activeFor(c_02) || BeastHeavyMotion.active() || BeastLight.activeMoveForTest() >= 0 || BeastFlight.modeForTest() != 0 || BeastSparking.activeFor(c_02);
    }

    private static boolean tryStart(c_0 c_02, c_0 c_03, long l2) {
        if (move != -1 || c_02 == null || c_03 == null || lightCount < 12 || !DH23Access.alive(c_02) || !DH23Access.alive(c_03) || DH23Access.z(c_02) != -30118 || lastUsed >= 0L && l2 - lastUsed < 25000L || BeastSpecialCombat.otherBusy(c_02)) {
            return false;
        }
        if (!BeastKiEnergy.spend(100)) {
            return false;
        }
        boss = c_02;
        victim = c_03;
        move = RNG.nextInt(3);
        phase = 1;
        phaseAt = l2;
        frame = 0;
        startX = DH23Access.x(c_02);
        startY = DH23Access.ypos(c_02);
        face = DH23Access.x(c_03) >= startX ? 1 : -1;
        teleX = startX;
        teleY = startY;
        groundY = startY;
        if (move == 2) {
            int n2;
            int n3 = DH23Access.x(c_03);
            int n4 = n3 - face * 100;
            if (n4 < 30 || n4 > 1880) {
                face = -face;
                n4 = n3 - face * 100;
            }
            groundY = (n2 = BeastFlight.groundBelowForLanding(teleX = BeastSpecialCombat.clampX(n4), Math.max(45, startY - 95))) >= 0 ? n2 : startY;
            teleY = Math.max(45, groundY - 70);
            phase = 0;
        }
        lightCount = 0;
        lastUsed = l2;
        lastHitAt = -1L;
        hitDone = false;
        teleMoved = false;
        BeastChase.reset();
        return true;
    }

    public static synchronized boolean tryStartOrRender(Object object, Object object2) {
        if (!(object instanceof c_0)) {
            return false;
        }
        if (move != -1) {
            return BeastSpecialCombat.renderActive(object, object2);
        }
        c_0 c_02 = DH23Access.player();
        if (!BeastSpecialCombat.tryStart((c_0)object, c_02, System.currentTimeMillis())) {
            return false;
        }
        return BeastSpecialCombat.renderActive(object, object2);
    }

    private static void finish() {
        if (boss != null && move == 2) {
            BeastSpecialCombat.put(teleX, groundY);
            BeastFlight.landForLanding(boss);
        }
        BeastSpecialCombat.clear();
        BeastChase.reset();
    }

    private static int currentFrame(long l2) {
        if (phase == 0) {
            return Math.min(3, (int)(Math.max(0L, l2 - phaseAt) * 18L / 1000L));
        }
        if (phase == 2) {
            return Math.min(3, (int)(Math.max(0L, l2 - phaseAt) * 12L / 1000L));
        }
        return Math.min(COUNTS[move] - 1, (int)(Math.max(0L, l2 - phaseAt) * 17L / 1000L));
    }

    private static void update(long l2) {
        if (move == -1) {
            return;
        }
        if (!BeastSpecialCombat.valid()) {
            BeastSpecialCombat.clear();
            return;
        }
        if (phase == 0 && !teleMoved && l2 - phaseAt >= 111L) {
            BeastSpecialCombat.put(teleX, teleY);
            teleMoved = true;
        }
        if (phase == 0 && l2 - phaseAt >= 222L) {
            BeastSpecialCombat.put(teleX, teleY);
            phaseAt += 222L;
            phase = 1;
            frame = 0;
        }
        if (phase == 1 && l2 - phaseAt >= (long)COUNTS[move] * 1000L / 17L) {
            if (move == 2) {
                phase = 2;
                phaseAt += (long)COUNTS[move] * 1000L / 17L;
                frame = 0;
            } else {
                BeastSpecialCombat.finish();
                return;
            }
        }
        if (phase == 2) {
            long l3 = Math.max(0L, l2 - phaseAt);
            if (l3 >= 350L) {
                BeastSpecialCombat.finish();
                return;
            }
            int n2 = teleY + (int)((long)(groundY - teleY) * l3 / 350L);
            BeastSpecialCombat.put(teleX, n2);
        }
        frame = BeastSpecialCombat.currentFrame(l2);
        if (phase == 1) {
            BeastSpecialCombat.strike(l2);
        }
    }

    private static boolean targetOnRay() {
        if (!BeastSpecialCombat.valid()) {
            return false;
        }
        int n2 = (DH23Access.x(victim) - DH23Access.x(boss)) * face;
        int n3 = DH23Access.ypos(victim) - DH23Access.ypos(boss);
        if (move == 0) {
            int[] nArray = new int[]{158, 189, 220, 347, 347, 347};
            int n4 = nArray[Math.max(0, Math.min(5, frame - 6))];
            return n2 >= 5 && n2 <= n4 - 12 && n3 >= -62 && n3 <= 45;
        }
        if (move == 1) {
            return n2 >= 5 && n2 <= 165 && n3 >= -58 && n3 <= 55;
        }
        return n2 >= 22 && n2 <= 205 && n3 >= 8 && n3 <= 205 && Math.abs(n3 - n2 * 7 / 10) <= 58;
    }

    private static void strike(long l2) {
        if (move == 0) {
            if (frame >= 6 && frame <= 11 && BeastSpecialCombat.targetOnRay() && (lastHitAt < 0L || l2 - lastHitAt >= 100L)) {
                DH23Access.damage(victim, GohanBeastWorldBoss.rollBaseDamage());
                lastHitAt = l2;
            }
        } else if (!hitDone && (move == 1 && frame >= 5 || move == 2 && frame >= 9)) {
            hitDone = true;
            if (BeastSpecialCombat.targetOnRay()) {
                DH23Access.damage(victim, GohanBeastWorldBoss.rollBaseDamage());
                if (DH23Access.alive(victim)) {
                    BeastKnockback.start(victim, face);
                }
            }
        }
    }

    private static Image image(int n2, int n3) throws Exception {
        if (IMAGES[n2] == null) {
            BeastSpecialCombat.IMAGES[n2] = new Image[COUNTS[n2]];
        }
        if (IMAGES[n2][n3] == null) {
            String string = ROOT + NAMES[n2] + "/frame_" + n3 / 100 + n3 / 10 % 10 + n3 % 10 + ".png";
            BeastSpecialCombat.IMAGES[n2][n3] = Image.createImage((String)string);
        }
        return IMAGES[n2][n3];
    }

    private static void draw(q_0 q_02, int n2, int n3, int n4, int n5) throws Exception {
        Image image;
        Image image2 = image = BeastSpecialCombat.image(n2, n3);
        int n6 = image2.getWidth();
        int n7 = image2.getHeight();
        int n8 = n4 - (face < 0 ? n6 - OX[n2][n3] : OX[n2][n3]);
        q_02.a(image, 0, 0, n6, n7, face < 0 ? 2 : 0, n8, n5 - OY[n2][n3], 20);
    }

    private static void effect(q_0 q_02, long l2) throws Exception {
        if (phase != 1) {
            return;
        }
        long l3 = l2 - phaseAt;
        if (move == 0 && frame >= 6) {
            int n2 = frame < 12 ? 5 : 6;
            int n3 = (int)Math.max(0L, (l3 - 352L) * 24L / 1000L);
            int n4 = n2 == 5 ? Math.min(10, n3) : Math.min(19, Math.max(0, (int)((l3 - 705L) * 24L / 1000L)));
            BeastSpecialCombat.draw(q_02, n2, n4, DH23Access.x(boss) + face * 38, DH23Access.ypos(boss) - 43);
        } else if (move == 1 && frame >= 1 && frame <= 6) {
            int n5 = Math.min(9, (int)Math.max(0L, (l3 - 58L) * 12L / 1000L));
            BeastSpecialCombat.draw(q_02, 7, n5, DH23Access.x(boss), DH23Access.ypos(boss));
        }
    }

    public static synchronized boolean renderActive(Object object, Object object2) {
        if (BeastControlPause.render(object, object2)) {
            return true;
        }
        if (!BeastSpecialCombat.activeFor(object)) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        BeastSpecialCombat.update(l2);
        if (!BeastSpecialCombat.activeFor(object)) {
            return false;
        }
        try {
            q_0 q_02 = (q_0)object2;
            if (phase == 0) {
                int n2 = frame < 2 ? startX : teleX;
                int n3 = frame < 2 ? startY : teleY;
                BeastSpecialCombat.draw(q_02, 3, frame, n2, n3);
            } else if (phase == 2) {
                BeastSpecialCombat.draw(q_02, 4, frame, DH23Access.x(boss), DH23Access.ypos(boss));
            } else {
                if (move == 1) {
                    BeastSpecialCombat.effect(q_02, l2);
                }
                BeastSpecialCombat.draw(q_02, move, frame, DH23Access.x(boss), DH23Access.ypos(boss));
                if (move == 0) {
                    BeastSpecialCombat.effect(q_02, l2);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    static {
        move = -1;
        lastUsed = -1L;
        lastHitAt = -1L;
    }
}


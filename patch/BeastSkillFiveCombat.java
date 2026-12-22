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
import patch.BeastChase;
import patch.BeastControlPause;
import patch.BeastFlight;
import patch.BeastGroundHeavy;
import patch.BeastGroundMedium;
import patch.BeastHeavyMotion;
import patch.BeastHitKillCharge;
import patch.BeastKiCharge;
import patch.BeastKiEnergy;
import patch.BeastLight;
import patch.BeastReaction;
import patch.BeastSkillFiveEffects;
import patch.BeastSkillFourCombat;
import patch.BeastSkillOneCombat;
import patch.BeastSkillThreeCombat;
import patch.BeastSkillTwoCombat;
import patch.DH23Access;
import patch.EgoFlight;
import patch.GohanBeastWorldBoss;

public final class BeastSkillFiveCombat {
    private static final int CHARGE = 0;
    private static final int BEAM_START = 1;
    private static final int BEAM_LONG = 2;
    private static final int BEAM_END = 3;
    private static final int REQUIRED_LIGHTS = 30;
    private static final int KI_COST = 200;
    private static final int FPS = 15;
    private static final int PUSH_RADIUS_X = 100;
    private static final int PUSH_RADIUS_Y = 80;
    private static final int PUSH_DISTANCE = 200;
    private static final long PUSH_MS = 500L;
    private static final long HIT_INTERVAL_MS = 200L;
    private static final long COOLDOWN_MS = 80000L;
    private static final String[] NAMES = new String[]{"Skill5_Pt1", "Skill5_Pt2", "Skill5_Pt3", "Skill5_Final"};
    private static final int[] COUNTS = new int[]{42, 3, 3, 3};
    private static final int[] REPEATS = new int[]{1, 1, 7, 1};
    private static final int[][] OX = new int[][]{{16, 84, 145, 155, 160, 170, 75, 73, 72, 78, 49, 50, 48, 50, 49, 50, 48, 50, 49, 50, 49, 54, 97, 68, 67, 68, 53, 116, 122, 100, 91, 87, 91, 95, 85, 64, 68, 68, 65, 68, 51, 47}, {61, 70, 66}, {61, 70, 66}, {65, 68, 16}};
    private static final int[][] OY = new int[][]{{59, 174, 195, 196, 215, 226, 196, 193, 178, 140, 102, 105, 105, 100, 102, 105, 105, 100, 102, 105, 105, 100, 134, 117, 105, 100, 102, 105, 105, 100, 102, 105, 105, 100, 102, 105, 105, 100, 102, 105, 105, 100}, {76, 78, 79}, {75, 78, 75}, {97, 101, 59}};
    private static final int[][] WIDTH = new int[][]{new int[0], {234, 280, 350}, {490, 499, 495}, new int[0]};
    private static final Image[][] IMAGES = new Image[4][];
    private static c_0 owner;
    private static c_0 victim;
    private static int phase;
    private static int frame;
    private static int lights;
    private static int face;
    private static long phaseElapsed;
    private static long lastTick;
    private static long lastUsed;
    private static long lastHit;
    private static long pushAge;
    private static boolean beamTagged;
    private static boolean pushTriggered;
    private static int pushX;
    private static int pushY;
    private static int pushDir;
    private static Field stunField;

    private BeastSkillFiveCombat() {
    }

    private static long duration(int n2) {
        return ((long)(COUNTS[n2] * REPEATS[n2]) * 1000L + 15L - 1L) / 15L;
    }

    private static int clampX(int n2) {
        return Math.max(25, Math.min(ba.pM - 25, n2));
    }

    private static double ease(double d2) {
        d2 = Math.max(0.0, Math.min(1.0, d2));
        return d2 * d2 * (3.0 - 2.0 * d2);
    }

    private static void put(c_0 c_02, int n2, int n3) {
        EgoFlight.put(c_02, BeastSkillFiveCombat.clampX(n2), n3);
    }

    private static boolean valid() {
        return owner != null && victim != null && DH23Access.alive(owner) && DH23Access.alive(victim);
    }

    private static void clear() {
        owner = null;
        victim = null;
        phase = -1;
        frame = 0;
        beamTagged = false;
        pushTriggered = false;
        pushAge = 0L;
        phaseElapsed = 0L;
    }

    public static synchronized void reset() {
        BeastSkillFiveCombat.clear();
        BeastSkillFiveEffects.reset();
        lights = 0;
        lastUsed = 0L;
    }

    public static synchronized void onLightFinished() {
        if (lights < 30) {
            ++lights;
        }
    }

    public static synchronized boolean activeFor(Object object) {
        return phase >= 0 && owner == object;
    }

    public static synchronized boolean isActive() {
        return phase >= 0 && owner != null;
    }

    public static int frameForTest(int n2, long l2) {
        if (n2 < 0 || n2 >= COUNTS.length) {
            return -1;
        }
        int n3 = (int)Math.min((long)(COUNTS[n2] * REPEATS[n2]) - 1L, Math.max(0L, l2) * 15L / 1000L);
        return n3 % COUNTS[n2];
    }

    public static long durationForTest(int n2) {
        return BeastSkillFiveCombat.duration(n2);
    }

    public static int lightProgressForTest() {
        return lights;
    }

    public static synchronized boolean tryStart(c_0 c_02, c_0 c_03, long l2) {
        if (BeastSkillFiveCombat.activeFor(c_02)) {
            return true;
        }
        if (phase >= 0 || c_02 == null || c_03 == null || DH23Access.z(c_02) != -30118 || !DH23Access.alive(c_02) || !DH23Access.alive(c_03) || lights < 30 || lastUsed > 0L && l2 - lastUsed < 80000L || BeastKiEnergy.currentKi() < 200) {
            return false;
        }
        if (BeastSkillOneCombat.activeFor(c_02) || BeastSkillTwoCombat.activeFor(c_02) || BeastSkillThreeCombat.activeFor(c_02) || BeastSkillFourCombat.activeFor(c_02) || BeastGroundMedium.activeFor(c_02) || BeastGroundHeavy.activeFor(c_02) || BeastKiCharge.activeFor(c_02) || BeastReaction.activeFor(c_02) || BeastHitKillCharge.activeFor(c_02) || BeastHeavyMotion.active() || BeastFlight.modeForTest() != 0 || BeastLight.activeMoveForTest() >= 0) {
            return false;
        }
        if (!BeastKiEnergy.spend(200)) {
            return false;
        }
        owner = c_02;
        victim = c_03;
        face = DH23Access.x(c_03) >= DH23Access.x(c_02) ? 1 : -1;
        phase = 0;
        frame = 0;
        phaseElapsed = 0L;
        lastTick = l2;
        lastUsed = l2;
        lastHit = -200L;
        lights = 0;
        beamTagged = false;
        pushTriggered = false;
        pushAge = 0L;
        BeastSkillFiveEffects.reset();
        BeastChase.reset();
        return true;
    }

    private static void stun(long l2) {
        if (!BeastSkillFiveCombat.valid()) {
            return;
        }
        try {
            if (stunField == null) {
                stunField = Class.forName("a.c").getDeclaredField("blackRoseStunUntil");
                stunField.setAccessible(true);
            }
            victim.blackRoseSpecialStunPulse();
            stunField.setLong(victim, Math.max(stunField.getLong(victim), l2));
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

    private static void chargePush(long l2, long l3) {
        if (!pushTriggered && phase == 0 && frame >= 1 && Math.abs(DH23Access.x(victim) - DH23Access.x(owner)) <= 100 && Math.abs(DH23Access.ypos(victim) - DH23Access.ypos(owner)) <= 80) {
            pushTriggered = true;
            pushAge = 0L;
            pushX = DH23Access.x(victim);
            pushY = DH23Access.ypos(victim);
            int n2 = pushDir = pushX >= DH23Access.x(owner) ? 1 : -1;
        }
        if (!pushTriggered || pushAge >= 500L) {
            return;
        }
        pushAge = Math.min(500L, pushAge + l2);
        double d2 = BeastSkillFiveCombat.ease((double)pushAge / 500.0);
        int n3 = pushX + pushDir * (int)Math.round(200.0 * d2);
        int n4 = (int)Math.round(24.0 * Math.sin(Math.PI * d2));
        BeastSkillFiveCombat.put(victim, n3, pushY - n4);
        if (pushAge < 500L) {
            BeastSkillFiveCombat.stun(l3 + 110L);
        }
    }

    private static boolean beamOverlaps() {
        if (phase != 1 && phase != 2) {
            return false;
        }
        int n2 = (DH23Access.x(victim) - DH23Access.x(owner)) * face;
        int n3 = WIDTH[phase][frame] - OX[phase][frame] - 8;
        int n4 = DH23Access.ypos(victim) - DH23Access.ypos(owner);
        return n2 >= 5 && n2 <= n3 + 20 && n4 >= -78 && n4 <= 48;
    }

    private static long beamRemaining() {
        long l2 = BeastSkillFiveCombat.duration(phase) - phaseElapsed;
        for (int i = phase + 1; i <= 3; ++i) {
            l2 += BeastSkillFiveCombat.duration(i);
        }
        return Math.max(100L, l2);
    }

    private static void beamAttack(long l2) {
        if (BeastSkillFiveCombat.beamOverlaps()) {
            beamTagged = true;
            if (lastHit < 0L || l2 - lastHit >= 200L) {
                lastHit = l2;
                DH23Access.damage(victim, GohanBeastWorldBoss.rollBaseDamage());
                BeastSkillFiveEffects.strongHit(DH23Access.x(victim), DH23Access.ypos(victim), face, l2);
            }
        }
        if (beamTagged) {
            BeastSkillFiveCombat.stun(l2 + BeastSkillFiveCombat.beamRemaining() + 90L);
        }
    }

    private static void update(long l2) {
        if (!BeastSkillFiveCombat.valid()) {
            BeastSkillFiveCombat.clear();
            return;
        }
        long l3 = Math.max(0L, Math.min(66L, l2 - lastTick));
        lastTick = l2;
        phaseElapsed += l3;
        while (phase >= 0 && phaseElapsed >= BeastSkillFiveCombat.duration(phase)) {
            int n2 = phase;
            phaseElapsed -= BeastSkillFiveCombat.duration(phase);
            if (++phase > 3) {
                BeastSkillFiveCombat.clear();
                BeastChase.reset();
                return;
            }
            if (n2 == 0 && phase == 1) {
                BeastSkillFiveEffects.beginBeam(DH23Access.x(owner), DH23Access.ypos(owner), face, l2);
            }
            if (n2 != 2 || phase != 3) continue;
            BeastSkillFiveEffects.endBeam(l2);
        }
        frame = BeastSkillFiveCombat.frameForTest(phase, phaseElapsed);
        BeastSkillFiveCombat.chargePush(l3, l2);
        if (phase == 1 || phase == 2) {
            BeastSkillFiveEffects.beamTick(l2);
            BeastSkillFiveCombat.beamAttack(l2);
        }
        if (phase == 3 && beamTagged) {
            BeastSkillFiveCombat.stun(l2 + BeastSkillFiveCombat.beamRemaining() + 90L);
        }
    }

    private static Image sprite(int n2, int n3) throws Exception {
        if (IMAGES[n2] == null) {
            BeastSkillFiveCombat.IMAGES[n2] = new Image[COUNTS[n2]];
        }
        if (IMAGES[n2][n3] == null) {
            BeastSkillFiveCombat.IMAGES[n2][n3] = Image.createImage((String)("/x1/beast_intro/skill5/" + NAMES[n2] + "/frame_" + (n3 < 10 ? "00" : "0") + n3 + ".png"));
        }
        return IMAGES[n2][n3];
    }

    public static synchronized boolean renderActive(Object object) {
        if (BeastControlPause.renderCurrent(object)) {
            return true;
        }
        if (!BeastSkillFiveCombat.isActive()) {
            return false;
        }
        BeastSkillFiveCombat.update(System.currentTimeMillis());
        if (!BeastSkillFiveCombat.isActive()) {
            return false;
        }
        try {
            q_0 q_02 = (q_0)object;
            Image image = BeastSkillFiveCombat.sprite(phase, frame);
            int n2 = image.getWidth();
            int n3 = image.getHeight();
            int n4 = OX[phase][frame];
            int n5 = OY[phase][frame];
            int n6 = DH23Access.x(owner);
            int n7 = DH23Access.ypos(owner);
            q_02.a(image, 0, 0, n2, n3, face < 0 ? 2 : 0, n6 - (face < 0 ? n2 - n4 : n4), n7 - n5, 20);
            if (phase >= 1) {
                BeastSkillFiveEffects.render(q_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    static {
        phase = -1;
    }
}


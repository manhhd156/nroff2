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
import patch.BeastSkillOneCombat;
import patch.BeastSkillTwoCombat;
import patch.DH23Access;
import patch.EgoFlight;
import patch.GohanBeastWorldBoss;

public final class BeastSkillThreeCombat {
    private static final int BOSS_ID = -30118;
    private static final int REQUIRED_LIGHTS = 12;
    private static final int KI_COST = 150;
    private static final long REUSE_MS = 25000L;
    private static final int PHASE_TELE_OUT = 0;
    private static final int PHASE_ARC_1 = 1;
    private static final int PHASE_ARC_2 = 2;
    private static final int PHASE_ARC_3 = 3;
    private static final int PHASE_TELE_CROSS = 4;
    private static final int PHASE_KICK = 5;
    private static final int[] COUNTS = new int[]{4, 2, 4, 2, 4, 7};
    private static final int[] FPS = new int[]{15, 15, 16, 15, 15, 15};
    private static final String[] NAMES = new String[]{"", "Skill3_Variacao1_Pt1", "Skill3_Variacao1_Pt2", "Skill3_Variacao1_Pt3", "", "Skill3_Variacao2"};
    private static final int[] KICK_PIVOT_X = new int[]{26, 26, 26, 22, 21, 22, 16};
    private static final int[] KICK_PIVOT_Y = new int[]{56, 56, 56, 56, 55, 55, 56};
    private static final Image[][] IMAGES = new Image[6][];
    private static c_0 owner;
    private static c_0 victim;
    private static int phase;
    private static int frame;
    private static int previousFrame;
    private static int approachFace;
    private static int kickFace;
    private static int lightProgress;
    private static int groundY;
    private static int teleFromX;
    private static int teleFromY;
    private static int teleToX;
    private static int teleToY;
    private static int arcFromX;
    private static int arcFromY;
    private static int arcToX;
    private static int arcToY;
    private static int kickBaseX;
    private static int kickBaseY;
    private static boolean kicked;
    private static long phaseElapsed;
    private static long lastTick;
    private static long lastUsed;

    private BeastSkillThreeCombat() {
    }

    private static void clear() {
        owner = null;
        victim = null;
        phase = -1;
        frame = 0;
        previousFrame = -1;
        phaseElapsed = 0L;
        lastTick = 0L;
        kicked = false;
    }

    public static synchronized void reset() {
        BeastSkillThreeCombat.clear();
        lightProgress = 0;
        lastUsed = 0L;
    }

    public static synchronized void onLightFinished() {
        if (lightProgress < 12) {
            ++lightProgress;
        }
    }

    public static synchronized boolean activeFor(Object object) {
        return phase >= 0 && owner != null && owner == object;
    }

    private static int clampX(int n2) {
        int n3 = ba.pM > 85 ? ba.pM - 35 : 1920;
        return Math.max(35, Math.min(n3, n2));
    }

    private static void putBoss(int n2, int n3) {
        if (owner != null) {
            EgoFlight.put(owner, BeastSkillThreeCombat.clampX(n2), Math.max(25, n3));
        }
    }

    private static void enter(int n2) {
        phase = n2;
        frame = 0;
        previousFrame = -1;
        phaseElapsed = 0L;
    }

    private static boolean allowed(c_0 c_02, c_0 c_03, long l2) {
        if (c_02 == null || c_03 == null || DH23Access.z(c_02) != -30118 || !DH23Access.alive(c_02) || !DH23Access.alive(c_03) || lightProgress < 12 || l2 < lastUsed + 25000L || BeastKiEnergy.currentKi() < 150) {
            return false;
        }
        if (BeastSkillOneCombat.activeFor(c_02) || BeastSkillTwoCombat.activeFor(c_02) || BeastGroundMedium.activeFor(c_02) || BeastGroundHeavy.activeFor(c_02) || BeastKiCharge.activeFor(c_02) || BeastHitKillCharge.activeFor(c_02) || BeastReaction.activeFor(c_02) || BeastHeavyMotion.active() || BeastFlight.modeForTest() != 0 || BeastLight.activeMoveForTest() >= 0) {
            return false;
        }
        return Math.abs(DH23Access.ypos(c_02) - DH23Access.ypos(c_03)) <= 70;
    }

    public static synchronized boolean tryStart(c_0 c_02, c_0 c_03, long l2) {
        if (BeastSkillThreeCombat.activeFor(c_02)) {
            return true;
        }
        if (phase >= 0) {
            BeastSkillThreeCombat.clear();
        }
        if (!BeastSkillThreeCombat.allowed(c_02, c_03, l2) || !BeastKiEnergy.spend(150)) {
            return false;
        }
        owner = c_02;
        victim = c_03;
        lightProgress = 0;
        lastUsed = l2;
        lastTick = l2;
        groundY = DH23Access.ypos(c_03);
        teleFromX = DH23Access.x(c_02);
        teleFromY = DH23Access.ypos(c_02);
        approachFace = DH23Access.x(c_03) < teleFromX ? -1 : 1;
        int n2 = DH23Access.x(c_03) - approachFace * 150;
        if (n2 != BeastSkillThreeCombat.clampX(n2)) {
            approachFace = -approachFace;
            n2 = DH23Access.x(c_03) - approachFace * 150;
        }
        teleToX = BeastSkillThreeCombat.clampX(n2);
        teleToY = groundY;
        arcFromX = teleToX;
        arcFromY = teleToY;
        arcToX = BeastSkillThreeCombat.clampX(DH23Access.x(c_03) - approachFace * 28);
        arcToY = groundY;
        BeastSkillThreeCombat.enter(0);
        BeastChase.reset();
        return true;
    }

    private static void arcPosition() {
        int n2 = (phase == 1 ? 0 : (phase == 2 ? 2 : 6)) + frame;
        double d2 = ((double)n2 + 1.0) / 8.0;
        double d3 = d2 * d2 * (3.0 - 2.0 * d2);
        int n3 = arcFromX + (int)Math.round((double)(arcToX - arcFromX) * d3);
        int n4 = arcFromY + (int)Math.round((double)(arcToY - arcFromY) * d3 - Math.sin(Math.PI * d2) * 54.0);
        BeastSkillThreeCombat.putBoss(n3, n4);
    }

    private static void advance() {
        if (phase == 0) {
            BeastSkillThreeCombat.enter(1);
            return;
        }
        if (phase == 1) {
            BeastSkillThreeCombat.enter(2);
            return;
        }
        if (phase == 2) {
            BeastSkillThreeCombat.enter(3);
            return;
        }
        if (phase == 3) {
            if (!DH23Access.alive(victim) || Math.abs(DH23Access.x(victim) - DH23Access.x(owner)) > 44 || Math.abs(DH23Access.ypos(victim) - DH23Access.ypos(owner)) > 45) {
                BeastSkillThreeCombat.clear();
                return;
            }
            kickFace = -approachFace;
            teleFromX = DH23Access.x(owner);
            teleFromY = DH23Access.ypos(owner);
            teleToX = BeastSkillThreeCombat.clampX(DH23Access.x(victim) - kickFace * 22);
            teleToY = DH23Access.ypos(victim);
            kickBaseX = teleToX;
            kickBaseY = teleToY;
            BeastSkillThreeCombat.enter(4);
            return;
        }
        if (phase == 4) {
            BeastSkillThreeCombat.enter(5);
            return;
        }
        BeastSkillThreeCombat.clear();
    }

    private static void applyPosition() {
        if (phase == 0 || phase == 4) {
            if (frame < 2) {
                BeastSkillThreeCombat.putBoss(teleFromX, teleFromY);
            } else {
                BeastSkillThreeCombat.putBoss(teleToX, teleToY);
            }
        } else if (phase >= 1 && phase <= 3) {
            BeastSkillThreeCombat.arcPosition();
        } else if (phase == 5) {
            BeastSkillThreeCombat.putBoss(kickBaseX, kickBaseY);
        }
    }

    private static void event() {
        BeastSkillThreeCombat.applyPosition();
        if (phase != 5 || frame != 3 || kicked || victim == null || !DH23Access.alive(victim)) {
            return;
        }
        kicked = true;
        int n2 = DH23Access.x(victim);
        int n3 = DH23Access.ypos(victim);
        int n4 = DH23Access.x(owner) + kickFace * 21;
        if (Math.abs(n4 - n2) <= 18 && Math.abs(DH23Access.ypos(owner) - n3) <= 35) {
            DH23Access.damage(victim, GohanBeastWorldBoss.rollBaseDamage());
            BeastKnockback.startAt(victim, kickFace, System.currentTimeMillis());
        }
    }

    public static synchronized boolean renderActive(Object object) {
        if (BeastControlPause.renderCurrent(object)) {
            return true;
        }
        if (phase < 0 || owner == null) {
            return false;
        }
        if (!DH23Access.alive(owner) || victim == null || !DH23Access.alive(victim)) {
            BeastSkillThreeCombat.clear();
            return false;
        }
        long l2 = System.currentTimeMillis();
        long l3 = Math.max(0L, Math.min(100L, l2 - lastTick));
        lastTick = l2;
        phaseElapsed += l3;
        int n2 = 12;
        while (phase >= 0 && n2-- > 0) {
            int n3;
            int n4 = (int)(phaseElapsed * (long)FPS[phase] / 1000L);
            if (n4 < COUNTS[phase]) {
                frame = n4;
                if (previousFrame < frame) {
                    n3 = previousFrame + 1;
                    while (n3 <= frame) {
                        frame = n3++;
                        BeastSkillThreeCombat.event();
                    }
                    frame = n4;
                    previousFrame = n4;
                    break;
                }
                BeastSkillThreeCombat.applyPosition();
                break;
            }
            n3 = (COUNTS[phase] * 1000 + FPS[phase] - 1) / FPS[phase];
            int n5 = previousFrame + 1;
            while (n5 < COUNTS[phase]) {
                frame = n5++;
                BeastSkillThreeCombat.event();
            }
            phaseElapsed = Math.max(0L, phaseElapsed - (long)n3);
            BeastSkillThreeCombat.advance();
        }
        if (phase < 0) {
            return false;
        }
        try {
            BeastSkillThreeCombat.draw((q_0)object);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    private static Image image(int n2, int n3) throws Exception {
        if (IMAGES[n2] == null) {
            BeastSkillThreeCombat.IMAGES[n2] = new Image[COUNTS[n2]];
        }
        if (IMAGES[n2][n3] == null) {
            int n4 = n2 == 5 ? n3 + 6 : n3;
            String string = n4 < 10 ? "00" + n4 : "0" + n4;
            String string2 = n2 == 0 || n2 == 4 ? "/x1/beast_intro/teleport/Teletransporte_Chao/frame_" + string + ".png" : "/x1/beast_intro/skill3/" + NAMES[n2] + "/frame_" + string + ".png";
            BeastSkillThreeCombat.IMAGES[n2][n3] = Image.createImage((String)string2);
        }
        return IMAGES[n2][n3];
    }

    private static void draw(q_0 q_02) throws Exception {
        int n2;
        int n3;
        Image image = BeastSkillThreeCombat.image(phase, frame);
        int n4 = image.getWidth();
        int n5 = image.getHeight();
        int n6 = phase == 5 ? KICK_PIVOT_X[frame] : (n3 = phase >= 1 && phase <= 3 ? 33 : n4 / 2);
        int n7 = phase == 5 ? KICK_PIVOT_Y[frame] : (phase >= 1 && phase <= 3 ? 60 : n5);
        int n8 = n2 = phase == 4 || phase == 5 ? kickFace : approachFace;
        boolean bl2 = phase == 5 ? n2 < 0 : n2 >= 0;
        int n9 = DH23Access.x(owner) - (bl2 ? n4 - n3 : n3);
        int n10 = DH23Access.ypos(owner) - n7;
        q_02.a(image, 0, 0, n4, n5, bl2 ? 2 : 0, n9, n10, 20);
    }

    public static synchronized int currentPhaseForTest() {
        return phase;
    }

    public static synchronized int currentFrameForTest() {
        return frame;
    }

    public static synchronized int pendingLightForTest() {
        return lightProgress;
    }

    public static synchronized int knockDirectionForTest() {
        return kickFace;
    }

    public static synchronized int[] arcForTest(int n2, int n3, int n4, int n5) {
        double d2 = ((double)Math.max(0, Math.min(n5, 7)) + 1.0) / 8.0;
        double d3 = d2 * d2 * (3.0 - 2.0 * d2);
        return new int[]{n2 + (int)Math.round((double)(n3 - n2) * d3), n4 - (int)Math.round(Math.sin(Math.PI * d2) * 54.0)};
    }

    static {
        phase = -1;
        previousFrame = -1;
        approachFace = 1;
        kickFace = 1;
    }
}


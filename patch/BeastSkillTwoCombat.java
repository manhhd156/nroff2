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
import patch.BeastSkillOneCombat;
import patch.BeastSkillTwoNearFix;
import patch.BeastSkillTwoR239Fix;
import patch.DH23Access;
import patch.EgoFlight;
import patch.GohanBeastWorldBoss;

public final class BeastSkillTwoCombat {
    private static final int BOSS_ID = -30118;
    private static final int READY_LIGHTS = 10;
    private static final int FAR_TEST_LIGHTS = 1;
    private static final int KI_COST = 150;
    private static final long REUSE_MS = 20000L;
    private static final int FAR_THROW_DISTANCE = 100;
    private static final long FAR_THROW_FLIGHT_MS = 140L;
    private static final String ROOT = "/x1/beast_intro/skill2/";
    private static final String[] PARTS = new String[]{"Skill2_Variacao1_Pt1", "Skill2_Variacao1_Pt2", "Skill2_Variacao1_Pt3", "Skill2_Variacao1_Pt4", "Skill2_Variacao1_Pt5", "Skill2_Variacao1_Pt6", "Skill2_Variacao2", "Skill2_Variacao1_Errou"};
    private static final int[] COUNTS = new int[]{1, 4, 5, 4, 5, 11, 21, 1};
    private static final int[] DURATION_MS = new int[]{250, 350, 450, 1350, 350, 800, 1700, 230};
    private static final int[][] PIVOT_X = new int[][]{{19}, {21, 22, 23, 24}, {26, 18, 18, 8, 23}, {31, 32, 27, 29}, {24, 18, 18, 16, 18}, {16, 13, 7, 14, 13, 23, 18, 14, 14, 13, 22}, {20, 12, 8, 20, 20, 16, 17, 17, 28, 23, 15, 16, 12, 8, 19, 19, 21, 30, 30, 29, 20}, {19}};
    private static final int[][] PIVOT_Y = new int[][]{{64}, {66, 65, 68, 68}, {69, 62, 62, 63, 60}, {84, 83, 84, 77}, {57, 51, 56, 57, 58}, {53, 55, 59, 57, 54, 53, 54, 53, 53, 54, 56}, {60, 57, 62, 64, 64, 59, 56, 56, 53, 61, 62, 53, 57, 62, 53, 53, 56, 50, 47, 47, 57}, {64}};
    private static final Image[][] IMAGES = new Image[][]{new Image[1], new Image[4], new Image[5], new Image[4], new Image[5], new Image[11], new Image[21], new Image[1]};
    private static final String[] EFFECT_NAMES = new String[]{"Gohan_Beast_2", "Gohan_Beast_3"};
    private static final int[] EFFECT_FPS = new int[]{15, 12};
    private static final int[][] EFFECT_PIVOT_X = new int[][]{{7, 13, 17, 18}, {0, 0}};
    private static final int[][] EFFECT_PIVOT_Y = new int[][]{{16, 27, 36, 39}, {11, 8}};
    private static final Image[][] EFFECT_IMAGES = new Image[][]{new Image[4], new Image[2]};
    private static final int[] FAR_HIT_GAP = new int[]{22, 20, 14, 20};
    private static final int[] FAR_HIT_LIFT = new int[]{10, 14, 18, 20};
    private static c_0 owner;
    private static c_0 victim;
    private static int variation;
    private static int phase;
    private static int frame;
    private static int previousStep;
    private static int face;
    private static int throwDirection;
    private static int groundY;
    private static int lightProgress;
    private static boolean farSelectedAtStart;
    private static long effectStarted;
    private static int effectX;
    private static int effectY;
    private static int effectFace;
    private static long elapsed;
    private static long phaseAt;
    private static long lastTick;
    private static long lastUsed;
    private static boolean connected;
    private static boolean movedY;
    private static boolean farGrabReady;
    private static int throwStartX;
    private static int throwStartY;
    private static int throwEndX;
    private static int throwEndY;
    private static int slamX;
    private static Field stunUntil;
    private static Field nativeRenderX;

    private BeastSkillTwoCombat() {
    }

    private static void clearActive() {
        if (movedY && owner != null) {
            EgoFlight.put(owner, DH23Access.x(owner), groundY);
        }
        owner = null;
        victim = null;
        phase = -1;
        variation = 0;
        throwDirection = 1;
        frame = 0;
        previousStep = -1;
        elapsed = 0L;
        phaseAt = 0L;
        lastTick = 0L;
        connected = false;
        movedY = false;
        farGrabReady = false;
        farSelectedAtStart = false;
        effectStarted = 0L;
        slamX = 0;
        throwEndY = 0;
        throwEndX = 0;
        throwStartY = 0;
        throwStartX = 0;
        BeastSkillTwoNearFix.reset();
        BeastSkillTwoR239Fix.reset();
    }

    public static synchronized void reset() {
        BeastSkillTwoCombat.clearActive();
        lightProgress = 0;
        lastUsed = 0L;
    }

    public static synchronized void onLightFinished() {
        if (lightProgress < 10) {
            ++lightProgress;
        }
    }

    public static synchronized boolean activeFor(Object object) {
        return object != null && owner == object && phase >= 0;
    }

    private static boolean canStart(c_0 c_02, c_0 c_03, long l2) {
        int n2;
        if (c_02 == null || DH23Access.z(c_02) != -30118 || c_03 == null || !DH23Access.alive(c_02) || !DH23Access.alive(c_03)) {
            return false;
        }
        int n3 = n2 = Math.abs(DH23Access.x(c_03) - DH23Access.x(c_02)) > 140 ? 10 : 10;
        if (lightProgress < n2 || l2 < lastUsed + 20000L || BeastKiEnergy.currentKi() < 150) {
            return false;
        }
        if (BeastSkillOneCombat.activeFor(c_02) || BeastGroundMedium.activeFor(c_02) || BeastGroundHeavy.activeFor(c_02) || BeastKiCharge.activeFor(c_02) || BeastHitKillCharge.activeFor(c_02) || BeastReaction.activeFor(c_02) || BeastHeavyMotion.active() || BeastFlight.modeForTest() != 0 || BeastLight.activeMoveForTest() >= 0) {
            return false;
        }
        return BeastSkillTwoR239Fix.allowStart(Math.abs(DH23Access.x(c_03) - DH23Access.x(c_02)) <= 190 && Math.abs(DH23Access.ypos(c_03) - DH23Access.ypos(c_02)) <= 75, c_02, c_03);
    }

    private static boolean start(c_0 c_02, c_0 c_03, long l2) {
        if (!BeastSkillTwoCombat.canStart(c_02, c_03, l2) || !BeastKiEnergy.spend(150)) {
            return false;
        }
        owner = c_02;
        victim = c_03;
        throwDirection = face = DH23Access.x(c_03) < DH23Access.x(c_02) ? -1 : 1;
        farSelectedAtStart = Math.abs(DH23Access.x(c_03) - DH23Access.x(c_02)) > 140;
        groundY = DH23Access.ypos(c_02);
        variation = 0;
        phase = 0;
        frame = 0;
        previousStep = -1;
        elapsed = 0L;
        phaseAt = 0L;
        lastTick = l2;
        connected = false;
        movedY = false;
        farGrabReady = false;
        effectStarted = 0L;
        slamX = 0;
        throwEndY = 0;
        throwEndX = 0;
        throwStartY = 0;
        throwStartX = 0;
        lastUsed = l2;
        lightProgress = 0;
        BeastChase.reset();
        return true;
    }

    public static synchronized boolean tryStart(c_0 c_02, c_0 c_03, long l2) {
        if (BeastSkillTwoCombat.activeFor(c_02)) {
            return true;
        }
        if (phase >= 0) {
            BeastSkillTwoCombat.clearActive();
        }
        return BeastSkillTwoCombat.start(c_02, c_03, l2);
    }

    private static void setBossX(int n2) {
        if (owner == null) {
            return;
        }
        int n3 = n2;
        if (ba.pM > 85) {
            n3 = Math.max(35, Math.min(ba.pM - 35, n3));
        }
        EgoFlight.put(owner, n3, DH23Access.ypos(owner));
        try {
            if (nativeRenderX == null) {
                for (Field field : c_0.class.getDeclaredFields()) {
                    if (!field.getName().equals("g") || field.getType() != Integer.TYPE) continue;
                    field.setAccessible(true);
                    nativeRenderX = field;
                    break;
                }
            }
            if (nativeRenderX != null) {
                nativeRenderX.setInt(owner, n3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void follow(int n2) {
        if (victim != null && owner != null) {
            BeastSkillTwoCombat.setBossX(DH23Access.x(victim) - face * n2);
        }
    }

    private static void approachTarget(int n2, int n3) {
        if (owner == null || victim == null) {
            return;
        }
        int n4 = DH23Access.x(victim) - face * n2;
        int n5 = n4 - DH23Access.x(owner);
        BeastSkillTwoCombat.setBossX(DH23Access.x(owner) + Math.max(-n3, Math.min(n3, n5)));
    }

    private static void liftBoss(int n2) {
        if (owner == null) {
            return;
        }
        EgoFlight.put(owner, DH23Access.x(owner), Math.max(25, groundY - n2));
        movedY = true;
    }

    private static void holdStun(long l2) {
        if (!connected || victim == null || !DH23Access.alive(victim)) {
            return;
        }
        try {
            victim.blackRoseSpecialStunPulse();
            if (stunUntil == null) {
                stunUntil = c_0.class.getDeclaredField("blackRoseStunUntil");
                stunUntil.setAccessible(true);
            }
            stunUntil.setLong(victim, Math.max(stunUntil.getLong(victim), l2 + 250L));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void placeVictim(int n2, int n3) {
        if (!connected || victim == null || !DH23Access.alive(victim)) {
            return;
        }
        int n4 = ba.pM > 85 ? ba.pM - 35 : 1920;
        EgoFlight.put(victim, Math.max(35, Math.min(n4, n2)), Math.max(25, n3));
    }

    private static void pinFarStrike(int n2) {
        if (n2 < 6 || n2 > 9 || owner == null) {
            return;
        }
        int n3 = n2 - 6;
        BeastSkillTwoCombat.placeVictim(DH23Access.x(owner) + face * FAR_HIT_GAP[n3], groundY - FAR_HIT_LIFT[n3]);
    }

    private static boolean grab(int n2, int n3, int n4, int n5, long l2) {
        if (owner == null || victim == null || !DH23Access.alive(victim)) {
            return false;
        }
        int n6 = DH23Access.x(victim) - DH23Access.x(owner);
        if (Math.abs(n6) > n4 || Math.abs(DH23Access.ypos(victim) - DH23Access.ypos(owner)) > n5 || n6 * face < -15) {
            return false;
        }
        connected = true;
        BeastSkillTwoCombat.placeVictim(DH23Access.x(owner) + face * n2, groundY - n3);
        BeastSkillTwoCombat.holdStun(l2);
        return true;
    }

    private static void hit(long l2) {
        if (!connected || victim == null || !DH23Access.alive(victim)) {
            return;
        }
        DH23Access.damage(victim, GohanBeastWorldBoss.rollBaseDamage());
        BeastKiEnergy.gain(25);
        BeastSkillTwoCombat.holdStun(l2);
    }

    private static void event(int n2, int n3, int n4, long l2) {
        if (BeastSkillTwoR239Fix.interceptEvent(n2, n3, l2, owner, victim, variation, face, groundY, connected)) {
            return;
        }
        if (owner == null || victim == null || !DH23Access.alive(victim)) {
            return;
        }
        switch (n2) {
            case 2: {
                if (n3 == 0) {
                    if (BeastSkillTwoCombat.grab(24, 27, 28, 35, l2)) {
                    }
                }
                if (n3 != 4) break;
                break;
            }
            case 3: {
                break;
            }
            case 4: {
                if (n3 != 1 || !connected) break;
                throwStartX = DH23Access.x(victim);
                throwStartY = DH23Access.ypos(victim);
                throwEndX = throwStartX + face * 95;
                throwEndY = Math.max(25, groundY - 65);
                break;
            }
            case 5: {
                if (n3 == 2 && connected) {
                    BeastSkillTwoCombat.setBossX(DH23Access.x(victim) - face * 14);
                    BeastSkillTwoCombat.liftBoss(115);
                }
                if (n3 == 6 && connected) {
                    slamX = DH23Access.x(victim);
                    BeastSkillTwoCombat.hit(l2);
                }
                if (n3 != 8) break;
                EgoFlight.put(owner, DH23Access.x(owner), groundY);
                movedY = false;
                break;
            }
            case 6: {
                if (n3 == 2) {
                    boolean bl2 = farGrabReady = Math.abs(DH23Access.x(victim) - DH23Access.x(owner)) <= 190 && Math.abs(DH23Access.ypos(victim) - groundY) <= 65;
                    if (farGrabReady) {
                        BeastSkillTwoCombat.setBossX(DH23Access.x(victim) + face * 50);
                        face = -face;
                    }
                }
                if (n3 == 4 && farGrabReady) {
                    BeastSkillTwoCombat.approachTarget(34, 16);
                }
                if (n3 == 5 && farGrabReady) {
                    BeastSkillTwoCombat.approachTarget(20, 16);
                }
                if (n3 == 6 && farGrabReady && BeastSkillTwoCombat.grab(22, 10, 24, 35, l2)) {
                }
                if ((n3 == 7 || n3 == 8 || n3 == 9) && connected) {
                    BeastSkillTwoCombat.pinFarStrike(n3);
                }
                if (n3 == 9 && connected) {
                    BeastSkillTwoCombat.startEffects(l2);
                }
                if (n3 == 10 && connected) {
                    throwStartX = DH23Access.x(victim);
                    throwStartY = DH23Access.ypos(victim);
                    int n5 = ba.pM > 85 ? ba.pM - 35 : 1920;
                    throwEndX = Math.max(35, Math.min(n5, throwStartX + throwDirection * 100));
                    throwEndY = Math.max(25, groundY - 20);
                }
                if (n3 == 13 && connected) {
                    face = throwDirection;
                    BeastSkillTwoCombat.setBossX(throwEndX - throwDirection * 22);
                }
                if (n3 != 17 || !connected || Math.abs((slamX = DH23Access.x(victim)) - DH23Access.x(owner)) > 30 || Math.abs(DH23Access.ypos(victim) - DH23Access.ypos(owner)) > 35) break;
                BeastSkillTwoCombat.hit(l2);
                break;
            }
        }
        BeastSkillTwoNearFix.onEvent(n2, n3, l2, owner, connected, face);
    }

    private static void anchorVictim(long l2) {
        if (!connected || victim == null || !DH23Access.alive(victim)) {
            return;
        }
        int n2 = DH23Access.x(owner);
        int n3 = groundY;
        if (phase == 2) {
            int[] nArray = new int[]{24, 21, 18, 16, 23};
            int[] nArray2 = new int[]{27, 31, 33, 37, 40};
            BeastSkillTwoCombat.placeVictim(n2 + face * nArray[frame], n3 - nArray2[frame]);
        } else if (phase == 3) {
            int[] nArray = new int[]{23, 7, -19, 14};
            int[] nArray3 = new int[]{40, 68, 46, 20};
            BeastSkillTwoCombat.placeVictim(n2 + face * nArray[frame], n3 - nArray3[frame]);
        } else if (phase == 4) {
            if (frame == 0 || throwEndX == 0) {
                BeastSkillTwoCombat.placeVictim(n2 + face * 20, n3 - 38);
            } else {
                long l3 = Math.max(0L, Math.min(280L, l2 - 70L));
                BeastSkillTwoCombat.placeVictim(throwStartX + (int)((long)(throwEndX - throwStartX) * l3 / 280L), throwStartY + (int)((long)(throwEndY - throwStartY) * l3 / 280L));
            }
        } else if (phase == 5) {
            int n4;
            int n5 = n4 = throwEndX != 0 ? throwEndX : DH23Access.x(victim);
            if (frame < 6) {
                BeastSkillTwoCombat.placeVictim(n4, Math.max(25, n3 - 65));
            } else if (frame == 6) {
                BeastSkillTwoCombat.placeVictim(slamX, n3 - 65);
            } else if (frame == 7) {
                BeastSkillTwoCombat.placeVictim(slamX, n3 - 30);
            } else {
                BeastSkillTwoCombat.placeVictim(slamX, n3);
            }
        } else if (phase == 6) {
            if (frame >= 6 && frame <= 9) {
                BeastSkillTwoCombat.pinFarStrike(frame);
            } else if (frame >= 10 && frame <= 12) {
                long l4 = Math.max(0L, Math.min(140L, l2 - 810L));
                BeastSkillTwoCombat.placeVictim(throwStartX + (int)((long)(throwEndX - throwStartX) * l4 / 140L), throwStartY + (int)((long)(throwEndY - throwStartY) * l4 / 140L));
            } else if (frame >= 13 && frame <= 17) {
                if (frame == 17) {
                    BeastSkillTwoCombat.placeVictim(slamX, throwEndY);
                } else {
                    BeastSkillTwoCombat.placeVictim(throwEndX, throwEndY);
                }
            } else if (frame == 18) {
                BeastSkillTwoCombat.placeVictim(slamX, n3 - 10);
            } else if (frame >= 19) {
                BeastSkillTwoCombat.placeVictim(slamX, n3);
            }
        }
        BeastSkillTwoNearFix.anchor(l2, owner, victim, phase, frame, face, groundY, connected);
        BeastSkillTwoR239Fix.anchor(l2, owner, victim, variation, phase, frame, face, groundY, connected);
    }

    private static int stepAt(int n2, long l2) {
        if (n2 == 3) {
            return (int)(l2 * 15L / 1000L);
        }
        int n3 = COUNTS[n2];
        return (int)Math.min((long)(n3 - 1), l2 * (long)n3 / (long)DURATION_MS[n2]);
    }

    private static void progressEvents(long l2, long l3) {
        int n2 = BeastSkillTwoCombat.stepAt(phase, l2);
        for (int i = previousStep + 1; i <= n2; ++i) {
            int n3 = i % COUNTS[phase];
            BeastSkillTwoCombat.event(phase, n3, i / COUNTS[phase], l3);
        }
        previousStep = n2;
        frame = n2 % COUNTS[phase];
    }

    private static void advancePhase() {
        if (phase == 2 && variation == 1 && !connected) {
            phase = 7;
            previousStep = -1;
            frame = 0;
            return;
        }
        if (phase == 0) {
            phase = 1;
        } else if (phase == 1) {
            if (victim == null || !DH23Access.alive(victim)) {
                phase = 7;
            } else {
                variation = farSelectedAtStart ? 2 : 1;
                phase = variation == 2 ? 6 : 2;
            }
        } else {
            phase = phase >= 2 && phase <= 4 ? ++phase : -1;
        }
        previousStep = -1;
        frame = 0;
    }

    public static synchronized boolean renderActive(Object object) {
        if (BeastControlPause.renderCurrent(object)) {
            return true;
        }
        if (owner == null || phase < 0 || !DH23Access.alive(owner)) {
            BeastSkillTwoCombat.clearActive();
            return false;
        }
        long l2 = System.currentTimeMillis();
        long l3 = Math.max(0L, Math.min(100L, l2 - lastTick));
        lastTick = l2;
        elapsed += l3;
        for (int i = 0; i < 8 && phase >= 0; ++i) {
            long l4 = Math.max(0L, elapsed - phaseAt);
            if (l4 >= (long)DURATION_MS[phase]) {
                BeastSkillTwoCombat.progressEvents(DURATION_MS[phase] - 1, l2);
                phaseAt += (long)DURATION_MS[phase];
            } else {
                BeastSkillTwoCombat.progressEvents(l4, l2);
                if (connected) {
                    BeastSkillTwoCombat.anchorVictim(l4);
                    BeastSkillTwoCombat.holdStun(l2);
                }
                try {
                    Image image = BeastSkillTwoCombat.image(phase, frame);
                    int n2 = image.getWidth();
                    int n3 = image.getHeight();
                    int n4 = PIVOT_X[phase][frame];
                    int n5 = PIVOT_Y[phase][frame];
                    int n6 = DH23Access.x(owner) - (BeastSkillTwoR239Fix.visualFace(face, variation, phase) < 0 ? n2 - n4 : n4);
                    int n7 = DH23Access.ypos(owner) - n5;
                    ((q_0)object).a(image, 0, 0, n2, n3, BeastSkillTwoR239Fix.visualFace(face, variation, phase) < 0 ? 2 : 0, n6, n7, 20);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                BeastSkillTwoCombat.renderEffects(object, l2);
                BeastSkillTwoNearFix.render(object);
                return true;
            }
            BeastSkillTwoCombat.advancePhase();
        }
        BeastSkillTwoCombat.clearActive();
        return false;
    }

    private static Image image(int n2, int n3) throws Exception {
        if (IMAGES[n2][n3] == null) {
            String string = n3 < 10 ? "00" + n3 : "0" + n3;
            BeastSkillTwoCombat.IMAGES[n2][n3] = Image.createImage((String)(ROOT + PARTS[n2] + "/frame_" + string + ".png"));
        }
        return IMAGES[n2][n3];
    }

    private static void startEffects(long l2) {
        effectStarted = l2;
        effectFace = face;
        effectX = DH23Access.x(owner) + (face < 0 ? 22 : -22);
        effectY = DH23Access.ypos(owner) - 26;
    }

    private static Image effectImage(int n2, int n3) throws Exception {
        Image image = EFFECT_IMAGES[n2][n3];
        if (image == null) {
            String string = n3 < 10 ? "00" + n3 : "0" + n3;
            BeastSkillTwoCombat.EFFECT_IMAGES[n2][n3] = image = Image.createImage((String)("/x1/beast_intro/skill2/effects/" + EFFECT_NAMES[n2] + "/frame_" + string + ".png"));
        }
        return image;
    }

    private static void renderEffects(Object object, long l2) {
        if (effectStarted == 0L || l2 < effectStarted) {
            return;
        }
        long l3 = l2 - effectStarted;
        for (int i = 0; i < EFFECT_IMAGES.length; ++i) {
            int n2 = (int)(l3 * (long)EFFECT_FPS[i] / 1000L);
            if (n2 >= EFFECT_IMAGES[i].length) continue;
            try {
                Image image = BeastSkillTwoCombat.effectImage(i, n2);
                int n3 = image.getWidth();
                int n4 = image.getHeight();
                int n5 = EFFECT_PIVOT_X[i][n2];
                int n6 = effectX - (effectFace < 0 ? n3 - n5 : n5);
                int n7 = effectY - EFFECT_PIVOT_Y[i][n2];
                ((q_0)object).a(image, 0, 0, n3, n4, effectFace < 0 ? 2 : 0, n6, n7, 20);
                continue;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    public static synchronized int pendingLightForTest() {
        return lightProgress;
    }

    public static synchronized int activePhaseForTest() {
        return phase;
    }

    public static synchronized int variationForTest() {
        return variation;
    }

    static {
        phase = -1;
        previousStep = -1;
        face = 1;
        throwDirection = 1;
    }
}


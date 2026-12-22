/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.ai_0;
import a.c_0;
import a.q_0;
import java.lang.reflect.Field;
import javax.microedition.lcdui.Image;
import patch.BeastControlPause;
import patch.BeastFlight;
import patch.BeastGroundHeavy;
import patch.BeastGroundMedium;
import patch.BeastHeavyMotion;
import patch.BeastKiCharge;
import patch.BeastKiEnergy;
import patch.BeastLight;
import patch.BeastReaction;
import patch.BeastSkillFiveCombat;
import patch.BeastSkillFourCombat;
import patch.BeastSkillOneCombat;
import patch.BeastSkillSevenCombat;
import patch.BeastSkillSixCombat;
import patch.BeastSkillThreeCombat;
import patch.BeastSkillTwoCombat;
import patch.DH23Access;
import patch.GohanBeastWorldBoss;

public final class BeastSkillEightCombat {
    private static final int OFF = -1;
    private static final int PT1 = 0;
    private static final int PT2 = 1;
    private static final int PT3 = 2;
    private static final int PT4 = 3;
    private static final int FINAL = 4;
    private static final int[] COUNTS = new int[]{35, 3, 3, 3, 3};
    private static final int[] FPS = new int[]{13, 15, 15, 15, 13};
    private static final int[] LOOPS = new int[]{1, 4, 1, 7, 1};
    private static final String[] NAMES = new String[]{"Skill8_Pt1", "Skill8_Pt2", "Skill8_Pt3", "Skill8_Pt4", "Skill8_Final"};
    private static final int[][] OX = new int[5][];
    private static final int[][] OY = new int[5][];
    private static final int[][] WIDTH = new int[5][];
    private static final Image[][] CACHE = new Image[5][];
    private static final String[] FX_NAMES = new String[]{"322_Animation4", "322_Animation11", "322_Animation3", "346_Baixo", "346_Cima", "347_Default", "329_Queda"};
    private static final int[] FX_COUNTS = new int[]{11, 10, 20, 9, 8, 9, 6};
    private static final Image[][] FX = new Image[7][];
    private static c_0 owner;
    private static c_0 victim;
    private static int phase;
    private static int frame;
    private static int lights;
    private static int face;
    private static int launchX;
    private static int launchY;
    private static int hitX;
    private static int hitY;
    private static int spinX;
    private static int spinY;
    private static int groundY;
    private static int prevHitX;
    private static int prevHitY;
    private static final int[] DUST_DIST;
    private static final int[] GROUND_DUST;
    private static final int[] DUST_PERIOD;
    private static final Image[] BG_CACHE;
    private static int bgFrame;
    private static long phaseAt;
    private static long lastUsed;
    private static long lastHit;
    private static long prevHitAt;
    private static long spinAt;
    private static long beamAt;
    private static boolean tagged;
    private static boolean thrown;
    private static Field stunField;
    private static Image cineCached;
    private static int cinePhase;
    private static int cineFrame;

    private BeastSkillEightCombat() {
    }

    private static long duration(int n2) {
        return n2 == 4 ? 700L : (long)COUNTS[n2] * (long)LOOPS[n2] * 1000L / (long)FPS[n2];
    }

    public static synchronized void reset() {
        BeastSkillEightCombat.clear();
        lights = 0;
        lastUsed = -1L;
    }

    private static void clear() {
        phase = -1;
        owner = null;
        victim = null;
        tagged = false;
        thrown = false;
        lastHit = -1L;
        prevHitAt = -1L;
        beamAt = -1L;
        spinAt = -1L;
        bgFrame = -1;
        BeastSkillEightCombat.BG_CACHE[0] = null;
        BeastSkillEightCombat.BG_CACHE[1] = null;
        cineCached = null;
        cinePhase = -1;
        cineFrame = -1;
    }

    public static synchronized boolean isActive() {
        return phase != -1;
    }

    public static synchronized boolean activeFor(Object object) {
        return phase != -1 && owner == object;
    }

    public static synchronized int lightProgressForTest() {
        return lights;
    }

    public static synchronized int phaseForTest() {
        return phase;
    }

    public static synchronized void onLightFinished() {
        if (lights < 10000) {
            ++lights;
        }
    }

    private static boolean valid() {
        return owner != null && victim != null && DH23Access.alive(owner) && DH23Access.alive(victim);
    }

    private static int clampX(int n2) {
        return Math.max(25, Math.min(1900, n2));
    }

    private static void put(c_0 c_02, int n2, int n3) {
        DH23Access.setX(c_02, n2);
        DH23Access.setY(c_02, n3);
    }

    private static int floorAt(int n2) {
        int n3 = BeastFlight.groundBelowForLanding(BeastSkillEightCombat.clampX(n2), Math.max(68, groundY - 48));
        return n3 >= 0 ? n3 : groundY;
    }

    private static void locateGround() {
        int n2 = BeastFlight.groundBelowForLanding(launchX, Math.max(68, launchY - 72));
        groundY = n2 >= 0 ? n2 : launchY;
        for (int i = 0; i < DUST_DIST.length; ++i) {
            BeastSkillEightCombat.GROUND_DUST[i] = BeastSkillEightCombat.floorAt(launchX + face * DUST_DIST[i]);
        }
    }

    public static synchronized boolean tryStart(c_0 c_02, c_0 c_03, long l2) {
        if (phase != -1 || c_02 == null || c_03 == null || lights < 45 || !DH23Access.alive(c_02) || !DH23Access.alive(c_03)) {
            return false;
        }
        if (DH23Access.z(c_02) != -30118) {
            return false;
        }
        if (lastUsed > 0L && l2 - lastUsed < 120000L) {
            return false;
        }
        if (BeastSkillOneCombat.activeFor(c_02) || BeastSkillTwoCombat.activeFor(c_02) || BeastSkillThreeCombat.activeFor(c_02) || BeastSkillFourCombat.activeFor(c_02) || BeastSkillFiveCombat.activeFor(c_02) || BeastSkillSixCombat.activeFor(c_02) || BeastSkillSevenCombat.activeFor(c_02) || BeastGroundMedium.activeFor(c_02) || BeastGroundHeavy.activeFor(c_02) || BeastKiCharge.activeFor(c_02) || BeastReaction.activeFor(c_02) || BeastFlight.modeForTest() != 0 || BeastHeavyMotion.active() || BeastLight.activeMoveForTest() >= 0) {
            return false;
        }
        if (!BeastKiEnergy.spend(250)) {
            return false;
        }
        owner = c_02;
        victim = c_03;
        lights = 0;
        lastUsed = l2;
        tagged = false;
        thrown = false;
        lastHit = -1L;
        prevHitAt = -1L;
        beamAt = -1L;
        spinAt = -1L;
        face = DH23Access.x(c_03) >= DH23Access.x(c_02) ? 1 : -1;
        launchX = BeastSkillEightCombat.clampX(DH23Access.x(c_03) - face * 180);
        launchY = DH23Access.ypos(c_02);
        BeastSkillEightCombat.put(c_02, launchX, launchY);
        BeastSkillEightCombat.locateGround();
        phase = 0;
        frame = 0;
        phaseAt = l2;
        return true;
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

    private static boolean overlaps() {
        if (!BeastSkillEightCombat.valid()) {
            return false;
        }
        int n2 = (DH23Access.x(victim) - launchX) * face;
        int n3 = DH23Access.ypos(victim) - launchY;
        int n4 = phase == 2 ? WIDTH[2][frame] - OX[2][frame] : WIDTH[3][frame] - OX[3][frame];
        return n2 >= 12 && n2 <= n4 + 30 && n3 >= -92 && n3 <= 48;
    }

    private static void attack(long l2) {
        if (!BeastSkillEightCombat.overlaps()) {
            return;
        }
        tagged = true;
        if (lastHit < 0L || l2 - lastHit >= 200L) {
            if (lastHit >= 0L) {
                prevHitAt = lastHit;
                prevHitX = hitX;
                prevHitY = hitY;
            }
            lastHit = l2;
            hitX = DH23Access.x(victim);
            hitY = DH23Access.ypos(victim) - 35;
            DH23Access.damage(victim, GohanBeastWorldBoss.rollBaseDamage());
            if (DH23Access.alive(victim)) {
                DH23Access.setY(victim, launchY - 40);
            }
        }
        BeastSkillEightCombat.stun(l2 + Math.max(150L, BeastSkillEightCombat.remainingBeam(l2) + 120L));
    }

    private static long remainingBeam(long l2) {
        if (phase == 2) {
            return Math.max(0L, BeastSkillEightCombat.duration(2) - (l2 - phaseAt)) + BeastSkillEightCombat.duration(3);
        }
        if (phase == 3) {
            return Math.max(0L, BeastSkillEightCombat.duration(3) - (l2 - phaseAt));
        }
        return 0L;
    }

    private static void throwVictim(long l2) {
        long l3;
        if (!tagged || victim == null || !DH23Access.alive(victim)) {
            return;
        }
        if (!thrown) {
            thrown = true;
            spinAt = l2;
            spinX = DH23Access.x(victim);
            spinY = DH23Access.ypos(victim);
        }
        if ((l3 = l2 - spinAt) > 700L) {
            return;
        }
        double d2 = Math.min(1.0, Math.max(0.0, (double)l3 / 700.0));
        BeastSkillEightCombat.put(victim, BeastSkillEightCombat.clampX(spinX + face * (int)Math.round(145.0 * d2)), spinY - (int)Math.round(240.0 * d2 * (1.0 - d2)));
        BeastSkillEightCombat.stun(l2 + 190L);
    }

    private static void finish() {
        if (owner != null && DH23Access.alive(owner)) {
            BeastSkillEightCombat.put(owner, launchX, launchY);
        }
        if (victim != null && stunField != null) {
            try {
                long l2 = stunField.getLong(victim);
                long l3 = System.currentTimeMillis();
                if (l2 > l3 + 250L) {
                    stunField.setLong(victim, l3 + 200L);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        BeastSkillEightCombat.clear();
    }

    private static void update(long l2) {
        if (phase == -1) {
            return;
        }
        if (owner == null || !DH23Access.alive(owner)) {
            BeastSkillEightCombat.finish();
            return;
        }
        if (victim == null) {
            BeastSkillEightCombat.finish();
            return;
        }
        for (int i = 0; i < 6 && phase != -1; ++i) {
            long l3;
            long l4 = Math.max(0L, l2 - phaseAt);
            if (l4 < (l3 = BeastSkillEightCombat.duration(phase))) {
                int n2 = phase == 4 ? Math.min(COUNTS[phase] - 1, (int)(l4 * (long)FPS[phase] / 1000L)) : (int)(l4 * (long)FPS[phase] / 1000L) % COUNTS[phase];
                frame = Math.min(COUNTS[phase] - 1, n2);
                break;
            }
            phaseAt += l3;
            frame = 0;
            if (++phase > 4) {
                BeastSkillEightCombat.finish();
                return;
            }
            if (phase == 2) {
                BeastSkillEightCombat.put(owner, launchX, launchY);
                beamAt = phaseAt;
                BeastSkillEightCombat.locateGround();
            }
            if (phase != 4 || !tagged) continue;
            BeastSkillEightCombat.throwVictim(l2);
        }
        if (phase == 2 || phase == 3) {
            BeastSkillEightCombat.attack(l2);
        }
        if (phase == 4 && tagged) {
            BeastSkillEightCombat.throwVictim(l2);
        }
    }

    private static Image image(int n2, int n3) throws Exception {
        if (CACHE[n2] == null) {
            BeastSkillEightCombat.CACHE[n2] = new Image[COUNTS[n2]];
        }
        if (CACHE[n2][n3] == null) {
            String string = "/x1/beast_intro/skill8/" + NAMES[n2] + "/frame_" + n3 / 100 + n3 / 10 % 10 + n3 % 10 + ".png";
            BeastSkillEightCombat.CACHE[n2][n3] = Image.createImage((String)string);
        }
        return CACHE[n2][n3];
    }

    private static void draw(q_0 q_02, int n2, int n3) throws Exception {
        Image image = BeastSkillEightCombat.image(n2, n3);
        int n4 = image.getWidth();
        int n5 = image.getHeight();
        int n6 = OX[n2][n3];
        int n7 = OY[n2][n3];
        int n8 = launchX - (face < 0 ? n4 - n6 : n6);
        int n9 = launchY - n7;
        q_02.a(image, 0, 0, n4, n5, face < 0 ? 2 : 0, n8, n9, 20);
    }

    private static Image effect(int n2, int n3) throws Exception {
        if (FX[n2] == null) {
            BeastSkillEightCombat.FX[n2] = new Image[FX_COUNTS[n2]];
        }
        if (FX[n2][n3] == null) {
            String string = "/x1/beast_intro/skill8/effects/" + FX_NAMES[n2] + "/frame_" + n3 / 100 + n3 / 10 % 10 + n3 % 10 + ".png";
            BeastSkillEightCombat.FX[n2][n3] = Image.createImage((String)string);
        }
        return FX[n2][n3];
    }

    private static void fx(q_0 q_02, int n2, int n3, int n4, int n5) throws Exception {
        Image image = BeastSkillEightCombat.effect(n2, n3 % FX_COUNTS[n2]);
        int n6 = image.getWidth();
        int n7 = image.getHeight();
        q_02.a(image, 0, 0, n6, n7, face < 0 ? 2 : 0, n4 - n6 / 2, n5 - n7 / 2, 20);
    }

    private static void groundFx(q_0 q_02, int n2, int n3, int n4, int n5) throws Exception {
        Image image = BeastSkillEightCombat.effect(n2, n3 % FX_COUNTS[n2]);
        int n6 = image.getWidth();
        int n7 = image.getHeight();
        int n8 = face < 0 ? n4 : n4 - n6;
        q_02.a(image, 0, 0, n6, n7, face < 0 ? 2 : 0, n8, n5 - n7 + 2, 20);
    }

    private static void renderBackgroundFx(q_0 q_02, long l2) throws Exception {
        if (phase != 2 && phase != 3) {
            return;
        }
        long l3 = Math.max(0L, l2 - beamAt);
        int n2 = Math.min(15, (int)(l3 * 15L / 1000L));
        if (n2 != bgFrame) {
            BeastSkillEightCombat.BG_CACHE[0] = null;
            BeastSkillEightCombat.BG_CACHE[1] = null;
            bgFrame = n2;
        }
        for (int i = 0; i < 2; ++i) {
            if (BG_CACHE[i] == null) {
                BeastSkillEightCombat.BG_CACHE[i] = Image.createImage((String)("/x1/beast_intro/skill8/effects/348_Giant" + i + "/frame_" + n2 / 100 + n2 / 10 % 10 + n2 % 10 + ".png"));
            }
            Image image = BG_CACHE[i];
            int n3 = image.getWidth();
            int n4 = image.getHeight();
            int n5 = launchX + (i == 0 ? face * 47 : -face * 169);
            int n6 = groundY - (i == 0 ? 19 : 97);
            q_02.a(image, 0, 0, n3, n4, face < 0 ? 2 : 0, n5 - n3 / 2, n6 - n4 * 95 / 100, 20);
        }
    }

    private static void hitEffects(q_0 q_02, long l2, long l3, int n2, int n3) throws Exception {
        if (l3 < 0L) {
            return;
        }
        long l4 = l2 - l3;
        if (l4 < 0L || l4 >= 400L) {
            return;
        }
        int n4 = Math.min(8, (int)(l4 * 25L / 1000L));
        int n5 = Math.min(7, (int)(l4 * 22L / 1000L));
        BeastSkillEightCombat.fx(q_02, 3, n4, n2, n3 + 8);
        BeastSkillEightCombat.fx(q_02, 4, n5, n2, n3 - 25);
        BeastSkillEightCombat.fx(q_02, 5, n4, n2, n3 - 10);
    }

    private static void renderFx(q_0 q_02, long l2) throws Exception {
        long l3;
        if (phase == 0 && (l3 = l2 - phaseAt - 230L) >= 0L && l3 < 352L) {
            BeastSkillEightCombat.groundFx(q_02, 6, (int)(l3 * 17L / 1000L), launchX, groundY);
        }
        if (phase == 2 || phase == 3) {
            l3 = Math.max(0L, l2 - beamAt);
            int n2 = (int)(l3 * 4L / 1000L) % 11;
            BeastSkillEightCombat.groundFx(q_02, 0, n2, launchX - face * 16, groundY);
            BeastSkillEightCombat.groundFx(q_02, 0, n2, launchX + face * 21, groundY);
            for (int i = 0; i < DUST_DIST.length; ++i) {
                int n3 = DUST_PERIOD[i];
                int n4 = i % 3 * 65;
                long l4 = l3 + (long)n4;
                long l5 = l4 / (long)n3 * (long)n3 - (long)n4;
                for (int j = 0; j < 2; ++j) {
                    long l6 = l5 - (long)(j * n3);
                    long l7 = l3 - l6;
                    if (l6 < 0L || l7 < 0L || l7 >= 1666L) continue;
                    BeastSkillEightCombat.groundFx(q_02, 1, Math.min(9, (int)(l7 * 6L / 1000L)), launchX + face * DUST_DIST[i], GROUND_DUST[i]);
                }
            }
        } else if (phase == 4) {
            long l8;
            l3 = l2 - phaseAt;
            if (l3 >= 0L && l3 < 833L) {
                int n5 = Math.min(19, (int)(l3 * 24L / 1000L));
                BeastSkillEightCombat.groundFx(q_02, 2, n5, launchX - face * 16, groundY);
                BeastSkillEightCombat.groundFx(q_02, 2, n5, launchX + face * 21, groundY);
            }
            if ((l8 = l3 - 153L) >= 0L && l8 < 352L) {
                BeastSkillEightCombat.groundFx(q_02, 6, Math.min(5, (int)(l8 * 17L / 1000L)), launchX, groundY);
            }
        }
        BeastSkillEightCombat.hitEffects(q_02, l2, prevHitAt, prevHitX, prevHitY);
        BeastSkillEightCombat.hitEffects(q_02, l2, lastHit, hitX, hitY);
    }

    private static boolean isCinema() {
        return phase == 0 && frame >= 9 || phase == 1;
    }

    public static synchronized boolean renderActive(Object object) {
        if (BeastControlPause.renderCurrent(object)) {
            return true;
        }
        if (phase == -1) {
            return false;
        }
        BeastSkillEightCombat.update(System.currentTimeMillis());
        if (phase == -1) {
            return false;
        }
        if (!BeastSkillEightCombat.isCinema()) {
            try {
                q_0 q_02 = (q_0)object;
                long l2 = System.currentTimeMillis();
                BeastSkillEightCombat.renderBackgroundFx(q_02, l2);
                BeastSkillEightCombat.draw(q_02, phase, frame);
                BeastSkillEightCombat.renderFx(q_02, l2);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static synchronized void paintCinematic(Object object) {
        if (phase == -1 || object == null) {
            return;
        }
        BeastSkillEightCombat.update(System.currentTimeMillis());
        if (phase == -1 || !BeastSkillEightCombat.isCinema()) {
            return;
        }
        q_0 q_02 = (q_0)object;
        int n2 = q_02.i();
        int n3 = q_02.j();
        try {
            if (n2 != 0 || n3 != 0) {
                q_02.e(-n2, -n3);
            }
            q_02.f(0, 0, ai_0.jZ, ai_0.ka);
            q_02.a.setColor(332322);
            q_02.a.fillRect(0, 0, ai_0.jZ, ai_0.ka);
            if (cineCached == null || cinePhase != phase || cineFrame != frame) {
                cineCached = Image.createImage((String)("/x1/beast_intro/skill8/cinematic/" + NAMES[phase] + "/frame_" + frame / 100 + frame / 10 % 10 + frame % 10 + ".png"));
                cinePhase = phase;
                cineFrame = frame;
            }
            int n4 = cineCached.getWidth();
            int n5 = cineCached.getHeight();
            q_02.a(cineCached, 0, 0, n4, n5, face < 0 ? 2 : 0, (ai_0.jZ - n4) / 2, (ai_0.ka - n5) / 2, 20);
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
        DUST_DIST = new int[]{130, 180, 230, 280, 330};
        GROUND_DUST = new int[DUST_DIST.length];
        DUST_PERIOD = new int[]{400, 200, 400, 200, 400};
        BG_CACHE = new Image[2];
        bgFrame = -1;
        lastUsed = -1L;
        lastHit = -1L;
        prevHitAt = -1L;
        spinAt = -1L;
        beamAt = -1L;
        cinePhase = -1;
        cineFrame = -1;
        BeastSkillEightCombat.OX[0] = new int[]{30, 29, 30, 35, 31, 35, 36, 37, 43, 68, 65, 63, 68, 61, 74, 104, 106, 106, 97, 93, 96, 101, 91, 70, 74, 74, 71, 74, 68, 66, 74, 85, 92, 99, 73};
        BeastSkillEightCombat.OY[0] = new int[]{74, 64, 64, 64, 64, 64, 60, 57, 62, 65, 66, 67, 74, 65, 91, 100, 108, 109, 86, 83, 79, 83, 71, 77, 83, 86, 83, 83, 74, 77, 86, 95, 103, 106, 85};
        BeastSkillEightCombat.OX[1] = new int[]{63, 68, 65};
        BeastSkillEightCombat.OY[1] = new int[]{67, 65, 66};
        BeastSkillEightCombat.OX[2] = new int[]{65, 90, 95};
        BeastSkillEightCombat.OY[2] = new int[]{105, 111, 112};
        BeastSkillEightCombat.OX[3] = new int[]{65, 90, 95};
        BeastSkillEightCombat.OY[3] = new int[]{105, 111, 112};
        BeastSkillEightCombat.OX[4] = new int[]{94, 103, 131};
        BeastSkillEightCombat.OY[4] = new int[]{116, 120, 120};
        BeastSkillEightCombat.WIDTH[2] = new int[]{217, 279, 321};
        BeastSkillEightCombat.WIDTH[3] = new int[]{441, 466, 471};
        BeastSkillEightCombat.WIDTH[4] = new int[]{414, 446, 478};
    }
}


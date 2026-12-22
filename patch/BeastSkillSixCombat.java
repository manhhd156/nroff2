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
import patch.BeastKiCharge;
import patch.BeastKiEnergy;
import patch.BeastReaction;
import patch.BeastSkillEightCombat;
import patch.BeastSkillFiveCombat;
import patch.BeastSkillFourCombat;
import patch.BeastSkillOneCombat;
import patch.BeastSkillSevenCombat;
import patch.BeastSkillSixCinematicDraw;
import patch.BeastSkillSixCinematicMatte;
import patch.BeastSkillSixEffects;
import patch.BeastSkillThreeCombat;
import patch.BeastSkillTwoCombat;
import patch.DH23Access;
import patch.EgoFlight;
import patch.GohanBeastWorldBoss;

public final class BeastSkillSixCombat {
    private static final int TELE = 0;
    private static final int PREP = 1;
    private static final int CINE = 2;
    private static final int OPEN = 3;
    private static final int LOOP = 4;
    private static final int FINAL = 5;
    private static final int LAND = 6;
    private static final int[] FPS = new int[]{15, 15, 11, 15, 15, 15, 15};
    private static final int[] COUNTS = new int[]{4, 2, 23, 3, 3, 4, 4};
    private static final long[] LENGTH = new long[]{267L, 200L, 2091L, 200L, 1400L, 267L, 800L};
    private static final String[] NAMES = new String[]{"Teletransporte_Chao", "Skill6_Pt1", "Skill6_Pt2", "Skill6_Pt3", "Skill6_Pt4", "Skill6_Final", "Pulando"};
    private static final int[][] ORIGIN_X = new int[][]{{0, 0, 0, 0}, {22, 35}, {0}, {21, 21, 21}, {21, 21, 21}, {21, 21, 15, 16}, {17, 11, 15, 18}};
    private static final int[][] ORIGIN_Y = new int[][]{{0, 0, 0, 0}, {56, 36}, {0}, {57, 57, 57}, {57, 57, 57}, {57, 57, 59, 56}, {64, 54, 56, 65}};
    private static final int[][][] HIT_POLY = new int[][][]{new int[][]{{36, -40}, {166, 34}, {140, 84}, {7, 12}}, new int[][]{{36, -40}, {202, 45}, {173, 97}, {7, 12}}, new int[][]{{36, -40}, {234, 69}, {205, 117}, {7, 11}}, new int[][]{{32, -38}, {364, 127}, {337, 179}, {5, 18}}};
    private static final Image[][] IMAGES = new Image[7][];
    private static final Image[] CINEMATIC = new Image[23];
    private static c_0 owner;
    private static c_0 victim;
    private static int phase;
    private static int frame;
    private static int lightCount;
    private static int face;
    private static int teleStartX;
    private static int teleStartY;
    private static int shotX;
    private static int shotY;
    private static int groundY;
    private static int victimFloor;
    private static int lastHitX;
    private static int lastHitY;
    private static int spinStartX;
    private static int spinStartY;
    private static long phaseAt;
    private static long lastUsed;
    private static long lastHit;
    private static long spinAt;
    private static boolean hitTagged;
    private static boolean finalThrow;
    private static Field stunField;

    private BeastSkillSixCombat() {
    }

    private static boolean aliveBoss() {
        return owner != null && DH23Access.alive(owner) && victim != null;
    }

    private static int clampX(int n2) {
        return Math.max(25, Math.min(ba.pM - 25, n2));
    }

    private static void put(c_0 c_02, int n2, int n3) {
        EgoFlight.put(c_02, BeastSkillSixCombat.clampX(n2), n3);
    }

    private static double ease(double d2) {
        d2 = Math.max(0.0, Math.min(1.0, d2));
        return d2 * d2 * (3.0 - 2.0 * d2);
    }

    public static synchronized void reset() {
        owner = null;
        victim = null;
        phase = -1;
        frame = 0;
        lightCount = 0;
        lastUsed = 0L;
        spinAt = -1L;
        lastHit = -1L;
        hitTagged = false;
        finalThrow = false;
        BeastSkillSixEffects.reset();
    }

    public static synchronized void onLightFinished() {
        if (lightCount < 30) {
            ++lightCount;
        }
    }

    public static synchronized boolean activeFor(Object object) {
        return phase >= 0 && owner == object;
    }

    public static synchronized boolean isActive() {
        return phase >= 0 && owner != null;
    }

    public static synchronized int phaseForTest() {
        return phase;
    }

    public static synchronized int frameForTest() {
        return frame;
    }

    public static synchronized int lightsForTest() {
        return lightCount;
    }

    private static void alignToVictim() {
        int n2 = DH23Access.x(victim);
        int n3 = DH23Access.ypos(victim);
        int n4 = n2 - 225;
        int n5 = n2 + 225;
        int n6 = ba.pM - 25;
        int n7 = face;
        face = n4 >= 25 && n5 <= n6 ? (n7 == 0 ? (DH23Access.x(owner) <= n2 ? 1 : -1) : n7) : (n4 >= 25 ? 1 : (n5 <= n6 ? -1 : (DH23Access.x(owner) <= n2 ? 1 : -1)));
        shotX = BeastSkillSixCombat.clampX(n2 - face * 225);
        shotY = n3 - 100;
        victimFloor = n3;
    }

    public static synchronized boolean tryStart(c_0 c_02, c_0 c_03, long l2) {
        if (BeastSkillSixCombat.isActive() || c_02 == null || c_03 == null || !DH23Access.alive(c_02) || !DH23Access.alive(c_03) || lightCount < 30 || lastUsed > 0L && l2 - lastUsed < 35000L || BeastKiEnergy.currentKi() < 200) {
            return false;
        }
        if (BeastSkillOneCombat.activeFor(c_02) || BeastSkillTwoCombat.activeFor(c_02) || BeastSkillThreeCombat.activeFor(c_02) || BeastSkillFourCombat.activeFor(c_02) || BeastSkillFiveCombat.activeFor(c_02) || BeastGroundMedium.activeFor(c_02) || BeastGroundHeavy.activeFor(c_02) || BeastKiCharge.activeFor(c_02) || BeastReaction.activeFor(c_02) || BeastFlight.modeForTest() != 0) {
            return false;
        }
        if (!BeastKiEnergy.spend(200)) {
            return false;
        }
        owner = c_02;
        victim = c_03;
        lastUsed = l2;
        lightCount = 0;
        teleStartX = DH23Access.x(c_02);
        groundY = teleStartY = DH23Access.ypos(c_02);
        face = teleStartX <= DH23Access.x(c_03) ? 1 : -1;
        BeastSkillSixCombat.alignToVictim();
        phase = 0;
        frame = 0;
        phaseAt = l2;
        lastHit = -1L;
        spinAt = -1L;
        hitTagged = false;
        finalThrow = false;
        BeastSkillSixEffects.reset();
        return true;
    }

    private static void stun(long l2) {
        if (victim == null || !DH23Access.alive(victim)) {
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

    private static void advance(int n2, long l2) {
        phase = n2;
        phaseAt = l2;
        frame = 0;
        if (n2 == 3) {
            BeastSkillSixCombat.alignToVictim();
            BeastSkillSixCombat.put(owner, shotX, shotY);
            BeastSkillSixEffects.begin(shotX + face * 225, victimFloor, face, l2);
        }
        if (n2 == 5 && hitTagged && BeastSkillSixCombat.beamOverlaps()) {
            finalThrow = true;
            spinAt = l2;
            spinStartX = DH23Access.x(victim);
            spinStartY = DH23Access.ypos(victim);
            BeastSkillSixCombat.stun(l2 + 850L);
        }
    }

    private static int atFrame(int n2, long l2) {
        if (n2 == 1) {
            return l2 < 134L ? 0 : 1;
        }
        int n3 = (int)(Math.max(0L, l2) * (long)FPS[n2] / 1000L);
        if (n2 == 4) {
            return n3 % 3;
        }
        if (n2 == 6) {
            return Math.min(3, (int)(Math.max(0L, l2) * 4L / 800L));
        }
        return Math.min(COUNTS[n2] - 1, n3);
    }

    private static boolean within(int n2, int n3, int[][] nArray) {
        boolean bl2 = false;
        int n4 = 0;
        int n5 = nArray.length - 1;
        while (n4 < nArray.length) {
            int n6;
            int n7 = nArray[n4][0];
            int n8 = nArray[n4][1];
            int n9 = nArray[n5][0];
            if (n8 > n3 != (n6 = nArray[n5][1]) > n3 && (double)n2 < (double)(n9 - n7) * (double)(n3 - n8) / (double)(n6 - n8) + (double)n7) {
                bl2 = !bl2;
            }
            n5 = n4++;
        }
        return bl2;
    }

    private static boolean beamOverlaps() {
        if (victim == null || !DH23Access.alive(victim)) {
            return false;
        }
        int n2 = phase == 3 ? Math.min(2, frame) : 3;
        int[][] nArray = HIT_POLY[n2];
        int n3 = face * (DH23Access.x(victim) - shotX);
        int n4 = DH23Access.ypos(victim) - shotY - 23;
        return BeastSkillSixCombat.within(n3, n4, nArray) || BeastSkillSixCombat.within(n3, n4 - 15, nArray) || BeastSkillSixCombat.within(n3, n4 + 15, nArray) || BeastSkillSixCombat.within(n3 - 10, n4, nArray) || BeastSkillSixCombat.within(n3 + 10, n4, nArray);
    }

    private static void beamTick(long l2) {
        if (phase != 3 && phase != 4) {
            return;
        }
        if (!BeastSkillSixCombat.beamOverlaps()) {
            return;
        }
        hitTagged = true;
        BeastSkillSixCombat.stun(l2 + 350L);
        if (lastHit >= 0L && l2 - lastHit < 200L) {
            return;
        }
        lastHit = l2;
        DH23Access.damage(victim, GohanBeastWorldBoss.rollBaseDamage());
        lastHitX = DH23Access.x(victim);
        lastHitY = DH23Access.ypos(victim);
        BeastSkillSixCombat.put(victim, shotX + face * 225, shotY + 100);
        BeastSkillSixEffects.hit(lastHitX, lastHitY, face, l2);
    }

    private static void spinVictim(long l2) {
        if (!finalThrow || spinAt < 0L || victim == null || !DH23Access.alive(victim)) {
            return;
        }
        long l3 = l2 - spinAt;
        if (l3 > 700L) {
            return;
        }
        double d2 = Math.max(0.0, Math.min(1.0, (double)l3 / 700.0));
        BeastSkillSixCombat.put(victim, spinStartX + face * (int)Math.round(145.0 * d2), spinStartY - (int)Math.round(240.0 * d2 * (1.0 - d2)));
        BeastSkillSixCombat.stun(l2 + 190L);
    }

    private static void finish() {
        phase = -1;
        owner = null;
        victim = null;
        hitTagged = false;
        finalThrow = false;
        lastHit = -1L;
        spinAt = -1L;
    }

    private static void update(long l2) {
        if (!BeastSkillSixCombat.aliveBoss()) {
            BeastSkillSixCombat.finish();
            return;
        }
        long l3 = Math.max(0L, l2 - phaseAt);
        while (phase >= 0 && l3 >= LENGTH[phase]) {
            int n2 = phase + 1;
            if (n2 > 6) {
                BeastSkillSixCombat.put(owner, shotX, groundY);
                BeastSkillSixCombat.finish();
                return;
            }
            BeastSkillSixCombat.advance(n2, phaseAt + LENGTH[phase]);
            l3 = Math.max(0L, l2 - phaseAt);
        }
        if (phase < 0) {
            return;
        }
        frame = BeastSkillSixCombat.atFrame(phase, l3);
        if (phase == 0) {
            BeastSkillSixCombat.put(owner, frame < 2 ? teleStartX : shotX, frame < 2 ? teleStartY : shotY);
        } else if (phase == 1 || phase == 2 || phase == 3 || phase == 4 || phase == 5) {
            BeastSkillSixCombat.put(owner, shotX, shotY);
        } else if (phase == 6) {
            BeastSkillSixCombat.put(owner, shotX, shotY + (int)Math.round((double)(groundY - shotY) * BeastSkillSixCombat.ease((double)l3 / 800.0)));
        }
        if (phase == 2) {
            BeastSkillSixCombat.stun(l2 + 180L);
        }
        BeastSkillSixCombat.beamTick(l2);
        BeastSkillSixCombat.spinVictim(l2);
    }

    private static Image image(int n2, int n3) throws Exception {
        if (IMAGES[n2] == null) {
            BeastSkillSixCombat.IMAGES[n2] = new Image[COUNTS[n2]];
        }
        if (IMAGES[n2][n3] == null) {
            String string = n2 == 0 ? "/x1/beast_intro/teleport/Teletransporte_Chao/" : (n2 == 6 ? "/x1/beast_intro/skill4/Pulando/" : "/x1/beast_intro/skill6/" + NAMES[n2] + "/");
            BeastSkillSixCombat.IMAGES[n2][n3] = Image.createImage((String)(string + "frame_" + (n3 < 10 ? "00" : "0") + n3 + ".png"));
        }
        return IMAGES[n2][n3];
    }

    private static Image cinematic(int n2) throws Exception {
        if (CINEMATIC[n2] == null) {
            BeastSkillSixCombat.CINEMATIC[n2] = BeastSkillSixCinematicMatte.renderFrame(Image.createImage((String)("/x1/beast_intro/skill6/cinematic/Skill6_Pt2/frame_" + (n2 < 10 ? "00" : "0") + n2 + ".png")), n2);
        }
        return CINEMATIC[n2];
    }

    private static void draw(q_0 q_02, int n2, int n3) throws Exception {
        Image image = BeastSkillSixCombat.image(n2, n3);
        int n4 = n2 == 0 ? image.getWidth() / 2 : ORIGIN_X[n2][n3];
        int n5 = n2 == 0 ? image.getHeight() : ORIGIN_Y[n2][n3];
        int n6 = image.getWidth();
        int n7 = image.getHeight();
        int n8 = DH23Access.x(owner);
        int n9 = DH23Access.ypos(owner);
        q_02.a(image, 0, 0, n6, n7, face < 0 ? 2 : 0, n8 - (face < 0 ? n6 - n4 : n4), n9 - n5, 20);
    }

    public static synchronized boolean renderActive(Object object) {
        if (BeastControlPause.renderCurrent(object)) {
            return true;
        }
        if (!BeastSkillSixCombat.isActive()) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        BeastSkillSixCombat.update(l2);
        if (!BeastSkillSixCombat.isActive()) {
            return false;
        }
        try {
            q_0 q_02 = (q_0)object;
            if (phase != 2) {
                BeastSkillSixCombat.draw(q_02, phase, frame);
            }
            if (phase != 2) {
                BeastSkillSixEffects.render(q_02, l2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static synchronized void paintCinematic(Object object) {
        BeastSkillEightCombat.paintCinematic(object);
        BeastSkillSevenCombat.paintCinematic(object);
        if (BeastSkillSixCombat.isActive()) {
            BeastSkillSixCombat.update(System.currentTimeMillis());
        }
        if (phase != 2 || object == null) {
            return;
        }
        try {
            q_0 q_02 = (q_0)object;
            int n2 = q_02.i();
            int n3 = q_02.j();
            try {
                if (n2 != 0 || n3 != 0) {
                    q_02.e(-n2, -n3);
                }
                q_02.f(0, 0, ai_0.jZ, ai_0.ka);
                BeastSkillSixCinematicDraw.draw(q_02, BeastSkillSixCombat.cinematic(frame), ai_0.jZ / 2, ai_0.ka / 2, 3, face);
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
        lastHit = -1L;
        spinAt = -1L;
    }
}


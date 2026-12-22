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
import patch.BeastControlPause;
import patch.BeastFlight;
import patch.BeastGroundHeavy;
import patch.BeastGroundMedium;
import patch.BeastKiCharge;
import patch.BeastKiEnergy;
import patch.BeastReaction;
import patch.BeastSkillOneCombat;
import patch.BeastSkillThreeCombat;
import patch.BeastSkillTwoCombat;
import patch.DH23Access;
import patch.EgoFlight;
import patch.GohanBeastWorldBoss;

public final class BeastSkillFourCombat {
    private static final int TELE = 0;
    private static final int INTRO = 1;
    private static final int GROUND = 2;
    private static final int UPPERCUT = 3;
    private static final int LAND = 4;
    private static final int REQUIRED_LIGHTS = 20;
    private static final int[] COUNTS = new int[]{4, 8, 14, 8, 4};
    private static final int[][] UNITS = new int[][]{{1, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {2, 1, 1, 1, 1, 1, 2, 1}, {1, 1, 1, 1}};
    private static final long[] DURATION = new long[]{267L, 533L, 1550L, 867L, 267L};
    private static final int[] HOLD_AFTER_FRAME = new int[]{-1, -1, 8, 2, -1};
    private static final long[] HOLD_MS = new long[]{0L, 0L, 267L, 200L, 0L};
    private static final int GROUND_WAVE_PX = 160;
    private static final long GROUND_WAVE_MS = 533L;
    private static final long GROUND_BLAST_MS = 400L;
    private static final int GROUND_WAVE_SPACING = 20;
    private static final String[] ANIMS = new String[]{"Teletransporte_Chao", "Skill4_Inicio", "Skill4_Variacao1", "Skill4_Variacao2", "Pulando"};
    private static final int[][] OX = new int[][]{{0, 0, 0, 0}, {20, 20, 30, 28, 30, 28, 20, 20}, {17, 35, 35, 39, 39, 16, 13, 18, 18, 18, 18, 18, 18, 14}, {29, 14, 12, 31, 57, 64, 15, 15}, {17, 11, 15, 18}};
    private static final int[][] OY = new int[][]{{0, 0, 0, 0}, {63, 58, 63, 62, 60, 56, 50, 50}, {51, 36, 33, 31, 26, 46, 46, 51, 44, 44, 44, 50, 55, 55}, {50, 54, 52, 60, 66, 73, 58, 57}, {64, 54, 56, 65}};
    private static final String[] EFFECTS = new String[]{"Gohan_Beast_Effect1", "Gohan_Beast_Effect2", "Gohan_Beast_Effect3", "Gohan_Beast_Effect4"};
    private static final int[][] FX_OX = new int[][]{{0, 0, 0, 0, -3, -17}, {11, 11, 9, 4, 4, 6}, {38, 71, 72, 77, 72, 62}, {4, 4, 4, -2, -6, -8}};
    private static final int[][] FX_OY = new int[][]{{7, 14, 22, 30, 33, 34}, {21, 33, 37, 40, 43, 46}, {58, 109, 122, 133, 146, 148}, {26, 37, 42, 47, 51, 53}};
    private static final Image[][] ART = new Image[5][];
    private static final Image[][] FX_ART = new Image[4][];
    private static final Image[] JUMP_DUST = new Image[10];
    private static c_0 owner;
    private static c_0 victim;
    private static int phase;
    private static int frame;
    private static int selected;
    private static int lights;
    private static int face;
    private static int floorY;
    private static int playerFloor;
    private static int teleFromX;
    private static int teleToX;
    private static int approachX;
    private static int strikeX;
    private static int strikeY;
    private static int jumpX;
    private static int jumpY;
    private static int landingY;
    private static int groundSlashX;
    private static int groundWaveX;
    private static int groundImpactY;
    private static int upperFxX;
    private static int upperFxY;
    private static int hitX;
    private static int hitY;
    private static int hitFace;
    private static int groundHitTravel;
    private static long phaseAt;
    private static long lastUsed;
    private static long impactAt;
    private static long hitAt;
    private static boolean repositioned;
    private static boolean hit;
    private static Field stunField;

    private BeastSkillFourCombat() {
    }

    private static int clampX(int n2) {
        return Math.max(25, Math.min(ba.pM - 25, n2));
    }

    private static void put(c_0 c_02, int n2, int n3) {
        EgoFlight.put(c_02, BeastSkillFourCombat.clampX(n2), n3);
    }

    private static boolean valid() {
        return owner != null && victim != null && DH23Access.alive(owner) && DH23Access.alive(victim);
    }

    private static double unit(double d2) {
        return Math.max(0.0, Math.min(1.0, d2));
    }

    private static double ease(double d2) {
        d2 = BeastSkillFourCombat.unit(d2);
        return d2 * d2 * (3.0 - 2.0 * d2);
    }

    private static long nativeElapsed(int n2, long l2) {
        int n3 = HOLD_AFTER_FRAME[n2];
        if (n3 < 0) {
            return l2;
        }
        int n4 = 0;
        for (int i = 0; i <= n3; ++i) {
            n4 += UNITS[n2][i];
        }
        long l3 = (long)n4 * 1000L / 15L;
        if (l2 < l3) {
            return l2;
        }
        if (l2 < l3 + HOLD_MS[n2]) {
            return l3 - 1L;
        }
        return l2 - HOLD_MS[n2];
    }

    private static int frameAt(int n2, long l2) {
        long l3 = Math.max(0L, BeastSkillFourCombat.nativeElapsed(n2, l2)) * 15L / 1000L;
        for (int i = 0; i < UNITS[n2].length; ++i) {
            if (l3 < (long)UNITS[n2][i]) {
                return i;
            }
            l3 -= (long)UNITS[n2][i];
        }
        return COUNTS[n2] - 1;
    }

    public static synchronized void reset() {
        owner = null;
        victim = null;
        phase = -1;
        frame = 0;
        selected = -1;
        lights = 0;
        lastUsed = 0L;
        impactAt = -1L;
        hitAt = -1L;
        hit = false;
    }

    public static synchronized void onLightFinished() {
        if (lights < 20) {
            ++lights;
        }
    }

    public static synchronized boolean activeFor(Object object) {
        return phase >= 0 && owner == object;
    }

    public static synchronized boolean isActive() {
        return phase >= 0 && owner != null;
    }

    public static synchronized int selectedForTest() {
        return selected;
    }

    public static synchronized int phaseForTest() {
        return phase;
    }

    public static synchronized int lightProgressForTest() {
        return lights;
    }

    public static synchronized int frameForTest(int n2, long l2) {
        return BeastSkillFourCombat.frameAt(n2, l2);
    }

    public static synchronized int waveTravelForTest(long l2) {
        return BeastSkillFourCombat.waveTravel(l2);
    }

    public static synchronized boolean tryStart(c_0 c_02, c_0 c_03, long l2) {
        if (phase >= 0 || c_02 == null || c_03 == null || !DH23Access.alive(c_02) || !DH23Access.alive(c_03)) {
            return false;
        }
        if (lights < 20 || lastUsed > 0L && l2 - lastUsed < 35000L || BeastKiEnergy.currentKi() < 100) {
            return false;
        }
        if (BeastSkillOneCombat.activeFor(c_02) || BeastSkillTwoCombat.activeFor(c_02) || BeastSkillThreeCombat.activeFor(c_02) || BeastGroundMedium.activeFor(c_02) || BeastGroundHeavy.activeFor(c_02) || BeastKiCharge.activeFor(c_02) || BeastReaction.activeFor(c_02) || BeastFlight.modeForTest() != 0) {
            return false;
        }
        if (!BeastKiEnergy.spend(100)) {
            return false;
        }
        selected = DH23Access.random(2) == 0 ? 2 : 3;
        owner = c_02;
        victim = c_03;
        lights = 0;
        lastUsed = l2;
        face = DH23Access.x(c_03) >= DH23Access.x(c_02) ? 1 : -1;
        floorY = DH23Access.ypos(c_02);
        playerFloor = DH23Access.ypos(c_03);
        teleFromX = DH23Access.x(c_02);
        teleToX = BeastSkillFourCombat.clampX(DH23Access.x(c_03) - face * (selected == 2 ? 150 : 38));
        repositioned = false;
        hit = false;
        hitAt = -1L;
        impactAt = -1L;
        groundHitTravel = 0;
        phase = 0;
        frame = 0;
        phaseAt = l2;
        return true;
    }

    private static void holdStun(long l2) {
        if (!BeastSkillFourCombat.valid()) {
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

    private static void stop() {
        phase = -1;
        owner = null;
        victim = null;
        selected = -1;
        impactAt = -1L;
        hitAt = -1L;
        repositioned = false;
        hit = false;
    }

    private static void enter(int n2, long l2) {
        phase = n2;
        phaseAt = l2;
        frame = 0;
        if (n2 == 2) {
            repositioned = false;
        }
        if (n2 == 3) {
            jumpX = DH23Access.x(owner);
            jumpY = DH23Access.ypos(owner);
            strikeX = jumpX;
            strikeY = jumpY;
        }
        if (n2 == 4) {
            landingY = DH23Access.ypos(owner);
        }
    }

    private static void groundMotion(long l2) {
        long l3 = BeastSkillFourCombat.nativeElapsed(2, l2);
        if (l3 < 333L) {
            BeastSkillFourCombat.put(owner, teleToX, floorY);
            return;
        }
        if (!repositioned) {
            approachX = BeastSkillFourCombat.clampX(DH23Access.x(victim) - face * 63);
            repositioned = true;
        }
        double d2 = (double)Math.min(267L, Math.max(0L, l3 - 333L)) * 0.0625;
        double d3 = (double)Math.min(133L, Math.max(0L, l3 - 600L)) * 0.025;
        BeastSkillFourCombat.put(owner, approachX + face * (int)Math.round(d2 + d3), floorY);
    }

    private static void uppercutMotion(long l2) {
        if (l2 <= 200L) {
            double d2 = BeastSkillFourCombat.ease((double)l2 / 200.0);
            int n2 = DH23Access.x(victim) - face * 12;
            int n3 = DH23Access.ypos(victim);
            int n4 = jumpX + (int)Math.round((double)(n2 - jumpX) * d2);
            int n5 = jumpY + (int)Math.round((double)(n3 - jumpY) * d2) - (int)Math.round(12.0 * Math.sin(Math.PI * d2));
            BeastSkillFourCombat.put(owner, n4, n5);
            strikeX = n4;
            strikeY = n5;
        } else if (l2 <= 467L) {
            BeastSkillFourCombat.put(owner, strikeX, strikeY);
        } else {
            double d3 = BeastSkillFourCombat.ease(((double)l2 - 467.0) / 400.0);
            BeastSkillFourCombat.put(owner, strikeX + face * (int)Math.round(12.0 * d3), strikeY - (int)Math.round(22.0 * Math.sin(Math.PI * d3)) - (int)Math.round(10.0 * d3));
        }
    }

    private static void struckGround(long l2) {
        impactAt = l2;
        groundSlashX = DH23Access.x(owner) + face * 26;
        groundWaveX = DH23Access.x(owner) + face * 37;
        groundImpactY = DH23Access.ypos(owner);
    }

    private static int waveTravel(long l2) {
        if (l2 <= 0L) {
            return 0;
        }
        if (l2 >= 533L) {
            return 160;
        }
        return (int)(160L * l2 / 533L);
    }

    private static void groundWaveHit(long l2) {
        if (hit || !BeastSkillFourCombat.valid() || impactAt < 0L) {
            return;
        }
        int n2 = DH23Access.x(victim);
        int n3 = DH23Access.ypos(victim);
        int n4 = BeastSkillFourCombat.waveTravel(l2 - impactAt);
        int n5 = (n2 - groundWaveX) * face;
        if (n5 < -24 || n5 > n4 + 30 || Math.abs(groundImpactY - n3) > 78) {
            return;
        }
        hit = true;
        hitAt = l2;
        hitFace = face;
        hitX = n2;
        hitY = n3;
        playerFloor = n3;
        groundHitTravel = n4;
        DH23Access.damage(victim, GohanBeastWorldBoss.rollBaseDamage());
        BeastSkillFourCombat.holdStun(l2 + 1050L);
    }

    private static void struckAir(long l2) {
        impactAt = l2;
        upperFxX = DH23Access.x(owner) + face * 17;
        upperFxY = DH23Access.ypos(owner) - 37;
    }

    private static void hitTarget(long l2, boolean bl2) {
        if (hit || !BeastSkillFourCombat.valid()) {
            return;
        }
        int n2 = DH23Access.x(victim);
        int n3 = DH23Access.ypos(victim);
        int n4 = DH23Access.x(owner) + face * 32;
        if (Math.abs(n4 - n2) > 43 || Math.abs(DH23Access.ypos(owner) - n3) > 72) {
            return;
        }
        hit = true;
        hitAt = l2;
        hitFace = face;
        hitX = n2;
        hitY = n3;
        playerFloor = n3;
        DH23Access.damage(victim, GohanBeastWorldBoss.rollBaseDamage());
        BeastSkillFourCombat.holdStun(l2 + (bl2 ? 1150L : 880L));
    }

    private static void knockback(long l2) {
        long l3;
        if (!hit || !BeastSkillFourCombat.valid()) {
            return;
        }
        if (selected == 2) {
            long l4 = Math.max(0L, l2 - impactAt);
            int n2 = Math.max(0, BeastSkillFourCombat.waveTravel(l4) - groundHitTravel);
            int n3 = hitX + hitFace * n2;
            if (l4 < 533L) {
                BeastSkillFourCombat.put(victim, n3, hitY);
            } else {
                double d2 = BeastSkillFourCombat.unit((double)(l4 - 533L) / 400.0);
                int n4 = hitX + hitFace * (160 - groundHitTravel);
                BeastSkillFourCombat.put(victim, n4 + hitFace * (int)Math.round(25.0 * d2), hitY - (int)Math.round(260.0 * d2 * (1.0 - d2)));
            }
            if (l4 <= 933L) {
                BeastSkillFourCombat.holdStun(l2 + 320L);
            }
            return;
        }
        long l5 = Math.max(0L, l2 - hitAt);
        if (l5 > (l3 = 700L)) {
            return;
        }
        double d3 = BeastSkillFourCombat.unit((double)l5 / (double)l3);
        int n5 = 150;
        int n6 = 98;
        int n7 = hitX + hitFace * (int)Math.round((double)n5 * d3);
        int n8 = hitY - (int)Math.round((double)n6 * 4.0 * d3 * (1.0 - d3));
        BeastSkillFourCombat.put(victim, n7, n8);
        BeastSkillFourCombat.holdStun(l2 + 320L);
    }

    private static void update(long l2) {
        if (!BeastSkillFourCombat.valid()) {
            BeastSkillFourCombat.stop();
            return;
        }
        long l3 = Math.max(0L, l2 - phaseAt);
        while (l3 >= DURATION[phase]) {
            if (phase == 2 || phase == 4) {
                BeastSkillFourCombat.stop();
                return;
            }
            long l4 = phaseAt + DURATION[phase];
            if (phase == 0) {
                BeastSkillFourCombat.enter(1, l4);
            } else if (phase == 1) {
                BeastSkillFourCombat.enter(selected, l4);
            } else if (phase == 3) {
                BeastSkillFourCombat.enter(4, l4);
            }
            l3 = Math.max(0L, l2 - phaseAt);
        }
        frame = BeastSkillFourCombat.frameAt(phase, l3);
        if (phase == 0) {
            BeastSkillFourCombat.put(owner, frame < 2 ? teleFromX : teleToX, floorY);
        } else if (phase == 1) {
            BeastSkillFourCombat.put(owner, teleToX, floorY);
        } else if (phase == 2) {
            BeastSkillFourCombat.groundMotion(l3);
            if (frame >= 8 && impactAt < 0L) {
                BeastSkillFourCombat.struckGround(l2);
            }
            if (frame >= 8 && frame <= 11) {
                BeastSkillFourCombat.groundWaveHit(l2);
            }
        } else if (phase == 3) {
            BeastSkillFourCombat.uppercutMotion(l3);
            if (frame >= 2 && impactAt < 0L) {
                BeastSkillFourCombat.struckAir(l2);
            }
            if (frame == 2) {
                BeastSkillFourCombat.hitTarget(l2, true);
            }
        } else if (phase == 4) {
            double d2 = BeastSkillFourCombat.ease((double)l3 / 267.0);
            BeastSkillFourCombat.put(owner, DH23Access.x(owner), landingY + (int)Math.round((double)(floorY - landingY) * d2));
        }
        BeastSkillFourCombat.knockback(l2);
    }

    private static Image sprite(int n2, int n3) throws Exception {
        if (ART[n2] == null) {
            BeastSkillFourCombat.ART[n2] = new Image[COUNTS[n2]];
        }
        if (ART[n2][n3] == null) {
            String string = n2 == 0 ? "/x1/beast_intro/teleport/Teletransporte_Chao/frame_" : "/x1/beast_intro/skill4/" + ANIMS[n2] + "/frame_";
            BeastSkillFourCombat.ART[n2][n3] = Image.createImage((String)(string + (n3 < 10 ? "00" : "0") + n3 + ".png"));
        }
        return ART[n2][n3];
    }

    private static Image effect(int n2, int n3) throws Exception {
        if (FX_ART[n2] == null) {
            BeastSkillFourCombat.FX_ART[n2] = new Image[6];
        }
        if (FX_ART[n2][n3] == null) {
            BeastSkillFourCombat.FX_ART[n2][n3] = Image.createImage((String)("/x1/beast_intro/skill4/effects/" + EFFECTS[n2] + "/frame_00" + n3 + ".png"));
        }
        return FX_ART[n2][n3];
    }

    private static Image dust(int n2) throws Exception {
        if (JUMP_DUST[n2] == null) {
            BeastSkillFourCombat.JUMP_DUST[n2] = Image.createImage((String)("/x1/beast_intro/skill4/effects/Pulo/frame_00" + n2 + ".png"));
        }
        return JUMP_DUST[n2];
    }

    private static void drawImage(q_0 q_02, Image image, int n2, int n3, int n4, int n5, int n6) {
        int n7 = image.getWidth();
        int n8 = image.getHeight();
        q_02.a(image, 0, 0, n7, n8, n6 < 0 ? 2 : 0, n2 - (n6 < 0 ? n7 - n4 : n4), n3 - n5, 20);
    }

    private static void drawActor(q_0 q_02) throws Exception {
        Image image = BeastSkillFourCombat.sprite(phase, frame);
        BeastSkillFourCombat.drawImage(q_02, image, DH23Access.x(owner), DH23Access.ypos(owner), phase == 0 ? image.getWidth() / 2 : OX[phase][frame], phase == 0 ? image.getHeight() : OY[phase][frame], face);
    }

    private static void drawFx(q_0 q_02, int n2, long l2, int n3, int n4) throws Exception {
        if (l2 < 0L || l2 >= 400L) {
            return;
        }
        int n5 = Math.min(5, (int)(l2 * 15L / 1000L));
        BeastSkillFourCombat.drawImage(q_02, BeastSkillFourCombat.effect(n2, n5), n3, n4, FX_OX[n2][n5], FX_OY[n2][n5], face);
    }

    private static void drawDust(q_0 q_02, long l2) throws Exception {
        if (l2 < 0L || l2 >= 834L) {
            return;
        }
        int n2 = Math.min(9, (int)(l2 * 12L / 1000L));
        Image image = BeastSkillFourCombat.dust(n2);
        BeastSkillFourCombat.drawImage(q_02, image, jumpX - face * 14, jumpY, 80, 75, face);
        BeastSkillFourCombat.drawImage(q_02, image, jumpX + face * 14, jumpY, 80, 75, -face);
    }

    private static void drawGroundFx(q_0 q_02, long l2) throws Exception {
        if (impactAt < 0L) {
            return;
        }
        long l3 = l2 - impactAt;
        BeastSkillFourCombat.drawFx(q_02, 0, l3, groundSlashX, groundImpactY);
        for (int i = 0; i <= 160; i += 20) {
            long l4 = (long)i * 533L / 160L;
            BeastSkillFourCombat.drawFx(q_02, 1, l3 - l4, groundWaveX + face * i, groundImpactY);
        }
        if (hit && l3 >= 533L) {
            BeastSkillFourCombat.drawFx(q_02, 2, l3 - 533L, BeastSkillFourCombat.clampX(groundWaveX + face * 160), groundImpactY);
        }
    }

    private static void drawUpperFx(q_0 q_02, long l2) throws Exception {
        if (impactAt < 0L) {
            return;
        }
        long l3 = l2 - impactAt;
        BeastSkillFourCombat.drawFx(q_02, 3, l3, upperFxX, upperFxY);
        if (hit && hitAt >= 0L && l3 >= 75L) {
            BeastSkillFourCombat.drawFx(q_02, 3, l3 - 75L, DH23Access.x(victim) + face * 9, DH23Access.ypos(victim) - 26);
        }
    }

    public static synchronized void renderForeground(q_0 q_02) {
        if (phase != 3 || !BeastSkillFourCombat.valid() || q_02 == null) {
            return;
        }
        try {
            BeastSkillFourCombat.drawActor(q_02);
            BeastSkillFourCombat.drawUpperFx(q_02, System.currentTimeMillis());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean renderActive(Object object) {
        if (BeastControlPause.renderCurrent(object)) {
            return true;
        }
        if (!BeastSkillFourCombat.isActive()) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        BeastSkillFourCombat.update(l2);
        if (!BeastSkillFourCombat.isActive()) {
            return false;
        }
        try {
            q_0 q_02 = (q_0)object;
            if (phase == 2) {
                BeastSkillFourCombat.drawGroundFx(q_02, l2);
            }
            if (phase == 3) {
                BeastSkillFourCombat.drawDust(q_02, l2 - phaseAt);
            }
            BeastSkillFourCombat.drawActor(q_02);
            if (phase == 3) {
                BeastSkillFourCombat.drawUpperFx(q_02, l2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    static {
        phase = -1;
        impactAt = -1L;
        hitAt = -1L;
    }
}


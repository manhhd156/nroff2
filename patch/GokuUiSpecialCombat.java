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
import java.io.InputStream;
import javax.microedition.lcdui.Image;
import patch.DH23Access;
import patch.GokuMuiCombatStats;
import patch.GokuMuiContinueLife;
import patch.GokuUiBossBridge;
import patch.GokuUiCinematicBridge;
import patch.GokuUiFlight;
import patch.GokuUiLightCombat;
import patch.SpecialPatchHooks;

public final class GokuUiSpecialCombat {
    private static final String[] NAMES = new String[]{"CarregandoKi_Stage1", "CarregandoKi_Stage2", "CarregandoKi_Stage3", "Special_AcceleratingBattleSpirit_Pt1", "Special_AcceleratingBattleSpirit_Pt2", "Special_AcceleratingBattleSpirit_Pt3", "Special_AcceleratingBattleSpirit_Pt4", "Special_AcceleratingBattleSpirit_Pt5", "Special_AcceleratingBattleSpirit_Final"};
    private static final int[][] W = new int[][]{{56, 58, 55}, {125, 116, 140, 133}, {128, 93}, {29, 29, 31, 32, 30, 30, 38, 32, 30, 30, 30, 30, 30, 30, 30, 30, 148, 176}, {234, 232}, {234, 232}, {152, 166, 29, 31, 33, 43, 43}, {51, 51}, {51, 62, 57, 44, 38, 27}};
    private static final int[][] H = new int[][]{{75, 62, 79}, {91, 87, 86, 86}, {91, 79}, {43, 52, 56, 65, 53, 52, 63, 60, 57, 54, 55, 57, 55, 57, 55, 57, 158, 185}, {241, 241}, {243, 243}, {161, 172, 48, 31, 55, 45, 45}, {54, 48}, {40, 52, 54, 40, 40, 51}};
    private static final int[][] PX = new int[][]{{21, 28, 26}, {58, 49, 65, 65}, {58, 57}, {14, 14, 15, 16, 21, 21, 25, 22, 21, 21, 21, 21, 21, 21, 21, 21, 14, 14}, {14, 14}, {13, 13}, {13, 18, 16, 23, 18, 19, 19}, {21, 21}, {23, 31, 27, 19, 11, 10}};
    private static final int[][] PY = new int[][]{{74, 62, 79}, {91, 87, 86, 86}, {86, 79}, {43, 49, 52, 57, 53, 52, 63, 60, 57, 54, 55, 57, 55, 57, 55, 57, 49, 49}, {49, 49}, {47, 47}, {47, 47, 48, 31, 49, 45, 45}, {43, 38}, {39, 51, 53, 39, 40, 51}};
    private static final int[][] TICKS = new int[][]{{1, 1, 1}, {1, 1, 1, 1}, {1, 1}, {1, 1, 1, 1, 1, 3, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1}, {1, 1}, {1, 1, 1, 1, 1, 1, 1}, {1, 1}, {1, 1, 1, 5, 1, 1}};
    private static final int[] FPS = new int[]{12, 15, 10, 17, 17, 17, 17, 17, 17};
    private static final Image[][] CACHE = new Image[9][];
    private static final byte[][][] MASKS = new byte[9][][];
    private static final int[][] GRID_W = new int[9][];
    private static final int[][] GRID_H = new int[9][];
    private static c_0 boss;
    private static int stage;
    private static int frame;
    private static int face;
    private static long since;
    private static long nextBeamAt;
    private static boolean finalDamage;
    private static int startX;
    private static int startY;
    private static int airX;
    private static int airY;
    private static int groundX;
    private static int groundY;
    private static int lastGoalX;
    private static int lastGoalY;

    private GokuUiSpecialCombat() {
    }

    public static void resetOriginal() {
        boss = null;
        stage = -1;
        frame = 0;
        since = 0L;
        nextBeamAt = 0L;
        finalDamage = false;
    }

    public static void reset() {
        SpecialPatchHooks.reset();
    }

    public static boolean ownsTurnOriginal() {
        return stage >= 0 && boss != null;
    }

    public static boolean ownsTurn() {
        return SpecialPatchHooks.ownsTurn();
    }

    public static int phaseForTest() {
        return stage;
    }

    public static int frameForTest() {
        return frame;
    }

    public static void armOriginal(c_0 c_02, c_0 c_03, long l2) {
        if (c_02 == null || c_03 == null || DH23Access.hp(c_02) <= 0L || GokuMuiContinueLife.duringAttack(c_03) <= 0L) {
            return;
        }
        boss = c_02;
        stage = 0;
        frame = 0;
        since = l2;
        nextBeamAt = 0L;
        finalDamage = false;
        startX = DH23Access.x(c_02);
        startY = DH23Access.ypos(c_02);
        face = DH23Access.x(c_03) >= DH23Access.x(c_02) ? 1 : -1;
        airX = DH23Access.x(c_03) - face * 112;
        if (!GokuUiSpecialCombat.clearBody(airX, airY = DH23Access.ypos(c_03) - 110)) {
            airY = DH23Access.ypos(c_03) - 135;
        }
        groundX = startX;
        groundY = startY;
        lastGoalX = startX;
        lastGoalY = startY;
        GokuUiBossBridge.combatStop(l2);
    }

    public static void arm(c_0 c_02, c_0 c_03, long l2) {
        SpecialPatchHooks.arm(c_02, c_03, l2);
    }

    private static int clamp(int n2, int n3, int n4) {
        return Math.max(n3, Math.min(n4, n2));
    }

    private static boolean solid(int n2, int n3) {
        if (n2 < 0 || n3 < 0 || n2 >= ba.pM || n3 >= ba.pN) {
            return true;
        }
        try {
            return ba.c(n2, n3, 2);
        }
        catch (Throwable throwable) {
            return true;
        }
    }

    private static boolean clearBody(int n2, int n3) {
        for (int i = -8; i <= 8; i += 8) {
            for (int j = 4; j <= 60; j += 8) {
                if (!GokuUiSpecialCombat.solid(n2 + i, n3 - j)) continue;
                return false;
            }
        }
        return true;
    }

    private static int getFloor(int n2, int n3) {
        int n4 = GokuUiSpecialCombat.clamp(n3 - 80, 65, ba.pN - 2);
        int n5 = GokuUiSpecialCombat.clamp(n3 + 105, n4, ba.pN - 2);
        for (int i = n4; i <= n5; ++i) {
            if (!GokuUiSpecialCombat.solid(n2, i + 1) || GokuUiSpecialCombat.solid(n2, i) || !GokuUiSpecialCombat.clearBody(n2, i)) continue;
            return i;
        }
        return -1;
    }

    private static void planLanding(c_0 c_02) {
        int n2;
        int n3 = c_02 == null ? startX : DH23Access.x(c_02) - face * 25;
        int n4 = GokuUiSpecialCombat.getFloor(n3, n2 = c_02 == null ? startY : DH23Access.ypos(c_02));
        if (n4 < 0) {
            n3 = startX;
            n4 = GokuUiSpecialCombat.getFloor(n3, startY);
        }
        groundX = n3;
        groundY = n4 < 0 ? startY : n4;
        lastGoalX = groundX;
        lastGoalY = groundY;
    }

    private static void position(c_0 c_02, c_0 c_03) {
        int n2 = startX;
        int n3 = startY;
        if (stage > 2 && (stage != 3 || frame > 3)) {
            if (stage == 3 || stage == 4 || stage == 5 || stage == 6 && frame <= 2) {
                n2 = airX;
                n3 = airY;
            } else if (stage == 6) {
                int n4 = GokuUiSpecialCombat.clamp(frame - 2, 0, 4);
                n2 = airX + (groundX - airX) * n4 / 4;
                if (!GokuUiSpecialCombat.clearBody(n2, n3 = airY + (groundY - airY) * n4 / 4)) {
                    if (GokuUiSpecialCombat.clearBody(groundX, groundY)) {
                        n2 = groundX;
                        n3 = groundY;
                    } else {
                        n2 = lastGoalX;
                        n3 = lastGoalY;
                    }
                }
            } else {
                n2 = groundX;
                n3 = groundY;
            }
        }
        GokuUiBossBridge.put(c_02, n2, n3);
    }

    private static int totalTicks(int n2) {
        int n3 = 0;
        for (int n4 : TICKS[n2]) {
            n3 += n4;
        }
        return n3;
    }

    private static long duration(int n2) {
        if (n2 == 1) {
            return 2000L;
        }
        if (n2 == 5) {
            return 4000L;
        }
        return ((long)GokuUiSpecialCombat.totalTicks(n2) * 1000L + (long)FPS[n2] - 1L) / (long)FPS[n2];
    }

    private static int frameAt(int n2, long l2) {
        long l3 = l2 * (long)FPS[n2] / 1000L;
        if (n2 == 1 || n2 == 5) {
            l3 %= (long)GokuUiSpecialCombat.totalTicks(n2);
        }
        for (int i = 0; i < TICKS[n2].length; ++i) {
            if (l3 < (long)TICKS[n2][i]) {
                return i;
            }
            l3 -= (long)TICKS[n2][i];
        }
        return TICKS[n2].length - 1;
    }

    private static boolean beamFrame() {
        return stage == 3 && frame >= 16 || (stage == 4 || stage == 5 || stage == 6) && frame <= 1;
    }

    private static String resource(int n2, int n3, String string) {
        String string2 = NAMES[n2];
        return "/x1/gokuui_z/special/" + string2 + "_" + (n3 < 10 ? "0" : "") + n3 + string;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    private static byte[] beamMask(int n2, int n3) {
        byte[] byArray;
        InputStream inputStream;
        block30: {
            byte[] byArray2;
            int n4;
            int n5;
            block28: {
                byte[] byArray3;
                block29: {
                    int n6;
                    int n7;
                    block26: {
                        byte[] byArray4;
                        block27: {
                            block24: {
                                byte[] byArray5;
                                block25: {
                                    if (MASKS[n2] == null) {
                                        GokuUiSpecialCombat.MASKS[n2] = new byte[TICKS[n2].length][];
                                        GokuUiSpecialCombat.GRID_W[n2] = new int[TICKS[n2].length];
                                        GokuUiSpecialCombat.GRID_H[n2] = new int[TICKS[n2].length];
                                    }
                                    if (MASKS[n2][n3] != null) {
                                        return MASKS[n2][n3];
                                    }
                                    inputStream = null;
                                    inputStream = GokuUiSpecialCombat.class.getResourceAsStream(GokuUiSpecialCombat.resource(n2, n3, ".mask"));
                                    if (inputStream != null) break block24;
                                    byArray5 = null;
                                    if (inputStream == null) break block25;
                                    try {
                                        inputStream.close();
                                    }
                                    catch (Throwable throwable) {
                                        // empty catch block
                                    }
                                }
                                return byArray5;
                            }
                            int n8 = inputStream.read();
                            int n9 = inputStream.read();
                            int n10 = inputStream.read();
                            int n11 = inputStream.read();
                            n5 = n8 * 256 + n9;
                            n4 = n10 * 256 + n11;
                            if (n5 >= 1 && n4 >= 1 && n5 * n4 <= 9000) break block26;
                            byArray4 = null;
                            if (inputStream == null) break block27;
                            try {
                                inputStream.close();
                            }
                            catch (Throwable throwable) {
                                // empty catch block
                            }
                        }
                        return byArray4;
                    }
                    byArray2 = new byte[n5 * n4];
                    for (n6 = 0; n6 < byArray2.length && (n7 = inputStream.read(byArray2, n6, byArray2.length - n6)) > 0; n6 += n7) {
                    }
                    if (n6 == byArray2.length) break block28;
                    byArray3 = null;
                    if (inputStream == null) break block29;
                    try {
                        inputStream.close();
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                }
                return byArray3;
            }
            GokuUiSpecialCombat.MASKS[n2][n3] = byArray2;
            GokuUiSpecialCombat.GRID_W[n2][n3] = n5;
            GokuUiSpecialCombat.GRID_H[n2][n3] = n4;
            byArray = byArray2;
            if (inputStream == null) break block30;
            try {
                inputStream.close();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return byArray;
        catch (Throwable throwable) {
            try {
                byte[] byArray6 = null;
                return byArray6;
            }
            catch (Throwable throwable2) {
                throw throwable2;
            }
            finally {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    }
                    catch (Throwable throwable3) {}
                }
            }
        }
    }

    private static void hitBeam(c_0 c_02) {
        if (c_02 == null || DH23Access.hp(c_02) <= 0L) {
            return;
        }
        byte[] byArray = GokuUiSpecialCombat.beamMask(stage, frame);
        if (byArray == null) {
            return;
        }
        int n2 = W[stage][frame];
        int n3 = H[stage][frame];
        int n4 = PX[stage][frame];
        int n5 = PY[stage][frame];
        int n6 = face < 0 ? DH23Access.x(boss) - (n2 - n4) : DH23Access.x(boss) - n4;
        int n7 = DH23Access.ypos(boss) - n5;
        int n8 = GRID_W[stage][frame];
        int n9 = GRID_H[stage][frame];
        int n10 = DH23Access.x(c_02) - 9;
        int n11 = DH23Access.x(c_02) + 9;
        int n12 = DH23Access.ypos(c_02) - 41;
        int n13 = DH23Access.ypos(c_02) - 2;
        for (int i = n12; i <= n13; i += 4) {
            int n14 = i - n7;
            if (n14 < 0 || n14 >= n3) continue;
            for (int j = n10; j <= n11; j += 4) {
                int n15 = j - n6;
                if (face < 0) {
                    n15 = n2 - 1 - n15;
                }
                if (n15 < 0 || n15 >= n2) continue;
                int n16 = n15 >> 2;
                int n17 = n14 >> 2;
                if (n16 >= n8 || n17 >= n9 || byArray[n17 * n8 + n16] == 0) continue;
                try {
                    GokuMuiCombatStats.hit(c_02, 1L);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                return;
            }
        }
    }

    private static void finalHit(c_0 c_02) {
        if (finalDamage) {
            return;
        }
        finalDamage = true;
        if (c_02 == null || DH23Access.hp(c_02) <= 0L) {
            return;
        }
        if (Math.abs(DH23Access.x(c_02) - DH23Access.x(boss)) <= 36 && Math.abs(DH23Access.ypos(c_02) - DH23Access.ypos(boss)) <= 38) {
            try {
                GokuMuiCombatStats.hit(c_02, 1L);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static void cancel(c_0 c_02, long l2) {
        GokuUiSpecialCombat.reset();
        if (c_02 != null && !GokuUiLightCombat.groundReady(c_02)) {
            try {
                GokuUiFlight.forceGroundLightLanding(c_02, l2);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    public static void onMissingTargetOriginal(c_0 c_02, long l2) {
        if (GokuUiSpecialCombat.ownsTurn() && c_02 == boss) {
            GokuUiSpecialCombat.cancel(c_02, l2);
        }
    }

    public static void onMissingTarget(c_0 c_02, long l2) {
        SpecialPatchHooks.onMissingTarget((c_0)c_02, (long)l2);
    }

    public static boolean tickOriginal(c_0 c_02, c_0 c_03, long l2) {
        if (GokuUiCinematicBridge.special(l2)) {
            return true;
        }
        if (!GokuUiSpecialCombat.ownsTurn()) {
            return false;
        }
        if (c_02 != boss || c_02 == null || c_03 == null || DH23Access.hp(c_02) <= 0L || GokuMuiContinueLife.duringAttack(c_03) <= 0L) {
            GokuUiSpecialCombat.cancel(c_02, l2);
            return true;
        }
        int n2 = 0;
        while (l2 - since >= GokuUiSpecialCombat.duration(stage) && n2++ < 12) {
            if (stage == 8) {
                GokuUiSpecialCombat.finalHit(c_03);
                GokuUiSpecialCombat.cancelIfNotGrounded(c_02, l2);
                GokuUiSpecialCombat.reset();
                return true;
            }
            since += GokuUiSpecialCombat.duration(stage);
            frame = 0;
            if (++stage != 6) continue;
            GokuUiSpecialCombat.planLanding(c_03);
        }
        if (stage < 0) {
            return true;
        }
        frame = GokuUiSpecialCombat.frameAt(stage, Math.max(0L, l2 - since));
        if (stage == 6 && frame == 2) {
            GokuUiSpecialCombat.planLanding(c_03);
        }
        GokuUiSpecialCombat.position(c_02, c_03);
        if (GokuUiSpecialCombat.beamFrame() && (nextBeamAt == 0L || l2 >= nextBeamAt)) {
            GokuUiSpecialCombat.hitBeam(c_03);
            nextBeamAt = l2 + 500L;
        }
        if (stage == 8 && !finalDamage && l2 - since >= 118L) {
            GokuUiSpecialCombat.finalHit(c_03);
        }
        return true;
    }

    public static boolean tick(c_0 c_02, c_0 c_03, long l2) {
        return SpecialPatchHooks.tick(c_02, c_03, l2);
    }

    private static void cancelIfNotGrounded(c_0 c_02, long l2) {
        if (c_02 != null && !GokuUiLightCombat.groundReady(c_02)) {
            try {
                GokuUiFlight.forceGroundLightLanding(c_02, l2);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    public static boolean renderOriginal(c_0 c_02, q_0 q_02) {
        if (!GokuUiSpecialCombat.ownsTurn() || c_02 != boss || q_02 == null) {
            return false;
        }
        try {
            Image image;
            if (CACHE[stage] == null) {
                GokuUiSpecialCombat.CACHE[GokuUiSpecialCombat.stage] = new Image[W[stage].length];
            }
            if ((image = CACHE[stage][frame]) == null) {
                GokuUiSpecialCombat.CACHE[GokuUiSpecialCombat.stage][GokuUiSpecialCombat.frame] = image = Image.createImage((String)GokuUiSpecialCombat.resource(stage, frame, ".png"));
            }
            int n2 = W[stage][frame];
            int n3 = H[stage][frame];
            int n4 = PX[stage][frame];
            int n5 = PY[stage][frame];
            int n6 = DH23Access.x(c_02) - (face < 0 ? n2 - n4 : n4);
            int n7 = DH23Access.ypos(c_02) - n5;
            q_02.a(image, 0, 0, n2, n3, face < 0 ? 2 : 0, n6, n7, 20);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static boolean render(c_0 c_02, q_0 q_02) {
        return SpecialPatchHooks.render(c_02, q_02);
    }

    static {
        stage = -1;
    }
}


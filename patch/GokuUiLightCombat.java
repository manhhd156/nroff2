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
import patch.DH23Access;
import patch.GokuMuiCombatStats;
import patch.GokuMuiContinueLife;
import patch.GokuUiBossBridge;
import patch.GokuUiComboFlow;
import patch.GokuUiEffectLayer;
import patch.GokuUiFlight;
import patch.GokuUiGroundReaction;
import patch.GokuUiHeavyCombat;
import patch.GokuUiMediumCombat;
import patch.GokuUiStuckRecovery;
import patch.GokuUiUltimateCombat;
import patch.GokuUiZIntro;

public final class GokuUiLightCombat {
    private static final int FPS = 17;
    private static final int OFF = -1;
    private static final String[] NAME = new String[]{"Attack_Light_1", "Attack_Light_2", "Attack_Light_3", "Attack_Light_Agachado"};
    private static final int[][] W = new int[][]{{33, 45, 35}, {35, 30, 34, 34, 36, 34}, {41, 37, 30, 30, 29, 28, 34, 42, 37, 36, 59, 47, 32}, {31, 39, 38}};
    private static final int[][] H = new int[][]{{56, 54, 54}, {54, 55, 45, 45, 62, 49}, {51, 53, 53, 54, 53, 53, 53, 49, 43, 51, 48, 46, 51}, {44, 44, 41}};
    private static final int[][] PX = new int[][]{{14, 25, 14}, {14, 15, 15, 15, 15, 13}, {21, 16, 20, 18, 18, 7, 13, 9, 24, 23, 31, 18, 13}, {16, 16, 16}};
    private static final int[][] PY = new int[][]{{56, 54, 54}, {54, 55, 45, 45, 62, 49}, {51, 53, 53, 54, 53, 53, 53, 49, 43, 51, 56, 54, 53}, {44, 44, 41}};
    private static final int[][] TICKS = new int[][]{{1, 1, 1}, {1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 5, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 1}};
    private static final Image[][] CACHE = new Image[][]{new Image[3], new Image[6], new Image[13], new Image[3]};
    private static c_0 currentBoss;
    private static int kind;
    private static int frame;
    private static int lastProcessedFrame;
    private static int face;
    private static int cycle;
    private static long startedAt;
    private static long nextAttackAt;
    private static int startX;
    private static int startY;
    private static int goalX;
    private static int goalY;
    private static int topX;
    private static int topY;
    private static boolean foundFloor;
    private static int groundY;
    private static int lastFrameX;
    private static int lastFrameY;

    private GokuUiLightCombat() {
    }

    public static void resetOriginal() {
        currentBoss = null;
        kind = -1;
        frame = 0;
        lastProcessedFrame = -1;
        startedAt = 0L;
        nextAttackAt = 0L;
        cycle = 0;
    }

    private static int abs(int n2) {
        return n2 < 0 ? -n2 : n2;
    }

    private static int clamp(int n2, int n3, int n4) {
        return n2 < n3 ? n3 : (n2 > n4 ? n4 : n2);
    }

    private static int interpolate(int n2, int n3, int n4, int n5) {
        return n2 + (n3 - n2) * n4 / n5;
    }

    private static boolean solid(int n2, int n3) {
        try {
            if (n2 < 0 || n3 < 0 || n2 >= ba.pM || n3 >= ba.pN) {
                return true;
            }
            return ba.c(n2, n3, 2);
        }
        catch (Throwable throwable) {
            return true;
        }
    }

    private static boolean clearBody(int n2, int n3) {
        for (int i = -8; i <= 8; i += 8) {
            for (int j = 4; j <= 60; j += 8) {
                if (!GokuUiLightCombat.solid(n2 + i, n3 - j)) continue;
                return false;
            }
        }
        return true;
    }

    private static int floorY(int n2, int n3) {
        int n4 = GokuUiLightCombat.clamp(n3 - 70, 70, ba.pN - 2);
        int n5 = GokuUiLightCombat.clamp(n3 + 96, n4, ba.pN - 2);
        for (int i = n4; i <= n5; ++i) {
            if (!GokuUiLightCombat.solid(n2, i + 1) || GokuUiLightCombat.solid(n2, i) || !GokuUiLightCombat.clearBody(n2, i)) continue;
            return i;
        }
        return -1;
    }

    private static void place(c_0 c_02, int n2, int n3) {
        GokuUiBossBridge.put(c_02, n2, n3);
        lastFrameX = n2;
        lastFrameY = n3;
    }

    private static int frameAt(long l2) {
        long l3 = 0L;
        for (int i = 0; i < TICKS[kind].length; ++i) {
            if (l2 * 17L >= (l3 += 1000L * (long)TICKS[kind][i])) continue;
            return i;
        }
        return TICKS[kind].length;
    }

    private static boolean near(c_0 c_02, c_0 c_03, int n2, int n3) {
        if (kind == 3) {
            n2 = 32;
            n3 = 28;
        }
        if (kind == 0) {
            n2 = 32;
            n3 = 30;
        }
        return GokuUiLightCombat.abs(c_02.var_int_p - c_03.var_int_p) <= n2 && GokuUiLightCombat.abs(c_02.var_int_q - c_03.var_int_q) <= n3;
    }

    private static void damageAtFrameEnd(c_0 c_02, int n2) {
        int n3;
        boolean bl2;
        if (c_02 == null || DH23Access.hp(c_02) <= 0L) {
            return;
        }
        boolean bl3 = bl2 = kind == 0 && n2 == 1 || kind == 1 && n2 == 5 || kind == 2 && n2 != 9 && n2 != 10 && n2 == 11 || kind == 3 && n2 == 2;
        if (!bl2) {
            return;
        }
        int n4 = kind == 1 ? 52 : (kind == 2 ? 60 : 66);
        int n5 = n3 = kind == 2 ? 100 : 67;
        if (GokuUiLightCombat.near(currentBoss, c_02, n4, n3)) {
            try {
                GokuMuiCombatStats.hit(c_02, 1L);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static void start(c_0 c_02, c_0 c_03, long l2) {
        GokuUiBossBridge.combatStop(l2);
        kind = cycle % 4;
        frame = 0;
        lastProcessedFrame = -1;
        startedAt = l2;
        startX = c_02.var_int_p;
        startY = c_02.var_int_q;
        face = c_03.var_int_p >= c_02.var_int_p ? 1 : -1;
        goalX = c_03.var_int_p;
        goalY = c_03.var_int_q;
        topX = goalX - face * 58;
        topY = goalY - 49;
        groundY = startY;
        foundFloor = false;
    }

    private static void updatePosition(c_0 c_02, c_0 c_03, int n2) {
        GokuUiEffectLayer.lightGround(c_02, kind, n2);
        if (kind == 0 || kind == 3) {
            GokuUiLightCombat.place(c_02, startX, startY);
            return;
        }
        if (kind == 1) {
            if (n2 <= 3) {
                topX = c_03.var_int_p - face * 58;
                topY = c_03.var_int_q - 49;
                if (n2 <= 1) {
                    GokuUiLightCombat.place(c_02, startX, startY);
                } else {
                    GokuUiLightCombat.place(c_02, topX, topY);
                }
            } else {
                int n3 = c_03.var_int_p - face * 17;
                int n4 = c_03.var_int_q - 4;
                if (n2 == 4) {
                    GokuUiLightCombat.place(c_02, GokuUiLightCombat.interpolate(topX, n3, 1, 2), GokuUiLightCombat.interpolate(topY, n4, 1, 2));
                } else {
                    GokuUiLightCombat.place(c_02, n3, n4);
                }
            }
            return;
        }
        if (kind == 2) {
            if (n2 <= 8) {
                topX = c_03.var_int_p - face * 32;
                topY = c_03.var_int_q - 92;
                GokuUiLightCombat.place(c_02, GokuUiLightCombat.interpolate(startX, topX, n2 + 1, 9), GokuUiLightCombat.interpolate(startY, topY, n2 + 1, 9));
            } else if (n2 <= 11) {
                int n5 = c_03.var_int_p - face * 19;
                int n6 = c_03.var_int_q - 6;
                GokuUiLightCombat.place(c_02, GokuUiLightCombat.interpolate(topX, n5, n2 - 8, 3), GokuUiLightCombat.interpolate(topY, n6, n2 - 8, 3));
            } else {
                int n7 = c_03.var_int_p - face * 21;
                if (!foundFloor) {
                    int n8 = GokuUiLightCombat.floorY(n7, c_03.var_int_q);
                    groundY = n8 >= 0 ? n8 : startY;
                    foundFloor = true;
                }
                GokuUiLightCombat.place(c_02, n7, groundY);
            }
        }
        GokuUiStuckRecovery.correctLight3Landing(c_02, c_03, n2);
    }

    private static boolean tickCore(c_0 c_02, c_0 c_03, long l2) {
        if (c_02 == null || c_03 == null || c_02 == c_03) {
            return false;
        }
        if (currentBoss != c_02) {
            GokuUiLightCombat.reset();
            currentBoss = c_02;
        }
        if (kind == -1) {
            if (l2 < nextAttackAt) {
                return false;
            }
            if (GokuUiFlight.modeForTest() != 0 || !GokuUiBossBridge.canLightAttack()) {
                return false;
            }
            if (GokuUiZIntro.isLocked() || !GokuUiZIntro.introCompleted()) {
                return false;
            }
            if (DH23Access.hp(c_02) <= 0L || DH23Access.hp(c_03) <= 0L) {
                return false;
            }
            if (!GokuUiLightCombat.near(c_02, c_03, 22, 24)) {
                return false;
            }
            if (GokuUiLightCombat.abs(c_02.var_int_p - c_03.var_int_p) > 22) {
                return false;
            }
            GokuUiLightCombat.start(c_02, c_03, l2);
        }
        if (DH23Access.hp(c_02) <= 0L || GokuMuiContinueLife.duringAttack(c_03) <= 0L) {
            kind = -1;
            nextAttackAt = l2 + 500L;
            return false;
        }
        int n2 = GokuUiLightCombat.frameAt(l2 - startedAt);
        int n3 = TICKS[kind].length;
        int n4 = lastProcessedFrame + 1;
        while (n4 < n2 && n4 < n3) {
            GokuUiLightCombat.updatePosition(c_02, c_03, n4);
            GokuUiLightCombat.damageAtFrameEnd(c_03, n4);
            lastProcessedFrame = n4++;
        }
        if (n2 >= n3) {
            if (kind == 1) {
                GokuUiLightCombat.place(c_02, c_03.var_int_p - face * 17, c_03.var_int_q - 4);
            } else if (kind == 2) {
                GokuUiLightCombat.updatePosition(c_02, c_03, 12);
            }
            if (kind == 3 && !GokuUiStuckRecovery.ensureGroundAfterCombo(c_02, c_03)) {
                GokuUiFlight.forceGroundLightLanding(c_02, l2);
            }
            kind = -1;
            frame = 0;
            nextAttackAt = l2 + 0L;
            return true;
        }
        frame = n2;
        GokuUiLightCombat.updatePosition(c_02, c_03, frame);
        return true;
    }

    public static boolean renderOriginal(c_0 c_02, q_0 q_02) {
        if (kind == -1 || c_02 == null || q_02 == null || currentBoss != c_02) {
            return false;
        }
        try {
            int n2 = GokuUiLightCombat.clamp(frame, 0, TICKS[kind].length - 1);
            Image image = CACHE[kind][n2];
            if (image == null) {
                String string = "/x1/gokuui_z/light/" + NAME[kind] + "_" + (n2 < 10 ? "0" : "") + n2 + ".png";
                GokuUiLightCombat.CACHE[GokuUiLightCombat.kind][n2] = image = Image.createImage((String)string);
            }
            int n3 = W[kind][n2];
            int n4 = H[kind][n2];
            int n5 = PX[kind][n2];
            int n6 = PY[kind][n2];
            int n7 = c_02.var_int_p - (face < 0 ? n3 - n5 : n5);
            int n8 = c_02.var_int_q - n6;
            q_02.a(image, 0, 0, n3, n4, face < 0 ? 2 : 0, n7, n8, 20);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static int activeKindForTest() {
        return kind;
    }

    public static int currentFrameForTest() {
        return frame;
    }

    static {
        kind = -1;
        face = 1;
    }

    public static boolean groundReady(c_0 c_02) {
        if (c_02 == null) {
            return false;
        }
        int n2 = GokuUiLightCombat.floorY(c_02.var_int_p, c_02.var_int_q);
        if (n2 < 0) {
            return false;
        }
        return Math.abs(n2 - c_02.var_int_q) <= 1;
    }

    public static boolean tickOriginal(c_0 c_02, c_0 c_03, long l2) {
        if (c_02 == null || c_03 == null || c_02 == c_03) {
            return false;
        }
        if (currentBoss != c_02) {
            GokuUiLightCombat.reset();
        }
        if (kind >= 0) {
            if (DH23Access.hp(c_02) <= 0L || GokuMuiContinueLife.duringAttack(c_03) <= 0L) {
                kind = -1;
                frame = 0;
                lastProcessedFrame = -1;
                nextAttackAt = l2 + 500L;
                cycle = 0;
                if (!GokuUiLightCombat.groundReady(c_02)) {
                    GokuUiFlight.forceGroundLightLanding(c_02, l2);
                }
                return true;
            }
        } else if (!GokuUiLightCombat.groundReady(c_02)) {
            return false;
        }
        boolean bl2 = kind > -1;
        boolean bl3 = GokuUiLightCombat.tickCore(c_02, c_03, l2);
        if (bl2 && kind < 0 && bl3) {
            cycle = (cycle + 1) % 4;
            if (!GokuUiLightCombat.groundReady(c_02)) {
                GokuUiFlight.forceGroundLightLanding(c_02, l2);
            }
        }
        return bl3;
    }

    public static void onMissingTargetOriginal(c_0 c_02, long l2) {
        if (c_02 != null && currentBoss == c_02 && kind >= 0) {
            kind = -1;
            frame = 0;
            lastProcessedFrame = -1;
            cycle = 0;
            nextAttackAt = l2 + 500L;
            if (!GokuUiLightCombat.groundReady(c_02)) {
                GokuUiFlight.forceGroundLightLanding(c_02, l2);
            }
        }
    }

    public static boolean tickWithMedium(c_0 c_02, c_0 c_03, long l2) {
        if (GokuUiMediumCombat.ownsTurn()) {
            return GokuUiMediumCombat.tick(c_02, c_03, l2);
        }
        int n2 = kind;
        boolean bl2 = GokuUiLightCombat.tickOriginal(c_02, c_03, l2);
        if (n2 == 3 && bl2 && kind == -1 && cycle == 0) {
            GokuUiMediumCombat.arm(c_02, c_03, l2);
        }
        return bl2;
    }

    public static boolean renderWithMedium(c_0 c_02, q_0 q_02) {
        if (GokuUiMediumCombat.render(c_02, q_02)) {
            return true;
        }
        return GokuUiLightCombat.renderOriginal(c_02, q_02);
    }

    public static void resetWithMedium() {
        GokuUiMediumCombat.reset();
        GokuUiLightCombat.resetOriginal();
    }

    public static void onMissingTargetWithMedium(c_0 c_02, long l2) {
        GokuUiMediumCombat.onMissingTarget(c_02, l2);
        GokuUiLightCombat.onMissingTargetOriginal(c_02, l2);
    }

    public static boolean tick(c_0 c_02, c_0 c_03, long l2) {
        return GokuUiComboFlow.tick(c_02, c_03, l2);
    }

    public static boolean render(c_0 c_02, q_0 q_02) {
        if (GokuUiGroundReaction.render(c_02, q_02)) {
            return true;
        }
        if (GokuUiUltimateCombat.render(c_02, q_02)) {
            return true;
        }
        if (GokuUiHeavyCombat.render(c_02, q_02)) {
            GokuUiEffectLayer.render(q_02);
            return true;
        }
        boolean bl2 = GokuUiLightCombat.renderWithMedium(c_02, q_02);
        GokuUiEffectLayer.render(q_02);
        return bl2;
    }

    public static void reset() {
        GokuUiGroundReaction.reset();
        GokuUiUltimateCombat.reset();
        GokuUiHeavyCombat.reset();
        GokuUiLightCombat.resetWithMedium();
    }

    public static void onMissingTarget(c_0 c_02, long l2) {
        GokuUiUltimateCombat.reset();
        GokuUiHeavyCombat.onMissingTarget(c_02, l2);
        GokuUiLightCombat.onMissingTargetWithMedium(c_02, l2);
    }

    public static void groundReactionShift(long l2) {
        if (kind >= 0) {
            if (startedAt > 0L) {
                startedAt += l2;
            }
            if (nextAttackAt > 0L) {
                nextAttackAt += l2;
            }
        }
    }
}


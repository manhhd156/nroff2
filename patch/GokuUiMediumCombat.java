/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.c_0;
import a.q_0;
import javax.microedition.lcdui.Image;
import patch.DH23Access;
import patch.GokuMuiCombatStats;
import patch.GokuMuiContinueLife;
import patch.GokuUiBossBridge;
import patch.GokuUiFlight;
import patch.GokuUiLightCombat;
import patch.GokuUiZIntro;

public final class GokuUiMediumCombat {
    private static final String[] NAMES = new String[]{"Attack_Medium", "Attack_Medium_Agachado"};
    private static final int[][] W = new int[][]{{30, 49, 45, 38, 38, 30, 51, 43}, {39, 60, 48, 34, 30}};
    private static final int[][] H = new int[][]{{53, 52, 51, 50, 49, 53, 44, 44}, {43, 35, 33, 36, 39}};
    private static final int[][] PX = new int[][]{{17, 23, 19, 26, 17, 20, 30, 22}, {22, 35, 26, 24, 16}};
    private static final int[][] PY = new int[][]{{53, 52, 51, 50, 49, 53, 44, 44}, {43, 35, 33, 36, 39}};
    private static final Image[][] CACHE = new Image[][]{new Image[8], new Image[5]};
    private static c_0 currentBoss;
    private static boolean reserved;
    private static int move;
    private static int frame;
    private static int lastProcessed;
    private static int face;
    private static long startedAt;
    private static long readyAt;
    private static int lockX;
    private static int lockY;

    private GokuUiMediumCombat() {
    }

    public static void reset() {
        currentBoss = null;
        reserved = false;
        move = -1;
        frame = 0;
        lastProcessed = -1;
        startedAt = 0L;
        readyAt = 0L;
    }

    public static boolean ownsTurn() {
        return reserved;
    }

    public static void arm(c_0 c_02, c_0 c_03, long l2) {
        if (c_02 == null || c_03 == null || reserved || DH23Access.hp(c_02) <= 0L || GokuMuiContinueLife.duringAttack(c_03) <= 0L) {
            return;
        }
        currentBoss = c_02;
        reserved = true;
        move = -1;
        frame = 0;
        lastProcessed = -1;
        readyAt = l2 + 0L;
    }

    private static int abs(int n2) {
        return n2 < 0 ? -n2 : n2;
    }

    private static boolean close(c_0 c_02, c_0 c_03, int n2, int n3) {
        return GokuUiMediumCombat.abs(c_02.var_int_p - c_03.var_int_p) <= n2 && GokuUiMediumCombat.abs(c_02.var_int_q - c_03.var_int_q) <= n3;
    }

    private static void cancel(c_0 c_02, long l2) {
        GokuUiMediumCombat.reset();
        if (c_02 != null && !GokuUiLightCombat.groundReady(c_02)) {
            GokuUiFlight.forceGroundLightLanding(c_02, l2);
        }
    }

    public static void onMissingTarget(c_0 c_02, long l2) {
        if (reserved && currentBoss == c_02) {
            GokuUiMediumCombat.cancel(c_02, l2);
        }
    }

    private static void begin(c_0 c_02, c_0 c_03, long l2, int n2) {
        GokuUiBossBridge.combatStop(l2);
        move = n2;
        frame = 0;
        lastProcessed = -1;
        startedAt = l2;
        face = c_03.var_int_p >= c_02.var_int_p ? 1 : -1;
        lockX = c_02.var_int_p;
        lockY = c_02.var_int_q;
    }

    private static void hit(c_0 c_02, c_0 c_03, int n2) {
        int n3;
        boolean bl2;
        boolean bl3 = bl2 = move == 0 && (n2 == 2 || n2 == 7) || move == 1 && n2 == 2;
        if (!bl2 || c_02 == null || c_03 == null || DH23Access.hp(c_03) <= 0L) {
            return;
        }
        int n4 = move == 0 ? 36 : 32;
        int n5 = n3 = move == 0 ? 30 : 28;
        if (GokuUiMediumCombat.close(c_02, c_03, n4, n3)) {
            try {
                GokuMuiCombatStats.hit(c_03, 1L);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    public static boolean tick(c_0 c_02, c_0 c_03, long l2) {
        int n2;
        int n3;
        if (GokuMuiContinueLife.waitMedium(c_03)) {
            return true;
        }
        if (!reserved) {
            return false;
        }
        if (c_02 == null || c_03 == null || currentBoss != c_02 || DH23Access.hp(c_02) <= 0L || GokuMuiContinueLife.duringAttack(c_03) <= 0L) {
            GokuUiMediumCombat.cancel(c_02, l2);
            return true;
        }
        if (move < 0) {
            if (l2 < readyAt) {
                return false;
            }
            if (GokuUiFlight.modeForTest() != 0) {
                GokuUiMediumCombat.cancel(c_02, l2);
                return false;
            }
            if (!GokuUiLightCombat.groundReady(c_02)) {
                GokuUiMediumCombat.cancel(c_02, l2);
                return false;
            }
            if (!GokuUiBossBridge.canLightAttack() || GokuUiZIntro.isLocked() || !GokuUiZIntro.introCompleted()) {
                return false;
            }
            if (!GokuUiMediumCombat.close(c_02, c_03, 22, 24)) {
                return false;
            }
            GokuUiMediumCombat.begin(c_02, c_03, l2, 0);
        }
        if (GokuUiFlight.modeForTest() != 0 || !GokuUiLightCombat.groundReady(c_02)) {
            GokuUiMediumCombat.cancel(c_02, l2);
            return true;
        }
        int n4 = W[move].length;
        long l3 = l2 - startedAt;
        if (l3 < 0L) {
            l3 = 0L;
        }
        if ((n3 = (n2 = (int)(l3 * 17L / 1000L)) - 1) >= n4) {
            n3 = n4 - 1;
        }
        int n5 = lastProcessed + 1;
        while (n5 <= n3) {
            GokuUiBossBridge.put(c_02, lockX, lockY);
            GokuUiMediumCombat.hit(c_02, c_03, n5);
            lastProcessed = n5++;
        }
        if (n2 >= n4) {
            GokuUiBossBridge.put(c_02, lockX, lockY);
            if (move == 0) {
                GokuUiMediumCombat.begin(c_02, c_03, l2, 1);
                return true;
            }
            GokuUiMediumCombat.reset();
            return true;
        }
        frame = n2;
        GokuUiBossBridge.put(c_02, lockX, lockY);
        return true;
    }

    public static boolean render(c_0 c_02, q_0 q_02) {
        if (!reserved || move < 0 || currentBoss != c_02 || c_02 == null || q_02 == null) {
            return false;
        }
        try {
            Image image;
            int n2 = frame;
            if (n2 < 0) {
                n2 = 0;
            }
            if (n2 >= W[move].length) {
                n2 = W[move].length - 1;
            }
            if ((image = CACHE[move][n2]) == null) {
                String string = "/x1/gokuui_z/medium/" + NAMES[move] + "_" + (n2 < 10 ? "0" : "") + n2 + ".png";
                GokuUiMediumCombat.CACHE[GokuUiMediumCombat.move][n2] = image = Image.createImage((String)string);
            }
            int n3 = W[move][n2];
            int n4 = H[move][n2];
            int n5 = c_02.var_int_p - (face < 0 ? n3 - PX[move][n2] : PX[move][n2]);
            int n6 = c_02.var_int_q - PY[move][n2];
            q_02.a(image, 0, 0, n3, n4, face < 0 ? 2 : 0, n5, n6, 20);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static int activeMoveForTest() {
        return move;
    }

    public static int currentFrameForTest() {
        return frame;
    }

    static {
        move = -1;
        lastProcessed = -1;
        face = 1;
    }

    public static void groundReactionShift(long l2) {
        if (move >= 0) {
            if (startedAt > 0L) {
                startedAt += l2;
            }
            if (readyAt > 0L) {
                readyAt += l2;
            }
        }
    }
}


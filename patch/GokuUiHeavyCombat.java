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
import patch.GokuUiEffectLayer;
import patch.GokuUiFlight;
import patch.GokuUiLightCombat;
import patch.GokuUiSpecialCombat;
import patch.GokuUiZIntro;

public final class GokuUiHeavyCombat {
    private static final String[] NAMES = new String[]{"Attack_Heavy", "Attack_Heavy_Agachado"};
    private static final int[][] W = new int[][]{{43, 40, 43, 45, 44, 38, 38, 34}, {29, 34, 51, 51, 53, 52, 45, 33, 43}};
    private static final int[][] H = new int[][]{{47, 46, 46, 67, 73, 49, 49, 48}, {43, 39, 44, 42, 43, 44, 44, 55, 45}};
    private static final int[][] PX = new int[][]{{18, 20, 17, 17, 17, 17, 17, 15}, {14, 23, 18, 18, 23, 28, 28, 18, 25}};
    private static final int[][] PY = new int[][]{{47, 46, 46, 63, 69, 49, 49, 48}, {43, 39, 42, 42, 43, 44, 44, 55, 45}};
    private static final int[][] TICKS = new int[][]{{1, 3, 1, 1, 1, 1, 5, 1}, {1, 1, 1, 3, 1, 1, 3, 1, 1}};
    private static final Image[][] CACHE = new Image[][]{new Image[8], new Image[9]};
    private static c_0 currentBoss;
    private static boolean reserved;
    private static int move;
    private static int frame;
    private static int lastProcessed;
    private static int face;
    private static int lockX;
    private static int lockY;
    private static long startedAt;
    private static long readyAt;

    private GokuUiHeavyCombat() {
    }

    public static void reset() {
        GokuUiSpecialCombat.reset();
        currentBoss = null;
        reserved = false;
        move = -1;
        frame = 0;
        lastProcessed = -1;
        startedAt = 0L;
        readyAt = 0L;
    }

    public static boolean ownsTurn() {
        if (GokuUiSpecialCombat.ownsTurn()) {
            return true;
        }
        return reserved;
    }

    public static int activeMoveForTest() {
        return move;
    }

    public static int currentFrameForTest() {
        return frame;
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
        return GokuUiHeavyCombat.abs(c_02.var_int_p - c_03.var_int_p) <= n2 && GokuUiHeavyCombat.abs(c_02.var_int_q - c_03.var_int_q) <= n3;
    }

    private static void cancel(c_0 c_02, long l2) {
        GokuUiHeavyCombat.reset();
        if (c_02 != null && !GokuUiLightCombat.groundReady(c_02)) {
            GokuUiFlight.forceGroundLightLanding(c_02, l2);
        }
    }

    public static void onMissingTarget(c_0 c_02, long l2) {
        GokuUiSpecialCombat.onMissingTarget(c_02, l2);
        if (reserved && currentBoss == c_02) {
            GokuUiHeavyCombat.cancel(c_02, l2);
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
        boolean bl2;
        GokuUiEffectLayer.heavyGround(c_02, move, n2);
        boolean bl3 = bl2 = move == 0 && (n2 == 2 || n2 == 3 || n2 == 4) || move == 1 && (n2 == 3 || n2 == 6);
        if (!bl2 || c_02 == null || c_03 == null || DH23Access.hp(c_03) <= 0L) {
            return;
        }
        if (GokuUiHeavyCombat.close(c_02, c_03, 34, 30)) {
            try {
                GokuMuiCombatStats.hit(c_03, 1L);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static int totalTicks(int[] nArray) {
        int n2 = 0;
        for (int i = 0; i < nArray.length; ++i) {
            n2 += nArray[i];
        }
        return n2;
    }

    public static boolean tick(c_0 c_02, c_0 c_03, long l2) {
        if (GokuMuiContinueLife.waitHeavy(c_03)) {
            return true;
        }
        if (GokuUiSpecialCombat.ownsTurn()) {
            return GokuUiSpecialCombat.tick(c_02, c_03, l2);
        }
        if (!reserved) {
            return false;
        }
        if (c_02 == null || c_03 == null || currentBoss != c_02 || DH23Access.hp(c_02) <= 0L || GokuMuiContinueLife.duringAttack(c_03) <= 0L) {
            GokuUiHeavyCombat.cancel(c_02, l2);
            return true;
        }
        if (move < 0) {
            if (l2 < readyAt) {
                return false;
            }
            if (GokuUiFlight.modeForTest() != 0 || !GokuUiLightCombat.groundReady(c_02)) {
                GokuUiHeavyCombat.cancel(c_02, l2);
                return true;
            }
            if (!GokuUiBossBridge.canLightAttack() || GokuUiZIntro.isLocked() || !GokuUiZIntro.introCompleted()) {
                return false;
            }
            if (!GokuUiHeavyCombat.close(c_02, c_03, 22, 24)) {
                return false;
            }
            GokuUiHeavyCombat.begin(c_02, c_03, l2, 0);
        }
        if (GokuUiFlight.modeForTest() != 0 || !GokuUiLightCombat.groundReady(c_02)) {
            GokuUiHeavyCombat.cancel(c_02, l2);
            return true;
        }
        long l3 = l2 - startedAt;
        if (l3 < 0L) {
            l3 = 0L;
        }
        long l4 = l3 * 17L / 1000L;
        int[] nArray = TICKS[move];
        int n2 = nArray.length;
        int n3 = GokuUiHeavyCombat.totalTicks(nArray);
        long l5 = 0L;
        int n4 = n2;
        for (int i = 0; i < n2; ++i) {
            if (lastProcessed < i && l4 >= (l5 += (long)nArray[i])) {
                GokuUiBossBridge.put(c_02, lockX, lockY);
                GokuUiHeavyCombat.hit(c_02, c_03, i);
                lastProcessed = i;
            }
            if (n4 != n2 || l4 >= l5) continue;
            n4 = i;
        }
        if (l4 >= (long)n3) {
            GokuUiBossBridge.put(c_02, lockX, lockY);
            if (move == 0) {
                GokuUiHeavyCombat.begin(c_02, c_03, l2, 1);
                return true;
            }
            GokuUiHeavyCombat.reset();
            GokuUiSpecialCombat.arm(c_02, c_03, l2);
            return true;
        }
        frame = n4;
        GokuUiBossBridge.put(c_02, lockX, lockY);
        return true;
    }

    public static boolean render(c_0 c_02, q_0 q_02) {
        boolean bl2;
        if (GokuUiSpecialCombat.render(c_02, q_02)) {
            GokuUiEffectLayer.render(q_02);
            return true;
        }
        if (!reserved || move < 0 || currentBoss != c_02 || c_02 == null || q_02 == null) {
            GokuUiEffectLayer.render(q_02);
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
                String string = "/x1/gokuui_z/heavy/" + NAMES[move] + "_" + (n2 < 10 ? "0" : "") + n2 + ".png";
                GokuUiHeavyCombat.CACHE[GokuUiHeavyCombat.move][n2] = image = Image.createImage((String)string);
            }
            int n3 = W[move][n2];
            int n4 = H[move][n2];
            int n5 = c_02.var_int_p - (face < 0 ? n3 - PX[move][n2] : PX[move][n2]);
            int n6 = c_02.var_int_q - PY[move][n2];
            q_02.a(image, 0, 0, n3, n4, face < 0 ? 2 : 0, n5, n6, 20);
            bl2 = true;
        }
        catch (Throwable throwable) {
            GokuUiEffectLayer.render(q_02);
            return false;
        }
        GokuUiEffectLayer.render(q_02);
        return bl2;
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


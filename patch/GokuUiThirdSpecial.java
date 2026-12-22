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
import patch.GokuUiEffectLayer;
import patch.GokuUiFlight;
import patch.GokuUiLightCombat;

public final class GokuUiThirdSpecial {
    private static final int[][] W = new int[][]{{27, 27, 37, 39, 44, 48, 54, 54, 54, 100, 107, 102, 102, 97, 119, 28}, {27, 27, 23, 16}, {27, 30, 31, 31, 32, 227, 370, 369}, {370, 369}, {367, 363}};
    private static final int[][] H = new int[][]{{55, 51, 45, 46, 47, 49, 54, 54, 54, 92, 92, 92, 94, 105, 112, 56}, {56, 56, 71, 60}, {56, 54, 54, 54, 54, 51, 51, 51}, {51, 51}, {51, 56}};
    private static final int[][] PX = new int[][]{{13, 10, 14, 16, 21, 23, 25, 25, 25, 45, 54, 51, 46, 50, 58, 14}, {14, 14, 12, 8}, {13, 13, 14, 14, 14, 14, 13, 14}, {13, 14}, {13, 13}};
    private static final int[][] PY = new int[][]{{55, 51, 45, 45, 45, 46, 50, 50, 50, 90, 90, 90, 91, 102, 108, 56}, {56, 56, 71, 60}, {56, 54, 54, 54, 54, 51, 51, 51}, {51, 51}, {51, 56}};
    private static final int[][] TICKS = new int[][]{{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1}, {1, 1}, {1, 1}};
    private static final int[] FPS = new int[]{20, 18, 18, 18, 18};
    private static final String[] NAMES = new String[]{"Special_RisingHeat", "tele_prespecial", "Special_Pt1", "Special_Pt2_Acertou", "Special_Final"};
    private static final Image[][] CACHE = new Image[][]{new Image[16], new Image[4], new Image[8], new Image[2], new Image[2]};
    private static final byte[][][] HIT_MASK = new byte[][][]{new byte[16][], new byte[4][], new byte[8][], new byte[2][], new byte[2][]};
    private static c_0 activeBoss;
    private static int state;
    private static int frame;
    private static int face;
    private static int lastProcessed;
    private static long phaseSince;
    private static int oldX;
    private static int oldY;
    private static int newX;
    private static int newY;
    private static boolean planned;
    private static boolean warped;

    private GokuUiThirdSpecial() {
    }

    public static boolean active() {
        return state >= 0 && activeBoss != null;
    }

    public static void reset() {
        activeBoss = null;
        state = -1;
        frame = 0;
        phaseSince = 0L;
        planned = false;
        warped = false;
        lastProcessed = -1;
    }

    public static void arm(c_0 c_02, c_0 c_03, long l2) {
        GokuUiThirdSpecial.reset();
        if (c_02 == null || c_03 == null || DH23Access.hp(c_02) <= 0L || GokuMuiContinueLife.duringAttack(c_03) <= 0L) {
            return;
        }
        activeBoss = c_02;
        state = 0;
        phaseSince = l2;
        oldX = DH23Access.x(c_02);
        oldY = DH23Access.ypos(c_02);
        face = DH23Access.x(c_03) >= oldX ? 1 : -1;
        GokuUiBossBridge.combatStop(l2);
    }

    private static long frameEndMs(int n2, int n3) {
        long l2 = 0L;
        for (int i = 0; i <= n3; ++i) {
            l2 += (long)TICKS[n2][i];
        }
        return (l2 * 1000L + (long)FPS[n2] - 1L) / (long)FPS[n2];
    }

    private static long duration(int n2) {
        return GokuUiThirdSpecial.frameEndMs(n2, TICKS[n2].length - 1);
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

    private static boolean standable(int n2, int n3) {
        if (n2 < 24 || n2 >= ba.pM - 24 || n3 < 55 || n3 >= ba.pN - 3) {
            return false;
        }
        if (!GokuUiThirdSpecial.solid(n2 - 7, n3 + 2) || !GokuUiThirdSpecial.solid(n2 + 7, n3 + 2)) {
            return false;
        }
        for (int i = -7; i <= 7; i += 7) {
            for (int j = 4; j <= 50; j += 12) {
                if (!GokuUiThirdSpecial.solid(n2 + i, n3 - j)) continue;
                return false;
            }
        }
        return !GokuUiThirdSpecial.solid(n2, n3 - 2);
    }

    private static boolean planTeleport(c_0 c_02) {
        int n2 = DH23Access.x(c_02);
        int n3 = DH23Access.ypos(c_02);
        int n4 = oldX <= n2 ? -1 : 1;
        int[] nArray = new int[]{n4, -n4};
        int[] nArray2 = new int[]{0, -8, 8, -16, 16, -24, 24};
        int[] nArray3 = new int[]{0, -4, 4, -8, 8, -12, 12, -16, 16, -24, 24, -32, 32, -48, 48, -64, 64};
        for (int n5 : nArray) {
            for (int n6 : nArray2) {
                int n7 = n2 + n5 * 150 + n6;
                for (int n8 : nArray3) {
                    int n9 = n3 + n8;
                    if (!GokuUiThirdSpecial.standable(n7, n9)) continue;
                    newX = n7;
                    newY = n9;
                    planned = true;
                    return true;
                }
            }
        }
        return false;
    }

    private static void cancel(c_0 c_02, long l2) {
        GokuUiThirdSpecial.reset();
        if (c_02 != null) {
            try {
                if (!GokuUiLightCombat.groundReady(c_02)) {
                    GokuUiFlight.forceGroundLightLanding(c_02, l2);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    public static void onMissingTarget(c_0 c_02, long l2) {
        GokuUiThirdSpecial.cancel(c_02, l2);
    }

    private static void nextState(c_0 c_02, c_0 c_03, long l2) {
        if (state == 1 && !warped && planned) {
            GokuUiThirdSpecial.performWarp(c_02, c_03);
        }
        if (state == 4) {
            GokuUiThirdSpecial.cancel(c_02, l2);
            return;
        }
        frame = 0;
        lastProcessed = -1;
        phaseSince = l2;
        if (++state == 1) {
            oldX = DH23Access.x(c_02);
            oldY = DH23Access.ypos(c_02);
            planned = GokuUiThirdSpecial.planTeleport(c_03);
            warped = false;
            if (!planned) {
                GokuUiThirdSpecial.cancel(c_02, l2);
            }
        } else if (state == 2) {
            face = DH23Access.x(c_03) >= DH23Access.x(c_02) ? 1 : -1;
        }
    }

    private static void performWarp(c_0 c_02, c_0 c_03) {
        GokuUiBossBridge.put(c_02, newX, newY);
        face = DH23Access.x(c_03) >= newX ? 1 : -1;
        warped = true;
    }

    private static String path(int n2, int n3, String string) {
        return "/x1/gokuui_z/special3/" + NAMES[n2] + "_" + (n3 < 10 ? "0" : "") + n3 + string;
    }

    /*
     * Exception decompiling
     */
    private static byte[] loadMask(int var0, int var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [4[TRYBLOCK]], but top level block is 20[FORLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static void damageIfEnergyTouches(c_0 c_02, int n2, int n3) {
        if (c_02 == null || DH23Access.hp(c_02) <= 0L) {
            return;
        }
        byte[] byArray = GokuUiThirdSpecial.loadMask(n2, n3);
        if (byArray == null) {
            return;
        }
        int n4 = W[n2][n3];
        int n5 = H[n2][n3];
        int n6 = PX[n2][n3];
        int n7 = PY[n2][n3];
        int n8 = DH23Access.x(activeBoss);
        int n9 = DH23Access.ypos(activeBoss);
        int n10 = n8 - (face > 0 ? n6 : n4 - n6);
        int n11 = n9 - n7;
        int n12 = DH23Access.x(c_02);
        int n13 = DH23Access.ypos(c_02);
        for (int i = n13 - 40; i <= n13 - 1; i += 2) {
            int n14 = i - n11;
            if (n14 < 0 || n14 >= n5) continue;
            for (int j = n12 - 9; j <= n12 + 9; j += 2) {
                int n15 = j - n10;
                if (n15 < 0 || n15 >= n4) continue;
                if (face < 0) {
                    n15 = n4 - 1 - n15;
                }
                if (byArray[n14 * n4 + n15] == 0) continue;
                try {
                    GokuMuiCombatStats.hit(c_02, 1L);
                    GokuUiEffectLayer.rising(c_02, n2, n3);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                return;
            }
        }
    }

    public static boolean tick(c_0 c_02, c_0 c_03, long l2) {
        int n2;
        long l3;
        if (!GokuUiThirdSpecial.active() || c_02 != activeBoss) {
            return false;
        }
        if (c_03 == null || DH23Access.hp(c_02) <= 0L || GokuMuiContinueLife.duringAttack(c_03) <= 0L) {
            GokuUiThirdSpecial.cancel(c_02, l2);
            return true;
        }
        int n3 = 0;
        while (GokuUiThirdSpecial.active() && l2 - phaseSince >= GokuUiThirdSpecial.duration(state) && n3++ < 6) {
            for (int i = lastProcessed + 1; i < TICKS[state].length; ++i) {
                GokuUiThirdSpecial.finishFrame(c_03, state, i);
            }
            lastProcessed = TICKS[state].length - 1;
            l3 = phaseSince + GokuUiThirdSpecial.duration(state);
            GokuUiThirdSpecial.nextState(c_02, c_03, l3);
        }
        if (!GokuUiThirdSpecial.active()) {
            return true;
        }
        l3 = Math.max(0L, l2 - phaseSince);
        for (n2 = 0; n2 < TICKS[state].length - 1 && l3 >= GokuUiThirdSpecial.frameEndMs(state, n2); ++n2) {
        }
        for (int i = lastProcessed + 1; i < n2; ++i) {
            GokuUiThirdSpecial.finishFrame(c_03, state, i);
        }
        if (n2 > lastProcessed + 1) {
            lastProcessed = n2 - 1;
        }
        frame = n2;
        if (state == 1) {
            if (frame >= 3 && !warped && planned) {
                GokuUiThirdSpecial.performWarp(c_02, c_03);
            } else if (!warped) {
                GokuUiBossBridge.put(c_02, oldX, oldY);
            }
        }
        return true;
    }

    private static void finishFrame(c_0 c_02, int n2, int n3) {
        if (n2 == 0 && n3 >= 9 && n3 <= 12 || n2 == 2 && n3 >= 5 && n3 <= 7) {
            GokuUiThirdSpecial.damageIfEnergyTouches(c_02, n2, n3);
        }
    }

    public static boolean render(c_0 c_02, q_0 q_02) {
        if (!GokuUiThirdSpecial.active() || c_02 != activeBoss || q_02 == null) {
            return false;
        }
        try {
            Image image = CACHE[state][frame];
            if (image == null) {
                GokuUiThirdSpecial.CACHE[GokuUiThirdSpecial.state][GokuUiThirdSpecial.frame] = image = Image.createImage((String)GokuUiThirdSpecial.path(state, frame, ".png"));
            }
            int n2 = W[state][frame];
            int n3 = H[state][frame];
            int n4 = PX[state][frame];
            int n5 = PY[state][frame];
            int n6 = DH23Access.x(c_02) - (face > 0 ? n4 : n2 - n4);
            int n7 = DH23Access.ypos(c_02) - n5;
            q_02.a(image, 0, 0, n2, n3, face > 0 ? 0 : 2, n6, n7, 20);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    static {
        state = -1;
        frame = 0;
        face = 1;
        lastProcessed = -1;
        planned = false;
        warped = false;
    }
}


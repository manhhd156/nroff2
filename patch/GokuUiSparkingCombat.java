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
import patch.GokuUiFlight;
import patch.GokuUiLightCombat;

public final class GokuUiSparkingCombat {
    private static final int[][] W = new int[][]{{30, 27, 103, 118, 147, 148}, {31, 32, 39, 38, 44, 44}, {34, 69, 67, 47}, {30, 31, 28, 72, 128, 115, 46}, {29, 30, 97, 94, 113, 105, 97, 94, 113, 105, 30}};
    private static final int[][] H = new int[][]{{54, 54, 97, 119, 148, 130}, {56, 65, 39, 40, 45, 45}, {46, 79, 73, 39}, {55, 46, 46, 68, 128, 114, 40}, {54, 55, 100, 89, 63, 62, 100, 89, 63, 62, 55}};
    private static final int[][] PX = new int[][]{{14, 12, 51, 57, 73, 76}, {16, 16, 18, 13, 17, 17}, {12, 23, 23, 23}, {15, 20, 20, 48, 63, 56, 22}, {17, 14, 51, 45, 58, 48, 51, 45, 58, 48, 14}};
    private static final int[][] PY = new int[][]{{54, 54, 77, 89, 102, 93}, {56, 65, 39, 38, 44, 43}, {46, 57, 55, 39}, {56, 47, 47, 68, 79, 71, 40}, {53, 54, 75, 69, 56, 55, 75, 69, 56, 55, 54}};
    private static final int[][] TICKS = new int[][]{{1, 1, 1, 1, 1, 1}, {1, 1, 2, 2, 1, 1}, {1, 2, 1, 1}, {1, 1, 2, 1, 5, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}};
    private static final int[] FPS = new int[]{15, 15, 15, 17, 18};
    private static final String[] NAMES = new String[]{"Sparking", "Special_EmbodiedLight", "Special_AutonomousFist_Medium", "Special_AutonomousFist_Heavy", "Special_AutonomousFist"};
    private static final Image[][] CACHE = new Image[][]{new Image[6], new Image[6], new Image[4], new Image[7], new Image[11]};
    private static final byte[][] SPARK_MASK = new byte[6][];
    private static final byte[][] FIST_MASK = new byte[11][];
    private static c_0 owner;
    private static int phase;
    private static int frame;
    private static int facing;
    private static int lastEnded;
    private static long since;
    private static int initialX;
    private static int initialY;
    private static int highX;
    private static int highY;
    private static int fromX;
    private static int fromY;
    private static int attackX;
    private static int attackY;
    private static boolean movedToHeight;

    private GokuUiSparkingCombat() {
    }

    public static boolean active() {
        return phase >= 0 && owner != null;
    }

    public static int phaseForTest() {
        return phase;
    }

    public static int frameForTest() {
        return frame;
    }

    public static void reset() {
        owner = null;
        phase = -1;
        frame = 0;
        lastEnded = -1;
        since = 0L;
        movedToHeight = false;
    }

    public static void arm(c_0 c_02, c_0 c_03, long l2) {
        GokuUiSparkingCombat.reset();
        if (c_02 == null || c_03 == null || DH23Access.hp(c_02) <= 0L || GokuMuiContinueLife.duringAttack(c_03) <= 0L) {
            return;
        }
        if (!GokuUiLightCombat.groundReady(c_02)) {
            return;
        }
        owner = c_02;
        phase = 0;
        since = l2;
        initialX = DH23Access.x(c_02);
        initialY = DH23Access.ypos(c_02);
        facing = DH23Access.x(c_03) >= initialX ? 1 : -1;
        GokuUiBossBridge.combatStop(l2);
    }

    private static int abs(int n2) {
        return n2 < 0 ? -n2 : n2;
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

    private static boolean clearAir(int n2, int n3) {
        if (n2 < 28 || n2 >= ba.pM - 28 || n3 < 85 || n3 >= ba.pN - 8) {
            return false;
        }
        for (int i = -12; i <= 12; i += 12) {
            for (int j = 0; j <= 65; j += 13) {
                if (!GokuUiSparkingCombat.solid(n2 + i, n3 - j)) continue;
                return false;
            }
        }
        return true;
    }

    private static boolean chooseHigh(c_0 c_02) {
        int n2 = DH23Access.x(c_02);
        int n3 = DH23Access.ypos(c_02);
        int n4 = DH23Access.x(owner) <= n2 ? -1 : 1;
        int[] nArray = new int[]{n4, -n4};
        int[] nArray2 = new int[]{95, 105, 85, 115, 75, 125};
        int[] nArray3 = new int[]{85, 100, 75, 115, 130};
        for (int n5 : nArray) {
            for (int n6 : nArray2) {
                int[] nArray4 = nArray3;
                int n7 = nArray4.length;
                for (int i = 0; i < n7; ++i) {
                    int n8 = n2 + n5 * n6;
                    int n9 = nArray4[i];
                    int n10 = n3 - n9;
                    if (!GokuUiSparkingCombat.clearAir(n8, n10)) continue;
                    highX = n8;
                    highY = n10;
                    facing = n2 >= n8 ? 1 : -1;
                    return true;
                }
            }
        }
        return false;
    }

    private static void cancel(c_0 c_02, long l2) {
        GokuUiSparkingCombat.reset();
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
        GokuUiSparkingCombat.cancel(c_02, l2);
    }

    private static long frameEnd(int n2, int n3) {
        long l2 = 0L;
        for (int i = 0; i <= n3; ++i) {
            l2 += (long)TICKS[n2][i];
        }
        return (l2 * 1000L + (long)FPS[n2] - 1L) / (long)FPS[n2];
    }

    private static long duration(int n2) {
        return GokuUiSparkingCombat.frameEnd(n2, TICKS[n2].length - 1);
    }

    private static int frameAt(int n2, long l2) {
        int n3;
        for (n3 = 0; n3 < TICKS[n2].length - 1 && l2 >= GokuUiSparkingCombat.frameEnd(n2, n3); ++n3) {
        }
        return n3;
    }

    private static void warpHigh(c_0 c_02) {
        GokuUiBossBridge.put(c_02, highX, highY);
        movedToHeight = true;
    }

    private static void positionFor(int n2, long l2, c_0 c_02) {
        long l3;
        if (n2 == 0 || n2 == 4) {
            GokuUiBossBridge.put(c_02, initialX, initialY);
            return;
        }
        if (n2 == 1) {
            if (l2 < GokuUiSparkingCombat.frameEnd(1, 1) || !movedToHeight) {
                if (l2 < GokuUiSparkingCombat.frameEnd(1, 1)) {
                    GokuUiBossBridge.put(c_02, initialX, initialY);
                } else {
                    GokuUiSparkingCombat.warpHigh(c_02);
                }
            }
            return;
        }
        long l4 = l3 = n2 == 2 ? GokuUiSparkingCombat.frameEnd(2, 1) : GokuUiSparkingCombat.frameEnd(3, 4);
        long l5 = l2 < 0L ? 0L : (l2 > l3 ? l3 : l2);
        int n3 = fromX + (int)((long)(attackX - fromX) * l5 / l3);
        int n4 = fromY + (int)((long)(attackY - fromY) * l5 / l3);
        GokuUiBossBridge.put(c_02, n3, n4);
    }

    private static String path(int n2, int n3, String string) {
        return "/x1/gokuui_z/sparking/" + NAMES[n2] + "_" + (n3 < 10 ? "0" : "") + n3 + string;
    }

    /*
     * Exception decompiling
     */
    private static byte[] loadMask(int var0) {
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

    private static void hitSparking(c_0 c_02, int n2) {
        byte[] byArray = GokuUiSparkingCombat.loadMask(n2);
        if (byArray == null || DH23Access.hp(c_02) <= 0L) {
            return;
        }
        int n3 = W[0][n2];
        int n4 = H[0][n2];
        int n5 = DH23Access.x(owner) - (facing > 0 ? PX[0][n2] : n3 - PX[0][n2]);
        int n6 = DH23Access.ypos(owner) - PY[0][n2];
        int n7 = DH23Access.x(c_02);
        int n8 = DH23Access.ypos(c_02);
        for (int i = n8 - 42; i <= n8; i += 2) {
            int n9 = i - n6;
            if (n9 < 0 || n9 >= n4) continue;
            for (int j = n7 - 10; j <= n7 + 10; j += 2) {
                int n10 = j - n5;
                if (n10 < 0 || n10 >= n3) continue;
                if (facing < 0) {
                    n10 = n3 - 1 - n10;
                }
                if (byArray[n9 * n3 + n10] == 0) continue;
                GokuMuiCombatStats.hit(c_02, 1L);
                return;
            }
        }
    }

    /*
     * Exception decompiling
     */
    private static byte[] loadFistMask(int var0) {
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

    private static void hitFist(c_0 c_02, int n2) {
        if (c_02 == null || DH23Access.hp(c_02) <= 0L) {
            return;
        }
        byte[] byArray = GokuUiSparkingCombat.loadFistMask(n2);
        if (byArray == null) {
            return;
        }
        int n3 = W[4][n2];
        int n4 = H[4][n2];
        int n5 = DH23Access.x(owner) - (facing > 0 ? PX[4][n2] : n3 - PX[4][n2]);
        int n6 = DH23Access.ypos(owner) - PY[4][n2];
        int n7 = DH23Access.x(c_02);
        int n8 = DH23Access.ypos(c_02);
        for (int i = n8 - 42; i <= n8; i += 2) {
            int n9 = i - n6;
            if (n9 < 0 || n9 >= n4) continue;
            for (int j = n7 - 10; j <= n7 + 10; j += 2) {
                int n10 = j - n5;
                if (n10 < 0 || n10 >= n3) continue;
                if (facing < 0) {
                    n10 = n3 - 1 - n10;
                }
                if (byArray[n9 * n3 + n10] == 0) continue;
                GokuMuiCombatStats.hit(c_02, 1L);
                return;
            }
        }
    }

    private static void strike(c_0 c_02) {
        if (c_02 != null && DH23Access.hp(c_02) > 0L && GokuUiSparkingCombat.abs(DH23Access.x(owner) - DH23Access.x(c_02)) <= 28 && GokuUiSparkingCombat.abs(DH23Access.ypos(owner) - DH23Access.ypos(c_02)) <= 38) {
            GokuMuiCombatStats.hit(c_02, 1L);
        }
    }

    private static void finishFrame(c_0 c_02, c_0 c_03, int n2, int n3) {
        GokuUiSparkingCombat.positionFor(n2, GokuUiSparkingCombat.frameEnd(n2, n3), c_02);
        if (n2 == 0 && (n3 == 2 || n3 == 3)) {
            GokuUiSparkingCombat.hitSparking(c_03, n3);
        }
        if (n2 == 4 && (n3 == 3 || n3 == 6 || n3 == 7)) {
            GokuUiSparkingCombat.hitFist(c_03, n3);
        }
        if (n2 == 2 && n3 == 1) {
            GokuUiSparkingCombat.strike(c_03);
        }
        if (n2 == 3 && n3 == 4) {
            GokuUiSparkingCombat.strike(c_03);
        }
    }

    private static void prepareAttack(c_0 c_02, c_0 c_03, int n2) {
        int n3 = facing = DH23Access.x(c_03) >= DH23Access.x(c_02) ? 1 : -1;
        if (n2 == 2) {
            fromX = DH23Access.x(c_02);
            fromY = DH23Access.ypos(c_02);
            attackX = DH23Access.x(c_03) - facing * 15;
            attackY = DH23Access.ypos(c_03) - 7;
        } else if (n2 == 3) {
            if (!GokuUiSparkingCombat.chooseHigh(c_03)) {
                GokuUiSparkingCombat.cancel(c_02, since);
                return;
            }
            GokuUiSparkingCombat.warpHigh(c_02);
            fromX = highX;
            fromY = highY;
            attackX = DH23Access.x(c_03) - facing * 15;
            attackY = DH23Access.ypos(c_03) - 7;
        }
    }

    private static void next(c_0 c_02, c_0 c_03, long l2) {
        if (phase == 3 || phase == 4) {
            GokuUiSparkingCombat.cancel(c_02, l2);
            return;
        }
        phase = phase == 0 ? (DH23Access.random(2) == 0 ? 1 : 4) : ++phase;
        since = l2;
        frame = 0;
        lastEnded = -1;
        if (phase == 1) {
            movedToHeight = false;
            if (!GokuUiSparkingCombat.chooseHigh(c_03)) {
                GokuUiSparkingCombat.cancel(c_02, l2);
                return;
            }
        }
        if (phase == 2 || phase == 3) {
            GokuUiSparkingCombat.prepareAttack(c_02, c_03, phase);
        }
    }

    public static boolean tick(c_0 c_02, c_0 c_03, long l2) {
        if (!GokuUiSparkingCombat.active() || owner != c_02) {
            return false;
        }
        if (c_03 == null || DH23Access.hp(c_02) <= 0L || GokuMuiContinueLife.duringAttack(c_03) <= 0L) {
            GokuUiSparkingCombat.cancel(c_02, l2);
            return true;
        }
        int n2 = 0;
        while (GokuUiSparkingCombat.active() && l2 - since >= GokuUiSparkingCombat.duration(phase) && n2++ < 8) {
            int n3 = phase;
            for (int i = lastEnded + 1; i < TICKS[n3].length; ++i) {
                GokuUiSparkingCombat.finishFrame(c_02, c_03, n3, i);
            }
            long l3 = since + GokuUiSparkingCombat.duration(n3);
            GokuUiSparkingCombat.next(c_02, c_03, l3);
        }
        if (!GokuUiSparkingCombat.active()) {
            return true;
        }
        long l4 = Math.max(0L, l2 - since);
        int n4 = phase;
        int n5 = GokuUiSparkingCombat.frameAt(n4, l4);
        for (int i = lastEnded + 1; i < n5; ++i) {
            GokuUiSparkingCombat.finishFrame(c_02, c_03, n4, i);
        }
        if (n5 > lastEnded + 1) {
            lastEnded = n5 - 1;
        }
        GokuUiSparkingCombat.positionFor(n4, l4, c_02);
        frame = n5;
        return true;
    }

    public static boolean render(c_0 c_02, q_0 q_02) {
        if (!GokuUiSparkingCombat.active() || c_02 != owner || q_02 == null) {
            return false;
        }
        try {
            Image image = CACHE[phase][frame];
            if (image == null) {
                GokuUiSparkingCombat.CACHE[GokuUiSparkingCombat.phase][GokuUiSparkingCombat.frame] = image = Image.createImage((String)GokuUiSparkingCombat.path(phase, frame, ".png"));
            }
            int n2 = W[phase][frame];
            int n3 = H[phase][frame];
            int n4 = PX[phase][frame];
            int n5 = PY[phase][frame];
            int n6 = DH23Access.x(c_02) - (facing > 0 ? n4 : n2 - n4);
            int n7 = DH23Access.ypos(c_02) - n5;
            q_02.a(image, 0, 0, n2, n3, facing > 0 ? 0 : 2, n6, n7, 20);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    static {
        phase = -1;
        facing = 1;
        lastEnded = -1;
    }
}


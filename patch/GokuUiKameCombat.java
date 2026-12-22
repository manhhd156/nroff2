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

public final class GokuUiKameCombat {
    private static final int[][] W = new int[][]{{38, 60, 90, 108}, {128, 113, 95, 108, 152, 181, 340, 331, 340, 331, 161, 172}, {130, 115, 97, 110, 155, 183, 345, 334, 345, 334, 161, 172}};
    private static final int[][] H = new int[][]{{45, 52, 101, 100}, {119, 113, 95, 100, 81, 88, 129, 126, 129, 126, 66, 68}, {121, 115, 97, 102, 85, 89, 133, 127, 133, 127, 69, 69}};
    private static final int[][] PX = new int[][]{{15, 23, 43, 71}, {70, 65, 55, 55, 31, 28, 29, 28, 29, 28, 12, 12}, {36, 54, 55, 55, 30, 27, 30, 27, 30, 27, 9, 9}};
    private static final int[][] PY = new int[][]{{46, 37, 61, 63}, {69, 76, 70, 71, 51, 49, 51, 49, 51, 49, 48, 49}, {74, 81, 74, 74, 53, 49, 53, 49, 53, 49, 50, 49}};
    private static final int[][] TICKS = new int[][]{{2, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}};
    private static final String[] NAMES = new String[]{"Special_Kamehameha_Pt1", "Special_Kamehameha_Variacao1", "Special_Kamehameha_Variacao2"};
    private static final Image[][] IMAGES = new Image[][]{new Image[4], new Image[12], new Image[12]};
    private static final byte[][][] MASK = new byte[][][]{new byte[4][], new byte[12][], new byte[12][]};
    private static c_0 owner;
    private static int phase;
    private static int frame;
    private static int face;
    private static int variant;
    private static int oldX;
    private static int oldY;
    private static int airX;
    private static int airY;
    private static int lastFrame;
    private static long since;
    private static long nextHit;
    private static final Image[] TELE;

    private GokuUiKameCombat() {
    }

    public static boolean active() {
        return phase >= -2 && owner != null;
    }

    public static void reset() {
        phase = -3;
        owner = null;
        frame = 0;
        lastFrame = -1;
        nextHit = 0L;
    }

    public static void arm(c_0 c_02, c_0 c_03, long l2) {
        GokuUiKameCombat.reset();
        if (c_02 == null || c_03 == null || GokuMuiContinueLife.duringAttack(c_03) <= 0L) {
            return;
        }
        owner = c_02;
        phase = -2;
        since = l2;
        oldX = DH23Access.x(c_02);
        oldY = DH23Access.ypos(c_02);
        variant = 1 + DH23Access.random(2);
        int n2 = DH23Access.x(c_03);
        int n3 = DH23Access.ypos(c_03);
        GokuUiKameCombat.aimDestination(n2, n3);
        GokuUiBossBridge.combatStop(l2);
    }

    private static void aimDestination(int n2, int n3) {
        int n4 = Integer.MIN_VALUE;
        int n5 = oldX <= n2 ? -1 : 1;
        int n6 = ba.pM - 26;
        int n7 = ba.pN - 70;
        byte[] byArray = GokuUiKameCombat.mask(variant, 6);
        byte[] byArray2 = GokuUiKameCombat.mask(variant, 7);
        int[] nArray = new int[]{W[variant][6], W[variant][7]};
        byte[][] byArrayArray = new byte[][]{byArray, byArray2};
        for (int i = 0; i < 2; ++i) {
            int n8 = i == 0 ? n5 : -n5;
            for (int j = 130; j <= 285; j += 5) {
                int n9 = n2 + n8 * j;
                if (n9 < 26 || n9 > n6) continue;
                int n10 = n2 >= n9 ? 1 : -1;
                for (int i2 = 35; i2 <= 115; i2 += 3) {
                    int n11 = n3 - i2;
                    if (n11 < 65 || n11 > n7) continue;
                    int n12 = 0;
                    for (int i3 = 0; i3 < 2; ++i3) {
                        int n13 = 6 + i3;
                        int n14 = W[variant][n13];
                        int n15 = H[variant][n13];
                        byte[] byArray3 = byArrayArray[i3];
                        if (byArray3 == null) continue;
                        int n16 = n9 - (n10 > 0 ? PX[variant][n13] : n14 - PX[variant][n13]);
                        int n17 = n11 - PY[variant][n13];
                        for (int i4 = n3 - 38; i4 <= n3 - 10; i4 += 4) {
                            int n18 = i4 - n17;
                            if (n18 < 0 || n18 >= n15) continue;
                            for (int i5 = n2 - 9; i5 <= n2 + 9; i5 += 3) {
                                int n19 = i5 - n16;
                                if (n19 < 0 || n19 >= n14) continue;
                                if (n10 < 0) {
                                    n19 = n14 - 1 - n19;
                                }
                                if (byArray3[n18 * n14 + n19] == 0) continue;
                                n12 += 8;
                            }
                        }
                    }
                    n12 -= Math.abs(i2 - 72) / 3;
                    n12 -= Math.abs(j - 235) / 8;
                    if (i == 1) {
                        n12 -= 3;
                    }
                    if (n12 <= n4) continue;
                    n4 = n12;
                    airX = n9;
                    airY = n11;
                    face = n10;
                }
            }
        }
        if (n4 == Integer.MIN_VALUE) {
            face = n2 >= oldX ? 1 : -1;
            airX = Math.max(26, Math.min(n6, n2 + (face > 0 ? -180 : 180)));
            airY = Math.max(65, Math.min(n7, n3 - 70));
            face = n2 >= airX ? 1 : -1;
        }
    }

    private static long fEnd(int n2, int n3) {
        long l2 = 0L;
        for (int i = 0; i <= n3; ++i) {
            l2 += (long)TICKS[n2][i];
        }
        return (l2 * 1000L + 16L) / 17L;
    }

    private static long length(int n2) {
        return GokuUiKameCombat.fEnd(n2, TICKS[n2].length - 1);
    }

    private static String path(int n2, int n3, String string) {
        return "/x1/gokuui_z/kame/" + NAMES[n2] + "_" + (n3 < 10 ? "0" : "") + n3 + string;
    }

    /*
     * Exception decompiling
     */
    private static byte[] mask(int var0, int var1_1) {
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

    private static void hit(c_0 c_02, int n2, int n3, long l2) {
        if (n2 == 0 || n3 < 4 || n3 > 9 || l2 < nextHit || c_02 == null || DH23Access.hp(c_02) <= 0L) {
            return;
        }
        byte[] byArray = GokuUiKameCombat.mask(n2, n3);
        if (byArray == null) {
            return;
        }
        int n4 = W[n2][n3];
        int n5 = H[n2][n3];
        int n6 = DH23Access.x(owner) - (face > 0 ? PX[n2][n3] : n4 - PX[n2][n3]);
        int n7 = DH23Access.ypos(owner) - PY[n2][n3];
        int n8 = DH23Access.x(c_02);
        int n9 = DH23Access.ypos(c_02);
        for (int i = n9 - 40; i <= n9; i += 2) {
            int n10 = i - n7;
            if (n10 < 0 || n10 >= n5) continue;
            for (int j = n8 - 10; j <= n8 + 10; j += 2) {
                int n11 = j - n6;
                if (n11 < 0 || n11 >= n4) continue;
                if (face < 0) {
                    n11 = n4 - 1 - n11;
                }
                if (byArray[n10 * n4 + n11] == 0) continue;
                GokuMuiCombatStats.hit(c_02, 1L);
                nextHit = l2 + 500L;
                return;
            }
        }
    }

    private static void land(c_0 c_02, long l2) {
        GokuUiKameCombat.reset();
        try {
            GokuUiFlight.forceGroundLightLanding(c_02, l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void onMissingTarget(c_0 c_02, long l2) {
        GokuUiKameCombat.land(c_02, l2);
    }

    private static void next(c_0 c_02, long l2) {
        if (phase == -2) {
            GokuUiBossBridge.put(c_02, airX, airY);
            phase = 0;
            since = l2;
            frame = 0;
            lastFrame = -1;
            return;
        }
        if (phase == 0) {
            phase = 1;
            since = l2;
            frame = 0;
            lastFrame = -1;
            face = face == 0 ? 1 : face;
            return;
        }
        GokuUiKameCombat.land(c_02, l2);
    }

    public static boolean tick(c_0 c_02, c_0 c_03, long l2) {
        int n2;
        long l3;
        int n3;
        if (!GokuUiKameCombat.active() || c_02 != owner) {
            return false;
        }
        if (c_03 == null || DH23Access.hp(c_03) <= 0L || GokuMuiContinueLife.duringAttack(c_02) <= 0L) {
            GokuUiKameCombat.land(c_02, l2);
            return true;
        }
        int n4 = 0;
        while (GokuUiKameCombat.active() && n4++ < 5) {
            n3 = phase == -2 ? -2 : (phase == 0 ? 0 : variant);
            long l4 = l3 = n3 == -2 ? 240L : GokuUiKameCombat.length(n3);
            if (l2 - since < l3) break;
            if (n3 >= 0) {
                for (n2 = lastFrame + 1; n2 < TICKS[n3].length; ++n2) {
                    GokuUiKameCombat.hit(c_03, n3, n2, since + GokuUiKameCombat.fEnd(n3, n2));
                }
            }
            GokuUiKameCombat.next(c_02, since + l3);
        }
        if (!GokuUiKameCombat.active()) {
            return true;
        }
        n3 = phase == -2 ? -2 : (phase == 0 ? 0 : variant);
        l3 = Math.max(0L, l2 - since);
        if (n3 == -2) {
            frame = Math.min(3, (int)(l3 / 60L));
            if (frame == 3) {
                GokuUiBossBridge.put(c_02, airX, airY);
            } else {
                GokuUiBossBridge.put(c_02, oldX, oldY);
            }
            return true;
        }
        for (n2 = 0; n2 < TICKS[n3].length - 1 && l3 >= GokuUiKameCombat.fEnd(n3, n2); ++n2) {
        }
        for (int i = lastFrame + 1; i < n2; ++i) {
            GokuUiKameCombat.hit(c_03, n3, i, since + GokuUiKameCombat.fEnd(n3, i));
        }
        if (n2 > lastFrame + 1) {
            lastFrame = n2 - 1;
        }
        frame = n2;
        return true;
    }

    public static boolean render(c_0 c_02, q_0 q_02) {
        if (!GokuUiKameCombat.active() || c_02 != owner || q_02 == null) {
            return false;
        }
        try {
            int n2;
            int n3 = phase == -2 ? -2 : (n2 = phase == 0 ? 0 : variant);
            if (n2 == -2) {
                Image image = TELE[frame];
                if (image == null) {
                    GokuUiKameCombat.TELE[GokuUiKameCombat.frame] = image = Image.createImage((String)("/x1/gokuui_z/special3/tele_prespecial_0" + frame + ".png"));
                }
                int[] nArray = new int[]{27, 27, 23, 16};
                int[] nArray2 = new int[]{56, 56, 71, 60};
                int[] nArray3 = new int[]{14, 14, 12, 8};
                int[] nArray4 = new int[]{56, 56, 71, 60};
                int n4 = DH23Access.x(c_02) - (face > 0 ? nArray3[frame] : nArray[frame] - nArray3[frame]);
                int n5 = DH23Access.ypos(c_02) - nArray4[frame];
                q_02.a(image, 0, 0, nArray[frame], nArray2[frame], face > 0 ? 0 : 2, n4, n5, 20);
                return true;
            }
            Image image = IMAGES[n2][frame];
            if (image == null) {
                GokuUiKameCombat.IMAGES[n2][GokuUiKameCombat.frame] = image = Image.createImage((String)GokuUiKameCombat.path(n2, frame, ".png"));
            }
            int n6 = W[n2][frame];
            int n7 = H[n2][frame];
            int n8 = DH23Access.x(c_02) - (face > 0 ? PX[n2][frame] : n6 - PX[n2][frame]);
            int n9 = DH23Access.ypos(c_02) - PY[n2][frame];
            q_02.a(image, 0, 0, n6, n7, face > 0 ? 0 : 2, n8, n9, 20);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    static {
        phase = -3;
        lastFrame = -1;
        TELE = new Image[4];
    }
}


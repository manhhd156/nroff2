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
import patch.GokuUiCinematicBridge;
import patch.GokuUiFlight;
import patch.GokuUiLightCombat;

public final class GokuUiSecretCombat {
    private static final int[][] W = new int[][]{{31, 37, 39, 41, 39, 37, 39, 41, 40, 38}, {32, 35}, {51, 53}, {40, 37, 38}, {27, 28, 28, 30, 41, 41, 31, 31, 28, 28, 47, 47}, {28, 37, 32, 34, 43, 29, 40, 34, 53, 32, 35, 40, 29, 32, 41, 41, 41}, {41, 216, 294, 294, 294, 294, 294, 296, 41}};
    private static final int[][] H = new int[][]{{57, 56, 62, 65, 70, 56, 62, 65, 64, 60}, {57, 55}, {56, 56}, {57, 55, 57}, {55, 55, 55, 55, 55, 55, 57, 57, 55, 55, 49, 48}, {56, 56, 55, 53, 43, 55, 50, 37, 33, 55, 50, 50, 54, 53, 49, 49, 49}, {49, 119, 122, 110, 119, 122, 110, 49, 49}};
    private static final int[][] PX = new int[][]{{17, 20, 20, 21, 19, 20, 20, 21, 21, 18}, {16, 23}, {38, 40}, {22, 20, 20}, {15, 15, 15, 16, 21, 21, 16, 16, 17, 17, 25, 25}, {14, 12, 12, 13, 13, 15, 20, 12, 33, 20, 18, 23, 14, 21, 25, 25, 25}, {25, 200, 278, 278, 278, 278, 278, 280, 25}};
    private static final int[][] PY = new int[][]{{57, 55, 60, 62, 67, 55, 60, 62, 64, 58}, {57, 55}, {56, 56}, {57, 55, 57}, {55, 55, 55, 55, 55, 55, 56, 56, 55, 55, 49, 48}, {57, 56, 55, 53, 43, 51, 47, 34, 33, 55, 50, 50, 54, 53, 49, 49, 49}, {49, 82, 83, 77, 82, 83, 77, 49, 49}};
    private static final int[][] TICKS = new int[][]{{1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1}, {1, 1}, {1, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 3}, {1, 5, 1, 3, 2, 1, 1, 1, 2, 1, 1, 4, 1, 1, 2, 2, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1}};
    private static final int[] FPS = new int[]{15, 15, 15, 15, 19, 15, 17};
    private static final String[] NAMES = new String[]{"Special_SecretSensation_Chao_Pt1", "Special_SecretSensation_Chao_Pt2", "Special_SecretSensation_Chao_Pt3", "Special_SecretSensation_Chao_Pt4", "Special_ShiningSoul", "Special_Transcendence_Pt1", "Special_Transcendence_Final"};
    private static final Image[][] IMAGES = new Image[][]{new Image[10], new Image[2], new Image[2], new Image[3], new Image[12], new Image[17], new Image[9]};
    private static final byte[][] MASK = new byte[9][];
    private static final int[] BW = new int[]{31, 21};
    private static final int[] BH = new int[]{38, 21};
    private static final int[] EW = new int[]{13, 15, 20, 21, 20, 21, 18, 19, 17};
    private static final int[] EH = new int[]{32, 38, 42, 44, 32, 36, 35, 32, 32};
    private static final Image[] TRANS_BALLS = new Image[2];
    private static final Image[] TRANS_EFFECTS = new Image[9];
    private static final Image[] YELLOW_HITS = new Image[3];
    private static final int BALL_COUNT = 9;
    private static final float BALL_SPEED = 360.0f;
    private static final float[] bx = new float[9];
    private static final float[] by = new float[9];
    private static final boolean[] fired = new boolean[9];
    private static final boolean[] hit = new boolean[9];
    private static final int[] burstX = new int[9];
    private static final int[] burstY = new int[9];
    private static final long[] burstAt = new long[9];
    private static final boolean[] waveStarted = new boolean[3];
    private static c_0 impactTarget;
    private static long lastBallUpdate;
    private static long firstWaveDone;
    private static long pausedAccum;
    private static final long[] wavePauseAt;
    private static int arcX;
    private static int arcY;
    private static int arcDestX;
    private static int arcDestY;
    private static int arcFace;
    private static long arcSince;
    private static c_0 boss;
    private static int state;
    private static int frame;
    private static int face;
    private static int oldX;
    private static int oldY;
    private static int destX;
    private static int destY;
    private static int last;
    private static long since;
    private static long loopSince;
    private static long nextHit;
    private static boolean moved;

    private GokuUiSecretCombat() {
    }

    private static Image transImage(boolean bl2, int n2) {
        try {
            Image[] imageArray;
            Image[] imageArray2 = imageArray = bl2 ? TRANS_BALLS : TRANS_EFFECTS;
            if (imageArray[n2] == null) {
                String string = "/x1/gokuui_z/trans_fx/" + (bl2 ? "ball_" : "effect_") + (n2 < 10 ? "0" : "") + n2 + ".png";
                imageArray[n2] = Image.createImage((String)string);
            }
            return imageArray[n2];
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void startBalls(long l2) {
        int n2;
        lastBallUpdate = l2;
        firstWaveDone = -1L;
        arcSince = -1L;
        pausedAccum = 0L;
        for (n2 = 0; n2 < 3; ++n2) {
            GokuUiSecretCombat.wavePauseAt[n2] = -1L;
        }
        for (n2 = 0; n2 < 3; ++n2) {
            GokuUiSecretCombat.waveStarted[n2] = false;
        }
        for (n2 = 0; n2 < 9; ++n2) {
            GokuUiSecretCombat.fired[n2] = false;
            GokuUiSecretCombat.hit[n2] = false;
            GokuUiSecretCombat.bx[n2] = 0.0f;
            GokuUiSecretCombat.by[n2] = 0.0f;
            GokuUiSecretCombat.burstAt[n2] = -1L;
        }
        impactTarget = null;
    }

    private static void fireWave(int n2, long l2) {
        if (waveStarted[n2]) {
            return;
        }
        GokuUiSecretCombat.waveStarted[n2] = true;
        GokuUiSecretCombat.wavePauseAt[n2] = l2;
        for (int i = 0; i < 3; ++i) {
            int n3 = n2 * 3 + i;
            GokuUiSecretCombat.fired[n3] = true;
            GokuUiSecretCombat.bx[n3] = DH23Access.x(boss) + face * (12 + i * 6);
            GokuUiSecretCombat.by[n3] = DH23Access.ypos(boss) - 39 + (i - 1) * 11;
        }
    }

    private static boolean waveDone(int n2) {
        if (!waveStarted[n2]) {
            return false;
        }
        for (int i = 0; i < 3; ++i) {
            if (hit[n2 * 3 + i]) continue;
            return false;
        }
        return true;
    }

    private static void updateBalls(c_0 c_02, long l2) {
        impactTarget = c_02;
        float f = Math.min(0.12f, Math.max(0.0f, (float)(l2 - lastBallUpdate) / 1000.0f));
        lastBallUpdate = l2;
        int n2 = DH23Access.x(c_02);
        int n3 = DH23Access.ypos(c_02) - 24;
        for (int i = 0; i < 9; ++i) {
            if (!fired[i] || hit[i]) continue;
            float f2 = (float)n2 - bx[i];
            float f3 = (float)n3 - by[i];
            float f4 = (float)Math.sqrt(f2 * f2 + f3 * f3);
            if (f4 <= Math.max(12.0f, 360.0f * f)) {
                GokuUiSecretCombat.hit[i] = true;
                GokuUiSecretCombat.burstX[i] = n2;
                GokuUiSecretCombat.burstY[i] = n3;
                GokuUiSecretCombat.burstAt[i] = l2;
                GokuMuiCombatStats.hit(c_02, 1L);
                continue;
            }
            if (!(f4 > 0.0f)) continue;
            int n4 = i;
            bx[n4] = bx[n4] + f2 / f4 * 360.0f * f;
            int n5 = i;
            by[n5] = by[n5] + f3 / f4 * 360.0f * f;
        }
    }

    private static void drawTransFX(q_0 q_02, int n2, int n3, int n4) {
        long l2 = System.currentTimeMillis();
        for (int i = 0; i < 9; ++i) {
            int n5;
            int n6;
            Image image;
            if (fired[i] && !hit[i] && (image = GokuUiSecretCombat.transImage(true, n6 = (l2 / 120L + (long)i) % 2L == 0L ? 0 : 1)) != null) {
                int n7 = BW[n6];
                n5 = BH[n6];
                q_02.a(image, 0, 0, n7, n5, n4 > 0 ? 0 : 2, Math.round(bx[i]) - n7 / 2, Math.round(by[i]) - n5 / 2, 20);
            }
            if (!hit[i] || burstAt[i] < 0L || l2 - burstAt[i] >= 260L) continue;
            n6 = (int)((l2 - burstAt[i]) / 85L);
            image = YELLOW_HITS[n6];
            try {
                if (image == null) {
                    GokuUiSecretCombat.YELLOW_HITS[n6] = image = Image.createImage((String)("/x1/gokuui_z/trans_fx/hit_yellow_0" + n6 + ".png"));
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (image == null) continue;
            int n8 = 27;
            n5 = 27;
            int n9 = impactTarget != null ? DH23Access.x(impactTarget) : burstX[i];
            int n10 = impactTarget != null ? DH23Access.ypos(impactTarget) - 24 : burstY[i];
            q_02.a(image, 0, 0, n8, n5, 0, n9 - n8 / 2, n10 - n5 / 2, 20);
        }
    }

    private static void beginArc(c_0 c_02, long l2) {
        arcX = DH23Access.x(boss);
        arcY = DH23Access.ypos(boss);
        arcFace = arcX >= DH23Access.x(c_02) ? -1 : 1;
        arcDestX = Math.max(24, Math.min(ba.pM - 24, DH23Access.x(c_02) + arcFace * 115));
        arcDestY = GokuUiSecretCombat.groundY(arcDestX, DH23Access.ypos(c_02));
        arcSince = l2;
    }

    private static void moveArc(c_0 c_02, long l2) {
        if (arcSince < 0L) {
            GokuUiSecretCombat.beginArc(c_02, l2);
        }
        long l3 = Math.max(1L, GokuUiSecretCombat.length(5) - GokuUiSecretCombat.end(5, 2));
        float f = Math.max(0.0f, Math.min(1.0f, (float)(l2 - arcSince) / (float)l3));
        float f2 = f * f * (3.0f - 2.0f * f);
        int n2 = arcX + Math.round((float)(arcDestX - arcX) * f2);
        int n3 = arcY + Math.round((float)(arcDestY - arcY) * f2) - (int)(90.0 * Math.sin(Math.PI * (double)f));
        GokuUiBossBridge.put(boss, n2, n3);
        if (f >= 1.0f) {
            face = DH23Access.x(c_02) >= n2 ? 1 : -1;
        }
    }

    public static boolean active() {
        return state >= 0 && boss != null;
    }

    public static void reset() {
        state = -1;
        boss = null;
        frame = 0;
        last = -1;
        moved = false;
        nextHit = 0L;
        firstWaveDone = -1L;
        arcSince = -1L;
        pausedAccum = 0L;
        for (int i = 0; i < 3; ++i) {
            GokuUiSecretCombat.wavePauseAt[i] = -1L;
        }
        lastBallUpdate = 0L;
    }

    public static void arm(c_0 c_02, c_0 c_03, long l2) {
        int n2;
        GokuUiSecretCombat.reset();
        if (c_02 == null || c_03 == null || GokuMuiContinueLife.duringAttack(c_03) <= 0L) {
            return;
        }
        boss = c_02;
        state = 0;
        since = l2;
        oldX = DH23Access.x(c_02);
        oldY = DH23Access.ypos(c_02);
        int n3 = DH23Access.x(c_03);
        face = n2 = oldX <= n3 ? 1 : -1;
        destX = Math.max(24, Math.min(ba.pM - 24, n3 + n2 * 90));
        destY = oldY;
        GokuUiBossBridge.combatStop(l2);
    }

    private static long end(int n2, int n3) {
        long l2 = 0L;
        for (int i = 0; i <= n3; ++i) {
            l2 += (long)TICKS[n2][i];
        }
        return (l2 * 1000L + (long)FPS[n2] - 1L) / (long)FPS[n2];
    }

    private static long length(int n2) {
        return GokuUiSecretCombat.end(n2, TICKS[n2].length - 1);
    }

    private static String path(int n2, int n3, String string) {
        return "/x1/gokuui_z/secret/" + NAMES[n2] + "_" + (n3 < 10 ? "0" : "") + n3 + string;
    }

    private static boolean solid(int n2, int n3) {
        try {
            return n2 < 0 || n3 < 0 || n2 >= ba.pM || n3 >= ba.pN || ba.c(n2, n3, 2);
        }
        catch (Throwable throwable) {
            return true;
        }
    }

    private static int groundY(int n2, int n3) {
        for (int i = 0; i < 120; i += 4) {
            for (int j = -1; j <= 1; j += 2) {
                int n4 = n3 + j * i;
                if (n4 < 56 || n4 >= ba.pN - 4 || !GokuUiSecretCombat.solid(n2 - 7, n4 + 2) || !GokuUiSecretCombat.solid(n2 + 7, n4 + 2) || GokuUiSecretCombat.solid(n2, n4 - 2) || GokuUiSecretCombat.solid(n2, n4 - 24) || GokuUiSecretCombat.solid(n2, n4 - 48)) continue;
                return n4;
            }
        }
        return n3;
    }

    private static void move(c_0 c_02, long l2) {
        if (state < 1 || state > 3) {
            return;
        }
        long l3 = GokuUiSecretCombat.end(1, 0) + GokuUiSecretCombat.length(2) + GokuUiSecretCombat.length(3);
        long l4 = state == 1 ? Math.max(0L, l2 - since - GokuUiSecretCombat.end(1, 0)) : (state == 2 ? GokuUiSecretCombat.end(1, 1) - GokuUiSecretCombat.end(1, 0) + Math.max(0L, l2 - since) : GokuUiSecretCombat.end(1, 1) - GokuUiSecretCombat.end(1, 0) + GokuUiSecretCombat.length(2) + Math.max(0L, l2 - since));
        long l5 = l3 - GokuUiSecretCombat.end(1, 0);
        if (l5 <= 0L) {
            l5 = 1L;
        }
        float f = Math.max(0.0f, Math.min(1.0f, (float)l4 / (float)l5));
        int n2 = oldX + Math.round((float)(destX - oldX) * f);
        int n3 = oldY;
        if (f >= 1.0f) {
            n3 = GokuUiSecretCombat.groundY(destX, oldY);
            moved = true;
        }
        GokuUiBossBridge.put(boss, n2, n3);
    }

    /*
     * Exception decompiling
     */
    private static byte[] mask(int var0) {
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

    private static void damage(c_0 c_02, int n2, long l2) {
        if (n2 < 2 || n2 > 6 || l2 < nextHit || c_02 == null || DH23Access.hp(c_02) <= 0L) {
            return;
        }
        byte[] byArray = GokuUiSecretCombat.mask(n2);
        if (byArray == null) {
            return;
        }
        int n3 = W[6][n2];
        int n4 = H[6][n2];
        int n5 = DH23Access.x(boss) - (face > 0 ? PX[6][n2] : n3 - PX[6][n2]);
        int n6 = DH23Access.ypos(boss) - PY[6][n2];
        int n7 = DH23Access.x(c_02);
        int n8 = DH23Access.ypos(c_02);
        for (int i = n8 - 40; i <= n8; i += 2) {
            int n9 = i - n6;
            if (n9 < 0 || n9 >= n4) continue;
            for (int j = n7 - 10; j <= n7 + 10; j += 2) {
                int n10 = j - n5;
                if (face < 0) {
                    n10 = n3 - 1 - n10;
                }
                if (n10 < 0 || n10 >= n3 || byArray[n9 * n3 + n10] == 0) continue;
                GokuMuiCombatStats.hit(c_02, 1L);
                nextHit = l2 + 500L;
                return;
            }
        }
    }

    private static void cancel(c_0 c_02, long l2) {
        GokuUiSecretCombat.reset();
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
        GokuUiSecretCombat.cancel(c_02, l2);
    }

    private static void advance(c_0 c_02, long l2) {
        if (state == 6) {
            GokuUiSecretCombat.cancel(boss, l2);
            return;
        }
        since = l2;
        frame = 0;
        last = -1;
        if (++state == 4) {
            GokuUiBossBridge.put(boss, destX, GokuUiSecretCombat.groundY(destX, oldY));
            int n2 = face = DH23Access.x(c_02) >= destX ? 1 : -1;
        }
        if (state == 5) {
            GokuUiSecretCombat.startBalls(l2);
        }
        if (state == 6) {
            loopSince = 0L;
            nextHit = 0L;
        }
    }

    public static boolean tick(c_0 c_02, c_0 c_03, long l2) {
        int n2;
        if (GokuUiCinematicBridge.secret(l2)) {
            return true;
        }
        if (!GokuUiSecretCombat.active() || c_02 != boss) {
            return false;
        }
        if (c_03 == null || DH23Access.hp(c_02) <= 0L || GokuMuiContinueLife.duringAttack(c_03) <= 0L) {
            GokuUiSecretCombat.cancel(c_02, l2);
            return true;
        }
        int n3 = 0;
        while (GokuUiSecretCombat.active() && n3++ < 16) {
            long l3;
            long l4;
            long l5 = Math.max(0L, l2 - since);
            if (state == 5) {
                int n4;
                if (!waveStarted[0] && l5 >= GokuUiSecretCombat.end(5, 0)) {
                    GokuUiSecretCombat.fireWave(0, l2);
                }
                if (waveStarted[0]) {
                    if (!true) {
                        frame = 1;
                        GokuUiSecretCombat.updateBalls(c_03, l2);
                        return true;
                    }
                }
                if (true && firstWaveDone < 0L) {
                    firstWaveDone = l2;
                }
                if (firstWaveDone >= 0L && l2 - firstWaveDone < 0L) {
                    frame = 1;
                    GokuUiSecretCombat.updateBalls(c_03, l2);
                    return true;
                }
                l4 = l2 - firstWaveDone - 0L - pausedAccum;
                l3 = GokuUiSecretCombat.end(5, 1) + l4;
                if (!waveStarted[1] && l3 >= GokuUiSecretCombat.end(5, 2)) {
                    GokuUiSecretCombat.fireWave(1, l2);
                }
                if (waveStarted[1]) {
                    if (!true) {
                        frame = 3;
                        GokuUiSecretCombat.updateBalls(c_03, l2);
                        if (!true) {
                            return true;
                        }
                        l3 = GokuUiSecretCombat.end(5, 1) + l2 - firstWaveDone - 0L - (pausedAccum += l2 - wavePauseAt[1]);
                    }
                }
                if (!waveStarted[2] && l3 >= GokuUiSecretCombat.end(5, 10)) {
                    GokuUiSecretCombat.fireWave(2, l2);
                }
                if (waveStarted[2]) {
                    if (!true) {
                        frame = 11;
                        GokuUiSecretCombat.updateBalls(c_03, l2);
                        if (!true) {
                            return true;
                        }
                        l3 = GokuUiSecretCombat.end(5, 1) + l2 - firstWaveDone - 0L - (pausedAccum += l2 - wavePauseAt[2]);
                    }
                }
                GokuUiSecretCombat.updateBalls(c_03, l2);
                if (arcSince < 0L && l3 >= GokuUiSecretCombat.end(5, 2)) {
                    GokuUiSecretCombat.beginArc(c_03, l2);
                }
                if (arcSince >= 0L) {
                    GokuUiSecretCombat.moveArc(c_03, l2);
                }
                if (l3 >= GokuUiSecretCombat.length(5)) {
                    if (true) {
                        GokuUiBossBridge.put(boss, arcDestX, arcDestY);
                        face = DH23Access.x(c_03) >= arcDestX ? 1 : -1;
                        GokuUiSecretCombat.advance(c_03, l2);
                        continue;
                    }
                }
                for (n4 = 2; n4 < TICKS[5].length - 1 && l3 >= GokuUiSecretCombat.end(5, n4); ++n4) {
                }
                frame = n4;
                return true;
            }
            if (state == 6) {
                l4 = GokuUiSecretCombat.end(6, 1);
                if (l5 < l4) break;
                if (loopSince == 0L) {
                    loopSince = since + l4;
                }
                if ((l3 = Math.max(0L, l2 - loopSince)) < 3000L) {
                    int[] nArray = new int[]{2, 3, 4, 5, 6};
                    long l6 = GokuUiSecretCombat.end(6, 6) - l4;
                    long l7 = l6 > 0L ? l3 % l6 : 0L;
                    long l8 = 0L;
                    int n5 = 2;
                    for (int n6 : nArray) {
                        if (l7 >= (l8 += ((long)TICKS[6][n6] * 1000L + (long)FPS[6] - 1L) / (long)FPS[6])) continue;
                        n5 = n6;
                        break;
                    }
                    frame = n5;
                    GokuUiSecretCombat.damage(c_03, frame, l2);
                    return true;
                }
                long l9 = l3 - 3000L;
                if (l9 >= GokuUiSecretCombat.end(6, 8) - GokuUiSecretCombat.end(6, 6)) {
                    GokuUiSecretCombat.cancel(c_02, l2);
                    return true;
                }
                frame = l9 < ((long)TICKS[6][7] * 1000L + (long)FPS[6] - 1L) / (long)FPS[6] ? 7 : 8;
                return true;
            }
            if (l5 < GokuUiSecretCombat.length(state)) break;
            l4 = since + GokuUiSecretCombat.length(state);
            if (state >= 1 && state <= 3) {
                GokuUiSecretCombat.move(c_03, l4);
            }
            GokuUiSecretCombat.advance(c_03, l4);
        }
        if (!GokuUiSecretCombat.active()) {
            return true;
        }
        long l10 = Math.max(0L, l2 - since);
        for (n2 = 0; n2 < TICKS[state].length - 1 && l10 >= GokuUiSecretCombat.end(state, n2); ++n2) {
        }
        frame = n2;
        if (state >= 1 && state <= 3) {
            GokuUiSecretCombat.move(c_03, l2);
        }
        return true;
    }

    public static boolean render(c_0 c_02, q_0 q_02) {
        if (!GokuUiSecretCombat.active() || c_02 != boss || q_02 == null) {
            return false;
        }
        try {
            GokuUiSecretCombat.alignLastFrames();
            Image image = IMAGES[state][frame];
            if (image == null) {
                GokuUiSecretCombat.IMAGES[GokuUiSecretCombat.state][GokuUiSecretCombat.frame] = image = Image.createImage((String)GokuUiSecretCombat.path(state, frame, ".png"));
            }
            int n2 = W[state][frame];
            int n3 = H[state][frame];
            int n4 = DH23Access.x(c_02) - (face > 0 ? PX[state][frame] : n2 - PX[state][frame]);
            int n5 = DH23Access.ypos(c_02) - PY[state][frame];
            q_02.a(image, 0, 0, n2, n3, face > 0 ? 0 : 2, n4, n5, 20);
            GokuUiSecretCombat.drawTransFX(q_02, DH23Access.x(c_02), DH23Access.ypos(c_02), face);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    static {
        firstWaveDone = -1L;
        pausedAccum = 0L;
        wavePauseAt = new long[]{-1L, -1L, -1L};
        arcSince = -1L;
        state = -1;
        last = -1;
    }

    private static void alignLastFrames() {
        if ((state == 6 || state == 5 && frame >= 13) && impactTarget != null && boss != null) {
            face = DH23Access.x(impactTarget) < DH23Access.x(boss) ? 1 : -1;
        }
    }
}


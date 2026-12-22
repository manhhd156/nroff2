/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.q_0;
import javax.microedition.lcdui.Image;

public final class BeastSkillSixEffects {
    private static final int DUST = 0;
    private static final int BELOW = 1;
    private static final int ABOVE = 2;
    private static final int STRONG = 3;
    private static final String[] PATH = new String[]{"Poeira_Especial_Diagonal", "Hit_Baixo", "Hit_Cima", "Hit_Extremo"};
    private static final int[] COUNT = new int[]{16, 9, 8, 9};
    private static final int[] FPS = new int[]{15, 25, 22, 25};
    private static final int[][] X = new int[][]{new int[0], {42, 60, 67, 68, 64, 62, 64, 65, 61}, {26, 27, 30, 32, 34, 36, 37, 34}, {209, 210, 208, 211, 210, 206, 138, 134, 97}};
    private static final int[][] Y = new int[][]{new int[0], {53, 60, 66, 72, 74, 77, 76, 77, 74}, {32, 33, 36, 38, 40, 42, 43, 39}, {191, 193, 191, 193, 193, 189, 92, 88, 88}};
    private static final Image[][] ART = new Image[4][];
    private static final long[] HITS = new long[12];
    private static final int[] HIT_X = new int[12];
    private static final int[] HIT_Y = new int[12];
    private static final int[] HIT_FACE = new int[12];
    private static int slot;
    private static int beamX;
    private static int beamY;
    private static int beamFace;
    private static long dustAt;

    private BeastSkillSixEffects() {
    }

    public static synchronized void reset() {
        slot = 0;
        dustAt = -1L;
        for (int i = 0; i < HITS.length; ++i) {
            BeastSkillSixEffects.HITS[i] = -1L;
        }
    }

    public static synchronized void begin(int n2, int n3, int n4, long l2) {
        beamFace = n4;
        beamX = n2 - n4 * 225;
        beamY = n3 - 100;
        dustAt = l2;
    }

    public static synchronized void hit(int n2, int n3, int n4, long l2) {
        int n5 = slot++ % HITS.length;
        BeastSkillSixEffects.HITS[n5] = l2;
        BeastSkillSixEffects.HIT_X[n5] = n2;
        BeastSkillSixEffects.HIT_Y[n5] = n3;
        BeastSkillSixEffects.HIT_FACE[n5] = n4;
    }

    private static Image load(int n2, int n3) throws Exception {
        if (ART[n2] == null) {
            BeastSkillSixEffects.ART[n2] = new Image[COUNT[n2]];
        }
        if (ART[n2][n3] == null) {
            BeastSkillSixEffects.ART[n2][n3] = Image.createImage((String)("/x1/beast_intro/skill6/effects/" + PATH[n2] + "/frame_" + (n3 < 10 ? "00" : "0") + n3 + ".png"));
        }
        return ART[n2][n3];
    }

    private static void drawHit(q_0 q_02, int n2, int n3, int n4, int n5, int n6) throws Exception {
        Image image = BeastSkillSixEffects.load(n2, n3);
        int n7 = Math.round((float)X[n2][n3] / 4.0f);
        int n8 = Math.round((float)Y[n2][n3] / 4.0f);
        int n9 = image.getWidth();
        int n10 = image.getHeight();
        q_02.a(image, 0, 0, n9, n10, n6 < 0 ? 2 : 0, n4 - (n6 < 0 ? n9 - n7 : n7), n5 - n8, 20);
    }

    private static void hitSafe(q_0 q_02, int n2, long l2, int n3, int n4, int n5) {
        if (l2 < 0L || l2 >= (long)COUNT[n2] * 1000L / (long)FPS[n2]) {
            return;
        }
        int n6 = Math.min(COUNT[n2] - 1, (int)(l2 * (long)FPS[n2] / 1000L));
        try {
            BeastSkillSixEffects.drawHit(q_02, n2, n6, n3, n4, n5);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void diagonalDust(q_0 q_02, long l2, boolean bl2) {
        if (l2 < 0L || l2 >= (long)COUNT[0] * 1000L / (long)FPS[0]) {
            return;
        }
        int n2 = Math.min(COUNT[0] - 1, (int)(l2 * (long)FPS[0] / 1000L));
        try {
            Image image = BeastSkillSixEffects.load(0, n2);
            int n3 = image.getWidth();
            int n4 = image.getHeight();
            for (int i = 0; i < 4; ++i) {
                if (bl2 && (i & 1) == 0) continue;
                int n5 = i * n3 / 4;
                int n6 = (i + 1) * n3 / 4 - n5;
                int n7 = 55 + i * 75;
                int n8 = 8 + i * 37;
                int n9 = beamX + beamFace * n7;
                int n10 = beamY + n8;
                if (bl2) {
                    n9 -= beamFace * 6;
                    n10 += 10;
                }
                q_02.a(image, n5, 0, n6, n4, beamFace < 0 ? 2 : 0, n9 - n6 / 2, n10 - n4 / 2, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void render(q_0 q_02, long l2) {
        if (q_02 == null) {
            return;
        }
        if (dustAt >= 0L) {
            long l3 = l2 - dustAt;
            BeastSkillSixEffects.diagonalDust(q_02, l3, false);
            BeastSkillSixEffects.diagonalDust(q_02, l3 - 85L, true);
        }
        for (int i = 0; i < HITS.length; ++i) {
            if (HITS[i] < 0L) continue;
            long l4 = l2 - HITS[i];
            BeastSkillSixEffects.hitSafe(q_02, 1, l4, HIT_X[i], HIT_Y[i], HIT_FACE[i]);
            BeastSkillSixEffects.hitSafe(q_02, 2, l4 - 10L, HIT_X[i], HIT_Y[i], HIT_FACE[i]);
            BeastSkillSixEffects.hitSafe(q_02, 3, l4, HIT_X[i], HIT_Y[i], HIT_FACE[i]);
        }
    }

    static {
        dustAt = -1L;
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.q_0;
import javax.microedition.lcdui.Image;

public final class BeastSkillFiveEffects {
    private static final int AURA_LOOP = 0;
    private static final int AURA_RELEASE = 1;
    private static final int GROUND_DUST = 2;
    private static final int HIT_FLASH = 3;
    private static final int[] FPS = new int[]{24, 24, 20, 25};
    private static final int[] COUNTS = new int[]{11, 20, 10, 9};
    private static final String[] FOLDERS = new String[]{"Animation4", "Animation3", "Animation11", "StrongHit"};
    private static final int[][] OX = new int[][]{{27, 50, 57, 65, 70, 71, 72, 74, 75, 77, 76}, {27, 28, 50, 57, 65, 70, 71, 72, 74, 68, 76, 80, 87, 91, 97, 103, 108, 118, 122, 127}, {39, 55, 75, 79, 84, 93, 104, 110, 111, 68}, {113, 113, 113, 113, 113, 113, 122, 121, 103}};
    private static final int[][] OY = new int[][]{{11, 17, 24, 37, 45, 45, 47, 50, 8, 4, 49}, {11, 11, 17, 24, 37, 45, 45, 47, 50, 19, 13, 13, 14, 14, 12, 12, 8, 8, 4, 4}, {14, 23, 25, 25, 25, 17, 18, 15, 9, 2}, {73, 73, 73, 73, 74, 74, 66, 64, 64}};
    private static final Image[][] ART = new Image[4][];
    private static final long[] DUST_AGE = new long[48];
    private static final long[] HIT_AGE = new long[12];
    private static final int[] DUST_X = new int[48];
    private static final int[] DUST_Y = new int[48];
    private static final int[] DUST_FACE = new int[48];
    private static final int[] HIT_X = new int[12];
    private static final int[] HIT_Y = new int[12];
    private static final int[] HIT_FACE = new int[12];
    private static int centerX;
    private static int floorY;
    private static int face;
    private static int dustSlot;
    private static int hitSlot;
    private static int aura;
    private static long auraSince;
    private static long lastDust200;
    private static long lastDust400;

    private BeastSkillFiveEffects() {
    }

    public static synchronized void reset() {
        int n2;
        aura = -1;
        hitSlot = 0;
        dustSlot = 0;
        for (n2 = 0; n2 < DUST_AGE.length; ++n2) {
            BeastSkillFiveEffects.DUST_AGE[n2] = -1L;
        }
        for (n2 = 0; n2 < HIT_AGE.length; ++n2) {
            BeastSkillFiveEffects.HIT_AGE[n2] = -1L;
        }
    }

    public static synchronized void beginBeam(int n2, int n3, int n4, long l2) {
        BeastSkillFiveEffects.reset();
        centerX = n2;
        floorY = n3;
        face = n4;
        aura = 0;
        auraSince = l2;
        lastDust200 = l2 - 200L;
        lastDust400 = l2 - 400L;
    }

    public static synchronized void endBeam(long l2) {
        if (aura != 0) {
            return;
        }
        aura = 1;
        auraSince = l2;
    }

    private static void dust(int n2, int n3, long l2) {
        int n4 = dustSlot++ % DUST_AGE.length;
        BeastSkillFiveEffects.DUST_AGE[n4] = l2;
        BeastSkillFiveEffects.DUST_X[n4] = centerX + n2;
        BeastSkillFiveEffects.DUST_Y[n4] = floorY;
        BeastSkillFiveEffects.DUST_FACE[n4] = n3;
    }

    public static synchronized void beamTick(long l2) {
        if (aura != 0) {
            return;
        }
        if (l2 - lastDust200 >= 200L) {
            lastDust200 = l2;
            BeastSkillFiveEffects.dust(65, 1, l2);
            BeastSkillFiveEffects.dust(160, 1, l2);
            BeastSkillFiveEffects.dust(-65, -1, l2);
            BeastSkillFiveEffects.dust(-160, -1, l2);
        }
        if (l2 - lastDust400 >= 400L) {
            lastDust400 = l2;
            BeastSkillFiveEffects.dust(20, 1, l2);
            BeastSkillFiveEffects.dust(125, 1, l2);
            BeastSkillFiveEffects.dust(-20, -1, l2);
            BeastSkillFiveEffects.dust(-125, -1, l2);
        }
    }

    public static synchronized void strongHit(int n2, int n3, int n4, long l2) {
        int n5 = hitSlot++ % HIT_AGE.length;
        BeastSkillFiveEffects.HIT_AGE[n5] = l2;
        BeastSkillFiveEffects.HIT_X[n5] = n2;
        BeastSkillFiveEffects.HIT_Y[n5] = n3 - 20;
        BeastSkillFiveEffects.HIT_FACE[n5] = n4;
    }

    private static Image image(int n2, int n3) throws Exception {
        if (ART[n2] == null) {
            BeastSkillFiveEffects.ART[n2] = new Image[COUNTS[n2]];
        }
        if (ART[n2][n3] == null) {
            BeastSkillFiveEffects.ART[n2][n3] = Image.createImage((String)("/x1/beast_intro/skill5/effects/" + FOLDERS[n2] + "/frame_" + (n3 < 10 ? "00" : "0") + n3 + ".png"));
        }
        return ART[n2][n3];
    }

    private static void draw(q_0 q_02, int n2, int n3, int n4, int n5, int n6) throws Exception {
        Image image = BeastSkillFiveEffects.image(n2, n3);
        int n7 = image.getWidth();
        int n8 = image.getHeight();
        int n9 = OX[n2][n3];
        q_02.a(image, 0, 0, n7, n8, n6 < 0 ? 2 : 0, n4 - (n6 < 0 ? n7 - n9 : n9), n5 - OY[n2][n3], 20);
    }

    private static void safeDraw(q_0 q_02, int n2, int n3, int n4, int n5, int n6) {
        try {
            BeastSkillFiveEffects.draw(q_02, n2, n3, n4, n5, n6);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void render(q_0 q_02) {
        int n2;
        int n3;
        if (q_02 == null) {
            return;
        }
        long l2 = System.currentTimeMillis();
        if (aura >= 0) {
            long l3 = Math.max(0L, l2 - auraSince);
            int n4 = (int)(l3 * (long)FPS[aura] / 1000L);
            int n5 = COUNTS[aura];
            if (aura == 0 || n4 < n5) {
                int n6 = aura == 0 ? n4 % n5 : n4;
                BeastSkillFiveEffects.safeDraw(q_02, aura, n6, centerX + 18, floorY, face);
                BeastSkillFiveEffects.safeDraw(q_02, aura, n6, centerX - 18, floorY, -face);
            } else {
                aura = -1;
            }
        }
        for (n3 = 0; n3 < DUST_AGE.length; ++n3) {
            if (DUST_AGE[n3] < 0L) continue;
            n2 = (int)((l2 - DUST_AGE[n3]) * (long)FPS[2] / 1000L);
            if (n2 >= COUNTS[2]) {
                BeastSkillFiveEffects.DUST_AGE[n3] = -1L;
                continue;
            }
            BeastSkillFiveEffects.safeDraw(q_02, 2, Math.max(0, n2), DUST_X[n3], DUST_Y[n3], DUST_FACE[n3]);
        }
        for (n3 = 0; n3 < HIT_AGE.length; ++n3) {
            if (HIT_AGE[n3] < 0L) continue;
            n2 = (int)((l2 - HIT_AGE[n3]) * (long)FPS[3] / 1000L);
            if (n2 >= COUNTS[3]) {
                BeastSkillFiveEffects.HIT_AGE[n3] = -1L;
                continue;
            }
            BeastSkillFiveEffects.safeDraw(q_02, 3, Math.max(0, n2), HIT_X[n3], HIT_Y[n3], HIT_FACE[n3]);
        }
    }

    static {
        aura = -1;
        BeastSkillFiveEffects.reset();
    }
}


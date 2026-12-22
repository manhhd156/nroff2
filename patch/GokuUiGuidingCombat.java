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
import patch.GokuUiEffectLayer;
import patch.GokuUiFlight;

public final class GokuUiGuidingCombat {
    private static final int[][] W = new int[][]{{33, 41, 48, 47, 49, 50, 46, 47, 49, 50, 49, 45}, {31, 32}, {32, 34, 40, 45, 48, 48, 54, 48, 49, 34, 29, 30, 27, 29, 29, 32, 44, 47, 48, 31, 32, 31, 25, 31}, {58, 68, 94, 105, 113, 135, 149, 152, 124, 136, 147, 143, 115, 130, 144, 150, 152, 109, 121, 136, 143, 81, 83, 31}};
    private static final int[][] H = new int[][]{{57, 66, 70, 76, 82, 83, 68, 76, 82, 83, 80, 88}, {53, 61}, {60, 58, 58, 58, 58, 58, 58, 58, 58, 58, 58, 58, 59, 58, 58, 58, 58, 58, 58, 53, 61, 54, 52, 50}, {52, 58, 65, 75, 80, 112, 123, 128, 139, 145, 147, 123, 139, 143, 141, 145, 124, 139, 143, 100, 123, 139, 143, 55}};
    private static final int[][] PX = new int[][]{{15, 23, 28, 25, 26, 26, 27, 25, 26, 26, 28, 22}, {15, 17}, {18, 17, 22, 22, 24, 24, 24, 24, 22, 17, 15, 15, 12, 15, 15, 15, 21, 23, 24, 15, 17, 15, 10, 11}, {26, 32, 46, 50, 55, 65, 71, 73, 54, 60, 69, 63, 50, 55, 65, 71, 73, 47, 58, 61, 63, 36, 37, 14}};
    private static final int[][] PY = new int[][]{{56, 64, 67, 71, 74, 75, 67, 71, 74, 75, 72, 81}, {55, 60}, {60, 58, 58, 58, 58, 58, 58, 58, 58, 58, 58, 58, 59, 58, 58, 58, 58, 58, 58, 55, 60, 54, 52, 50}, {52, 52, 56, 65, 74, 95, 99, 100, 106, 108, 106, 102, 109, 111, 111, 112, 100, 106, 108, 100, 102, 109, 111, 55}};
    private static final int[][] T = new int[][]{{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1}, {3, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}};
    private static final int[] FPS = new int[]{17, 15, 17, 23};
    private static final Image[][] IMAGES = new Image[][]{new Image[12], new Image[2], new Image[24], new Image[24]};
    private static final byte[][] MASKS = new byte[24][];
    private static c_0 owner;
    private static int part;
    private static int frame;
    private static int dir;
    private static int lastEnded;
    private static int startX;
    private static int startY;
    private static int otherX;
    private static int airX;
    private static int airY;
    private static int landY;
    private static long since;

    private static int abs(int n2) {
        return n2 < 0 ? -n2 : n2;
    }

    public static boolean active() {
        return part >= 0 && owner != null;
    }

    public static void reset() {
        part = -1;
        owner = null;
        frame = 0;
        lastEnded = -1;
    }

    public static void arm(c_0 c_02, c_0 c_03, long l2) {
        GokuUiGuidingCombat.reset();
        if (c_02 == null || c_03 == null) {
            return;
        }
        owner = c_02;
        part = 0;
        since = l2;
        startX = DH23Access.x(c_02);
        startY = DH23Access.ypos(c_02);
        dir = DH23Access.x(c_03) >= startX ? 1 : -1;
    }

    private static int tickTime(int n2, int n3) {
        return Math.max(1, T[n2][n3]) * 1000 / FPS[n2];
    }

    private static long duration(int n2) {
        long l2 = 0L;
        for (int i = 0; i < T[n2].length; ++i) {
            l2 += (long)GokuUiGuidingCombat.tickTime(n2, i);
        }
        return l2;
    }

    private static void landing(c_0 c_02, long l2) {
        GokuUiGuidingCombat.reset();
        if (c_02 != null) {
            try {
                GokuUiFlight.forceGroundLightLanding(c_02, l2);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    public static void onMissingTarget(c_0 c_02, long l2) {
        GokuUiGuidingCombat.landing(c_02, l2);
    }

    private static int floorAt(int n2, int n3) {
        int n4 = Math.min(ba.pN - 4, n3 + 380);
        for (int i = Math.max(85, n3); i < n4; i += 2) {
            try {
                if (!ba.c(n2, i, 2)) continue;
                return i;
            }
            catch (Throwable throwable) {
                break;
            }
        }
        return Math.max(n3, startY);
    }

    private static void enter(int n2, c_0 c_02, c_0 c_03, long l2) {
        part = n2;
        since = l2;
        frame = 0;
        lastEnded = -1;
        if (n2 == 1) {
            int n3;
            int n4 = DH23Access.x(c_03);
            int n5 = DH23Access.x(c_02);
            otherX = n4 + (n5 < n4 ? 64 : -64);
            otherX = Math.max(30, Math.min(ba.pM - 30, otherX));
            landY = n3 = GokuUiGuidingCombat.floorAt(otherX, DH23Access.ypos(c_03) - 50);
        }
        if (n2 == 2) {
            int n6 = dir = DH23Access.x(c_03) > DH23Access.x(c_02) ? 1 : -1;
        }
        if (n2 == 3) {
            dir = DH23Access.x(c_03) > DH23Access.x(c_02) ? 1 : -1;
            landY = GokuUiGuidingCombat.floorAt(airX, DH23Access.ypos(c_02));
        }
    }

    private static void atFrame(c_0 c_02, c_0 c_03, int n2) {
        int n3;
        if (part == 1 && n2 == 1) {
            n3 = GokuUiGuidingCombat.floorAt(otherX, DH23Access.ypos(c_03) - 60);
            GokuUiBossBridge.put(c_02, otherX, n3);
        }
        if (part == 2 && n2 == 20) {
            n3 = DH23Access.x(c_03);
            int n4 = DH23Access.ypos(c_03);
            airX = n3 + (DH23Access.x(c_02) < n3 ? -35 : 35);
            airY = Math.max(90, n4 - 82);
            GokuUiBossBridge.put(c_02, airX, airY);
        }
        if (part == 3 && n2 == 20) {
            landY = GokuUiGuidingCombat.floorAt(DH23Access.x(c_02), DH23Access.ypos(c_02));
        }
    }

    private static void damage(c_0 c_02, int n2) {
        int n3;
        int n4;
        if (c_02 == null || DH23Access.hp(c_02) <= 0L) {
            return;
        }
        int n5 = W[3][n2];
        int n6 = H[3][n2];
        byte[] byArray = MASKS[n2];
        if (byArray == null) {
            String string = "/x1/gokuui_z/guiding/m3_" + (n2 < 10 ? "0" : "") + n2 + ".bin";
            try {
                InputStream inputStream = GokuUiGuidingCombat.class.getResourceAsStream(string);
                if (inputStream != null) {
                    byArray = new byte[n5 * n6];
                    for (n3 = 0; n3 < byArray.length && (n4 = inputStream.read(byArray, n3, byArray.length - n3)) > 0; n3 += n4) {
                    }
                    inputStream.close();
                    GokuUiGuidingCombat.MASKS[n2] = byArray;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        if (byArray == null) {
            return;
        }
        int n7 = DH23Access.x(owner) - (dir > 0 ? PX[3][n2] : n5 - PX[3][n2]);
        int n8 = DH23Access.ypos(owner) - PY[3][n2];
        n3 = DH23Access.x(c_02);
        n4 = DH23Access.ypos(c_02);
        for (int i = n4 - 46; i <= n4; i += 3) {
            for (int j = n3 - 10; j <= n3 + 10; j += 3) {
                int n9 = dir > 0 ? j - n7 : n5 - 1 - (j - n7);
                int n10 = i - n8;
                if (n9 < 0 || n9 >= n5 || n10 < 0 || n10 >= n6 || byArray[n10 * n5 + n9] == 0) continue;
                GokuMuiCombatStats.hit(c_02, 1L);
                GokuUiEffectLayer.guide(c_02, n2);
                return;
            }
        }
    }

    public static boolean tick(c_0 c_02, c_0 c_03, long l2) {
        if (!GokuUiGuidingCombat.active() || c_02 != owner) {
            return false;
        }
        if (c_03 == null || GokuMuiContinueLife.duringAttack(c_03) <= 0L) {
            GokuUiGuidingCombat.landing(c_02, l2);
            return true;
        }
        int n2 = 0;
        while (GokuUiGuidingCombat.active() && n2++ < 5) {
            int n3;
            int n4;
            long l3;
            long l4 = Math.max(0L, l2 - since);
            if (l4 >= (l3 = GokuUiGuidingCombat.duration(part))) {
                for (n4 = lastEnded + 1; n4 < T[part].length; ++n4) {
                    GokuUiGuidingCombat.atFrame(c_02, c_03, n4);
                    if (part != 3 || (n4 < 4 || n4 > 8) && (n4 < 12 || n4 > 15)) continue;
                    GokuUiGuidingCombat.damage(c_03, n4);
                }
                if (part == 3) {
                    GokuUiGuidingCombat.landing(c_02, l2);
                    break;
                }
                GokuUiGuidingCombat.enter(part + 1, c_02, c_03, since + l3);
                continue;
            }
            n4 = 0;
            long l5 = 0L;
            for (n3 = 0; n3 < T[part].length; ++n3) {
                if (l4 >= (l5 += (long)GokuUiGuidingCombat.tickTime(part, n3))) continue;
                n4 = n3;
                break;
            }
            n3 = lastEnded + 1;
            while (n3 < n4) {
                GokuUiGuidingCombat.atFrame(c_02, c_03, n3);
                if (part == 3 && (n3 >= 4 && n3 <= 8 || n3 >= 12 && n3 <= 15)) {
                    GokuUiGuidingCombat.damage(c_03, n3);
                }
                lastEnded = n3++;
            }
            if (n4 != frame) {
                GokuUiGuidingCombat.atFrame(c_02, c_03, n4);
            }
            frame = n4;
            if (part != 3 || n4 < 20) break;
            long l6 = 0L;
            for (int i = 0; i < 20; ++i) {
                l6 += (long)GokuUiGuidingCombat.tickTime(3, i);
            }
            long l7 = 0L;
            for (int i = 20; i < 24; ++i) {
                l7 += (long)GokuUiGuidingCombat.tickTime(3, i);
            }
            double d2 = Math.min(1.0, Math.max(0.0, (double)(l4 - l6) / (double)l7));
            int n5 = airY + (int)Math.round((double)(landY - airY) * d2);
            GokuUiBossBridge.put(c_02, DH23Access.x(c_02), n5);
            break;
        }
        return true;
    }

    public static boolean render(c_0 c_02, q_0 q_02) {
        if (!GokuUiGuidingCombat.active() || c_02 != owner || q_02 == null) {
            return false;
        }
        try {
            Image image = IMAGES[part][frame];
            if (image == null) {
                GokuUiGuidingCombat.IMAGES[GokuUiGuidingCombat.part][GokuUiGuidingCombat.frame] = image = Image.createImage((String)("/x1/gokuui_z/guiding/p" + part + "_" + (frame < 10 ? "0" : "") + frame + ".png"));
            }
            int n2 = W[part][frame];
            int n3 = H[part][frame];
            int n4 = PX[part][frame];
            int n5 = PY[part][frame];
            int n6 = DH23Access.x(c_02) - (dir > 0 ? n4 : n2 - n4);
            int n7 = DH23Access.ypos(c_02) - n5;
            q_02.a(image, 0, 0, n2, n3, dir > 0 ? 0 : 2, n6, n7, 20);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    static {
        part = -1;
        frame = 0;
        dir = 1;
        lastEnded = -1;
    }
}


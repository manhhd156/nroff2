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
import patch.GokuUiStuckRecovery;

public final class GokuUiFlight {
    private static final int OFF = 0;
    private static final int TAKEOFF = 1;
    private static final int START = 2;
    private static final int DASH = 3;
    private static final int HOVER = 4;
    private static final int DESCEND = 5;
    private static final int LAND = 6;
    private static final int SPEED = 310;
    private static final int TAKEOFF_PX = 72;
    private static final int STOP = 40;
    private static int mode = 0;
    private static int face = 1;
    private static int touchdownY = -1;
    private static long modeSince = 0L;
    private static long lastMs = 0L;
    private static long airSince = 0L;
    private static long groundSince = 0L;
    private static long pendingSince = 0L;
    private static long moveCarry = 0L;
    private static int candidateY = 0;
    private static final Image[][] images = new Image[4][];
    private static final int[][] W = new int[][]{{30, 44, 28, 28}, {51, 62, 67, 63}, {79, 77}, {31, 37}};
    private static final int[][] H = new int[][]{{58, 47, 54, 60}, {54, 60, 61, 60}, {81, 87}, {45, 43}};
    private static final int[][] PX = new int[][]{{14, 21, 11, 10}, {23, 29, 34, 31}, {60, 58}, {15, 18}};
    private static final int[][] PY = new int[][]{{58, 47, 54, 59}, {48, 50, 51, 47}, {55, 58}, {45, 43}};
    private static final String[] PREFIX = new String[]{"Pulando_0", "Dash_Start_0", "Dash_0", "CaidoAposPulo_0"};
    private static final int[] FPS = new int[]{12, 18, 15, 8};

    private GokuUiFlight() {
    }

    private static int clamp(int n2, int n3, int n4) {
        return n2 < n3 ? n3 : (n2 > n4 ? n4 : n2);
    }

    private static int abs(int n2) {
        return n2 < 0 ? -n2 : n2;
    }

    private static boolean solid(int n2, int n3) {
        if (n2 < 0 || n2 >= ba.pM || n3 < 0 || n3 >= ba.pN) {
            return true;
        }
        try {
            return ba.c(n2, n3, 2);
        }
        catch (Throwable throwable) {
            return true;
        }
    }

    private static boolean clear(int n2, int n3) {
        if (n2 < 34 || n2 > ba.pM - 34 || n3 < 68 || n3 > ba.pN - 72) {
            return false;
        }
        for (int i = -8; i <= 8; i += 8) {
            for (int j = 3; j <= 63; j += 6) {
                if (!GokuUiFlight.solid(n2 + i, n3 - j)) continue;
                return false;
            }
        }
        return true;
    }

    private static void put(c_0 c_02, int n2, int n3) {
        c_02.var_int_p = n2;
        c_02.var_int_g = n2;
        c_02.var_int_q = n3;
        c_02.var_int_h = n3;
    }

    private static boolean playerGrounded(c_0 c_02) {
        for (int i = 1; i <= 8; ++i) {
            if (!GokuUiFlight.solid(c_02.var_int_p, c_02.var_int_q + i) && (!GokuUiFlight.solid(c_02.var_int_p - 5, c_02.var_int_q + i) || !GokuUiFlight.solid(c_02.var_int_p + 5, c_02.var_int_q + i))) continue;
            return true;
        }
        return false;
    }

    private static int playerGroundGap(c_0 c_02) {
        int n2 = ba.pN - 72;
        for (int i = c_02.var_int_q + 9; i <= n2; i += 3) {
            if (!GokuUiFlight.solid(c_02.var_int_p, i) && (!GokuUiFlight.solid(c_02.var_int_p - 5, i) || !GokuUiFlight.solid(c_02.var_int_p + 5, i))) continue;
            return i - c_02.var_int_q;
        }
        return n2 - c_02.var_int_q + 100;
    }

    private static int groundBelow(int n2, int n3) {
        int n4 = ba.pN - 72;
        for (int i = n3; i <= n4; i += 2) {
            if (i < 68 || !GokuUiFlight.solid(n2 - 6, i + 2) || !GokuUiFlight.solid(n2 + 6, i + 2) || !GokuUiFlight.clear(n2, i)) continue;
            return i;
        }
        return -1;
    }

    private static void enter(int n2, long l2) {
        mode = n2;
        modeSince = l2;
        moveCarry = 0L;
    }

    public static void reset() {
        mode = 0;
        airSince = 0L;
        pendingSince = 0L;
        groundSince = 0L;
        lastMs = 0L;
        touchdownY = -1;
        moveCarry = 0L;
    }

    private static boolean playerFlying(c_0 c_02, long l2) {
        if (c_02 == null) {
            pendingSince = 0L;
            return false;
        }
        if (GokuUiFlight.playerGrounded(c_02)) {
            pendingSince = 0L;
            return false;
        }
        int n2 = GokuUiFlight.playerGroundGap(c_02);
        if (n2 < 45 || c_02.var_int_q < 72 || c_02.var_int_q > ba.pN - 100) {
            pendingSince = 0L;
            return false;
        }
        if (pendingSince == 0L) {
            pendingSince = l2;
            candidateY = c_02.var_int_q;
        }
        long l3 = n2 >= 75 ? 700L : 1100L;
        return l2 - pendingSince >= l3;
    }

    private static int distStep(int n2, long l2) {
        if (l2 < 0L) {
            l2 = 0L;
        }
        if (l2 > 100L) {
            l2 = 100L;
        }
        int n3 = (int)((moveCarry += (long)n2 * l2) / 1000L);
        moveCarry %= 1000L;
        return GokuUiFlight.clamp(n3, 0, 40);
    }

    private static boolean moveToward(c_0 c_02, int n2, int n3, int n4) {
        int n5;
        int n6;
        int n7 = n2 - c_02.var_int_p;
        int n8 = n3 - c_02.var_int_q;
        double d2 = Math.sqrt((double)n7 * (double)n7 + (double)n8 * (double)n8);
        if (d2 < 0.5) {
            return false;
        }
        double d3 = (double)n7 / d2;
        double d4 = (double)n8 / d2;
        int n9 = c_02.var_int_p;
        int n10 = c_02.var_int_q;
        double d5 = c_02.var_int_p;
        double d6 = c_02.var_int_q;
        for (int i = 0; i < n4 && GokuUiFlight.clear(n6 = (int)Math.round(d5 += d3), n5 = (int)Math.round(d6 += d4)); ++i) {
            GokuUiFlight.put(c_02, n6, n5);
        }
        return c_02.var_int_p != n9 || c_02.var_int_q != n10;
    }

    private static void moveVertical(c_0 c_02, int n2, int n3) {
        int n4 = n2 < c_02.var_int_q ? -1 : 1;
        for (int i = 0; i < n3 && c_02.var_int_q != n2; ++i) {
            int n5 = c_02.var_int_q + n4;
            if (n4 < 0 && n5 < n2 || n4 > 0 && n5 > n2) {
                n5 = n2;
            }
            if (!GokuUiFlight.clear(c_02.var_int_p, n5)) break;
            GokuUiFlight.put(c_02, c_02.var_int_p, n5);
        }
    }

    private static boolean tickCore(c_0 c_02, c_0 c_03, long l2, long l3) {
        boolean bl2;
        if (mode == 5 && GokuUiStuckRecovery.recoverDescent(c_02, c_03, l2, modeSince)) {
            GokuUiFlight.enter(6, l2);
            return true;
        }
        if (c_02 == null || c_03 == null) {
            GokuUiFlight.reset();
            return false;
        }
        if (lastMs != 0L && (l2 < lastMs || l2 - lastMs > 2500L)) {
            GokuUiFlight.reset();
        }
        lastMs = l2;
        boolean bl3 = GokuUiFlight.playerFlying(c_03, l2);
        if (mode == 0) {
            if (!bl3) {
                return false;
            }
            if (!GokuUiFlight.clear(c_02.var_int_p, c_02.var_int_q - 2)) {
                return false;
            }
            face = c_03.var_int_p >= c_02.var_int_p ? 1 : -1;
            GokuUiFlight.enter(1, l2);
            airSince = l2;
            groundSince = 0L;
            return true;
        }
        if (c_03.var_int_p != c_02.var_int_p) {
            int n2 = face = c_03.var_int_p > c_02.var_int_p ? 1 : -1;
        }
        if (GokuUiFlight.playerGrounded(c_03)) {
            if (groundSince == 0L) {
                groundSince = l2;
            }
        } else {
            groundSince = 0L;
        }
        boolean bl4 = bl2 = groundSince != 0L && l2 - groundSince >= 250L;
        if (mode == 1) {
            int n3 = GokuUiFlight.distStep(215, l3);
            if (n3 > 0) {
                GokuUiFlight.moveVertical(c_02, c_02.var_int_q - n3, n3);
            }
            if (l2 - modeSince >= 335L) {
                if (!GokuUiFlight.clear(c_02.var_int_p, c_02.var_int_q)) {
                    GokuUiFlight.enter(5, l2);
                } else {
                    GokuUiFlight.enter(2, l2);
                }
            }
            return true;
        }
        if (mode == 2) {
            if (bl2) {
                GokuUiFlight.enter(5, l2);
                return true;
            }
            if (l2 - modeSince >= 222L) {
                GokuUiFlight.enter(3, l2);
            }
            return true;
        }
        if (mode == 3 || mode == 4) {
            int n4;
            if (bl2) {
                GokuUiFlight.enter(5, l2);
                return true;
            }
            int n5 = c_03.var_int_p - c_02.var_int_p;
            int n6 = c_03.var_int_q - c_02.var_int_q;
            int n7 = n5 * n5 + n6 * n6;
            if (n7 <= 1600) {
                if (mode != 4) {
                    GokuUiFlight.enter(4, l2);
                }
                return true;
            }
            if (mode == 4) {
                if (l2 - modeSince < 450L) {
                    return true;
                }
                GokuUiFlight.enter(3, l2);
            }
            if ((n4 = GokuUiFlight.distStep(310, l3)) > 0 && !GokuUiFlight.moveToward(c_02, c_03.var_int_p, c_03.var_int_q, n4)) {
                int n8 = c_02.var_int_q;
                GokuUiFlight.moveVertical(c_02, c_02.var_int_q - 12, 12);
                if (n8 == c_02.var_int_q) {
                    GokuUiFlight.enter(4, l2);
                }
            }
            return true;
        }
        if (mode == 5) {
            int n9;
            int n10 = GokuUiFlight.clamp(c_03.var_int_p, 34, ba.pM - 34);
            int n11 = n10 - c_02.var_int_p;
            if (GokuUiFlight.abs(n11) > 8 && (n9 = GokuUiFlight.distStep(200, l3)) > 0) {
                GokuUiFlight.moveToward(c_02, n10, c_02.var_int_q, n9);
            }
            if ((n9 = GokuUiFlight.groundBelow(c_02.var_int_p, c_02.var_int_q)) < 0) {
                return true;
            }
            touchdownY = n9;
            int n12 = GokuUiFlight.distStep(225, l3);
            if (n12 > 0) {
                GokuUiFlight.moveVertical(c_02, touchdownY, n12);
            }
            if (GokuUiFlight.abs(c_02.var_int_q - touchdownY) <= 1) {
                GokuUiFlight.enter(6, l2);
            }
            return true;
        }
        if (mode == 6) {
            if (l2 - modeSince >= 250L) {
                GokuUiFlight.reset();
                return false;
            }
            return true;
        }
        GokuUiFlight.reset();
        return false;
    }

    private static void draw(q_0 q_02, c_0 c_02, int n2, int n3) {
        try {
            if (images[n2] == null) {
                GokuUiFlight.images[n2] = new Image[W[n2].length];
            }
            if (images[n2][n3] == null) {
                GokuUiFlight.images[n2][n3] = Image.createImage((String)("/x1/gokuui_z/move/" + PREFIX[n2] + n3 + ".png"));
            }
            int n4 = W[n2][n3];
            int n5 = H[n2][n3];
            int n6 = PX[n2][n3];
            int n7 = PY[n2][n3];
            int n8 = face < 0 ? 2 : 0;
            int n9 = c_02.var_int_p - (face < 0 ? n4 - n6 : n6);
            int n10 = c_02.var_int_q - n7;
            q_02.a(images[n2][n3], 0, 0, n4, n5, n8, n9, n10, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean render(c_0 c_02, q_0 q_02) {
        if (mode == 0 || c_02 == null || q_02 == null) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        int n2 = 0;
        int n3 = 0;
        if (mode == 1) {
            n2 = 0;
            n3 = GokuUiFlight.clamp((int)((l2 - modeSince) * 12L / 1000L), 0, 3);
        } else if (mode == 2) {
            n2 = 1;
            n3 = GokuUiFlight.clamp((int)((l2 - modeSince) * 18L / 1000L), 0, 3);
        } else if (mode == 3) {
            n2 = 2;
            n3 = (int)((l2 - modeSince) * 15L / 1000L % 2L);
        } else if (mode == 4) {
            n2 = 0;
            n3 = 2;
        } else if (mode == 5) {
            n2 = 0;
            n3 = 3;
        } else if (mode == 6) {
            n2 = 3;
            n3 = GokuUiFlight.clamp((int)((l2 - modeSince) * 8L / 1000L), 0, 1);
        }
        GokuUiFlight.draw(q_02, c_02, n2, n3);
        return true;
    }

    public static int modeForTest() {
        return mode;
    }

    public static void forceGroundLightLanding(c_0 c_02, long l2) {
        if (c_02 == null) {
            return;
        }
        if (mode != 5 && mode != 6) {
            GokuUiFlight.reset();
            GokuUiFlight.enter(5, l2);
            lastMs = l2;
        }
    }

    public static boolean emergencyLandingTick(c_0 c_02, long l2, long l3) {
        block4: {
            block6: {
                block5: {
                    if (c_02 == null) break block4;
                    if (mode == 5) break block5;
                    if (mode != 6) break block4;
                    if (l2 - modeSince >= 250L) {
                        GokuUiFlight.reset();
                        return false;
                    }
                    break block6;
                }
                lastMs = l2;
                int n2 = GokuUiFlight.groundBelow(c_02.var_int_p, c_02.var_int_q);
                if (n2 < 0) {
                    n2 = ba.pN - 72;
                }
                touchdownY = n2;
                int n3 = GokuUiFlight.distStep(225, l3);
                if (n3 > 0) {
                    GokuUiFlight.moveVertical(c_02, n2, n3);
                }
                if (Math.abs(c_02.var_int_q - n2) <= 1) {
                    GokuUiFlight.enter(6, l2);
                }
            }
            return true;
        }
        return false;
    }

    public static boolean tick(c_0 c_02, c_0 c_03, long l2, long l3) {
        if (!(mode != 5 && mode != 6 || c_03 != null && DH23Access.hp(c_03) > 0L)) {
            return GokuUiFlight.emergencyLandingTick(c_02, l2, l3);
        }
        return GokuUiFlight.tickCore(c_02, c_03, l2, l3);
    }
}


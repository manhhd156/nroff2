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

public final class GokuUiEffectLayer {
    private static final String[] NAME = new String[]{"guide_p1", "guide_p2", "guide_p3", "guide_e2", "rising", "rochas"};
    private static final int[] COUNT = new int[]{2, 3, 2, 7, 2, 18};
    private static final int[] FPS = new int[]{17, 17, 17, 10, 15, 18};
    private static final Image[][] cache = new Image[][]{new Image[2], new Image[3], new Image[2], new Image[7], new Image[2], new Image[18]};
    private static final int SLOTS = 12;
    private static final int[] types = new int[12];
    private static final int[] xs = new int[12];
    private static final int[] ys = new int[12];
    private static final long[] since = new long[12];
    private static final c_0[] targets = new c_0[12];
    private static long lastDraw = -1L;
    private static long lastGround = -1L;
    private static c_0 groundOwner;

    private GokuUiEffectLayer() {
    }

    private static void spawn(int n2, c_0 c_02, int n3, int n4) {
        long l2 = System.currentTimeMillis();
        int n5 = -1;
        long l3 = Long.MAX_VALUE;
        for (int i = 0; i < 12; ++i) {
            if (since[i] == 0L || l2 - since[i] >= (long)COUNT[types[i]] * 1000L / (long)FPS[types[i]] + 150L) {
                n5 = i;
                break;
            }
            if (since[i] >= l3) continue;
            l3 = since[i];
            n5 = i;
        }
        GokuUiEffectLayer.types[n5] = n2;
        GokuUiEffectLayer.targets[n5] = c_02;
        GokuUiEffectLayer.xs[n5] = n3;
        GokuUiEffectLayer.ys[n5] = n4;
        GokuUiEffectLayer.since[n5] = l2;
    }

    public static void guide(c_0 c_02, int n2) {
        int n3;
        int n4 = n2 == 4 ? 0 : (n2 == 6 ? 1 : (n2 == 8 ? 2 : (n3 = n2 == 12 ? 3 : -1)));
        if (n3 >= 0 && c_02 != null) {
            GokuUiEffectLayer.spawn(n3, c_02, 0, 0);
        }
    }

    public static void rising(c_0 c_02, int n2, int n3) {
        if (n2 == 0 && n3 == 9 && c_02 != null) {
            GokuUiEffectLayer.spawn(4, c_02, 0, 0);
        }
    }

    private static void ground(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        long l2 = System.currentTimeMillis();
        if (groundOwner == c_02 && l2 - lastGround < 180L) {
            return;
        }
        groundOwner = c_02;
        lastGround = l2;
        GokuUiEffectLayer.spawn(5, null, DH23Access.x(c_02), DH23Access.ypos(c_02));
    }

    public static void heavyGround(c_0 c_02, int n2, int n3) {
        if (n2 == 0 && n3 == 4 || n2 == 1 && (n3 == 3 || n3 == 6)) {
            GokuUiEffectLayer.ground(c_02);
        }
    }

    public static void lightGround(c_0 c_02, int n2, int n3) {
        if (n2 == 2 && n3 == 12) {
            GokuUiEffectLayer.ground(c_02);
        }
    }

    public static void render(q_0 q_02) {
        if (q_02 == null) {
            return;
        }
        long l2 = System.currentTimeMillis();
        if (l2 == lastDraw) {
            return;
        }
        lastDraw = l2;
        for (int i = 0; i < 12; ++i) {
            if (since[i] == 0L) continue;
            long l3 = l2 - since[i];
            int n2 = types[i];
            int n3 = (int)(l3 * (long)FPS[n2] / 1000L);
            if (n3 < 0 || n3 >= COUNT[n2]) {
                GokuUiEffectLayer.since[i] = 0L;
                GokuUiEffectLayer.targets[i] = null;
                continue;
            }
            try {
                int n4;
                Image image = cache[n2][n3];
                if (image == null) {
                    String string = n3 < 10 ? "0" + n3 : "" + n3;
                    GokuUiEffectLayer.cache[n2][n3] = image = Image.createImage((String)("/x1/gokuui_z/effectpatch/" + NAME[n2] + "_" + string + ".png"));
                }
                int n5 = targets[i] == null ? xs[i] : DH23Access.x(targets[i]);
                int n6 = n4 = targets[i] == null ? ys[i] : DH23Access.ypos(targets[i]) - 24;
                if (n2 == 5) {
                    n4 -= 3;
                }
                q_02.a(image, n5 - image.getWidth() / 2, n4 - image.getHeight() / 2, 20);
                continue;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }
}


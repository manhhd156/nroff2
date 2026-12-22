/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.ai_0;
import a.c_0;
import a.q_0;
import javax.microedition.lcdui.Image;
import patch.ServerGameClock;

public final class BlackRoseFinisherSupport {
    private static final long CUT_START = 6900L;
    private static final long FRAME_MS = 72L;
    private static final int FRAME_COUNT = 28;
    private static final long CUT_END = 8916L;
    private static final long KILL_AT = 8772L;
    private static final long TRACK_END = 8995L;
    private static c_0 boss;
    private static c_0 player;
    private static long skillStartedAt;
    private static boolean tracking;
    private static boolean cutLocked;
    private static boolean killed;
    private static int frozenPlayerX;
    private static int frozenPlayerY;
    private static int cachedFrame;
    private static Image cachedImage;
    private static Image dimImage;

    private BlackRoseFinisherSupport() {
    }

    public static void update(c_0 c_02, c_0 c_03, long l2) {
        long l3;
        if (c_02 == null || c_03 == null || c_02.var_long_c <= 0L) {
            BlackRoseFinisherSupport.clear();
            return;
        }
        if (!tracking || c_02 != boss || c_03 != player || l2 < skillStartedAt || l2 - skillStartedAt > 9795L) {
            BlackRoseFinisherSupport.begin(c_02, c_03, l2);
        }
        if ((l3 = l2 - skillStartedAt) >= 6900L && l3 < 8995L) {
            if (!cutLocked) {
                frozenPlayerX = c_03.var_int_p;
                frozenPlayerY = c_03.var_int_q;
                cutLocked = true;
            }
            c_03.var_int_p = frozenPlayerX;
            c_03.var_int_q = frozenPlayerY;
        }
        if (!killed && l3 >= 8772L) {
            BlackRoseFinisherSupport.kill(c_03);
            killed = true;
        }
        if (l3 >= 8995L) {
            tracking = false;
            cutLocked = false;
            cachedFrame = -1;
            cachedImage = null;
        }
    }

    private static void begin(c_0 c_02, c_0 c_03, long l2) {
        boss = c_02;
        player = c_03;
        skillStartedAt = l2;
        tracking = true;
        cutLocked = false;
        killed = false;
        cachedFrame = -1;
        cachedImage = null;
    }

    public static void chip(c_0 c_02, long l2) {
        long l3;
        if (c_02 == null || c_02.var_long_c <= 1L) {
            return;
        }
        long l4 = c_02.var_long_d > 0L ? c_02.var_long_d : c_02.var_long_c;
        long l5 = l4 / 10000L * 400L + l4 % 10000L * 400L / 10000L;
        if (l5 < 1L) {
            l5 = 1L;
        }
        if (l5 > (l3 = c_02.var_long_c - 1L)) {
            l5 = l3;
        }
        if (l5 > 0L) {
            c_02.var_long_c -= l5;
        }
        if (c_02.var_long_c < 1L) {
            c_02.var_long_c = 1L;
        }
    }

    private static void kill(c_0 c_02) {
        if (c_02 == null || c_02.var_long_c <= 0L) {
            return;
        }
        long l2 = c_02.var_long_c;
        try {
            c_02.a(l2, 0L, false, false);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (c_02.var_long_c > 0L) {
            try {
                c_02.var_long_c = 0L;
                c_02.y();
            }
            catch (Throwable throwable) {
                c_02.var_long_c = 0L;
            }
        }
    }

    public static void paintTop(q_0 q_02) {
        Image image;
        int n2;
        if (!tracking || q_02 == null || boss == null || player == null) {
            return;
        }
        long l2 = ServerGameClock.nowMillis() - skillStartedAt;
        if (l2 >= 8996L) {
            BlackRoseFinisherSupport.clear();
            return;
        }
        if (l2 < 6900L || l2 >= 8996L) {
            return;
        }
        int n3 = q_02.i();
        int n4 = q_02.j();
        if (n3 != 0 || n4 != 0) {
            q_02.e(-n3, -n4);
        }
        q_02.f(0, 0, ai_0.jZ, ai_0.ka);
        Image image2 = BlackRoseFinisherSupport.loadDim();
        if (image2 != null) {
            q_02.a(image2, ai_0.jZ / 2, ai_0.ka / 2, 3);
        }
        if ((n2 = (int)((l2 - 6900L) / 72L)) < 0) {
            n2 = 0;
        }
        if (n2 >= 28) {
            n2 = 27;
        }
        if ((image = BlackRoseFinisherSupport.loadFrame(n2)) != null) {
            q_02.a(image, ai_0.jZ / 2, ai_0.ka / 2, 3);
        }
    }

    private static Image loadFrame(int n2) {
        if (n2 == cachedFrame && cachedImage != null) {
            return cachedImage;
        }
        try {
            String string = n2 < 10 ? "0" + n2 : String.valueOf(n2);
            cachedImage = Image.createImage((String)("/x1/blackrose/finisher/gb_" + string + ".png"));
            cachedFrame = n2;
            return cachedImage;
        }
        catch (Throwable throwable) {
            cachedFrame = n2;
            cachedImage = null;
            return null;
        }
    }

    private static Image loadDim() {
        if (dimImage != null) {
            return dimImage;
        }
        try {
            dimImage = Image.createImage((String)"/x1/blackrose/finisher/dim.png");
        }
        catch (Throwable throwable) {
            dimImage = null;
        }
        return dimImage;
    }

    private static void clear() {
        boss = null;
        player = null;
        tracking = false;
        cutLocked = false;
        killed = false;
        cachedFrame = -1;
        cachedImage = null;
    }

    static {
        cachedFrame = -1;
    }

    public static void startVisualOnly(c_0 c_02, c_0 c_03, long l2) {
        boss = c_02;
        player = c_03;
        skillStartedAt = l2 - 6900L;
        tracking = true;
        cutLocked = true;
        killed = true;
        cachedFrame = -1;
        cachedImage = null;
    }

    public static void startTimelineVisual(c_0 c_02, c_0 c_03, long l2) {
        boss = c_02;
        player = c_03;
        skillStartedAt = l2;
        tracking = true;
        cutLocked = false;
        killed = true;
        cachedFrame = -1;
        cachedImage = null;
    }
}


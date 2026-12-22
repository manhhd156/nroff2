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

public final class BlackRoseIntroSupport {
    private static c_0 boss;
    private static boolean active;
    private static long startedAt;
    private static int frozenX;
    private static int frozenY;
    private static String cachedPath;
    private static Image cachedImage;
    private static boolean endedPulse;
    private static final long P1_END = 1800L;
    private static final long WORLD_END = 2900L;
    private static final long P2_END = 6500L;
    private static final long P3_END = 9800L;
    private static final long INTRO_END = 10300L;
    private static final String[] CP1;
    private static final String[] CP2;
    private static final String[] CP3;
    private static final String[] CP4;
    private static final String[] WP1;
    private static final String[] WP2;

    private BlackRoseIntroSupport() {
    }

    private static String[] paths(String string, int n2) {
        String[] stringArray = new String[n2];
        for (int i = 0; i < n2; ++i) {
            stringArray[i] = "/x1/blackrose/intro/" + string + (i < 10 ? "0" : "") + i + ".png";
        }
        return stringArray;
    }

    public static void begin(c_0 c_02, long l2) {
        boss = c_02;
        active = c_02 != null && c_02.var_long_c > 0L;
        startedAt = l2;
        if (c_02 != null) {
            frozenX = c_02.var_int_p;
            frozenY = c_02.var_int_q;
        }
        cachedPath = null;
        cachedImage = null;
        endedPulse = false;
    }

    public static boolean isActive(c_0 c_02) {
        if (active && c_02 != null && c_02 == boss && c_02.var_long_c > 0L) {
            return true;
        }
        if (c_02 == boss && (c_02 == null || c_02.var_long_c <= 0L)) {
            BlackRoseIntroSupport.clear();
        }
        return false;
    }

    public static boolean renderIfActive(c_0 c_02, q_0 q_02, long l2) {
        if (!BlackRoseIntroSupport.isActive(c_02)) {
            return false;
        }
        long l3 = BlackRoseIntroSupport.elapsed(l2);
        if (l3 >= 10300L) {
            BlackRoseIntroSupport.finish();
            return false;
        }
        c_02.var_int_p = frozenX;
        c_02.var_int_q = frozenY;
        if (l3 >= 1800L && l3 < 2900L && q_02 != null) {
            String string;
            long l4 = l3 - 1800L;
            if (l4 < 350L) {
                int n2 = (int)(l4 * 20L / 1000L);
                if (n2 < 0) {
                    n2 = 0;
                }
                if (n2 > 6) {
                    n2 = 6;
                }
                string = WP1[n2];
            } else {
                int n3 = (int)((l4 - 350L) * 8L / 1000L % 2L);
                string = WP2[n3];
            }
            BlackRoseIntroSupport.drawWorld(q_02, c_02, string);
        }
        return true;
    }

    public static void paintTop(q_0 q_02) {
        String string;
        if (!active || boss == null || BlackRoseIntroSupport.boss.var_long_c <= 0L || q_02 == null) {
            if (active && (boss == null || BlackRoseIntroSupport.boss.var_long_c <= 0L)) {
                BlackRoseIntroSupport.clear();
            }
            return;
        }
        long l2 = BlackRoseIntroSupport.elapsed(ServerGameClock.nowMillis());
        if (l2 >= 10300L) {
            BlackRoseIntroSupport.finish();
            return;
        }
        if (l2 >= 1800L && l2 < 2900L) {
            return;
        }
        int n2 = q_02.i();
        int n3 = q_02.j();
        if (n2 != 0 || n3 != 0) {
            q_02.e(-n2, -n3);
        }
        q_02.f(0, 0, ai_0.jZ, ai_0.ka);
        q_02.p(398349);
        q_02.e(0, 0, ai_0.jZ, ai_0.ka);
        if (l2 < 1800L) {
            int n4 = (int)(l2 * 15L / 1000L % 14L);
            string = CP1[n4];
        } else if (l2 < 6500L) {
            long l3 = l2 - 2900L;
            int n5 = (int)(l3 * 10L / 1000L);
            if (n5 > 32) {
                n5 = 32;
            }
            string = CP2[n5];
        } else if (l2 < 9800L) {
            long l4 = l2 - 6500L;
            int n6 = (int)(l4 * 10L / 1000L % 4L);
            string = CP3[n6];
        } else {
            long l5 = l2 - 9800L;
            int n7 = (int)(l5 * 10L / 1000L % 4L);
            string = CP4[n7];
        }
        BlackRoseIntroSupport.drawCentered(q_02, string);
    }

    private static long elapsed(long l2) {
        long l3 = l2 - startedAt;
        return l3 < 0L ? 0L : l3;
    }

    private static void drawCentered(q_0 q_02, String string) {
        Image image = BlackRoseIntroSupport.load(string);
        if (image == null) {
            return;
        }
        q_02.a(image, ai_0.jZ / 2, ai_0.ka / 2, 3);
    }

    private static void drawWorld(q_0 q_02, c_0 c_02, String string) {
        Image image = BlackRoseIntroSupport.load(string);
        if (image == null || q_02 == null || c_02 == null) {
            return;
        }
        q_02.a(image, c_02.var_int_p, c_02.var_int_q, 33);
    }

    private static Image load(String string) {
        if (string != null && string.equals(cachedPath) && cachedImage != null) {
            return cachedImage;
        }
        try {
            cachedImage = Image.createImage((String)string);
            cachedPath = string;
            return cachedImage;
        }
        catch (Throwable throwable) {
            cachedImage = null;
            cachedPath = string;
            return null;
        }
    }

    public static boolean consumeEnded() {
        boolean bl2 = endedPulse;
        endedPulse = false;
        return bl2;
    }

    private static void finish() {
        active = false;
        boss = null;
        cachedPath = null;
        cachedImage = null;
        endedPulse = true;
    }

    private static void clear() {
        active = false;
        boss = null;
        cachedPath = null;
        cachedImage = null;
        endedPulse = false;
    }

    static {
        CP1 = BlackRoseIntroSupport.paths("cp1_", 14);
        CP2 = BlackRoseIntroSupport.paths("cp2_", 33);
        CP3 = BlackRoseIntroSupport.paths("cp3_", 4);
        CP4 = BlackRoseIntroSupport.paths("cp4_", 4);
        WP1 = BlackRoseIntroSupport.paths("wp1_", 7);
        WP2 = BlackRoseIntroSupport.paths("wp2_", 2);
    }
}


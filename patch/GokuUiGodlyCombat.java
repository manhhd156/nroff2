/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.c_0;
import a.q_0;
import java.lang.reflect.Field;
import javax.microedition.lcdui.Image;
import patch.DH23Access;
import patch.GokuMuiCombatStats;
import patch.GokuMuiContinueLife;
import patch.GokuUiBossBridge;
import patch.GokuUiFlight;

public final class GokuUiGodlyCombat {
    private static final int[][] W = new int[][]{{27, 32, 37, 60, 60, 60}, {54, 34, 33}, {31, 32, 50, 127, 143, 144, 151, 28}};
    private static final int[][] H = new int[][]{{55, 50, 46, 28, 28, 28}, {56, 56, 56}, {56, 65, 39, 39, 47, 57, 46, 54}};
    private static final int[][] PX = new int[][]{{13, 10, 11, 30, 30, 30}, {35, 15, 14}, {15, 16, 22, 99, 112, 112, 115, 11}};
    private static final int[][] PY = new int[][]{{55, 50, 46, 36, 36, 36}, {56, 56, 56}, {56, 58, 44, 44, 45, 49, 45, 53}};
    private static final int[] FPS = new int[]{15, 12, 17};
    private static final String[] NAMES = new String[]{"start", "acertou", "will"};
    private static final Image[][] CACHE = new Image[][]{new Image[6], new Image[3], new Image[8]};
    private static c_0 owner;
    private static int part;
    private static int frame;
    private static int dir;
    private static int fromX;
    private static int toX;
    private static int groundY;
    private static int willFrom;
    private static int willTo;
    private static boolean godHit;
    private static boolean willHit;
    private static boolean stunned;
    private static boolean damaged;
    private static long since;
    private static long lastTime;

    private GokuUiGodlyCombat() {
    }

    public static void reset() {
        owner = null;
        part = 0;
        frame = 0;
        damaged = false;
        stunned = false;
        willHit = false;
        godHit = false;
    }

    public static boolean active() {
        return owner != null;
    }

    public static void arm(c_0 c_02, c_0 c_03, long l2) {
        GokuUiGodlyCombat.reset();
        if (c_02 == null || c_03 == null) {
            return;
        }
        owner = c_02;
        since = l2;
        lastTime = l2;
        part = 0;
        frame = 0;
        fromX = DH23Access.x(c_02);
        groundY = DH23Access.ypos(c_02);
        int n2 = DH23Access.x(c_03);
        dir = n2 >= fromX ? 1 : -1;
        toX = n2 + dir * 85;
    }

    private static int num(int n2) {
        return CACHE[n2].length;
    }

    private static long length(int n2) {
        return ((long)GokuUiGodlyCombat.num(n2) * 1000L + (long)FPS[n2] - 1L) / (long)FPS[n2];
    }

    private static int newFrame(long l2, int n2) {
        return (int)Math.min((long)(GokuUiGodlyCombat.num(n2) - 1), Math.max(0L, l2 * (long)FPS[n2] / 1000L));
    }

    private static boolean crossing(int n2, int n3, int n4, c_0 c_02, int n5) {
        int n6 = DH23Access.x(c_02);
        int n7 = DH23Access.ypos(c_02);
        return Math.max(Math.min(n2, n3) - n5, n6 - 16) <= Math.min(Math.max(n2, n3) + n5, n6 + 16) && Math.abs(n4 - n7) <= 37;
    }

    private static void stun(c_0 c_02) {
        if (stunned) {
            return;
        }
        stunned = true;
        try {
            if (DH23Access.hp(c_02) > 0L) {
                Field field = c_02.getClass().getDeclaredField("blackRoseStunUntil");
                field.setAccessible(true);
                field.setLong(c_02, System.currentTimeMillis() + 4000L);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void moveStart(c_0 c_02, c_0 c_03, long l2) {
        long l3 = 200L;
        long l4 = 400L;
        long l5 = Math.min(l4 - l3, Math.max(0L, l2 - l3));
        int n2 = fromX + (int)((long)(toX - fromX) * l5 / (l4 - l3));
        int n3 = DH23Access.x(c_02);
        GokuUiBossBridge.put(c_02, n2, groundY);
        if (l5 > 0L && GokuUiGodlyCombat.crossing(n3, n2, groundY, c_03, 20)) {
            godHit = true;
            GokuUiGodlyCombat.stun(c_03);
        }
    }

    private static void moveWill(c_0 c_02, c_0 c_03, long l2) {
        int n2 = DH23Access.x(c_03);
        long l3 = 58L;
        long l4 = 117L;
        if (l2 < l3) {
            return;
        }
        if (l2 < l4) {
            GokuUiBossBridge.put(c_02, willFrom, groundY);
            return;
        }
        long l5 = Math.min(58L, Math.max(0L, l2 - l4));
        int n3 = willFrom + (int)((long)(willTo - willFrom) * l5 * 17L / 1000L);
        int n4 = DH23Access.x(c_02);
        GokuUiBossBridge.put(c_02, n3, groundY);
        if (l5 > 0L && GokuUiGodlyCombat.crossing(n4, n3, groundY - 18, c_03, 25)) {
            willHit = true;
        }
    }

    private static void enter(int n2, c_0 c_02, c_0 c_03, long l2) {
        part = n2;
        since = l2;
        frame = 0;
        if (n2 == 1) {
            GokuUiBossBridge.put(c_02, toX, groundY);
            int n3 = dir = DH23Access.x(c_03) >= toX ? 1 : -1;
        }
        if (n2 == 2) {
            willFrom = DH23Access.x(c_03) + dir * 110;
            willTo = DH23Access.x(c_03) - dir * 110;
            dir = willTo >= willFrom ? 1 : -1;
        }
    }

    public static boolean tick(c_0 c_02, c_0 c_03, long l2) {
        if (!GokuUiGodlyCombat.active() || owner != c_02) {
            return false;
        }
        if (c_03 == null || DH23Access.hp(c_02) <= 0L || GokuMuiContinueLife.duringAttack(c_03) <= 0L) {
            GokuUiGodlyCombat.reset();
            GokuUiFlight.forceGroundLightLanding(c_02, l2);
            return true;
        }
        for (int i = 0; i < 4 && GokuUiGodlyCombat.active() && l2 - since >= GokuUiGodlyCombat.length(part); ++i) {
            if (part == 0) {
                GokuUiGodlyCombat.moveStart(c_02, c_03, GokuUiGodlyCombat.length(0));
            }
            if (part == 2) {
                GokuUiGodlyCombat.moveWill(c_02, c_03, 176L);
                if (willHit && !damaged) {
                    GokuMuiCombatStats.hit(c_03, 1L);
                    damaged = true;
                }
            }
            long l3 = since + GokuUiGodlyCombat.length(part);
            if (part == 2) {
                GokuUiGodlyCombat.reset();
                GokuUiFlight.forceGroundLightLanding(c_02, l2);
                return true;
            }
            GokuUiGodlyCombat.enter(part + 1, c_02, c_03, l3);
        }
        if (!GokuUiGodlyCombat.active()) {
            return true;
        }
        long l4 = Math.max(0L, l2 - since);
        if (part == 0 && l4 >= 200L) {
            GokuUiGodlyCombat.moveStart(c_02, c_03, l4);
        }
        if (part == 2) {
            GokuUiGodlyCombat.moveWill(c_02, c_03, l4);
            if (l4 >= 353L && willHit && !damaged) {
                GokuMuiCombatStats.hit(c_03, 1L);
                damaged = true;
            }
        }
        frame = GokuUiGodlyCombat.newFrame(l4, part);
        lastTime = l2;
        return true;
    }

    public static boolean render(c_0 c_02, q_0 q_02) {
        if (owner != c_02 || q_02 == null) {
            return false;
        }
        try {
            Image image = CACHE[part][frame];
            if (image == null) {
                String string = NAMES[part];
                String string2 = frame < 10 ? "0" : "";
                GokuUiGodlyCombat.CACHE[GokuUiGodlyCombat.part][GokuUiGodlyCombat.frame] = image = Image.createImage((String)("/x1/gokuui_z/godly/" + string + "_" + string2 + frame + ".png"));
            }
            int n2 = W[part][frame];
            int n3 = H[part][frame];
            int n4 = DH23Access.x(c_02) - (dir > 0 ? PX[part][frame] : n2 - PX[part][frame]);
            int n5 = DH23Access.ypos(c_02) - PY[part][frame];
            q_02.a(image, 0, 0, n2, n3, dir > 0 ? 0 : 2, n4, n5, 20);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }
}


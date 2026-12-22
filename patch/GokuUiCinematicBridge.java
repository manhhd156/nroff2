/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.ai_0;
import a.q_0;
import java.lang.reflect.Field;
import javax.microedition.lcdui.Image;
import patch.GokuUiCinematicScale;
import patch.GokuUiSecretCombat;
import patch.GokuUiSpecialCombat;
import patch.GokuUiUltimateCinema;

public final class GokuUiCinematicBridge {
    private static final int SECRET = 1;
    private static final int SPECIAL = 2;
    private static int mode;
    private static int lastTrigger;
    private static long start;
    private static long lastNow;
    private static boolean released;
    private static Image cached;
    private static int cacheIdx;
    private static int cacheMode;
    private static int cacheFlip;
    private static int specialDirection;
    private static final int FRAME_MS = 67;

    private static int get(Class clazz, String string) {
        try {
            Field field = clazz.getDeclaredField(string);
            field.setAccessible(true);
            return field.getInt(null);
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    private static void shift(Class clazz, String string, long l2) {
        try {
            Field field = clazz.getDeclaredField(string);
            field.setAccessible(true);
            long l3 = field.getLong(null);
            if (l3 > 0L) {
                field.setLong(null, l3 + l2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean inspect(int n2, long l2) {
        int n3;
        Class clazz = n2 == 1 ? GokuUiSecretCombat.class : GokuUiSpecialCombat.class;
        int n4 = GokuUiCinematicBridge.get(clazz, n2 == 1 ? "state" : "stage");
        int n5 = GokuUiCinematicBridge.get(clazz, "frame");
        int n6 = n2 == 1 ? 5 : 6;
        int n7 = n3 = n2 == 1 ? 16 : 6;
        if (n4 != n6 || n5 < n3) {
            if (mode == 0) {
                lastTrigger = -1;
            }
            return false;
        }
        if (mode != 0) {
            return mode == n2;
        }
        if (lastTrigger == n2) {
            return false;
        }
        lastTrigger = n2;
        mode = n2;
        specialDirection = n2 == 2 ? GokuUiCinematicBridge.get(GokuUiSpecialCombat.class, "face") : 1;
        start = l2;
        lastNow = l2;
        released = false;
        cached = null;
        cacheIdx = -1;
        return true;
    }

    public static boolean secret(long l2) {
        return GokuUiCinematicBridge.step(1, l2);
    }

    public static boolean special(long l2) {
        return GokuUiCinematicBridge.step(2, l2);
    }

    private static boolean step(int n2, long l2) {
        int n3;
        if (mode != 0 && mode != n2) {
            return false;
        }
        if (mode == 0) {
            return GokuUiCinematicBridge.inspect(n2, l2);
        }
        long l3 = Math.max(0L, l2 - start);
        int n4 = n3 = mode == 1 ? 10 : 21;
        if (l3 < (long)(n3 * 67)) {
            lastNow = l2;
            return true;
        }
        long l4 = Math.max(0L, l2 - start);
        Class clazz = mode == 1 ? GokuUiSecretCombat.class : GokuUiSpecialCombat.class;
        GokuUiCinematicBridge.shift(clazz, "since", l4);
        GokuUiCinematicBridge.shift(clazz, "loopSince", l4);
        GokuUiCinematicBridge.shift(clazz, "nextHit", l4);
        GokuUiCinematicBridge.shift(clazz, "arcSince", l4);
        GokuUiCinematicBridge.shift(clazz, "nextBeamAt", l4);
        mode = 0;
        cached = null;
        cacheIdx = -1;
        released = true;
        return true;
    }

    public static void paintTop(q_0 q_02) {
        int n2;
        GokuUiUltimateCinema.paintTop(q_02);
        if (mode == 0 || q_02 == null) {
            return;
        }
        long l2 = System.currentTimeMillis();
        int n3 = (int)Math.min(mode == 1 ? 9L : 20L, Math.max(0L, (l2 - start) / 67L));
        int n4 = n2 = mode == 2 && specialDirection > 0 ? 1 : 0;
        if (cacheIdx != n3 || cacheMode != mode || cacheFlip != n2) {
            String string = mode == 1 ? "trans_" : "accel_";
            String string2 = "/x1/gokuui_z/cinematic_special/" + string + (n3 < 10 ? "0" : "") + n3 + (n2 == 1 ? "_flip" : "") + ".png";
            try {
                cached = GokuUiCinematicScale.load(string2);
            }
            catch (Throwable throwable) {
                cached = null;
            }
            cacheIdx = n3;
            cacheMode = mode;
            cacheFlip = n2;
        }
        if (cached == null) {
            return;
        }
        int n5 = q_02.i();
        int n6 = q_02.j();
        if (n5 != 0 || n6 != 0) {
            q_02.e(-n5, -n6);
        }
        int n7 = ai_0.jZ;
        int n8 = ai_0.ka;
        q_02.f(0, 0, n7, n8);
        q_02.p(0);
        q_02.e(0, 0, n7, n8);
        q_02.a(cached, n7 / 2, n8 / 2, 3);
        if (n5 != 0 || n6 != 0) {
            q_02.e(n5, n6);
        }
    }

    static {
        lastTrigger = -1;
        cacheIdx = -1;
        cacheMode = -1;
        cacheFlip = -1;
        specialDirection = 1;
    }
}


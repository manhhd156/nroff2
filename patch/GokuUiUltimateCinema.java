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

public final class GokuUiUltimateCinema {
    private static int mode;
    private static int face;
    private static long since;
    private static final int[] TOTAL;
    private static final int FRAME_MS = 67;
    private static Image cached;
    private static int cachedIndex;
    private static int cachedMode;
    private static int cachedFace;
    private static boolean pt1Played;
    private static boolean lastPt2;
    private static Field stateStage;
    private static Field stateFrame;
    private static Field stateFace;

    private GokuUiUltimateCinema() {
    }

    private static int read(Field field) throws Exception {
        return field.getInt(null);
    }

    private static void locateCombatFields() throws Exception {
        if (stateStage != null) {
            return;
        }
        Class<?> clazz = Class.forName("patch.GokuUiUltimateCombat");
        stateStage = clazz.getDeclaredField("stage");
        stateFrame = clazz.getDeclaredField("frame");
        stateFace = clazz.getDeclaredField("face");
        stateStage.setAccessible(true);
        stateFrame.setAccessible(true);
        stateFace.setAccessible(true);
    }

    public static boolean active() {
        if (mode != 0) {
            return true;
        }
        try {
            GokuUiUltimateCinema.locateCombatFields();
            int n2 = GokuUiUltimateCinema.read(stateStage);
            if (n2 != 2) {
                pt1Played = false;
                lastPt2 = false;
            } else {
                lastPt2 = true;
                if (GokuUiUltimateCinema.read(stateFrame) == 1 && !pt1Played) {
                    pt1Played = true;
                    GokuUiUltimateCinema.start(3, GokuUiUltimateCinema.read(stateFace), System.currentTimeMillis());
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return mode != 0;
    }

    private static void clearVisualState() {
        mode = 0;
        cached = null;
        cachedIndex = -1;
    }

    public static void reset() {
        GokuUiUltimateCinema.clearVisualState();
        pt1Played = false;
        lastPt2 = false;
    }

    public static void start(int n2, int n3, long l2) {
        if (mode != 0 || n2 <= 0 || n2 >= TOTAL.length) {
            return;
        }
        mode = n2;
        face = n3 >= 0 ? 1 : -1;
        since = l2;
        cached = null;
        cachedIndex = -1;
    }

    public static boolean step(long l2) {
        if (mode == 0) {
            return false;
        }
        if (l2 - since < (long)TOTAL[mode] * 67L) {
            return true;
        }
        GokuUiUltimateCinema.clearVisualState();
        return false;
    }

    public static void paintTop(q_0 q_02) {
        int n2;
        if (mode == 0 || q_02 == null) {
            return;
        }
        int n3 = (int)((System.currentTimeMillis() - since) / 67L);
        if (n3 < 0) {
            n3 = 0;
        }
        if (n3 >= TOTAL[mode]) {
            n3 = TOTAL[mode] - 1;
        }
        if (n3 != cachedIndex || cachedMode != mode || cachedFace != face) {
            n2 = mode == 1 ? 2 : (mode == 2 ? 3 : 1);
            String string = "/x1/gokuui_z/ultimate2/cinematics/pt" + n2 + "_" + (n3 < 10 ? "0" : "") + n3 + (face < 0 ? "_flip" : "") + ".png";
            try {
                cached = GokuUiCinematicScale.load(string);
            }
            catch (Throwable throwable) {
                cached = null;
            }
            cachedIndex = n3;
            cachedMode = mode;
            cachedFace = face;
        }
        if (cached == null) {
            return;
        }
        n2 = q_02.i();
        int n4 = q_02.j();
        if (n2 != 0 || n4 != 0) {
            q_02.e(-n2, -n4);
        }
        int n5 = ai_0.jZ;
        int n6 = ai_0.ka;
        q_02.f(0, 0, n5, n6);
        q_02.p(0);
        q_02.e(0, 0, n5, n6);
        q_02.a(cached, n5 / 2, n6 / 2, 3);
        if (n2 != 0 || n4 != 0) {
            q_02.e(n2, n4);
        }
    }

    static {
        TOTAL = new int[]{0, 13, 18, 8};
        cachedIndex = -1;
        cachedMode = -1;
    }
}


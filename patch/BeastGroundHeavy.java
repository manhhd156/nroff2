/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.lang.reflect.Method;
import java.util.Random;
import patch.BeastControlPause;
import patch.BeastHeavyEffects;
import patch.BeastHeavyMotion;
import patch.DH23Access;
import patch.GohanBeastWorldBoss;

public final class BeastGroundHeavy {
    private static final String ROOT = "/x1/beast_intro/heavy/";
    private static final String[] NAMES = new String[]{"Attack_Heavy", "Attack_Heavy_Agachado", "Attack_Heavy_Frente", "Attack_Heavy_Frente_Acertou"};
    private static final int[] FPS = new int[]{17, 17, 15, 15};
    private static final int[][] TIMING = new int[][]{{1, 1, 1, 1, 3, 2, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 3, 2, 1, 1}, {8, 2, 2, 5, 1, 3, 1, 1, 1, 1, 1, 1, 5, 1, 1, 1, 1, 1, 2, 1, 1, 1}};
    private static final int[][] PX = new int[][]{{15, 18, 12, 12, 13, 12, 12, 17, 20}, {21, 31, 36, 45, 50, 83, 116, 123, 24, 20, 20}, {20, 23, 21, 9, 10, 12, 17, 20}, {10, 13, 16, 16, 12, 12, 22, 21, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 22, 23, 17, 20}};
    private static final int[][] PY = new int[][]{{54, 53, 50, 50, 50, 52, 53, 62, 63}, {62, 60, 72, 87, 99, 120, 122, 128, 58, 63, 63}, {63, 63, 63, 62, 60, 59, 62, 63}, {60, 59, 64, 64, 65, 65, 64, 64, 63, 63, 63, 63, 64, 84, 92, 74, 66, 63, 64, 63, 62, 63}};
    private static final Object[][] IMAGES = new Object[4][];
    private static final Random RANDOM = new Random();
    private static Object owner;
    private static Object victim;
    private static int move;
    private static int frame;
    private static int processed;
    private static int face;
    private static long began;
    private static long nextAllowed;
    private static Class<?> imageClass;
    private static Method imageLoad;
    private static Method imageWidth;
    private static Method imageHeight;
    private static Method drawRegion;

    private BeastGroundHeavy() {
    }

    public static synchronized void reset() {
        owner = null;
        victim = null;
        move = -1;
        frame = 0;
        processed = -1;
        began = 0L;
        nextAllowed = 0L;
        BeastHeavyMotion.reset();
        BeastHeavyEffects.reset();
    }

    private static int value(Object object, String string) {
        if (object == null) {
            return 0;
        }
        try {
            return object.getClass().getField(string).getInt(object);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static long hp(Object object) {
        if (object == null) {
            return 0L;
        }
        try {
            return DH23Access.hp((c_0)object);
        }
        catch (Throwable throwable) {
            return 0L;
        }
    }

    private static boolean hit(Object object, Object object2, int n2, int n3) {
        if (object == null || object2 == null || BeastGroundHeavy.hp(object) <= 0L || BeastGroundHeavy.hp(object2) <= 0L) {
            return false;
        }
        int n4 = BeastGroundHeavy.value(object2, "p") - BeastGroundHeavy.value(object, "p");
        int n5 = BeastGroundHeavy.value(object2, "q") - BeastGroundHeavy.value(object, "q");
        if (Math.abs(n4) > n2 || Math.abs(n5) > n3 || n4 * face < -8) {
            return false;
        }
        try {
            DH23Access.damage((c_0)object2, GohanBeastWorldBoss.rollBaseDamage());
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized boolean begin(Object object, Object object2, long l2) {
        if (object == null || object2 == null || move >= 0 || l2 < nextAllowed || BeastGroundHeavy.hp(object) <= 0L || BeastGroundHeavy.hp(object2) <= 0L) {
            return false;
        }
        owner = object;
        victim = object2;
        move = RANDOM.nextInt(3);
        frame = 0;
        processed = -1;
        int n2 = BeastGroundHeavy.value(object2, "p") - BeastGroundHeavy.value(object, "p");
        if (n2 != 0) {
            face = n2 < 0 ? -1 : 1;
        }
        began = l2;
        return true;
    }

    private static long duration(int n2) {
        int n3 = 0;
        for (int n4 : TIMING[n2]) {
            n3 += n4;
        }
        return ((long)n3 * 1000L + (long)FPS[n2] - 1L) / (long)FPS[n2];
    }

    private static int frameAt(int n2, long l2) {
        long l3 = Math.max(0L, l2) * (long)FPS[n2] / 1000L;
        for (int i = 0; i < TIMING[n2].length; ++i) {
            if ((l3 -= (long)TIMING[n2][i]) >= 0L) continue;
            return i;
        }
        return TIMING[n2].length;
    }

    private static void event(Object object, Object object2, int n2, int n3, long l2) {
        if (n2 == 0 && n3 == 4) {
            if (BeastGroundHeavy.hit(object, object2, 65, 57)) {
                BeastHeavyEffects.spawn(0, object2, face, l2);
                BeastHeavyMotion.launch(object2, face, 200, 36, 410, l2);
            }
        } else if (n2 == 1 && n3 == 5) {
            if (BeastGroundHeavy.hit(object, object2, 92, 63)) {
                BeastHeavyEffects.spawn(1, object2, face, l2);
                BeastHeavyMotion.launch(object2, face, 170, 112, 630, l2);
            }
        } else if (n2 == 2 && n3 == 3) {
            if (BeastGroundHeavy.hit(object, object2, 64, 57)) {
                move = 3;
                frame = 0;
                processed = -1;
                began = l2;
                BeastHeavyMotion.beginCarry(object, object2, face, l2);
            }
        } else if (n2 == 3 && n3 == 12 && object2 != null && BeastGroundHeavy.hp(object2) > 0L) {
            try {
                c_0 cfr_ignored_0 = (c_0)object2;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            BeastHeavyMotion.releaseCarry(l2);
            BeastHeavyMotion.launch(object2, face, 150, 24, 530, l2);
        }
    }

    public static synchronized void tickAt(Object object, long l2) {
        BeastHeavyMotion.tickAt(l2);
        if (move < 0 || owner != object) {
            return;
        }
        if (BeastGroundHeavy.hp(object) <= 0L) {
            BeastGroundHeavy.reset();
            return;
        }
        int n2 = move;
        int n3 = BeastGroundHeavy.frameAt(n2, l2 - began);
        int n4 = processed + 1;
        while (n4 <= Math.min(n3, TIMING[n2].length - 1)) {
            BeastGroundHeavy.event(object, victim, n2, n4, l2);
            if (move != n2) {
                frame = 0;
                return;
            }
            processed = n4++;
        }
        if (n3 >= TIMING[n2].length) {
            if (BeastHeavyMotion.active()) {
                frame = TIMING[n2].length - 1;
                return;
            }
            move = -1;
            victim = null;
            nextAllowed = l2 + 160L;
            return;
        }
        frame = n3;
    }

    private static Object sprite(int n2, int n3) throws Exception {
        if (imageClass == null) {
            imageClass = Class.forName("javax.microedition.lcdui.Image");
            imageLoad = imageClass.getMethod("createImage", String.class);
            imageWidth = imageClass.getMethod("getWidth", new Class[0]);
            imageHeight = imageClass.getMethod("getHeight", new Class[0]);
        }
        if (IMAGES[n2] == null) {
            BeastGroundHeavy.IMAGES[n2] = new Object[TIMING[n2].length];
        }
        if (IMAGES[n2][n3] == null) {
            String string = n3 < 10 ? "00" + n3 : "0" + n3;
            BeastGroundHeavy.IMAGES[n2][n3] = imageLoad.invoke(null, ROOT + NAMES[n2] + "/frame_" + string + ".png");
        }
        return IMAGES[n2][n3];
    }

    public static synchronized boolean render(Object object, Object object2) {
        if (BeastControlPause.render(object, object2)) {
            return true;
        }
        if (owner != object || move < 0 || object2 == null) {
            return false;
        }
        try {
            Object object3 = BeastGroundHeavy.sprite(move, frame);
            int n2 = (Integer)imageWidth.invoke(object3, new Object[0]);
            int n3 = (Integer)imageHeight.invoke(object3, new Object[0]);
            int n4 = BeastGroundHeavy.value(object, "p") - (face < 0 ? n2 - PX[move][frame] : PX[move][frame]);
            int n5 = BeastGroundHeavy.value(object, "q") - PY[move][frame];
            if (drawRegion == null) {
                Class<Integer> clazz = Integer.TYPE;
                drawRegion = object2.getClass().getMethod("a", imageClass, clazz, clazz, clazz, clazz, clazz, clazz, clazz, clazz);
            }
            drawRegion.invoke(object2, object3, 0, 0, n2, n3, face < 0 ? 2 : 0, n4, n5, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        BeastHeavyEffects.render(object2, System.currentTimeMillis());
        return true;
    }

    public static synchronized boolean renderOrIdle(Object object, Object object2) {
        if (BeastControlPause.render(object, object2)) {
            return true;
        }
        if (!BeastGroundHeavy.activeFor(object)) {
            return false;
        }
        BeastGroundHeavy.tickAt(object, System.currentTimeMillis());
        return BeastGroundHeavy.render(object, object2);
    }

    public static synchronized boolean activeFor(Object object) {
        return object != null && owner == object && move >= 0;
    }

    public static synchronized int moveForTest() {
        return move;
    }

    public static synchronized int frameForTest() {
        return frame;
    }

    public static synchronized int faceForTest() {
        return face;
    }

    static {
        move = -1;
        frame = 0;
        processed = -1;
        face = 1;
    }
}


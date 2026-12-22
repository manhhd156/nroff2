/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.lang.reflect.Method;
import patch.BeastChase;
import patch.BeastKiEnergy;
import patch.BeastSparking;
import patch.DH23Access;

public final class BeastKiCharge {
    private static final String ROOT = "/x1/beast_intro/ki/";
    private static final String[] NAMES = new String[]{"CarregandoKi_Stage1", "CarregandoKi_Stage2", "CarregandoKi_Stage3"};
    private static final int[] FPS = new int[]{12, 15, 10};
    private static final int[] COUNTS = new int[]{3, 4, 2};
    private static final int[][] PIVOT_X = new int[][]{{20, 19, 30}, {55, 56, 38, 48}, {55, 58}};
    private static final int[][] PIVOT_Y = new int[][]{{63, 63, 58}, {89, 87, 90, 89}, {92, 98}};
    private static final long STAGE1_MS = 250L;
    private static final long STAGE2_MS = 2000L;
    private static final long STAGE3_MS = 200L;
    private static final Object[][] IMAGES = new Object[3][];
    private static Object owner;
    private static int stage;
    private static int frame;
    private static int face;
    private static long begun;
    private static Class<?> imageClass;
    private static Method imageLoad;
    private static Method imageWidth;
    private static Method imageHeight;
    private static Method drawRegion;

    private BeastKiCharge() {
    }

    public static synchronized void reset() {
        BeastSparking.cancel();
        owner = null;
        stage = -1;
        frame = 0;
        face = 1;
        begun = 0L;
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

    public static synchronized boolean begin(Object object, Object object2, long l2) {
        if (object == null || stage >= 0 || BeastKiCharge.hp(object) <= 0L) {
            return false;
        }
        owner = object;
        stage = 0;
        frame = 0;
        begun = l2;
        int n2 = BeastKiCharge.value(object2, "p") - BeastKiCharge.value(object, "p");
        if (n2 != 0) {
            face = n2 < 0 ? -1 : 1;
        }
        BeastChase.reset();
        BeastSparking.maybeStart(object, object2, l2);
        return true;
    }

    public static synchronized void tickAt(Object object, long l2) {
        if (BeastSparking.activeFor(object)) {
            BeastKiEnergy.beforeTick(object, l2);
            return;
        }
        BeastKiEnergy.beforeTick(object, l2);
        if (stage < 0 || object != owner) {
            return;
        }
        if (BeastKiCharge.hp(object) <= 0L) {
            BeastKiCharge.reset();
            return;
        }
        long l3 = Math.max(0L, l2 - begun);
        if (l3 < 250L) {
            stage = 0;
            frame = Math.min(COUNTS[0] - 1, (int)(l3 * (long)FPS[0] / 1000L));
        } else if (l3 < 2250L) {
            stage = 1;
            frame = (int)((l3 - 250L) * (long)FPS[1] / 1000L % (long)COUNTS[1]);
        } else if (l3 < 2450L) {
            stage = 2;
            frame = Math.min(COUNTS[2] - 1, (int)((l3 - 250L - 2000L) * (long)FPS[2] / 1000L));
        } else {
            BeastKiCharge.reset();
        }
    }

    public static synchronized boolean activeFor(Object object) {
        return object != null && object == owner && stage >= 0;
    }

    private static Object image(int n2, int n3) throws Exception {
        if (imageClass == null) {
            imageClass = Class.forName("javax.microedition.lcdui.Image");
            imageLoad = imageClass.getMethod("createImage", String.class);
            imageWidth = imageClass.getMethod("getWidth", new Class[0]);
            imageHeight = imageClass.getMethod("getHeight", new Class[0]);
        }
        if (IMAGES[n2] == null) {
            BeastKiCharge.IMAGES[n2] = new Object[COUNTS[n2]];
        }
        if (IMAGES[n2][n3] == null) {
            String string = n3 < 10 ? "00" + n3 : "0" + n3;
            BeastKiCharge.IMAGES[n2][n3] = imageLoad.invoke(null, ROOT + NAMES[n2] + "/frame_" + string + ".png");
        }
        return IMAGES[n2][n3];
    }

    public static synchronized boolean render(Object object, Object object2) {
        if (BeastSparking.activeFor(object)) {
            return BeastSparking.render(object, object2);
        }
        if (!BeastKiCharge.activeFor(object) || object2 == null) {
            return false;
        }
        try {
            Object object3 = BeastKiCharge.image(stage, frame);
            int n2 = (Integer)imageWidth.invoke(object3, new Object[0]);
            int n3 = (Integer)imageHeight.invoke(object3, new Object[0]);
            int n4 = PIVOT_X[stage][frame];
            int n5 = PIVOT_Y[stage][frame];
            int n6 = BeastKiCharge.value(object, "p") - (face < 0 ? n2 - n4 : n4);
            int n7 = BeastKiCharge.value(object, "q") - n5;
            if (drawRegion == null) {
                Class<Integer> clazz = Integer.TYPE;
                drawRegion = object2.getClass().getMethod("a", imageClass, clazz, clazz, clazz, clazz, clazz, clazz, clazz, clazz);
            }
            drawRegion.invoke(object2, object3, 0, 0, n2, n3, face < 0 ? 2 : 0, n6, n7, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    public static synchronized boolean renderOrIdle(Object object, Object object2, long l2) {
        if (!BeastKiCharge.activeFor(object)) {
            return false;
        }
        BeastKiCharge.tickAt(object, l2);
        return BeastKiCharge.render(object, object2);
    }

    public static synchronized int stageForTest() {
        return stage;
    }

    public static synchronized int frameForTest() {
        return frame;
    }

    public static synchronized int facingForTest() {
        return face;
    }

    public static synchronized long startedAtForTest() {
        return begun;
    }

    static {
        stage = -1;
        face = 1;
    }
}


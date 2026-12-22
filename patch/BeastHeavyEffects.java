/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Method;

public final class BeastHeavyEffects {
    public static final int WIND = 0;
    public static final int BEAST_IMPACT = 1;
    private static final String[] NAME = new String[]{"QuebraVento2", "GohanBeast"};
    private static final int[] FPS = new int[]{18, 15};
    private static final int[] COUNT = new int[]{7, 5};
    private static final int[][] PX = new int[][]{{58, 80, 99, 121, 131, 141, 140}, {0, 2, 3, 1, 0}};
    private static final int[][] PY = new int[][]{{33, 35, 39, 42, 46, 47, -17}, {30, 50, 58, 38, 32}};
    private static final Object[][] IMAGES = new Object[2][];
    private static int current = -1;
    private static int x;
    private static int y;
    private static int facing;
    private static long begun;
    private static Class<?> imageClass;
    private static Method load;
    private static Method width;
    private static Method height;
    private static Method draw;

    private BeastHeavyEffects() {
    }

    public static synchronized void spawn(int n2, Object object, int n3, long l2) {
        if (object == null || n2 < 0 || n2 >= NAME.length) {
            return;
        }
        try {
            x = object.getClass().getField("p").getInt(object);
            y = object.getClass().getField("q").getInt(object) - 26;
        }
        catch (Throwable throwable) {
            return;
        }
        facing = n3 < 0 ? -1 : 1;
        begun = l2;
        current = n2;
    }

    public static synchronized void render(Object object, long l2) {
        if (current < 0 || object == null) {
            return;
        }
        int n2 = current;
        int n3 = (int)(Math.max(0L, l2 - begun) * (long)FPS[n2] / 1000L);
        if (n3 >= COUNT[n2]) {
            current = -1;
            return;
        }
        try {
            Object object2;
            if (imageClass == null) {
                imageClass = Class.forName("javax.microedition.lcdui.Image");
                load = imageClass.getMethod("createImage", String.class);
                width = imageClass.getMethod("getWidth", new Class[0]);
                height = imageClass.getMethod("getHeight", new Class[0]);
            }
            if (IMAGES[n2] == null) {
                BeastHeavyEffects.IMAGES[n2] = new Object[COUNT[n2]];
            }
            if (IMAGES[n2][n3] == null) {
                object2 = n3 < 10 ? "00" + n3 : "0" + n3;
                BeastHeavyEffects.IMAGES[n2][n3] = load.invoke(null, "/x1/beast_intro/heavy/effects/" + NAME[n2] + "/frame_" + (String)object2 + ".png");
            }
            object2 = IMAGES[n2][n3];
            int n4 = (Integer)width.invoke(object2, new Object[0]);
            int n5 = (Integer)height.invoke(object2, new Object[0]);
            int n6 = x - (facing < 0 ? n4 - PX[n2][n3] : PX[n2][n3]);
            int n7 = y - PY[n2][n3];
            if (draw == null) {
                Class<Integer> clazz = Integer.TYPE;
                draw = object.getClass().getMethod("a", imageClass, clazz, clazz, clazz, clazz, clazz, clazz, clazz, clazz);
            }
            draw.invoke(object, object2, 0, 0, n4, n5, facing < 0 ? 2 : 0, n6, n7, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized int currentForTest() {
        return current;
    }

    public static synchronized void reset() {
        current = -1;
    }
}


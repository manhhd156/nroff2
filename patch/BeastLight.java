/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Random;
import patch.BeastChase;
import patch.BeastControlPause;
import patch.BeastCrouchLight;
import patch.BeastIntro;
import patch.BeastKiEnergy;
import patch.BeastLight3Combo;
import patch.GohanBeastWorldBoss;

public final class BeastLight {
    private static final int BOSS = -30118;
    private static final int FPS = 17;
    private static final int START_RANGE = 24;
    private static final int HIT_RANGE = 55;
    private static final int HEIGHT_RANGE = 57;
    private static final int REST_MS = 50;
    private static final String ROOT = "/x1/beast_intro/light/";
    private static final String[] NAMES = new String[]{"Attack_Light_1", "Attack_Light_2", "Attack_Light_3", "Dragon_Rush_Pt2", "Dragon_Rush_Pt3", "Attack_Light_3_Acertou"};
    private static final int[] COUNTS = new int[]{7, 3, 5, 7, 4, 10};
    private static final int[][] MULTIPLIERS = new int[][]{{1, 1, 2, 1, 1, 2, 1}, {1, 1, 2}, {2, 2, 1, 2, 1}, {1, 1, 1, 1, 1, 1, 1}, {2, 5, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1}};
    private static final int[][] PIVOT_X = new int[][]{{14, 21, 15, 15, 15, 15, 15}, {15, 15, 15}, {15, 14, 28, 25, 8}, {20, 15, 18, 29, 17, 14, 22}, {15, 13, 16, 17}, {26, 25, 29, 27, 32, 39, 44, 45, 29, 18}};
    private static final int[][] PIVOT_Y = new int[][]{{59, 52, 54, 52, 53, 52, 53}, {52, 56, 54}, {53, 53, 56, 56, 59}, {52, 52, 53, 56, 56, 57, 57}, {56, 58, 60, 63}, {49, 45, 41, 56, 55, 67, 66, 65, 66, 55}};
    private static final Object[][] IMAGES = new Object[6][];
    private static final Random RANDOM = new Random();
    private static Object owner;
    private static int move;
    private static int frame;
    private static int direction;
    private static int previous;
    private static int repeated;
    private static boolean light3Connected;
    private static long begun;
    private static long restUntil;
    private static Class<?> imageClass;
    private static Method imageLoad;
    private static Method imageWidth;
    private static Method imageHeight;
    private static Method region;
    private static Method hpMethod;
    private static Method damageMethod;

    private BeastLight() {
    }

    public static synchronized void reset() {
        owner = null;
        move = -1;
        frame = -1;
        begun = 0L;
        restUntil = 0L;
        light3Connected = false;
        previous = -1;
        repeated = 0;
        direction = 1;
    }

    private static int number(Object object, String string) {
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

    private static Object target() {
        try {
            return Class.forName("patch.DH23Access").getMethod("player", new Class[0]).invoke(null, new Object[0]);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static long hp(Object object) {
        if (object == null) {
            return 0L;
        }
        try {
            if (hpMethod == null) {
                hpMethod = Class.forName("patch.DH23Access").getMethod("hp", Class.forName("a.c"));
            }
            return (Long)hpMethod.invoke(null, object);
        }
        catch (Throwable throwable) {
            return -1L;
        }
    }

    private static void damageOne(Object object) {
        try {
            if (damageMethod == null) {
                damageMethod = Class.forName("patch.DH23Access").getMethod("damage", Class.forName("a.c"), Long.TYPE);
            }
            damageMethod.invoke(null, object, GohanBeastWorldBoss.rollBaseDamage());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int choose() {
        int n2 = RANDOM.nextInt(6);
        if (repeated >= 2 && n2 == previous) {
            n2 = (previous + 1 + RANDOM.nextInt(5)) % 6;
        }
        if (n2 == previous) {
            ++repeated;
        } else {
            previous = n2;
            repeated = 1;
        }
        int n3 = n2;
        return n3 + n3 / 5;
    }

    private static int totalMs(int n2) {
        int n3 = 0;
        for (int i = 0; i < COUNTS[n2]; ++i) {
            n3 += MULTIPLIERS[n2][i];
        }
        return (n3 * 1000 + 8) / 17;
    }

    private static int frameAt(int n2, long l2) {
        if (l2 < 0L) {
            l2 = 0L;
        }
        long l3 = l2 * 17L / 1000L;
        for (int i = 0; i < COUNTS[n2]; ++i) {
            if ((l3 -= (long)MULTIPLIERS[n2][i]) >= 0L) continue;
            return i;
        }
        return COUNTS[n2];
    }

    private static void start(Object object, long l2) {
        owner = object;
        move = BeastLight.choose();
        frame = -1;
        begun = l2;
        light3Connected = false;
        BeastChase.reset();
    }

    private static void hit(Object object, Object object2, int n2) {
        boolean bl2;
        BeastCrouchLight.hit(object, object2, n2);
        boolean bl3 = bl2 = move == 0 && (n2 == 1 || n2 == 4) || move == 1 && n2 == 1 || move == 2 && n2 == 2 || move == 3 && (n2 == 0 || n2 == 2 || n2 == 4 || n2 == 6) || move == 4 && n2 == 1 || move == 5 && n2 == 7;
        if (!bl2 || object2 == null || BeastLight.hp(object2) <= 0L || BeastLight.hp(object) <= 0L) {
            return;
        }
        int n3 = BeastLight.number(object2, "p") - BeastLight.number(object, "p");
        int n4 = BeastLight.number(object2, "q") - BeastLight.number(object, "q");
        if (Math.abs(n3) > 55 || Math.abs(n4) > 57 || n3 * direction < -8) {
            return;
        }
        BeastLight.damageOne(object2);
        BeastKiEnergy.gain(25);
        if (move == 2) {
            light3Connected = true;
            BeastLight3Combo.onLight3Hit(object, object2, direction, begun);
        }
    }

    private static void progress(Object object, Object object2, long l2) {
        if (move < 0) {
            return;
        }
        for (int i = 0; i < 3 && move >= 0; ++i) {
            int n2 = BeastLight.frameAt(move, l2 - begun);
            int n3 = COUNTS[move] - 1;
            for (int j = frame + 1; j <= Math.min(n2, n3); ++j) {
                BeastLight.hit(object, object2, j);
            }
            if (n2 <= n3) {
                frame = n2;
                return;
            }
            long l3 = begun + (long)BeastLight.totalMs(move);
            if (move != 2 || !light3Connected) {
                move = -1;
                frame = -1;
                restUntil = l2 + 50L;
                return;
            }
            move = 5;
            frame = -1;
            begun = l3;
            BeastLight3Combo.enterAcertou(object, object2, direction, l2);
        }
    }

    private static void initImage(Object object) throws Exception {
        if (imageClass == null) {
            imageClass = Class.forName("javax.microedition.lcdui.Image");
            imageLoad = imageClass.getMethod("createImage", String.class);
            imageWidth = imageClass.getMethod("getWidth", new Class[0]);
            imageHeight = imageClass.getMethod("getHeight", new Class[0]);
        }
        if (region == null) {
            Class<Integer> clazz = Integer.TYPE;
            region = object.getClass().getMethod("a", imageClass, clazz, clazz, clazz, clazz, clazz, clazz, clazz, clazz);
        }
    }

    private static Object image(int n2, int n3) throws Exception {
        if (IMAGES[n2] == null) {
            BeastLight.IMAGES[n2] = new Object[COUNTS[n2]];
        }
        if (IMAGES[n2][n3] == null) {
            String string = n3 < 10 ? "00" + n3 : "0" + n3;
            BeastLight.IMAGES[n2][n3] = imageLoad.invoke(null, ROOT + NAMES[n2] + "/frame_" + string + ".png");
        }
        return IMAGES[n2][n3];
    }

    public static synchronized boolean renderBoss(Object object, Object object2) {
        int n2;
        if (BeastControlPause.render(object, object2)) {
            return true;
        }
        if (object == null || object2 == null || BeastLight.number(object, "z") != -30118) {
            return false;
        }
        try {
            if (!BeastIntro.readyForChase(object)) {
                if (owner == object) {
                    BeastLight.reset();
                }
                return false;
            }
        }
        catch (Throwable throwable) {
            return false;
        }
        if (owner != object) {
            BeastLight.reset();
        }
        Object object3 = BeastLight.target();
        if (BeastLight.hp(object) <= 0L) {
            BeastLight.reset();
            return false;
        }
        long l2 = System.currentTimeMillis();
        if (object3 != null && (n2 = BeastLight.number(object3, "p") - BeastLight.number(object, "p")) != 0) {
            BeastLight.rememberDirectionIfIdle(n2 < 0 ? -1 : 1);
        }
        if (move < 0 && l2 >= restUntil && object3 != null && BeastLight.hp(object3) > 0L && Math.abs(BeastLight.number(object3, "p") - BeastLight.number(object, "p")) <= 24 && Math.abs(BeastLight.number(object3, "q") - BeastLight.number(object, "q")) <= 57) {
            BeastLight.start(object, l2);
        }
        if (move < 0) {
            return false;
        }
        BeastLight.progress(object, object3, l2);
        if (move < 0) {
            return false;
        }
        try {
            BeastLight.initImage(object2);
            Object object4 = BeastLight.image(move, frame);
            int n3 = (Integer)imageWidth.invoke(object4, new Object[0]);
            int n4 = (Integer)imageHeight.invoke(object4, new Object[0]);
            int n5 = PIVOT_X[move][frame];
            int n6 = PIVOT_Y[move][frame];
            int n7 = BeastLight.number(object, "p") - (direction < 0 ? n3 - n5 : n5);
            int n8 = BeastLight.number(object, "q") - n6;
            region.invoke(object2, object4, 0, 0, n3, n4, direction < 0 ? 2 : 0, n7, n8, 20);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized int activeMoveForTest() {
        return move;
    }

    public static synchronized int currentFrameForTest() {
        return frame;
    }

    static {
        move = -1;
        frame = -1;
        direction = 1;
        previous = -1;
        COUNTS = new int[]{9, 6, 6, 7, 4, 12};
        MULTIPLIERS = new int[][]{{1, 1, 2, 1, 1, 2, 1, 1, 1}, {1, 1, 2, 1, 1, 1}, {2, 2, 1, 2, 1, 1}, {1, 1, 1, 1, 1, 1, 1}, {2, 5, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}};
        PIVOT_X = new int[][]{{14, 21, 15, 15, 15, 15, 15, 15, 17}, {15, 15, 15, 14, 13, 17}, {15, 14, 28, 25, 8, 17}, {20, 15, 18, 29, 17, 14, 22}, {15, 13, 16, 17}, {26, 25, 29, 27, 32, 39, 44, 45, 29, 18, 14, 11}};
        PIVOT_Y = new int[][]{{59, 52, 54, 52, 53, 52, 53, 53, 62}, {52, 56, 54, 54, 59, 62}, {53, 53, 56, 56, 59, 62}, {52, 52, 53, 56, 56, 57, 57}, {56, 58, 60, 63}, {49, 45, 41, 56, 55, 67, 66, 65, 66, 55, 57, 56}};
        COUNTS = new int[]{9, 6, 6, 7, 4, 12, 5};
        MULTIPLIERS = new int[][]{{1, 1, 2, 1, 1, 2, 1, 1, 1}, {1, 1, 2, 1, 1, 1}, {2, 2, 1, 2, 1, 1}, {1, 1, 1, 1, 1, 1, 1}, {2, 5, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 2, 1, 1}};
        PIVOT_X = new int[][]{{14, 21, 15, 15, 15, 15, 15, 15, 17}, {15, 15, 15, 14, 13, 17}, {15, 14, 28, 25, 8, 17}, {20, 15, 18, 29, 17, 14, 22}, {15, 13, 16, 17}, {26, 25, 29, 27, 32, 39, 44, 45, 29, 18, 14, 11}, {20, 23, 24, 20, 20}};
        PIVOT_Y = new int[][]{{59, 52, 54, 52, 53, 52, 53, 53, 62}, {52, 56, 54, 54, 59, 62}, {53, 53, 56, 56, 59, 62}, {52, 52, 53, 56, 56, 57, 57}, {56, 58, 60, 63}, {49, 45, 41, 56, 55, 67, 66, 65, 66, 55, 57, 56}, {48, 45, 45, 48, 48}};
        String[] stringArray = Arrays.copyOf(NAMES, 7);
        stringArray[6] = "Attack_Light_Agachado";
        NAMES = stringArray;
        IMAGES = (Object[][])Arrays.copyOf(IMAGES, 7);
    }

    private static void rememberDirectionIfIdle(int n2) {
        direction = move >> 31 & n2 | ~(move >> 31) & direction;
    }
}


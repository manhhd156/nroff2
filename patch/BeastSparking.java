/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Method;
import patch.BeastChase;
import patch.BeastControlPause;
import patch.BeastKiCharge;
import patch.BeastKiEnergy;

public final class BeastSparking {
    private static final String ROOT = "/x1/beast_intro/sparking/";
    private static final int[] PIVOT_X = new int[]{9, 14, 53, 56, 60, 76, 71, 70};
    private static final int[] PIVOT_Y = new int[]{56, 63, 77, 83, 87, 102, 97, 92};
    private static final int[] EXP_X = new int[]{16, 16, 17, 16};
    private static final int[] EXP_Y = new int[]{47, 49, 48, 44};
    private static final long DURATION_MS = 534L;
    private static Object owner;
    private static long began;
    private static int facing;
    private static final Object[] SPRITES;
    private static final Object[] EXPLOSION;
    private static Class<?> imageClass;
    private static Method loadImage;
    private static Method getWidth;
    private static Method getHeight;
    private static Method drawRegion;

    private BeastSparking() {
    }

    public static synchronized void cancel() {
        owner = null;
        began = 0L;
        facing = 1;
    }

    public static synchronized boolean activeFor(Object object) {
        return object != null && object == owner;
    }

    public static synchronized boolean maybeStart(Object object, Object object2, long l2) {
        if (object == null || owner != null || Math.random() >= 0.3) {
            return false;
        }
        return BeastSparking.start(object, object2, l2);
    }

    private static boolean start(Object object, Object object2, long l2) {
        if (object == null || owner != null) {
            return false;
        }
        owner = object;
        began = l2;
        int n2 = BeastSparking.coord(object2, "p") - BeastSparking.coord(object, "p");
        facing = n2 < 0 ? -1 : (n2 > 0 ? 1 : 1);
        return true;
    }

    public static synchronized boolean forceStartForTest(Object object, Object object2, long l2) {
        return BeastSparking.start(object, object2, l2);
    }

    private static int coord(Object object, String string) {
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

    public static synchronized boolean tick(Object object, long l2) {
        if (!BeastSparking.activeFor(object)) {
            return false;
        }
        if (BeastKiEnergy.finishingForTest()) {
            BeastSparking.cancel();
            BeastKiCharge.reset();
            return true;
        }
        if (l2 - began >= 534L) {
            BeastKiEnergy.gain(BeastKiEnergy.maximumKi());
            BeastSparking.cancel();
            BeastKiCharge.reset();
            BeastChase.reset();
        }
        return true;
    }

    private static Object sprite(boolean bl2, int n2) throws Exception {
        Object[] objectArray;
        if (imageClass == null) {
            imageClass = Class.forName("javax.microedition.lcdui.Image");
            loadImage = imageClass.getMethod("createImage", String.class);
            getWidth = imageClass.getMethod("getWidth", new Class[0]);
            getHeight = imageClass.getMethod("getHeight", new Class[0]);
        }
        Object[] objectArray2 = objectArray = bl2 ? EXPLOSION : SPRITES;
        if (objectArray[n2] == null) {
            String string = ROOT + (bl2 ? "Explosion/" : "Sparking/") + "frame_" + BeastSparking.pad(n2) + ".png";
            objectArray[n2] = loadImage.invoke(null, string);
        }
        return objectArray[n2];
    }

    private static String pad(int n2) {
        return n2 < 10 ? "00" + n2 : (n2 < 100 ? "0" + n2 : "" + n2);
    }

    private static void draw(Object object, Object object2, boolean bl2, int n2) throws Exception {
        Object object3 = BeastSparking.sprite(bl2, n2);
        int n3 = (Integer)getWidth.invoke(object3, new Object[0]);
        int n4 = (Integer)getHeight.invoke(object3, new Object[0]);
        int n5 = bl2 ? EXP_X[n2] : PIVOT_X[n2];
        int n6 = bl2 ? EXP_Y[n2] : PIVOT_Y[n2];
        int n7 = BeastSparking.coord(object, "p") - (facing < 0 ? n3 - n5 : n5);
        int n8 = BeastSparking.coord(object, "q") - n6;
        if (drawRegion == null) {
            Class<Integer> clazz = Integer.TYPE;
            drawRegion = object2.getClass().getMethod("a", imageClass, clazz, clazz, clazz, clazz, clazz, clazz, clazz, clazz);
        }
        drawRegion.invoke(object2, object3, 0, 0, n3, n4, facing < 0 ? 2 : 0, n7, n8, 20);
    }

    public static synchronized boolean render(Object object, Object object2) {
        if (BeastControlPause.render(object, object2)) {
            return true;
        }
        if (!BeastSparking.activeFor(object)) {
            return false;
        }
        long l2 = Math.max(0L, System.currentTimeMillis() - began);
        int n2 = Math.min(7, (int)(l2 * 15L / 1000L));
        int n3 = Math.min(3, (int)(l2 * 7L / 1000L));
        try {
            BeastSparking.draw(object, object2, true, n3);
            BeastSparking.draw(object, object2, false, n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    public static synchronized int frameForTest(long l2) {
        return owner == null ? -1 : Math.min(7, (int)(Math.max(0L, l2 - began) * 15L / 1000L));
    }

    static {
        facing = 1;
        SPRITES = new Object[8];
        EXPLOSION = new Object[4];
    }
}


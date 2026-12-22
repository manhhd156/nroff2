/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.lang.reflect.Method;
import patch.BeastChase;
import patch.BeastHeavyMotion;
import patch.BeastKiEnergy;
import patch.BeastUltimateHitKill;
import patch.DH23Access;
import patch.GohanBeastWorldBoss;

public final class BeastHitKillCharge {
    private static final int FPS = 15;
    private static final int FRAMES = 14;
    private static final int DURATION_MS = 934;
    private static final String ROOT = "/x1/beast_intro/hitkill/";
    private static final String[] ANIM = new String[]{"HitKill_Charge_Chao", "HitKill_Charge_Aereo"};
    private static final int[][] PIVOT_X = new int[][]{{14, 17, 17, 36, 58, 93, 96, 58, 40, 49, 52, 17, 17, 14}, {13, 17, 18, 37, 59, 95, 97, 59, 41, 50, 53, 18, 17, 13}};
    private static final int[][] PIVOT_Y = new int[][]{{55, 54, 53, 66, 86, 117, 118, 86, 75, 84, 87, 53, 54, 55}, {57, 56, 55, 68, 88, 120, 120, 88, 77, 86, 89, 55, 56, 57}};
    private static final int[][] FX_PIVOT_X = new int[][]{{30, 34, 35, 34, 34}, {30, 34, 35, 34, 34}};
    private static final Object[][] IMAGES = new Object[2][14];
    private static final Object[][] EFFECTS = new Object[2][5];
    private static Object owner;
    private static int kind;
    private static int frame;
    private static int facing;
    private static long startedAt;
    private static boolean increased;
    private static boolean attemptedHit;
    private static int ultimateLevel;
    private static Class<?> imageClass;
    private static Method imageLoad;
    private static Method imageWidth;
    private static Method imageHeight;
    private static Method drawRegion;

    private BeastHitKillCharge() {
    }

    private static int get(Object object, String string) {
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

    public static synchronized void reset() {
        owner = null;
        kind = -1;
        frame = 0;
        facing = 1;
        startedAt = 0L;
        increased = false;
        attemptedHit = false;
        ultimateLevel = 0;
    }

    public static synchronized boolean begin(Object object, Object object2, long l2, boolean bl2) {
        if (BeastUltimateHitKill.activeFor(object)) {
            return false;
        }
        if (object == null || object2 == null || BeastHitKillCharge.hp(object) <= 0L || BeastHitKillCharge.hp(object2) <= 0L || kind >= 0) {
            return false;
        }
        if (owner != null && owner != object) {
            BeastHitKillCharge.reset();
        }
        if (ultimateLevel >= 7) {
            return false;
        }
        if (!BeastKiEnergy.spend(100)) {
            return false;
        }
        owner = object;
        kind = bl2 ? 1 : 0;
        frame = 0;
        startedAt = l2;
        increased = false;
        attemptedHit = false;
        int n2 = BeastHitKillCharge.get(object2, "p") - BeastHitKillCharge.get(object, "p");
        if (n2 != 0) {
            int n3 = facing = n2 < 0 ? -1 : 1;
        }
        if (!bl2) {
            BeastChase.reset();
        }
        return true;
    }

    private static void hit(Object object, Object object2, long l2) {
        if (object2 == null || BeastHitKillCharge.hp(object) <= 0L || BeastHitKillCharge.hp(object2) <= 0L) {
            return;
        }
        int n2 = BeastHitKillCharge.get(object2, "p") - BeastHitKillCharge.get(object, "p");
        int n3 = BeastHitKillCharge.get(object2, "q") - BeastHitKillCharge.get(object, "q");
        if (Math.abs(n2) > 95 || Math.abs(n3) > 95) {
            return;
        }
        try {
            DH23Access.damage((c_0)object2, GohanBeastWorldBoss.rollBaseDamage());
            int n4 = n2 == 0 ? facing : (n2 < 0 ? -1 : 1);
            BeastHeavyMotion.launch(object2, n4, 150, 90, 450, l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void tickAt(Object object, Object object2, long l2) {
        if (owner != object || kind < 0) {
            return;
        }
        if (BeastHitKillCharge.hp(object) <= 0L) {
            kind = -1;
            return;
        }
        long l3 = Math.max(0L, l2 - startedAt);
        frame = Math.min(13, (int)(l3 * 15L / 1000L));
        if (frame >= 3 && !increased) {
            increased = true;
            if (ultimateLevel < 7) {
                ++ultimateLevel;
            }
        }
        if (frame >= 5 && !attemptedHit) {
            attemptedHit = true;
            BeastHitKillCharge.hit(object, object2, l2);
        }
        if (l3 >= 934L) {
            kind = -1;
        }
    }

    public static synchronized boolean activeFor(Object object) {
        return object != null && owner == object && kind >= 0;
    }

    public static synchronized boolean activeAir(Object object) {
        return BeastHitKillCharge.activeFor(object) && kind == 1;
    }

    private static Object load(int n2, int n3, boolean bl2) throws Exception {
        Object[][] objectArray;
        if (imageClass == null) {
            imageClass = Class.forName("javax.microedition.lcdui.Image");
            imageLoad = imageClass.getMethod("createImage", String.class);
            imageWidth = imageClass.getMethod("getWidth", new Class[0]);
            imageHeight = imageClass.getMethod("getHeight", new Class[0]);
        }
        Object[][] objectArray2 = objectArray = bl2 ? EFFECTS : IMAGES;
        if (objectArray[n2][n3] == null) {
            String string;
            String string2 = string = n3 < 10 ? "00" + n3 : "0" + n3;
            String string3 = bl2 ? ROOT + (n2 == 0 ? "Efeito3_Tras" : "Efeito3_Cima") + "/frame_" + string + ".png" : ROOT + ANIM[n2] + "/frame_" + string + ".png";
            objectArray[n2][n3] = imageLoad.invoke(null, string3);
        }
        return objectArray[n2][n3];
    }

    private static void draw(Object object, Object object2, int n2, int n3, int n4) throws Exception {
        int n5 = (Integer)imageWidth.invoke(object2, new Object[0]);
        int n6 = (Integer)imageHeight.invoke(object2, new Object[0]);
        if (drawRegion == null) {
            Class<Integer> clazz = Integer.TYPE;
            drawRegion = object.getClass().getMethod("a", imageClass, clazz, clazz, clazz, clazz, clazz, clazz, clazz, clazz);
        }
        drawRegion.invoke(object, object2, 0, 0, n5, n6, n4, n2, n3, 20);
    }

    private static void drawEffect(Object object, Object object2, int n2, long l2) {
        if (l2 < 133L || l2 > 720L) {
            return;
        }
        int n3 = (int)((l2 - 133L) * 17L / 1000L % 5L);
        try {
            Object object3 = BeastHitKillCharge.load(n2, n3, true);
            int n4 = (Integer)imageWidth.invoke(object3, new Object[0]);
            int n5 = (Integer)imageHeight.invoke(object3, new Object[0]);
            int n6 = BeastHitKillCharge.get(object, "p") - (facing < 0 ? n4 - FX_PIVOT_X[n2][n3] : FX_PIVOT_X[n2][n3]);
            int n7 = BeastHitKillCharge.get(object, "q") - n5;
            BeastHitKillCharge.draw(object2, object3, n6, n7, facing < 0 ? 2 : 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean render(Object object, Object object2) {
        if (!BeastHitKillCharge.activeFor(object) || object2 == null) {
            return false;
        }
        long l2 = Math.max(0L, System.currentTimeMillis() - startedAt);
        try {
            BeastHitKillCharge.drawEffect(object, object2, 0, l2);
            Object object3 = BeastHitKillCharge.load(kind, frame, false);
            int n2 = (Integer)imageWidth.invoke(object3, new Object[0]);
            int n3 = BeastHitKillCharge.get(object, "p") - (facing < 0 ? n2 - PIVOT_X[kind][frame] : PIVOT_X[kind][frame]);
            int n4 = BeastHitKillCharge.get(object, "q") - PIVOT_Y[kind][frame];
            BeastHitKillCharge.draw(object2, object3, n3, n4, facing < 0 ? 2 : 0);
            BeastHitKillCharge.drawEffect(object, object2, 1, l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    public static synchronized boolean renderOrIdle(Object object, Object object2, Object object3, long l2) {
        if (!BeastHitKillCharge.activeFor(object)) {
            return false;
        }
        BeastHitKillCharge.tickAt(object, object3, l2);
        return BeastHitKillCharge.render(object, object2);
    }

    public static synchronized int frameForTest() {
        return frame;
    }

    public static synchronized int variantForTest() {
        return kind;
    }

    public static synchronized int ultimateLevelForTest() {
        return ultimateLevel;
    }

    public static synchronized boolean attemptedHitForTest() {
        return attemptedHit;
    }

    static {
        kind = -1;
        facing = 1;
    }

    public static synchronized void consumeUltimateLevel() {
        ultimateLevel = 0;
    }
}


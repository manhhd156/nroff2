/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Method;
import patch.BeastChase;
import patch.BeastFlight;
import patch.BeastIntroAnchors;
import patch.BeastIntroPersistence;
import patch.BeastSkillSixCombat;

public final class BeastIntro {
    private static final int BOSS = -30118;
    private static final int MAP = 213;
    private static final boolean REPLAY_EACH_ENTRY = false;
    private static final String ROOT = "/x1/beast_intro/";
    private static final String[] PART = new String[]{"GohanBeast_Intro_Pt1", "GohanBeast_Intro_Pt2", "GohanBeast_Intro_Pt3", "Intro_Pt1", "Intro_Pt2", "Intro_Pt3", "Intro_Pt4", "Intro_Pt5", "Intro_Pt6", "Intro_Pt7", "Intro_Pt8", "Intro_Final", "GohanBeast_Intro_Pt4"};
    private static final int[] COUNT = new int[]{13, 9, 27, 3, 4, 2, 3, 4, 4, 4, 2, 4, 9};
    private static final int[] FPS = new int[]{14, 11, 12, 10, 15, 10, 15, 15, 15, 15, 10, 15, 12};
    private static final int[] LAST_HOLD = new int[]{0, 300, 0, 0, 0, 0, 1700, 2200, 2500, 0, 0, 300, 300};
    private static final boolean[] FULL = new boolean[]{true, true, true, true, true, false, false, false, false, true, true, true, true};
    private static final Object[][] EFFECTS = new Object[3][10];
    private static final int IDLE_FPS = 6;
    private static final Object[] IDLE_FRAMES = new Object[8];
    private static final int[] IDLE_X = new int[]{20, 20, 20, 19, 19, 19, 20, 20};
    private static final int[] IDLE_Y = new int[]{63, 63, 63, 63, 62, 63, 63, 63};
    private static final Object[] DASH_START_FRAMES = new Object[7];
    private static final int[] DASH_START_X = new int[]{40, 46, 58, 60, 40, 41, 37};
    private static final int[] DASH_START_Y = new int[]{60, 70, 86, 82, 60, 58, 59};
    private static final Object[] DASH_FRAMES = new Object[4];
    private static final int[] DASH_X = new int[]{129, 111, 114, 132};
    private static final int[] DASH_Y = new int[]{80, 80, 76, 75};
    private static final Object[][] SHADES = new Object[2][4];
    private static final long[] START = new long[COUNT.length];
    private static long total;
    private static Object subject;
    private static Object idleActor;
    private static long started;
    private static long idleSince;
    private static boolean active;
    private static boolean used;
    private static boolean cameraOwned;
    private static String scope;
    private static String saveKey;
    private static int cachedStage;
    private static int cachedFrame;
    private static Object cachedImage;
    private static Class<?> imageClass;
    private static Method imageLoad;
    private static Method imageWidth;
    private static Method imageHeight;
    private static Method region;
    private static Method imageDraw;
    private static Method translationX;
    private static Method translationY;
    private static Method translate;
    private static Method clip;
    private static Method setColor;
    private static Method fillRect;

    private BeastIntro() {
    }

    private static int frameMs(int n2, int n3) {
        int n4 = 1;
        if (n2 == 0 && n3 == 0) {
            n4 = 10;
        }
        if (n2 == 0 && n3 == 7) {
            n4 = 7;
        }
        if (n2 == 1 && n3 == 7) {
            n4 = 2;
        }
        if (n2 == 12 && n3 == 0) {
            n4 = 5;
        }
        if (n2 == 12 && n3 == 4) {
            n4 = 2;
        }
        return (1000 * n4 + FPS[n2] / 2) / FPS[n2];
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

    private static boolean isBeast(Object object) {
        return object != null && BeastIntro.number(object, "z") == -30118;
    }

    private static boolean inWorld() {
        try {
            Class<?> clazz = Class.forName("a.ba");
            if (clazz.getField("pU").getInt(null) != 213) {
                return false;
            }
            Class<?> clazz2 = Class.forName("patch.OfflineZone");
            return (Integer)clazz2.getMethod("current", new Class[0]).invoke(null, new Object[0]) == 0;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static String currentPlayer() {
        try {
            Object object = Class.forName("patch.PlayerScope").getMethod("id", new Class[0]).invoke(null, new Object[0]);
            return object == null ? "default" : object.toString();
        }
        catch (Throwable throwable) {
            return "default";
        }
    }

    private static void load() {
        String string = BeastIntro.currentPlayer();
        if (string.equals(scope)) {
            return;
        }
        scope = string;
        saveKey = "beastintro_" + Integer.toHexString(string.hashCode());
        subject = null;
        idleActor = null;
        idleSince = 0L;
        active = false;
        used = false;
        BeastIntro.clearCache();
        used = BeastIntroPersistence.read(saveKey);
    }

    private static void write() {
        BeastIntroPersistence.write(saveKey, used);
    }

    public static synchronized void onDead(Object object) {
        if (!BeastIntro.isBeast(object)) {
            return;
        }
        BeastIntro.load();
        active = false;
        subject = null;
        idleActor = null;
        idleSince = 0L;
        used = false;
        BeastIntro.clearCache();
        BeastChase.reset();
        BeastIntro.releaseCamera();
        BeastIntro.write();
    }

    public static synchronized void observe(Object object) {
        if (!BeastIntro.isBeast(object)) {
            return;
        }
        if (!BeastIntro.inWorld()) {
            if (used) {
                BeastIntro.resetVisit();
            }
            return;
        }
        BeastIntro.load();
        if (used && !active && idleActor != object) {
            idleActor = object;
            idleSince = System.currentTimeMillis();
        }
        if (active || used) {
            return;
        }
        subject = object;
        idleActor = object;
        idleSince = 0L;
        started = System.currentTimeMillis();
        active = true;
        used = true;
        BeastIntro.write();
    }

    public static synchronized boolean isPlayingActor(Object object) {
        if (!BeastIntro.isBeast(object)) {
            return false;
        }
        BeastIntro.advance();
        return active && subject == object || BeastIntro.isIdleActor(object);
    }

    public static synchronized boolean readyForChase(Object object) {
        BeastIntro.advance();
        return BeastIntro.isBeast(object) && BeastIntro.isIdleActor(object);
    }

    private static boolean isIdleActor(Object object) {
        if (BeastIntro.isBeast(object) && !active && used) {
            return BeastIntro.inWorld();
        }
        return false;
    }

    private static void advance() {
        if (used && !BeastIntro.inWorld()) {
            BeastIntro.resetVisit();
            return;
        }
        if (!active) {
            return;
        }
        if (!BeastIntro.inWorld() || subject == null || System.currentTimeMillis() - started >= total) {
            if (BeastIntro.inWorld() && subject != null && System.currentTimeMillis() - started >= total) {
                idleSince = started + total;
            }
            active = false;
            subject = null;
            BeastIntro.clearCache();
            BeastIntro.releaseCamera();
        }
    }

    private static void resetVisit() {
        active = false;
        subject = null;
        idleActor = null;
        idleSince = 0L;
        BeastIntro.clearCache();
        BeastChase.reset();
        BeastIntro.releaseCamera();
    }

    public static synchronized void focusCamera(Object object) {
        if (!BeastIntro.isBeast(object)) {
            return;
        }
        BeastIntro.advance();
        if (!active || subject != object) {
            return;
        }
        int n2 = BeastIntro.current()[0];
        if (n2 < 5 || n2 > 8) {
            return;
        }
        try {
            Class<?> clazz = Class.forName("a.am");
            Class<?> clazz2 = Class.forName("a.ba");
            int n3 = clazz.getField("kO").getInt(null);
            int n4 = clazz.getField("kP").getInt(null);
            int n5 = clazz2.getField("pM").getInt(null);
            int n6 = clazz2.getField("pN").getInt(null);
            if (n3 < 80 || n4 < 80 || n5 <= n3 || n6 <= n4) {
                return;
            }
            int n7 = BeastIntro.number(object, "p") - n3 / 2;
            int n8 = BeastIntro.number(object, "q") - n4 * 3 / 4;
            n7 = Math.max(24, Math.min(n7, n5 - n3 - 24));
            n8 = Math.max(0, Math.min(n8, n6 - n4 - 24));
            clazz.getField("lf").setInt(null, n7);
            clazz.getField("lg").setInt(null, n8);
            if (!cameraOwned) {
                clazz.getField("kZ").setInt(null, n7);
                clazz.getField("la").setInt(null, n8);
                cameraOwned = true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void releaseCamera() {
        if (!cameraOwned) {
            return;
        }
        cameraOwned = false;
        try {
            Object object = Class.forName("patch.DH23Access").getMethod("player", new Class[0]).invoke(null, new Object[0]);
            if (object == null) {
                return;
            }
            Class<?> clazz = Class.forName("a.am");
            int n2 = clazz.getField("kO").getInt(null);
            int n3 = clazz.getField("kP").getInt(null);
            clazz.getField("lf").setInt(null, Math.max(24, BeastIntro.number(object, "p") - n2 / 2));
            clazz.getField("lg").setInt(null, Math.max(0, BeastIntro.number(object, "q") - n3 * 3 / 4));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int[] current() {
        long l2 = System.currentTimeMillis() - started;
        if (l2 < 0L) {
            l2 = 0L;
        }
        for (int i = 0; i < COUNT.length; ++i) {
            int n2;
            int n3;
            long l3;
            long l4 = l3 = i + 1 < COUNT.length ? START[i + 1] : total;
            if (l2 >= l3) continue;
            l2 -= START[i];
            for (n3 = 0; n3 < COUNT[i]; ++n3) {
                n2 = BeastIntro.frameMs(i, n3);
                if (l2 < (long)n2) {
                    return new int[]{i, n3};
                }
                l2 -= (long)n2;
            }
            if (i >= 6 && i <= 8) {
                n3 = COUNT[i] * (1000 / FPS[i]);
                n2 = (int)((System.currentTimeMillis() - started - START[i]) % (long)n3);
                return new int[]{i, n2 / (1000 / FPS[i])};
            }
            return new int[]{i, COUNT[i] - 1};
        }
        return new int[]{COUNT.length - 1, COUNT[COUNT.length - 1] - 1};
    }

    private static void clearCache() {
        cachedStage = -1;
        cachedFrame = -1;
        cachedImage = null;
    }

    private static String three(int n2) {
        if (n2 < 10) {
            return "00" + n2;
        }
        if (n2 < 100) {
            return "0" + n2;
        }
        return Integer.toString(n2);
    }

    private static void initImage() throws Exception {
        if (imageClass != null) {
            return;
        }
        imageClass = Class.forName("javax.microedition.lcdui.Image");
        imageLoad = imageClass.getMethod("createImage", String.class);
        imageWidth = imageClass.getMethod("getWidth", new Class[0]);
        imageHeight = imageClass.getMethod("getHeight", new Class[0]);
    }

    private static Object frame(int n2, int n3) {
        if (n2 == cachedStage && n3 == cachedFrame) {
            return cachedImage;
        }
        BeastIntro.clearCache();
        cachedStage = n2;
        cachedFrame = n3;
        try {
            BeastIntro.initImage();
            String string = FULL[n2] ? (n2 < 3 || n2 == 12 ? "cinematic/" : "fullscreen/") : "native/";
            cachedImage = imageLoad.invoke(null, ROOT + string + PART[n2] + "/frame_" + BeastIntro.three(n3) + ".png");
        }
        catch (Throwable throwable) {
            cachedImage = null;
        }
        return cachedImage;
    }

    private static Object idleFrame(int n2) {
        Object object = IDLE_FRAMES[n2];
        if (object != null) {
            return object;
        }
        try {
            BeastIntro.initImage();
            BeastIntro.IDLE_FRAMES[n2] = object = imageLoad.invoke(null, "/x1/beast_intro/idle/Parado/frame_" + BeastIntro.three(n2) + ".png");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return object;
    }

    private static Object movementFrame(int n2, int n3) {
        Object[] objectArray = n2 == 1 ? DASH_START_FRAMES : DASH_FRAMES;
        Object object = objectArray[n3];
        if (object != null) {
            return object;
        }
        try {
            BeastIntro.initImage();
            String string = n2 == 1 ? "Dash_Start" : "Dash";
            objectArray[n3] = object = imageLoad.invoke(null, "/x1/beast_intro/chase/" + string + "/frame_" + BeastIntro.three(n3) + ".png");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return object;
    }

    private static void initCanvas(Object object) throws Exception {
        if (region != null) {
            return;
        }
        BeastIntro.initImage();
        Class<?> clazz = object.getClass();
        Class<Integer> clazz2 = Integer.TYPE;
        region = clazz.getMethod("a", imageClass, clazz2, clazz2, clazz2, clazz2, clazz2, clazz2, clazz2, clazz2);
        imageDraw = clazz.getMethod("a", imageClass, clazz2, clazz2, clazz2);
        translationX = clazz.getMethod("i", new Class[0]);
        translationY = clazz.getMethod("j", new Class[0]);
        translate = clazz.getMethod("e", clazz2, clazz2);
        clip = clazz.getMethod("f", clazz2, clazz2, clazz2, clazz2);
        setColor = clazz.getMethod("p", clazz2);
        fillRect = clazz.getMethod("e", clazz2, clazz2, clazz2, clazz2);
    }

    private static Object effect(int n2, int n3) {
        int n4 = n2 == 2 ? 0 : n3;
        Object object = EFFECTS[n2][n4];
        if (object != null) {
            return object;
        }
        try {
            BeastIntro.initImage();
            String string = n2 == 0 ? "wind_back" : (n2 == 1 ? "wind_front" : "rocks");
            BeastIntro.EFFECTS[n2][n4] = object = imageLoad.invoke(null, "/x1/beast_intro/effects/" + string + "/frame_" + BeastIntro.three(n4) + ".png");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return object;
    }

    private static Object shade(int n2, int n3) {
        if (n3 <= 0 || n3 > 3) {
            return null;
        }
        Object object = SHADES[n2][n3];
        if (object != null) {
            return object;
        }
        try {
            BeastIntro.initImage();
            String string = n2 == 0 ? "black_" : "white_";
            BeastIntro.SHADES[n2][n3] = object = imageLoad.invoke(null, "/x1/beast_intro/transitions/" + string + n3 + ".png");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return object;
    }

    private static int transition(int n2, long l2) {
        long l3 = START[n2];
        long l4 = n2 + 1 < START.length ? START[n2 + 1] : total;
        long l5 = l2 - l3;
        long l6 = l4 - l2;
        if ((n2 == 4 || n2 == 8 || n2 == 11) && l6 > 0L && l6 < 160L) {
            return (int)(255L * (160L - l6) / 160L);
        }
        if ((n2 == 5 || n2 == 9 || n2 == 12) && l5 >= 0L && l5 < 160L) {
            return (int)(255L * (160L - l5) / 160L);
        }
        if (n2 == 6 && l6 > 0L && l6 < 150L) {
            return 256 + (int)(255L * (150L - l6) / 150L);
        }
        if (n2 == 7 && l5 >= 0L && l5 < 180L) {
            return 256 + (int)(255L * (180L - l5) / 180L);
        }
        return -1;
    }

    private static void drawEffect(Object object, int n2, int n3, int n4, int n5) throws Exception {
        Object object2 = BeastIntro.effect(n2, n3);
        if (object2 == null) {
            return;
        }
        int n6 = (Integer)imageWidth.invoke(object2, new Object[0]);
        int n7 = (Integer)imageHeight.invoke(object2, new Object[0]);
        if (n2 == 2) {
            region.invoke(object, object2, 0, 0, n6, n7, 0, n4 - 40, n5 - 84, 20);
        } else {
            region.invoke(object, object2, 0, 0, n6, n7, 0, n4 - n6 / 2, n5 - n7 / 2, 20);
        }
    }

    public static synchronized boolean renderBoss(Object object, Object object2) {
        Object object3;
        int n2;
        int n3;
        int n4;
        if (BeastFlight.renderOrLight(object, object2)) {
            return true;
        }
        if (!BeastIntro.isBeast(object) || object2 == null) {
            return false;
        }
        BeastIntro.advance();
        boolean bl2 = BeastIntro.isIdleActor(object);
        if (!(bl2 || active && subject == object)) {
            return false;
        }
        if (bl2) {
            BeastChase.tick(object);
        }
        int[] nArray = bl2 ? null : BeastIntro.current();
        int n5 = n4 = bl2 ? -1 : nArray[0];
        if (!bl2 && FULL[n4]) {
            return true;
        }
        int n6 = 0;
        int n7 = bl2 ? BeastChase.phase(object) : 0;
        int n8 = 0;
        if (bl2) {
            long l2 = System.currentTimeMillis() - idleSince;
            if (l2 < 0L) {
                l2 = 0L;
            }
            n6 = (int)(l2 * 6L / 1000L % (long)IDLE_FRAMES.length);
            if (n7 != 0) {
                long l3 = BeastChase.phaseElapsed(object);
                n3 = n7 == 1 ? DASH_START_FRAMES.length : DASH_FRAMES.length;
                n2 = n7 == 1 ? 30 : 15;
                n8 = (int)(l3 * (long)n2 / 1000L % (long)n3);
            }
        }
        Object object4 = bl2 ? (n7 == 0 ? BeastIntro.idleFrame(n6) : BeastIntro.movementFrame(n7, n8)) : (object3 = BeastIntro.frame(n4, nArray[1]));
        if (object3 == null) {
            return true;
        }
        try {
            int n9;
            int n10;
            BeastIntro.initCanvas(object2);
            int n11 = (Integer)imageWidth.invoke(object3, new Object[0]);
            int n12 = (Integer)imageHeight.invoke(object3, new Object[0]);
            int n13 = bl2 ? (n7 == 0 ? IDLE_X[n6] : (n7 == 1 ? DASH_START_X[n8] : DASH_X[n8])) : (n10 = BeastIntroAnchors.x(n4, nArray[1]));
            n3 = bl2 ? (n7 == 0 ? IDLE_Y[n6] : (n7 == 1 ? DASH_START_Y[n8] : DASH_Y[n8])) : BeastIntroAnchors.y(n4, nArray[1]);
            n2 = BeastIntro.number(object, "p");
            int n14 = BeastIntro.number(object, "q");
            int n15 = n9 = bl2 ? 0 : (int)((System.currentTimeMillis() - started - START[n4]) / 77L) % 10;
            if (n4 >= 6 && n4 <= 8) {
                if (n4 >= 7) {
                    BeastIntro.drawEffect(object2, 2, 0, n2, n14 + 5);
                }
                BeastIntro.drawEffect(object2, 0, n9, n2, n14 - 76);
            }
            int n16 = n7 == 0 ? 1 : BeastChase.direction(object);
            try {
                Object object5 = Class.forName("patch.DH23Access").getMethod("player", new Class[0]).invoke(null, new Object[0]);
                if (n7 == 0 && object5 != null && BeastIntro.number(object5, "p") < BeastIntro.number(object, "p")) {
                    n16 = -1;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            int n17 = n16 < 0 ? 2 : 0;
            int n18 = n2 - (n16 < 0 ? n11 - n10 : n10);
            int n19 = n14 - n3;
            region.invoke(object2, object3, 0, 0, n11, n12, n17, n18, n19, 20);
            if (n4 >= 6 && n4 <= 8) {
                BeastIntro.drawEffect(object2, 1, n9, n2, n14 - 76);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    public static synchronized void paintTop(Object object) {
        Object object2;
        if (object == null) {
            BeastSkillSixCombat.paintCinematic(object);
            return;
        }
        BeastIntro.advance();
        if (!active) {
            BeastSkillSixCombat.paintCinematic(object);
            return;
        }
        int[] nArray = BeastIntro.current();
        int n2 = nArray[0];
        boolean bl2 = FULL[n2];
        long l2 = System.currentTimeMillis() - started;
        int n3 = BeastIntro.transition(n2, l2);
        if (!bl2 && n3 < 0) {
            BeastSkillSixCombat.paintCinematic(object);
            return;
        }
        Object object3 = object2 = bl2 ? BeastIntro.frame(n2, nArray[1]) : null;
        if (bl2 && object2 == null) {
            BeastSkillSixCombat.paintCinematic(object);
            return;
        }
        try {
            BeastIntro.initCanvas(object);
            int n4 = (Integer)translationX.invoke(object, new Object[0]);
            int n5 = (Integer)translationY.invoke(object, new Object[0]);
            if (n4 != 0 || n5 != 0) {
                translate.invoke(object, -n4, -n5);
            }
            Class<?> clazz = Class.forName("a.ai");
            int n6 = clazz.getField("jZ").getInt(null);
            int n7 = clazz.getField("ka").getInt(null);
            clip.invoke(object, 0, 0, n6, n7);
            if (bl2) {
                setColor.invoke(object, 0);
                fillRect.invoke(object, 0, 0, n6, n7);
                imageDraw.invoke(object, object2, n6 / 2, n7 / 2, 3);
            }
            if (n3 >= 0) {
                Object object4;
                int n8 = n3 / 256;
                int n9 = n3 % 256;
                int n10 = (n9 + 32) / 64;
                if (n10 >= 4) {
                    setColor.invoke(object, n8 == 0 ? 0 : 0xFFFFFF);
                    fillRect.invoke(object, 0, 0, n6, n7);
                } else if (n10 >= 1 && (object4 = BeastIntro.shade(n8, n10)) != null) {
                    imageDraw.invoke(object, object4, n6 / 2, n7 / 2, 3);
                }
            }
            if (n4 != 0 || n5 != 0) {
                translate.invoke(object, n4, n5);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        BeastSkillSixCombat.paintCinematic(object);
    }

    static {
        cachedStage = -1;
        cachedFrame = -1;
        for (int i = 0; i < COUNT.length; ++i) {
            BeastIntro.START[i] = total;
            for (int j = 0; j < COUNT[i]; ++j) {
                total += (long)BeastIntro.frameMs(i, j);
            }
            total += (long)LAST_HOLD[i];
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import java.lang.reflect.Method;
import java.util.Random;
import patch.BeastControlPause;
import patch.BeastFlight;
import patch.BeastGroundHeavy;
import patch.BeastHeavyMotion;
import patch.BeastHitKillCharge;
import patch.BeastIntro;
import patch.BeastKiCharge;
import patch.BeastKiEnergy;
import patch.BeastKnockback;
import patch.BeastLight;
import patch.BeastReaction;
import patch.BeastSkillOneCombat;
import patch.BeastSpecialCombat;
import patch.GohanBeastWorldBoss;

public final class BeastGroundMedium {
    private static final String[] NAMES = new String[]{"Attack_Medium", "Attack_Medium_Agachado"};
    private static final int[][] TIMING = new int[][]{{1, 2, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 3, 1, 1, 1, 1}};
    private static final int[][] PIVOT_X = new int[][]{{15, 13, 16, 20, 15, 15, 17, 21, 21, 20, 16, 16, 17, 17, 20}, {26, 35, 41, 37, 21, 13, 18}};
    private static final int[][] PIVOT_Y = new int[][]{{57, 57, 57, 57, 56, 63, 60, 58, 57, 60, 51, 50, 55, 62, 63}, {45, 39, 35, 42, 53, 50, 49}};
    private static final int[] TELE_X = new int[]{21, 21, 15, 8};
    private static final int[] TELE_Y = new int[]{63, 63, 59, 64};
    private static final int FPS = 17;
    private static final int TELE_FPS = 18;
    private static final int TELE_MS = 223;
    private static final int TELE_MOVE_MS = 112;
    private static final int SLIDE_BEGIN_MS = 118;
    private static final int SLIDE_END_MS = 353;
    private static final int TELE_DISTANCE = 150;
    private static final int SLIDE_PAST = 70;
    private static final int KNOCKBACK = 150;
    private static final Random RANDOM = new Random();
    private static final Object[][] IMAGES = new Object[3][];
    private static Object owner;
    private static int current;
    private static int phase;
    private static int frame;
    private static int direction;
    private static int lightCount;
    private static int pending;
    private static int heavyPending;
    private static int chargePending;
    private static int hitKillPending;
    private static boolean previousLight;
    private static boolean hitFirst;
    private static boolean hitSecond;
    private static boolean teleMoved;
    private static long phaseAt;
    private static long restUntil;
    private static long chargeRecoveryUntil;
    private static int slideFrom;
    private static int slideTo;
    private static Class<?> imageClass;
    private static Method imageLoad;
    private static Method imageWidth;
    private static Method imageHeight;
    private static Method drawRegion;

    private BeastGroundMedium() {
    }

    public static synchronized void reset() {
        BeastSpecialCombat.reset();
        BeastSkillOneCombat.reset();
        owner = null;
        current = -1;
        phase = 0;
        frame = 0;
        direction = 1;
        lightCount = 0;
        pending = 0;
        heavyPending = 0;
        chargePending = 0;
        hitKillPending = 0;
        BeastGroundHeavy.reset();
        BeastKiCharge.reset();
        BeastHitKillCharge.reset();
        BeastReaction.reset();
        previousLight = false;
        hitFirst = false;
        hitSecond = false;
        teleMoved = false;
        phaseAt = 0L;
        restUntil = 0L;
        chargeRecoveryUntil = 0L;
        slideFrom = 0;
        slideTo = 0;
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

    private static void putX(Object object, int n2) {
        if (object == null) {
            return;
        }
        try {
            object.getClass().getField("p").setInt(object, n2);
            object.getClass().getField("g").setInt(object, n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Object player() {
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
            return (Long)Class.forName("patch.DH23Access").getMethod("hp", Class.forName("a.c")).invoke(null, object);
        }
        catch (Throwable throwable) {
            return 0L;
        }
    }

    private static int clampX(int n2) {
        int n3 = ba.pM;
        return n3 > 80 ? Math.max(34, Math.min(n3 - 34, n2)) : n2;
    }

    private static int duration(int n2) {
        int n3 = 0;
        for (int i = 0; i < TIMING[n2].length; ++i) {
            n3 += TIMING[n2][i];
        }
        return (n3 * 1000 + 17 - 1) / 17;
    }

    private static int frameAt(int n2, long l2) {
        long l3 = Math.max(0L, l2) * 17L / 1000L;
        for (int i = 0; i < TIMING[n2].length; ++i) {
            if ((l3 -= (long)TIMING[n2][i]) >= 0L) continue;
            return i;
        }
        return TIMING[n2].length - 1;
    }

    private static boolean damageOne(Object object, Object object2, int n2) {
        if (BeastGroundMedium.hp(object) <= 0L || BeastGroundMedium.hp(object2) <= 0L) {
            return false;
        }
        int n3 = BeastGroundMedium.get(object2, "p") - BeastGroundMedium.get(object, "p");
        int n4 = BeastGroundMedium.get(object2, "q") - BeastGroundMedium.get(object, "q");
        if (Math.abs(n3) > n2 || Math.abs(n4) > 57 || n3 * direction < -8) {
            return false;
        }
        return BeastGroundMedium.applyDamage(object2);
    }

    private static boolean applyDamage(Object object) {
        if (BeastGroundMedium.hp(object) <= 0L) {
            return false;
        }
        try {
            Class.forName("patch.DH23Access").getMethod("damage", Class.forName("a.c"), Long.TYPE).invoke(null, object, GohanBeastWorldBoss.rollBaseDamage());
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void knockback(Object object) {
        BeastKnockback.start(object, direction);
    }

    private static void noteFinishedLight() {
        BeastSpecialCombat.onLightFinished();
        if (++lightCount % 5 == 0) {
            ++pending;
        }
        if (lightCount % 8 == 0) {
            ++heavyPending;
        }
        if (lightCount % 15 == 0) {
            ++chargePending;
        }
        if (lightCount % 12 == 0) {
            ++hitKillPending;
        }
        BeastSkillOneCombat.onLightFinished();
        if (BeastHitKillCharge.ultimateLevelForTest() >= 7) {
            hitKillPending = 0;
        }
    }

    private static void start(int n2, Object object, Object object2, long l2) {
        current = n2;
        phase = n2 == 1 ? 0 : 1;
        frame = 0;
        hitFirst = false;
        hitSecond = false;
        teleMoved = false;
        int n3 = BeastGroundMedium.get(object2, "p") - BeastGroundMedium.get(object, "p");
        if (n3 != 0) {
            direction = n3 < 0 ? -1 : 1;
        }
        phaseAt = l2;
    }

    private static void placeTeleport(Object object, Object object2) {
        int n2 = BeastGroundMedium.get(object2, "p");
        int n3 = n2 - direction * 150;
        int n4 = ba.pM;
        if (n4 > 400 && (n3 < 34 || n3 > n4 - 34)) {
            direction = -direction;
            n3 = n2 - direction * 150;
        }
        slideFrom = BeastGroundMedium.clampX(n3);
        slideTo = BeastGroundMedium.clampX(n2 + direction * 70);
        BeastGroundMedium.putX(object, slideFrom);
        teleMoved = true;
    }

    private static void slide(Object object, Object object2, long l2) {
        long l3 = Math.max(0L, Math.min(235L, l2 - 118L));
        long l4 = 235L;
        int n2 = slideFrom + (int)((long)(slideTo - slideFrom) * l3 / l4);
        int n3 = BeastGroundMedium.get(object, "p");
        int n4 = BeastGroundMedium.get(object2, "p");
        if (!hitFirst && BeastGroundMedium.hp(object) > 0L && BeastGroundMedium.hp(object2) > 0L && Math.abs(BeastGroundMedium.get(object2, "q") - BeastGroundMedium.get(object, "q")) <= 57 && (Math.abs(n4 - n2) <= 22 || (n4 - n3) * direction >= 0 && (n4 - n2) * direction <= 0)) {
            hitFirst = BeastGroundMedium.applyDamage(object2);
        }
        BeastGroundMedium.putX(object, n2);
    }

    private static void progress(Object object, Object object2, long l2) {
        if (current < 0) {
            return;
        }
        long l3 = Math.max(0L, l2 - phaseAt);
        if (phase == 0) {
            frame = Math.min(3, (int)(l3 * 18L / 1000L));
            if (!teleMoved && l3 >= 112L && object2 != null) {
                BeastGroundMedium.placeTeleport(object, object2);
            }
            if (l3 < 223L) {
                return;
            }
            phase = 1;
            frame = 0;
            l3 = Math.max(0L, l2 - (phaseAt += 223L));
        }
        frame = BeastGroundMedium.frameAt(current, l3);
        if (current == 0) {
            if (!hitFirst && frame >= 3) {
                hitFirst = true;
                BeastGroundMedium.damageOne(object, object2, 55);
            }
            if (!hitSecond && frame >= 8) {
                hitSecond = true;
                if (BeastGroundMedium.damageOne(object, object2, 55)) {
                    BeastGroundMedium.knockback(object2);
                }
            }
        } else if (teleMoved && l3 >= 118L) {
            BeastGroundMedium.slide(object, object2, l3);
        }
        if (l3 >= (long)BeastGroundMedium.duration(current)) {
            current = -1;
            restUntil = l2 + 160L;
        }
    }

    private static Object sprite(int n2, int n3) throws Exception {
        if (imageClass == null) {
            imageClass = Class.forName("javax.microedition.lcdui.Image");
            imageLoad = imageClass.getMethod("createImage", String.class);
            imageWidth = imageClass.getMethod("getWidth", new Class[0]);
            imageHeight = imageClass.getMethod("getHeight", new Class[0]);
        }
        if (IMAGES[n2] == null) {
            BeastGroundMedium.IMAGES[n2] = new Object[n2 == 2 ? 4 : TIMING[n2].length];
        }
        if (IMAGES[n2][n3] == null) {
            String string = "frame_" + (n3 < 10 ? "00" : "0") + n3 + ".png";
            String string2 = n2 == 2 ? "/x1/beast_intro/teleport/Teletransporte_Chao/" + string : "/x1/beast_intro/ground/" + NAMES[n2] + "/" + string;
            BeastGroundMedium.IMAGES[n2][n3] = imageLoad.invoke(null, string2);
        }
        return IMAGES[n2][n3];
    }

    private static boolean renderMove(Object object, Object object2) {
        if (BeastControlPause.render(object, object2)) {
            return true;
        }
        if (current < 0) {
            return false;
        }
        int n2 = phase == 0 ? 2 : current;
        int n3 = frame;
        try {
            Object object3 = BeastGroundMedium.sprite(n2, n3);
            int n4 = (Integer)imageWidth.invoke(object3, new Object[0]);
            int n5 = (Integer)imageHeight.invoke(object3, new Object[0]);
            int n6 = n2 == 2 ? TELE_X[n3] : PIVOT_X[n2][n3];
            int n7 = n2 == 2 ? TELE_Y[n3] : PIVOT_Y[n2][n3];
            int n8 = BeastGroundMedium.get(object, "p") - (direction < 0 ? n4 - n6 : n6);
            int n9 = BeastGroundMedium.get(object, "q") - n7;
            if (drawRegion == null) {
                Class<Integer> clazz = Integer.TYPE;
                drawRegion = object2.getClass().getMethod("a", imageClass, clazz, clazz, clazz, clazz, clazz, clazz, clazz, clazz);
            }
            drawRegion.invoke(object2, object3, 0, 0, n4, n5, direction < 0 ? 2 : 0, n8, n9, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    public static synchronized boolean renderOrLight(Object object, Object object2) {
        boolean bl2;
        boolean bl3;
        if (BeastControlPause.render(object, object2)) {
            return true;
        }
        if (object == null || object2 == null || BeastGroundMedium.get(object, "z") != -30118) {
            return false;
        }
        BeastKnockback.tick();
        BeastHeavyMotion.tick();
        if (owner != object) {
            BeastGroundMedium.reset();
            owner = object;
        }
        if (!BeastIntro.readyForChase(object) || BeastGroundMedium.hp(object) <= 0L) {
            BeastGroundMedium.reset();
            return false;
        }
        long l2 = System.currentTimeMillis();
        Object object3 = BeastGroundMedium.player();
        if (BeastSpecialCombat.renderActive(object, object2)) {
            return true;
        }
        if (BeastSkillOneCombat.activeOrHeavy(object)) {
            return BeastSkillOneCombat.renderActiveOrHeavy(object, object2);
        }
        if (current >= 0) {
            BeastGroundMedium.progress(object, object3, l2);
            if (current >= 0) {
                return BeastGroundMedium.renderMove(object, object2);
            }
        }
        if (BeastHitKillCharge.activeFor(object)) {
            if (BeastHitKillCharge.renderOrIdle(object, object2, object3, l2)) {
                return true;
            }
            chargeRecoveryUntil = l2 + 160L;
            return false;
        }
        if (BeastKiEnergy.ensureActive(object)) {
            if (BeastKiCharge.renderOrIdle(object, object2, l2)) {
                return true;
            }
            chargeRecoveryUntil = l2 + 160L;
            return false;
        }
        boolean bl4 = bl3 = BeastLight.activeMoveForTest() >= 0;
        if (previousLight && !bl3) {
            BeastGroundMedium.noteFinishedLight();
        }
        if (!bl3 && l2 >= restUntil && l2 >= chargeRecoveryUntil && chargePending > 0 && BeastGroundMedium.hp(object3) > 0L && BeastFlight.modeForTest() == 0 && BeastKiEnergy.beginIfLow(object, object3, l2)) {
            --chargePending;
            previousLight = false;
            return BeastKiCharge.renderOrIdle(object, object2, l2);
        }
        if (!bl3 && l2 >= restUntil && l2 >= chargeRecoveryUntil && hitKillPending > 0 && BeastGroundMedium.hp(object3) > 0L && BeastFlight.modeForTest() == 0 && Math.abs(BeastGroundMedium.get(object3, "p") - BeastGroundMedium.get(object, "p")) <= 70 && Math.abs(BeastGroundMedium.get(object3, "q") - BeastGroundMedium.get(object, "q")) <= 65 && BeastHitKillCharge.begin(object, object3, l2, false)) {
            --hitKillPending;
            previousLight = false;
            return BeastHitKillCharge.renderOrIdle(object, object2, object3, l2);
        }
        if (!bl3 && l2 >= restUntil && l2 >= chargeRecoveryUntil && BeastGroundMedium.hp(object3) > 0L && heavyPending > 0 && Math.abs(BeastGroundMedium.get(object3, "p") - BeastGroundMedium.get(object, "p")) <= 60 && Math.abs(BeastGroundMedium.get(object3, "q") - BeastGroundMedium.get(object, "q")) <= 57 && BeastGroundHeavy.begin(object, object3, l2)) {
            --heavyPending;
            previousLight = false;
            return BeastSkillOneCombat.renderActiveOrHeavy(object, object2);
        }
        if (!bl3 && l2 >= restUntil && l2 >= chargeRecoveryUntil && BeastGroundMedium.hp(object3) > 0L && pending > 0 && Math.abs(BeastGroundMedium.get(object3, "p") - BeastGroundMedium.get(object, "p")) <= 24 && Math.abs(BeastGroundMedium.get(object3, "q") - BeastGroundMedium.get(object, "q")) <= 57) {
            --pending;
            BeastGroundMedium.start(RANDOM.nextInt(2), object, object3, l2);
            previousLight = false;
            return BeastGroundMedium.renderMove(object, object2);
        }
        if (l2 < chargeRecoveryUntil) {
            previousLight = false;
            return false;
        }
        if (BeastSpecialCombat.tryStartOrRender(object, object2)) {
            previousLight = false;
            return true;
        }
        boolean bl5 = BeastSkillOneCombat.renderOrLight(object, object2);
        boolean bl6 = bl2 = BeastLight.activeMoveForTest() >= 0;
        if (bl3 && !bl2) {
            BeastGroundMedium.noteFinishedLight();
        }
        previousLight = bl2;
        return bl5;
    }

    public static synchronized boolean activeFor(Object object) {
        return current >= 0 && owner == object;
    }

    public static synchronized int activeMoveForTest() {
        return current;
    }

    public static synchronized int phaseForTest() {
        return phase;
    }

    public static synchronized int frameForTest() {
        return frame;
    }

    public static synchronized int lightCountForTest() {
        return lightCount;
    }

    public static synchronized int pendingForTest() {
        return pending;
    }

    public static synchronized int heavyPendingForTest() {
        return heavyPending;
    }

    public static synchronized int chargePendingForTest() {
        return chargePending;
    }

    public static synchronized int hitKillPendingForTest() {
        return hitKillPending;
    }

    static {
        current = -1;
        direction = 1;
    }
}


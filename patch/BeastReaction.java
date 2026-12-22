/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Random;
import patch.BeastAirSlam;
import patch.BeastControlPause;
import patch.BeastFlight;
import patch.BeastKiEnergy;
import patch.BeastKnockback;
import patch.BeastLight;
import patch.BeastReactionLightPolicy;
import patch.BeastSkillSevenCombat;
import patch.BeastUltimateHitKill;
import patch.DH23Access;

public final class BeastReaction {
    private static final String ROOT = "/x1/beast_intro/reaction/";
    private static final String[] NAMES = new String[]{"Dano_Chao1", "Dano_Chao2", "Dano_Aereo1", "Dano_Aereo2", "Dano_Aereo3", "Dano_Aereo4", "Defesa_Chao", "Defesa_Ar", "Defesa_Agachado"};
    private static final int[] PIVOT_X = new int[]{31, 13, 21, 14, 20, 15, 14, 11, 12};
    private static final int[] PIVOT_Y = new int[]{55, 54, 57, 58, 56, 57, 56, 57, 53};
    private static final Object[] IMAGES = new Object[NAMES.length];
    private static final Random RNG = new Random();
    private static final long MIN_MS = 180L;
    private static final long AFTER_HIT_MS = 180L;
    private static final long MAX_MS = 1800L;
    private static Object owner;
    private static boolean active;
    private static int pose;
    private static int face;
    private static long beganAt;
    private static long lastHitAt;
    private static Object observedBoss;
    private static long observedHp;
    private static Class<?> imageClass;
    private static Method imageLoad;
    private static Method width;
    private static Method height;
    private static Method draw;

    private BeastReaction() {
    }

    private static int field(Object object, String string) {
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

    private static boolean eligible(Object object) {
        if (BeastUltimateHitKill.activeFor(object)) {
            return false;
        }
        if (object == null || BeastReaction.field(object, "z") != -30118 || BeastReaction.hp(object) <= 0L) {
            return false;
        }
        try {
            return BeastKiEnergy.allowReaction(object);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static boolean airborne() {
        int n2 = BeastFlight.modeForTest();
        return n2 != 0 && n2 != 6;
    }

    private static int choosePose() {
        boolean bl2 = BeastReaction.airborne();
        if (RNG.nextInt(10) == 0) {
            return bl2 ? 7 : (BeastLight.activeMoveForTest() == 6 ? 8 : 6);
        }
        return bl2 ? 2 + RNG.nextInt(4) : RNG.nextInt(2);
    }

    private static boolean guarding() {
        return pose >= 6;
    }

    private static boolean begin(Object object, long l2) {
        c_0 c_02;
        if (!BeastReaction.eligible(object)) {
            return false;
        }
        try {
            c_02 = DH23Access.player();
        }
        catch (Throwable throwable) {
            return false;
        }
        if (c_02 == null || c_02 == object || BeastReaction.hp(c_02) <= 0L) {
            return false;
        }
        if (!BeastReactionLightPolicy.shouldBegin()) {
            return false;
        }
        owner = object;
        active = true;
        pose = BeastReactionLightPolicy.poseForContext(BeastReaction.choosePose());
        face = BeastReaction.field(c_02, "p") < BeastReaction.field(object, "p") ? -1 : 1;
        beganAt = l2;
        lastHitAt = l2;
        return true;
    }

    public static synchronized boolean nativeIncoming(Object object, long l2, long l3) {
        if (BeastControlPause.isPaused(object)) {
            return false;
        }
        if (BeastSkillSevenCombat.absorbAndCounter(object, l2, l3)) {
            return true;
        }
        if (l2 <= 0L && l3 <= 0L) {
            return false;
        }
        long l4 = System.currentTimeMillis();
        if (active && owner == object) {
            lastHitAt = l4;
            return BeastReaction.guarding();
        }
        if (!BeastReaction.begin(object, l4)) {
            return false;
        }
        observedBoss = object;
        observedHp = BeastReaction.hp(object);
        return BeastReaction.guarding();
    }

    public static synchronized void observeHp(Object object, long l2) {
        BeastSkillSevenCombat.protectHp(object);
        if (object == null || BeastReaction.field(object, "z") != -30118) {
            return;
        }
        long l3 = BeastReaction.hp(object);
        if (observedBoss != object) {
            observedBoss = object;
            observedHp = l3;
            return;
        }
        if (observedHp > 0L && l3 < observedHp && l3 > 0L) {
            if (active && owner == object) {
                lastHitAt = l2;
            } else {
                BeastReaction.begin(object, l2);
            }
            if (active && owner == object && BeastReaction.guarding()) {
                try {
                    DH23Access.setHp((c_0)object, observedHp);
                    l3 = observedHp;
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
        observedHp = l3;
    }

    private static void shiftField(String string, long l2, String ... stringArray) {
        try {
            Class<?> clazz = Class.forName("patch." + string);
            for (String string2 : stringArray) {
                try {
                    Field field = clazz.getDeclaredField(string2);
                    field.setAccessible(true);
                    long l3 = field.getLong(null);
                    if (l3 <= 0L) continue;
                    field.setLong(null, l3 + l2);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void resumeClocks(long l2) {
        if (l2 <= 0L) {
            return;
        }
        BeastReaction.shiftField("BeastLight", l2, "begun", "restUntil");
        BeastReaction.shiftField("BeastGroundMedium", l2, "phaseAt", "restUntil", "chargeRecoveryUntil");
        BeastReaction.shiftField("BeastGroundHeavy", l2, "began", "nextAllowed");
        BeastReaction.shiftField("BeastHeavyEffects", l2, "begun");
        BeastReaction.shiftField("BeastHeavyMotion", l2, "begun", "holdBegan", "releaseBegan");
        BeastReaction.shiftField("BeastFlight", l2, "modeSince", "lastTick", "airLightRestUntil", "airPendingSince", "groundedSince");
        BeastReaction.shiftField("BeastChase", l2, "stateAt", "movedAt");
        BeastReaction.shiftField("BeastKiCharge", l2, "begun");
        BeastReaction.shiftField("BeastHitKillCharge", l2, "startedAt");
    }

    private static void finish(long l2) {
        if (!active) {
            return;
        }
        long l3 = Math.max(0L, l2 - beganAt);
        active = false;
        owner = null;
        pose = -1;
        beganAt = 0L;
        lastHitAt = 0L;
        BeastReaction.resumeClocks(l3);
    }

    public static synchronized void tickAt(Object object, long l2) {
        if (!active) {
            return;
        }
        if (object != owner || BeastReaction.field(object, "z") != -30118 || BeastReaction.hp(object) <= 0L) {
            BeastReaction.finish(l2);
            return;
        }
        if (l2 - beganAt >= 1800L || l2 - beganAt >= 180L && l2 - lastHitAt >= 180L) {
            BeastReaction.finish(l2);
        }
    }

    public static synchronized boolean activeFor(Object object) {
        return active && owner == object;
    }

    private static Object load(int n2) throws Exception {
        if (imageClass == null) {
            imageClass = Class.forName("javax.microedition.lcdui.Image");
            imageLoad = imageClass.getMethod("createImage", String.class);
            width = imageClass.getMethod("getWidth", new Class[0]);
            height = imageClass.getMethod("getHeight", new Class[0]);
        }
        if (IMAGES[n2] == null) {
            BeastReaction.IMAGES[n2] = imageLoad.invoke(null, ROOT + NAMES[n2] + "/frame_000.png");
        }
        return IMAGES[n2];
    }

    private static boolean draw(Object object, Object object2) {
        if (!BeastReaction.activeFor(object) || object2 == null) {
            return false;
        }
        try {
            Object object3 = BeastReaction.load(pose);
            int n2 = (Integer)width.invoke(object3, new Object[0]);
            int n3 = (Integer)height.invoke(object3, new Object[0]);
            int n4 = BeastReaction.field(object, "p") - (face < 0 ? n2 - PIVOT_X[pose] : PIVOT_X[pose]);
            int n5 = BeastReaction.field(object, "q") - PIVOT_Y[pose];
            if (draw == null) {
                Class<Integer> clazz = Integer.TYPE;
                draw = object2.getClass().getMethod("a", imageClass, clazz, clazz, clazz, clazz, clazz, clazz, clazz, clazz);
            }
            draw.invoke(object2, object3, 0, 0, n2, n3, face < 0 ? 2 : 0, n4, n5, 20);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized boolean renderFirst(Object object, Object object2) {
        if (object == null || BeastReaction.field(object, "z") != -30118) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        BeastReaction.observeHp(object, l2);
        BeastReaction.tickAt(object, l2);
        if (!BeastReaction.activeFor(object)) {
            return false;
        }
        try {
            BeastKnockback.tickAt(l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            BeastAirSlam.tickAt(l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return BeastReaction.draw(object, object2);
    }

    public static synchronized int poseForTest() {
        return active ? pose : -1;
    }

    public static synchronized void reset() {
        active = false;
        owner = null;
        pose = -1;
        beganAt = 0L;
        lastHitAt = 0L;
        observedBoss = null;
        observedHp = -1L;
    }

    static {
        pose = -1;
        face = 1;
        observedHp = -1L;
    }
}


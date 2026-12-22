/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

public final class BeastControlPause {
    private static Object actor;
    private static long startedAt;
    private static long expiresAt;
    private static long shiftedAt;
    private static int facing;
    private static final String[] OWNERS;
    private static final String[] IMG;
    private static Object[] image;
    private static int pose;

    private BeastControlPause() {
    }

    private static Object get(Object object, String string) throws Exception {
        Field field = object.getClass().getField(string);
        return field.get(object);
    }

    private static int num(Object object, String string) {
        try {
            return ((Number)BeastControlPause.get(object, string)).intValue();
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static long hp(Object object) {
        try {
            return ((Number)BeastControlPause.get(object, "c")).longValue();
        }
        catch (Throwable throwable) {
            return 0L;
        }
    }

    private static boolean arena() {
        try {
            Class<?> clazz = Class.forName("a.ba");
            if (clazz.getField("pU").getInt(null) != 213) {
                return false;
            }
            Class<?> clazz2 = Class.forName("patch.OfflineZone");
            return ((Number)clazz2.getMethod("current", new Class[0]).invoke(null, new Object[0])).intValue() == 0;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static boolean boss(Object object) {
        return object != null && BeastControlPause.arena() && BeastControlPause.num(object, "z") == -30118 && BeastControlPause.hp(object) > 0L;
    }

    private static Object player() {
        try {
            return Class.forName("patch.DH23Access").getMethod("player", new Class[0]).invoke(null, new Object[0]);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static boolean activeUltimate(Object object) {
        try {
            String[] stringArray = new String[]{"patch.BeastUltimateHitKill", "patch.BeastUltimateSpecialBeamCannon"};
            for (int i = 0; i < stringArray.length; ++i) {
                Class<?> clazz = Class.forName(stringArray[i]);
                if (!Boolean.TRUE.equals(clazz.getMethod("activeFor", Object.class).invoke(null, object))) continue;
                return true;
            }
        }
        catch (Throwable throwable) {
            return true;
        }
        return false;
    }

    private static int category(Object object) {
        if (object == null) {
            return 0;
        }
        try {
            String string = (String.valueOf(BeastControlPause.get(object, "H")) + " " + String.valueOf(BeastControlPause.get(object, "I"))).toLowerCase();
            if (string.indexOf("th\u00e1i d\u01b0\u01a1ng") >= 0 || string.indexOf("th\u00e1i d\u01b0\u01a1ng") >= 0 || string.indexOf("thai duong") >= 0 || string.indexOf("solar flare") >= 0) {
                return 1;
            }
            if (string.indexOf("d\u1ecbch chuy\u1ec3n") >= 0 || string.indexOf("dich chuyen") >= 0 || string.indexOf("instant transmission") >= 0) {
                return 2;
            }
            if (string.indexOf("th\u00f4i mi\u00ean") >= 0 || string.indexOf("thoi mien") >= 0 || string.indexOf("hypnosis") >= 0) {
                return 3;
            }
            if (string.indexOf("tr\u00f3i") >= 0 || string.indexOf("troi") >= 0 || string.indexOf("binding") >= 0) {
                return 4;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return 0;
    }

    private static Object nativeSkill(Object object) {
        try {
            Field field = object.getClass().getField("a");
            if (!"a.aK".equals(field.getType().getName())) {
                return null;
            }
            Object object2 = field.get(object);
            return object2 == null ? null : BeastControlPause.get(object2, "a");
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static boolean selected(Object object, Object object2) {
        try {
            Field field = object.getClass().getField("a");
            return "a.c".equals(field.getType().getName()) && field.get(object) == object2;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static long duration(Object object, int n2) {
        try {
            Class<?> clazz = Class.forName("a.c");
            Class<?> clazz2 = Class.forName("patch.NativeControlDuration");
            long l2 = ((Number)clazz2.getMethod("millis", clazz, Integer.TYPE).invoke(null, object, n2)).longValue();
            return l2 < 100L ? 100L : (l2 > 7000L ? 7000L : l2);
        }
        catch (Throwable throwable) {
            return n2 == 1 ? 2800L : (n2 == 2 ? 1800L : (n2 == 3 ? 3500L : 4000L));
        }
    }

    public static synchronized void bind(Object object) {
        if (!BeastControlPause.boss(object)) {
            return;
        }
        if (actor != object) {
            actor = object;
            shiftedAt = 0L;
            expiresAt = 0L;
            startedAt = 0L;
        }
    }

    public static synchronized void onNativeCast(Object object) {
        long l2;
        if (object == null || !BeastControlPause.arena() || object != BeastControlPause.player()) {
            return;
        }
        int n2 = BeastControlPause.category(BeastControlPause.nativeSkill(object));
        if (n2 == 0) {
            return;
        }
        Object object2 = actor;
        if (!BeastControlPause.boss(object2) || BeastControlPause.activeUltimate(object2)) {
            return;
        }
        int n3 = Math.abs(BeastControlPause.num(object, "p") - BeastControlPause.num(object2, "p"));
        int n4 = Math.abs(BeastControlPause.num(object, "q") - BeastControlPause.num(object2, "q"));
        boolean bl2 = BeastControlPause.selected(BeastControlPause.nativeSkill(object), object2);
        if (n2 == 1 ? n3 > 280 || n4 > 170 : (bl2 ? n3 > 500 || n4 > 240 : n3 > 150 || n4 > 100)) {
            return;
        }
        long l3 = System.currentTimeMillis();
        if (startedAt == 0L || l3 >= expiresAt) {
            startedAt = l3;
            shiftedAt = l3;
            pose = (int)(l3 & 1L);
            int n5 = facing = BeastControlPause.num(object, "p") >= BeastControlPause.num(object2, "p") ? 1 : -1;
        }
        if ((l2 = l3 + BeastControlPause.duration(object, n2)) > expiresAt) {
            expiresAt = l2;
        }
    }

    private static boolean clock(String string) {
        String string2 = string.toLowerCase();
        if (string2.indexOf("elapsed") >= 0 || string2.indexOf("duration") >= 0 || string2.indexOf("cooldown") >= 0 || string2.indexOf("stun") >= 0 || string2.indexOf("hp") >= 0 || string2.indexOf("health") >= 0 || string2.indexOf("damagecount") >= 0 || string2.indexOf("progress") >= 0 || string2.indexOf("accum") >= 0 || string2.indexOf("carry") >= 0 || string2.indexOf("ticks") >= 0) {
            return false;
        }
        return string2.indexOf("at") >= 0 || string2.indexOf("since") >= 0 || string2.indexOf("time") >= 0 || string2.indexOf("until") >= 0 || string2.indexOf("next") >= 0 || string2.indexOf("paused") >= 0 || string2.indexOf("last") >= 0 || string2.indexOf("start") >= 0 || string2.indexOf("began") >= 0 || string2.indexOf("created") >= 0;
    }

    private static void shiftClocks(long l2) {
        if (l2 <= 0L) {
            return;
        }
        for (int i = 0; i < OWNERS.length; ++i) {
            try {
                Field[] fieldArray = Class.forName(OWNERS[i]).getDeclaredFields();
                for (int j = 0; j < fieldArray.length; ++j) {
                    Field field = fieldArray[j];
                    int n2 = field.getModifiers();
                    if (!Modifier.isStatic(n2) || Modifier.isFinal(n2) || field.getType() != Long.TYPE || !BeastControlPause.clock(field.getName())) continue;
                    field.setAccessible(true);
                    long l3 = field.getLong(null);
                    if (l3 <= 0L || l3 >= Long.MAX_VALUE - l2) continue;
                    field.setLong(null, l3 + l2);
                }
                continue;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    public static synchronized boolean blocked(Object object) {
        if (object == null || object != actor || startedAt == 0L) {
            return false;
        }
        if (!BeastControlPause.boss(object)) {
            shiftedAt = 0L;
            expiresAt = 0L;
            startedAt = 0L;
            return false;
        }
        long l2 = System.currentTimeMillis();
        if (l2 > expiresAt) {
            l2 = expiresAt;
        }
        if (l2 > shiftedAt) {
            BeastControlPause.shiftClocks(l2 - shiftedAt);
            shiftedAt = l2;
        }
        if (System.currentTimeMillis() >= expiresAt) {
            shiftedAt = 0L;
            expiresAt = 0L;
            startedAt = 0L;
            return false;
        }
        return true;
    }

    public static synchronized boolean isPaused(Object object) {
        return object != null && object == actor && startedAt > 0L && System.currentTimeMillis() < expiresAt;
    }

    private static boolean draw(Object object, Object object2) {
        try {
            Object object3;
            if (image[pose] == null) {
                object3 = Class.forName("javax.microedition.lcdui.Image");
                BeastControlPause.image[BeastControlPause.pose] = ((Class)object3).getMethod("createImage", String.class).invoke(null, IMG[pose]);
            }
            object3 = image[pose];
            int n2 = ((Number)object3.getClass().getMethod("getWidth", new Class[0]).invoke(object3, new Object[0])).intValue();
            int n3 = ((Number)object3.getClass().getMethod("getHeight", new Class[0]).invoke(object3, new Object[0])).intValue();
            int[] nArray = (int[])BeastControlPause.field("patch.BeastReaction", "PIVOT_X").get(null);
            int[] nArray2 = (int[])BeastControlPause.field("patch.BeastReaction", "PIVOT_Y").get(null);
            int n4 = BeastControlPause.num(object, "p") - (facing < 0 ? n2 - nArray[pose] : nArray[pose]);
            int n5 = BeastControlPause.num(object, "q") - nArray2[pose];
            Class[] classArray = new Class[]{object3.getClass(), Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE};
            object2.getClass().getMethod("a", classArray).invoke(object2, object3, 0, 0, n2, n3, facing < 0 ? 2 : 0, n4, n5, 20);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static Field field(String string, String string2) throws Exception {
        Field field = Class.forName(string).getDeclaredField(string2);
        field.setAccessible(true);
        return field;
    }

    public static synchronized boolean render(Object object, Object object2) {
        if (!BeastControlPause.blocked(object)) {
            return false;
        }
        if (object2 != null) {
            BeastControlPause.draw(object, object2);
        }
        return true;
    }

    public static synchronized boolean renderCurrent(Object object) {
        return BeastControlPause.render(actor, object);
    }

    public static synchronized void clear() {
        actor = null;
        shiftedAt = 0L;
        expiresAt = 0L;
        startedAt = 0L;
    }

    static {
        facing = 1;
        OWNERS = new String[]{"patch.BeastChase", "patch.BeastFlight", "patch.BeastLight", "patch.BeastCrouchLight", "patch.BeastGroundMedium", "patch.BeastGroundHeavy", "patch.BeastHeavyMotion", "patch.BeastSparking", "patch.BeastSpecialCombat", "patch.BeastKiCharge", "patch.BeastHitKillCharge", "patch.BeastGroundRecovery", "patch.BeastReaction", "patch.BeastSkillOneCombat", "patch.BeastSkillTwoCombat", "patch.BeastSkillThreeCombat", "patch.BeastSkillFourCombat", "patch.BeastSkillFiveCombat", "patch.BeastSkillSixCombat", "patch.BeastSkillSevenCombat", "patch.BeastSkillEightCombat", "patch.BeastSkillFourMux", "patch.BeastAirSlam", "patch.BeastKnockback", "patch.BeastLight3Combo"};
        IMG = new String[]{"/x1/beast_intro/reaction/Dano_Chao1/frame_000.png", "/x1/beast_intro/reaction/Dano_Chao2/frame_000.png"};
        image = new Object[2];
    }
}


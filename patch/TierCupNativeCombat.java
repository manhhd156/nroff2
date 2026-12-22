/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import patch.Bind23Runtime;
import patch.TierCupNativeBotSpecial;
import patch.TierCupNativeRecovery;
import patch.TierCupNativeRuntime;
import patch.TierCupNativeSaiyanTransform;
import patch.TierCupNativeVariety;

public final class TierCupNativeCombat {
    private static Object descriptor;
    private static c_0 boundBot;
    private static Class<?> descClass;
    private static Method moveMethod;
    private static Method attackMethod;
    private static Method nativeRangeMethod;
    private static Field poolField;
    private static Field cdField;
    private static long lastDecisionAt;
    private static long specialControlUntil;
    private static long utilityGateUntil;
    private static int lastSlot;
    private static long regenUntil;
    private static long nextRegen;
    private static int regenLevel;
    private static final long DECISION_MS = 400L;
    private static final long CONTROL_GAP_MS = 1200L;

    private TierCupNativeCombat() {
    }

    public static synchronized boolean tick(c_0 c_02, c_0 c_03, long l2) {
        if (Bind23Runtime.blocksCaster(c_02, l2)) {
            return true;
        }
        TierCupNativeRuntime.syncKiHud(c_02);
        if (c_02 == null || c_03 == null) {
            return false;
        }
        try {
            long l3;
            if (c_02 != boundBot || descriptor == null) {
                TierCupNativeCombat.bind(c_02, c_03);
            }
            if (descriptor == null || c_02 != boundBot) {
                return false;
            }
            if (!TierCupNativeCombat.alive(c_02) || !TierCupNativeCombat.alive(c_03) || TierCupNativeCombat.hp(c_02) <= 0L || TierCupNativeCombat.hp(c_03) <= 0L) {
                return false;
            }
            TierCupNativeCombat.tickRegen(c_02, l2);
            TierCupNativeBotSpecial.tick(l2);
            TierCupNativeSaiyanTransform.tick(l2);
            if (TierCupNativeSaiyanTransform.blocksCombat(c_02, l2)) {
                return true;
            }
            if (TierCupNativeRecovery.tick(c_02, l2)) {
                return true;
            }
            if (lastDecisionAt != 0L && l2 - lastDecisionAt < 400L) {
                return true;
            }
            lastDecisionAt = l2;
            int[][] nArray = (int[][])poolField.get(descriptor);
            long[] lArray = (long[])cdField.get(descriptor);
            if (nArray == null || lArray == null || nArray.length == 0) {
                return true;
            }
            long l4 = (long)TierCupNativeCombat.x(c_03) - (long)TierCupNativeCombat.x(c_02);
            long l5 = l4 * l4 + (l3 = (long)TierCupNativeCombat.y(c_03) - (long)TierCupNativeCombat.y(c_02)) * l3;
            int n2 = TierCupNativeCombat.choose(c_02, nArray, lArray, l2, l5);
            if (n2 < 0) {
                TierCupNativeCombat.approach(c_02, c_03, 70);
                return true;
            }
            int[] nArray2 = nArray[n2];
            int n3 = nArray2[0];
            int n4 = nArray2.length > 1 ? Math.max(1, nArray2[1]) : 1;
            SkillMeta skillMeta = TierCupNativeCombat.skillMeta(n3, n4, nArray2.length > 2 ? nArray2[2] : 400);
            int n5 = TierCupNativeCombat.effectiveRange(n3, nArray2);
            if (!TierCupNativeCombat.selfSkill(n3) && n5 > 0 && l5 > (long)n5 * (long)n5) {
                TierCupNativeCombat.approach(c_02, c_03, Math.max(36, n5 - 18));
                return true;
            }
            if (!TierCupNativeCombat.affordable(c_02, skillMeta)) {
                int n6 = TierCupNativeCombat.findAffordableBasic(c_02, nArray, lArray, l2, l5);
                if (n6 >= 0 && n6 != n2) {
                    n2 = n6;
                    nArray2 = nArray[n2];
                    n3 = nArray2[0];
                    n4 = nArray2.length > 1 ? Math.max(1, nArray2[1]) : 1;
                    skillMeta = TierCupNativeCombat.skillMeta(n3, n4, nArray2.length > 2 ? nArray2[2] : 400);
                } else {
                    TierCupNativeCombat.approach(c_02, c_03, 70);
                    return true;
                }
            }
            if (!TierCupNativeCombat.payKi(c_02, skillMeta)) {
                return true;
            }
            lArray[n2] = l2;
            lastSlot = n2;
            if (TierCupNativeCombat.isControl(n3)) {
                specialControlUntil = l2 + 1200L;
            }
            if (TierCupNativeCombat.isUtility(n3)) {
                utilityGateUntil = l2 + 4000L;
            }
            TierCupNativeCombat.setInt(descriptor, "vR", TierCupNativeCombat.clampInt(Math.max(1L, TierCupNativeCombat.attack(c_02))));
            if (n3 == 8) {
                regenLevel = Math.max(1, Math.min(7, n4));
                nextRegen = l2 + 1000L;
                regenUntil = l2 + 10000L;
                TierCupNativeCombat.setBool(c_02, "w", true);
            }
            TierCupNativeBotSpecial.onCast(c_02, c_03, n3, n4, l2);
            if (!TierCupNativeCombat.handledOutsideOrdinaryAttack(n3)) {
                attackMethod.invoke(null, c_02, descriptor, c_03, nArray2);
                TierCupNativeBotSpecial.onOwnerAttack(c_02, c_03, n3, l2);
            }
            return true;
        }
        catch (Throwable throwable) {
            return true;
        }
    }

    private static int choose(c_0 c_02, int[][] nArray, long[] lArray, long l2, long l3) throws Exception {
        int n2 = Math.min(nArray.length, lArray.length);
        if (n2 == 0) {
            return -1;
        }
        int n3 = (lastSlot + 1 + n2) % n2;
        int n4 = -1;
        int n5 = -1;
        int n6 = -1;
        for (int i = 0; i < n2; ++i) {
            boolean bl2;
            int n7 = (n3 + i) % n2;
            int[] nArray2 = nArray[n7];
            if (nArray2 == null || nArray2.length < 2) continue;
            int n8 = nArray2[0];
            int n9 = Math.max(1, nArray2[1]);
            SkillMeta skillMeta = TierCupNativeCombat.skillMeta(n8, n9, nArray2.length > 2 ? nArray2[2] : 400);
            long l4 = Math.max(400L, skillMeta.cooldownMs);
            if (lArray[n7] != 0L && l2 - lArray[n7] < l4 || !TierCupNativeCombat.affordable(c_02, skillMeta) || !TierCupNativeCombat.contextAllows(c_02, n8, l2)) continue;
            int n10 = TierCupNativeCombat.effectiveRange(n8, nArray2);
            boolean bl3 = bl2 = TierCupNativeCombat.selfSkill(n8) || n10 <= 0 || l3 <= (long)n10 * (long)n10;
            if (!bl2 && n4 < 0) {
                n4 = n7;
            }
            if (!bl2) continue;
            if (TierCupNativeCombat.isControl(n8)) {
                if (l2 < specialControlUntil || n6 >= 0) continue;
                n6 = n7;
                continue;
            }
            if (TierCupNativeCombat.isUtility(n8)) {
                if (l2 < utilityGateUntil || n5 >= 0) continue;
                n5 = n7;
                continue;
            }
            return n7;
        }
        if (n6 >= 0) {
            return n6;
        }
        if (n5 >= 0) {
            return n5;
        }
        return n4;
    }

    private static int findAffordableBasic(c_0 c_02, int[][] nArray, long[] lArray, long l2, long l3) throws Exception {
        for (int i = 0; i < nArray.length && i < lArray.length; ++i) {
            int n2;
            int n3;
            int[] nArray2 = nArray[i];
            if (nArray2 == null || nArray2.length < 2 || TierCupNativeCombat.isControl(n3 = nArray2[0]) || TierCupNativeCombat.isUtility(n3) || TierCupNativeCombat.selfSkill(n3)) continue;
            SkillMeta skillMeta = TierCupNativeCombat.skillMeta(n3, Math.max(1, nArray2[1]), nArray2.length > 2 ? nArray2[2] : 400);
            if (lArray[i] != 0L && l2 - lArray[i] < Math.max(400L, skillMeta.cooldownMs) || !TierCupNativeCombat.affordable(c_02, skillMeta) || (n2 = TierCupNativeCombat.effectiveRange(n3, nArray2)) > 0 && l3 > (long)n2 * (long)n2) continue;
            return i;
        }
        return -1;
    }

    private static boolean contextAllows(c_0 c_02, int n2, long l2) {
        if (n2 == 19) {
            return !TierCupNativeCombat.getBool(c_02, "ad", false) && !TierCupNativeBotSpecial.isActive(c_02, 19, l2);
        }
        if (n2 == 12) {
            return !TierCupNativeBotSpecial.eggActive(c_02, l2);
        }
        if (n2 == 13) {
            return !TierCupNativeSaiyanTransform.isActive(c_02);
        }
        if (n2 == 7) {
            return TierCupNativeCombat.hp(c_02) * 100L <= Math.max(1L, TierCupNativeCombat.maxHp(c_02)) * 50L;
        }
        if (n2 == 8) {
            return TierCupNativeCombat.hp(c_02) * 100L <= Math.max(1L, TierCupNativeCombat.maxHp(c_02)) * 70L;
        }
        return true;
    }

    private static boolean selfSkill(int n2) {
        return n2 == 7 || n2 == 8 || n2 == 12 || n2 == 13 || n2 == 19 || n2 == 21;
    }

    private static boolean isControl(int n2) {
        return n2 == 6 || n2 == 22 || n2 == 23;
    }

    private static boolean isUtility(int n2) {
        return n2 == 9 || n2 == 12 || n2 == 13 || n2 == 17 || n2 == 20 || n2 == 19 || n2 == 21;
    }

    private static boolean handledOutsideOrdinaryAttack(int n2) {
        return n2 == 6 || n2 == 7 || n2 == 8 || n2 == 12 || n2 == 13 || n2 == 19 || n2 == 22 || n2 == 23;
    }

    private static int effectiveRange(int n2, int[] nArray) throws Exception {
        if (TierCupNativeCombat.selfSkill(n2)) {
            return 0;
        }
        if (nArray.length > 3 && nArray[3] > 0) {
            return nArray[3];
        }
        Object object = nativeRangeMethod.invoke(null, n2);
        return object instanceof Integer ? Math.max(60, (Integer)object) : 160;
    }

    private static void approach(c_0 c_02, c_0 c_03, int n2) throws Exception {
        int n3 = TierCupNativeCombat.x(c_02);
        int n4 = TierCupNativeCombat.x(c_03);
        int n5 = TierCupNativeCombat.y(c_03);
        int n6 = n3 <= n4 ? -1 : 1;
        int n7 = n4 + n6 * Math.max(28, n2);
        if (Math.abs(n7 - n3) < 18) {
            return;
        }
        moveMethod.invoke(null, c_02, n7, n5);
    }

    private static void bind(c_0 c_02, c_0 c_03) throws Exception {
        int n2;
        descriptor = null;
        boundBot = c_02;
        lastDecisionAt = 0L;
        lastSlot = -1;
        specialControlUntil = 0L;
        utilityGateUntil = 0L;
        descClass = Class.forName("a.a.d$a");
        Constructor<?> constructor = descClass.getDeclaredConstructor(Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Long.TYPE, Integer.TYPE, Integer.TYPE);
        constructor.setAccessible(true);
        int n3 = TierCupNativeCombat.getInt(c_02, "be", 0);
        if (n3 < 0 || n3 > 2) {
            n3 = 0;
        }
        long l2 = Math.max(1L, TierCupNativeCombat.maxHp(c_02));
        long l3 = Math.max(1L, TierCupNativeCombat.attack(c_02));
        int n4 = Math.min(TierCupNativeCombat.x(c_03), TierCupNativeCombat.x(c_02));
        if (n4 <= 0) {
            n4 = 334;
        }
        if ((n2 = TierCupNativeCombat.y(c_02)) <= 0) {
            n2 = 264;
        }
        String string = TierCupNativeCombat.getString(c_02, "B", "Doi thu");
        descriptor = constructor.newInstance(-1, -1, -6202, 0, n2, 0, string, TierCupNativeCombat.head(c_02), TierCupNativeCombat.body(c_02), TierCupNativeCombat.leg(c_02), l2, TierCupNativeCombat.clampInt(l3), n4);
        TierCupNativeCombat.setInt(c_02, "be", n3);
        TierCupNativeCombat.setInt(c_02, "bf", n3);
        int[][] nArray = TierCupNativeVariety.skillsForPlanet(n3);
        TierCupNativeCombat.setObject(descriptor, "F", nArray);
        TierCupNativeCombat.setObject(descriptor, "h", new long[nArray.length]);
        TierCupNativeCombat.setByte(descriptor, "aM", 1);
        TierCupNativeCombat.setInt(descriptor, "vR", TierCupNativeCombat.clampInt(l3));
        Class<?> clazz = Class.forName("a.a.d");
        for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray = method.getParameterTypes();
            if (Modifier.isStatic(method.getModifiers()) && method.getName().equals("a") && classArray.length == 3 && classArray[0] == c_0.class && classArray[1] == Integer.TYPE && classArray[2] == Integer.TYPE && method.getReturnType() == Void.TYPE) {
                moveMethod = method;
            }
            if (Modifier.isStatic(method.getModifiers()) && method.getName().equals("b") && classArray.length == 4 && classArray[0] == c_0.class && classArray[1] == descClass && classArray[2] == c_0.class && classArray[3] == int[].class && method.getReturnType() == Void.TYPE) {
                attackMethod = method;
            }
            if (!Modifier.isStatic(method.getModifiers()) || !method.getName().equals("r") || classArray.length != 1 || classArray[0] != Integer.TYPE || method.getReturnType() != Integer.TYPE) continue;
            nativeRangeMethod = method;
        }
        if (moveMethod == null || attackMethod == null || nativeRangeMethod == null) {
            throw new IllegalStateException("native combat methods missing");
        }
        moveMethod.setAccessible(true);
        attackMethod.setAccessible(true);
        nativeRangeMethod.setAccessible(true);
        poolField = TierCupNativeCombat.field(descriptor, "F", int[][].class);
        cdField = TierCupNativeCombat.field(descriptor, "h", long[].class);
    }

    public static synchronized boolean isSuperLeagueActor(c_0 c_02) {
        try {
            return c_02 != null && TierCupNativeRuntime.owns(c_02);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized void reset() {
        try {
            if (boundBot != null) {
                TierCupNativeSaiyanTransform.cancel(boundBot);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        TierCupNativeRecovery.reset();
        descriptor = null;
        boundBot = null;
        moveMethod = null;
        attackMethod = null;
        nativeRangeMethod = null;
        poolField = null;
        cdField = null;
        lastDecisionAt = 0L;
        lastSlot = -1;
        specialControlUntil = 0L;
        utilityGateUntil = 0L;
        nextRegen = 0L;
        regenUntil = 0L;
        regenLevel = 0;
    }

    private static SkillMeta skillMeta(int n2, int n3, int n4) {
        try {
            Class<?> clazz = Class.forName("a.am");
            for (Field field : clazz.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers()) || !field.getType().isArray() || !field.getType().getComponentType().getName().equals("a.bH")) continue;
                field.setAccessible(true);
                Object object = field.get(null);
                if (object == null) continue;
                int n5 = Array.getLength(object);
                block3: for (int i = 0; i < n5; ++i) {
                    Object object2;
                    Object object3 = Array.get(object, i);
                    if (object3 == null || (object2 = TierCupNativeCombat.getObj(object3, "a")) == null || !object2.getClass().isArray()) continue;
                    for (int j = 0; j < Array.getLength(object2); ++j) {
                        Object object4;
                        int n6;
                        Object object5 = Array.get(object2, j);
                        if (object5 == null || (n6 = TierCupNativeCombat.getByte(object5, "K", -1) & 0xFF) != (n2 & 0xFF)) continue;
                        int n7 = TierCupNativeCombat.getInt(object5, "gE", 0);
                        Object object6 = TierCupNativeCombat.getObj(object5, "b");
                        if (object6 == null || !object6.getClass().isArray() || Array.getLength(object6) == 0 || (object4 = Array.get(object6, Math.max(0, Math.min(Array.getLength(object6) - 1, n3 - 1)))) == null) continue block3;
                        long l2 = Math.max(0, TierCupNativeCombat.getInt(object4, "ok", 0));
                        long l3 = Math.max(400, TierCupNativeCombat.getInt(object4, "oh", n4));
                        long l4 = Math.max(1L, TierCupNativeCombat.maxKi(boundBot));
                        long l5 = n7 == 1 ? l4 * l2 / 100L : l2;
                        return new SkillMeta(n7, Math.max(0L, l5), l3);
                    }
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return new SkillMeta(0, Math.max(1L, TierCupNativeCombat.maxKi(boundBot) / 50L), Math.max(400, n4));
    }

    private static boolean affordable(c_0 c_02, SkillMeta skillMeta) {
        long l2 = TierCupNativeCombat.ki(c_02);
        return skillMeta.mode == 2 ? l2 > 0L : l2 >= skillMeta.cost;
    }

    private static boolean payKi(c_0 c_02, SkillMeta skillMeta) {
        long l2;
        long l3 = TierCupNativeCombat.ki(c_02);
        long l4 = Math.max(1L, TierCupNativeCombat.maxKi(c_02));
        if (skillMeta.mode == 2) {
            if (l3 <= 0L) {
                return false;
            }
            l2 = 0L;
        } else {
            if (l3 < skillMeta.cost) {
                return false;
            }
            l2 = l3 - skillMeta.cost;
        }
        TierCupNativeCombat.setLong(c_02, "b", Math.max(0L, l2));
        return true;
    }

    private static void tickRegen(c_0 c_02, long l2) {
        if (regenUntil <= 0L) {
            return;
        }
        if (l2 >= regenUntil) {
            nextRegen = 0L;
            regenUntil = 0L;
            regenLevel = 0;
            TierCupNativeCombat.setBool(c_02, "w", false);
            return;
        }
        while (nextRegen > 0L && l2 >= nextRegen) {
            long l3 = Math.max(1L, TierCupNativeCombat.maxHp(c_02));
            long l4 = Math.max(1L, TierCupNativeCombat.maxKi(c_02));
            int n2 = regenLevel + 3;
            long l5 = Math.min(l3, TierCupNativeCombat.hp(c_02) + Math.max(1L, l3 * (long)n2 / 100L));
            long l6 = Math.min(l4, TierCupNativeCombat.ki(c_02) + Math.max(1L, l4 * (long)n2 / 100L));
            TierCupNativeCombat.setLong(c_02, "c", l5);
            TierCupNativeCombat.setLong(c_02, "b", l6);
            nextRegen += 1000L;
        }
    }

    private static boolean alive(c_0 c_02) {
        return c_02 != null && TierCupNativeCombat.getInt(c_02, "w", 0) != 5;
    }

    private static long hp(c_0 c_02) {
        return TierCupNativeCombat.getLong(c_02, "c", 0L);
    }

    private static long maxHp(c_0 c_02) {
        return TierCupNativeCombat.getLong(c_02, "d", 1L);
    }

    private static long ki(c_0 c_02) {
        return TierCupNativeCombat.getLong(c_02, "b", 0L);
    }

    private static long maxKi(c_0 c_02) {
        return TierCupNativeCombat.getLong(c_02, "e", 1L);
    }

    private static long attack(c_0 c_02) {
        return TierCupNativeCombat.getLong(c_02, "f", 1L);
    }

    private static int x(c_0 c_02) {
        return TierCupNativeCombat.getInt(c_02, "p", 0);
    }

    private static int y(c_0 c_02) {
        return TierCupNativeCombat.getInt(c_02, "q", 0);
    }

    private static int head(c_0 c_02) {
        return TierCupNativeCombat.getInt(c_02, "D", 0);
    }

    private static int body(c_0 c_02) {
        return TierCupNativeCombat.getInt(c_02, "E", 0);
    }

    private static int leg(c_0 c_02) {
        return TierCupNativeCombat.getInt(c_02, "F", 0);
    }

    private static int clampInt(long l2) {
        return l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (l2 < Integer.MIN_VALUE ? Integer.MIN_VALUE : (int)l2);
    }

    private static Field typedField(Object object, String string, Class<?> clazz) throws Exception {
        for (Class<?> clazz2 = object.getClass(); clazz2 != null; clazz2 = clazz2.getSuperclass()) {
            Field[] fieldArray = clazz2.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!string.equals(field.getName()) || field.getType() != clazz) continue;
                field.setAccessible(true);
                return field;
            }
        }
        throw new NoSuchFieldException(string + ":" + clazz.getName());
    }

    private static Field arrayField(Object object, String string) throws Exception {
        for (Class<?> clazz = object.getClass(); clazz != null; clazz = clazz.getSuperclass()) {
            Field[] fieldArray = clazz.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!string.equals(field.getName()) || !field.getType().isArray()) continue;
                field.setAccessible(true);
                return field;
            }
        }
        throw new NoSuchFieldException(string + ":array");
    }

    private static Field assignableField(Object object, String string, Class<?> clazz) throws Exception {
        for (Class<?> clazz2 = object.getClass(); clazz2 != null; clazz2 = clazz2.getSuperclass()) {
            Field[] fieldArray = clazz2.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!string.equals(field.getName()) || !field.getType().isAssignableFrom(clazz)) continue;
                field.setAccessible(true);
                return field;
            }
        }
        throw new NoSuchFieldException(string + ":" + clazz.getName());
    }

    private static Object getObj(Object object, String string) {
        try {
            return TierCupNativeCombat.arrayField(object, string).get(object);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static int getInt(Object object, String string, int n2) {
        try {
            return TierCupNativeCombat.typedField(object, string, Integer.TYPE).getInt(object);
        }
        catch (Throwable throwable) {
            try {
                return TierCupNativeCombat.typedField(object, string, Byte.TYPE).getByte(object);
            }
            catch (Throwable throwable2) {
                try {
                    return TierCupNativeCombat.typedField(object, string, Short.TYPE).getShort(object);
                }
                catch (Throwable throwable3) {
                    return n2;
                }
            }
        }
    }

    private static int getByte(Object object, String string, int n2) {
        try {
            return TierCupNativeCombat.typedField(object, string, Byte.TYPE).getByte(object);
        }
        catch (Throwable throwable) {
            return n2;
        }
    }

    private static long getLong(Object object, String string, long l2) {
        try {
            return TierCupNativeCombat.typedField(object, string, Long.TYPE).getLong(object);
        }
        catch (Throwable throwable) {
            try {
                return TierCupNativeCombat.typedField(object, string, Integer.TYPE).getInt(object);
            }
            catch (Throwable throwable2) {
                return l2;
            }
        }
    }

    private static boolean getBool(Object object, String string, boolean bl2) {
        try {
            return TierCupNativeCombat.typedField(object, string, Boolean.TYPE).getBoolean(object);
        }
        catch (Throwable throwable) {
            return bl2;
        }
    }

    private static String getString(Object object, String string, String string2) {
        try {
            Object object2 = TierCupNativeCombat.typedField(object, string, String.class).get(object);
            return object2 instanceof String ? (String)object2 : string2;
        }
        catch (Throwable throwable) {
            return string2;
        }
    }

    private static void setLong(Object object, String string, long l2) {
        try {
            TierCupNativeCombat.typedField(object, string, Long.TYPE).setLong(object, l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setInt(Object object, String string, int n2) {
        try {
            TierCupNativeCombat.typedField(object, string, Integer.TYPE).setInt(object, n2);
            return;
        }
        catch (Throwable throwable) {
            try {
                TierCupNativeCombat.typedField(object, string, Byte.TYPE).setByte(object, (byte)n2);
                return;
            }
            catch (Throwable throwable2) {
                try {
                    TierCupNativeCombat.typedField(object, string, Short.TYPE).setShort(object, (short)n2);
                }
                catch (Throwable throwable3) {
                    // empty catch block
                }
                return;
            }
        }
    }

    private static void setBool(Object object, String string, boolean bl2) {
        try {
            TierCupNativeCombat.typedField(object, string, Boolean.TYPE).setBoolean(object, bl2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setByte(Object object, String string, int n2) throws Exception {
        TierCupNativeCombat.typedField(object, string, Byte.TYPE).setByte(object, (byte)n2);
    }

    private static void setObject(Object object, String string, Object object2) throws Exception {
        if (object2 == null) {
            throw new NullPointerException();
        }
        TierCupNativeCombat.assignableField(object, string, object2.getClass()).set(object, object2);
    }

    private static Field field(Object object, String string, Class<?> clazz) throws Exception {
        return TierCupNativeCombat.typedField(object, string, clazz);
    }

    static {
        lastSlot = -1;
    }

    private static final class SkillMeta {
        int mode;
        long cost;
        long cooldownMs;

        SkillMeta(int n2, long l2, long l3) {
            this.mode = n2;
            this.cost = l2;
            this.cooldownMs = l3;
        }
    }
}


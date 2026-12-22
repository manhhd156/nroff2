/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.D;
import a.am;
import a.c_0;
import a.l_0;
import a.m;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import patch.Bind23Runtime;
import patch.ServerGameClock;
import patch.TierCupNativeSaiyanTransform;

public final class TierCupNativeBotSpecial {
    private static final IdentityHashMap<Object, Long> SHIELD = new IdentityHashMap();
    private static final IdentityHashMap<Object, Effect> CONTROL = new IdentityHashMap();
    private static final IdentityHashMap<Object, Egg> EGGS = new IdentityHashMap();
    private static final int[] EGG_SPRITE = new int[]{8, 11, 32, 25, 43, 49, 50};
    private static final int[] EGG_HP = new int[]{30, 40, 50, 60, 70, 80, 90};

    private TierCupNativeBotSpecial() {
    }

    public static synchronized void tick(long l2) {
        Object object;
        Map.Entry<Object, Long> entry;
        Iterator<Map.Entry<Object, Long>> iterator = SHIELD.entrySet().iterator();
        while (iterator.hasNext()) {
            entry = iterator.next();
            if (l2 < (Long)entry.getValue()) continue;
            object = entry.getKey();
            try {
                if (object instanceof c_0) {
                    ((c_0)object).ac();
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            TierCupNativeBotSpecial.setBool(object, "ad", false);
            iterator.remove();
        }
        entry = CONTROL.entrySet().iterator();
        while (entry.hasNext()) {
            object = (Map.Entry)entry.next();
            if (l2 < ((Effect)object.getValue()).until) continue;
            TierCupNativeBotSpecial.expireControl(object.getKey(), ((Effect)object.getValue()).kind);
            entry.remove();
        }
        object = EGGS.entrySet().iterator();
        while (object.hasNext()) {
            Map.Entry entry2 = (Map.Entry)object.next();
            Egg egg = (Egg)entry2.getValue();
            if (l2 >= egg.until) {
                TierCupNativeBotSpecial.cleanupEgg(egg);
                object.remove();
                continue;
            }
            if (egg.hitAt <= 0L || l2 < egg.hitAt) continue;
            Object object2 = egg.hitTarget;
            egg.hitAt = 0L;
            egg.hitTarget = null;
            if (!(object2 instanceof c_0)) continue;
            try {
                c_0 c_02 = (c_0)object2;
                long l3 = TierCupNativeBotSpecial.getLong(c_02, "c", 0L);
                long l4 = Math.max(1L, TierCupNativeBotSpecial.getLong(c_02, "d", 1L));
                if (l3 <= (long)egg.damage || l3 <= l4 * 5L / 100L) continue;
                c_02.a((long)egg.damage, 0L, false, true);
            }
            catch (Throwable throwable) {}
        }
    }

    public static synchronized void onCast(Object object, Object object2, int n2, int n3, long l2) {
        if (object == null) {
            Bind23Runtime.trackSpecial(object, object2, n2, n3, l2);
            return;
        }
        TierCupNativeBotSpecial.tick(l2);
        n3 = Math.max(1, Math.min(9, n3));
        try {
            switch (n2) {
                case 6: {
                    if (object2 == null) break;
                    TierCupNativeBotSpecial.setBool(object2, "ai", true);
                    TierCupNativeBotSpecial.setBool(object2, "v", true);
                    TierCupNativeBotSpecial.setInt(object2, "ad", n3 + 2);
                    TierCupNativeBotSpecial.setInt(object2, "ac", n3 + 2);
                    TierCupNativeBotSpecial.setLong(object2, "o", l2);
                    TierCupNativeBotSpecial.setBool(object2, "I", true);
                    CONTROL.put(object2, new Effect(6, l2 + (long)(n3 + 2) * 1000L));
                    break;
                }
                case 22: {
                    if (object2 == null) break;
                    TierCupNativeBotSpecial.setBool(object2, "ak", true);
                    TierCupNativeBotSpecial.effect(41, TierCupNativeBotSpecial.x(object2), TierCupNativeBotSpecial.y(object2), 3, 1, -1);
                    CONTROL.put(object2, new Effect(22, l2 + (long)(n3 + 4) * 1000L));
                    break;
                }
                case 23: {
                    if (object2 == null) break;
                    TierCupNativeBotSpecial.setInt(object2, "bi", 32);
                    try {
                        if (object instanceof c_0 && object2 instanceof c_0) {
                            TierCupNativeBotSpecial.invokeB((c_0)object, (c_0)object2);
                        }
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                    CONTROL.put(object2, new Effect(23, l2 + (long)n3 * 5000L));
                    break;
                }
                case 7: {
                    TierCupNativeBotSpecial.healPercent(object, (n3 + 9) * 5);
                    break;
                }
                case 8: {
                    break;
                }
                case 12: {
                    TierCupNativeBotSpecial.spawnEgg(object, n3, l2);
                    break;
                }
                case 13: {
                    TierCupNativeSaiyanTransform.begin(object, n3, l2);
                    break;
                }
                case 19: {
                    try {
                        if (object instanceof c_0) {
                            ((c_0)object).ac();
                        }
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                    TierCupNativeBotSpecial.setBool(object, "ad", true);
                    SHIELD.put(object, l2 + (long)(n3 + 2) * 5000L);
                    break;
                }
                case 21: {
                    TierCupNativeBotSpecial.setBool(object, "ah", true);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        Bind23Runtime.trackSpecial(object, object2, n2, n3, l2);
    }

    public static synchronized long adjustIncoming(Object object, long l2) {
        Long l3 = SHIELD.get(object);
        if (l3 != null && ServerGameClock.nowMillis() < l3) {
            return 1L;
        }
        return l2;
    }

    public static synchronized boolean isActive(Object object, int n2, long l2) {
        if (n2 == 19) {
            Long l3 = SHIELD.get(object);
            return l3 != null && l2 < l3;
        }
        if (n2 == 12) {
            Egg egg = EGGS.get(object);
            return egg != null && l2 < egg.until;
        }
        Effect effect = CONTROL.get(object);
        return effect != null && effect.kind == n2 && l2 < effect.until;
    }

    public static synchronized boolean controlBusy(Object object, long l2) {
        Effect effect = CONTROL.get(object);
        return effect != null && l2 < effect.until;
    }

    public static synchronized boolean eggActive(Object object, long l2) {
        Egg egg = EGGS.get(object);
        return egg != null && l2 < egg.until;
    }

    public static synchronized void clear(Object object) {
        Bind23Runtime.clearActor(object);
        SHIELD.remove(object);
        CONTROL.remove(object);
        Egg egg = EGGS.remove(object);
        if (egg != null) {
            TierCupNativeBotSpecial.cleanupEgg(egg);
        }
    }

    private static void expireControl(Object object, int n2) {
        Bind23Runtime.onControlExpire(object, n2);
        try {
            if (n2 == 6) {
                TierCupNativeBotSpecial.setBool(object, "ai", false);
                TierCupNativeBotSpecial.setBool(object, "v", false);
                TierCupNativeBotSpecial.setBool(object, "I", false);
                TierCupNativeBotSpecial.setInt(object, "ac", 0);
                TierCupNativeBotSpecial.setInt(object, "ad", 0);
            } else if (n2 == 22) {
                TierCupNativeBotSpecial.setBool(object, "ak", false);
            } else if (n2 == 23) {
                if (object instanceof c_0) {
                    ((c_0)object).ab();
                } else {
                    TierCupNativeBotSpecial.setInt(object, "bi", 0);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void spawnEgg(Object object, int n2, long l2) throws Exception {
        if (!(object instanceof c_0) || EGGS.containsKey(object)) {
            return;
        }
        n2 = Math.max(1, Math.min(7, n2));
        c_0 c_02 = (c_0)object;
        long l3 = Math.max(1L, TierCupNativeBotSpecial.getLong(c_02, "d", 1L));
        int n3 = EGG_HP[n2 - 1];
        long l4 = Math.max(1L, l3 * (long)n3 / 100L);
        long l5 = Math.max(1L, TierCupNativeBotSpecial.getLong(c_02, "f", 1L));
        int n4 = (int)Math.min(Integer.MAX_VALUE, Math.max(1L, l5 * (long)n3 / 100L));
        int n5 = TierCupNativeBotSpecial.getInt(c_02, "y", 0);
        int n6 = TierCupNativeBotSpecial.x(c_02);
        int n7 = TierCupNativeBotSpecial.y(c_02);
        m m2 = new m(n5, false, false, false, false, false, EGG_SPRITE[n2 - 1], 1, l4, 0, l4, (short)n6, (short)n7, 4, 0);
        m2.aJ = true;
        c_02.var_a_m_b = m2;
        TierCupNativeBotSpecial.setInt(c_02, "Y", 30);
        if (am.var_a_O_X != null) {
            am.var_a_O_X.b(m2);
        }
        try {
            l_0.b(new D(18, m2.cp, m2.cq, 2, 10, -1));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        EGGS.put(object, new Egg(object, m2, l2 + (long)(n2 + 5) * 20000L, n4));
    }

    public static synchronized void onOwnerAttack(Object object, Object object2, int n2, long l2) {
        if (!(object2 instanceof c_0) || !TierCupNativeBotSpecial.eggAttackTemplate(n2)) {
            return;
        }
        Egg egg = EGGS.get(object);
        if (egg == null || l2 >= egg.until || egg.mob == null || egg.damage <= 0) {
            return;
        }
        try {
            c_0 c_02 = (c_0)object2;
            long l3 = TierCupNativeBotSpecial.getLong(c_02, "c", 0L);
            long l4 = Math.max(1L, TierCupNativeBotSpecial.getLong(c_02, "d", 1L));
            if (l3 <= (long)egg.damage || l3 <= l4 * 5L / 100L) {
                return;
            }
            egg.mob.D = 0L;
            egg.mob.a(c_02);
            egg.hitTarget = c_02;
            egg.hitAt = l2 + 300L;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean eggAttackTemplate(int n2) {
        return n2 == 0 || n2 == 1 || n2 == 2 || n2 == 3 || n2 == 4 || n2 == 5 || n2 == 9 || n2 == 17;
    }

    private static void cleanupEgg(Egg egg) {
        if (egg == null) {
            return;
        }
        m m2 = egg.mob;
        if (egg.owner != null) {
            try {
                Object object = TierCupNativeBotSpecial.getObjectTyped(egg.owner, "b", m.class);
                if (object == m2) {
                    TierCupNativeBotSpecial.setObjectTyped(egg.owner, "b", m.class, null);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        if (m2 == null) {
            return;
        }
        try {
            m2.h();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (am.var_a_O_X != null) {
                am.var_a_O_X.removeElement(m2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void healPercent(Object object, int n2) {
        long l2 = Math.max(1L, TierCupNativeBotSpecial.getLong(object, "d", 1L));
        long l3 = Math.max(0L, TierCupNativeBotSpecial.getLong(object, "c", 0L));
        TierCupNativeBotSpecial.setLong(object, "c", Math.min(l2, l3 + l2 * (long)Math.max(0, n2) / 100L));
    }

    private static void invokeB(c_0 c_02, c_0 c_03) throws Exception {
        for (Method method : c_0.class.getDeclaredMethods()) {
            Class<?>[] classArray = method.getParameterTypes();
            if (!method.getName().equals("b") || classArray.length != 1 || classArray[0] != c_0.class || method.getReturnType() != Void.TYPE) continue;
            method.setAccessible(true);
            method.invoke(c_02, c_03);
            return;
        }
    }

    private static void effect(int n2, int n3, int n4, int n5, int n6, int n7) {
        try {
            l_0.b(new D(n2, n3, n4, n5, n6, n7));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Field f(Object object, String string, Class<?> clazz) throws Exception {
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

    private static long getLong(Object object, String string, long l2) {
        try {
            return TierCupNativeBotSpecial.f(object, string, Long.TYPE).getLong(object);
        }
        catch (Throwable throwable) {
            return l2;
        }
    }

    private static int getInt(Object object, String string, int n2) {
        try {
            return TierCupNativeBotSpecial.f(object, string, Integer.TYPE).getInt(object);
        }
        catch (Throwable throwable) {
            try {
                return TierCupNativeBotSpecial.f(object, string, Byte.TYPE).getByte(object);
            }
            catch (Throwable throwable2) {
                return n2;
            }
        }
    }

    private static int x(Object object) {
        return TierCupNativeBotSpecial.getInt(object, "p", 0);
    }

    private static int y(Object object) {
        return TierCupNativeBotSpecial.getInt(object, "q", 0);
    }

    private static void setLong(Object object, String string, long l2) {
        try {
            TierCupNativeBotSpecial.f(object, string, Long.TYPE).setLong(object, l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setInt(Object object, String string, int n2) {
        try {
            TierCupNativeBotSpecial.f(object, string, Integer.TYPE).setInt(object, n2);
            return;
        }
        catch (Throwable throwable) {
            try {
                TierCupNativeBotSpecial.f(object, string, Byte.TYPE).setByte(object, (byte)n2);
                return;
            }
            catch (Throwable throwable2) {
                try {
                    TierCupNativeBotSpecial.f(object, string, Short.TYPE).setShort(object, (short)n2);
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
            TierCupNativeBotSpecial.f(object, string, Boolean.TYPE).setBoolean(object, bl2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Object getObjectTyped(Object object, String string, Class<?> clazz) throws Exception {
        return TierCupNativeBotSpecial.f(object, string, clazz).get(object);
    }

    private static void setObjectTyped(Object object, String string, Class<?> clazz, Object object2) throws Exception {
        TierCupNativeBotSpecial.f(object, string, clazz).set(object, object2);
    }

    private static final class Effect {
        int kind;
        long until;

        Effect(int n2, long l2) {
            this.kind = n2;
            this.until = l2;
        }
    }

    private static final class Egg {
        Object owner;
        m mob;
        long until;
        int damage;
        long hitAt;
        Object hitTarget;

        Egg(Object object, m m2, long l2, int n2) {
            this.owner = object;
            this.mob = m2;
            this.until = l2;
            this.damage = n2;
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Map;
import java.util.Vector;
import java.util.WeakHashMap;
import patch.ServerGameClock;

public final class AtomicSetBonus {
    private static final int SET_VEGETA = 259;
    private static final int SET_VEGETA_EFFECT = 260;
    private static final int ATOMIC_TEMPLATE = 5;
    private static final Map<Object, Integer> BASE_COOLDOWNS = Collections.synchronizedMap(new WeakHashMap());

    private AtomicSetBonus() {
    }

    private static boolean hasOption(Object object, int n2) {
        if (object == null) {
            return false;
        }
        try {
            Object object2;
            AccessibleObject accessibleObject;
            try {
                accessibleObject = object.getClass().getMethod("av", new Class[0]);
                object2 = ((Method)accessibleObject).invoke(object, new Object[0]);
                if (object2 instanceof Boolean && ((Boolean)object2).booleanValue()) {
                    return false;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            accessibleObject = object.getClass().getField("cE");
            object2 = object.getClass().getField("xk");
            Object object3 = ((Field)accessibleObject).get(object);
            if (object3 == null || !object3.getClass().isArray()) {
                return false;
            }
            int n3 = Array.getLength(object3);
            int n4 = ((Field)object2).getInt(object);
            if (n4 < 0) {
                n4 = 0;
            }
            if (n4 > n3) {
                n4 = n3;
            }
            for (int i = 0; i < n4; ++i) {
                if (Array.getInt(object3, i) != n2) continue;
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    public static int pieces(Object object) {
        if (object == null) {
            return 0;
        }
        try {
            Object object2 = object.getClass().getField("d").get(object);
            if (object2 == null || !object2.getClass().isArray()) {
                return 0;
            }
            int n2 = Math.min(5, Array.getLength(object2));
            int n3 = 0;
            for (int i = 0; i < n2; ++i) {
                Object object3 = Array.get(object2, i);
                if (!AtomicSetBonus.hasOption(object3, 259) && !AtomicSetBonus.hasOption(object3, 260)) continue;
                ++n3;
            }
            return n3;
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    public static int applyCritChance(Object object, int n2) {
        if (AtomicSetBonus.pieces(object) >= 2) {
            n2 += 50;
        }
        if (n2 < 0) {
            return 0;
        }
        return n2 > 100 ? 100 : n2;
    }

    public static long applyCritDamage(Object object, long l2) {
        return l2;
    }

    private static boolean isAtomicSkill(Object object) {
        if (object == null) {
            return false;
        }
        try {
            Object object2 = object.getClass().getField("a").get(object);
            if (object2 == null) {
                return false;
            }
            return object2.getClass().getField("K").getByte(object2) == 5;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static long mulDivSat(long l2, long l3, long l4) {
        if (l2 <= 0L || l3 <= 0L || l4 <= 0L) {
            return l2;
        }
        long l5 = l2 / l4;
        long l6 = l2 % l4;
        if (l5 > Long.MAX_VALUE / l3) {
            return Long.MAX_VALUE;
        }
        long l7 = l5 * l3;
        long l8 = l6 > Long.MAX_VALUE / l3 ? Long.MAX_VALUE : l6 * l3 / l4;
        if (Long.MAX_VALUE - l7 < l8) {
            return Long.MAX_VALUE;
        }
        return l7 + l8;
    }

    public static long applyAtomicDamage(Object object, long l2, Object object2) {
        if (l2 <= 0L || !AtomicSetBonus.isAtomicSkill(object2)) {
            return l2;
        }
        int n2 = AtomicSetBonus.pieces(object);
        if (n2 >= 5) {
            return AtomicSetBonus.mulDivSat(l2, 4L, 1L);
        }
        if (n2 >= 4) {
            return AtomicSetBonus.mulDivSat(l2, 3L, 2L);
        }
        return l2;
    }

    private static int doubleCooldown(int n2) {
        if (n2 <= 0) {
            return n2;
        }
        if (n2 > 0x3FFFFFFF) {
            return Integer.MAX_VALUE;
        }
        return n2 * 4;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static boolean syncOneCooldown(Object object, Object object2) {
        if (!AtomicSetBonus.isAtomicSkill(object2)) {
            return false;
        }
        boolean bl2 = AtomicSetBonus.pieces(object) >= 5;
        try {
            Field field = object2.getClass().getField("oh");
            Map<Object, Integer> map = BASE_COOLDOWNS;
            synchronized (map) {
                int n2 = field.getInt(object2);
                Integer n3 = BASE_COOLDOWNS.get(object2);
                if (bl2) {
                    int n4;
                    int n5;
                    if (n3 == null) {
                        n5 = n2;
                        BASE_COOLDOWNS.put(object2, n5);
                    } else {
                        n5 = n3;
                        n4 = AtomicSetBonus.doubleCooldown(n5);
                        if (n2 != n5 && n2 != n4) {
                            n5 = n2;
                            BASE_COOLDOWNS.put(object2, n5);
                        }
                    }
                    n4 = AtomicSetBonus.doubleCooldown(n5);
                    if (n2 != n4) {
                        field.setInt(object2, n4);
                    }
                    return true;
                }
                if (n3 != null) {
                    int n6 = n3;
                    int n7 = AtomicSetBonus.doubleCooldown(n6);
                    if (n2 == n7) {
                        field.setInt(object2, n6);
                    }
                    BASE_COOLDOWNS.remove(object2);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    public static void syncAtomicCooldowns(Object object) {
        if (object == null) {
            return;
        }
        try {
            Class<?> clazz = Class.forName("a.c");
            Method method = clazz.getMethod("a", new Class[0]);
            Object object2 = method.invoke(null, new Object[0]);
            if (object2 == null) {
                return;
            }
            Field[] fieldArray = object2.getClass().getFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Object object3;
                Field field = fieldArray[i];
                if (!"a.O".equals(field.getType().getName()) || !((object3 = field.get(object2)) instanceof Vector)) continue;
                Vector vector = (Vector)object3;
                for (int j = 0; j < vector.size(); ++j) {
                    Object e2 = vector.elementAt(j);
                    if (!AtomicSetBonus.isAtomicSkill(e2)) continue;
                    AtomicSetBonus.syncOneCooldown(object, e2);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean extendAtomicCooldown(Object object, Object object2, int n2) {
        if (object == null || object2 == null || !AtomicSetBonus.isAtomicSkill(object2)) {
            return false;
        }
        if (AtomicSetBonus.pieces(object) < 5) {
            AtomicSetBonus.syncOneCooldown(object, object2);
            return false;
        }
        if (!AtomicSetBonus.syncOneCooldown(object, object2)) {
            return false;
        }
        try {
            Field field = object2.getClass().getField("az");
            field.setLong(object2, ServerGameClock.nowMillis());
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }
}


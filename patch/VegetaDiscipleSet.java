/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class VegetaDiscipleSet {
    private static final int SET_VEGETA = 259;
    private static final int SET_VEGETA_EFFECT = 260;

    private VegetaDiscipleSet() {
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
            Object object2 = object.getClass().getField("b").get(object);
            if (object2 == null || !object2.getClass().isArray()) {
                return 0;
            }
            int n2 = Math.min(5, Array.getLength(object2));
            int n3 = 0;
            for (int i = 0; i < n2; ++i) {
                Object object3 = Array.get(object2, i);
                if (!VegetaDiscipleSet.hasOption(object3, 259) && !VegetaDiscipleSet.hasOption(object3, 260)) continue;
                ++n3;
            }
            return n3;
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    public static int applyCritChance(Object object, int n2) {
        if (VegetaDiscipleSet.pieces(object) >= 2) {
            n2 += 50;
        }
        if (n2 < 0) {
            return 0;
        }
        return n2 > 100 ? 100 : n2;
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
        long l5;
        if (l2 <= 0L || l3 <= 0L || l4 <= 0L) {
            return l2;
        }
        long l6 = l2 / l4;
        long l7 = l2 % l4;
        if (l6 > Long.MAX_VALUE / l3) {
            return Long.MAX_VALUE;
        }
        long l8 = l6 * l3;
        long l9 = l5 = l7 > Long.MAX_VALUE / l3 ? Long.MAX_VALUE : l7 * l3 / l4;
        if (Long.MAX_VALUE - l8 < l5) {
            return Long.MAX_VALUE;
        }
        return l8 + l5;
    }

    public static long applyAtomicDamage(Object object, long l2, Object object2) {
        if (l2 <= 0L || !VegetaDiscipleSet.isAtomicSkill(object2)) {
            return l2;
        }
        int n2 = VegetaDiscipleSet.pieces(object);
        if (n2 >= 5) {
            return VegetaDiscipleSet.mulDivSat(l2, 4L, 1L);
        }
        if (n2 >= 4) {
            return VegetaDiscipleSet.mulDivSat(l2, 3L, 2L);
        }
        return l2;
    }

    public static void applyAtomicCooldown(Object object, Object object2, long l2) {
        if (VegetaDiscipleSet.pieces(object) < 4 || !VegetaDiscipleSet.isAtomicSkill(object2)) {
            return;
        }
        try {
            Field field = object2.getClass().getField("oh");
            Field field2 = object2.getClass().getField("az");
            int n2 = field.getInt(object2);
            if (n2 <= 0) {
                return;
            }
            long l3 = l2 > Long.MAX_VALUE - (long)n2 ? Long.MAX_VALUE : l2 + (long)n2;
            field2.setLong(object2, l3);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


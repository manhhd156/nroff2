/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.AtomicSetBonus;

public final class RoseScytheBonus {
    private static final int ROSE = 1731;
    private static final int SCYTHE = 1702;

    private RoseScytheBonus() {
    }

    private static Field fld(Class clazz, String string) throws Exception {
        Field field = clazz.getField(string);
        field.setAccessible(true);
        return field;
    }

    private static boolean hasEquipped(Object object, int n2) {
        try {
            if (object == null) {
                return false;
            }
            Object[] objectArray = (Object[])RoseScytheBonus.fld(object.getClass(), "d").get(object);
            if (objectArray == null) {
                return false;
            }
            for (int i = 0; i < objectArray.length; ++i) {
                Method method;
                Object object2 = objectArray[i];
                if (object2 == null) continue;
                try {
                    method = object2.getClass().getMethod("av", new Class[0]);
                    Object object3 = method.invoke(object2, new Object[0]);
                    if (object3 instanceof Boolean && ((Boolean)object3).booleanValue()) {
                        continue;
                    }
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                try {
                    method = object2.getClass().getMethod("fU", new Class[0]);
                    method.invoke(object2, new Object[0]);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                int n3 = RoseScytheBonus.fld(object2.getClass(), "cG").getInt(object2);
                if (n3 != n2) continue;
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    public static long applyCritDamage(Object object, long l2) {
        long l3 = AtomicSetBonus.applyCritDamage(object, l2);
        if (l3 <= 0L) {
            return l3;
        }
        if (!RoseScytheBonus.hasEquipped(object, 1731) || !RoseScytheBonus.hasEquipped(object, 1702)) {
            return l3;
        }
        if (l3 > 0x138138138138138L) {
            return Long.MAX_VALUE;
        }
        long l4 = l3 * 5L / 100L;
        if (Long.MAX_VALUE - l3 < l4) {
            return Long.MAX_VALUE;
        }
        return l3 + l4;
    }
}


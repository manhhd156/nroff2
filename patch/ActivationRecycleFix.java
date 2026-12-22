/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class ActivationRecycleFix {
    private ActivationRecycleFix() {
    }

    public static boolean hasActivationOption(Object object) {
        if (object == null) {
            return false;
        }
        try {
            Object object2;
            AccessibleObject accessibleObject;
            Class<?> clazz = object.getClass();
            try {
                accessibleObject = clazz.getMethod("av", new Class[0]);
                object2 = ((Method)accessibleObject).invoke(object, new Object[0]);
                if (object2 instanceof Boolean && ((Boolean)object2).booleanValue()) {
                    return false;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                accessibleObject = clazz.getMethod("fU", new Class[0]);
                ((Method)accessibleObject).invoke(object, new Object[0]);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            accessibleObject = clazz.getField("cE");
            object2 = clazz.getField("xk");
            int[] nArray = (int[])((Field)accessibleObject).get(object);
            int n2 = ((Field)object2).getInt(object);
            if (nArray != null) {
                int n3;
                int n4 = n2;
                if (n4 < 0) {
                    n4 = 0;
                }
                if (n4 > nArray.length) {
                    n4 = nArray.length;
                }
                for (n3 = 0; n3 < n4; ++n3) {
                    if (!ActivationRecycleFix.isActivationOption(nArray[n3])) continue;
                    return true;
                }
                for (n3 = n4; n3 < nArray.length; ++n3) {
                    if (!ActivationRecycleFix.isActivationOption(nArray[n3])) continue;
                    return true;
                }
            }
            try {
                Field field = clazz.getField("xi");
                if (ActivationRecycleFix.isActivationOption(field.getInt(object))) {
                    return true;
                }
            }
            catch (Throwable throwable) {}
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    private static boolean isActivationOption(int n2) {
        if (n2 >= 127 && n2 <= 144) {
            return true;
        }
        if (n2 == 233 || n2 == 234) {
            return true;
        }
        if (n2 >= 237 && n2 <= 240) {
            return true;
        }
        if (n2 >= 241 && n2 <= 244) {
            return true;
        }
        if (n2 >= 245 && n2 <= 248) {
            return true;
        }
        if (n2 >= 255 && n2 <= 258) {
            return true;
        }
        if (n2 >= 259 && n2 <= 262) {
            return true;
        }
        return n2 >= 263 && n2 <= 265;
    }
}


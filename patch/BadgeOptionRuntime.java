/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import patch.BadgeStatBonus;
import patch.KKRBridge;

public final class BadgeOptionRuntime {
    private static Field auraField;
    private static Class playerClass;
    private static boolean bound;

    private BadgeOptionRuntime() {
    }

    private static void bind(Object object) {
        block6: {
            if (bound) {
                return;
            }
            bound = true;
            if (object == null) {
                return;
            }
            try {
                Field field;
                int n2;
                playerClass = object.getClass();
                Field[] fieldArray = playerClass.getFields();
                for (n2 = 0; n2 < fieldArray.length; ++n2) {
                    field = fieldArray[n2];
                    if (!"xZ".equals(field.getName()) || field.getType() != Integer.TYPE) continue;
                    field.setAccessible(true);
                    auraField = field;
                    break;
                }
                if (auraField != null) break block6;
                fieldArray = playerClass.getDeclaredFields();
                for (n2 = 0; n2 < fieldArray.length; ++n2) {
                    field = fieldArray[n2];
                    if (!"xZ".equals(field.getName()) || field.getType() != Integer.TYPE) continue;
                    field.setAccessible(true);
                    auraField = field;
                    break;
                }
            }
            catch (Throwable throwable) {
                auraField = null;
            }
        }
    }

    public static void tick() {
        try {
            BadgeStatBonus.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            Object object;
            int n2;
            int n3 = BadgeStatBonus.sum(117);
            int n4 = BadgeStatBonus.sum(226);
            int n5 = n2 = n3 > n4 ? n3 : n4;
            if (n2 <= 0) {
                return;
            }
            if (n2 > 1000) {
                n2 = 1000;
            }
            if ((object = KKRBridge.player()) == null) {
                return;
            }
            BadgeOptionRuntime.bind(object);
            if (auraField == null) {
                return;
            }
            int n6 = auraField.getInt(object);
            if (n2 > n6) {
                auraField.setInt(object, n2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.CollectionCardBonus;
import patch.CollectionStatSync;

public final class CollectionPowerGuard {
    private static Object cardPlayer;
    private static Long cardPower;
    private static Long cardPotential;

    private CollectionPowerGuard() {
    }

    private static Object localPlayer() {
        try {
            Class<?> clazz = Class.forName("a.a.r");
            Method method = clazz.getDeclaredMethod("a", new Class[0]);
            method.setAccessible(true);
            Object object = method.invoke(null, new Object[0]);
            Field field = CollectionPowerGuard.field(object, "b", Class.forName("a.a.H"));
            return field == null ? null : field.get(object);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public static void beforeHandle() {
        cardPlayer = CollectionPowerGuard.localPlayer();
        cardPower = CollectionPowerGuard.getLong(cardPlayer, "bT");
        cardPotential = CollectionPowerGuard.getLong(cardPlayer, "bU");
        CollectionCardBonus.beforeHandle();
    }

    public static void afterHandle() {
        try {
            CollectionCardBonus.afterHandle();
        }
        finally {
            Object object = cardPlayer;
            if (object != null && object == CollectionPowerGuard.localPlayer()) {
                Long l2 = CollectionPowerGuard.getLong(object, "bT");
                Long l3 = CollectionPowerGuard.getLong(object, "bU");
                if (cardPower != null && l2 != null && l2 < cardPower) {
                    CollectionPowerGuard.setLong(object, "bT", cardPower);
                }
                if (cardPotential != null && l3 != null && l3 < cardPotential) {
                    CollectionPowerGuard.setLong(object, "bU", cardPotential);
                }
                CollectionPowerGuard.syncPowerActor(object, CollectionPowerGuard.localActor());
            }
            cardPlayer = null;
            cardPower = null;
            cardPotential = null;
        }
    }

    private static Field field(Object object, String string, Class clazz) {
        if (object == null) {
            return null;
        }
        for (Class<?> clazz2 = object.getClass(); clazz2 != null; clazz2 = clazz2.getSuperclass()) {
            Field[] fieldArray = clazz2.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!string.equals(field.getName()) || clazz != field.getType()) continue;
                try {
                    field.setAccessible(true);
                    return field;
                }
                catch (Throwable throwable) {
                    return null;
                }
            }
        }
        return null;
    }

    private static Long getLong(Object object, String string) {
        Field field = CollectionPowerGuard.field(object, string, Long.TYPE);
        if (field == null) {
            return null;
        }
        try {
            return field.getLong(object);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void setLong(Object object, String string, long l2) {
        Field field = CollectionPowerGuard.field(object, string, Long.TYPE);
        if (field != null) {
            try {
                field.setLong(object, l2);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static Object localActor() {
        try {
            Class<?> clazz = Class.forName("a.c");
            Method method = clazz.getDeclaredMethod("a", new Class[0]);
            method.setAccessible(true);
            return method.invoke(null, new Object[0]);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void syncPowerActor(Object object, Object object2) {
        if (object2 == null || object == null) {
            return;
        }
        Long l2 = CollectionPowerGuard.getLong(object, "bT");
        Long l3 = CollectionPowerGuard.getLong(object, "bU");
        if (l2 != null) {
            CollectionPowerGuard.setLong(object2, "a", l2);
        }
        if (l3 != null) {
            CollectionPowerGuard.setLong(object2, "i", l3);
        }
    }

    public static Object invokeFullRefresh(Method method, Object object, Object[] objectArray) {
        Object object2 = objectArray == null || objectArray.length == 0 ? null : objectArray[0];
        Long l2 = CollectionPowerGuard.getLong(object2, "bT");
        Long l3 = CollectionPowerGuard.getLong(object2, "bU");
        Object object3 = CollectionStatSync.invokeFullRefresh(method, object, objectArray);
        if (object2 != null) {
            Long l4 = CollectionPowerGuard.getLong(object2, "bT");
            Long l5 = CollectionPowerGuard.getLong(object2, "bU");
            if (l2 != null && l4 != null && l4 < l2) {
                CollectionPowerGuard.setLong(object2, "bT", l2);
            }
            if (l3 != null && l5 != null && l5 < l3) {
                CollectionPowerGuard.setLong(object2, "bU", l3);
            }
            CollectionPowerGuard.syncPowerActor(object2, CollectionPowerGuard.localActor());
        }
        return object3;
    }
}


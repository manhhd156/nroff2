/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import patch.CollectionCardBonus;
import patch.CollectionFragmentSystem;
import patch.MidAutumnBuff;

public final class CollectionOptionRuntime {
    private static Field equippedField;
    private static Method ensureLoadedMethod;
    private static boolean collectionBound;
    private static Class charClass;
    private static Method localCharMethod;
    private static Field charHp;
    private static Field charHpMax;
    private static Field charKi;
    private static Field charKiMax;
    private static Field charBlindDuration;
    private static Field charStatusStart;
    private static boolean charBound;
    private static Object pendingBlindTarget;
    private static long pendingBlindAdvanceMs;

    private CollectionOptionRuntime() {
    }

    private static Field findField(Class clazz, String string, Class clazz2) throws Exception {
        Field[] fieldArray = clazz.getDeclaredFields();
        for (int i = 0; i < fieldArray.length; ++i) {
            Field field = fieldArray[i];
            if (!string.equals(field.getName()) || field.getType() != clazz2) continue;
            field.setAccessible(true);
            return field;
        }
        throw new NoSuchFieldException(string);
    }

    private static void bindCollection() {
        if (collectionBound) {
            return;
        }
        collectionBound = true;
        try {
            Class<?> clazz = Class.forName("patch.CollectionOffline");
            ensureLoadedMethod = clazz.getDeclaredMethod("ensureLoaded", new Class[0]);
            ensureLoadedMethod.setAccessible(true);
            equippedField = clazz.getDeclaredField("equipped");
            equippedField.setAccessible(true);
        }
        catch (Throwable throwable) {
            ensureLoadedMethod = null;
            equippedField = null;
        }
    }

    private static void bindChar() {
        if (charBound) {
            return;
        }
        charBound = true;
        try {
            charClass = Class.forName("a.c");
            Method[] methodArray = charClass.getDeclaredMethods();
            for (int i = 0; i < methodArray.length; ++i) {
                Method method = methodArray[i];
                if (!"a".equals(method.getName()) || !Modifier.isStatic(method.getModifiers()) || method.getParameterTypes().length != 0 || method.getReturnType() != charClass) continue;
                method.setAccessible(true);
                localCharMethod = method;
                break;
            }
            charHp = CollectionOptionRuntime.findField(charClass, "c", Long.TYPE);
            charHpMax = CollectionOptionRuntime.findField(charClass, "d", Long.TYPE);
            charKi = CollectionOptionRuntime.findField(charClass, "b", Long.TYPE);
            charKiMax = CollectionOptionRuntime.findField(charClass, "e", Long.TYPE);
            charBlindDuration = CollectionOptionRuntime.findField(charClass, "ad", Integer.TYPE);
            charStatusStart = CollectionOptionRuntime.findField(charClass, "o", Long.TYPE);
        }
        catch (Throwable throwable) {
            charClass = null;
            localCharMethod = null;
            charKiMax = null;
            charKi = null;
            charHpMax = null;
            charHp = null;
            charBlindDuration = null;
            charStatusStart = null;
        }
    }

    private static Object localChar() {
        try {
            CollectionOptionRuntime.bindChar();
            if (localCharMethod != null) {
                return localCharMethod.invoke(null, new Object[0]);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static byte[] equipped() {
        try {
            Object object;
            CollectionOptionRuntime.bindCollection();
            if (ensureLoadedMethod != null) {
                ensureLoadedMethod.invoke(null, new Object[0]);
            }
            if (equippedField != null && (object = equippedField.get(null)) instanceof byte[]) {
                return (byte[])object;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static int flatTierValue(int n2, int n3, int n4, int n5) {
        boolean bl2;
        int n6;
        try {
            n6 = CollectionFragmentSystem.level(n2);
        }
        catch (Throwable throwable) {
            return 0;
        }
        if (n6 <= 0) {
            return 0;
        }
        int n7 = n3;
        byte[] byArray = CollectionOptionRuntime.equipped();
        boolean bl3 = bl2 = byArray != null && n2 >= 0 && n2 < byArray.length && byArray[n2] != 0;
        if (bl2) {
            if (n6 >= 1) {
                n7 += n4;
            }
            if (n6 >= 2) {
                n7 += n5;
            }
        }
        return n7;
    }

    public static void regen30s(Object object) {
        try {
            MidAutumnBuff.regen30s(object);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        int n2 = CollectionOptionRuntime.flatTierValue(6, 1, 3, 5);
        int n3 = CollectionOptionRuntime.flatTierValue(7, 1, 3, 5);
        if (n2 <= 0 && n3 <= 0) {
            return;
        }
        try {
            long l2;
            long l3;
            Object object2 = CollectionOptionRuntime.localChar();
            if (object2 == null || charHp == null) {
                return;
            }
            long l4 = charHp.getLong(object2);
            if (l4 <= 0L) {
                return;
            }
            if (n2 > 0) {
                l3 = charHpMax.getLong(object2);
                l2 = l4 + (long)n2;
                if (l2 < l4 || l2 > l3) {
                    l2 = l3;
                }
                charHp.setLong(object2, l2);
            }
            if (n3 > 0) {
                l3 = charKi.getLong(object2);
                l2 = charKiMax.getLong(object2);
                long l5 = l3 + (long)n3;
                if (l5 < l3 || l5 > l2) {
                    l5 = l2;
                }
                charKi.setLong(object2, l5);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void setBlindDuration(Object object, int n2) {
        if (object == null) {
            return;
        }
        try {
            Object object2;
            CollectionOptionRuntime.bindChar();
            if (charBlindDuration != null) {
                charBlindDuration.setInt(object, n2);
            }
            if (object == (object2 = CollectionOptionRuntime.localChar())) {
                pendingBlindTarget = null;
                pendingBlindAdvanceMs = 0L;
                int n3 = CollectionCardBonus.blindReductionPct();
                if (n3 < 0) {
                    n3 = 0;
                }
                if (n3 > 100) {
                    n3 = 100;
                }
                if (n3 > 0 && n2 > 0) {
                    pendingBlindTarget = object;
                    pendingBlindAdvanceMs = (long)n2 * 1000L * (long)n3 / 100L;
                }
            }
        }
        catch (Throwable throwable) {
            pendingBlindTarget = null;
            pendingBlindAdvanceMs = 0L;
        }
    }

    public static void setBlindStart(Object object, long l2) {
        if (object == null) {
            return;
        }
        try {
            CollectionOptionRuntime.bindChar();
            if (object == pendingBlindTarget) {
                long l3 = pendingBlindAdvanceMs;
                if (l3 > 0L) {
                    l2 -= l3;
                }
                pendingBlindTarget = null;
                pendingBlindAdvanceMs = 0L;
            }
            if (charStatusStart != null) {
                charStatusStart.setLong(object, l2);
            }
        }
        catch (Throwable throwable) {
            pendingBlindTarget = null;
            pendingBlindAdvanceMs = 0L;
        }
    }
}


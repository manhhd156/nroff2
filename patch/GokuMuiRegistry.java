/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;

public final class GokuMuiRegistry {
    private GokuMuiRegistry() {
    }

    public static boolean registryContainsMui() {
        try {
            Class<?> clazz = Class.forName("a.a.d");
            Field field = clazz.getDeclaredField("a");
            Field field2 = clazz.getDeclaredField("vG");
            field.setAccessible(true);
            field2.setAccessible(true);
            Object[] objectArray = (Object[])field.get(null);
            int n2 = field2.getInt(null);
            if (objectArray == null) {
                return false;
            }
            for (int i = 0; i < n2 && i < objectArray.length; ++i) {
                Object object = objectArray[i];
                if (object == null) continue;
                Field field3 = object.getClass().getDeclaredField("vN");
                field3.setAccessible(true);
                if (field3.getInt(object) != -30119) continue;
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }
}


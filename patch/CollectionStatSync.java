/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Method;

public final class CollectionStatSync {
    private static Method fullRefresh;
    private static boolean bindTried;

    private CollectionStatSync() {
    }

    private static Method fullRefreshMethod(Object object) {
        if (!bindTried) {
            bindTried = true;
            try {
                Class<?> clazz = Class.forName("a.a.x");
                Class<?> clazz2 = Class.forName("a.a.H");
                fullRefresh = clazz.getDeclaredMethod("b", clazz2, Boolean.TYPE);
                fullRefresh.setAccessible(true);
            }
            catch (Throwable throwable) {
                fullRefresh = null;
            }
        }
        return fullRefresh;
    }

    public static Object invokeFullRefresh(Method method, Object object, Object[] objectArray) {
        Object object2;
        Object object3 = object2 = objectArray != null && objectArray.length > 0 ? objectArray[0] : null;
        if (object2 != null) {
            try {
                Method method2 = CollectionStatSync.fullRefreshMethod(object2);
                if (method2 != null) {
                    method2.invoke(null, object2, Boolean.TRUE);
                    return null;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        try {
            if (method != null) {
                return method.invoke(object, objectArray);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }
}


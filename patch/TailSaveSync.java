/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Method;
import patch.RubyCurrency;

public final class TailSaveSync {
    private TailSaveSync() {
    }

    public static void syncObject(Object object) {
        RubyCurrency.syncObject(object);
    }

    public static void commitObject(Object object) {
        RubyCurrency.commitObject(object);
        if (object == null) {
            return;
        }
        try {
            Class<?> clazz = Class.forName("a.a.H");
            if (!clazz.isInstance(object)) {
                return;
            }
            Class<?> clazz2 = Class.forName("a.a.x");
            Method method = clazz2.getMethod("b", clazz, Boolean.TYPE);
            method.invoke(null, object, Boolean.TRUE);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Method;
import patch.ChocolateFood;
import patch.MonkeyTailBuff;

public final class MonkeyTailRouter {
    private MonkeyTailRouter() {
    }

    public static boolean use(Object object, Object object2) {
        if (MonkeyTailBuff.consume(object, object2)) {
            return true;
        }
        try {
            Class<?> clazz = Class.forName("a.a.H");
            Class<?> clazz2 = Class.forName("a.a.w");
            Method method = ChocolateFood.class.getMethod("use", clazz, clazz2);
            Object object3 = method.invoke(null, object, object2);
            return object3 instanceof Boolean && (Boolean)object3 != false;
        }
        catch (Throwable throwable) {
            return false;
        }
    }
}


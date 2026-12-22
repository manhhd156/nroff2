/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Method;
import patch.BadgeSystem;
import patch.KKRBridge;

public final class BadgeActionRefresh {
    private static Method nativeRefresh;
    private static Class playerClass;

    private BadgeActionRefresh() {
    }

    public static boolean handleTitleShopAction(Object object) {
        boolean bl2;
        try {
            bl2 = BadgeSystem.handleTitleShopAction(object);
        }
        catch (Throwable throwable) {
            return false;
        }
        if (bl2) {
            BadgeActionRefresh.refreshNow();
        }
        return bl2;
    }

    public static void refreshNow() {
        try {
            Object object = KKRBridge.player();
            if (object == null) {
                return;
            }
            if (nativeRefresh == null || playerClass == null || !playerClass.isInstance(object)) {
                playerClass = Class.forName("a.a.H");
                Class<?> clazz = Class.forName("a.a.x");
                nativeRefresh = clazz.getMethod("b", playerClass, Boolean.TYPE);
                nativeRefresh.setAccessible(true);
            }
            KKRBridge.savePlayer();
            nativeRefresh.invoke(null, object, Boolean.TRUE);
            KKRBridge.savePlayer();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


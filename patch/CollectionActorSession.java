/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Method;
import patch.CollectionAuraState;
import patch.CollectionCardBonus;
import patch.CollectionFragmentSystem;
import patch.CollectionOffline;
import patch.CollectionPowerGuard;
import patch.CollectionScopeReset;
import patch.KKRBridge;

public final class CollectionActorSession {
    private static Object lastPlayer;
    private static boolean updating;
    private static Method fragmentLoad;
    private static Method bonusBind;

    private CollectionActorSession() {
    }

    public static synchronized void sync() {
        Object object;
        if (updating) {
            return;
        }
        try {
            object = KKRBridge.player();
        }
        catch (Throwable throwable) {
            return;
        }
        if (object == null || object == lastPlayer) {
            return;
        }
        updating = true;
        try {
            CollectionScopeReset.resetAll();
            CollectionAuraState.reset();
            CollectionOffline.handle(0, 0);
            lastPlayer = object;
            CollectionCardBonus.refreshPlayerStats();
        }
        catch (Throwable throwable) {
            if (lastPlayer != object) {
                lastPlayer = null;
            }
        }
        finally {
            updating = false;
        }
    }

    public static void syncAndBeforeHandle() {
        CollectionActorSession.sync();
        CollectionPowerGuard.beforeHandle();
    }

    public static void syncAndFragmentEnsure() {
        CollectionActorSession.sync();
        try {
            if (fragmentLoad == null) {
                fragmentLoad = CollectionFragmentSystem.class.getDeclaredMethod("ensureLoaded", new Class[0]);
                fragmentLoad.setAccessible(true);
            }
            fragmentLoad.invoke(null, new Object[0]);
        }
        catch (Throwable throwable) {
            try {
                CollectionFragmentSystem.syncIntoOffline();
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
        }
    }

    public static void syncAndBindBonus() {
        CollectionActorSession.sync();
        try {
            if (bonusBind == null) {
                bonusBind = CollectionCardBonus.class.getDeclaredMethod("bind", new Class[0]);
                bonusBind.setAccessible(true);
            }
            bonusBind.invoke(null, new Object[0]);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.r_0;
import patch.CollectionScopeReset;
import patch.CollectionV6Proxy;
import patch.KaioLimitMenu;
import patch.PowerLimit;
import patch.SatelliteSystem;
import patch.SaveIsolation;

public final class SingleSaveBridge {
    private SingleSaveBridge() {
    }

    public static boolean commit(H h) {
        r_0 r_02;
        if (h == null) {
            CollectionV6Proxy.clearPending();
            return false;
        }
        try {
            CollectionScopeReset.resetAll();
        }
        catch (Throwable throwable) {}
        try {
            SatelliteSystem.accountReset();
        }
        catch (Throwable throwable) {}
        try {
            PowerLimit.accountReset();
        }
        catch (Throwable throwable) {}
        try {
            KaioLimitMenu.reset();
        }
        catch (Throwable throwable) {}
        try {
            r_02 = r_0.a();
            if (r_02 != null) {
                r_02.fN();
            }
            SaveIsolation.wipeGameplayStores();
            SaveIsolation.resetTransient();
        }
        catch (Throwable throwable) {}
        try {
            CollectionScopeReset.resetAll();
        }
        catch (Throwable throwable) {}
        try {
            r_02 = r_0.a();
            if (r_02 != null) {
                CollectionV6Proxy.prepareCommit(h);
                boolean bl2 = r_02.c(h);
                if (bl2) {
                    CollectionV6Proxy.finishCommit(h);
                    return true;
                }
                CollectionV6Proxy.clearPending();
                return false;
            }
            return false;
        }
        catch (Throwable throwable) {
            CollectionV6Proxy.clearPending();
            return false;
        }
    }
}


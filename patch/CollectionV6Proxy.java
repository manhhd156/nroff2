/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.CollectionAuraState;
import patch.CollectionCardBonus;
import patch.CollectionOffline;
import patch.CollectionScopeReset;
import patch.SaveV6Extras;

public final class CollectionV6Proxy {
    private CollectionV6Proxy() {
    }

    public static void clearPending() {
        SaveV6Extras.clearPending();
    }

    public static void prepareCommit(Object object) {
        SaveV6Extras.prepareCommit(object);
    }

    public static void finishCommit(Object object) {
        SaveV6Extras.finishCommit(object);
        try {
            CollectionScopeReset.resetAll();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            CollectionOffline.handle(0, 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            CollectionCardBonus.refreshPlayerStats();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            CollectionAuraState.reset();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


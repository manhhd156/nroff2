/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.CollectionAuraState;
import patch.CollectionScopeReset;
import patch.CollectionSessionStore;
import patch.SaveV6Extras;

public final class CollectionNewGameReset {
    private CollectionNewGameReset() {
    }

    public static void beforeCreate() {
        SaveV6Extras.clearPending();
        CollectionSessionStore.activate(null);
        CollectionScopeReset.resetAll();
        CollectionAuraState.reset();
    }
}


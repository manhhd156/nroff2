/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.CollectionOffline;
import patch.CollectionScopeReset;
import patch.PlayerScope;

public final class CollectionScopeEntry {
    private static String lastScope;

    private CollectionScopeEntry() {
    }

    private static synchronized void ensureScope() {
        String string;
        try {
            string = PlayerScope.id();
        }
        catch (Throwable throwable) {
            string = "none";
        }
        if (lastScope == null || !lastScope.equals(string)) {
            CollectionScopeReset.resetCollectorStatics();
            lastScope = string;
        }
    }

    public static boolean handle(int n2, int n3) {
        CollectionScopeEntry.ensureScope();
        return CollectionOffline.handle(n2, n3);
    }
}


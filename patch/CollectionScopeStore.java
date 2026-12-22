/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.GiftCodeClaimStore;
import patch.PlayerScope;

public final class CollectionScopeStore {
    private static final String LEGACY_PROGRESS = "collection_progress_global_v1";

    private CollectionScopeStore() {
    }

    private static String scoped(String string) {
        if (LEGACY_PROGRESS.equals(string)) {
            try {
                return PlayerScope.key("collection_progress_v2");
            }
            catch (Throwable throwable) {
                return "collection_progress_v2_none";
            }
        }
        return string;
    }

    public static byte[] a(String string) {
        return GiftCodeClaimStore.a(CollectionScopeStore.scoped(string));
    }

    public static void a(String string, byte[] byArray) {
        GiftCodeClaimStore.a(CollectionScopeStore.scoped(string), byArray);
    }
}


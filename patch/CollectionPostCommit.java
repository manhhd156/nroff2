/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import patch.CollectionAuraState;
import patch.CollectionOffline;
import patch.CollectionScopeReset;
import patch.CollectionScopeStore;
import patch.GiftCodeClaimStore;
import patch.PlayerScope;
import patch.SaveV6Extras;

public final class CollectionPostCommit {
    private CollectionPostCommit() {
    }

    public static boolean hasPendingCollector() {
        try {
            Field field = SaveV6Extras.class.getDeclaredField("pendingCollector");
            field.setAccessible(true);
            byte[] byArray = (byte[])field.get(null);
            return byArray != null && byArray.length > 0;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static String scopeId() {
        try {
            String string = PlayerScope.id();
            return string == null ? "none" : string;
        }
        catch (Throwable throwable) {
            return "none";
        }
    }

    private static void clearCurrentCollectorStores() {
        try {
            String string = CollectionPostCommit.scopeId();
            String string2 = Integer.toHexString(string.hashCode());
            GiftCodeClaimStore.a("col1_" + string2, new byte[0]);
            CollectionScopeStore.a("collection_progress_global_v1", new byte[0]);
            GiftCodeClaimStore.a("col_last_" + string2, new byte[]{-1});
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void refreshAfterCommit(boolean bl2) {
        try {
            if (!bl2) {
                CollectionPostCommit.clearCurrentCollectorStores();
            }
            CollectionScopeReset.resetAll();
            CollectionOffline.handle(0, 0);
            try {
                CollectionAuraState.reset();
            }
            catch (Throwable throwable) {}
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


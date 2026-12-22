/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.util.Arrays;
import patch.PlayerScope;

public final class CollectionScopeReset {
    private CollectionScopeReset() {
    }

    private static Field field(Class clazz, String string) throws Exception {
        Field field = clazz.getDeclaredField(string);
        field.setAccessible(true);
        return field;
    }

    private static void clearArray(Object object) {
        if (object instanceof byte[]) {
            Arrays.fill((byte[])object, (byte)0);
        } else if (object instanceof int[]) {
            Arrays.fill((int[])object, 0);
        } else if (object instanceof long[]) {
            Arrays.fill((long[])object, 0L);
        } else if (object instanceof boolean[]) {
            Arrays.fill((boolean[])object, false);
        } else if (object instanceof Object[]) {
            Arrays.fill((Object[])object, null);
        }
    }

    public static synchronized void resetCollectorStatics() {
        Class<?> clazz;
        try {
            clazz = Class.forName("patch.CollectionOffline");
            CollectionScopeReset.clearArray(CollectionScopeReset.field(clazz, "levels").get(null));
            CollectionScopeReset.clearArray(CollectionScopeReset.field(clazz, "equipped").get(null));
            CollectionScopeReset.clearArray(CollectionScopeReset.field(clazz, "fragments").get(null));
            CollectionScopeReset.field(clazz, "loaded").setBoolean(null, false);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            clazz = Class.forName("patch.CollectionFragmentSystem");
            CollectionScopeReset.clearArray(CollectionScopeReset.field(clazz, "totals").get(null));
            CollectionScopeReset.field(clazz, "loaded").setBoolean(null, false);
            CollectionScopeReset.field(clazz, "hadPersistentData").setBoolean(null, false);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            clazz = Class.forName("patch.CollectionCardBonus");
            CollectionScopeReset.field(clazz, "lastLoaded").setBoolean(null, false);
            CollectionScopeReset.field(clazz, "lastUsed").setInt(null, -1);
            try {
                CollectionScopeReset.field(clazz, "beforeEq").set(null, null);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                CollectionScopeReset.clearArray(CollectionScopeReset.field(clazz, "order").get(null));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                CollectionScopeReset.field(clazz, "orderSeq").setLong(null, 0L);
            }
            catch (Throwable throwable) {}
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void resetAll() {
        try {
            PlayerScope.resetAll();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        CollectionScopeReset.resetCollectorStatics();
    }
}


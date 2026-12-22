/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import patch.KKRBridge;
import patch.PlayerScope;

public final class MasterCostumeOwnership {
    private static final int ITEM_KAME = 710;
    private static final String BASE_KEY = "master_costume_kame_owned_v1";
    private static final String[] ITEM_ARRAY_FIELDS = new String[]{"b", "c", "d", "e", "f", "g"};

    private MasterCostumeOwnership() {
    }

    private static String key() {
        try {
            return PlayerScope.key(BASE_KEY);
        }
        catch (Throwable throwable) {
            return "master_costume_kame_owned_v1_fallback";
        }
    }

    private static boolean stored() {
        try {
            byte[] byArray = KKRBridge.rmsRead(MasterCostumeOwnership.key());
            return byArray != null && byArray.length > 0 && byArray[0] == 1;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void store() {
        try {
            KKRBridge.rmsWrite(MasterCostumeOwnership.key(), new byte[]{1});
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean scanArray(Object object, String string) {
        try {
            Field field = object.getClass().getField(string);
            Object object2 = field.get(object);
            if (object2 == null || !object2.getClass().isArray()) {
                return false;
            }
            int n2 = Array.getLength(object2);
            for (int i = 0; i < n2; ++i) {
                Field field2;
                Object object3 = Array.get(object2, i);
                if (object3 == null || (field2 = object3.getClass().getField("cG")).getInt(object3) != 710) continue;
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    public static boolean hasKame(Object object) {
        if (object == null) {
            return false;
        }
        if (MasterCostumeOwnership.stored()) {
            return true;
        }
        for (int i = 0; i < ITEM_ARRAY_FIELDS.length; ++i) {
            if (!MasterCostumeOwnership.scanArray(object, ITEM_ARRAY_FIELDS[i])) continue;
            MasterCostumeOwnership.store();
            return true;
        }
        return false;
    }

    public static void onShopPurchase(int n2, int n3) {
        if (n3 == 710) {
            MasterCostumeOwnership.store();
        }
    }
}


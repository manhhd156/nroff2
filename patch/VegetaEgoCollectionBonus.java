/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.aK;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.CollectionCardBonus;
import patch.CollectionFragmentSystem;
import patch.CollectionOffline;
import patch.EgoAuraGate;
import patch.GiftCodeClaimStore;
import patch.GokuMuiCardBonus;
import patch.PlayerScope;

public final class VegetaEgoCollectionBonus {
    private static final int EGO_INDEX = 21;
    private static final String EQUIP_KEY = "ego_collection_equipped_v1";
    private static String activePlayer;
    private static Boolean lastLowHp;

    private VegetaEgoCollectionBonus() {
    }

    private static String storeKey() {
        return PlayerScope.key(EQUIP_KEY);
    }

    public static boolean equipped() {
        try {
            byte[] byArray = GiftCodeClaimStore.a(VegetaEgoCollectionBonus.storeKey());
            return byArray != null && byArray.length > 0 && byArray[0] == 1;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static boolean handle(int n2, int n3) {
        if (n2 != 1 || n3 != 22) {
            return false;
        }
        try {
            if (CollectionFragmentSystem.level(21) < 1) {
                return true;
            }
            GiftCodeClaimStore.a(VegetaEgoCollectionBonus.storeKey(), new byte[]{(byte)(!VegetaEgoCollectionBonus.equipped() ? 1 : 0)});
            EgoAuraGate.invalidate();
            lastLowHp = null;
            CollectionCardBonus.refreshPlayerStats();
            CollectionOffline.handle(0, 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    public static void applyPostStats(Object object) {
        CollectionCardBonus.applyPostStats(object);
        GokuMuiCardBonus.applyPostStats(object);
        if (object == null) {
            return;
        }
        try {
            int n2 = CollectionFragmentSystem.level(21);
            if (n2 <= 0) {
                return;
            }
            if (VegetaEgoCollectionBonus.equipped()) {
                VegetaEgoCollectionBonus.changePct(object, "xH", n2 == 1 ? 3 : (n2 == 2 ? 6 : 10));
                VegetaEgoCollectionBonus.changeFlatCapped(object, "xK", n2 * 2, 86);
            }
            if (VegetaEgoCollectionBonus.isLowHp(object)) {
                VegetaEgoCollectionBonus.changePct(object, "vR", 5);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Field field(Object object, String string) throws Exception {
        Field field = object.getClass().getDeclaredField(string);
        field.setAccessible(true);
        return field;
    }

    private static void changePct(Object object, String string, int n2) throws Exception {
        Field field = VegetaEgoCollectionBonus.field(object, string);
        int n3 = field.getInt(object);
        long l2 = (long)n3 + (long)n3 * (long)n2 / 100L;
        if (l2 > Integer.MAX_VALUE) {
            l2 = Integer.MAX_VALUE;
        }
        if (l2 < Integer.MIN_VALUE) {
            l2 = Integer.MIN_VALUE;
        }
        field.setInt(object, (int)l2);
    }

    private static void changeFlatCapped(Object object, String string, int n2, int n3) throws Exception {
        Field field = VegetaEgoCollectionBonus.field(object, string);
        int n4 = field.getInt(object) + n2;
        if (n4 > n3) {
            n4 = n3;
        }
        if (n4 < 0) {
            n4 = 0;
        }
        field.setInt(object, n4);
    }

    private static boolean isLowHp(Object object) {
        try {
            long l2 = VegetaEgoCollectionBonus.field(object, "xF").getInt(object);
            long l3 = VegetaEgoCollectionBonus.field(object, "xH").getInt(object);
            return l2 > 0L && l3 > 0L && l2 * 100L < l3 * 30L;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static Object getPlayerStats() {
        try {
            Class<?> clazz = Class.forName("a.a.r");
            Method method = clazz.getDeclaredMethod("a", new Class[0]);
            method.setAccessible(true);
            Object object = method.invoke(null, new Object[0]);
            if (object == null) {
                return null;
            }
            Field field = clazz.getDeclaredField("b");
            field.setAccessible(true);
            return field.get(object);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static synchronized void checkThreshold() {
        try {
            String string = PlayerScope.id();
            if (activePlayer == null || !activePlayer.equals(string)) {
                activePlayer = string;
                lastLowHp = null;
            }
            if (CollectionFragmentSystem.level(21) < 1) {
                lastLowHp = null;
                return;
            }
            Object object = VegetaEgoCollectionBonus.getPlayerStats();
            if (object == null) {
                return;
            }
            boolean bl2 = VegetaEgoCollectionBonus.isLowHp(object);
            if (lastLowHp == null || lastLowHp != bl2) {
                lastLowHp = bl2;
                CollectionCardBonus.refreshPlayerStats();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static long applyBeastCriticalDamage(long l2) {
        VegetaEgoCollectionBonus.checkThreshold();
        return CollectionCardBonus.applyBeastCriticalDamage(l2);
    }

    public static long applyBeastKameDamage(long l2, aK aK2) {
        VegetaEgoCollectionBonus.checkThreshold();
        return CollectionCardBonus.applyBeastKameDamage(l2, aK2);
    }
}


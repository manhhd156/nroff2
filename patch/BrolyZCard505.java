/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.H;
import a.I;
import a.W;
import a.aK;
import a.bu_0;
import a.c_0;
import java.lang.reflect.Field;
import patch.BrolyCollection397;
import patch.CollectionCardBonus;
import patch.CollectionFragmentSystem;
import patch.CollectionOffline;
import patch.CollectionRuleR412;
import patch.DH23Access;
import patch.GiftCodeClaimStore;
import patch.GokuMuiCardBonus;
import patch.KKRBridge;
import patch.PlayerScope;
import patch.ServerGameClock;
import patch.VegetaEgoCollectionBonus;

public final class BrolyZCard505 {
    private static final String EQUIP_KEY = "broly_z_collection_equipped_v1";
    private static long shieldUntil;
    private static long nextShieldTime;
    private static c_0 shieldOwner;

    private BrolyZCard505() {
    }

    public static int tier() {
        try {
            return Math.min(3, Math.max(0, CollectionFragmentSystem.level(24)));
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    public static boolean equipped() {
        if (BrolyZCard505.tier() <= 0) {
            return false;
        }
        try {
            byte[] byArray = GiftCodeClaimStore.a(PlayerScope.key(EQUIP_KEY));
            return byArray != null && byArray.length > 0 && byArray[0] == 1;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static int othersEquipped() {
        int n2 = 0;
        try {
            Class<?> clazz = Class.forName("patch.CollectionOffline");
            Field field = clazz.getDeclaredField("equipped");
            field.setAccessible(true);
            byte[] byArray = (byte[])field.get(null);
            if (byArray != null) {
                for (int i = 0; i < byArray.length; ++i) {
                    if (byArray[i] == 0) continue;
                    ++n2;
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (VegetaEgoCollectionBonus.equipped()) {
                ++n2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (GokuMuiCardBonus.equipped()) {
                ++n2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (BrolyCollection397.equipped()) {
                ++n2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return n2;
    }

    public static boolean handle(int n2, int n3) {
        if (n2 != 1 || n3 != 25) {
            return false;
        }
        if (BrolyZCard505.tier() <= 0) {
            return true;
        }
        try {
            if (!BrolyZCard505.equipped() && BrolyZCard505.othersEquipped() >= 5) {
                KKRBridge.msg("S\u1ed5 s\u01b0u t\u1ea7m ch\u1ec9 s\u1eed d\u1ee5ng t\u1ed1i \u0111a 5 th\u1ebb.");
                return true;
            }
            byte[] byArray = new byte[]{(byte)(!BrolyZCard505.equipped() ? 1 : 0)};
            GiftCodeClaimStore.a(PlayerScope.key(EQUIP_KEY), byArray);
            CollectionRuleR412.afterToggle(1, 25, true);
            if (byArray[0] == 0) {
                shieldUntil = 0L;
                nextShieldTime = 0L;
                shieldOwner = null;
            }
            CollectionCardBonus.refreshPlayerStats();
            CollectionOffline.handle(0, 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    public static int bonusForOption(int n2) {
        int n3;
        int n4 = n3 = BrolyZCard505.equipped() ? BrolyZCard505.tier() : 0;
        if (n2 == 77) {
            return n3 * 3;
        }
        if (n2 == 94) {
            return n3;
        }
        return 0;
    }

    private static H option(int n2, int n3, int n4, String string) {
        H h = new H(n2, n3);
        h.C = (byte)n4;
        bu_0 bu_02 = new bu_0();
        bu_02.hL = string;
        h.a = bu_02;
        return h;
    }

    public static void configure(I i) {
        if (i == null) {
            return;
        }
        i.A = "Broly Z - Si\u00eau Saiyan Huy\u1ec1n Tho\u1ea1i.";
        i.a = new H[]{BrolyZCard505.option(0, 0, 0, "HP d\u01b0\u1edbi 40%\nGi\u1ea3m 10% s\u00e1t th\u01b0\u01a1ng\nDuy tr\u00ec 6 gi\u00e2y\nH\u1ed3i chi\u00eau 10 gi\u00e2y"), BrolyZCard505.option(77, 3, 1, "HP +3%\nGi\u1ea3m s\u00e1t th\u01b0\u01a1ng +1%"), BrolyZCard505.option(77, 6, 2, "HP +6%\nGi\u1ea3m s\u00e1t th\u01b0\u01a1ng +2%"), BrolyZCard505.option(77, 9, 3, "HP +9%\nGi\u1ea3m s\u00e1t th\u01b0\u01a1ng +3%\nKhi\u00ean N\u0103ng L\u01b0\u1ee3ng:\nGi\u1ea3m h\u1ed3i chi\u00eau 10%")};
        i.I = (byte)(BrolyZCard505.equipped() ? 1 : 0);
    }

    public static synchronized long reduceIncoming(c_0 c_02, long l2) {
        if (c_02 == null || l2 <= 0L) {
            return l2;
        }
        try {
            c_0 c_03 = DH23Access.player();
            if (c_02 != c_03 || !BrolyZCard505.equipped()) {
                shieldOwner = null;
                shieldUntil = 0L;
                return l2;
            }
            long l3 = DH23Access.hp(c_02);
            long l4 = DH23Access.maxHp(c_02);
            if (l4 <= 0L || l3 <= 0L) {
                return l2;
            }
            long l5 = ServerGameClock.nowMillis();
            if (c_02 != shieldOwner) {
                shieldOwner = c_02;
                shieldUntil = 0L;
                nextShieldTime = 0L;
            }
            if (l5 >= shieldUntil && l3 * 5L < l4 * 2L && l5 >= nextShieldTime) {
                shieldUntil = l5 + 6000L;
                nextShieldTime = l5 + 10000L;
            }
            if (l5 < shieldUntil) {
                return l2 - l2 / 10L;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return l2;
    }

    private static boolean energyShield(aK aK2) {
        if (aK2 == null) {
            return false;
        }
        String string = null;
        try {
            W w = aK2.a;
            if (w != null) {
                string = w.H;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (string == null || string.length() == 0) {
            string = aK2.gZ;
        }
        if (string == null) {
            return false;
        }
        return (string = string.toLowerCase()).indexOf("khi\u00ean") >= 0 && string.indexOf("n\u0103ng l\u01b0\u1ee3ng") >= 0 || string.indexOf("energy") >= 0 && string.indexOf("shield") >= 0;
    }

    public static int shieldCooldown(aK aK2, c_0 c_02, int n2) {
        if (n2 <= 0 || !BrolyZCard505.equipped() || BrolyZCard505.tier() < 3 || !BrolyZCard505.energyShield(aK2)) {
            return n2;
        }
        try {
            if (c_02 == null || c_02 != DH23Access.player()) {
                return n2;
            }
        }
        catch (Throwable throwable) {
            return n2;
        }
        return (int)Math.max(1L, (long)n2 * 90L / 100L);
    }

    public static int shieldCooldownUi(aK aK2, int n2) {
        if (n2 <= 0 || !BrolyZCard505.equipped() || BrolyZCard505.tier() < 3 || !BrolyZCard505.energyShield(aK2)) {
            return n2;
        }
        return (int)Math.max(1L, (long)n2 * 90L / 100L);
    }
}


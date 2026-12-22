/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.H;
import a.I;
import a.bu_0;
import a.c_0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Random;
import patch.BrolyCollection397;
import patch.CollectionAuditFix;
import patch.CollectionCardBonus;
import patch.CollectionFragmentSystem;
import patch.CollectionOffline;
import patch.DH23Access;
import patch.GiftCodeClaimStore;
import patch.KKRBridge;
import patch.PlayerScope;
import patch.ServerGameClock;
import patch.VegetaEgoCollectionBonus;

public final class GokuMuiCardBonus {
    private static final String EQUIP_KEY = "goku_mui_collection_equipped_v1";
    private static final Random RNG = new Random();
    private static long nextDodgeTime = 0L;

    private GokuMuiCardBonus() {
    }

    public static boolean equipped() {
        try {
            byte[] byArray = GiftCodeClaimStore.a(PlayerScope.key(EQUIP_KEY));
            return byArray != null && byArray.length > 0 && byArray[0] == 1;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static int tier() {
        try {
            int n2 = CollectionFragmentSystem.level(22);
            if (n2 < 0) {
                return 0;
            }
            return n2 > 3 ? 3 : n2;
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static int equippedOthers() {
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
        return BrolyCollection397.countForSlots(n2);
    }

    public static boolean handle(int n2, int n3) {
        if (n2 != 1 || n3 != 23) {
            return false;
        }
        if (GokuMuiCardBonus.tier() <= 0) {
            return true;
        }
        try {
            if (!GokuMuiCardBonus.equipped() && GokuMuiCardBonus.equippedOthers() >= 5) {
                KKRBridge.msg("S\u1ed5 s\u01b0u t\u1ea7m ch\u1ec9 s\u1eed d\u1ee5ng t\u1ed1i \u0111a 5 th\u1ebb.");
                return true;
            }
            byte[] byArray = new byte[]{(byte)(!GokuMuiCardBonus.equipped() ? 1 : 0)};
            GiftCodeClaimStore.a(PlayerScope.key(EQUIP_KEY), byArray);
            CollectionCardBonus.refreshPlayerStats();
            CollectionOffline.handle(0, 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    public static void configure(I i) {
        if (i == null) {
            return;
        }
        i.A = "Goku l\u00e0m ch\u1ee7 ho\u00e0n to\u00e0n\nV\u00f4 C\u1ef1c \u00dd C\u00f4ng.\nT\u00e2m tr\u00ed t\u0129nh l\u1eb7ng,\nc\u01a1 th\u1ec3 t\u1ef1 ph\u1ea3n \u1ee9ng\ntr\u01b0\u1edbc m\u1ecdi nguy hi\u1ec3m.";
        H[] hArray = new H[7];
        hArray[0] = new H(77, 8);
        hArray[0].C = 0;
        hArray[0].a = new bu_0();
        hArray[0].a.hL = "C\u00f3 #% x\u00e1c su\u1ea5t n\u00e9\nho\u00e0n to\u00e0n m\u1ed9t \u0111\u00f2n \u0111\u00e1nh.\nH\u1ed3i chi\u00eau: 5 gi\u00e2y.";
        for (int j = 1; j <= 3; ++j) {
            int n2 = 1 + (j - 1) * 2;
            hArray[n2] = new H(77, j);
            hArray[n2].C = (byte)j;
            hArray[n2].a = new bu_0();
            hArray[n2].a.hL = "N\u00e9 tr\u00e1nh +#%";
            hArray[n2 + 1] = new H(14, j);
            hArray[n2 + 1].C = (byte)j;
        }
        i.a = hArray;
        i.I = (byte)(GokuMuiCardBonus.equipped() && GokuMuiCardBonus.tier() > 0 ? 1 : 0);
    }

    public static void applyPostStats(Object object) {
        try {
            if (object == null || !GokuMuiCardBonus.equipped()) {
                return;
            }
            int n2 = GokuMuiCardBonus.tier();
            if (n2 <= 0) {
                return;
            }
            Class<?> clazz = Class.forName("a.a.r");
            Method method = clazz.getDeclaredMethod("a", new Class[0]);
            method.setAccessible(true);
            Object object2 = method.invoke(null, new Object[0]);
            if (object2 == null) {
                return;
            }
            Field field = clazz.getDeclaredField("b");
            field.setAccessible(true);
            if (field.get(object2) != object) {
                return;
            }
            Field field2 = object.getClass().getDeclaredField("xE");
            field2.setAccessible(true);
            int n3 = field2.getInt(object) + n2;
            field2.setInt(object, n3 > 100 ? 100 : n3);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean dodgeIncoming(c_0 c_02, long l2, long l3) {
        if (c_02 == null || l2 <= 0L && l3 <= 0L) {
            return false;
        }
        try {
            if (c_02 != DH23Access.player() || GokuMuiCardBonus.tier() == 0) {
                return false;
            }
            int n2 = CollectionAuditFix.muiEquippedDodgeTier();
            if (n2 < 0) {
                return false;
            }
            long l4 = ServerGameClock.nowMillis();
            if (l4 < nextDodgeTime) {
                return false;
            }
            if (RNG.nextInt(100) >= 8 + n2) {
                return false;
            }
            nextDodgeTime = l4 + 5000L;
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.BrolyCollection397;
import patch.BrolyZAura510;
import patch.BrolyZCard505;
import patch.CollectionCardBonus;
import patch.CollectionFragmentSystem;
import patch.CollectionOffline;
import patch.GiftCodeClaimStore;
import patch.GokuMuiCardBonus;
import patch.KKRBridge;
import patch.PlayerScope;
import patch.VegetaEgoCollectionBonus;

public final class CollectionRuleR412 {
    private static final int CARD_COUNT = 24;
    private static final int NORMAL_COUNT = 21;
    private static final int MAX_EQUIPPED = 5;
    private static final String AURA_KEY = "collection_aura_last_equipped_v2";
    private static String loadedScope;
    private static int[] order;
    private static int size;
    private static long checkedAt;
    private static int cachedSelected;
    private static Field idsField;
    private static Field equippedField;
    private static Method oldHandle;

    private CollectionRuleR412() {
    }

    private static Object staticField(String string) {
        try {
            Field field;
            if ("IDS".equals(string)) {
                field = idsField;
                if (field == null) {
                    field = CollectionOffline.class.getDeclaredField(string);
                    field.setAccessible(true);
                    idsField = field;
                }
            } else {
                field = equippedField;
                if (field == null) {
                    field = CollectionOffline.class.getDeclaredField(string);
                    field.setAccessible(true);
                    equippedField = field;
                }
            }
            return field.get(null);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static int index(int n2) {
        if (n2 == 22) {
            return BrolyZAura510.adjustIndex(n2, 21);
        }
        if (n2 == 23) {
            return BrolyZAura510.adjustIndex(n2, 22);
        }
        if (n2 == 24) {
            return BrolyZAura510.adjustIndex(n2, 23);
        }
        int[] nArray = (int[])CollectionRuleR412.staticField("IDS");
        if (nArray != null) {
            for (int i = 0; i < nArray.length && i < 21; ++i) {
                if (nArray[i] != n2) continue;
                return BrolyZAura510.adjustIndex(n2, i);
            }
        }
        return BrolyZAura510.adjustIndex(n2, -1);
    }

    private static boolean equipped(int n2) {
        block11: {
            block10: {
                block9: {
                    block8: {
                        block7: {
                            try {
                                if (n2 >= 0 && n2 < 24) break block7;
                                return BrolyZAura510.adjustEquipped(n2, false);
                            }
                            catch (Throwable throwable) {
                                return BrolyZAura510.adjustEquipped(n2, false);
                            }
                        }
                        if (CollectionFragmentSystem.level(n2) > 0) break block8;
                        return BrolyZAura510.adjustEquipped(n2, false);
                    }
                    if (n2 != 21) break block9;
                    return BrolyZAura510.adjustEquipped(n2, VegetaEgoCollectionBonus.equipped());
                }
                if (n2 != 22) break block10;
                return BrolyZAura510.adjustEquipped(n2, GokuMuiCardBonus.equipped());
            }
            if (n2 != 23) break block11;
            return BrolyZAura510.adjustEquipped(n2, BrolyCollection397.equipped());
        }
        byte[] byArray = (byte[])CollectionRuleR412.staticField("equipped");
        return BrolyZAura510.adjustEquipped(n2, byArray != null && n2 < byArray.length && byArray[n2] != 0);
    }

    private static int equippedCount() {
        int n2 = 0;
        for (int i = 0; i < 24; ++i) {
            if (!CollectionRuleR412.equipped(i)) continue;
            ++n2;
        }
        return n2 + BrolyZCard505.equipped();
    }

    public static synchronized boolean blockNewEquip(int n2, int n3) {
        if (n2 != 1) {
            return false;
        }
        int n4 = CollectionRuleR412.index(n3);
        if (n4 < 0) {
            return false;
        }
        try {
            if (CollectionFragmentSystem.level(n4) <= 0 || CollectionRuleR412.equipped(n4)) {
                return false;
            }
            if (CollectionRuleR412.equippedCount() < 5) {
                return false;
            }
            KKRBridge.msg("S\u1ed5 s\u01b0u t\u1ea7m ch\u1ec9 s\u1eed d\u1ee5ng t\u1ed1i \u0111a 5 th\u1ebb.");
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static boolean handleR412(int n2, int n3) {
        boolean bl2;
        if (CollectionRuleR412.blockNewEquip(n2, n3)) {
            return true;
        }
        try {
            Method method = oldHandle;
            if (method == null) {
                method = CollectionOffline.class.getDeclaredMethod("handle$rawR411", Integer.TYPE, Integer.TYPE);
                method.setAccessible(true);
                oldHandle = method;
            }
            bl2 = (Boolean)method.invoke(null, n2, n3);
        }
        catch (Throwable throwable) {
            return false;
        }
        CollectionRuleR412.afterToggle(n2, n3, bl2);
        return bl2;
    }

    private static void append(int n2) {
        if (n2 < 0 || n2 >= 25) {
            return;
        }
        CollectionRuleR412.remove(n2);
        if (size < 25) {
            CollectionRuleR412.order[CollectionRuleR412.size++] = n2;
        }
    }

    private static void remove(int n2) {
        for (int i = 0; i < size; ++i) {
            if (order[i] != n2) continue;
            System.arraycopy(order, i + 1, order, i, size - i - 1);
            --size;
            --i;
        }
    }

    private static void load() {
        String string;
        try {
            string = PlayerScope.key(AURA_KEY);
        }
        catch (Throwable throwable) {
            string = "collection_aura_last_equipped_v2_none";
        }
        if (string.equals(loadedScope)) {
            return;
        }
        loadedScope = string;
        size = 0;
        cachedSelected = -1;
        checkedAt = 0L;
        byte[] byArray = null;
        try {
            byArray = GiftCodeClaimStore.a(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (byArray != null && byArray.length > 0) {
            for (int i = 0; i < byArray.length && i < 25; ++i) {
                int n2 = byArray[i] & 0xFF;
                if (n2 >= 25) continue;
                CollectionRuleR412.append(n2);
            }
        } else {
            int n3;
            for (n3 = 0; n3 < 21; ++n3) {
                if (!CollectionRuleR412.equipped(n3)) continue;
                CollectionRuleR412.append(n3);
            }
            try {
                n3 = CollectionCardBonus.lastEquippedIndex();
                if (n3 >= 0 && n3 < 21 && CollectionRuleR412.equipped(n3)) {
                    CollectionRuleR412.append(n3);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            for (int i = 21; i < 25; ++i) {
                if (!CollectionRuleR412.equipped(i)) continue;
                CollectionRuleR412.append(i);
            }
        }
        BrolyZAura510.migrateIfMissing(order, size);
    }

    private static void save() {
        byte[] byArray = new byte[size];
        for (int i = 0; i < size; ++i) {
            byArray[i] = (byte)order[i];
        }
        try {
            GiftCodeClaimStore.a(loadedScope, byArray);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void afterToggle(int n2, int n3, boolean bl2) {
        if (n2 != 1 || !bl2) {
            return;
        }
        int n4 = CollectionRuleR412.index(n3);
        if (n4 < 0) {
            return;
        }
        CollectionRuleR412.load();
        if (CollectionRuleR412.equipped(n4)) {
            CollectionRuleR412.append(n4);
        } else {
            CollectionRuleR412.remove(n4);
        }
        CollectionRuleR412.save();
        checkedAt = 0L;
        cachedSelected = -1;
    }

    public static synchronized boolean isAuraSelected(int n2) {
        if (n2 < 0 || n2 >= 25) {
            return false;
        }
        CollectionRuleR412.load();
        long l2 = System.currentTimeMillis();
        if (checkedAt == 0L || l2 < checkedAt || l2 - checkedAt >= 80L) {
            checkedAt = l2;
            cachedSelected = -1;
            for (int i = size - 1; i >= 0; --i) {
                if (!CollectionRuleR412.equipped(order[i])) continue;
                cachedSelected = order[i];
                break;
            }
        }
        return cachedSelected == n2;
    }

    static {
        order = new int[25];
        cachedSelected = -1;
    }
}


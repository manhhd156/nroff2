/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.CollectionRuleR412;
import patch.GiftCodeClaimStore;
import patch.PlayerScope;
import patch.VegetaEgoCollectionBonus;

public final class EgoAuraGate {
    private static final String PRIORITY_KEY = "col_ego_aura_priority_v1";
    private static String lastScope = "";
    private static long checkAfter;
    private static boolean cached;
    private static int sessionPriority;
    private static String priorityScope;

    private EgoAuraGate() {
    }

    private static String scope() {
        return PlayerScope.id();
    }

    private static int preference(String string) {
        if (string != null && string.equals(priorityScope) && sessionPriority >= 0) {
            return sessionPriority;
        }
        byte[] byArray = GiftCodeClaimStore.a(PlayerScope.key(PRIORITY_KEY));
        int n2 = byArray != null && byArray.length > 0 && (byArray[0] == 0 || byArray[0] == 1) ? byArray[0] : -1;
        priorityScope = string;
        sessionPriority = n2;
        return n2;
    }

    private static void remember(int n2) {
        try {
            String string;
            priorityScope = string = EgoAuraGate.scope();
            sessionPriority = n2;
            GiftCodeClaimStore.a(PlayerScope.key(PRIORITY_KEY), new byte[]{(byte)n2});
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        checkAfter = 0L;
    }

    public static synchronized void onCollectionCardUsed() {
        EgoAuraGate.remember(0);
    }

    public static synchronized void invalidate() {
        try {
            EgoAuraGate.remember(VegetaEgoCollectionBonus.equipped() ? 1 : 0);
        }
        catch (Throwable throwable) {
            checkAfter = 0L;
        }
    }

    static {
        sessionPriority = -1;
        priorityScope = "";
    }

    public static synchronized boolean active() {
        return CollectionRuleR412.isAuraSelected(21);
    }
}


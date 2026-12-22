/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.bv_0;
import a.d_0;
import patch.CDRD;
import patch.PowerLimit;

public final class KaioLimitMenu {
    private static final int IDLE = 0;
    private static final int TARGET = 1;
    private static final int SELF_METHOD = 2;
    private static final int DISCIPLE_METHOD = 3;
    private static int state = 0;
    private static int kingState;

    private KaioLimitMenu() {
    }

    public static void reset() {
        kingState = 0;
        state = 0;
    }

    public static boolean handle(int n2, int n3, int n4) {
        if (n2 == 19 && (n3 == 141 || n3 == 45) && CDRD.handleNpcSelect(n2, n3, n4)) {
            return true;
        }
        if (n2 == 18 && n3 == 46 && CDRD.handleNpcSelect(n2, n3, n4)) {
            return true;
        }
        if (n2 == 20 && n3 == 48 && n4 == 4) {
            CDRD.openEntry();
            return true;
        }
        if (n2 == 42 && n3 == 43) {
            return KaioLimitMenu.handleKing(n4);
        }
        if (n2 != 43 || n3 != 50) {
            return false;
        }
        if (state == 1) {
            if (n4 == 0) {
                state = 2;
                KaioLimitMenu.showMethod(false);
                return true;
            }
            if (n4 == 1) {
                state = 3;
                KaioLimitMenu.showMethod(true);
                return true;
            }
            state = 0;
            return true;
        }
        if (state == 2) {
            state = 0;
            if (n4 == 0) {
                PowerLimit.start(false);
                return true;
            }
            if (n4 == 1) {
                PowerLimit.instant(false);
                return true;
            }
            return true;
        }
        if (state == 3) {
            state = 0;
            if (n4 == 0) {
                PowerLimit.start(true);
                return true;
            }
            if (n4 == 1) {
                PowerLimit.instant(true);
                return true;
            }
            return true;
        }
        if (n4 == 2) {
            state = 1;
            KaioLimitMenu.showTarget();
            return true;
        }
        if (n4 == 3) {
            state = 0;
            return true;
        }
        return false;
    }

    private static bv_0 npc() {
        return am.a((short)43);
    }

    private static void showTarget() {
        bv_0 bv_02 = KaioLimitMenu.npc();
        if (bv_02 == null) {
            state = 0;
            return;
        }
        String[] stringArray = new String[]{"B\u1ea3n th\u00e2n", "\u0110\u1ec7 t\u1eed"};
        am.a(stringArray, bv_02);
        d_0.a_d_0_a("Con mu\u1ed1n n\u00e2ng gi\u1edbi h\u1ea1n s\u1ee9c m\u1ea1nh cho b\u1ea3n th\u00e2n hay \u0111\u1ec7 t\u1eed?", 100000, bv_02);
    }

    private static void showMethod(boolean bl2) {
        bv_0 bv_02 = KaioLimitMenu.npc();
        if (bv_02 == null) {
            state = 0;
            return;
        }
        String[] stringArray = new String[]{"Ch\u1edd\n2h30", "N\u00e2ng ngay\n500tr v\u00e0ng"};
        am.a(stringArray, bv_02);
        if (bl2) {
            d_0.a_d_0_a("Ch\u1ecdn c\u00e1ch n\u00e2ng gi\u1edbi h\u1ea1n s\u1ee9c m\u1ea1nh cho \u0111\u1ec7 t\u1eed", 100000, bv_02);
        } else {
            d_0.a_d_0_a("Ch\u1ecdn c\u00e1ch n\u00e2ng gi\u1edbi h\u1ea1n s\u1ee9c m\u1ea1nh cho b\u1ea3n th\u00e2n", 100000, bv_02);
        }
    }

    private static bv_0 kingNpc() {
        return am.a((short)42);
    }

    private static void showKingTarget() {
        bv_0 bv_02 = KaioLimitMenu.kingNpc();
        if (bv_02 == null) {
            kingState = 0;
            return;
        }
        String[] stringArray = new String[]{"B\u1ea3n th\u00e2n", "\u0110\u1ec7 t\u1eed"};
        am.a(stringArray, bv_02);
        d_0.a_d_0_a("Con mu\u1ed1n n\u00e2ng gi\u1edbi h\u1ea1n s\u1ee9c m\u1ea1nh cho b\u1ea3n th\u00e2n hay \u0111\u1ec7 t\u1eed?", 100000, bv_02);
    }

    private static void showKingMethod(boolean bl2) {
        bv_0 bv_02 = KaioLimitMenu.kingNpc();
        if (bv_02 == null) {
            kingState = 0;
            return;
        }
        String[] stringArray = new String[]{"Ch\u1edd\n2h30", "N\u00e2ng ngay\n500tr v\u00e0ng"};
        am.a(stringArray, bv_02);
        d_0.a_d_0_a(bl2 ? "Ch\u1ecdn c\u00e1ch n\u00e2ng gi\u1edbi h\u1ea1n s\u1ee9c m\u1ea1nh cho \u0111\u1ec7 t\u1eed" : "Ch\u1ecdn c\u00e1ch n\u00e2ng gi\u1edbi h\u1ea1n s\u1ee9c m\u1ea1nh cho b\u1ea3n th\u00e2n", 100000, bv_02);
    }

    private static boolean handleKing(int n2) {
        if (kingState == 1) {
            if (n2 == 0) {
                kingState = 2;
                KaioLimitMenu.showKingMethod(false);
                return true;
            }
            if (n2 == 1) {
                kingState = 3;
                KaioLimitMenu.showKingMethod(true);
                return true;
            }
            kingState = 0;
            return true;
        }
        if (kingState == 2) {
            kingState = 0;
            if (n2 == 0) {
                return PowerLimit.onNpcSelect(42, 43, 0);
            }
            if (n2 == 1) {
                return PowerLimit.onNpcSelect(42, 43, 1);
            }
            return true;
        }
        if (kingState == 3) {
            kingState = 0;
            if (n2 == 0) {
                return PowerLimit.onNpcSelect(42, 43, 2);
            }
            if (n2 == 1) {
                return PowerLimit.onNpcSelect(42, 43, 3);
            }
            return true;
        }
        if (n2 == 0) {
            kingState = 1;
            KaioLimitMenu.showKingTarget();
            return true;
        }
        if (n2 == 1) {
            kingState = 0;
            return true;
        }
        return true;
    }
}


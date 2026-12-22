/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.O;
import a.a.w_0;

public final class ShopItemFactory {
    private ShopItemFactory() {
    }

    private static boolean isDestroyItem(int n2) {
        return n2 >= 650 && n2 <= 662;
    }

    private static int destroyBaseOption(int n2) {
        switch (n2) {
            case 650: 
            case 652: 
            case 654: {
                return 47;
            }
            case 651: 
            case 653: 
            case 655: {
                return 22;
            }
            case 656: {
                return 14;
            }
            case 657: 
            case 659: 
            case 661: {
                return 0;
            }
            case 658: 
            case 660: 
            case 662: {
                return 23;
            }
        }
        return -1;
    }

    private static int destroyBaseValue(int n2) {
        switch (n2) {
            case 650: {
                return 1600;
            }
            case 651: {
                return 104;
            }
            case 652: {
                return 1700;
            }
            case 653: {
                return 100;
            }
            case 654: {
                return 1800;
            }
            case 655: {
                return 96;
            }
            case 656: {
                return 16;
            }
            case 657: {
                return 8800;
            }
            case 658: {
                return 96;
            }
            case 659: {
                return 8600;
            }
            case 660: {
                return 100;
            }
            case 661: {
                return 9000;
            }
            case 662: {
                return 92;
            }
        }
        return 0;
    }

    private static w_0 buildDestroy(int n2, int n3, int n4, int n5) {
        w_0 w_02 = w_0.b(n2, n3, -1, 0);
        if (w_02 == null) {
            return null;
        }
        int n6 = ShopItemFactory.destroyBaseOption(n2);
        if (n6 >= 0) {
            w_02.v(n6, ShopItemFactory.destroyBaseValue(n2));
        }
        if (n4 >= 0) {
            w_02.v(n4, n5);
        }
        return w_02;
    }

    public static w_0 b(int n2, int n3, int n4, int n5) {
        if (ShopItemFactory.isDestroyItem(n2)) {
            return ShopItemFactory.buildDestroy(n2, n3, n4, n5);
        }
        w_0 w_02 = O.a(n2);
        if (w_02 == null) {
            return w_0.b(n2, n3, n4, n5);
        }
        w_02.xh = n3;
        if (n4 >= 0) {
            w_02.v(n4, n5);
        }
        return w_02;
    }
}


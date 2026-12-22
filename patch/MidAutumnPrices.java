/*
 * Decompiled with CFR 0.152.
 */
package patch;

public final class MidAutumnPrices {
    private MidAutumnPrices() {
    }

    public static int price(int n2, int n3) {
        switch (n2) {
            case 463: {
                return 699;
            }
            case 464: {
                return 1299;
            }
            case 1041: {
                return 1299;
            }
            case 1042: {
                return 1299;
            }
            case 1043: {
                return 1399;
            }
            case 1684: {
                return 1499;
            }
            case 1698: {
                return 1399;
            }
            case 1700: {
                return 1499;
            }
        }
        return n3;
    }

    public static String[] shopRow(int n2, int n3, int n4, int n5) {
        int n6 = MidAutumnPrices.price(n4, n5);
        return new String[]{Integer.toString(n2), Integer.toString(n3), Integer.toString(n4), "1", "1", "1", Integer.toString(n6), "0", "2099-12-31 23:59:59"};
    }
}


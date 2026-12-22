/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.MidAutumnCarrotShop;
import patch.MidAutumnCostumeRows;
import patch.MidAutumnPrices;

public final class MidAutumnShop {
    public static final int NPC_ID = 41;
    public static final int MAP_ID = 0;
    public static final int SHOP_CAKE = 38;
    public static final int SHOP_COSTUME = 39;
    public static final int TAB_CAKE = 65;
    public static final int TAB_COSTUME = 66;

    private MidAutumnShop() {
    }

    public static boolean handles(int n2, int n3) {
        return n2 == 41 && n3 == 0;
    }

    public static String text(int n2, int n3) {
        return MidAutumnShop.handles(n2, n3) ? "Ch\u00e0o m\u1eebng \u0111\u1ebfn Shop Trung Thu!" : "";
    }

    public static String[] labels(int n2, int n3) {
        if (!MidAutumnShop.handles(n2, n3)) {
            return new String[0];
        }
        return new String[]{"Shop B\u00e1nh\nTrung Thu", "Shop\nC\u1ea3i Trang", "\u0110\u00f3ng"};
    }

    public static int[] actions(int n2, int n3) {
        if (!MidAutumnShop.handles(n2, n3)) {
            return new int[0];
        }
        return new int[]{1, 1, 0};
    }

    public static int[] data(int n2, int n3) {
        if (!MidAutumnShop.handles(n2, n3)) {
            return new int[0];
        }
        return new int[]{38, 39, 0};
    }

    public static void patchNpcTemplates(String[][] stringArray) {
        if (stringArray == null) {
            return;
        }
        for (int i = 0; i < stringArray.length; ++i) {
            String[] stringArray2 = stringArray[i];
            if (stringArray2 == null || stringArray2.length < 6 || !"41".equals(stringArray2[0])) continue;
            stringArray2[1] = "Shop Trung Thu";
            stringArray2[2] = "120";
            stringArray2[3] = "121";
            stringArray2[4] = "122";
            return;
        }
    }

    public static void patchMaps(String[][] stringArray) {
        if (stringArray == null) {
            return;
        }
        for (int i = 0; i < stringArray.length; ++i) {
            String[] stringArray2 = stringArray[i];
            if (stringArray2 == null || stringArray2.length <= 12 || !"0".equals(stringArray2[0])) continue;
            String string = stringArray2[12];
            if (string == null || string.length() < 2) {
                string = "[]";
            }
            if (string.indexOf("[41,") >= 0) {
                return;
            }
            if (string.endsWith("]")) {
                stringArray2[12] = "[]".equals(string) ? "[[41,409,432]]" : string.substring(0, string.length() - 1) + ",[41,409,432]]";
            }
            return;
        }
    }

    public static String[][] extendT(String[][] stringArray) {
        if (MidAutumnShop.hasId(stringArray, 38) || MidAutumnShop.hasId(stringArray, 39)) {
            return stringArray;
        }
        String[][] stringArray2 = MidAutumnShop.copyExtend(stringArray, 2);
        int n2 = stringArray == null ? 0 : stringArray.length;
        stringArray2[n2] = new String[]{"38", "41", "TRUNG_THU_BANH", "0"};
        stringArray2[n2 + 1] = new String[]{"39", "41", "TRUNG_THU_CAI_TRANG", "0"};
        return stringArray2;
    }

    public static String[][] extendX(String[][] stringArray) {
        if (MidAutumnShop.hasId(stringArray, 65) || MidAutumnShop.hasId(stringArray, 66)) {
            return stringArray;
        }
        String[][] stringArray2 = MidAutumnShop.copyExtend(stringArray, 2);
        int n2 = stringArray == null ? 0 : stringArray.length;
        stringArray2[n2] = new String[]{"65", "38", "B\u00e1nh<>Trung Thu"};
        stringArray2[n2 + 1] = new String[]{"66", "39", "C\u1ea3i<>Trang"};
        return stringArray2;
    }

    public static String[][] extendW(String[][] stringArray) {
        MidAutumnCarrotShop.patchShopRows(stringArray);
        MidAutumnShop.patchCostumeRows(stringArray);
        if (MidAutumnShop.hasId(stringArray, 1203)) {
            return stringArray;
        }
        int[] nArray = new int[]{465, 466, 472, 473, 1306, 1307, 1308, 1313, 1316, 1317, 1701};
        int[] nArray2 = new int[]{463, 464, 1041, 1042, 1043, 1684, 1698, 1700};
        String[][] stringArray2 = MidAutumnShop.copyExtend(stringArray, nArray.length + nArray2.length);
        int n2 = stringArray == null ? 0 : stringArray.length;
        int n3 = 1203;
        for (int n4 : nArray) {
            stringArray2[n2++] = MidAutumnShop.shopRow(n3++, 65, n4, MidAutumnCarrotShop.price(n4));
        }
        for (int n4 : nArray2) {
            stringArray2[n2++] = MidAutumnShop.shopRow(n3++, 66, n4, n4 == 464 ? 3000 : 299);
        }
        return stringArray2;
    }

    private static void patchCostumeRows(String[][] stringArray) {
        MidAutumnCostumeRows.patch(stringArray);
    }

    private static String[] shopRow(int n2, int n3, int n4, int n5) {
        return MidAutumnPrices.shopRow(n2, n3, n4, n5);
    }

    private static boolean hasId(String[][] stringArray, int n2) {
        if (stringArray == null) {
            return false;
        }
        String string = Integer.toString(n2);
        for (String[] stringArray2 : stringArray) {
            if (stringArray2 == null || stringArray2.length <= 0 || !string.equals(stringArray2[0])) continue;
            return true;
        }
        return false;
    }

    private static String[][] copyExtend(String[][] stringArray, int n2) {
        int n3 = stringArray == null ? 0 : stringArray.length;
        String[][] stringArray2 = new String[n3 + n2][];
        if (n3 > 0) {
            System.arraycopy(stringArray, 0, stringArray2, 0, n3);
        }
        return stringArray2;
    }
}


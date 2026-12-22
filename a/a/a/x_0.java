/*
 * Decompiled with CFR 0.152.
 */
package a.a.a;

import patch.DebugCatalog;
import patch.MidAutumnShop;

/*
 * Renamed from a.a.a.X
 */
public final class x_0 {
    public static final String[] aF = new String[]{"id", "shop_id", "NAME"};
    public static final String[][] u;
    public static final int Ak;

    static {
        String[][] stringArray = u = new String[][]{{"1", "1", "\u00c1o<>Qu\u1ea7n"}, {"2", "1", "Ph\u1ee5<>ki\u1ec7n"}, {"3", "1", "\u0110\u1eb7c<>bi\u1ec7t"}, {"4", "2", "\u00c1o<>Qu\u1ea7n"}, {"5", "2", "Ph\u1ee5<>ki\u1ec7n"}, {"6", "2", "\u0110\u1eb7c<>bi\u1ec7t"}, {"7", "3", "\u00c1o<>Qu\u1ea7n"}, {"8", "3", "Ph\u1ee5<>ki\u1ec7n"}, {"9", "3", "\u0110\u1eb7c<>bi\u1ec7t"}, {"10", "4", "S\u00e1ch<>V\u00f5"}, {"11", "4", "S\u00e1ch<>Ch\u01b0\u1edfng"}, {"12", "4", "S\u00e1ch<>\u0110\u1eb7c bi\u1ec7t"}, {"13", "5", "Ti\u1ec7m<>H\u1edbt t\u00f3c"}, {"14", "6", "B\u00f9a<>1 gi\u1edd"}, {"15", "7", "B\u00f9a<>8 gi\u1edd"}, {"16", "8", "B\u00f9a<>1 th\u00e1ng"}, {"17", "9", "C\u1eeda<>H\u00e0ng"}, {"18", "9", "C\u1ea3i<>Trang"}, {"19", "4", "Ph\u1ee5 ki\u1ec7n"}, {"20", "10", "C\u1eeda<>H\u00e0ng"}, {"21", "11", "Tr\u00e1i \u0110\u1ea5t"}, {"22", "11", "Nam\u1ebfc"}, {"23", "11", "Xay da"}, {"29", "12", "C\u1eeda <> H\u00e0ng"}, {"30", "21", "C\u1eeda h\u00e0ng<>EVENT"}, {"31", "15", "C\u1eeda h\u00e0ng"}, {"32", "16", "C\u1eeda h\u00e0ng"}, {"33", "17", "C\u1ee7a H\u00e0ng<>T\u01b0\u01a1ng Lai"}, {"34", "9", "H\u1ed7<>Tr\u1ee3"}, {"35", "13", "Ng\u1ecdc"}, {"36", "13", "V\u00e0ng"}, {"37", "20", "C\u1eeda<>h\u00e0ng"}, {"38", "21", "\u0110i\u1ec3m<>S\u1ef1 Ki\u1ec7n"}, {"39", "14", "C\u1eeda<>h\u00e0ng"}, {"40", "21", "V\u1eadt Ph\u1ea9m<>\u0110eo L\u01b0ng"}, {"41", "25", "S\u00e1ch<>V\u00f5"}, {"42", "25", "S\u00e1ch<>Ch\u01b0\u1edfng"}, {"43", "25", "S\u00e1ch<>\u0110\u1eb7c bi\u1ec7t"}, {"44", "26", "Danh<>Hi\u1ec7u"}, {"45", "26", "S\u1edf H\u1eefu<>"}, {"46", "22", "C\u1eeda <> H\u00e0ng"}, {"47", "23", "Ng\u1ecdc"}, {"48", "23", "V\u00e0ng"}, {"49", "29", "\u0110\u1ed5i Th\u01b0\u1edfng"}, {"50", "30", "Gi\u1ea3m gi\u00e1<>80%"}, {"51", "29", "Event"}, {"52", "31", "C\u1ea3i trang"}, {"53", "31", "Deo L\u01b0ng"}, {"54", "31", "V\u00e1n bay"}, {"55", "31", "Pet"}, {"56", "31", "glt"}, {"57", "32", "\u0110\u1ed5i<>Skill \u0110\u1ec7"}, {"58", "33", "Shop<>s\u1ef1 ki\u1ec7n"}, {"59", "34", "\u0110\u1ed5i<>th\u01b0\u1edfng"}, {"60", "35", "C\u1eeba H\u00e0ng<>Item"}, {"61", "35", "C\u1ee7a H\u00e0ng<>Pet"}, {"62", "35", "C\u1eeda H\u00e0ng<>V\u00e1n Bay"}, {"63", "36", "\u0110\u1ed5i<>Th\u01b0\u1edfng"}};
        String[][] stringArrayArray = new String[stringArray.length + 1][];
        System.arraycopy(stringArray, 0, stringArrayArray, 0, stringArray.length);
        String[] stringArray2 = new String[]{"64", "37", "C\u1eeda H\u00e0ng<>Thu\u1ed1c m\u1ee1"};
        stringArrayArray[stringArray.length] = stringArray2;
        u = stringArrayArray;
        Ak = u.length;
        u = DebugCatalog.tabs(u);
        Ak = u.length;
        u = MidAutumnShop.extendX(u);
        Ak = u.length;
    }

    private x_0() {
    }
}


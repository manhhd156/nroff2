/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import patch.GokuMuiCatalog;
import patch.GokuUiSignCatalog;

public final class GoldenCrystalCatalog {
    public static final String[][] u = GoldenCrystalCatalog.build();

    private GoldenCrystalCatalog() {
    }

    private static String[][] build() {
        try {
            Class<?> clazz = Class.forName("a.a.a.u");
            Field field = clazz.getField("u");
            String[][] stringArray = (String[][])field.get(null);
            String[][] stringArray2 = new String[stringArray.length + 4][];
            System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
            stringArray2[stringArray.length] = new String[]{"2082", "30", "3", "Sao pha l\u00ea \u00e1nh kim", "V\u00e0ng r\u01a1i 10%-25%", "0", "17499", "-1", "0", "0", "0", "0", "-1", "-1", "-1"};
            stringArray2[stringArray.length + 1] = new String[]{"2144", "5", "3", "C\u1ea3i trang Gohan Beast", "C\u1ea3i trang Gohan Beast.", "0", "15283", "1697", "0", "0", "0", "0", "1697", "1700", "1701"};
            stringArray2[stringArray.length + 2] = new String[]{"2146", "5", "3", "C\u1ea3i trang Vegeta Ego", "C\u1ea3i trang Vegeta Ego.", "0", "17289", "2102", "0", "0", "0", "0", "2102", "2103", "2104"};
            stringArray2[stringArray.length + 3] = new String[]{"2147", "30", "3", "M\u1ea3nh s\u01b0u t\u1ea7m Vegeta Ultra Ego", "M\u1ea3nh s\u01b0u t\u1ea7m d\u00f9ng \u0111\u1ec3 m\u1edf kh\u00f3a th\u1ebb Vegeta Ultra Ego trong S\u1ed5 s\u01b0u t\u1ea7m.", "0", "17501", "-1", "0", "0", "0", "0", "-1", "-1", "-1"};
            return GokuMuiCatalog.append(GokuUiSignCatalog.append(stringArray2));
        }
        catch (Throwable throwable) {
            return new String[0][];
        }
    }
}


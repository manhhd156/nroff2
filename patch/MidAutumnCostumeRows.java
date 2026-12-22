/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.MidAutumnPrices;

public final class MidAutumnCostumeRows {
    private MidAutumnCostumeRows() {
    }

    public static void patch(String[][] stringArray) {
        if (stringArray == null) {
            return;
        }
        for (int i = 0; i < stringArray.length; ++i) {
            String[] stringArray2 = stringArray[i];
            if (stringArray2 == null || stringArray2.length < 7) continue;
            try {
                int n2 = Integer.parseInt(stringArray2[0]);
                int n3 = Integer.parseInt(stringArray2[2]);
                if (!"66".equals(stringArray2[1]) && (n2 < 1214 || n2 > 1221)) continue;
                int n4 = n3;
                switch (n2) {
                    case 1214: {
                        n4 = 463;
                        break;
                    }
                    case 1215: {
                        n4 = 464;
                        break;
                    }
                    case 1216: {
                        n4 = 1041;
                        break;
                    }
                    case 1217: {
                        n4 = 1042;
                        break;
                    }
                    case 1218: {
                        n4 = 1043;
                        break;
                    }
                    case 1219: {
                        n4 = 1684;
                        break;
                    }
                    case 1220: {
                        n4 = 1698;
                        break;
                    }
                    case 1221: {
                        n4 = 1700;
                        break;
                    }
                }
                int n5 = MidAutumnPrices.price(n4, -1);
                if (n5 < 0) continue;
                stringArray2[1] = "66";
                stringArray2[2] = Integer.toString(n4);
                stringArray2[5] = "1";
                stringArray2[6] = Integer.toString(n5);
                continue;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }
}


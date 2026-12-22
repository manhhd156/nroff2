/*
 * Decompiled with CFR 0.152.
 */
package patch;

public final class MidAutumnOption {
    private MidAutumnOption() {
    }

    public static void arraycopy(Object object, int n2, Object object2, int n3, int n4) {
        System.arraycopy(object, n2, object2, n3, n4);
        if (!(object2 instanceof String[][])) {
            return;
        }
        String[][] stringArray = (String[][])object2;
        if (stringArray.length > 268) {
            stringArray[268] = new String[]{"268", "C\u00e1c v\u1eadt ph\u1ea9m qu\u00e1 gi\u1edd ng\u1eabu nhi\u00ean"};
        }
        if (stringArray.length > 269) {
            stringArray[269] = new String[]{"269", "c\u00e1c trang b\u1ecb \u0111eo l\u01b0ng qu\u00e1 gi\u1edd"};
        }
        if (stringArray.length > 270) {
            stringArray[270] = new String[]{"270", "C\u00e1c c\u1ea3i trang qu\u00e1 gi\u1edd ng\u1eabu nhi\u00ean"};
        }
        if (stringArray.length > 271) {
            stringArray[271] = new String[]{"271", "Ng\u1eabu +#% gi\u1ea3m s\u00e1t th\u01b0\u01a1ng cho ng\u01b0\u1eddi xung quanh"};
        }
        if (stringArray.length > 272) {
            stringArray[272] = new String[]{"272", "$[2] +75% KI"};
        }
        if (stringArray.length > 273) {
            stringArray[273] = new String[]{"273", "$[4] +100% KI"};
        }
        if (stringArray.length > 274) {
            stringArray[274] = new String[]{"274", "$[2] +35% s\u00e1t th\u01b0\u01a1ng \u0111\u1ea5m Galick, +10% n\u00e9 \u0111\u00f2n"};
        }
        if (stringArray.length > 275) {
            stringArray[275] = new String[]{"275", "$[4] +70% s\u00e1t th\u01b0\u01a1ng \u0111\u1ea5m Galick, +20% n\u00e9 \u0111\u00f2n"};
        }
    }
}


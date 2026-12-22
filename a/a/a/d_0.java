/*
 * Decompiled with CFR 0.152.
 */
package a.a.a;

/*
 * Renamed from a.a.a.d
 */
public final class d_0 {
    private d_0() {
    }

    public static int b(String string, int n2) {
        if (string == null) {
            return n2;
        }
        try {
            return Integer.parseInt(string.trim());
        }
        catch (Exception exception) {
            return n2;
        }
    }

    public static boolean e(String string) {
        if (string == null) {
            return false;
        }
        return "1".equals(string.trim()) || "true".equalsIgnoreCase(string.trim());
    }

    public static String a(String[][] stringArray, int n2, int n3) {
        if (stringArray == null) {
            return null;
        }
        int n4 = 0;
        while (n4 < stringArray.length) {
            if (stringArray[n4] != null && stringArray[n4].length > 0 && d_0.b(stringArray[n4][0], -1) == n2) {
                return stringArray[n4].length > n3 ? stringArray[n4][n3] : null;
            }
            ++n4;
        }
        return null;
    }

    public static String[] a(String[][] stringArray, int n2) {
        if (stringArray == null) {
            return null;
        }
        int n3 = 0;
        while (n3 < stringArray.length) {
            if (stringArray[n3] != null && stringArray[n3].length > 0 && d_0.b(stringArray[n3][0], -1) == n2) {
                return stringArray[n3];
            }
            ++n3;
        }
        return null;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package a.a.a;

import a.a.a.d_0;
import a.a.a.h_0;

/*
 * Renamed from a.a.a.g
 */
public final class g_0 {
    private g_0() {
    }

    public static String[] e(int n2) {
        String[][][] stringArray = h_0.b;
        int n3 = 0;
        while (n3 < stringArray.length) {
            String[] stringArray2 = d_0.a(stringArray[n3], n2);
            if (stringArray2 != null) {
                return stringArray2;
            }
            ++n3;
        }
        return null;
    }
}


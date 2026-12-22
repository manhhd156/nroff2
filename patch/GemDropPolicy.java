/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.h_0;
import a.ba;

public final class GemDropPolicy {
    public static int roll(int n2) {
        int n3 = ba.pU;
        int n4 = (n3 - 53 | 62 - n3) >>> 31;
        int n5 = (n3 - 135 | 138 - n3) >>> 31;
        int n6 = 1 - n4 | 1 - n5;
        return h_0.w(n2) * (1 - n6);
    }

    public static int qty() {
        int n2 = ba.pU;
        int n3 = (n2 - 53 | 62 - n2) >>> 31;
        int n4 = (n2 - 135 | 138 - n2) >>> 31;
        int n5 = 1 - n3 | 1 - n4;
        int n6 = h_0.w(100);
        int n7 = 1 + n6 * n6 / 3000;
        int n8 = h_0.w(100);
        int n9 = n8 - 50 >>> 31;
        int n10 = 1 - n5 + n5 * n9;
        return 10 * n5 + n7 * n10;
    }
}


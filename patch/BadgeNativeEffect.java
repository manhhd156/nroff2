/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.D;
import a.c_0;
import a.l_0;

public final class BadgeNativeEffect {
    private static int currentEffect = -1;
    private static c_0 currentChar;
    private static D current;

    private BadgeNativeEffect() {
    }

    private static boolean nativeSupported(int n2) {
        if (n2 == 229) {
            return true;
        }
        switch (n2) {
            case 218: 
            case 219: 
            case 220: 
            case 221: 
            case 222: 
            case 223: 
            case 224: 
            case 225: 
            case 226: 
            case 228: 
            case 240: 
            case 242: 
            case 243: 
            case 247: 
            case 253: 
            case 256: {
                return true;
            }
        }
        return false;
    }

    private static void clear() {
        try {
            if (current != null && l_0.v != null) {
                l_0.v.a(current);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        current = null;
        currentChar = null;
        currentEffect = -1;
    }

    public static void sync(int n2, c_0 c_02) {
        try {
            if (c_02 == null || !BadgeNativeEffect.nativeSupported(n2)) {
                BadgeNativeEffect.clear();
                return;
            }
            if (current != null && currentEffect == n2 && currentChar == c_02) {
                try {
                    BadgeNativeEffect.current.eN = -1;
                    if (l_0.v != null && l_0.v.contains(current)) {
                        return;
                    }
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            BadgeNativeEffect.clear();
            D d2 = new D(n2, c_02, 2, -1, 10, 1);
            d2.eB = 5;
            d2.eN = -1;
            l_0.b(d2);
            current = d2;
            currentChar = c_02;
            currentEffect = n2;
        }
        catch (Throwable throwable) {
            BadgeNativeEffect.clear();
        }
    }

    public static void clearIfNeeded() {
        BadgeNativeEffect.clear();
    }
}


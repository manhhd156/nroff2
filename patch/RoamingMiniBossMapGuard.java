/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import patch.DH23Access;
import patch.OfflineZone;

public final class RoamingMiniBossMapGuard {
    private RoamingMiniBossMapGuard() {
    }

    public static boolean isForbiddenMap(int n2) {
        switch (n2) {
            case 21: 
            case 22: 
            case 23: 
            case 45: 
            case 46: 
            case 47: 
            case 48: 
            case 50: 
            case 102: 
            case 111: 
            case 116: 
            case 154: 
            case 155: 
            case 160: 
            case 161: 
            case 162: 
            case 163: {
                return true;
            }
        }
        return false;
    }

    public static int guardedRoll(int n2) {
        int n3;
        int n4;
        try {
            n4 = ba.pU;
            if (n4 < 0) {
                n4 = OfflineZone.currentMap();
            }
        }
        catch (Throwable throwable) {
            try {
                n4 = OfflineZone.currentMap();
            }
            catch (Throwable throwable2) {
                n4 = -1;
            }
        }
        if (RoamingMiniBossMapGuard.isForbiddenMap(n4)) {
            return n2;
        }
        if (n2 <= 1) {
            return 0;
        }
        try {
            n3 = DH23Access.random(n2);
        }
        catch (Throwable throwable) {
            n3 = 0;
        }
        if (n3 == Integer.MIN_VALUE) {
            n3 = 0;
        }
        if (n3 < 0) {
            n3 = -n3;
        }
        return n3 % n2;
    }
}


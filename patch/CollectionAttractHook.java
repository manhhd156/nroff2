/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.GroundAttract;

public final class CollectionAttractHook {
    private CollectionAttractHook() {
    }

    private static boolean isCollectionFragment(int n2) {
        if (n2 == 1229 || n2 == 1281 || n2 == 2100) {
            return true;
        }
        if (n2 >= 828 && n2 <= 842) {
            return true;
        }
        switch (n2) {
            case 859: 
            case 956: 
            case 1204: 
            case 1791: 
            case 1792: 
            case 1793: {
                return true;
            }
        }
        return false;
    }

    public static int onDrop(int n2, int n3) {
        if (n3 >= 0 && CollectionAttractHook.isCollectionFragment(n2)) {
            return GroundAttract.cdrd(n3);
        }
        return n3;
    }
}


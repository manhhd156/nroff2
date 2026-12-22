/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.m;
import patch.BGAccess;
import patch.SecretSkillScrollDrop;

public final class CollectionFragmentDrop {
    private CollectionFragmentDrop() {
    }

    private static int fragmentForMob(int n2) {
        switch (n2) {
            case 1: {
                return 828;
            }
            case 2: {
                return 829;
            }
            case 3: {
                return 830;
            }
            case 4: {
                return 831;
            }
            case 5: {
                return 832;
            }
            case 6: {
                return 833;
            }
            case 7: {
                return 834;
            }
            case 8: {
                return 835;
            }
            case 9: {
                return 836;
            }
            case 34: {
                return 837;
            }
            case 35: {
                return 838;
            }
            case 36: {
                return 839;
            }
        }
        return -1;
    }

    public static void onMobDefeated(m m2) {
        int n2;
        if (m2 == null) {
            return;
        }
        try {
            SecretSkillScrollDrop.onMobDefeated(m2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (ba.pU == 160 && BGAccess.random(100) < 5) {
            BGAccess.drop5(m2, 1281, 1, -1, 0);
        }
        if ((n2 = CollectionFragmentDrop.fragmentForMob(m2.cG)) < 0 || BGAccess.random(100) >= 5) {
            return;
        }
        BGAccess.drop5(m2, n2, 1, -1, 0);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.e_0;
import java.util.Random;
import patch.GodWheelFix;
import patch.RubyCurrency;

public final class GodWheelCapsule {
    private static final Random RNG = new Random();

    private GodWheelCapsule() {
    }

    private static int goldQty() {
        return RNG.nextInt(40001) + 10000;
    }

    public static boolean isGoldType(int n2) {
        return n2 >= 188 && n2 <= 190;
    }

    public static boolean chargeCapsule(int n2) {
        H h = RubyCurrency.player();
        if (h != null && n2 > 0) {
            int n3 = n2 * 100;
            if (h.xw < n3) {
                e_0.B("Kh\u00f4ng \u0111\u1ee7 H\u1ed3ng ng\u1ecdc. C\u1ea7n 100 H\u1ed3ng ng\u1ecdc cho m\u1ed7i vi\u00ean Ng\u1ecdc R\u1ed3ng.");
                return false;
            }
            h.xw -= n3;
            RubyCurrency.commitObject(h);
            return true;
        }
        return false;
    }

    public static int[] rollOne(int n2) {
        int n3;
        int n4;
        if (n2 != 3) {
            int[] nArray = GodWheelFix.rollOne(n2);
            if (nArray != null && nArray.length >= 2 && GodWheelCapsule.isGoldType(nArray[0])) {
                nArray[1] = GodWheelCapsule.goldQty();
            }
            return nArray;
        }
        int n5 = RNG.nextInt(10000);
        if (n5 < 500) {
            n4 = 380;
            n3 = 1;
        } else if (n5 < 600) {
            n4 = 194;
            n3 = 1;
        } else if (n5 < 2600) {
            n4 = 193;
            n3 = 1;
        } else if (n5 < 2900) {
            n4 = 1634;
            n3 = 1;
        } else if (n5 < 3200) {
            n4 = 1656;
            n3 = 1;
        } else if (n5 < 3210) {
            n4 = 1655;
            n3 = 1;
        } else if (n5 < 3211) {
            n4 = 2000;
            n3 = 1;
        } else {
            n4 = RNG.nextInt(8);
            if (n4 == 0) {
                n4 = 188 + RNG.nextInt(3);
                n3 = GodWheelCapsule.goldQty();
            } else {
                n4 = 440 + n4;
                n3 = 1;
            }
        }
        return new int[]{n4, n3};
    }

    public static boolean addInv(H h, int n2, int n3) {
        if (n3 <= 0) {
            return true;
        }
        if (h != null) {
            if (GodWheelCapsule.isGoldType(n2)) {
                h.bS += (long)n3;
                return true;
            }
            return GodWheelFix.addInv(h, n2, n3);
        }
        return false;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.e_0;
import a.a.w_0;
import a.a.x;
import java.util.Random;

public final class MidAutumnSpecialBox {
    private static final int BOX_ID = 1701;
    private static final int[] COSTUME_POOL = new int[]{1442, 1553, 1587, 1590, 1595, 1693, 1741, 1742, 1743, 1744, 1745, 1746};
    private static final Random RNG = new Random();

    private MidAutumnSpecialBox() {
    }

    public static boolean use(Object object, Object object2) {
        if (!(object2 instanceof w_0)) {
            return false;
        }
        w_0 w_02 = (w_0)object2;
        if (w_02.cG != 1701) {
            return false;
        }
        if (!(object instanceof H)) {
            return true;
        }
        H h = (H)object;
        if (w_02.xh <= 0) {
            return true;
        }
        int n2 = MidAutumnSpecialBox.freeSlots(h) + (w_02.xh == 1 ? 1 : 0);
        if (n2 < 1) {
            e_0.B("H\u00e0nh trang kh\u00f4ng \u0111\u1ee7 ch\u1ed7 tr\u1ed1ng \u0111\u1ec3 nh\u1eadn c\u1ea3i trang");
            return true;
        }
        int n3 = COSTUME_POOL[RNG.nextInt(COSTUME_POOL.length)];
        w_0 w_03 = MidAutumnSpecialBox.makeReward(n3);
        if (w_02.xh <= 1) {
            w_02.clear();
        } else {
            --w_02.xh;
        }
        if (!MidAutumnSpecialBox.insert(h, w_03)) {
            e_0.B("Kh\u00f4ng th\u1ec3 th\u00eam c\u1ea3i trang v\u00e0o h\u00e0nh trang");
            x.b(h, false);
            return true;
        }
        x.b(h, false);
        e_0.B("B\u1ea1n nh\u1eadn \u0111\u01b0\u1ee3c " + MidAutumnSpecialBox.name(n3));
        return true;
    }

    private static w_0 makeReward(int n2) {
        w_0 w_02 = w_0.b(n2, 1, -1, 0);
        MidAutumnSpecialBox.upsertOption(w_02, 147, MidAutumnSpecialBox.randomInclusive(20, 30));
        MidAutumnSpecialBox.upsertOption(w_02, 77, MidAutumnSpecialBox.randomInclusive(20, 30));
        MidAutumnSpecialBox.upsertOption(w_02, 103, MidAutumnSpecialBox.randomInclusive(20, 30));
        MidAutumnSpecialBox.upsertOption(w_02, 101, MidAutumnSpecialBox.randomInclusive(1, 100));
        MidAutumnSpecialBox.upsertOption(w_02, 266, MidAutumnSpecialBox.randomInclusive(5, 10));
        return w_02;
    }

    private static int randomInclusive(int n2, int n3) {
        return n2 + RNG.nextInt(n3 - n2 + 1);
    }

    private static int freeSlots(H h) {
        if (h == null || h.e == null) {
            return 0;
        }
        int n2 = 0;
        for (int i = 0; i < h.e.length; ++i) {
            w_0 w_02 = h.e[i];
            if (w_02 != null && !w_02.av()) continue;
            ++n2;
        }
        return n2;
    }

    private static boolean insert(H h, w_0 w_02) {
        if (h == null || h.e == null || w_02 == null) {
            return false;
        }
        for (int i = 0; i < h.e.length; ++i) {
            w_0 w_03 = h.e[i];
            if (w_03 != null && !w_03.av()) continue;
            h.e[i] = w_02;
            return true;
        }
        return false;
    }

    private static String name(int n2) {
        switch (n2) {
            case 1442: {
                return "C\u1ea3i trang Super Xayda God";
            }
            case 1553: {
                return "CT Goku SSJ4";
            }
            case 1587: {
                return "CT Goku SSJ3";
            }
            case 1590: {
                return "CT Goku SSJ Blue";
            }
            case 1593: {
                return "CT Goku SSJ God";
            }
            case 1595: {
                return "CT Goku SSJ2";
            }
            case 1693: {
                return "CT Ca\u0111\u00edc SSJ4";
            }
            case 1741: {
                return "CT Ca\u0111\u00edc";
            }
            case 1742: {
                return "CT Ca\u0111\u00edc SSJ";
            }
            case 1743: {
                return "CT Ca\u0111\u00edc SSJ2";
            }
            case 1744: {
                return "CT Ca\u0111\u00edc SSJ2 M";
            }
            case 1745: {
                return "CT Ca\u0111\u00edc SSJ3";
            }
            case 1746: {
                return "CT Ca\u0111\u00edc SSJ Blue";
            }
        }
        return "c\u1ea3i trang #" + n2;
    }

    private static void upsertOption(w_0 w_02, int n2, int n3) {
        int n4;
        if (w_02 == null) {
            return;
        }
        int n5 = w_02.xk;
        if (n5 < 0) {
            n5 = 0;
        }
        if (n5 > (n4 = w_02.cE.length)) {
            n5 = n4;
        }
        int n6 = 0;
        while (n6 < n5) {
            if (w_02.cE[n6] == n2) {
                w_02.cF[n6] = n3;
                if (n6 == 0) {
                    w_02.xi = n2;
                    w_02.xj = n3;
                }
                return;
            }
            ++n6;
        }
        w_02.v(n2, n3);
    }
}


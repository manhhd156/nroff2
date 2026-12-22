/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.r_0;
import a.a.w_0;
import a.a.x;

public final class WMBridge {
    private WMBridge() {
    }

    public static int itemId(Object object) {
        if (object != null) {
            return ((w_0)object).cG;
        }
        return -1;
    }

    public static int countItem(Object object, int n2) {
        if (object != null) {
            H h = (H)object;
            if (h.e != null) {
                int n3 = 0;
                for (int i = 0; i < h.e.length; ++i) {
                    w_0 w_02 = h.e[i];
                    if (w_02 == null || w_02.av() || w_02.cG != n2 || w_02.xh <= 0) continue;
                    n3 += w_02.xh;
                }
                return n3;
            }
        }
        return 0;
    }

    public static boolean consumeItem(Object object, int n2, int n3) {
        if (n3 <= 0 || WMBridge.countItem(object, n2) < n3) {
            return false;
        }
        H h = (H)object;
        for (int i = 0; i < h.e.length && n3 > 0; ++i) {
            w_0 w_02 = h.e[i];
            if (w_02 == null || w_02.av() || w_02.cG != n2 || w_02.xh <= 0) continue;
            int n4 = w_02.xh < n3 ? w_02.xh : n3;
            w_02.xh -= n4;
            n3 -= n4;
            if (w_02.xh > 0) continue;
            w_02.clear();
        }
        return n3 == 0;
    }

    public static boolean canAddItem(Object object) {
        if (object != null) {
            H h = (H)object;
            if (h.e != null) {
                for (int i = 0; i < h.e.length; ++i) {
                    w_0 w_02 = h.e[i];
                    if (w_02 != null && !w_02.av()) continue;
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean addSimpleItem(Object object, int n2, int n3) {
        w_0 w_02;
        int n4;
        if (object == null || n3 <= 0) {
            return false;
        }
        H h = (H)object;
        if (h.e == null) {
            return false;
        }
        for (n4 = 0; n4 < h.e.length; ++n4) {
            w_02 = h.e[n4];
            if (w_02 == null || w_02.av() || w_02.cG != n2) continue;
            w_02.xh += n3;
            return true;
        }
        for (n4 = 0; n4 < h.e.length; ++n4) {
            w_02 = h.e[n4];
            if (w_02 != null && !w_02.av()) continue;
            h.e[n4] = w_0.b(n2, n3, -1, 0);
            return true;
        }
        return false;
    }

    public static boolean addCostumeReward(Object object, int n2, int n3, int n4, int n5, int n6) {
        if (object == null) {
            return false;
        }
        H h = (H)object;
        if (h.e == null) {
            return false;
        }
        for (int i = 0; i < h.e.length; ++i) {
            w_0 w_02 = h.e[i];
            if (w_02 != null && !w_02.av()) continue;
            w_0 w_03 = w_0.b(n2, 1, -1, 0);
            if (w_03 == null) {
                return false;
            }
            w_03.v(147, n3);
            w_03.v(103, n4);
            w_03.v(77, n5);
            w_03.v(88, n6);
            w_03.v(106, 0);
            h.e[i] = w_03;
            return true;
        }
        return false;
    }

    public static boolean normalizeLetterStacks(Object object) {
        if (object == null) {
            return false;
        }
        H h = (H)object;
        if (h.e == null) {
            return false;
        }
        boolean bl2 = false;
        for (int i = 537; i <= 540; ++i) {
            int n2;
            int n3 = -1;
            int n4 = 0;
            long l2 = 0L;
            for (n2 = 0; n2 < h.e.length; ++n2) {
                w_0 w_02 = h.e[n2];
                if (w_02 == null || w_02.av() || w_02.cG != i || w_02.xh <= 0) continue;
                if (n3 < 0) {
                    n3 = n2;
                }
                ++n4;
                l2 += (long)w_02.xh;
            }
            if (n4 <= true || n3 < 0) continue;
            n2 = l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
            for (int j = 0; j < h.e.length; ++j) {
                w_0 w_03 = h.e[j];
                if (w_03 == null || w_03.av() || w_03.cG != i) continue;
                w_03.clear();
            }
            h.e[n3] = w_0.b(i, n2, -1, 0);
            bl2 = true;
        }
        if (bl2) {
            WMBridge.saveRefresh(object);
        }
        return bl2;
    }

    public static void saveRefresh(Object object) {
        if (object != null) {
            H h = (H)object;
            x.b(h, true);
            r_0.a().fL();
        }
    }
}


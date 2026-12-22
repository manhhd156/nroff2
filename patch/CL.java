/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.O;
import a.a.e_0;
import a.a.h_0;
import a.a.r_0;
import a.a.w_0;
import a.a.x;
import a.bE;
import a.bK;
import a.c_0;
import a.u_0;
import patch.MidAutumnCarrotShop;
import patch.RabbitCostumeAura;
import patch.ServerGameClock;

public final class CL {
    private static final int FOOD_MIN = 663;
    private static final int FOOD_MAX = 667;
    private static final int FOOD_EFFECT = 663;
    private static final int FOOD_DURATION = 600000;
    private static final int TICKET_ID = 1805;
    private static final int FOOD_ICON_MIN = 6324;
    private static final int LUCKY_GRASS = 1635;
    private static final int LUCKY_GRASS_ADD = 1800000;
    private static boolean lastFoodActive;
    private static long lastIconSyncSecond;

    private CL() {
    }

    private static H player() {
        try {
            r_0 r_02 = r_0.a();
            return r_02 == null ? null : r_02.var_a_a_H_b;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static boolean empty(w_0 w_02) {
        return w_02 == null || w_02.av();
    }

    private static int countItem(H h, int n2) {
        if (h == null || h.e == null) {
            return 0;
        }
        long l2 = 0L;
        for (int i = 0; i < h.e.length; ++i) {
            w_0 w_02 = h.e[i];
            if (CL.empty(w_02) || w_02.cG != n2 || w_02.xh <= 0 || (l2 += (long)w_02.xh) <= Integer.MAX_VALUE) continue;
            return Integer.MAX_VALUE;
        }
        return (int)l2;
    }

    private static int findEmpty(H h) {
        if (h == null || h.e == null) {
            return -1;
        }
        for (int i = 0; i < h.e.length; ++i) {
            if (!CL.empty(h.e[i])) continue;
            return i;
        }
        return -1;
    }

    private static void consumeN(H h, int n2, int n3) {
        if (h == null || h.e == null || n3 <= 0) {
            return;
        }
        for (int i = 0; i < h.e.length && n3 > 0; ++i) {
            w_0 w_02 = h.e[i];
            if (CL.empty(w_02) || w_02.cG != n2 || w_02.xh <= 0) continue;
            int n4 = w_02.xh < n3 ? w_02.xh : n3;
            w_02.xh -= n4;
            n3 -= n4;
            if (w_02.xh > 0) continue;
            w_02.clear();
        }
    }

    private static void addTicket(H h) {
        int n2;
        if (h == null || h.e == null) {
            return;
        }
        for (n2 = 0; n2 < h.e.length; ++n2) {
            w_0 w_02 = h.e[n2];
            if (CL.empty(w_02) || w_02.cG != 1805 || w_02.xh <= 0) continue;
            ++w_02.xh;
            return;
        }
        n2 = CL.findEmpty(h);
        if (n2 >= 0) {
            h.e[n2] = w_0.b(1805, 1, -1, 0);
        }
    }

    public static boolean hasFoodTicket(H h) {
        return CL.countItem(h, 1805) > 0;
    }

    public static void exchangeFood() {
        H h = CL.player();
        if (h == null) {
            return;
        }
        int n2 = -1;
        for (int i = 663; i <= 667; ++i) {
            if (CL.countItem(h, i) < 99) continue;
            n2 = i;
            break;
        }
        if (n2 < 0) {
            e_0.B("C\u1ea7n 99 th\u1ee9c \u0103n c\u00f9ng lo\u1ea1i \u0111\u1ec3 \u0111\u1ed5i 1 Phi\u1ebfu th\u1ee9c \u0103n");
            return;
        }
        if (!CL.hasFoodTicket(h) && CL.findEmpty(h) < 0) {
            e_0.B("H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y");
            return;
        }
        CL.consumeN(h, n2, 99);
        CL.addTicket(h);
        x.b(h, true);
        r_0 r_02 = r_0.a();
        if (r_02 != null) {
            r_02.fL();
        }
        e_0.B("\u0110\u00e3 \u0111\u1ed5i 99 th\u1ee9c \u0103n l\u1ea5y 1 Phi\u1ebfu th\u1ee9c \u0103n");
    }

    public static void openDestroyShop() {
        H h = CL.player();
        if (h == null) {
            return;
        }
        if (!CL.hasFoodTicket(h)) {
            e_0.B("C\u1ea7n \u00edt nh\u1ea5t 1 Phi\u1ebfu th\u1ee9c \u0103n \u0111\u1ec3 \u0111\u1ed5i qu\u00e0");
            return;
        }
        int n2 = 11;
        if (h.aX == 1) {
            n2 = 11;
        } else if (h.aX == 2) {
            n2 = 11;
        }
        O.ap(n2);
    }

    private static boolean destroyPurchase(int n2, int n3) {
        return n2 >= 11 && n2 <= 11 && n3 >= 650 && n3 <= 662;
    }

    public static boolean checkDestroyTicket(int n2, int n3, H h) {
        if (MidAutumnCarrotShop.handles(n2, n3)) {
            return MidAutumnCarrotShop.check(h, n3);
        }
        if (!CL.destroyPurchase(n2, n3)) {
            return true;
        }
        if (CL.hasFoodTicket(h)) {
            return true;
        }
        e_0.B("C\u1ea7n 1 Phi\u1ebfu th\u1ee9c \u0103n \u0111\u1ec3 mua trang b\u1ecb H\u1ee7y Di\u1ec7t");
        return false;
    }

    public static void consumeTicketIfDestroy(int n2, int n3, H h) {
        if (MidAutumnCarrotShop.handles(n2, n3)) {
            MidAutumnCarrotShop.consume(h, n3);
            return;
        }
        if (!CL.destroyPurchase(n2, n3) || h == null || h.e == null) {
            return;
        }
        CL.consumeN(h, 1805, 1);
    }

    private static int timerSlot(H h, int n2) {
        if (h == null || h.cS == null || h.p == null || h.cU == null) {
            return -1;
        }
        int n3 = h.cS.length;
        if (h.p.length < n3) {
            n3 = h.p.length;
        }
        if (h.cU.length < n3) {
            n3 = h.cU.length;
        }
        for (int i = 0; i < n3; ++i) {
            if (h.cS[i] != n2) continue;
            return i;
        }
        return -1;
    }

    private static int freeTimerSlot(H h, long l2) {
        if (h == null || h.cS == null || h.p == null || h.cU == null) {
            return -1;
        }
        int n2 = h.cS.length;
        if (h.p.length < n2) {
            n2 = h.p.length;
        }
        if (h.cU.length < n2) {
            n2 = h.cU.length;
        }
        for (int i = 0; i < n2; ++i) {
            if (h.cS[i] >= 0 && h.p[i] + (long)h.cU[i] > l2) continue;
            return i;
        }
        return n2 > 0 ? 0 : -1;
    }

    private static long remainingMillis(H h, int n2) {
        int n3 = CL.timerSlot(h, n2);
        if (n3 < 0) {
            return 0L;
        }
        long l2 = h.p[n3] + (long)h.cU[n3] - ServerGameClock.nowMillis();
        return l2 > 0L ? l2 : 0L;
    }

    private static long foodRemainingMillis(H h) {
        return CL.remainingMillis(h, 663);
    }

    public static boolean isFoodActive(H h) {
        return CL.foodRemainingMillis(h) > 0L;
    }

    private static int currentFoodId(H h) {
        int n2 = CL.timerSlot(h, 663);
        if (n2 < 0 || h.cT == null || n2 >= h.cT.length) {
            return 663;
        }
        int n3 = h.cT[n2];
        return n3 >= 663 && n3 <= 667 ? n3 : 663;
    }

    private static void setFoodTimer(H h, int n2) {
        if (h == null || h.cS == null || h.p == null || h.cU == null || h.cT == null) {
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        int n3 = CL.timerSlot(h, 663);
        if (n3 < 0) {
            n3 = CL.freeTimerSlot(h, l2);
        }
        if (n3 >= 0 && n3 < h.cT.length) {
            h.cS[n3] = 663;
            h.cT[n3] = n2;
            h.p[n3] = l2;
            h.cU[n3] = 600000;
        }
    }

    private static int foodIconFor(int n2) {
        return 6324 + (n2 - 663);
    }

    private static void removeFoodIconsExcept(int n2) {
        try {
            if (c_0.var_java_util_Vector_a == null) {
                return;
            }
            for (int i = 6324; i <= 6328; ++i) {
                bE bE2;
                if (i == n2 || (bE2 = bE.a(i)) == null) continue;
                c_0.var_java_util_Vector_a.removeElement(bE2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void syncFoodIcon(H h) {
        try {
            long l2 = CL.foodRemainingMillis(h);
            if (l2 <= 0L) {
                CL.removeFoodIconsExcept(-1);
                return;
            }
            int n2 = CL.foodIconFor(CL.currentFoodId(h));
            CL.removeFoodIconsExcept(n2);
            int n3 = (int)((l2 + 999L) / 1000L);
            bE bE2 = bE.a(n2);
            if (bE2 == null) {
                if (c_0.var_java_util_Vector_a != null) {
                    c_0.var_java_util_Vector_a.addElement(new bE((short)n2, n3));
                }
            } else {
                int n4 = bE2.tj * 60 + bE2.ti;
                if (Math.abs(n4 - n3) > 2) {
                    bE2.c(n3, false);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void useFood(H h, w_0 w_02) {
        if (h == null || w_02 == null || w_02.cG < 663 || w_02.cG > 667 || w_02.xh <= 0) {
            return;
        }
        int n2 = w_02.cG;
        --w_02.xh;
        if (w_02.xh <= 0) {
            w_02.clear();
        }
        CL.setFoodTimer(h, n2);
        lastFoodActive = true;
        CL.syncFoodIcon(h);
        x.p(h);
        x.b(h, false);
        r_0 r_02 = r_0.a();
        if (r_02 != null) {
            r_02.fL();
        }
        e_0.B("Th\u1ee9c \u0103n c\u00f3 hi\u1ec7u l\u1ef1c trong 10 ph\u00fat");
    }

    public static void applyFoodMaster(H h) {
        if (h == null || h != CL.player() || !CL.isFoodActive(h)) {
            return;
        }
        long l2 = (long)h.vR * 110L / 100L;
        if (l2 > Integer.MAX_VALUE) {
            l2 = Integer.MAX_VALUE;
        }
        if (l2 < 1L) {
            l2 = 1L;
        }
        h.vR = (int)l2;
    }

    public static int boostDiscipleAttack(int n2) {
        H h = CL.player();
        if (h == null || !CL.isFoodActive(h)) {
            return RabbitCostumeAura.applyDiscipleAttack(n2);
        }
        long l2 = (long)n2 * 110L / 100L;
        if (l2 > Integer.MAX_VALUE) {
            l2 = Integer.MAX_VALUE;
        }
        if (l2 < 1L) {
            l2 = 1L;
        }
        return RabbitCostumeAura.applyDiscipleAttack((int)l2);
    }

    public static void stackLuckyGrass(H h) {
        if (h == null || h.cS == null || h.p == null || h.cU == null || h.cT == null) {
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        int n2 = CL.timerSlot(h, 1635);
        long l3 = 0L;
        if (n2 >= 0) {
            l3 = h.p[n2] + (long)h.cU[n2] - l2;
            if (l3 < 0L) {
                l3 = 0L;
            }
        } else {
            n2 = CL.freeTimerSlot(h, l2);
        }
        if (n2 < 0) {
            return;
        }
        long l4 = l3 + 1800000L;
        if (l4 > 36000000L) {
            l4 = 36000000L;
        }
        h.cS[n2] = 1635;
        h.cT[n2] = 0;
        h.p[n2] = l2;
        h.cU[n2] = (int)l4;
    }

    public static void tick() {
        H h = CL.player();
        if (h == null) {
            lastFoodActive = false;
            lastIconSyncSecond = -1L;
            return;
        }
        boolean bl2 = CL.isFoodActive(h);
        if (lastFoodActive && !bl2) {
            x.p(h);
            r_0 r_02 = r_0.a();
            if (r_02 != null) {
                r_02.fL();
            }
        }
        lastFoodActive = bl2;
        long l2 = ServerGameClock.nowMillis() / 1000L;
        if (l2 != lastIconSyncSecond) {
            lastIconSyncSecond = l2;
            CL.syncFoodIcon(h);
        }
    }

    static {
        lastIconSyncSecond = -1L;
    }

    public static void randomizeDestroyStatsAtPurchase(int n2, int n3, w_0 w_02) {
        int n4;
        if (!CL.destroyPurchase(n2, n3)) {
            return;
        }
        if (w_02 == null) {
            return;
        }
        int[] nArray = w_02.cF;
        if (nArray == null) {
            return;
        }
        if (nArray.length <= 0) {
            return;
        }
        int n5 = h_0.w(21) - 5;
        int n6 = nArray[0];
        nArray[0] = n4 = (int)(((long)n6 * (long)(100 + n5) + 50L) / 100L);
        CL.addFromValues(w_02, n6, n4);
    }

    public static long requiredPower(bK bK2) {
        if (bK2 == null) {
            return 0L;
        }
        short s = bK2.aj;
        if (s >= 650 && s <= 662) {
            return 80000000000L;
        }
        if (s >= 1048 && s <= 1062) {
            return 120000000000L;
        }
        return bK2.tF;
    }

    public static int requirementFlag(bK bK2) {
        if (CL.requiredPower(bK2) > 1L) {
            return 2;
        }
        return 0;
    }

    public static String requiredPowerText(bK bK2) {
        short s = bK2.aj;
        if (s >= 650 && s <= 662) {
            return u_0.b(80000000000L);
        }
        if (s >= 1048 && s <= 1062) {
            return u_0.b(120000000000L);
        }
        return String.valueOf(bK2.tF);
    }

    private static int roundedPercent(int n2, int n3) {
        if (n2 <= 0) {
            return 0;
        }
        long l2 = (long)n3 - (long)n2;
        long l3 = l2 * 100L;
        if (l3 >= 0L) {
            return (int)((l3 + (long)n2 / 2L) / (long)n2);
        }
        return -((int)((-l3 + (long)n2 / 2L) / (long)n2));
    }

    private static void set(w_0 w_02, int n2) {
        if (w_02 == null) {
            return;
        }
        int n3 = w_02.xk;
        if (n3 < 0) {
            n3 = 0;
        }
        if (n3 > 32) {
            n3 = 32;
        }
        for (int i = 0; i < n3; ++i) {
            if (w_02.cE[i] != 253) continue;
            w_02.cF[i] = n2;
            return;
        }
        if (w_02.xk < 32) {
            w_02.v(253, n2);
        }
    }

    public static void addFromValues(w_0 w_02, int n2, int n3) {
        CL.set(w_02, CL.roundedPercent(n2, n3));
    }

    public static void addAngel(w_0 w_02, int n2, int n3) {
        int n4;
        int n5;
        if (w_02 == null || n3 < 0 || n3 > 2) {
            return;
        }
        switch (n2) {
            case 0: {
                n5 = 47;
                n4 = n3 == 0 ? 1920 : (n3 == 1 ? 2040 : 2160);
                break;
            }
            case 1: {
                n5 = 22;
                n4 = n3 == 0 ? 125 : (n3 == 1 ? 120 : 115);
                break;
            }
            case 2: {
                n5 = 0;
                n4 = n3 == 0 ? 12000 : (n3 == 1 ? 10320 : 10800);
                break;
            }
            case 3: {
                n5 = 23;
                n4 = n3 == 0 ? 115 : (n3 == 1 ? 120 : 110);
                break;
            }
            case 4: {
                n5 = 14;
                n4 = 18;
                break;
            }
            default: {
                return;
            }
        }
        int n6 = 0;
        boolean bl2 = false;
        int n7 = w_02.xk;
        if (n7 < 0) {
            n7 = 0;
        }
        if (n7 > 32) {
            n7 = 32;
        }
        for (int i = 0; i < n7; ++i) {
            if (w_02.cE[i] != n5) continue;
            n6 = w_02.cF[i];
            bl2 = true;
            break;
        }
        if (bl2) {
            CL.set(w_02, CL.roundedPercent(n4, n6));
        }
    }
}


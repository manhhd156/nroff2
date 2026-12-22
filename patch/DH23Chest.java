/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.w_0;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.lang.reflect.Method;
import java.util.Calendar;
import patch.ChestCooldownFix;
import patch.ChestLootFix;
import patch.KKRBridge;
import patch.PlayerScope;
import patch.ServerGameClock;

public final class DH23Chest {
    private static final int[][][] GEAR = new int[][][]{new int[][]{{0, 33, 3, 34, 136, 137, 138, 139, 230, 231, 232, 233}, {6, 35, 9, 36, 140, 141, 142, 143, 242, 243, 244, 245}, {21, 24, 37, 38, 144, 145, 146, 147, 254, 255, 256, 257}, {27, 30, 39, 40, 148, 149, 150, 151, 266, 267, 268, 269}, {12, 57, 58, 59, 184, 185, 186, 187, 278, 279, 280, 281}}, new int[][]{{1, 41, 4, 42, 152, 153, 154, 155, 234, 235, 236, 237}, {7, 43, 10, 44, 156, 157, 158, 159, 246, 247, 248, 249}, {22, 46, 25, 45, 160, 161, 162, 163, 258, 259, 260, 261}, {28, 47, 31, 48, 164, 165, 166, 167, 270, 271, 272, 273}, {12, 57, 58, 59, 184, 185, 186, 187, 278, 279, 280, 281}}, new int[][]{{2, 49, 5, 50, 168, 169, 170, 171, 238, 239, 240, 241}, {8, 51, 11, 52, 172, 173, 174, 175, 250, 251, 252, 253}, {23, 53, 26, 54, 176, 177, 178, 179, 262, 263, 264, 265}, {29, 55, 32, 56, 180, 181, 182, 183, 274, 275, 276, 277}, {12, 57, 58, 59, 184, 185, 186, 187, 278, 279, 280, 281}}};
    private static final int[] POOL2 = new int[]{17, 18, 19, 20, 380, 381, 382, 383, 384, 385, 1229};

    private DH23Chest() {
    }

    private static int rnd(int n2) {
        return n2 <= 1 ? 0 : KKRBridge.random(n2);
    }

    private static boolean empty(w_0 w_02) {
        return w_02 == null || w_02.cG < 0 || w_02.xh <= 0;
    }

    private static int freeSlots(H h) {
        if (h == null || h.e == null) {
            return 0;
        }
        int n2 = 0;
        for (int i = 0; i < h.e.length; ++i) {
            if (!DH23Chest.empty(h.e[i])) continue;
            ++n2;
        }
        return n2;
    }

    private static int findEmpty(H h) {
        if (h == null || h.e == null) {
            return -1;
        }
        for (int i = 0; i < h.e.length; ++i) {
            if (!DH23Chest.empty(h.e[i])) continue;
            return i;
        }
        return -1;
    }

    private static int findStack(H h, int n2) {
        if (h == null || h.e == null) {
            return -1;
        }
        for (int i = 0; i < h.e.length; ++i) {
            w_0 w_02 = h.e[i];
            if (DH23Chest.empty(w_02) || w_02.cG != n2) continue;
            return i;
        }
        return -1;
    }

    private static boolean sameOptions(w_0 w_02, w_0 w_03) {
        if (w_02 == null || w_03 == null || w_02.cG != w_03.cG) {
            return false;
        }
        try {
            for (int i = 0; i < 32; ++i) {
                if (w_02.cE[i] == w_03.cE[i] && w_02.cF[i] == w_03.cF[i]) continue;
                return false;
            }
        }
        catch (Throwable throwable) {
            return false;
        }
        return true;
    }

    private static boolean addItem(H h, w_0 w_02) {
        int n2;
        if (h == null || h.e == null || w_02 == null) {
            return false;
        }
        for (n2 = 0; n2 < h.e.length; ++n2) {
            w_0 w_03 = h.e[n2];
            if (DH23Chest.empty(w_03) || !DH23Chest.sameOptions(w_03, w_02)) continue;
            long l2 = (long)w_03.xh + (long)w_02.xh;
            w_03.xh = l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
            return true;
        }
        n2 = DH23Chest.findEmpty(h);
        if (n2 < 0) {
            return false;
        }
        h.e[n2] = w_02;
        return true;
    }

    public static boolean addStack(H h, int n2, int n3) {
        if (h == null || h.e == null || n3 <= 0) {
            return n3 <= 0;
        }
        int n4 = DH23Chest.findStack(h, n2);
        if (n4 >= 0) {
            long l2 = (long)h.e[n4].xh + (long)n3;
            h.e[n4].xh = l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
            return true;
        }
        n4 = DH23Chest.findEmpty(h);
        if (n4 < 0) {
            return false;
        }
        h.e[n4] = w_0.b(n2, n3, -1, 0);
        return h.e[n4] != null;
    }

    public static void saveAndRefresh(H h) {
        Object object;
        Class<?> clazz;
        try {
            clazz = Class.forName("a.a.x");
            object = Class.forName("a.a.H");
            Method method = clazz.getMethod("b", new Class[]{object, Boolean.TYPE});
            method.invoke(null, h, Boolean.TRUE);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            clazz = Class.forName("a.a.r");
            object = clazz.getMethod("a", new Class[0]).invoke(null, new Object[0]);
            clazz.getMethod("fL", new Class[0]).invoke(object, new Object[0]);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static long claimTime() {
        try {
            String string = PlayerScope.key("kkr_dh23_v1");
            byte[] byArray = KKRBridge.rmsRead(string);
            if (byArray == null) {
                return 0L;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.available() < 4) {
                return 0L;
            }
            dataInputStream.readInt();
            if (dataInputStream.available() < 8) {
                return 0L;
            }
            dataInputStream.readLong();
            if (dataInputStream.available() < 4) {
                return 0L;
            }
            dataInputStream.readInt();
            if (dataInputStream.available() < 8) {
                return 0L;
            }
            dataInputStream.readLong();
            if (dataInputStream.available() < 8) {
                return 0L;
            }
            return dataInputStream.readLong();
        }
        catch (Throwable throwable) {
            return 0L;
        }
    }

    private static boolean nextDay(long l2, long l3) {
        if (l2 <= 0L) {
            return true;
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTimeInMillis(l2);
        calendar2.setTimeInMillis(l3);
        int n2 = calendar.get(1);
        int n3 = calendar2.get(1);
        if (n3 > n2) {
            return true;
        }
        if (n3 != n2) {
            return false;
        }
        return calendar2.get(6) > calendar.get(6);
    }

    private static int needSlots(int n2) {
        int n3;
        int n4 = n2 >= 10 ? 3 : (n3 = n2 >= 5 && n2 <= 8 ? 2 : 1);
        int n5 = n2 >= 10 ? 4 : (n2 >= 5 && n2 <= 8 ? 3 : 2);
        int n6 = n2 > 9 ? 2 : 1;
        return 1 + n3 + n5 + n6 + n6 + ChestLootFix.extraSlots(n2);
    }

    private static int effectiveLevel(int n2) {
        int n3 = n2 - (2 + DH23Chest.rnd(3));
        if (n3 < 1) {
            n3 = 1;
        }
        if (n3 > 12) {
            n3 = 12;
        }
        return n3;
    }

    private static w_0 make(int n2, int n3, int n4, int n5) {
        return w_0.b(n2, n3, n4, n5);
    }

    public static boolean open(H h, w_0 w_02) {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        if (h == null || w_02 == null || w_02.cG != 570) {
            return false;
        }
        if (w_02.xh <= 0) {
            return true;
        }
        long l2 = ServerGameClock.nowMillis();
        if (!ChestCooldownFix.canOpen(DH23Chest.claimTime(), l2)) {
            ChestCooldownFix.showWait();
            return true;
        }
        int n7 = w_02.L(72);
        if (n7 < 0) {
            n7 = 0;
        }
        if (n7 > 12) {
            n7 = 12;
        }
        int n8 = DH23Chest.needSlots(n7);
        int n9 = DH23Chest.freeSlots(h);
        if (n9 < n8) {
            KKRBridge.msg("C\u1ea7n \u00edt nh\u1ea5t " + (n8 - n9) + " \u00f4 tr\u1ed1ng trong h\u00e0nh trang");
            return true;
        }
        --w_02.xh;
        if (w_02.xh <= 0) {
            w_02.clear();
        }
        if (n7 == 0) {
            ++h.bS;
            ChestLootFix.maybeAddCapsule(h, n7);
            DH23Chest.saveAndRefresh(h);
            KKRBridge.msg("B\u1ea1n nh\u1eadn \u0111\u01b0\u1ee3c 1 v\u00e0ng");
            return true;
        }
        int n10 = 100 * n7;
        int n11 = DH23Chest.rnd(31) - 15;
        int n12 = (n10 + n10 * n11 / 100) * 1000;
        h.bS += (long)n12;
        int n13 = 0;
        if (n7 >= 9) {
            n13 = 100 + (n7 - 9) * 20;
            long l3 = (long)h.xv + (long)n13;
            int n14 = h.xv = l3 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l3;
        }
        int n15 = n7 >= 10 ? 3 : (n7 >= 5 && n7 <= 8 ? 2 : 1);
        for (n6 = 0; n6 < n15; ++n6) {
            int n16 = DH23Chest.effectiveLevel(n7);
            n5 = GEAR[DH23Chest.rnd(3)][DH23Chest.rnd(5)][n16 - 1];
            DH23Chest.addItem(h, ChestLootFix.makeGear(n5, 1, -1, 0));
        }
        n6 = n7 >= 10 ? 4 : (n7 >= 5 && n7 <= 8 ? 3 : 2);
        boolean[] blArray = new boolean[POOL2.length];
        n5 = 0;
        while (n5 < n6) {
            n4 = DH23Chest.rnd(POOL2.length);
            if (blArray[n4]) continue;
            blArray[n4] = true;
            ++n5;
            DH23Chest.addStack(h, POOL2[n4], 1 + DH23Chest.rnd(n7));
        }
        n4 = n7 > 9 ? 2 : 1;
        for (n3 = 0; n3 < n4; ++n3) {
            n2 = DH23Chest.rnd(7);
            DH23Chest.addItem(h, DH23Chest.make(441 + n2, 1 + DH23Chest.rnd(3), 95 + n2, n2 == 3 || n2 == 4 ? 3 : 5));
        }
        for (n3 = 0; n3 < n4; ++n3) {
            n2 = DH23Chest.rnd(5);
            DH23Chest.addItem(h, DH23Chest.make(220 + n2, 1 + DH23Chest.rnd(n7 * 2), 71 - n2, 0));
        }
        ChestLootFix.maybeAddCapsule(h, n7);
        DH23Chest.saveAndRefresh(h);
        KKRBridge.msg("M\u1edf R\u01b0\u01a1ng G\u1ed7 c\u1ea5p " + n7 + ": " + n12 + " v\u00e0ng" + (n13 > 0 ? ", " + n13 + " ng\u1ecdc" : "") + " v\u00e0 v\u1eadt ph\u1ea9m");
        return true;
    }
}


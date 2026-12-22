/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.I;
import a.a.e_0;
import a.a.r_0;
import a.a.v_0;
import a.a.w_0;
import a.a.x;
import a.bK;
import a.bW;
import patch.EquipmentConvertGem;

public final class EquipmentConvert {
    private static boolean active;
    private static int[] pending;
    private static final long[] TIER_COST;
    private static final long[] UPGRADE_COST;
    private static final long[] STAR_COST;
    private static final int[][][] TIER_IDS;
    private static final int[] TRANSFER;

    private EquipmentConvert() {
    }

    public static boolean onOpenMode(int n2) {
        active = EquipmentConvertGem.onOpen(n2);
        if (!active) {
            pending = new int[0];
        }
        return false;
    }

    public static boolean isActive() {
        return active;
    }

    public static String actionLabel() {
        return active ? "Chuy\u1ec3n h\u00f3a" : "N\u00e2ng c\u1ea5p";
    }

    public static String validateHook(H h, int[] nArray) {
        if (!active) {
            return null;
        }
        if (EquipmentConvertGem.isGem()) {
            return EquipmentConvertGem.validate(h, nArray);
        }
        return EquipmentConvert.validate(h, nArray);
    }

    public static String confirmHook(H h, int[] nArray) {
        if (!active) {
            return null;
        }
        if (EquipmentConvertGem.isGem()) {
            return EquipmentConvertGem.confirmText(h, nArray);
        }
        return EquipmentConvert.confirmText(h, nArray);
    }

    public static boolean executeHook(H h, int[] nArray) {
        String string;
        if (!active) {
            return false;
        }
        String string2 = string = EquipmentConvertGem.isGem() ? EquipmentConvertGem.validate(h, nArray) : EquipmentConvert.validate(h, nArray);
        if (string != null) {
            e_0.B(string);
            return true;
        }
        if (EquipmentConvertGem.isGem() ? EquipmentConvertGem.execute(h, nArray) : EquipmentConvert.execute(h, nArray)) {
            pending = new int[0];
            active = false;
            e_0.B("Chuy\u1ec3n h\u00f3a th\u00e0nh c\u00f4ng!");
            EquipmentConvert.refresh(h);
        } else {
            e_0.B("Chuy\u1ec3n h\u00f3a th\u1ea5t b\u1ea1i!");
        }
        return true;
    }

    public static String guideFor(int n2) {
        if (n2 == 994 || n2 == 995) {
            return "V\u00e0o h\u00e0nh trang\nCh\u1ecdn trang b\u1ecb g\u1ed1c c\u00f3 c\u1ea5p n\u00e2ng ho\u1eb7c sao pha l\u00ea\nCh\u1ecdn ti\u1ebfp trang b\u1ecb \u0111\u00edch cao c\u1ea5p h\u01a1n\n(ch\u01b0a n\u00e2ng c\u1ea5p, ch\u01b0a pha l\u00ea h\u00f3a)\nSau \u0111\u00f3 ch\u1ecdn 'Chuy\u1ec3n h\u00f3a'";
        }
        return null;
    }

    public static String introFor(int n2) {
        if (n2 == 994 || n2 == 995) {
            return "L\u01b0u \u00fd trang b\u1ecb m\u1edbi\nph\u1ea3i cao c\u1ea5p h\u01a1n\ntrang b\u1ecb g\u1ed1c";
        }
        return null;
    }

    private static H player() {
        r_0 r_02 = r_0.a();
        return r_02 == null ? null : r_02.var_a_a_H_b;
    }

    private static int[] copy(int[] nArray) {
        if (nArray == null) {
            return new int[0];
        }
        int[] nArray2 = new int[nArray.length];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        return nArray2;
    }

    private static w_0 item(H h, int n2) {
        if (h == null || h.e == null || n2 < 0 || n2 >= h.e.length) {
            return null;
        }
        w_0 w_02 = h.e[n2];
        if (w_02 == null || w_02.av()) {
            return null;
        }
        return w_02;
    }

    public static String validate(H h, int[] nArray) {
        if (nArray == null || nArray.length != 2) {
            return "C\u1ea7n 1 trang b\u1ecb g\u1ed1c v\u00e0 1 trang b\u1ecb \u0111\u00edch";
        }
        if (nArray[0] == nArray[1]) {
            return "Kh\u00f4ng th\u1ec3 ch\u1ecdn tr\u00f9ng m\u1ed9t v\u1eadt ph\u1ea9m";
        }
        w_0 w_02 = EquipmentConvert.item(h, nArray[0]);
        w_0 w_03 = EquipmentConvert.item(h, nArray[1]);
        if (w_02 == null || w_03 == null || w_02.xh != 1 || w_03.xh != 1) {
            return "D\u1eef li\u1ec7u v\u1eadt ph\u1ea9m kh\u00f4ng h\u1ee3p l\u1ec7";
        }
        int n2 = EquipmentConvert.tier(w_02.cG);
        int n3 = EquipmentConvert.tier(w_03.cG);
        if (n2 < 1 || n2 > 15 || n3 < 1 || n3 > 15) {
            return "Trang b\u1ecb n\u00e0y kh\u00f4ng thu\u1ed9c h\u1ec7 chuy\u1ec3n h\u00f3a";
        }
        if (n3 <= n2) {
            return "Trang b\u1ecb \u0111\u00edch ph\u1ea3i cao c\u1ea5p h\u01a1n trang b\u1ecb g\u1ed1c";
        }
        if (!EquipmentConvert.sameKindPlanet(w_02, w_03)) {
            return "Trang b\u1ecb g\u1ed1c v\u00e0 trang b\u1ecb \u0111\u00edch ph\u1ea3i c\u00f9ng lo\u1ea1i v\u00e0 h\u00e0nh tinh";
        }
        int n4 = w_02.L(72);
        int n5 = w_02.L(102);
        if (n4 <= 0 && n5 <= 0) {
            return "Trang b\u1ecb g\u1ed1c ph\u1ea3i c\u00f3 c\u1ea5p n\u00e2ng ho\u1eb7c sao pha l\u00ea";
        }
        if (EquipmentConvert.hasPositive(w_03, 72) || EquipmentConvert.hasPositive(w_03, 102) || EquipmentConvert.hasPositive(w_03, 107)) {
            return "Trang b\u1ecb \u0111\u00edch ph\u1ea3i ch\u01b0a n\u00e2ng c\u1ea5p v\u00e0 ch\u01b0a pha l\u00ea h\u00f3a";
        }
        if (n4 < 0 || n4 > UPGRADE_COST.length) {
            return "C\u1ea5p n\u00e2ng trang b\u1ecb kh\u00f4ng h\u1ee3p l\u1ec7";
        }
        if (n5 < 0 || n5 > STAR_COST.length) {
            return "S\u1ed1 sao pha l\u00ea kh\u00f4ng h\u1ee3p l\u1ec7";
        }
        long l2 = EquipmentConvert.cost(n2, n3, n4, n5);
        if (l2 < 0L) {
            return "Chi ph\u00ed chuy\u1ec3n h\u00f3a kh\u00f4ng h\u1ee3p l\u1ec7";
        }
        if (h.bS < l2) {
            return "Kh\u00f4ng \u0111\u1ee7 v\u00e0ng \u0111\u1ec3 th\u1ef1c hi\u1ec7n (c\u1ea7n " + EquipmentConvert.money(l2) + ")";
        }
        if (!EquipmentConvert.canMerge(w_02, w_03)) {
            return "Trang b\u1ecb \u0111\u00edch kh\u00f4ng c\u00f2n \u0111\u1ee7 d\u00f2ng ch\u1ec9 s\u1ed1 \u0111\u1ec3 chuy\u1ec3n h\u00f3a";
        }
        return null;
    }

    private static String confirmText(H h, int[] nArray) {
        w_0 w_02 = EquipmentConvert.item(h, nArray[0]);
        w_0 w_03 = EquipmentConvert.item(h, nArray[1]);
        int n2 = EquipmentConvert.tier(w_02.cG);
        int n3 = EquipmentConvert.tier(w_03.cG);
        int n4 = w_02.L(72);
        int n5 = w_02.L(102);
        long l2 = EquipmentConvert.cost(n2, n3, n4, n5);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Trang b\u1ecb g\u1ed1c: ").append(EquipmentConvert.name(w_02)).append(" (Tier ").append(n2).append(")\n");
        stringBuffer.append("Trang b\u1ecb \u0111\u00edch: ").append(EquipmentConvert.name(w_03)).append(" (Tier ").append(n3).append(")\n");
        stringBuffer.append("Sau khi chuy\u1ec3n h\u00f3a: +").append(n4).append(" / ").append(n5).append(" sao\n");
        stringBuffer.append("Ph\u00ed c\u1ea5p trang b\u1ecb: ").append(EquipmentConvert.money(TIER_COST[n3 - 1])).append("\n");
        if (n4 > 0) {
            stringBuffer.append("Ph\u00ed c\u1ea5p n\u00e2ng +").append(n4).append(": ").append(EquipmentConvert.money(UPGRADE_COST[n4 - 1])).append("\n");
        }
        if (n5 > 0) {
            stringBuffer.append("Ph\u00ed ").append(n5).append(" sao pha l\u00ea: ").append(EquipmentConvert.money(STAR_COST[n5 - 1])).append("\n");
        }
        stringBuffer.append("T\u1ed5ng: ").append(EquipmentConvert.money(l2));
        return stringBuffer.toString();
    }

    private static boolean execute(H h, int[] nArray) {
        int n2;
        int n3;
        int n4;
        w_0 w_02 = EquipmentConvert.item(h, nArray[0]);
        w_0 w_03 = EquipmentConvert.item(h, nArray[1]);
        if (w_02 == null || w_03 == null) {
            return false;
        }
        int n5 = EquipmentConvert.tier(w_02.cG);
        long l2 = EquipmentConvert.cost(n5, n4 = EquipmentConvert.tier(w_03.cG), n3 = w_02.L(72), n2 = w_02.L(102));
        if (l2 < 0L || h.bS < l2) {
            return false;
        }
        w_0 w_04 = EquipmentConvert.merge(w_02, w_03);
        if (w_04 == null) {
            return false;
        }
        h.bS -= l2;
        w_02.clear();
        h.e[nArray[1]] = w_04;
        return true;
    }

    private static void refresh(H h) {
        try {
            v_0.n(h);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            x.p(h);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            I.C(h);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            r_0.a().fL();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean sameKindPlanet(w_0 w_02, w_0 w_03) {
        bK bK2 = bW.a((short)w_02.cG);
        bK bK3 = bW.a((short)w_03.cG);
        return bK2 != null && bK3 != null && bK2.aK == bK3.aK && bK2.aL == bK3.aL;
    }

    private static boolean hasPositive(w_0 w_02, int n2) {
        return w_02.L(n2) > 0 || EquipmentConvert.find(w_02, n2) >= 0;
    }

    private static int find(w_0 w_02, int n2) {
        if (w_02 == null) {
            return -1;
        }
        w_02.fU();
        int n3 = w_02.xk;
        if (n3 > w_02.cE.length) {
            n3 = w_02.cE.length;
        }
        for (int i = 0; i < n3; ++i) {
            if (w_02.cE[i] != n2) continue;
            return i;
        }
        return -1;
    }

    private static boolean transferable(int n2) {
        for (int i = 0; i < TRANSFER.length; ++i) {
            if (TRANSFER[i] != n2) continue;
            return true;
        }
        return false;
    }

    private static boolean canMerge(w_0 w_02, w_0 w_03) {
        int n2;
        w_02.fU();
        w_03.fU();
        int n3 = w_03.xk;
        if (w_02.L(72) > 0 && EquipmentConvert.find(w_03, 72) < 0) {
            ++n3;
        }
        if (w_02.L(107) > 0 && EquipmentConvert.find(w_03, 107) < 0) {
            ++n3;
        }
        if (w_02.L(102) > 0 && EquipmentConvert.find(w_03, 102) < 0) {
            ++n3;
        }
        if ((n2 = w_02.xk) > w_02.cE.length) {
            n2 = w_02.cE.length;
        }
        for (int i = 0; i < n2; ++i) {
            int n4 = w_02.cE[i];
            int n5 = w_02.cF[i];
            if (n5 <= 0 || !EquipmentConvert.transferable(n4) || EquipmentConvert.find(w_03, n4) >= 0) continue;
            ++n3;
        }
        return n3 <= 32;
    }

    private static w_0 merge(w_0 w_02, w_0 w_03) {
        int n2;
        if (!EquipmentConvert.canMerge(w_02, w_03)) {
            return null;
        }
        w_02.fU();
        w_03.fU();
        w_0 w_04 = w_03.b();
        if (w_04 == null) {
            return null;
        }
        int n3 = w_02.L(72);
        int n4 = w_02.L(107);
        int n5 = w_02.L(102);
        if (n3 > 0) {
            EquipmentConvert.set(w_04, 72, n3);
        }
        if (n4 > 0) {
            EquipmentConvert.set(w_04, 107, n4);
        }
        if (n5 > 0) {
            EquipmentConvert.set(w_04, 102, n5);
        }
        if ((n2 = w_02.xk) > w_02.cE.length) {
            n2 = w_02.cE.length;
        }
        for (int i = 0; i < n2; ++i) {
            int n6 = w_02.cE[i];
            int n7 = w_02.cF[i];
            if (n7 <= 0 || !EquipmentConvert.transferable(n6)) continue;
            EquipmentConvert.add(w_04, n6, n7);
        }
        w_04.fU();
        return w_04;
    }

    private static void set(w_0 w_02, int n2, int n3) {
        int n4 = EquipmentConvert.find(w_02, n2);
        if (n4 >= 0) {
            w_02.cF[n4] = n3;
        } else {
            w_02.v(n2, n3);
        }
        w_02.fU();
    }

    private static void add(w_0 w_02, int n2, int n3) {
        int n4 = EquipmentConvert.find(w_02, n2);
        if (n4 >= 0) {
            int n5 = n4;
            w_02.cF[n5] = w_02.cF[n5] + n3;
        } else {
            w_02.v(n2, n3);
        }
        w_02.fU();
    }

    private static long cost(int n2, int n3, int n4, int n5) {
        if (n3 < 1 || n3 > 15 || n2 < 1 || n2 >= n3) {
            return -1L;
        }
        if (n4 < 0 || n4 > UPGRADE_COST.length || n5 < 0 || n5 > STAR_COST.length) {
            return -1L;
        }
        long l2 = TIER_COST[n3 - 1];
        if (n4 > 0) {
            l2 += UPGRADE_COST[n4 - 1];
        }
        if (n5 > 0) {
            l2 += STAR_COST[n5 - 1];
        }
        return l2;
    }

    private static String name(w_0 w_02) {
        bK bK2 = bW.a((short)w_02.cG);
        return bK2 == null ? "ID " + w_02.cG : bK2.hE;
    }

    private static String money(long l2) {
        if (l2 >= 1000000000L) {
            long l3 = l2 / 1000000000L;
            long l4 = l2 % 1000000000L;
            return l4 == 0L ? l3 + " t\u1ef7" : l3 + " t\u1ef7 " + l4 / 1000000L + " tri\u1ec7u";
        }
        if (l2 >= 1000000L) {
            long l5 = l2 / 1000000L;
            long l6 = l2 % 1000000L;
            return l6 == 0L ? l5 + " tri\u1ec7u" : l5 + " tri\u1ec7u " + l6 / 1000L + " ngh\u00ecn";
        }
        if (l2 >= 1000L) {
            return l2 / 1000L + " ngh\u00ecn";
        }
        return l2 + " v\u00e0ng";
    }

    public static int tier(int n2) {
        if (n2 >= 555 && n2 <= 567) {
            return 13;
        }
        if (n2 >= 650 && n2 <= 662) {
            return 14;
        }
        if (n2 >= 1048 && n2 <= 1062) {
            return 15;
        }
        for (int i = 0; i < TIER_IDS.length; ++i) {
            for (int j = 0; j < TIER_IDS[i].length; ++j) {
                for (int i2 = 0; i2 < TIER_IDS[i][j].length; ++i2) {
                    if (TIER_IDS[i][j][i2] != n2) continue;
                    return i2 + 1;
                }
            }
        }
        return 0;
    }

    static {
        pending = new int[0];
        TIER_COST = new long[]{1000000L, 2000000L, 3500000L, 6000000L, 10000000L, 16000000L, 25000000L, 40000000L, 60000000L, 85000000L, 110000000L, 140000000L, 155000000L, 170000000L, 180000000L};
        UPGRADE_COST = new long[]{225000L, 600000L, 1200000L, 2500000L, 5000000L, 9000000L, 15000000L, 25000000L, 42000000L, 70000000L};
        STAR_COST = new long[]{225000L, 700000L, 1500000L, 3000000L, 6000000L, 12000000L, 20000000L, 32000000L, 50000000L};
        TIER_IDS = new int[][][]{new int[][]{{0, 33, 3, 34, 136, 137, 138, 139, 230, 231, 232, 233}, {6, 35, 9, 36, 140, 141, 142, 143, 242, 243, 244, 245}, {21, 24, 37, 38, 144, 145, 146, 147, 254, 255, 256, 257}, {27, 30, 39, 40, 148, 149, 150, 151, 266, 267, 268, 269}, {12, 57, 58, 59, 184, 185, 186, 187, 278, 279, 280, 281}}, new int[][]{{1, 41, 4, 42, 152, 153, 154, 155, 234, 235, 236, 237}, {7, 43, 10, 44, 156, 157, 158, 159, 246, 247, 248, 249}, {22, 46, 25, 45, 160, 161, 162, 163, 258, 259, 260, 261}, {28, 47, 31, 48, 164, 165, 166, 167, 270, 271, 272, 273}, {12, 57, 58, 59, 184, 185, 186, 187, 278, 279, 280, 281}}, new int[][]{{2, 49, 5, 50, 168, 169, 170, 171, 238, 239, 240, 241}, {8, 51, 11, 52, 172, 173, 174, 175, 250, 251, 252, 253}, {23, 53, 26, 54, 176, 177, 178, 179, 262, 263, 264, 265}, {29, 55, 32, 56, 180, 181, 182, 183, 274, 275, 276, 277}, {12, 57, 58, 59, 184, 185, 186, 187, 278, 279, 280, 281}}};
        TRANSFER = new int[]{8, 14, 16, 50, 77, 80, 81, 94, 95, 96, 97, 98, 99, 100, 101, 103, 104, 106, 108, 153, 160};
    }
}


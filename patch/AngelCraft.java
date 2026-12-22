/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.e_0;
import a.a.h_0;
import a.a.j_0;
import a.a.r_0;
import a.a.w_0;
import a.a.x;
import patch.CL;

public final class AngelCraft {
    public static final int MODE = 520;
    private static final int FRAGMENT_NEED = 999;
    private static final long GOLD_FEE = 500000000L;

    private AngelCraft() {
    }

    public static String guide() {
        return "C\u1ea7n 1 c\u00f4ng th\u1ee9c\nM\u1ea3nh trang b\u1ecb t\u01b0\u01a1ng \u1ee9ng x999\n1 \u0111\u00e1 n\u00e2ng c\u1ea5p (t\u00f9y ch\u1ecdn)\n1 \u0111\u00e1 may m\u1eafn (t\u00f9y ch\u1ecdn)\nSau \u0111\u00f3 ch\u1ecdn 'N\u00e2ng c\u1ea5p'";
    }

    public static String intro() {
        return "Ta s\u1ebd gi\u00fap ng\u01b0\u01a1i\nch\u1ebf t\u1ea1o trang b\u1ecb Thi\u00ean S\u1ee9";
    }

    private static boolean empty(w_0 w_02) {
        return w_02 == null || w_02.av();
    }

    private static w_0 at(H h, int n2) {
        if (h == null || h.e == null || n2 < 0 || n2 >= h.e.length) {
            return null;
        }
        return h.e[n2];
    }

    private static String itemName(int n2) {
        switch (n2) {
            case 1048: {
                return "\u00c1o Thi\u00ean S\u1ee9 Tr\u00e1i \u0110\u1ea5t";
            }
            case 1049: {
                return "\u00c1o Thi\u00ean S\u1ee9 Nam\u1ebfc";
            }
            case 1050: {
                return "\u00c1o Thi\u00ean S\u1ee9 Xayda";
            }
            case 1051: {
                return "Qu\u1ea7n Thi\u00ean S\u1ee9 Tr\u00e1i \u0110\u1ea5t";
            }
            case 1052: {
                return "Qu\u1ea7n Thi\u00ean S\u1ee9 Nam\u1ebfc";
            }
            case 1053: {
                return "Qu\u1ea7n Thi\u00ean S\u1ee9 Xayda";
            }
            case 1054: {
                return "G\u0103ng Thi\u00ean S\u1ee9 Tr\u00e1i \u0110\u1ea5t";
            }
            case 1055: {
                return "G\u0103ng Thi\u00ean S\u1ee9 Nam\u1ebfc";
            }
            case 1056: {
                return "G\u0103ng Thi\u00ean S\u1ee9 Xayda";
            }
            case 1057: {
                return "Gi\u00e0y Thi\u00ean S\u1ee9 Tr\u00e1i \u0110\u1ea5t";
            }
            case 1058: {
                return "Gi\u00e0y Thi\u00ean S\u1ee9 Nam\u1ebfc";
            }
            case 1059: {
                return "Gi\u00e0y Thi\u00ean S\u1ee9 Xayda";
            }
            case 1060: {
                return "Nh\u1eabn Thi\u00ean S\u1ee9 Tr\u00e1i \u0110\u1ea5t";
            }
            case 1061: {
                return "Nh\u1eabn Thi\u00ean S\u1ee9 Nam\u1ebfc";
            }
            case 1062: {
                return "Nh\u1eabn Thi\u00ean S\u1ee9 Xayda";
            }
            case 1066: {
                return "M\u1ea3nh \u00e1o";
            }
            case 1067: {
                return "M\u1ea3nh qu\u1ea7n";
            }
            case 1068: {
                return "M\u1ea3nh gi\u00e0y";
            }
            case 1069: {
                return "M\u1ea3nh nh\u1eabn";
            }
            case 1070: {
                return "M\u1ea3nh g\u0103ng tay";
            }
        }
        return new StringBuilder().append("V\u1eadt ph\u1ea9m #").append(n2).toString();
    }

    private static int formulaPlanet(int n2) {
        if (n2 >= 1071 && n2 <= 1073) {
            return n2 - 1071;
        }
        if (n2 >= 1084 && n2 <= 1086) {
            return n2 - 1084;
        }
        return -1;
    }

    private static boolean isVipFormula(int n2) {
        return n2 >= 1084 && n2 <= 1086;
    }

    private static int fragmentSlot(int n2) {
        switch (n2) {
            case 1066: {
                return 0;
            }
            case 1067: {
                return 1;
            }
            case 1070: {
                return 2;
            }
            case 1068: {
                return 3;
            }
            case 1069: {
                return 4;
            }
        }
        return -1;
    }

    private static int outputId(int n2, int n3) {
        switch (n2) {
            case 1066: {
                return 1048 + n3;
            }
            case 1067: {
                return 1051 + n3;
            }
            case 1070: {
                return 1054 + n3;
            }
            case 1068: {
                return 1057 + n3;
            }
            case 1069: {
                return 1060 + n3;
            }
        }
        return -1;
    }

    private static int upgradeLevel(int n2) {
        return n2 >= 1074 && n2 <= 1078 ? n2 - 1073 : 0;
    }

    private static int luckLevel(int n2) {
        return n2 >= 1079 && n2 <= 1083 ? n2 - 1078 : 0;
    }

    private static int[] parse(H h, int[] nArray) {
        int[] nArray2 = new int[]{-1, -1, -1, -1, -1, -1, 0, 0, 0};
        if (h == null || nArray == null) {
            return nArray2;
        }
        for (int i = 0; i < nArray.length; ++i) {
            w_0 w_02 = AngelCraft.at(h, nArray[i]);
            if (AngelCraft.empty(w_02)) continue;
            int n2 = w_02.cG;
            int n3 = AngelCraft.formulaPlanet(n2);
            if (n3 >= 0) {
                if (nArray2[0] != -1) {
                    nArray2[0] = -2;
                    continue;
                }
                nArray2[0] = nArray[i];
                nArray2[4] = n3;
                continue;
            }
            int n4 = AngelCraft.fragmentSlot(n2);
            if (n4 >= 0) {
                if (nArray2[1] != -1) {
                    nArray2[1] = -2;
                    continue;
                }
                nArray2[1] = nArray[i];
                nArray2[5] = n4;
                continue;
            }
            int n5 = AngelCraft.upgradeLevel(n2);
            if (n5 > 0) {
                if (nArray2[2] != -1) {
                    nArray2[2] = -2;
                    continue;
                }
                nArray2[2] = nArray[i];
                nArray2[6] = n5;
                continue;
            }
            int n6 = AngelCraft.luckLevel(n2);
            if (n6 > 0) {
                if (nArray2[3] != -1) {
                    nArray2[3] = -2;
                    continue;
                }
                nArray2[3] = nArray[i];
                nArray2[7] = n6;
                continue;
            }
            nArray2[8] = 1;
        }
        return nArray2;
    }

    private static boolean willFreeSlot(H h, int n2, int n3) {
        w_0 w_02 = AngelCraft.at(h, n2);
        return !AngelCraft.empty(w_02) && w_02.xh <= n3;
    }

    private static boolean hasOutputSlot(H h, int[] nArray) {
        if (h == null || h.e == null) {
            return false;
        }
        for (int i = 0; i < h.e.length; ++i) {
            if (!AngelCraft.empty(h.e[i])) continue;
            return true;
        }
        if (nArray[0] >= 0 && AngelCraft.willFreeSlot(h, nArray[0], 1)) {
            return true;
        }
        if (nArray[1] >= 0 && AngelCraft.willFreeSlot(h, nArray[1], 999)) {
            return true;
        }
        if (nArray[2] >= 0 && AngelCraft.willFreeSlot(h, nArray[2], 1)) {
            return true;
        }
        return nArray[3] >= 0 && AngelCraft.willFreeSlot(h, nArray[3], 1);
    }

    public static String validate(H h, int[] nArray) {
        if (h == null || h.e == null) {
            return "Kh\u00f4ng t\u00ecm th\u1ea5y nh\u00e2n v\u1eadt.";
        }
        if (nArray == null || nArray.length < 2 || nArray.length > 4) {
            return "H\u00e3y ch\u1ecdn 1 c\u00f4ng th\u1ee9c, 999 m\u1ea3nh t\u01b0\u01a1ng \u1ee9ng v\u00e0 t\u1ed1i \u0111a 1 \u0111\u00e1 n\u00e2ng c\u1ea5p + 1 \u0111\u00e1 may m\u1eafn.";
        }
        int[] nArray2 = AngelCraft.parse(h, nArray);
        if (nArray2[8] != 0) {
            return "C\u00f3 v\u1eadt ph\u1ea9m kh\u00f4ng h\u1ee3p l\u1ec7 trong \u00f4 ch\u1ebf t\u1ea1o.";
        }
        if (nArray2[0] == -2) {
            return "Ch\u1ec9 \u0111\u01b0\u1ee3c ch\u1ecdn 1 c\u00f4ng th\u1ee9c.";
        }
        if (nArray2[1] == -2) {
            return "Ch\u1ec9 \u0111\u01b0\u1ee3c ch\u1ecdn 1 lo\u1ea1i m\u1ea3nh trang b\u1ecb.";
        }
        if (nArray2[2] == -2) {
            return "Ch\u1ec9 \u0111\u01b0\u1ee3c ch\u1ecdn 1 \u0111\u00e1 n\u00e2ng c\u1ea5p.";
        }
        if (nArray2[3] == -2) {
            return "Ch\u1ec9 \u0111\u01b0\u1ee3c ch\u1ecdn 1 \u0111\u00e1 may m\u1eafn.";
        }
        if (nArray2[0] < 0) {
            return "C\u1ea7n 1 C\u00f4ng th\u1ee9c ho\u1eb7c C\u00f4ng th\u1ee9c VIP.";
        }
        if (nArray2[1] < 0) {
            return "C\u1ea7n ch\u1ecdn M\u1ea3nh trang b\u1ecb t\u01b0\u01a1ng \u1ee9ng.";
        }
        w_0 w_02 = AngelCraft.at(h, nArray2[0]);
        w_0 w_03 = AngelCraft.at(h, nArray2[1]);
        if (AngelCraft.empty(w_02) || w_02.xh < 1) {
            return "Kh\u00f4ng \u0111\u1ee7 c\u00f4ng th\u1ee9c.";
        }
        if (AngelCraft.empty(w_03) || w_03.xh < 999) {
            return new StringBuilder().append("C\u1ea7n \u0111\u1ee7 999 ").append(AngelCraft.itemName(w_03 == null ? -1 : w_03.cG)).append(".").toString();
        }
        if (nArray2[2] >= 0 && (AngelCraft.empty(AngelCraft.at(h, nArray2[2])) || AngelCraft.at((H)h, (int)nArray2[2]).xh < 1)) {
            return "Kh\u00f4ng \u0111\u1ee7 \u0111\u00e1 n\u00e2ng c\u1ea5p.";
        }
        if (nArray2[3] >= 0 && (AngelCraft.empty(AngelCraft.at(h, nArray2[3])) || AngelCraft.at((H)h, (int)nArray2[3]).xh < 1)) {
            return "Kh\u00f4ng \u0111\u1ee7 \u0111\u00e1 may m\u1eafn.";
        }
        if (h.bS < 500000000L) {
            return "C\u1ea7n 500 tri\u1ec7u v\u00e0ng \u0111\u1ec3 ch\u1ebf t\u1ea1o.";
        }
        if (!AngelCraft.hasOutputSlot(h, nArray2)) {
            return "H\u00e0nh trang c\u1ea7n \u00edt nh\u1ea5t 1 ch\u1ed7 tr\u1ed1ng \u0111\u1ec3 nh\u1eadn trang b\u1ecb.";
        }
        return null;
    }

    private static int successRate(int n2) {
        return 35 + n2 * 10;
    }

    private static int[] luckRates(int n2) {
        switch (n2) {
            case 1: {
                return new int[]{20, 5, 1};
            }
            case 2: {
                return new int[]{30, 10, 2};
            }
            case 3: {
                return new int[]{40, 15, 4};
            }
            case 4: {
                return new int[]{50, 20, 7};
            }
            case 5: {
                return new int[]{60, 30, 10};
            }
        }
        return new int[]{0, 0, 0};
    }

    private static int bonusLines(int n2) {
        if (n2 <= 0) {
            return 0;
        }
        int[] nArray = AngelCraft.luckRates(n2);
        int n3 = h_0.w(100);
        if (n3 < nArray[2]) {
            return 3;
        }
        if (n3 < nArray[2] + nArray[1]) {
            return 2;
        }
        if (n3 < nArray[2] + nArray[1] + nArray[0]) {
            return 1;
        }
        return 0;
    }

    public static String confirmText(H h, int[] nArray) {
        String string = AngelCraft.validate(h, nArray);
        if (string != null) {
            return string;
        }
        int[] nArray2 = AngelCraft.parse(h, nArray);
        w_0 w_02 = AngelCraft.at(h, nArray2[0]);
        w_0 w_03 = AngelCraft.at(h, nArray2[1]);
        int n2 = AngelCraft.outputId(w_03.cG, nArray2[4]);
        int n3 = AngelCraft.successRate(nArray2[6]);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Ch\u1ebf t\u1ea1o ").append(AngelCraft.itemName(n2));
        stringBuffer.append("\nM\u1ea3nh gh\u00e9p ").append(w_03.xh).append("/999");
        stringBuffer.append("\n").append(w_02.cG >= 1084 ? "C\u00f4ng th\u1ee9c VIP" : "C\u00f4ng th\u1ee9c");
        if (nArray2[6] > 0) {
            stringBuffer.append("\n\u0110\u00e1 n\u00e2ng c\u1ea5p c\u1ea5p ").append(nArray2[6]).append(" (+").append(nArray2[6] * 10).append("% t\u1ec9 l\u1ec7 th\u00e0nh c\u00f4ng)");
        } else {
            stringBuffer.append("\nKh\u00f4ng d\u00f9ng \u0111\u00e1 n\u00e2ng c\u1ea5p");
        }
        if (!AngelCraft.isVipFormula(w_02.cG)) {
            if (nArray2[7] > 0) {
                stringBuffer.append("\nC\u00f4ng th\u1ee9c th\u01b0\u1eddng: 100% kh\u00f4ng c\u00f3 d\u00f2ng th\u01b0\u1edfng (\u0111\u00e1 may m\u1eafn v\u1eabn b\u1ecb ti\u00eau hao)");
            } else {
                stringBuffer.append("\nC\u00f4ng th\u1ee9c th\u01b0\u1eddng: 100% kh\u00f4ng c\u00f3 d\u00f2ng th\u01b0\u1edfng");
            }
        } else if (nArray2[7] > 0) {
            int[] nArray3 = AngelCraft.luckRates(nArray2[7]);
            stringBuffer.append("\n\u0110\u00e1 may m\u1eafn c\u1ea5p ").append(nArray2[7]);
            stringBuffer.append(" (1/2/3 d\u00f2ng: ").append(nArray3[0]).append("/").append(nArray3[1]).append("/").append(nArray3[2]).append("%)");
        } else {
            stringBuffer.append("\nKh\u00f4ng d\u00f9ng \u0111\u00e1 may m\u1eafn: kh\u00f4ng c\u00f3 d\u00f2ng th\u01b0\u1edfng");
        }
        stringBuffer.append("\nT\u1ec9 l\u1ec7 th\u00e0nh c\u00f4ng: ").append(n3).append("%");
        stringBuffer.append("\nPh\u00ed n\u00e2ng c\u1ea5p: 500 tri\u1ec7u v\u00e0ng");
        return stringBuffer.toString();
    }

    private static int findEmpty(H h) {
        if (h == null || h.e == null) {
            return -1;
        }
        for (int i = 0; i < h.e.length; ++i) {
            if (!AngelCraft.empty(h.e[i])) continue;
            return i;
        }
        return -1;
    }

    private static void consume(H h, int n2, int n3) {
        w_0 w_02 = AngelCraft.at(h, n2);
        if (AngelCraft.empty(w_02) || n3 <= 0) {
            return;
        }
        w_02.xh -= n3;
        if (w_02.xh <= 0) {
            w_02.clear();
        }
    }

    private static void addBaseOption(w_0 w_02, int n2, int n3) {
        if (n2 == 0) {
            int[] nArray = new int[]{1920, 2040, 2160};
            w_02.v(47, (nArray[n3] * (100 + (h_0.w(21) - 5)) + 50) / 100);
        } else if (n2 == 1) {
            int[] nArray = new int[]{125, 120, 115};
            w_02.v(22, (nArray[n3] * (100 + (h_0.w(21) - 5)) + 50) / 100);
        } else if (n2 == 2) {
            int[] nArray = new int[]{12000, 10320, 10800};
            w_02.v(0, (nArray[n3] * (100 + (h_0.w(21) - 5)) + 50) / 100);
        } else if (n2 == 3) {
            int[] nArray = new int[]{115, 120, 110};
            w_02.v(23, (nArray[n3] * (100 + (h_0.w(21) - 5)) + 50) / 100);
        } else if (n2 == 4) {
            w_02.v(14, (18 * (100 + (h_0.w(21) - 5)) + 50) / 100);
        }
        CL.addAngel(w_02, n2, n3);
    }

    private static void addBonusOptions(w_0 w_02, int n2) {
        if (n2 <= 0) {
            return;
        }
        if (n2 > 3) {
            n2 = 3;
        }
        int[] nArray = new int[]{147, 77, 103};
        for (int i = 0; i < n2; ++i) {
            w_02.v(nArray[h_0.w(3)], 3);
        }
    }

    private static void save(H h) {
        try {
            x.b(h, true);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            r_0 r_02 = r_0.a();
            if (r_02 != null) {
                r_02.fL();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean execute(H h, int[] nArray) {
        boolean bl2;
        String string = AngelCraft.validate(h, nArray);
        if (string != null) {
            e_0.B(string);
            return false;
        }
        int[] nArray2 = AngelCraft.parse(h, nArray);
        w_0 w_02 = AngelCraft.at(h, nArray2[0]);
        w_0 w_03 = AngelCraft.at(h, nArray2[1]);
        int n2 = w_03.cG;
        int n3 = AngelCraft.outputId(n2, nArray2[4]);
        int n4 = nArray2[5];
        int n5 = nArray2[4];
        int n6 = AngelCraft.successRate(nArray2[6]);
        boolean bl3 = AngelCraft.isVipFormula(w_02.cG);
        h.bS -= 500000000L;
        AngelCraft.consume(h, nArray2[0], 1);
        if (nArray2[2] >= 0) {
            AngelCraft.consume(h, nArray2[2], 1);
        }
        if (nArray2[3] >= 0) {
            AngelCraft.consume(h, nArray2[3], 1);
        }
        boolean bl4 = bl2 = h_0.w(100) < n6;
        if (bl2) {
            AngelCraft.consume(h, nArray2[1], 999);
            int n7 = AngelCraft.findEmpty(h);
            if (n7 < 0) {
                e_0.B("Kh\u00f4ng c\u00f2n \u00f4 tr\u1ed1ng \u0111\u1ec3 nh\u1eadn trang b\u1ecb Thi\u00ean S\u1ee9.");
                AngelCraft.save(h);
                return false;
            }
            w_0 w_04 = w_0.b(n3, 1, -1, 0);
            AngelCraft.addBaseOption(w_04, n4, n5);
            if (bl3) {
                AngelCraft.addBonusOptions(w_04, AngelCraft.bonusLines(nArray2[7]));
            }
            h.e[n7] = w_04;
            e_0.B("Ch\u1ebf t\u1ea1o trang b\u1ecb Thi\u00ean S\u1ee9 th\u00e0nh c\u00f4ng!");
        } else {
            AngelCraft.consume(h, nArray2[1], 99);
            e_0.B("Ch\u1ebf t\u1ea1o th\u1ea5t b\u1ea1i. M\u1ea5t 99 m\u1ea3nh, c\u00f4ng th\u1ee9c v\u00e0 c\u00e1c lo\u1ea1i \u0111\u00e1 \u0111\u00e3 s\u1eed d\u1ee5ng.");
        }
        AngelCraft.save(h);
        try {
            j_0.ap(520);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return bl2;
    }
}


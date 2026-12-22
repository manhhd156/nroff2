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
import patch.AngelCraft;
import patch.PorataCraft;
import patch.SparkleOptionFix;
import patch.Star10Fix;

public final class ModeState {
    private static int mode;
    private static final int MODE_ANGEL = 520;
    private static final int MODE_HEMATITE = 523;
    private static final int MODE_CRYSTAL_UPGRADE = 524;
    private static final int MODE_CRYSTAL_SLOT = 525;
    private static final int MODE_CRYSTAL_POLISH = 526;
    private static final int MODE_CRYSTAL_REMOVE = 527;
    private static final long HEMATITE_GOLD = 20000000L;
    private static final int HEMATITE_SUCCESS = 80;
    private static final int HEMATITE_ID = 1423;
    private static final long C2_GOLD = 10000000L;
    private static final int C2_NEED = 20;
    private static final int C2_HEMATITE_NEED = 1;
    private static final int CHISEL_ID = 1438;
    private static final int WHETSTONE_ID = 1439;
    private static final long POLISH_GOLD = 20000000L;
    private static final int POLISH_GEM = 20;
    private static final int POLISH_SUCCESS = 50;
    private static final int SLOT_OPTION = 228;
    private static final int HOLE_OPTION = 107;
    private static final int STAR_COUNT_OPTION = 102;
    private static final int SUPER_DRILL_ID = 2073;
    private static final long REMOVE_STAR_GOLD = 200000000L;
    private static final int REMOVE_STAR_SUCCESS = 80;

    private ModeState() {
    }

    public static void set(int n2) {
        mode = n2;
    }

    public static int get() {
        return mode;
    }

    public static boolean isCraftMode(int n2) {
        return n2 == 520 || n2 == 521 || n2 == 522 || n2 == 523 || n2 == 524 || n2 == 525 || n2 == 526 || n2 == 527;
    }

    public static String validate(H h, int[] nArray) {
        int n2 = ModeState.get();
        if (n2 == 520) {
            return AngelCraft.validate(h, nArray);
        }
        if (n2 == 523) {
            return ModeState.hematiteValidate(h, nArray);
        }
        if (n2 == 524) {
            return ModeState.c2Validate(h, nArray);
        }
        if (n2 == 525) {
            return ModeState.slotValidate(h, nArray);
        }
        if (n2 == 526) {
            return ModeState.polishValidate(h, nArray);
        }
        if (n2 == 527) {
            return ModeState.removeValidate(h, nArray);
        }
        return PorataCraft.validate(n2, h, nArray);
    }

    public static String confirmText(H h, int[] nArray) {
        int n2 = ModeState.get();
        if (n2 == 520) {
            return AngelCraft.confirmText(h, nArray);
        }
        if (n2 == 523) {
            return ModeState.hematiteConfirm(h, nArray);
        }
        if (n2 == 524) {
            return ModeState.c2Confirm(h, nArray);
        }
        if (n2 == 525) {
            return ModeState.slotConfirm(h, nArray);
        }
        if (n2 == 526) {
            return ModeState.polishConfirm(h, nArray);
        }
        if (n2 == 527) {
            return ModeState.removeConfirm(h, nArray);
        }
        return PorataCraft.confirmText(n2, h, nArray);
    }

    public static boolean execute(H h, int[] nArray) {
        int n2 = ModeState.get();
        if (n2 == 520) {
            return AngelCraft.execute(h, nArray);
        }
        if (n2 == 523) {
            return ModeState.hematiteExecute(h, nArray);
        }
        if (n2 == 524) {
            return ModeState.c2Execute(h, nArray);
        }
        if (n2 == 525) {
            return ModeState.slotExecute(h, nArray);
        }
        if (n2 == 526) {
            return ModeState.polishExecute(h, nArray);
        }
        if (n2 == 527) {
            return ModeState.removeExecute(h, nArray);
        }
        return PorataCraft.execute(n2, h, nArray);
    }

    public static String guide() {
        int n2 = ModeState.get();
        if (n2 == 520) {
            return AngelCraft.guide();
        }
        if (n2 == 523) {
            return "V\u00e0o h\u00e0nh trang\nCh\u1ecdn 5 sao pha l\u00ea c\u1ea5p 2 c\u00f9ng m\u00e0u\nSau \u0111\u00f3 ch\u1ecdn 'N\u00e2ng c\u1ea5p'";
        }
        if (n2 == 524) {
            return "V\u00e0o h\u00e0nh trang\nCh\u1ecdn \u0111\u00e1 Hematite\nCh\u1ecdn lo\u1ea1i sao pha l\u00ea (c\u1ea5p 1)\nSau \u0111\u00f3 ch\u1ecdn 'N\u00e2ng c\u1ea5p'";
        }
        if (n2 == 525) {
            return "V\u00e0o h\u00e0nh trang\nCh\u1ecdn trang b\u1ecb c\u00f3 \u00d4 sao th\u1ee9 8 tr\u1edf l\u00ean ch\u01b0a c\u01b0\u1eddng h\u00f3a\nCh\u1ecdn \u0111\u00e1 Hematite\nCh\u1ecdn d\u00f9i \u0111\u1ee5c\nSau \u0111\u00f3 ch\u1ecdn 'C\u01b0\u1eddng h\u00f3a'";
        }
        if (n2 == 526) {
            return "V\u00e0o h\u00e0nh trang\nCh\u1ecdn lo\u1ea1i sao pha l\u00ea c\u1ea5p 2 c\u00f3 t\u1eeb 2 vi\u00ean tr\u1edf l\u00ean\nCh\u1ecdn 1 \u0111\u00e1 m\u00e0i\nSau \u0111\u00f3 ch\u1ecdn '\u0110\u00e1nh b\u00f3ng'";
        }
        if (n2 == 527) {
            return "V\u00e0o h\u00e0nh trang\nCh\u1ecdn trang b\u1ecb \u0111\u00e3 kh\u1ea3m Sao pha l\u00ea th\u1ee9 10\nCh\u1ecdn 1 M\u0169i khoan si\u00eau c\u1ea5p\nSau \u0111\u00f3 ch\u1ecdn 'N\u00e2ng c\u1ea5p'";
        }
        return PorataCraft.guide(n2);
    }

    public static String intro() {
        int n2 = ModeState.get();
        if (n2 == 520) {
            return AngelCraft.intro();
        }
        if (n2 == 523) {
            return "Ta s\u1ebd ph\u00f9 ph\u00e9p\nt\u1ea1o \u0111\u00e1 Hematite";
        }
        if (n2 == 524) {
            return "Ta s\u1ebd ph\u00f9 ph\u00e9p\nn\u00e2ng c\u1ea5p Sao Pha L\u00ea\nth\u00e0nh c\u1ea5p 2";
        }
        if (n2 == 525) {
            return "C\u01b0\u1eddng h\u00f3a\n\u00d4 Sao Pha l\u00ea";
        }
        if (n2 == 526) {
            return "\u0110\u00e1nh b\u00f3ng\nSao pha l\u00ea c\u1ea5p 2";
        }
        if (n2 == 527) {
            return "Ta s\u1ebd ph\u00f9 ph\u00e9p\ng\u1ee1 kh\u1ea3m \u00f4 sao pha l\u00ea 10\ncho con";
        }
        return PorataCraft.intro(n2);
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

    private static int findEmpty(H h) {
        if (h == null || h.e == null) {
            return -1;
        }
        for (int i = 0; i < h.e.length; ++i) {
            if (!ModeState.empty(h.e[i])) continue;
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
            if (ModeState.empty(w_02) || w_02.cG != n2) continue;
            return i;
        }
        return -1;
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

    private static boolean isC2(int n2) {
        return n2 >= 1416 && n2 <= 1422 || n2 == 964 || n2 == 965;
    }

    private static String c2Color(int n2) {
        switch (n2) {
            case 1416: {
                return "\u0111\u1ecf";
            }
            case 1417: {
                return "xanh d\u01b0\u01a1ng";
            }
            case 1418: {
                return "h\u1ed3ng";
            }
            case 1419: {
                return "t\u00edm";
            }
            case 1420: {
                return "cam";
            }
            case 1421: {
                return "v\u00e0ng";
            }
            case 1422: {
                return "xanh l\u00e1";
            }
            case 964: {
                return "\u0111en";
            }
            case 965: {
                return "tr\u1eafng";
            }
        }
        return "";
    }

    private static int hematiteSelectedId(H h, int[] nArray) {
        if (h == null || nArray == null || nArray.length == 0) {
            return -1;
        }
        int n2 = -1;
        int n3 = 0;
        for (int i = 0; i < nArray.length; ++i) {
            w_0 w_02 = ModeState.at(h, nArray[i]);
            if (ModeState.empty(w_02)) continue;
            if (!ModeState.isC2(w_02.cG)) {
                return -2;
            }
            if (n2 < 0) {
                n2 = w_02.cG;
            } else if (w_02.cG != n2) {
                return -3;
            }
            if (w_02.xh <= 0) continue;
            n3 += w_02.xh;
        }
        if (n2 < 0) {
            return -1;
        }
        if (n3 < 5) {
            return -4;
        }
        return n2;
    }

    private static boolean willFree(H h, int[] nArray, int n2, int n3) {
        if (nArray == null) {
            return false;
        }
        int n4 = n3;
        for (int i = 0; i < nArray.length && n4 > 0; ++i) {
            int n5;
            w_0 w_02 = ModeState.at(h, nArray[i]);
            if (ModeState.empty(w_02) || w_02.cG != n2) continue;
            int n6 = n5 = w_02.xh < n4 ? w_02.xh : n4;
            if (n5 == w_02.xh) {
                return true;
            }
            n4 -= n5;
        }
        return false;
    }

    private static String hematiteValidate(H h, int[] nArray) {
        int n2 = ModeState.hematiteSelectedId(h, nArray);
        if (n2 == -1) {
            return "H\u00e3y ch\u1ecdn 5 sao pha l\u00ea c\u1ea5p 2 c\u00f9ng m\u00e0u.";
        }
        if (n2 == -2) {
            return "Ch\u1ec9 c\u00f3 th\u1ec3 d\u00f9ng sao pha l\u00ea c\u1ea5p 2 \u0111\u1ec3 t\u1ea1o \u0111\u00e1 Hematite.";
        }
        if (n2 == -3) {
            return "5 sao pha l\u00ea c\u1ea5p 2 ph\u1ea3i c\u00f9ng m\u00e0u.";
        }
        if (n2 == -4) {
            return "C\u1ea7n \u0111\u1ee7 5 sao pha l\u00ea c\u1ea5p 2 c\u00f9ng m\u00e0u.";
        }
        if (h.bS < 20000000L) {
            return "C\u1ea7n 20 tri\u1ec7u v\u00e0ng \u0111\u1ec3 t\u1ea1o \u0111\u00e1 Hematite.";
        }
        if (ModeState.findStack(h, 1423) < 0 && ModeState.findEmpty(h) < 0 && !ModeState.willFree(h, nArray, n2, 5)) {
            return "H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y, kh\u00f4ng c\u00f2n ch\u1ed7 nh\u1eadn \u0111\u00e1 Hematite.";
        }
        return null;
    }

    private static String hematiteConfirm(H h, int[] nArray) {
        int n2 = ModeState.hematiteSelectedId(h, nArray);
        String string = ModeState.c2Color(n2);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("T\u1ea1o 1 \u0111\u00e1 Hematite");
        if (string.length() > 0) {
            stringBuffer.append(" t\u1eeb 5 sao pha l\u00ea C2 m\u00e0u ").append(string);
        }
        stringBuffer.append("?\nPh\u00ed: 20 tri\u1ec7u v\u00e0ng\nT\u1ec9 l\u1ec7 th\u00e0nh c\u00f4ng: 80%");
        return stringBuffer.toString();
    }

    private static void consume(H h, int[] nArray, int n2, int n3) {
        int n4 = n3;
        for (int i = 0; i < nArray.length && n4 > 0; ++i) {
            w_0 w_02 = ModeState.at(h, nArray[i]);
            if (ModeState.empty(w_02) || w_02.cG != n2) continue;
            int n5 = w_02.xh < n4 ? w_02.xh : n4;
            w_02.xh -= n5;
            n4 -= n5;
            if (w_02.xh > 0) continue;
            w_02.clear();
        }
    }

    private static boolean giveOne(H h, int n2) {
        int n3 = ModeState.findStack(h, n2);
        if (n3 >= 0) {
            ++h.e[n3].xh;
            return true;
        }
        int n4 = ModeState.findEmpty(h);
        if (n4 < 0) {
            return false;
        }
        h.e[n4] = w_0.b(n2, 1, -1, 0);
        return h.e[n4] != null;
    }

    private static boolean hematiteExecute(H h, int[] nArray) {
        boolean bl2;
        String string = ModeState.hematiteValidate(h, nArray);
        if (string != null) {
            e_0.B(string);
            return false;
        }
        int n2 = ModeState.hematiteSelectedId(h, nArray);
        h.bS -= 20000000L;
        ModeState.consume(h, nArray, n2, 5);
        boolean bl3 = bl2 = h_0.w(100) < 80;
        if (bl2) {
            if (SparkleOptionFix.giveOne(h, 1423)) {
                e_0.B("T\u1ea1o \u0111\u00e1 Hematite th\u00e0nh c\u00f4ng! Nh\u1eadn 1 \u0111\u00e1 Hematite.");
            } else {
                bl2 = false;
                e_0.B("Kh\u00f4ng th\u1ec3 nh\u1eadn \u0111\u00e1 Hematite v\u00ec h\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y.");
            }
        } else {
            e_0.B("T\u1ea1o \u0111\u00e1 Hematite th\u1ea5t b\u1ea1i.");
        }
        ModeState.save(h);
        try {
            j_0.ap(523);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return bl2;
    }

    private static boolean isC1(int n2) {
        return n2 >= 441 && n2 <= 447;
    }

    private static int toC2(int n2) {
        switch (n2) {
            case 441: {
                return 1416;
            }
            case 442: {
                return 1417;
            }
            case 443: {
                return 1418;
            }
            case 444: {
                return 1419;
            }
            case 445: {
                return 1420;
            }
            case 446: {
                return 1421;
            }
            case 447: {
                return 1422;
            }
        }
        return -1;
    }

    private static String c1Color(int n2) {
        switch (n2) {
            case 441: {
                return "\u0111\u1ecf";
            }
            case 442: {
                return "lam";
            }
            case 443: {
                return "h\u1ed3ng";
            }
            case 444: {
                return "t\u00edm";
            }
            case 445: {
                return "cam";
            }
            case 446: {
                return "v\u00e0ng";
            }
            case 447: {
                return "l\u1ee5c";
            }
        }
        return "";
    }

    private static int crystalSelectedId(H h, int[] nArray) {
        if (h == null || nArray == null || nArray.length == 0) {
            return -1;
        }
        int n2 = -1;
        int n3 = 0;
        int n4 = 0;
        for (int i = 0; i < nArray.length; ++i) {
            w_0 w_02 = ModeState.at(h, nArray[i]);
            if (ModeState.empty(w_02)) continue;
            if (w_02.cG == 1423) {
                if (w_02.xh <= 0) continue;
                n4 += w_02.xh;
                continue;
            }
            if (!ModeState.isC1(w_02.cG)) {
                return -2;
            }
            if (n2 < 0) {
                n2 = w_02.cG;
            } else if (w_02.cG != n2) {
                return -3;
            }
            if (w_02.xh <= 0) continue;
            n3 += w_02.xh;
        }
        if (n2 < 0) {
            return -1;
        }
        if (n3 < 20) {
            return -4;
        }
        if (n4 < 1) {
            return -5;
        }
        return n2;
    }

    private static String c2Validate(H h, int[] nArray) {
        int n2 = ModeState.crystalSelectedId(h, nArray);
        if (n2 == -1) {
            return "H\u00e3y ch\u1ecdn 1 \u0111\u00e1 Hematite v\u00e0 20 sao pha l\u00ea c\u1ea5p 1 c\u00f9ng m\u00e0u.";
        }
        if (n2 == -2) {
            return "Ch\u1ec9 c\u00f3 th\u1ec3 d\u00f9ng \u0111\u00e1 Hematite v\u00e0 sao pha l\u00ea c\u1ea5p 1 \u0111\u1ec3 n\u00e2ng c\u1ea5p.";
        }
        if (n2 == -3) {
            return "20 sao pha l\u00ea c\u1ea5p 1 ph\u1ea3i c\u00f9ng m\u00e0u.";
        }
        if (n2 == -4) {
            return "C\u1ea7n \u0111\u1ee7 20 sao pha l\u00ea c\u1ea5p 1 c\u00f9ng m\u00e0u.";
        }
        if (n2 == -5) {
            return "C\u1ea7n ch\u1ecdn 1 \u0111\u00e1 Hematite \u0111\u1ec3 n\u00e2ng c\u1ea5p Sao pha l\u00ea.";
        }
        if (h.bS < 10000000L) {
            return "C\u1ea7n 10 tri\u1ec7u v\u00e0ng \u0111\u1ec3 n\u00e2ng c\u1ea5p Sao pha l\u00ea.";
        }
        int n3 = ModeState.toC2(n2);
        if (n3 < 0) {
            return "Lo\u1ea1i Sao pha l\u00ea n\u00e0y ch\u01b0a th\u1ec3 n\u00e2ng c\u1ea5p.";
        }
        if (ModeState.findStack(h, n3) < 0 && ModeState.findEmpty(h) < 0 && !ModeState.willFree(h, nArray, n2, 20) && !ModeState.willFree(h, nArray, 1423, 1)) {
            return "H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y, kh\u00f4ng c\u00f2n ch\u1ed7 nh\u1eadn Sao pha l\u00ea c\u1ea5p 2.";
        }
        return null;
    }

    private static String c2Confirm(H h, int[] nArray) {
        int n2 = ModeState.crystalSelectedId(h, nArray);
        String string = ModeState.c1Color(n2);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("D\u00f9ng 1 \u0111\u00e1 Hematite + 20 Sao pha l\u00ea c\u1ea5p 1");
        if (string.length() > 0) {
            stringBuffer.append(" m\u00e0u ").append(string);
        }
        stringBuffer.append(" \u0111\u1ec3 n\u00e2ng th\u00e0nh 1 Sao pha l\u00ea c\u1ea5p 2?");
        stringBuffer.append("\nPh\u00ed: 10 tri\u1ec7u v\u00e0ng");
        stringBuffer.append("\nT\u1ec9 l\u1ec7 th\u00e0nh c\u00f4ng: 100%");
        return stringBuffer.toString();
    }

    public static String validateStarSlotEnhancement(H h, int[] nArray) {
        int n2;
        int n3;
        int n4;
        if (ModeState.get() != 500 || h == null || nArray == null || nArray.length != 2) {
            return null;
        }
        w_0 w_02 = null;
        for (n4 = 0; n4 < nArray.length; ++n4) {
            w_0 w_03 = ModeState.at(h, nArray[n4]);
            if (ModeState.empty(w_03) || (n3 = w_03.L(107)) <= 0) continue;
            if (w_02 != null && w_02 != w_03) {
                return null;
            }
            w_02 = w_03;
        }
        if (w_02 == null) {
            return null;
        }
        n4 = w_02.L(102);
        int n5 = w_02.L(107);
        n3 = n4 + 1;
        if (n3 >= 8 && n3 <= 10 && n5 >= n3 && (n2 = w_02.L(228)) < n3) {
            return new StringBuilder().append("C\u1ea7n c\u01b0\u1eddng h\u00f3a l\u1ed7 sao pha l\u00ea th\u1ee9 ").append(n3).append(" tr\u01b0\u1edbc khi \u00e9p sao.").toString();
        }
        return null;
    }

    private static w_0 slotGear(H h, int[] nArray) {
        if (h == null || nArray == null) {
            return null;
        }
        w_0 w_02 = null;
        for (int i = 0; i < nArray.length; ++i) {
            w_0 w_03 = ModeState.at(h, nArray[i]);
            if (ModeState.empty(w_03) || w_03.cG == 1423 || w_03.cG == 1438) continue;
            if (w_03.L(107) >= 8) {
                if (w_02 != null && w_02 != w_03) {
                    return null;
                }
                w_02 = w_03;
                continue;
            }
            return null;
        }
        return w_02;
    }

    private static int selectedQty(H h, int[] nArray, int n2) {
        if (h == null || nArray == null) {
            return 0;
        }
        int n3 = 0;
        for (int i = 0; i < nArray.length; ++i) {
            w_0 w_02 = ModeState.at(h, nArray[i]);
            if (ModeState.empty(w_02) || w_02.cG != n2 || w_02.xh <= 0) continue;
            n3 += w_02.xh;
        }
        return n3;
    }

    private static int slotTarget(w_0 w_02) {
        int n2;
        if (w_02 == null) {
            return -1;
        }
        int n3 = w_02.L(107);
        int n4 = w_02.L(228);
        int n5 = n2 = n4 < 8 ? 8 : n4 + 1;
        if (n2 < 8 || n2 > 10 || n3 < n2) {
            return -1;
        }
        return n2;
    }

    private static int slotHematiteNeed(int n2) {
        if (n2 == 8) {
            return 5;
        }
        if (n2 == 9) {
            return 10;
        }
        if (n2 == 10) {
            return 20;
        }
        return 0;
    }

    private static int slotChiselNeed(int n2) {
        if (n2 == 8) {
            return 1;
        }
        if (n2 == 9) {
            return 2;
        }
        if (n2 == 10) {
            return 4;
        }
        return 0;
    }

    private static long slotGoldNeed(int n2) {
        if (n2 == 8) {
            return 50000000L;
        }
        if (n2 == 9) {
            return 100000000L;
        }
        if (n2 == 10) {
            return 200000000L;
        }
        return 0L;
    }

    private static int slotGemNeed(int n2) {
        if (n2 == 8) {
            return 10;
        }
        if (n2 == 9) {
            return 20;
        }
        if (n2 == 10) {
            return 40;
        }
        return 0;
    }

    private static int slotChance(int n2) {
        if (n2 == 8) {
            return 50;
        }
        if (n2 == 9) {
            return 30;
        }
        if (n2 == 10) {
            return 10;
        }
        return 0;
    }

    private static boolean hasOptionCapacity(w_0 w_02, int n2) {
        if (w_02 == null) {
            return false;
        }
        for (int i = 0; i < w_02.xk && i < w_02.cE.length; ++i) {
            if (w_02.cE[i] != n2) continue;
            return true;
        }
        return w_02.xk < w_02.cE.length;
    }

    private static void setSingleOption(w_0 w_02, int n2, int n3) {
        if (w_02 == null) {
            return;
        }
        int n4 = -1;
        int n5 = 0;
        while (n5 < w_02.xk && n5 < w_02.cE.length) {
            if (w_02.cE[n5] == n2) {
                if (n4 < 0) {
                    n4 = n5;
                    w_02.cF[n5] = n3;
                    ++n5;
                    continue;
                }
                for (int i = n5; i < w_02.xk - 1; ++i) {
                    w_02.cE[i] = w_02.cE[i + 1];
                    w_02.cF[i] = w_02.cF[i + 1];
                }
                --w_02.xk;
                w_02.cE[w_02.xk] = -1;
                w_02.cF[w_02.xk] = 0;
                continue;
            }
            ++n5;
        }
        if (n4 < 0 && w_02.xk < w_02.cE.length) {
            w_02.cE[w_02.xk] = n2;
            w_02.cF[w_02.xk] = n3;
            ++w_02.xk;
        }
    }

    private static String slotValidate(H h, int[] nArray) {
        w_0 w_02 = ModeState.slotGear(h, nArray);
        if (w_02 == null) {
            return "H\u00e3y ch\u1ecdn 1 trang b\u1ecb c\u00f3 l\u1ed7 sao th\u1ee9 8 tr\u1edf l\u00ean, \u0111\u00e1 Hematite v\u00e0 d\u00f9i \u0111\u1ee5c.";
        }
        int n2 = ModeState.slotTarget(w_02);
        if (n2 < 0) {
            int n3 = w_02.L(228);
            if (n3 >= 10) {
                return "Trang b\u1ecb \u0111\u00e3 c\u01b0\u1eddng h\u00f3a t\u1edbi l\u1ed7 sao pha l\u00ea th\u1ee9 10.";
            }
            return "Trang b\u1ecb ch\u01b0a c\u00f3 l\u1ed7 sao ti\u1ebfp theo \u0111\u1ec3 c\u01b0\u1eddng h\u00f3a.";
        }
        int n4 = ModeState.slotHematiteNeed(n2);
        int n5 = ModeState.slotChiselNeed(n2);
        if (ModeState.selectedQty(h, nArray, 1423) < n4) {
            return new StringBuilder().append("C\u1ea7n ").append(n4).append(" \u0111\u00e1 Hematite \u0111\u1ec3 c\u01b0\u1eddng h\u00f3a l\u1ed7 sao th\u1ee9 ").append(n2).append(".").toString();
        }
        if (ModeState.selectedQty(h, nArray, 1438) < n5) {
            return new StringBuilder().append("C\u1ea7n ").append(n5).append(" d\u00f9i \u0111\u1ee5c \u0111\u1ec3 c\u01b0\u1eddng h\u00f3a l\u1ed7 sao th\u1ee9 ").append(n2).append(".").toString();
        }
        long l2 = ModeState.slotGoldNeed(n2);
        int n6 = ModeState.slotGemNeed(n2);
        if (h.bS < l2) {
            return "Kh\u00f4ng \u0111\u1ee7 v\u00e0ng \u0111\u1ec3 c\u01b0\u1eddng h\u00f3a l\u1ed7 sao pha l\u00ea.";
        }
        if (h.xv < n6) {
            return "Kh\u00f4ng \u0111\u1ee7 ng\u1ecdc \u0111\u1ec3 c\u01b0\u1eddng h\u00f3a l\u1ed7 sao pha l\u00ea.";
        }
        if (!ModeState.hasOptionCapacity(w_02, 228)) {
            return "Trang b\u1ecb kh\u00f4ng c\u00f2n ch\u1ed7 \u0111\u1ec3 l\u01b0u d\u00f2ng c\u01b0\u1eddng h\u00f3a l\u1ed7 sao.";
        }
        return null;
    }

    private static String slotConfirm(H h, int[] nArray) {
        w_0 w_02 = ModeState.slotGear(h, nArray);
        int n2 = ModeState.slotTarget(w_02);
        if (n2 < 0) {
            return "Kh\u00f4ng th\u1ec3 c\u01b0\u1eddng h\u00f3a l\u1ed7 sao pha l\u00ea.";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("C\u01b0\u1eddng h\u00f3a l\u1ed7 sao pha l\u00ea th\u1ee9 ").append(n2).append("?");
        stringBuffer.append("\nC\u1ea7n ").append(ModeState.slotHematiteNeed(n2)).append(" Hematite + ").append(ModeState.slotChiselNeed(n2)).append(" d\u00f9i \u0111\u1ee5c");
        stringBuffer.append("\nC\u1ea7n ").append(ModeState.slotGoldNeed(n2)).append(" v\u00e0ng + ").append(ModeState.slotGemNeed(n2)).append(" ng\u1ecdc");
        stringBuffer.append("\nT\u1ec9 l\u1ec7 th\u00e0nh c\u00f4ng: ").append(ModeState.slotChance(n2)).append("%");
        stringBuffer.append("\nTh\u1ea5t b\u1ea1i v\u1eabn m\u1ea5t to\u00e0n b\u1ed9 nguy\u00ean li\u1ec7u v\u00e0 chi ph\u00ed.");
        return stringBuffer.toString();
    }

    private static boolean slotExecute(H h, int[] nArray) {
        boolean bl2;
        String string = ModeState.slotValidate(h, nArray);
        if (string != null) {
            e_0.B(string);
            return false;
        }
        w_0 w_02 = ModeState.slotGear(h, nArray);
        int n2 = ModeState.slotTarget(w_02);
        int n3 = ModeState.slotHematiteNeed(n2);
        int n4 = ModeState.slotChiselNeed(n2);
        h.bS -= ModeState.slotGoldNeed(n2);
        h.xv -= ModeState.slotGemNeed(n2);
        ModeState.consume(h, nArray, 1423, n3);
        ModeState.consume(h, nArray, 1438, n4);
        boolean bl3 = bl2 = h_0.w(100) < ModeState.slotChance(n2);
        if (bl2) {
            ModeState.setSingleOption(w_02, 228, n2);
            e_0.B(new StringBuilder().append("C\u01b0\u1eddng h\u00f3a l\u1ed7 sao pha l\u00ea th\u1ee9 ").append(n2).append(" th\u00e0nh c\u00f4ng!").toString());
        } else {
            e_0.B(new StringBuilder().append("C\u01b0\u1eddng h\u00f3a l\u1ed7 sao pha l\u00ea th\u1ee9 ").append(n2).append(" th\u1ea5t b\u1ea1i.").toString());
        }
        ModeState.save(h);
        try {
            j_0.ap(525);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return bl2;
    }

    private static int toSparkle(int n2) {
        switch (n2) {
            case 1416: {
                return 1426;
            }
            case 1417: {
                return 1427;
            }
            case 1418: {
                return 1428;
            }
            case 1419: {
                return 1429;
            }
            case 1420: {
                return 1430;
            }
            case 1421: {
                return 1431;
            }
            case 1422: {
                return 1432;
            }
            case 964: {
                return 1433;
            }
            case 965: {
                return 1434;
            }
        }
        return -1;
    }

    private static int polishSelectedId(H h, int[] nArray) {
        if (h == null || nArray == null || nArray.length == 0) {
            return -1;
        }
        int n2 = -1;
        int n3 = 0;
        int n4 = 0;
        for (int i = 0; i < nArray.length; ++i) {
            w_0 w_02 = ModeState.at(h, nArray[i]);
            if (ModeState.empty(w_02)) continue;
            if (w_02.cG == 1439) {
                if (w_02.xh <= 0) continue;
                n4 += w_02.xh;
                continue;
            }
            if (!ModeState.isC2(w_02.cG)) {
                return -2;
            }
            if (n2 < 0) {
                n2 = w_02.cG;
            } else if (w_02.cG != n2) {
                return -3;
            }
            if (w_02.xh <= 0) continue;
            n3 += w_02.xh;
        }
        if (n2 < 0) {
            return -1;
        }
        if (n3 < 2) {
            return -4;
        }
        if (n4 < 1) {
            return -5;
        }
        return n2;
    }

    private static String polishValidate(H h, int[] nArray) {
        int n2 = ModeState.polishSelectedId(h, nArray);
        if (n2 == -1) {
            return "H\u00e3y ch\u1ecdn Sao pha l\u00ea c\u1ea5p 2 v\u00e0 1 \u0111\u00e1 m\u00e0i.";
        }
        if (n2 == -2) {
            return "Ch\u1ec9 c\u00f3 th\u1ec3 d\u00f9ng Sao pha l\u00ea c\u1ea5p 2 v\u00e0 \u0111\u00e1 m\u00e0i \u0111\u1ec3 \u0111\u00e1nh b\u00f3ng.";
        }
        if (n2 == -3) {
            return "C\u00e1c Sao pha l\u00ea c\u1ea5p 2 \u0111\u01b0\u1ee3c ch\u1ecdn ph\u1ea3i c\u00f9ng lo\u1ea1i.";
        }
        if (n2 == -4) {
            return "C\u1ea7n lo\u1ea1i Sao pha l\u00ea c\u1ea5p 2 c\u00f3 t\u1eeb 2 vi\u00ean tr\u1edf l\u00ean.";
        }
        if (n2 == -5) {
            return "C\u1ea7n ch\u1ecdn 1 \u0111\u00e1 m\u00e0i \u0111\u1ec3 \u0111\u00e1nh b\u00f3ng.";
        }
        if (h.bS < 20000000L) {
            return "C\u1ea7n 20 tri\u1ec7u v\u00e0ng \u0111\u1ec3 \u0111\u00e1nh b\u00f3ng Sao pha l\u00ea.";
        }
        if (h.xv < 20) {
            return "C\u1ea7n 20 ng\u1ecdc \u0111\u1ec3 \u0111\u00e1nh b\u00f3ng Sao pha l\u00ea.";
        }
        int n3 = ModeState.toSparkle(n2);
        if (n3 < 0) {
            return "Lo\u1ea1i Sao pha l\u00ea c\u1ea5p 2 n\u00e0y ch\u01b0a th\u1ec3 \u0111\u00e1nh b\u00f3ng.";
        }
        if (ModeState.findStack(h, n3) < 0 && ModeState.findEmpty(h) < 0 && !ModeState.willFree(h, nArray, n2, 2) && !ModeState.willFree(h, nArray, 1439, 1)) {
            return "H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y, kh\u00f4ng c\u00f2n ch\u1ed7 nh\u1eadn Sao pha l\u00ea l\u1ea5p l\u00e1nh.";
        }
        return null;
    }

    private static String polishConfirm(H h, int[] nArray) {
        int n2 = ModeState.polishSelectedId(h, nArray);
        String string = ModeState.c2Color(n2);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("\u0110\u00e1nh b\u00f3ng 2 Sao pha l\u00ea c\u1ea5p 2");
        if (string.length() > 0) {
            stringBuffer.append(" m\u00e0u ").append(string);
        }
        stringBuffer.append(" th\u00e0nh 1 Sao pha l\u00ea l\u1ea5p l\u00e1nh?");
        stringBuffer.append("\nC\u1ea7n 1 \u0111\u00e1 m\u00e0i");
        stringBuffer.append("\nPh\u00ed: 20 tri\u1ec7u v\u00e0ng + 20 ng\u1ecdc");
        stringBuffer.append("\nT\u1ec9 l\u1ec7 th\u00e0nh c\u00f4ng: 50%");
        stringBuffer.append("\nTh\u1ea5t b\u1ea1i m\u1ea5t 1 Sao pha l\u00ea c\u1ea5p 2 v\u00e0 1 \u0111\u00e1 m\u00e0i.");
        return stringBuffer.toString();
    }

    private static boolean polishExecute(H h, int[] nArray) {
        boolean bl2;
        String string = ModeState.polishValidate(h, nArray);
        if (string != null) {
            e_0.B(string);
            return false;
        }
        int n2 = ModeState.polishSelectedId(h, nArray);
        int n3 = ModeState.toSparkle(n2);
        h.bS -= 20000000L;
        h.xv -= 20;
        ModeState.consume(h, nArray, 1439, 1);
        boolean bl3 = bl2 = h_0.w(100) < 50;
        if (bl2) {
            ModeState.consume(h, nArray, n2, 2);
            if (SparkleOptionFix.giveOne(h, n3)) {
                e_0.B("\u0110\u00e1nh b\u00f3ng th\u00e0nh c\u00f4ng! Nh\u1eadn 1 Sao pha l\u00ea l\u1ea5p l\u00e1nh.");
            } else {
                bl2 = false;
                e_0.B("Kh\u00f4ng th\u1ec3 nh\u1eadn Sao pha l\u00ea l\u1ea5p l\u00e1nh v\u00ec h\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y.");
            }
        } else {
            ModeState.consume(h, nArray, n2, 1);
            e_0.B("\u0110\u00e1nh b\u00f3ng th\u1ea5t b\u1ea1i, m\u1ea5t 1 Sao pha l\u00ea c\u1ea5p 2.");
        }
        ModeState.save(h);
        try {
            j_0.ap(526);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return bl2;
    }

    private static boolean isCrystalStatOption(int n2) {
        return Star10Fix.isGreenOption(n2);
    }

    private static w_0 removeGear(H h, int[] nArray) {
        if (h == null || nArray == null) {
            return null;
        }
        w_0 w_02 = null;
        for (int i = 0; i < nArray.length; ++i) {
            w_0 w_03 = ModeState.at(h, nArray[i]);
            if (ModeState.empty(w_03) || w_03.cG == 2073) continue;
            if (w_03.L(107) >= 10 && w_03.L(102) >= 10) {
                if (w_02 != null && w_02 != w_03) {
                    return null;
                }
                w_02 = w_03;
                continue;
            }
            return null;
        }
        return w_02;
    }

    private static int lastCrystalOptionIndex(w_0 w_02) {
        if (w_02 == null) {
            return -1;
        }
        int n2 = w_02.xk;
        if (n2 > w_02.cE.length) {
            n2 = w_02.cE.length;
        }
        for (int i = n2 - 1; i >= 0; --i) {
            if (!ModeState.isCrystalStatOption(w_02.cE[i])) continue;
            return i;
        }
        return -1;
    }

    private static void removeOptionAt(w_0 w_02, int n2) {
        if (w_02 == null || n2 < 0 || n2 >= w_02.xk || n2 >= w_02.cE.length) {
            return;
        }
        for (int i = n2; i < w_02.xk - 1 && i + 1 < w_02.cE.length; ++i) {
            w_02.cE[i] = w_02.cE[i + 1];
            w_02.cF[i] = w_02.cF[i + 1];
        }
        if (w_02.xk > 0) {
            --w_02.xk;
        }
        if (w_02.xk >= 0 && w_02.xk < w_02.cE.length) {
            w_02.cE[w_02.xk] = -1;
            w_02.cF[w_02.xk] = 0;
        }
    }

    private static String removeValidate(H h, int[] nArray) {
        w_0 w_02 = ModeState.removeGear(h, nArray);
        if (w_02 == null) {
            return "H\u00e3y ch\u1ecdn 1 trang b\u1ecb \u0111\u00e3 kh\u1ea3m Sao pha l\u00ea th\u1ee9 10 v\u00e0 1 M\u0169i khoan si\u00eau c\u1ea5p.";
        }
        if (ModeState.selectedQty(h, nArray, 2073) < 1) {
            return "C\u1ea7n 1 M\u0169i khoan si\u00eau c\u1ea5p \u0111\u1ec3 g\u1ee1 kh\u1ea3m Sao pha l\u00ea th\u1ee9 10.";
        }
        if (h.bS < 200000000L) {
            return "C\u1ea7n 200 tri\u1ec7u v\u00e0ng \u0111\u1ec3 g\u1ee1 kh\u1ea3m Sao pha l\u00ea th\u1ee9 10.";
        }
        if (ModeState.lastCrystalOptionIndex(w_02) < 0) {
            return "Kh\u00f4ng t\u00ecm th\u1ea5y ch\u1ec9 s\u1ed1 c\u1ee7a Sao pha l\u00ea th\u1ee9 10 tr\u00ean trang b\u1ecb.";
        }
        return null;
    }

    private static String removeConfirm(H h, int[] nArray) {
        return "G\u1ee1 kh\u1ea3m Sao pha l\u00ea th\u1ee9 10?\nC\u1ea7n 1 M\u0169i khoan si\u00eau c\u1ea5p\nPh\u00ed: 200 tri\u1ec7u v\u00e0ng\nT\u1ec9 l\u1ec7 th\u00e0nh c\u00f4ng: 80%\nTh\u1ea5t b\u1ea1i v\u1eabn m\u1ea5t M\u0169i khoan v\u00e0 v\u00e0ng.";
    }

    private static boolean removeExecute(H h, int[] nArray) {
        boolean bl2;
        String string = ModeState.removeValidate(h, nArray);
        if (string != null) {
            e_0.B(string);
            return false;
        }
        w_0 w_02 = ModeState.removeGear(h, nArray);
        h.bS -= 200000000L;
        ModeState.consume(h, nArray, 2073, 1);
        boolean bl3 = bl2 = h_0.w(100) < 80;
        if (bl2) {
            int n2 = ModeState.lastCrystalOptionIndex(w_02);
            if (n2 >= 0) {
                ModeState.removeOptionAt(w_02, n2);
                ModeState.setSingleOption(w_02, 102, 9);
                e_0.B("G\u1ee1 kh\u1ea3m Sao pha l\u00ea th\u1ee9 10 th\u00e0nh c\u00f4ng!");
            } else {
                bl2 = false;
                e_0.B("G\u1ee1 kh\u1ea3m th\u1ea5t b\u1ea1i: kh\u00f4ng t\u00ecm th\u1ea5y Sao pha l\u00ea th\u1ee9 10.");
            }
        } else {
            e_0.B("G\u1ee1 kh\u1ea3m Sao pha l\u00ea th\u1ee9 10 th\u1ea5t b\u1ea1i.");
        }
        ModeState.save(h);
        try {
            j_0.ap(527);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return bl2;
    }

    private static boolean c2Execute(H h, int[] nArray) {
        String string = ModeState.c2Validate(h, nArray);
        if (string != null) {
            e_0.B(string);
            return false;
        }
        int n2 = ModeState.crystalSelectedId(h, nArray);
        int n3 = ModeState.toC2(n2);
        h.bS -= 10000000L;
        ModeState.consume(h, nArray, n2, 20);
        ModeState.consume(h, nArray, 1423, 1);
        boolean bl2 = SparkleOptionFix.giveOne(h, n3);
        if (bl2) {
            e_0.B("N\u00e2ng c\u1ea5p Sao pha l\u00ea th\u00e0nh c\u00f4ng! Nh\u1eadn 1 Sao pha l\u00ea c\u1ea5p 2.");
        } else {
            e_0.B("Kh\u00f4ng th\u1ec3 nh\u1eadn Sao pha l\u00ea c\u1ea5p 2 v\u00ec h\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y.");
        }
        ModeState.save(h);
        try {
            j_0.ap(524);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return bl2;
    }
}


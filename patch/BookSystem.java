/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.a.H;
import a.a.e_0;
import a.a.r_0;
import a.a.w_0;
import a.a.x;
import a.aE;
import a.ai_0;
import a.bl_0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Random;
import patch.BookRuleFix;
import patch.HatMitCraftOpenFix;
import patch.HatMitMenuNative;

public final class BookSystem
implements aE {
    private static final BookSystem INSTANCE = new BookSystem();
    private static final Random RNG = new Random();
    public static final int MODE_APPRAISE = 530;
    public static final int MODE_WASH = 531;
    public static final int MODE_UPGRADE = 532;
    public static final int MODE_REPAIR = 533;
    public static final int MODE_DISASSEMBLE = 534;
    private static final int OLD_PAGE = 1281;
    private static final int COVER = 1282;
    private static final int OLD_BOOK = 1283;
    private static final int APPRAISAL_CHARM = 1284;
    private static final int STAPLER = 1285;
    private static final int SEAL = 1794;
    private static final int[] BOOK_L1 = new int[]{1044, 1211, 1212};
    private static final int[] APPRAISE_OPTIONS = new int[]{77, 103, 50, 108, 94, 14, 80, 81, 175, 5, 214, 216};
    private static boolean reflectReady;
    private static Class HC;
    private static Class WC;
    private static Class RC;
    private static Class JC;
    private static Class EC;
    private static Class XC;
    private static Field H_E;
    private static Field H_D;
    private static Field H_XV;
    private static Field H_BS;
    private static Field R_B;
    private static Field W_ID;
    private static Field W_QTY;
    private static Field W_XI;
    private static Field W_XJ;
    private static Field W_COUNT;
    private static Field W_OPT;
    private static Field W_VAL;
    private static Method R_GET;
    private static Method R_SAVE;
    private static Method W_EMPTY;
    private static Method W_CLEAR;
    private static Method W_ADD;
    private static Method W_GET;
    private static Method W_CREATE;
    private static Method J_OPEN;
    private static Method E_MSG;
    private static Method X_SAVE;
    private static Object trackedBook;
    private static long durabilityMark;
    private static long nextDurabilityCheck;

    private BookSystem() {
    }

    private static synchronized boolean initReflect() {
        return true;
    }

    public static boolean openHatMitMenuIf590(int n2) {
        if (n2 == 592) {
            BookSystem.openBookMenu();
            return true;
        }
        if (n2 != 590) {
            return false;
        }
        O o = new O("Ch\u1ee9c n\u0103ng Pha l\u00ea");
        BookSystem.add(o, "G\u1ee1 ng\u1ecdc \u0111\u00e3\nkh\u1ea3m", 100);
        BookSystem.add(o, "\u00c9p sao\ntrang b\u1ecb", 101);
        BookSystem.add(o, "Pha l\u00ea h\u00f3a\ntrang b\u1ecb", 102);
        BookSystem.add(o, "N\u00e2ng c\u1ea5p\nSao pha l\u00ea", 103);
        BookSystem.add(o, "\u0110\u00e1nh b\u00f3ng\nSao pha l\u00ea", 104);
        BookSystem.add(o, "C\u01b0\u1eddng h\u00f3a\nL\u1ed7 sao\npha l\u00ea", 105);
        BookSystem.add(o, "T\u1ea1o \u0111\u00e1\nHematite", 106);
        BookSystem.showMenu(o);
        return true;
    }

    public static Object appendHatMitBookMenu(Object object, int n2, int n3) {
        return HatMitMenuNative.append(object, n2, n3);
    }

    private static void openBookMenu() {
        O o = new O("S\u00e1ch Tuy\u1ec7t K\u1ef9");
        BookSystem.add(o, "\u0110\u00f3ng th\u00e0nh\nS\u00e1ch c\u0169", 200);
        BookSystem.add(o, "\u0110\u1ed5i S\u00e1ch\nTuy\u1ec7t K\u1ef9", 201);
        BookSystem.add(o, "Gi\u00e1m \u0111\u1ecbnh\nS\u00e1ch", 202);
        BookSystem.add(o, "T\u1ea9y\nS\u00e1ch", 203);
        BookSystem.add(o, "N\u00e2ng S\u00e1ch\nTuy\u1ec7t K\u1ef9", 204);
        BookSystem.add(o, "H\u1ed3i ph\u1ee5c\nS\u00e1ch", 205);
        BookSystem.add(o, "Ph\u00e2n r\u00e3\nS\u00e1ch", 206);
        BookSystem.showMenu(o);
    }

    private static void add(O o, String string, int n2) {
        o.b(new bl_0(string, INSTANCE, n2, null));
    }

    private static void showMenu(O o) {
        HatMitCraftOpenFix.showMenu(ai_0.var_a_aD_a, o);
    }

    public void a(int n2, Object object) {
        switch (n2) {
            case 100: {
                BookSystem.open(527);
                return;
            }
            case 101: {
                BookSystem.open(500);
                return;
            }
            case 102: {
                BookSystem.open(501);
                return;
            }
            case 103: {
                BookSystem.open(524);
                return;
            }
            case 104: {
                BookSystem.open(526);
                return;
            }
            case 105: {
                BookSystem.open(525);
                return;
            }
            case 106: {
                BookSystem.open(523);
                return;
            }
            case 107: {
                BookSystem.openBookMenu();
                return;
            }
            case 200: {
                BookSystem.showCraftOldBook();
                return;
            }
            case 201: {
                BookSystem.showExchangeBook();
                return;
            }
            case 202: {
                BookSystem.open(530);
                return;
            }
            case 203: {
                BookSystem.open(531);
                return;
            }
            case 204: {
                BookSystem.open(532);
                return;
            }
            case 205: {
                BookSystem.open(533);
                return;
            }
            case 206: {
                BookSystem.open(534);
                return;
            }
            case 300: {
                BookSystem.craftOldBook();
                return;
            }
            case 301: {
                BookSystem.exchangeBook(false);
                return;
            }
            case 302: {
                BookSystem.exchangeBook(true);
                return;
            }
        }
    }

    private static void showCraftOldBook() {
        BookSystem.open(535);
    }

    private static void showExchangeBook() {
        BookSystem.open(536);
    }

    private static void craftOldBook() {
        Object object = BookSystem.player();
        if (object == null || BookSystem.count(object, 1281) < 9999 || BookSystem.count(object, 1282) < 1) {
            return;
        }
        if (!BookSystem.canGive(object, 1283)) {
            BookSystem.msg("C\u1ea7n 1 \u00f4 tr\u1ed1ng trong h\u00e0nh trang.");
            return;
        }
        boolean bl2 = BookSystem.roll(20);
        if (bl2) {
            BookSystem.consume(object, 1281, 9999);
            BookSystem.consume(object, 1282, 1);
            BookSystem.giveStack(object, 1283, 1, true);
            BookSystem.msg("Ch\u1ebf t\u1ea1o Cu\u1ed1n s\u00e1ch c\u0169 th\u00e0nh c\u00f4ng!");
        } else {
            BookSystem.consume(object, 1281, 99);
            BookSystem.consume(object, 1282, 1);
            BookSystem.msg("Ch\u1ebf t\u1ea1o th\u1ea5t b\u1ea1i. M\u1ea5t 99 Trang s\u00e1ch c\u0169 v\u00e0 1 B\u00eca s\u00e1ch.");
        }
        BookSystem.save(object);
    }

    private static void exchangeBook(boolean bl2) {
        boolean bl3;
        Object object = BookSystem.player();
        if (object == null) {
            return;
        }
        if (BookSystem.count(object, 1283) < 10 || BookSystem.count(object, 1285) < 1 || bl2 && BookSystem.count(object, 1794) < 1) {
            BookSystem.msg("B\u1ea1n kh\u00f4ng \u0111\u1ee7 nguy\u00ean li\u1ec7u \u0111\u1ec3 \u0111\u1ed5i s\u00e1ch.");
            return;
        }
        int n2 = BookSystem.findEmpty(object);
        if (n2 < 0) {
            BookSystem.msg("C\u1ea7n 1 \u00f4 tr\u1ed1ng trong h\u00e0nh trang.");
            return;
        }
        boolean bl4 = bl3 = bl2 || BookSystem.roll(20);
        if (bl3) {
            BookSystem.consume(object, 1283, 10);
            BookSystem.consume(object, 1285, 1);
            if (bl2) {
                BookSystem.consume(object, 1794, 1);
            }
            int n3 = BookRuleFix.bookId(object);
            Object object2 = BookSystem.create(n3, 1);
            BookSystem.resetOptions(object2);
            int n4 = 1;
            if (bl2 && BookSystem.roll(20)) {
                n4 = 1 + BookSystem.rnd(3);
            }
            for (int i = 0; i < n4; ++i) {
                BookSystem.addOpt(object2, 217, 0);
            }
            BookSystem.addOpt(object2, 21, 40);
            BookSystem.addOpt(object2, 30, 0);
            BookSystem.addOpt(object2, 87, 0);
            BookSystem.addOpt(object2, 219, 5);
            BookSystem.addOpt(object2, 212, 1000);
            BookSystem.setBag(object, n2, object2);
            BookSystem.msg("\u0110\u1ed5i S\u00e1ch Tuy\u1ec7t K\u1ef9 th\u00e0nh c\u00f4ng!");
        } else {
            BookSystem.consume(object, 1283, 5);
            BookSystem.consume(object, 1285, 1);
            BookSystem.msg("\u0110\u1ed5i S\u00e1ch Tuy\u1ec7t K\u1ef9 th\u1ea5t b\u1ea1i.");
        }
        BookSystem.save(object);
    }

    public static boolean isBookMode(int n2) {
        return n2 >= 530 && n2 <= 534;
    }

    public static String guide(int n2) {
        switch (n2) {
            case 530: {
                return "V\u00e0o h\u00e0nh trang\nCh\u1ecdn S\u00e1ch Tuy\u1ec7t K\u1ef9\nCh\u1ecdn 1 B\u00f9a gi\u00e1m \u0111\u1ecbnh\nSau \u0111\u00f3 ch\u1ecdn 'N\u00e2ng c\u1ea5p'";
            }
            case 531: {
                return "V\u00e0o h\u00e0nh trang\nCh\u1ecdn 1 S\u00e1ch Tuy\u1ec7t K\u1ef9 \u0111\u00e3 gi\u00e1m \u0111\u1ecbnh\nSau \u0111\u00f3 ch\u1ecdn 'N\u00e2ng c\u1ea5p'";
            }
            case 532: {
                return "V\u00e0o h\u00e0nh trang\nCh\u1ecdn S\u00e1ch Tuy\u1ec7t K\u1ef9 1\nCh\u1ecdn 10 K\u00ecm b\u1ea5m gi\u1ea5y\nSau \u0111\u00f3 ch\u1ecdn 'N\u00e2ng c\u1ea5p'";
            }
            case 533: {
                return "V\u00e0o h\u00e0nh trang\nCh\u1ecdn S\u00e1ch Tuy\u1ec7t K\u1ef9 c\u00f3 \u0111\u1ed9 b\u1ec1n d\u01b0\u1edbi 1000\nSau \u0111\u00f3 ch\u1ecdn 'N\u00e2ng c\u1ea5p'";
            }
            case 534: {
                return "V\u00e0o h\u00e0nh trang\nCh\u1ecdn 1 S\u00e1ch Tuy\u1ec7t K\u1ef9\nSau \u0111\u00f3 ch\u1ecdn 'N\u00e2ng c\u1ea5p'";
            }
        }
        return "";
    }

    public static String intro(int n2) {
        switch (n2) {
            case 530: {
                return "Ta s\u1ebd ph\u00f9 ph\u00e9p\ngi\u00e1m \u0111\u1ecbnh s\u00e1ch \u0111\u00f3 cho ng\u01b0\u01a1i";
            }
            case 531: {
                return "Ta s\u1ebd ph\u00f9 ph\u00e9p\nt\u1ea9y s\u00e1ch \u0111\u00f3 cho ng\u01b0\u01a1i";
            }
            case 532: {
                return "Ta s\u1ebd ph\u00f9 ph\u00e9p\nn\u00e2ng c\u1ea5p S\u00e1ch Tuy\u1ec7t K\u1ef9 cho ng\u01b0\u01a1i";
            }
            case 533: {
                return "Ta s\u1ebd ph\u00f9 ph\u00e9p\nph\u1ee5c h\u1ed3i s\u00e1ch cho ng\u01b0\u01a1i";
            }
            case 534: {
                return "Ta s\u1ebd ph\u00f9 ph\u00e9p\nph\u00e2n r\u00e3 s\u00e1ch \u0111\u00f3 cho ng\u01b0\u01a1i";
            }
        }
        return "";
    }

    public static String validate(int n2, Object object, int[] nArray) {
        if (object == null) {
            return "Kh\u00f4ng t\u00ecm th\u1ea5y nh\u00e2n v\u1eadt.";
        }
        if (n2 == 530) {
            if (nArray == null || nArray.length != 2) {
                return "C\u1ea7n S\u00e1ch Tuy\u1ec7t K\u1ef9 v\u00e0 B\u00f9a gi\u00e1m \u0111\u1ecbnh.";
            }
            Object object2 = null;
            Object object3 = null;
            for (int i = 0; i < nArray.length; ++i) {
                Object object4 = BookSystem.at(object, nArray[i]);
                if (BookSystem.isBook(object4)) {
                    object2 = object4;
                    continue;
                }
                if (!BookSystem.isId(object4, 1284)) continue;
                object3 = object4;
            }
            if (object2 == null || object3 == null) {
                return "C\u1ea7n S\u00e1ch Tuy\u1ec7t K\u1ef9 v\u00e0 B\u00f9a gi\u00e1m \u0111\u1ecbnh.";
            }
            if (BookSystem.hasAppraisalPlaceholder(object2, 217) <= 0) {
                return "S\u00e1ch n\u00e0y \u0111\u00e3 \u0111\u01b0\u1ee3c gi\u00e1m \u0111\u1ecbnh.";
            }
            return null;
        }
        if (n2 == 531) {
            if (nArray == null || nArray.length != 1) {
                return "C\u1ea7n 1 S\u00e1ch Tuy\u1ec7t K\u1ef9 \u0111\u1ec3 t\u1ea9y.";
            }
            Object object5 = BookSystem.at(object, nArray[0]);
            if (!BookSystem.isBook(object5)) {
                return "C\u1ea7n 1 S\u00e1ch Tuy\u1ec7t K\u1ef9 \u0111\u1ec3 t\u1ea9y.";
            }
            if (BookSystem.opt(object5, 219) <= 0 || BookSystem.opt(object5, 217) > 0) {
                return "Kh\u00f4ng th\u1ec3 th\u1ef1c hi\u1ec7n.";
            }
            return null;
        }
        if (n2 == 532) {
            if (nArray == null || nArray.length != 2) {
                return "C\u1ea7n S\u00e1ch Tuy\u1ec7t K\u1ef9 1 v\u00e0 10 K\u00ecm b\u1ea5m gi\u1ea5y.";
            }
            Object object6 = null;
            Object object7 = null;
            for (int i = 0; i < nArray.length; ++i) {
                Object object8 = BookSystem.at(object, nArray[i]);
                if (BookSystem.isBook1(object8)) {
                    object6 = object8;
                    continue;
                }
                if (!BookSystem.isId(object8, 1285)) continue;
                object7 = object8;
            }
            if (object6 == null || object7 == null || BookSystem.qty(object7) < 10) {
                return "C\u1ea7n S\u00e1ch Tuy\u1ec7t K\u1ef9 1 v\u00e0 10 K\u00ecm b\u1ea5m gi\u1ea5y.";
            }
            return null;
        }
        if (n2 == 533) {
            if (nArray == null || nArray.length != 1) {
                return "C\u1ea7n 1 S\u00e1ch Tuy\u1ec7t K\u1ef9 h\u1ecfng \u0111\u1ec3 ph\u1ee5c h\u1ed3i.";
            }
            Object object9 = BookSystem.at(object, nArray[0]);
            if (!BookSystem.isBook(object9) || BookSystem.opt(object9, 212) >= 1000) {
                return "C\u1ea7n 1 S\u00e1ch Tuy\u1ec7t K\u1ef9 h\u1ecfng \u0111\u1ec3 ph\u1ee5c h\u1ed3i.";
            }
            int n3 = BookSystem.repairGem(BookSystem.opt(object9, 212));
            if (BookSystem.gems(object) < n3) {
                return new StringBuilder().append("Kh\u00f4ng \u0111\u1ee7 ng\u1ecdc \u0111\u1ec3 ph\u1ee5c h\u1ed3i s\u00e1ch. C\u1ea7n ").append(n3).append(" ng\u1ecdc.").toString();
            }
            return null;
        }
        if (n2 == 534) {
            if (nArray == null || nArray.length != 1) {
                return "Kh\u00f4ng t\u00ecm th\u1ea5y v\u1eadt ph\u1ea9m.";
            }
            Object object10 = BookSystem.at(object, nArray[0]);
            if (!BookSystem.isBook(object10)) {
                return "Kh\u00f4ng t\u00ecm th\u1ea5y v\u1eadt ph\u1ea9m.";
            }
            if (BookSystem.gold(object) < 30000000L) {
                return "C\u1ea7n c\u00f3 30 tri\u1ec7u v\u00e0ng \u0111\u1ec3 ph\u00e2n r\u00e3 s\u00e1ch.";
            }
            if (!BookSystem.canGiveAfter(object, object10, 1283)) {
                return "H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y.";
            }
            return null;
        }
        return null;
    }

    public static String confirmText(int n2, Object object, int[] nArray) {
        if (n2 == 530) {
            return "Gi\u00e1m \u0111\u1ecbnh S\u00e1ch Tuy\u1ec7t K\u1ef9?\nC\u1ea7n 1 B\u00f9a gi\u00e1m \u0111\u1ecbnh";
        }
        if (n2 == 531) {
            Object object2 = BookSystem.at(object, nArray[0]);
            return new StringBuilder().append("T\u1ea9y S\u00e1ch Tuy\u1ec7t K\u1ef9?\nS\u1ed1 l\u1ea7n t\u1ea9y c\u00f2n l\u1ea1i: ").append(object2 == null ? 0 : BookSystem.opt(object2, 219)).toString();
        }
        if (n2 == 532) {
            return "N\u00e2ng c\u1ea5p S\u00e1ch Tuy\u1ec7t K\u1ef9 1?\nC\u1ea7n 10 K\u00ecm b\u1ea5m gi\u1ea5y\nT\u1ec9 l\u1ec7 th\u00e0nh c\u00f4ng: 10%\nTh\u1ea5t b\u1ea1i m\u1ea5t 10 K\u00ecm b\u1ea5m gi\u1ea5y";
        }
        if (n2 == 533) {
            Object object3 = BookSystem.at(object, nArray[0]);
            int n3 = object3 == null ? 1000 : BookSystem.opt(object3, 212);
            return new StringBuilder().append("Ph\u1ee5c h\u1ed3i S\u00e1ch Tuy\u1ec7t K\u1ef9?\n").append(1000 - n3).append(" \u0111i\u1ec3m \u0111\u1ed9 b\u1ec1n c\u1ea7n h\u1ed3i ph\u1ee5c\nC\u1ea7n ").append(BookSystem.repairGem(n3)).append(" ng\u1ecdc").toString();
        }
        if (n2 == 534) {
            return "Ph\u00e2n r\u00e3 s\u00e1ch\nNh\u1eadn l\u1ea1i 5 Cu\u1ed1n s\u00e1ch c\u0169\nPh\u00ed r\u00e3 30 tri\u1ec7u v\u00e0ng";
        }
        return "X\u00e1c nh\u1eadn";
    }

    public static boolean execute(int n2, Object object, int[] nArray) {
        String string = BookSystem.validate(n2, object, nArray);
        if (string != null) {
            BookSystem.msg(string);
            return false;
        }
        if (n2 == 530) {
            Object object2;
            Object object3 = null;
            for (int i = 0; i < nArray.length; ++i) {
                object2 = BookSystem.at(object, nArray[i]);
                if (!BookSystem.isBook(object2)) continue;
                object3 = object2;
            }
            if (object3 == null) {
                return false;
            }
            int[] nArray2 = BookSystem.optIds(object3);
            object2 = BookSystem.optVals(object3);
            int n3 = BookSystem.optCount(object3);
            for (int i = 0; i < n3; ++i) {
                if (nArray2[i] != 217) continue;
                int n4 = APPRAISE_OPTIONS[BookSystem.rnd(APPRAISE_OPTIONS.length)];
                int n5 = 1 + BookSystem.rnd(3);
                int n6 = 10 / n5;
                if (n6 < 1) {
                    n6 = 1;
                }
                nArray2[i] = n4;
                object2[i] = 1 + BookSystem.rnd(n6);
            }
            BookSystem.consume(object, 1284, 1);
            BookSystem.save(object);
            BookSystem.msg("Gi\u00e1m \u0111\u1ecbnh S\u00e1ch Tuy\u1ec7t K\u1ef9 th\u00e0nh c\u00f4ng.");
            BookSystem.open(530);
            return true;
        }
        if (n2 == 531) {
            Object object4 = BookSystem.at(object, nArray[0]);
            int[] nArray3 = BookSystem.optIds(object4);
            int[] nArray4 = BookSystem.optVals(object4);
            int n7 = BookSystem.optCount(object4);
            for (int i = 0; i < n7 && nArray3[i] != 21; ++i) {
                nArray3[i] = 217;
                nArray4[i] = 0;
            }
            BookSystem.changeOpt(object4, 219, -1);
            BookSystem.save(object);
            BookSystem.msg("T\u1ea9y S\u00e1ch Tuy\u1ec7t K\u1ef9 th\u00e0nh c\u00f4ng.");
            BookSystem.open(531);
            return true;
        }
        if (n2 == 532) {
            boolean bl2;
            Object object5 = null;
            for (bl2 = false; bl2 < nArray.length; bl2 += 1) {
                Object object6 = BookSystem.at(object, nArray[bl2]);
                if (!BookSystem.isBook1(object6)) continue;
                object5 = object6;
            }
            BookSystem.consumeSelected(object, nArray, 1285, 10);
            bl2 = BookSystem.roll(10);
            if (bl2 && object5 != null) {
                BookSystem.setId(object5, BookSystem.toBook2(BookSystem.id(object5)));
                BookSystem.msg("N\u00e2ng c\u1ea5p S\u00e1ch Tuy\u1ec7t K\u1ef9 th\u00e0nh c\u00f4ng!");
            } else {
                BookSystem.msg("N\u00e2ng c\u1ea5p S\u00e1ch Tuy\u1ec7t K\u1ef9 th\u1ea5t b\u1ea1i.");
            }
            BookSystem.save(object);
            BookSystem.open(532);
            return bl2;
        }
        if (n2 == 533) {
            Object object7 = BookSystem.at(object, nArray[0]);
            int n8 = BookSystem.repairGem(BookSystem.opt(object7, 212));
            BookSystem.setGems(object, BookSystem.gems(object) - n8);
            BookSystem.setOpt(object7, 212, 1000);
            BookSystem.save(object);
            BookSystem.msg("Ph\u1ee5c h\u1ed3i S\u00e1ch Tuy\u1ec7t K\u1ef9 th\u00e0nh c\u00f4ng.");
            BookSystem.open(533);
            return true;
        }
        if (n2 == 534) {
            Object object8 = BookSystem.at(object, nArray[0]);
            BookSystem.giveStack(BookRuleFix.chargeAndClear(object, object8), 1283, 5, true);
            BookSystem.save(object);
            BookSystem.msg("Ph\u00e2n r\u00e3 s\u00e1ch th\u00e0nh c\u00f4ng. Nh\u1eadn 5 Cu\u1ed1n s\u00e1ch c\u0169.");
            BookSystem.open(534);
            return true;
        }
        return false;
    }

    public static void tickDurability() {
        long l2 = System.currentTimeMillis();
        if (l2 < nextDurabilityCheck) {
            return;
        }
        nextDurabilityCheck = l2 + 1000L;
        Object object = BookSystem.player();
        if (object == null) {
            trackedBook = null;
            durabilityMark = 0L;
            return;
        }
        Object[] objectArray = BookSystem.equips(object);
        if (objectArray == null || objectArray.length <= 10 || !BookSystem.isBook(objectArray[10])) {
            trackedBook = null;
            durabilityMark = 0L;
            return;
        }
        Object object2 = objectArray[10];
        if (object2 != trackedBook) {
            trackedBook = object2;
            durabilityMark = l2;
            return;
        }
        int n2 = BookSystem.opt(object2, 212);
        if (n2 <= 0) {
            durabilityMark = l2;
            return;
        }
        if (durabilityMark <= 0L) {
            durabilityMark = l2;
            return;
        }
        long l3 = l2 - durabilityMark;
        if (l3 < 60000L) {
            return;
        }
        int n3 = (int)(l3 / 60000L);
        if (n3 > n2) {
            n3 = n2;
        }
        BookSystem.setOpt(object2, 212, n2 - n3);
        durabilityMark += (long)n3 * 60000L;
        BookSystem.save(object);
        if (n2 - n3 <= 0) {
            BookSystem.msg("S\u00e1ch Tuy\u1ec7t K\u1ef9 \u0111\u00e3 h\u1ebft \u0111\u1ed9 b\u1ec1n.");
        }
    }

    private static int rnd(int n2) {
        return n2 <= 1 ? 0 : RNG.nextInt(n2);
    }

    private static boolean roll(int n2) {
        return BookSystem.rnd(100) < n2;
    }

    private static boolean isBook1Id(int n2) {
        return n2 == 1044 || n2 == 1211 || n2 == 1212;
    }

    private static boolean isBook2Id(int n2) {
        return n2 == 1278 || n2 == 1279 || n2 == 1280;
    }

    private static int toBook2(int n2) {
        return n2 == 1044 ? 1278 : (n2 == 1211 ? 1279 : (n2 == 1212 ? 1280 : n2));
    }

    private static boolean isBook(Object object) {
        return object != null && !BookSystem.empty(object) && (BookSystem.isBook1Id(BookSystem.id(object)) || BookSystem.isBook2Id(BookSystem.id(object)));
    }

    private static boolean isBook1(Object object) {
        return object != null && !BookSystem.empty(object) && BookSystem.isBook1Id(BookSystem.id(object));
    }

    private static boolean isId(Object object, int n2) {
        return object != null && !BookSystem.empty(object) && BookSystem.id(object) == n2;
    }

    private static Object player() {
        return r_0.a().var_a_a_H_b;
    }

    private static Object[] bag(Object object) {
        return ((H)object).e;
    }

    private static Object[] equips(Object object) {
        return ((H)object).d;
    }

    private static Object at(Object object, int n2) {
        Object[] objectArray = BookSystem.bag(object);
        return objectArray != null && n2 >= 0 && n2 < objectArray.length ? objectArray[n2] : null;
    }

    private static void setBag(Object object, int n2, Object object2) {
        try {
            Object[] objectArray = BookSystem.bag(object);
            objectArray[n2] = object2;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean empty(Object object) {
        if (object == null) {
            return true;
        }
        return ((w_0)object).av();
    }

    private static int id(Object object) {
        return ((w_0)object).cG;
    }

    private static void setId(Object object, int n2) {
        ((w_0)object).cG = n2;
    }

    private static int qty(Object object) {
        return ((w_0)object).xh;
    }

    private static void setQty(Object object, int n2) {
        ((w_0)object).xh = n2;
    }

    private static int opt(Object object, int n2) {
        return ((w_0)object).L(n2);
    }

    private static int[] optIds(Object object) {
        return ((w_0)object).cE;
    }

    private static int[] optVals(Object object) {
        return ((w_0)object).cF;
    }

    private static int optCount(Object object) {
        return ((w_0)object).xk;
    }

    private static void addOpt(Object object, int n2, int n3) {
        ((w_0)object).v(n2, n3);
    }

    private static void clear(Object object) {
        ((w_0)object).clear();
    }

    private static Object create(int n2, int n3) {
        return w_0.b(n2, n3, -1, 0);
    }

    private static void resetOptions(Object object) {
        ((w_0)object).xk = 0;
        ((w_0)object).xi = -1;
        ((w_0)object).xj = 0;
        Arrays.fill(((w_0)object).cE, -1);
        Arrays.fill(((w_0)object).cF, 0);
    }

    private static void setOpt(Object object, int n2, int n3) {
        int[] nArray = BookSystem.optIds(object);
        int[] nArray2 = BookSystem.optVals(object);
        int n4 = BookSystem.optCount(object);
        if (n4 > nArray.length) {
            n4 = nArray.length;
        }
        for (int i = 0; i < n4; ++i) {
            if (nArray[i] != n2) continue;
            nArray2[i] = n3;
            return;
        }
        BookSystem.addOpt(object, n2, n3);
    }

    private static void changeOpt(Object object, int n2, int n3) {
        BookSystem.setOpt(object, n2, BookSystem.opt(object, n2) + n3);
    }

    private static int count(Object object, int n2) {
        Object[] objectArray = BookSystem.bag(object);
        int n3 = 0;
        if (objectArray != null) {
            for (int i = 0; i < objectArray.length; ++i) {
                if (!BookSystem.isId(objectArray[i], n2)) continue;
                n3 += BookSystem.qty(objectArray[i]);
            }
        }
        return n3;
    }

    private static int findEmpty(Object object) {
        Object[] objectArray = BookSystem.bag(object);
        if (objectArray == null) {
            return -1;
        }
        for (int i = 0; i < objectArray.length; ++i) {
            if (objectArray[i] != null && !BookSystem.empty(objectArray[i])) continue;
            return i;
        }
        return -1;
    }

    private static int findStack(Object object, int n2) {
        Object[] objectArray = BookSystem.bag(object);
        if (objectArray == null) {
            return -1;
        }
        for (int i = 0; i < objectArray.length; ++i) {
            if (!BookSystem.isId(objectArray[i], n2)) continue;
            return i;
        }
        return -1;
    }

    private static boolean canGive(Object object, int n2) {
        return BookSystem.findStack(object, n2) >= 0 || BookSystem.findEmpty(object) >= 0;
    }

    private static boolean canGiveAfter(Object object, Object object2, int n2) {
        return BookSystem.findStack(object, n2) >= 0 || object2 != null && BookSystem.qty(object2) <= 1 || BookSystem.findEmpty(object) >= 0;
    }

    private static void consume(Object object, int n2, int n3) {
        Object[] objectArray = BookSystem.bag(object);
        if (objectArray == null) {
            return;
        }
        int n4 = n3;
        for (int i = 0; i < objectArray.length && n4 > 0; ++i) {
            Object object2 = objectArray[i];
            if (!BookSystem.isId(object2, n2)) continue;
            int n5 = Math.min(BookSystem.qty(object2), n4);
            BookSystem.setQty(object2, BookSystem.qty(object2) - n5);
            n4 -= n5;
            if (BookSystem.qty(object2) > 0) continue;
            BookSystem.clear(object2);
        }
    }

    private static void consumeSelected(Object object, int[] nArray, int n2, int n3) {
        int n4 = n3;
        for (int i = 0; i < nArray.length && n4 > 0; ++i) {
            Object object2 = BookSystem.at(object, nArray[i]);
            if (!BookSystem.isId(object2, n2)) continue;
            int n5 = Math.min(BookSystem.qty(object2), n4);
            BookSystem.setQty(object2, BookSystem.qty(object2) - n5);
            n4 -= n5;
            if (BookSystem.qty(object2) > 0) continue;
            BookSystem.clear(object2);
        }
    }

    private static boolean giveStack(Object object, int n2, int n3, boolean bl2) {
        int n4 = BookSystem.findStack(object, n2);
        if (n4 >= 0) {
            Object object2 = BookSystem.at(object, n4);
            BookSystem.setQty(object2, BookSystem.qty(object2) + n3);
            return true;
        }
        int n5 = BookSystem.findEmpty(object);
        if (n5 < 0) {
            return false;
        }
        Object object3 = BookSystem.create(n2, n3);
        if (object3 == null) {
            return false;
        }
        if (bl2) {
            BookSystem.addOpt(object3, 30, 0);
        }
        BookSystem.setBag(object, n5, object3);
        return true;
    }

    private static int repairGem(int n2) {
        int n3 = (1000 - n2) * 50 / 1000;
        return n3 < 5 ? 5 : n3;
    }

    private static int gems(Object object) {
        return ((H)object).xv;
    }

    private static void setGems(Object object, int n2) {
        ((H)object).xv = n2;
    }

    private static long gold(Object object) {
        return ((H)object).bS;
    }

    private static void save(Object object) {
        if (object != null) {
            x.b((H)object, true);
            r_0.a().fL();
        }
    }

    private static void open(int n2) {
        HatMitCraftOpenFix.open(n2);
    }

    private static void msg(String string) {
        e_0.B(string);
    }

    private static int hasAppraisalPlaceholder(Object object, int n2) {
        int[] nArray = BookSystem.optIds(object);
        if (nArray != null) {
            int n3 = BookSystem.optCount(object);
            n3 = Math.min(n3, nArray.length);
            for (int i = 0; i < n3; ++i) {
                if (nArray[i] != n2) continue;
                return 1;
            }
        }
        return 0;
    }
}


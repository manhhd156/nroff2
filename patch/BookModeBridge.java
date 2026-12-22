/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.e_0;
import a.a.j_0;
import a.a.r_0;
import a.a.w_0;
import a.a.x;
import java.util.Random;
import patch.BookSystem;
import patch.ModeState;

public final class BookModeBridge {
    public static final int MODE_CRAFT_OLD_BOOK = 535;
    public static final int MODE_EXCHANGE_BOOK = 536;
    private static final int OLD_PAGE = 1281;
    private static final int COVER = 1282;
    private static final int OLD_BOOK = 1283;
    private static final int STAPLER = 1285;
    private static final int SEAL = 1794;
    private static final int APPRAISAL_CHARM = 1284;
    private static final int APPRAISAL_PLACEHOLDER = 217;
    private static final int[] APPRAISAL_OPTIONS = new int[]{77, 103, 50, 108, 94, 14, 80, 81, 175, 5, 214, 216};
    private static final Random RNG = new Random();

    private BookModeBridge() {
    }

    public static boolean isMode(int n2) {
        return n2 == 535 || n2 == 536;
    }

    public static void open(int n2) {
        if (BookModeBridge.isMode(n2)) {
            j_0.ap(n2);
        }
    }

    private static String extraIntro() {
        int n2 = ModeState.get();
        if (n2 == 535) {
            return "Ta s\u1ebd \u0111\u00f3ng c\u00e1c Trang s\u00e1ch c\u0169 th\u00e0nh m\u1ed9t Cu\u1ed1n s\u00e1ch c\u0169 cho ng\u01b0\u01a1i.";
        }
        if (n2 == 536) {
            return "Ta s\u1ebd \u0111\u1ed5i Cu\u1ed1n s\u00e1ch c\u0169 th\u00e0nh S\u00e1ch Tuy\u1ec7t K\u1ef9 cho ng\u01b0\u01a1i.";
        }
        return "";
    }

    private static String extraGuide() {
        int n2 = ModeState.get();
        if (n2 == 535) {
            return "V\u00e0o h\u00e0nh trang\nCh\u1ecdn 9999 Trang s\u00e1ch c\u0169\nCh\u1ecdn 1 B\u00eca s\u00e1ch\nSau \u0111\u00f3 ch\u1ecdn 'N\u00e2ng c\u1ea5p'";
        }
        if (n2 == 536) {
            return "V\u00e0o h\u00e0nh trang\nCh\u1ecdn 10 Cu\u1ed1n s\u00e1ch c\u0169\nCh\u1ecdn 1 K\u00ecm b\u1ea5m gi\u1ea5y\nC\u00f3 th\u1ec3 ch\u1ecdn th\u00eam 1 Con d\u1ea5u\nSau \u0111\u00f3 ch\u1ecdn 'N\u00e2ng c\u1ea5p'";
        }
        return "";
    }

    private static H player(Object object) {
        return object instanceof H ? (H)object : null;
    }

    private static w_0[] bag(H h) {
        return h == null ? null : h.e;
    }

    private static boolean empty(w_0 w_02) {
        return w_02 == null || w_02.av();
    }

    private static w_0 at(H h, int n2) {
        w_0[] w_0Array = BookModeBridge.bag(h);
        return w_0Array != null && n2 >= 0 && n2 < w_0Array.length ? w_0Array[n2] : null;
    }

    private static int selectedQty(H h, int[] nArray, int n2) {
        if (nArray == null) {
            return 0;
        }
        long l2 = 0L;
        for (int i = 0; i < nArray.length; ++i) {
            w_0 w_02 = BookModeBridge.at(h, nArray[i]);
            if (BookModeBridge.empty(w_02) || w_02.cG != n2 || w_02.xh <= 0) continue;
            l2 += (long)w_02.xh;
        }
        return l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
    }

    private static boolean validSelection(H h, int[] nArray, int[] nArray2) {
        if (nArray == null || nArray.length == 0) {
            return false;
        }
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i] < 0) {
                return false;
            }
            for (int j = 0; j < i; ++j) {
                if (nArray[j] != nArray[i]) continue;
                return false;
            }
            w_0 w_02 = BookModeBridge.at(h, nArray[i]);
            if (BookModeBridge.empty(w_02)) {
                return false;
            }
            boolean bl2 = false;
            for (int j = 0; j < nArray2.length; ++j) {
                if (w_02.cG != nArray2[j]) continue;
                bl2 = true;
                break;
            }
            if (bl2) continue;
            return false;
        }
        return true;
    }

    private static int emptySlot(H h) {
        w_0[] w_0Array = BookModeBridge.bag(h);
        if (w_0Array == null) {
            return -1;
        }
        for (int i = 0; i < w_0Array.length; ++i) {
            if (!BookModeBridge.empty(w_0Array[i])) continue;
            return i;
        }
        return -1;
    }

    private static int stackSlot(H h, int n2) {
        w_0[] w_0Array = BookModeBridge.bag(h);
        if (w_0Array == null) {
            return -1;
        }
        for (int i = 0; i < w_0Array.length; ++i) {
            if (BookModeBridge.empty(w_0Array[i]) || w_0Array[i].cG != n2) continue;
            return i;
        }
        return -1;
    }

    private static boolean freesSlot(H h, int[] nArray, int[] nArray2) {
        int n2;
        if (nArray == null) {
            return false;
        }
        int[] nArray3 = new int[nArray2.length / 2];
        for (n2 = 0; n2 < nArray3.length; ++n2) {
            nArray3[n2] = nArray2[2 * n2 + 1];
        }
        block1: for (n2 = 0; n2 < nArray.length; ++n2) {
            w_0 w_02 = BookModeBridge.at(h, nArray[n2]);
            if (BookModeBridge.empty(w_02)) continue;
            for (int i = 0; i < nArray3.length; ++i) {
                if (nArray3[i] <= 0 || w_02.cG != nArray2[2 * i]) continue;
                int n3 = Math.min(w_02.xh, nArray3[i]);
                if (n3 == w_02.xh) {
                    return true;
                }
                int n4 = i;
                nArray3[n4] = nArray3[n4] - n3;
                continue block1;
            }
        }
        return false;
    }

    private static boolean canReceive(H h, int[] nArray, int n2, boolean bl2, int[] nArray2) {
        return bl2 && BookModeBridge.stackSlot(h, n2) >= 0 || BookModeBridge.emptySlot(h) >= 0 || BookModeBridge.freesSlot(h, nArray, nArray2);
    }

    private static String extraValidate(Object object, int[] nArray) {
        H h = BookModeBridge.player(object);
        if (h == null || h.e == null) {
            return "Ch\u01b0a t\u1ea3i \u0111\u01b0\u1ee3c h\u00e0nh trang nh\u00e2n v\u1eadt. Vui l\u00f2ng v\u00e0o l\u1ea1i game.";
        }
        int n2 = ModeState.get();
        if (n2 == 535) {
            if (!BookModeBridge.validSelection(h, nArray, new int[]{1281, 1282})) {
                return "Ch\u1ec9 ch\u1ecdn Trang s\u00e1ch c\u0169 v\u00e0 B\u00eca s\u00e1ch.";
            }
            if (BookModeBridge.selectedQty(h, nArray, 1281) < 9999 || BookModeBridge.selectedQty(h, nArray, 1282) < 1) {
                return "C\u1ea7n 9999 Trang s\u00e1ch c\u0169 v\u00e0 1 B\u00eca s\u00e1ch.";
            }
            if (!BookModeBridge.canReceive(h, nArray, 1283, true, new int[]{1281, 9999, 1282, 1})) {
                return "C\u1ea7n 1 \u00f4 tr\u1ed1ng trong h\u00e0nh trang.";
            }
            return null;
        }
        if (n2 == 536) {
            int n3;
            if (!BookModeBridge.validSelection(h, nArray, new int[]{1283, 1285, 1794})) {
                return "Ch\u1ec9 ch\u1ecdn Cu\u1ed1n s\u00e1ch c\u0169, K\u00ecm b\u1ea5m gi\u1ea5y v\u00e0 Con d\u1ea5u.";
            }
            if (BookModeBridge.selectedQty(h, nArray, 1283) < 10 || BookModeBridge.selectedQty(h, nArray, 1285) < 1) {
                return "C\u1ea7n 10 Cu\u1ed1n s\u00e1ch c\u0169 v\u00e0 1 K\u00ecm b\u1ea5m gi\u1ea5y.";
            }
            int n4 = n3 = BookModeBridge.selectedQty(h, nArray, 1794) > 0 ? 1 : 0;
            if (!BookModeBridge.canReceive(h, nArray, -1, false, new int[]{1283, 10, 1285, 1, 1794, n3})) {
                return "C\u1ea7n 1 \u00f4 tr\u1ed1ng trong h\u00e0nh trang.";
            }
            return null;
        }
        return "Ch\u1ebf \u0111\u1ed9 ch\u1ebf t\u1ea1o s\u00e1ch kh\u00f4ng h\u1ee3p l\u1ec7.";
    }

    private static String extraConfirmText(Object object, int[] nArray) {
        int n2 = ModeState.get();
        if (n2 == 535) {
            return "\u0110\u00f3ng th\u00e0nh Cu\u1ed1n s\u00e1ch c\u0169?\nC\u1ea7n 9999 Trang s\u00e1ch c\u0169 + 1 B\u00eca s\u00e1ch\nT\u1ec9 l\u1ec7 th\u00e0nh c\u00f4ng: 50%\nTh\u1ea5t b\u1ea1i m\u1ea5t 99 Trang s\u00e1ch c\u0169 + 1 B\u00eca s\u00e1ch";
        }
        if (n2 == 536) {
            H h = BookModeBridge.player(object);
            boolean bl2 = h != null && BookModeBridge.selectedQty(h, nArray, 1794) > 0;
            return bl2 ? "\u0110\u1ed5i S\u00e1ch Tuy\u1ec7t K\u1ef9 1?\nC\u1ea7n 10 Cu\u1ed1n s\u00e1ch c\u0169 + 1 K\u00ecm b\u1ea5m gi\u1ea5y + 1 Con d\u1ea5u\nT\u1ec9 l\u1ec7 th\u00e0nh c\u00f4ng: 100%\nCon d\u1ea5u c\u00f3 th\u1ec3 t\u0103ng th\u00eam option" : "\u0110\u1ed5i S\u00e1ch Tuy\u1ec7t K\u1ef9 1?\nC\u1ea7n 10 Cu\u1ed1n s\u00e1ch c\u0169 + 1 K\u00ecm b\u1ea5m gi\u1ea5y\nT\u1ec9 l\u1ec7 th\u00e0nh c\u00f4ng: 100%";
        }
        return "X\u00e1c nh\u1eadn";
    }

    private static void consume(H h, int[] nArray, int n2, int n3) {
        for (int i = 0; nArray != null && i < nArray.length && n3 > 0; ++i) {
            w_0 w_02 = BookModeBridge.at(h, nArray[i]);
            if (BookModeBridge.empty(w_02) || w_02.cG != n2 || w_02.xh <= 0) continue;
            int n4 = Math.min(n3, w_02.xh);
            w_02.xh -= n4;
            n3 -= n4;
            if (w_02.xh != 0) continue;
            w_02.clear();
        }
    }

    private static void msg(String string) {
        try {
            e_0.B(string);
        }
        catch (Throwable throwable) {
            // empty catch block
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
            r_0.a().fL();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static w_0 create(int n2, int n3) {
        return w_0.b(n2, n3, -1, 0);
    }

    private static void put(H h, int n2, w_0 w_02) {
        w_0[] w_0Array = BookModeBridge.bag(h);
        if (w_0Array != null && n2 >= 0 && n2 < w_0Array.length) {
            w_0Array[n2] = w_02;
        }
    }

    private static synchronized boolean extraExecute(Object object, int[] nArray) {
        String string = BookModeBridge.extraValidate(object, nArray);
        if (string != null) {
            BookModeBridge.msg(string);
            return false;
        }
        H h = BookModeBridge.player(object);
        int n2 = ModeState.get();
        if (n2 == 535) {
            boolean bl2 = RNG.nextInt(100) < 50;
            w_0 w_02 = null;
            if (bl2 && BookModeBridge.stackSlot(h, 1283) < 0) {
                w_02 = BookModeBridge.create(1283, 1);
                if (w_02 == null) {
                    BookModeBridge.msg("Kh\u00f4ng th\u1ec3 t\u1ea1o Cu\u1ed1n s\u00e1ch c\u0169.");
                    return false;
                }
                w_02.v(30, 0);
            }
            BookModeBridge.consume(h, nArray, 1281, bl2 ? 9999 : 99);
            BookModeBridge.consume(h, nArray, 1282, 1);
            if (bl2) {
                int n3 = BookModeBridge.stackSlot(h, 1283);
                if (n3 >= 0) {
                    ++BookModeBridge.at((H)h, (int)n3).xh;
                } else {
                    int n4 = BookModeBridge.emptySlot(h);
                    if (n4 < 0) {
                        BookModeBridge.msg("Kh\u00f4ng c\u00f2n ch\u1ed7 \u0111\u1ec3 nh\u1eadn Cu\u1ed1n s\u00e1ch c\u0169.");
                        BookModeBridge.save(h);
                        return false;
                    }
                    BookModeBridge.put(h, n4, w_02);
                }
                BookModeBridge.msg("Ch\u1ebf t\u1ea1o Cu\u1ed1n s\u00e1ch c\u0169 th\u00e0nh c\u00f4ng!");
            } else {
                BookModeBridge.msg("Ch\u1ebf t\u1ea1o th\u1ea5t b\u1ea1i. M\u1ea5t 99 Trang s\u00e1ch c\u0169 v\u00e0 1 B\u00eca s\u00e1ch.");
            }
            BookModeBridge.save(h);
            return true;
        }
        if (n2 == 536) {
            int n5;
            int n6;
            int n7 = 1044 + 250 * (h.aX & 0xFF) - 83 * (h.aX & 0xFF) * (h.aX & 0xFF);
            w_0 w_03 = BookModeBridge.create(n7, 1);
            if (w_03 == null) {
                BookModeBridge.msg("Kh\u00f4ng th\u1ec3 t\u1ea1o S\u00e1ch Tuy\u1ec7t K\u1ef9.");
                return false;
            }
            w_03.xk = 0;
            w_03.xi = -1;
            w_03.xj = 0;
            for (n6 = 0; n6 < w_03.cE.length; ++n6) {
                w_03.cE[n6] = -1;
            }
            for (n6 = 0; n6 < w_03.cF.length; ++n6) {
                w_03.cF[n6] = 0;
            }
            n6 = BookModeBridge.selectedQty(h, nArray, 1794) > 0 ? 1 : 0;
            int n8 = 1;
            if (n6 != 0 && RNG.nextInt(100) < 20) {
                n8 = 1 + RNG.nextInt(3);
            }
            for (n5 = 0; n5 < n8; ++n5) {
                w_03.v(217, 0);
            }
            w_03.v(21, 40);
            w_03.v(30, 0);
            w_03.v(87, 0);
            w_03.v(219, 5);
            w_03.v(212, 1000);
            BookModeBridge.consume(h, nArray, 1283, 10);
            BookModeBridge.consume(h, nArray, 1285, 1);
            if (n6 != 0) {
                BookModeBridge.consume(h, nArray, 1794, 1);
            }
            if ((n5 = BookModeBridge.emptySlot(h)) < 0) {
                BookModeBridge.msg("Kh\u00f4ng c\u00f2n ch\u1ed7 \u0111\u1ec3 nh\u1eadn S\u00e1ch Tuy\u1ec7t K\u1ef9.");
                BookModeBridge.save(h);
                return false;
            }
            BookModeBridge.put(h, n5, w_03);
            BookModeBridge.msg("\u0110\u1ed5i S\u00e1ch Tuy\u1ec7t K\u1ef9 th\u00e0nh c\u00f4ng!");
            BookModeBridge.save(h);
            return true;
        }
        return false;
    }

    private static boolean appraisalBook(int n2) {
        return n2 == 1044 || n2 == 1211 || n2 == 1212 || n2 == 1278 || n2 == 1279 || n2 == 1280;
    }

    private static w_0 appraisalSelected(H h, int[] nArray, boolean bl2) {
        if (h == null || nArray == null) {
            return null;
        }
        for (int i = 0; i < nArray.length; ++i) {
            w_0 w_02 = BookModeBridge.at(h, nArray[i]);
            if (BookModeBridge.empty(w_02) || !(bl2 ? w_02.cG == 1284 : BookModeBridge.appraisalBook(w_02.cG))) continue;
            return w_02;
        }
        return null;
    }

    private static int appraisalCount(w_0 w_02) {
        if (w_02 == null || w_02.cE == null || w_02.cF == null) {
            return 0;
        }
        int n2 = w_02.xk;
        if (n2 < 0) {
            return 0;
        }
        return Math.min(n2, Math.min(w_02.cE.length, w_02.cF.length));
    }

    private static boolean hasAppraisalPlaceholder(w_0 w_02) {
        int n2 = BookModeBridge.appraisalCount(w_02);
        for (int i = 0; i < n2; ++i) {
            if (w_02.cE[i] != 217) continue;
            return true;
        }
        return false;
    }

    private static String appraisalValidate(Object object, int[] nArray) {
        H h = BookModeBridge.player(object);
        if (h == null || h.e == null) {
            return "Ch\u01b0a t\u1ea3i \u0111\u01b0\u1ee3c h\u00e0nh trang nh\u00e2n v\u1eadt.";
        }
        if (nArray == null || nArray.length != 2 || nArray[0] == nArray[1]) {
            return "C\u1ea7n S\u00e1ch Tuy\u1ec7t K\u1ef9 v\u00e0 B\u00f9a gi\u00e1m \u0111\u1ecbnh.";
        }
        w_0 w_02 = BookModeBridge.appraisalSelected(h, nArray, false);
        w_0 w_03 = BookModeBridge.appraisalSelected(h, nArray, true);
        if (BookModeBridge.empty(w_02) || BookModeBridge.empty(w_03) || w_03.xh < 1) {
            return "C\u1ea7n S\u00e1ch Tuy\u1ec7t K\u1ef9 v\u00e0 B\u00f9a gi\u00e1m \u0111\u1ecbnh.";
        }
        if (!BookModeBridge.hasAppraisalPlaceholder(w_02)) {
            return "S\u00e1ch n\u00e0y \u0111\u00e3 \u0111\u01b0\u1ee3c gi\u00e1m \u0111\u1ecbnh.";
        }
        return null;
    }

    private static synchronized boolean appraisalExecute(Object object, int[] nArray) {
        String string = BookModeBridge.appraisalValidate(object, nArray);
        if (string != null) {
            BookModeBridge.msg(string);
            return false;
        }
        H h = BookModeBridge.player(object);
        w_0 w_02 = BookModeBridge.appraisalSelected(h, nArray, false);
        w_0 w_03 = BookModeBridge.appraisalSelected(h, nArray, true);
        if (w_02 == null || w_03 == null) {
            return false;
        }
        int n2 = BookModeBridge.appraisalCount(w_02);
        int n3 = 0;
        for (int i = 0; i < n2; ++i) {
            if (w_02.cE[i] != 217) continue;
            int n4 = APPRAISAL_OPTIONS[RNG.nextInt(APPRAISAL_OPTIONS.length)];
            int n5 = Math.max(1, 10 / (1 + RNG.nextInt(3)));
            w_02.cE[i] = n4;
            w_02.cF[i] = 1 + RNG.nextInt(n5);
            ++n3;
        }
        if (n3 == 0) {
            BookModeBridge.msg("S\u00e1ch n\u00e0y \u0111\u00e3 \u0111\u01b0\u1ee3c gi\u00e1m \u0111\u1ecbnh.");
            return false;
        }
        --w_03.xh;
        if (w_03.xh == 0) {
            w_03.clear();
        }
        BookModeBridge.save(h);
        BookModeBridge.msg("Gi\u00e1m \u0111\u1ecbnh S\u00e1ch Tuy\u1ec7t K\u1ef9 th\u00e0nh c\u00f4ng.");
        try {
            j_0.ap(530);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    public static boolean isCraftMode(int n2) {
        return BookModeBridge.isMode(n2) || BookSystem.isBookMode(n2) || ModeState.isCraftMode(n2);
    }

    public static String validate(Object object, int[] nArray) {
        int n2 = ModeState.get();
        if (BookModeBridge.isMode(n2)) {
            return BookModeBridge.extraValidate(object, nArray);
        }
        if (n2 == 530) {
            return BookModeBridge.appraisalValidate(object, nArray);
        }
        if (BookSystem.isBookMode(n2)) {
            return BookSystem.validate(n2, object, nArray);
        }
        try {
            return ModeState.validate((H)object, nArray);
        }
        catch (Throwable throwable) {
            return new StringBuilder().append("Kh\u00f4ng th\u1ec3 ki\u1ec3m tra nguy\u00ean li\u1ec7u: ").append(throwable.getClass().getName()).toString();
        }
    }

    public static String confirmText(Object object, int[] nArray) {
        int n2 = ModeState.get();
        if (BookModeBridge.isMode(n2)) {
            return BookModeBridge.extraConfirmText(object, nArray);
        }
        if (n2 == 530) {
            return "Gi\u00e1m \u0111\u1ecbnh S\u00e1ch Tuy\u1ec7t K\u1ef9?\nC\u1ea7n 1 B\u00f9a gi\u00e1m \u0111\u1ecbnh";
        }
        if (BookSystem.isBookMode(n2)) {
            return BookSystem.confirmText(n2, object, nArray);
        }
        try {
            return ModeState.confirmText((H)object, nArray);
        }
        catch (Throwable throwable) {
            return "Kh\u00f4ng th\u1ec3 x\u00e1c nh\u1eadn ch\u1ebf t\u1ea1o";
        }
    }

    public static boolean execute(Object object, int[] nArray) {
        int n2 = ModeState.get();
        if (BookModeBridge.isMode(n2)) {
            return BookModeBridge.extraExecute(object, nArray);
        }
        if (n2 == 530) {
            return BookModeBridge.appraisalExecute(object, nArray);
        }
        if (BookSystem.isBookMode(n2)) {
            return BookSystem.execute(n2, object, nArray);
        }
        try {
            return ModeState.execute((H)object, nArray);
        }
        catch (Throwable throwable) {
            BookModeBridge.msg(new StringBuilder().append("L\u1ed7i ch\u1ebf t\u1ea1o: ").append(throwable.getClass().getName()).toString());
            return false;
        }
    }

    public static String guide() {
        int n2 = ModeState.get();
        if (BookModeBridge.isMode(n2)) {
            return BookModeBridge.extraGuide();
        }
        if (BookSystem.isBookMode(n2)) {
            return BookSystem.guide(n2);
        }
        return ModeState.guide();
    }

    public static String intro() {
        int n2 = ModeState.get();
        if (BookModeBridge.isMode(n2)) {
            return BookModeBridge.extraIntro();
        }
        if (BookSystem.isBookMode(n2)) {
            return BookSystem.intro(n2);
        }
        return ModeState.intro();
    }
}


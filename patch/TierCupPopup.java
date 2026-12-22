/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.bv_0;
import patch.KKRBridge;

public final class TierCupPopup {
    private static final String[] DIV = new String[]{"Nhi \u0110\u1ed3ng", "Si\u00eau C\u1ea5p 1", "Si\u00eau C\u1ea5p 2", "Si\u00eau C\u1ea5p 3", "Ngo\u1ea1i H\u1ea1ng"};
    private static final String[] INFO = new String[]{"L\u1ecaCH THI \u0110\u1ea4U GI\u1ea2I TH\u01af\u1edcNG\n\nNhi \u0110\u1ed3ng: 8h, 14h, 18h\nSi\u00eau C\u1ea5p 1: 9h, 13h, 19h\nSi\u00eau C\u1ea5p 2: 10h, 15h, 20h\nSi\u00eau C\u1ea5p 3: 11h, 16h, 21h\nNgo\u1ea1i H\u1ea1ng: 12h, 17h, 22h, 23h", "PH\u1ea6N TH\u01af\u1edeNG\n\nTh\u1eafng m\u1ed7i v\u00f2ng:\nNhi \u0110\u1ed3ng: 2 ng\u1ecdc\nSi\u00eau C\u1ea5p 1: 4 ng\u1ecdc\nSi\u00eau C\u1ea5p 2: 6 ng\u1ecdc\nSi\u00eau C\u1ea5p 3: 8 ng\u1ecdc\nNgo\u1ea1i H\u1ea1ng: 10.000 v\u00e0ng\n\nV\u00f4 \u0111\u1ecbch: 50 ng\u1ecdc + 5 vi\u00ean \u0111\u00e1 n\u00e2ng c\u1ea5p.", "L\u1ec6 PH\u00cd V\u00c0 QUY T\u1eaeC\n\nL\u1ec7 ph\u00ed \u0111\u0103ng k\u00fd b\u1eb1ng \u0111\u00fang m\u1ee9c th\u01b0\u1edfng m\u1ed7i v\u00f2ng. Ngo\u00e0i Ngo\u1ea1i H\u1ea1ng, s\u1ee9c m\u1ea1nh ph\u1ea3i \u0111\u00fang c\u1ea5p c\u1ee7a gi\u1ea3i \u0111ang di\u1ec5n ra.\n\nSau khi \u0111\u0103ng k\u00fd, h\u00e3y c\u00f3 m\u1eb7t t\u1ea1i \u0110\u1ea1i H\u1ed9i V\u00f5 Thu\u1eadt sau 30 gi\u00e2y; \u0111\u1ebfn tr\u1ec5 s\u1ebd b\u1ecb lo\u1ea1i.\n\nTrong c\u00f9ng m\u1ed9t khung gi\u1edd, n\u1ebfu \u0111\u00e3 b\u1ecb x\u1eed thua ho\u1eb7c \u0111\u00e3 v\u00f4 \u0111\u1ecbch th\u00ec kh\u00f4ng th\u1ec3 \u0111\u0103ng k\u00fd l\u1ea1i. H\u00e3y ch\u1edd khung gi\u1edd Gi\u1ea3i Th\u01b0\u1eddng ti\u1ebfp theo."};
    private static int mode;
    private static int page;

    private TierCupPopup() {
    }

    public static void showInfo() {
        mode = 1;
        page = 0;
        TierCupPopup.showInfoPage();
    }

    public static void showSlotResult(int n2, int n3) {
        mode = 2;
        page = 0;
        String string = n2 >= 0 && n2 < DIV.length ? DIV[n2] : "hi\u1ec7n t\u1ea1i";
        String string2 = n3 == 2 ? "B\u1ea1n \u0111\u00e3 v\u00f4 \u0111\u1ecbch gi\u1ea3i " + string + " trong khung gi\u1edd n\u00e0y.\n\nB\u1ea1n kh\u00f4ng th\u1ec3 \u0111\u0103ng k\u00fd l\u1ea1i Gi\u1ea3i Th\u01b0\u1eddng cho t\u1edbi khung gi\u1edd thi \u0111\u1ea5u ti\u1ebfp theo." : "B\u1ea1n \u0111\u00e3 b\u1ecb x\u1eed thua \u1edf gi\u1ea3i " + string + " trong khung gi\u1edd n\u00e0y.\n\nB\u1ea1n kh\u00f4ng th\u1ec3 \u0111\u0103ng k\u00fd l\u1ea1i Gi\u1ea3i Th\u01b0\u1eddng cho t\u1edbi khung gi\u1edd thi \u0111\u1ea5u ti\u1ebfp theo.";
        TierCupPopup.show(string2, new String[]{"\u0110\u00f3ng"});
    }

    public static int intercept(int n2, int n3, int n4) {
        if (n2 != 23 || n3 != 52 || mode == 0) {
            return -1;
        }
        if (mode == 1) {
            if (page < INFO.length - 1 && n4 == 0) {
                ++page;
                TierCupPopup.showInfoPage();
                return 1;
            }
            mode = 0;
            page = 0;
            return 1;
        }
        mode = 0;
        page = 0;
        return 1;
    }

    private static void showInfoPage() {
        if (page < INFO.length - 1) {
            TierCupPopup.show(INFO[page], new String[]{"Ti\u1ebfp theo", "\u0110\u00f3ng"});
        } else {
            TierCupPopup.show(INFO[page], new String[]{"\u0110\u00f3ng"});
        }
    }

    private static void show(String string, String[] stringArray) {
        try {
            bv_0 bv_02 = am.a((short)23);
            if (bv_02 != null) {
                am.a(stringArray, bv_02);
                KKRBridge.npcMenuText(string, bv_02);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        mode = 0;
        page = 0;
        KKRBridge.msg(string);
    }
}


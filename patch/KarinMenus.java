/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.CDRD;
import patch.KarinLadder;
import patch.MidAutumnShop;

public final class KarinMenus {
    private KarinMenus() {
    }

    public static boolean handles(int n2, int n3) {
        if (MidAutumnShop.handles(n2, n3)) {
            return true;
        }
        if (n2 == 42 && n3 == 43) {
            return true;
        }
        if (CDRD.handlesNpcMenu(n2, n3)) {
            return true;
        }
        return n2 == 18 && n3 == 46 || n2 == 19 && n3 == 45 || n2 == 20 && n3 == 48;
    }

    public static String text(int n2, int n3) {
        if (MidAutumnShop.handles(n2, n3)) {
            return MidAutumnShop.text(n2, n3);
        }
        if (n2 == 42 && n3 == 43) {
            return "Qu\u1ed1c V\u01b0\u01a1ng c\u00f3 th\u1ec3 gi\u00fap con m\u1edf gi\u1edbi h\u1ea1n s\u1ee9c m\u1ea1nh \u1edf c\u00e1c b\u1eadc th\u1ea5p.";
        }
        if (CDRD.handlesNpcMenu(n2, n3)) {
            return CDRD.npcText(n2, n3);
        }
        int n4 = KarinLadder.level();
        if (n2 == 18 && n3 == 46) {
            if (KarinLadder.storyKarinActive()) {
                return "Mu\u1ed1n chi\u1ebfn th\u1eafng T\u00e0u P\u1ea3y P\u1ea3y, tr\u01b0\u1edbc h\u1ebft con ph\u1ea3i \u0111\u00e1nh th\u1eafng ta. H\u00e3y th\u00e1ch \u0111\u1ea5u ngay.";
            }
            if (n4 == 0) {
                return "Yajir\u00f4 \u0111ang ch\u1edd con th\u1eed s\u1ee9c. H\u00e3y \u0111\u00e1nh th\u1eafng Yajir\u00f4 tr\u01b0\u1edbc.";
            }
            if (n4 == 1) {
                return "Sau Yajir\u00f4, \u0111\u1ed1i th\u1ee7 cu\u1ed1i c\u1ee7a Th\u00e1p Karin l\u00e0 ta. \u0110\u00e1nh th\u1eafng ta \u0111\u1ec3 \u0111\u01b0\u1ee3c l\u00ean Th\u1ea7n \u0110i\u1ec7n.";
            }
            return "Con \u0111\u00e3 v\u01b0\u1ee3t qua th\u1eed th\u00e1ch Th\u00e1p Karin. H\u00e3y bay theo G\u1eady Nh\u01b0 \u00dd l\u00ean Th\u1ea7n \u0110i\u1ec7n.";
        }
        if (n2 == 19 && n3 == 45) {
            if (n4 == 2) {
                return "P\u00f4P\u00f4 l\u00e0 \u0111\u1ec7 t\u1eed c\u1ee7a ta. \u0110\u00e1nh b\u1ea1i P\u00f4P\u00f4 r\u1ed3i ta s\u1ebd th\u1eed s\u1ee9c con.";
            }
            if (n4 == 3) {
                return "T\u1eeb nay con s\u1ebd l\u00e0 \u0111\u1ec7 t\u1eed c\u1ee7a ta. H\u00e3y th\u1eed \u0111\u00e1nh th\u1eafng ta.";
            }
            if (n4 >= 4) {
                return "Con \u0111\u00e3 m\u1ea1nh h\u01a1n ta. Ta s\u1ebd ch\u1ec9 \u0111\u01b0\u1eddng cho con \u0111\u1ebfn Kaio.";
            }
            return "H\u00e3y ho\u00e0n th\u00e0nh th\u1eed th\u00e1ch \u1edf Th\u00e1p Karin tr\u01b0\u1edbc";
        }
        if (n2 == 20 && n3 == 48) {
            if (n4 == 4) {
                return "B\u1eaft \u0111\u01b0\u1ee3c Kh\u1ec9 Bubbles r\u1ed3i h\u00e3y t\u00ednh.";
            }
            if (n4 == 5) {
                return "N\u1ebfu th\u1eafng \u0111\u01b0\u1ee3c ta, ng\u01b0\u01a1i s\u1ebd \u0111\u01b0\u1ee3c \u0111\u1ebfn L\u00e3nh \u0111\u1ecba Kaio.";
            }
            if (n4 >= 6) {
                return "Con \u0111\u00e3 v\u01b0\u1ee3t qua th\u1eed th\u00e1ch t\u1ea1i H\u00e0nh tinh Kaio.";
            }
            return "H\u00e3y ho\u00e0n th\u00e0nh th\u1eed th\u00e1ch \u1edf Th\u1ea7n \u0110i\u1ec7n tr\u01b0\u1edbc";
        }
        return "";
    }

    public static String[] labels(int n2, int n3) {
        if (MidAutumnShop.handles(n2, n3)) {
            return MidAutumnShop.labels(n2, n3);
        }
        if (n2 == 42 && n3 == 43) {
            return new String[]{"N\u00e2ng\nGi\u1edbi h\u1ea1n\nS\u1ee9c m\u1ea1nh", "T\u1eeb ch\u1ed1i"};
        }
        if (CDRD.handlesNpcMenu(n2, n3)) {
            return CDRD.npcLabels(n2, n3);
        }
        int n4 = KarinLadder.level();
        if (n2 == 18 && n3 == 46) {
            if (KarinLadder.storyKarinActive()) {
                return new String[]{"\u0110\u0103ng k\u00fd\nt\u1eadp\nt\u1ef1 \u0111\u1ed9ng", "Nhi\u1ec7m v\u1ee5", "T\u1eadp luy\u1ec7n\nv\u1edbi\nTh\u1ea7n M\u00e8o", "Th\u00e1ch \u0111\u1ea5u\nTh\u1ea7n M\u00e8o"};
            }
            if (n4 == 0) {
                return new String[]{"\u0110\u0103ng k\u00fd\nt\u1eadp\nt\u1ef1 \u0111\u1ed9ng", "T\u1eadp luy\u1ec7n\nv\u1edbi\nYajir\u00f4", "Th\u00e1ch \u0111\u1ea5u\nYajir\u00f4"};
            }
            if (n4 == 1) {
                return new String[]{"\u0110\u0103ng k\u00fd\nt\u1eadp\nt\u1ef1 \u0111\u1ed9ng", "T\u1eadp luy\u1ec7n\nv\u1edbi\nTh\u1ea7n M\u00e8o", "Th\u00e1ch \u0111\u1ea5u\nTh\u1ea7n M\u00e8o"};
            }
            return new String[]{"\u0110\u0103ng k\u00fd\nt\u1eadp\nt\u1ef1 \u0111\u1ed9ng", "T\u1eadp luy\u1ec7n\nv\u1edbi\nYajir\u00f4", "T\u1eadp luy\u1ec7n\nv\u1edbi\nTh\u1ea7n M\u00e8o"};
        }
        if (n2 == 19 && n3 == 45) {
            if (n4 == 2) {
                return new String[]{"\u0110\u0103ng k\u00fd\nt\u1eadp\nt\u1ef1 \u0111\u1ed9ng", "T\u1eadp luy\u1ec7n\nv\u1edbi\nMr.P\u00f4P\u00f4", "Th\u00e1ch \u0111\u1ea5u\nMr.P\u00f4P\u00f4", "\u0110\u1ebfn\nKaio", "Quay ng\u1ecdc\nMay m\u1eafn"};
            }
            if (n4 == 3) {
                return new String[]{"\u0110\u0103ng k\u00fd\nt\u1eadp\nt\u1ef1 \u0111\u1ed9ng", "T\u1eadp luy\u1ec7n\nv\u1edbi\nTh\u01b0\u1ee3ng \u0110\u1ebf", "Th\u00e1ch \u0111\u1ea5u\nTh\u01b0\u1ee3ng \u0110\u1ebf", "\u0110\u1ebfn\nKaio", "Quay ng\u1ecdc\nMay m\u1eafn"};
            }
            return new String[]{"\u0110\u0103ng k\u00fd\nt\u1eadp\nt\u1ef1 \u0111\u1ed9ng", "T\u1eadp luy\u1ec7n\nv\u1edbi\nMr.P\u00f4P\u00f4", "T\u1eadp luy\u1ec7n\nv\u1edbi\nTh\u01b0\u1ee3ng \u0110\u1ebf", "\u0110\u1ebfn\nKaio", "Quay ng\u1ecdc\nMay m\u1eafn"};
        }
        if (n2 == 20 && n3 == 48) {
            if (n4 == 4) {
                return new String[]{"\u0110\u0103ng k\u00fd\nt\u1eadp\nt\u1ef1 \u0111\u1ed9ng", "T\u1eadp luy\u1ec7n\nv\u1edbi\nBubbles", "Th\u00e1ch \u0111\u1ea5u\nBubbles", "Di chuy\u1ec3n", "Con \u0111\u01b0\u1eddng\nr\u1eafn \u0111\u1ed9c"};
            }
            if (n4 == 5) {
                return new String[]{"\u0110\u0103ng k\u00fd\nt\u1eadp\nt\u1ef1 \u0111\u1ed9ng", "T\u1eadp luy\u1ec7n\nv\u1edbi\nTh\u1ea7n V\u0169 Tr\u1ee5", "Th\u00e1ch \u0111\u1ea5u\nTh\u1ea7n V\u0169 Tr\u1ee5", "Di chuy\u1ec3n", "Con \u0111\u01b0\u1eddng\nr\u1eafn \u0111\u1ed9c"};
            }
            return new String[]{"\u0110\u0103ng k\u00fd\nt\u1eadp\nt\u1ef1 \u0111\u1ed9ng", "T\u1eadp luy\u1ec7n\nv\u1edbi\nBubbles", "T\u1eadp luy\u1ec7n\nv\u1edbi\nTh\u1ea7n V\u0169 Tr\u1ee5", "Di chuy\u1ec3n", "Con \u0111\u01b0\u1eddng\nr\u1eafn \u0111\u1ed9c"};
        }
        return new String[0];
    }

    public static int[] actions(int n2, int n3) {
        if (MidAutumnShop.handles(n2, n3)) {
            return MidAutumnShop.actions(n2, n3);
        }
        String[] stringArray = KarinMenus.labels(n2, n3);
        int[] nArray = new int[stringArray.length];
        for (int i = 0; i < nArray.length; ++i) {
            nArray[i] = 5;
        }
        return nArray;
    }

    public static int[] data(int n2, int n3) {
        if (MidAutumnShop.handles(n2, n3)) {
            return MidAutumnShop.data(n2, n3);
        }
        return new int[KarinMenus.labels(n2, n3).length];
    }
}


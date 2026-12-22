/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.w_0;
import patch.BulmaCostumeFix;
import patch.MidAutumnItemOptions;
import patch.MidAutumnOptionSafe;

public final class MidAutumnItemOptionX {
    private MidAutumnItemOptionX() {
    }

    public static void mid$options(w_0 w_02) {
        if (w_02 == null) {
            return;
        }
        int n2 = w_02.cG;
        if (n2 == 464) {
            try {
                BulmaCostumeFix.apply(w_02);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            MidAutumnOptionSafe.dedupeAll(w_02);
            return;
        }
        try {
            MidAutumnItemOptions.mid$options(w_02);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (n2 == 1702) {
            MidAutumnItemOptionX.normalizePinkScytheCrit(w_02);
            MidAutumnOptionSafe.dedupeAll(w_02);
            return;
        }
        if (n2 == 1317) {
            MidAutumnItemOptionX.set(w_02, 269, 0);
        } else if (n2 == 1701) {
            MidAutumnItemOptionX.set(w_02, 270, 0);
        } else if (n2 == 463) {
            MidAutumnItemOptionX.reset(w_02);
            MidAutumnItemOptionX.add(w_02, 116, 0);
            MidAutumnItemOptionX.add(w_02, 115, 0);
            MidAutumnItemOptionX.add(w_02, 114, 25);
        } else if (n2 == 1041 || n2 == 1042) {
            MidAutumnItemOptionX.reset(w_02);
            MidAutumnItemOptionX.addRabbitPinkOptions(w_02);
        } else if (n2 == 1043) {
            MidAutumnItemOptionX.reset(w_02);
            MidAutumnItemOptionX.add(w_02, 50, 23);
            MidAutumnItemOptionX.add(w_02, 77, 27);
            MidAutumnItemOptionX.add(w_02, 103, 21);
            MidAutumnItemOptionX.add(w_02, 271, 5);
            MidAutumnItemOptionX.add(w_02, 94, 15);
            MidAutumnItemOptionX.add(w_02, 97, 10);
        } else if (n2 == 1684) {
            MidAutumnItemOptionX.reset(w_02);
            MidAutumnItemOptionX.add(w_02, 88, 45);
            MidAutumnItemOptionX.add(w_02, 19, 15);
            MidAutumnItemOptionX.add(w_02, 114, 15);
            MidAutumnItemOptionX.add(w_02, 236, 30);
            MidAutumnItemOptionX.add(w_02, 80, 5);
            MidAutumnItemOptionX.add(w_02, 81, 5);
        } else if (n2 == 1698) {
            MidAutumnItemOptionX.reset(w_02);
            MidAutumnItemOptionX.add(w_02, 88, 40);
            MidAutumnItemOptionX.add(w_02, 100, 20);
            MidAutumnItemOptionX.add(w_02, 236, 30);
            MidAutumnItemOptionX.add(w_02, 95, 10);
            MidAutumnItemOptionX.add(w_02, 96, 10);
            MidAutumnItemOptionX.add(w_02, 19, 10);
        } else if (n2 == 1700) {
            MidAutumnItemOptionX.reset(w_02);
            MidAutumnItemOptionX.add(w_02, 50, 23);
            MidAutumnItemOptionX.add(w_02, 77, 21);
            MidAutumnItemOptionX.add(w_02, 103, 21);
            MidAutumnItemOptionX.add(w_02, 117, 13);
            MidAutumnItemOptionX.add(w_02, 14, 15);
        }
        if (MidAutumnItemOptionX.isMidAutumnCostume(n2)) {
            MidAutumnItemOptionX.remove(w_02, 93);
        }
        if (MidAutumnItemOptionX.isManagedMidAutumnItem(n2)) {
            MidAutumnOptionSafe.dedupeAll(w_02);
        }
    }

    private static void normalizePinkScytheCrit(w_0 w_02) {
        MidAutumnItemOptionX.set(w_02, 14, 20);
        MidAutumnItemOptionX.set(w_02, 5, 20);
        MidAutumnItemOptionX.remove(w_02, 192);
    }

    private static void addRabbitPinkOptions(w_0 w_02) {
        MidAutumnItemOptionX.add(w_02, 50, 25);
        MidAutumnItemOptionX.add(w_02, 77, 23);
        MidAutumnItemOptionX.add(w_02, 103, 22);
        MidAutumnItemOptionX.add(w_02, 94, 18);
        MidAutumnItemOptionX.add(w_02, 114, 20);
        MidAutumnItemOptionX.add(w_02, 108, 12);
        MidAutumnItemOptionX.add(w_02, 196, 2);
    }

    private static boolean isMidAutumnCostume(int n2) {
        return n2 == 463 || n2 == 464 || n2 == 1041 || n2 == 1042 || n2 == 1043 || n2 == 1684 || n2 == 1698 || n2 == 1700;
    }

    private static boolean isManagedMidAutumnItem(int n2) {
        switch (n2) {
            case 463: 
            case 464: 
            case 465: 
            case 466: 
            case 467: 
            case 468: 
            case 469: 
            case 470: 
            case 471: 
            case 472: 
            case 473: 
            case 800: 
            case 801: 
            case 802: 
            case 804: 
            case 1041: 
            case 1042: 
            case 1043: 
            case 1047: 
            case 1306: 
            case 1307: 
            case 1308: 
            case 1313: 
            case 1316: 
            case 1317: 
            case 1442: 
            case 1553: 
            case 1587: 
            case 1590: 
            case 1595: 
            case 1684: 
            case 1693: 
            case 1698: 
            case 1700: 
            case 1701: 
            case 1702: 
            case 1741: 
            case 1742: 
            case 1743: 
            case 1744: 
            case 1745: 
            case 1746: {
                return true;
            }
        }
        return false;
    }

    private static void reset(w_0 w_02) {
        if (w_02 == null || w_02.cE == null || w_02.cF == null) {
            return;
        }
        try {
            int n2 = w_02.cE.length < w_02.cF.length ? w_02.cE.length : w_02.cF.length;
            for (int i = 0; i < n2; ++i) {
                w_02.cE[i] = -1;
                w_02.cF[i] = 0;
            }
            w_02.xk = 0;
            w_02.xi = -1;
            w_02.xj = 0;
        }
        catch (Throwable throwable) {
            w_02.xk = 0;
        }
    }

    private static void add(w_0 w_02, int n2, int n3) {
        MidAutumnOptionSafe.upsert(w_02, n2, n3);
    }

    private static void set(w_0 w_02, int n2, int n3) {
        MidAutumnOptionSafe.upsert(w_02, n2, n3);
    }

    private static void remove(w_0 w_02, int n2) {
        MidAutumnOptionSafe.removeAll(w_02, n2);
    }
}


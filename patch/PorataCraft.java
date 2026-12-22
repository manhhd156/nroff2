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
import patch.ServerGameClock;

public final class PorataCraft {
    public static final int MODE_UPGRADE = 521;
    public static final int MODE_OPEN = 522;
    public static final int EARRING1 = 454;
    public static final int EARRING2 = 921;
    public static final int EARRING3 = 1819;
    public static final int FRAGMENT = 933;
    public static final int SOUL = 934;
    public static final int BLUE_STONE = 935;
    public static final int FRAGMENT3 = 1820;
    public static final int OPT_LEVEL = 72;
    public static final int OPT_CRIT_DMG = 5;
    public static final int OPT_CRIT = 14;
    public static final int OPT_ATK_PCT = 50;
    public static final int OPT_HP_PCT = 77;
    public static final int OPT_GOLD = 100;
    public static final int OPT_KI_PCT = 103;
    public static final int OPT_HP_MIN = 251;
    public static final int OPT_KI_MIN = 252;
    private static long lastRegen;

    private PorataCraft() {
    }

    public static String guide(int n2) {
        if (n2 == 521) {
            return "C\u1ea5p 2: ch\u1ecdn B\u00f4ng tai Porata + 9999 M\u1ea3nh v\u1ee1 b\u00f4ng tai\nC\u1ea5p 3: ch\u1ecdn B\u00f4ng tai Porata [+2] + 9999 M\u1ea3nh v\u1ee1 b\u00f4ng tai c\u1ea5p 3\nSau \u0111\u00f3 ch\u1ecdn 'N\u00e2ng c\u1ea5p'";
        }
        return "Ch\u1ecdn B\u00f4ng tai Porata [+2] ho\u1eb7c [+3]\nCh\u1ecdn 99 M\u1ea3nh h\u1ed3n b\u00f4ng tai\nCh\u1ecdn 1 \u0110\u00e1 xanh lam\nSau \u0111\u00f3 ch\u1ecdn 'N\u00e2ng c\u1ea5p'";
    }

    public static String intro(int n2) {
        if (n2 == 521) {
            return "Ta s\u1ebd ph\u00f9 ph\u00e9p\ncho b\u00f4ng tai Porata c\u1ee7a ng\u01b0\u01a1i\nl\u00ean c\u1ea5p cao h\u01a1n";
        }
        return "Ta s\u1ebd ph\u00f9 ph\u00e9p\ncho b\u00f4ng tai Porata c\u1ee7a ng\u01b0\u01a1i\nc\u00f3 1 ch\u1ec9 s\u1ed1 ng\u1eabu nhi\u00ean";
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

    private static int[] parse(H h, int[] nArray, int n2) {
        int[] nArray2 = new int[]{-1, -1, -1, 0};
        if (h == null || nArray == null) {
            return nArray2;
        }
        int n3 = 0;
        for (int i = 0; i < nArray.length; ++i) {
            int n4 = nArray[i];
            w_0 w_02 = PorataCraft.at(h, n4);
            if (PorataCraft.empty(w_02)) continue;
            int n5 = w_02.cG;
            if (n2 == 521) {
                if (n5 == 454 || n5 == 921) {
                    if (nArray2[0] >= 0) {
                        return new int[]{-2, -2, -2, 0};
                    }
                    nArray2[0] = n4;
                    n3 = n5;
                    nArray2[3] = n5 == 454 ? 2 : 3;
                    continue;
                }
                if (n5 == 933 || n5 == 1820) {
                    if (nArray2[1] >= 0) {
                        return new int[]{-2, -2, -2, 0};
                    }
                    nArray2[1] = n4;
                    continue;
                }
                return new int[]{-2, -2, -2, 0};
            }
            if (n5 == 921 || n5 == 1819) {
                if (nArray2[0] >= 0) {
                    return new int[]{-2, -2, -2, 0};
                }
                nArray2[0] = n4;
                n3 = n5;
                nArray2[3] = n5 == 921 ? 2 : 3;
                continue;
            }
            if (n5 == 934) {
                if (nArray2[1] >= 0) {
                    return new int[]{-2, -2, -2, 0};
                }
                nArray2[1] = n4;
                continue;
            }
            if (n5 == 935) {
                if (nArray2[2] >= 0) {
                    return new int[]{-2, -2, -2, 0};
                }
                nArray2[2] = n4;
                continue;
            }
            return new int[]{-2, -2, -2, 0};
        }
        if (n3 == 0) {
            nArray2[3] = 0;
        }
        return nArray2;
    }

    private static int option(w_0 w_02, int n2) {
        if (PorataCraft.empty(w_02)) {
            return 0;
        }
        try {
            w_02.fU();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (w_02.cE == null || w_02.cF == null) {
            return 0;
        }
        int n3 = w_02.xk;
        if (n3 > w_02.cE.length) {
            n3 = w_02.cE.length;
        }
        if (n3 > w_02.cF.length) {
            n3 = w_02.cF.length;
        }
        for (int i = 0; i < n3; ++i) {
            if (w_02.cE[i] != n2) continue;
            return w_02.cF[i];
        }
        return 0;
    }

    private static boolean hasOpenedStat(w_0 w_02) {
        int[] nArray = new int[]{50, 14, 77, 103, 5, 100, 251, 252};
        for (int i = 0; i < nArray.length; ++i) {
            if (PorataCraft.option(w_02, nArray[i]) <= 0) continue;
            return true;
        }
        return false;
    }

    public static String validate(int n2, H h, int[] nArray) {
        if (h == null) {
            return "Kh\u00f4ng t\u00ecm th\u1ea5y nh\u00e2n v\u1eadt.";
        }
        int[] nArray2 = PorataCraft.parse(h, nArray, n2);
        if (nArray2[0] == -2) {
            return "C\u00f3 v\u1eadt ph\u1ea9m kh\u00f4ng h\u1ee3p l\u1ec7 trong \u00f4 n\u00e2ng c\u1ea5p.";
        }
        if (n2 == 521) {
            if (nArray == null || nArray.length != 2 || nArray2[0] < 0 || nArray2[1] < 0 || nArray2[3] == 0) {
                return "C\u1ea7n 1 B\u00f4ng tai ph\u00f9 h\u1ee3p v\u00e0 9999 m\u1ea3nh v\u1ee1 \u0111\u00fang c\u1ea5p.";
            }
            w_0 w_02 = PorataCraft.at(h, nArray2[0]);
            w_0 w_03 = PorataCraft.at(h, nArray2[1]);
            if (nArray2[3] == 2) {
                if (w_02.cG != 454 || w_03.cG != 933) {
                    return "C\u1ea5p 2 c\u1ea7n B\u00f4ng tai Porata v\u00e0 9999 M\u1ea3nh v\u1ee1 b\u00f4ng tai.";
                }
            } else if (w_02.cG != 921 || PorataCraft.option(w_02, 72) != 2 || w_03.cG != 1820) {
                return "C\u1ea5p 3 c\u1ea7n B\u00f4ng tai Porata [+2] v\u00e0 9999 M\u1ea3nh v\u1ee1 b\u00f4ng tai c\u1ea5p 3.";
            }
            if (PorataCraft.empty(w_03) || w_03.xh < 9999) {
                return "C\u1ea7n \u0111\u1ee7 9999 m\u1ea3nh v\u1ee1 b\u00f4ng tai.";
            }
            if (h.bS < 50000000L) {
                return "C\u1ea7n 50 tri\u1ec7u v\u00e0ng.";
            }
            if (h.xv < 500) {
                return "C\u1ea7n 500 ng\u1ecdc.";
            }
            return null;
        }
        if (nArray == null || nArray.length != 3 || nArray2[0] < 0 || nArray2[1] < 0 || nArray2[2] < 0 || nArray2[3] == 0) {
            return "C\u1ea7n B\u00f4ng tai [+2]/[+3], 99 M\u1ea3nh h\u1ed3n b\u00f4ng tai v\u00e0 1 \u0110\u00e1 xanh lam.";
        }
        w_0 w_04 = PorataCraft.at(h, nArray2[0]);
        if (nArray2[3] == 2) {
            if (w_04.cG != 921 || PorataCraft.option(w_04, 72) != 2) {
                return "B\u00f4ng tai Porata ph\u1ea3i l\u00e0 c\u1ea5p 2 [+2].";
            }
        } else if (w_04.cG != 1819 || PorataCraft.option(w_04, 72) != 3) {
            return "B\u00f4ng tai Porata ph\u1ea3i l\u00e0 c\u1ea5p 3 [+3].";
        }
        if (PorataCraft.at((H)h, (int)nArray2[1]).xh < 99) {
            return "C\u1ea7n \u0111\u1ee7 99 M\u1ea3nh h\u1ed3n b\u00f4ng tai.";
        }
        if (PorataCraft.at((H)h, (int)nArray2[2]).xh < 1) {
            return "C\u1ea7n 1 \u0110\u00e1 xanh lam.";
        }
        if (h.xv < 500) {
            return "C\u1ea7n 500 ng\u1ecdc.";
        }
        return null;
    }

    public static String confirmText(int n2, H h, int[] nArray) {
        int[] nArray2 = PorataCraft.parse(h, nArray, n2);
        if (n2 == 521) {
            if (nArray2[3] == 3) {
                return "B\u00f4ng tai Porata [+3]\n\nT\u1ec9 l\u1ec7 th\u00e0nh c\u00f4ng: 50%\nC\u1ea7n 9999 M\u1ea3nh v\u1ee1 b\u00f4ng tai c\u1ea5p 3\nC\u1ea7n 50 Tr v\u00e0ng\nC\u1ea7n 500 ng\u1ecdc\n\nTh\u1ea5t b\u1ea1i: -299 M\u1ea3nh v\u1ee1 b\u00f4ng tai c\u1ea5p 3";
            }
            return "B\u00f4ng tai Porata [+2]\n\nT\u1ec9 l\u1ec7 th\u00e0nh c\u00f4ng: 50%\nC\u1ea7n 9999 M\u1ea3nh v\u1ee1 b\u00f4ng tai\nC\u1ea7n 50 Tr v\u00e0ng\nC\u1ea7n 500 ng\u1ecdc\n\nTh\u1ea5t b\u1ea1i: -299 M\u1ea3nh v\u1ee1 b\u00f4ng tai";
        }
        if (nArray2[3] == 3) {
            return "B\u00f4ng tai Porata [+3]\n\nT\u1ec9 l\u1ec7 th\u00e0nh c\u00f4ng: 50%\nC\u1ea7n 99 M\u1ea3nh h\u1ed3n b\u00f4ng tai\nC\u1ea7n 1 \u0110\u00e1 xanh lam\nC\u1ea7n 500 ng\u1ecdc\n\nTh\u00e0nh c\u00f4ng: m\u1edf/thay d\u00f2ng ch\u1ec9 s\u1ed1 th\u1ee9 2 ng\u1eabu nhi\u00ean 15-40%\nD\u00f2ng ch\u1ec9 s\u1ed1 th\u1ee9 1 \u0111\u01b0\u1ee3c gi\u1eef nguy\u00ean\nTh\u1ea5t b\u1ea1i: kh\u00f4ng m\u1ea5t B\u00f4ng tai, ch\u1ec9 m\u1ea5t nguy\u00ean li\u1ec7u";
        }
        return "B\u00f4ng tai Porata [+2]\n\nT\u1ec9 l\u1ec7 th\u00e0nh c\u00f4ng: 50%\nC\u1ea7n 99 M\u1ea3nh h\u1ed3n b\u00f4ng tai\nC\u1ea7n 1 \u0110\u00e1 xanh lam\nC\u1ea7n 500 ng\u1ecdc\n\nTh\u00e0nh c\u00f4ng: m\u1edf/thay 1 ch\u1ec9 s\u1ed1 ng\u1eabu nhi\u00ean 1-20%\nTh\u1ea5t b\u1ea1i: kh\u00f4ng m\u1ea5t B\u00f4ng tai, ch\u1ec9 m\u1ea5t nguy\u00ean li\u1ec7u";
    }

    private static void consume(H h, int n2, int n3) {
        w_0 w_02 = PorataCraft.at(h, n2);
        if (PorataCraft.empty(w_02) || n3 <= 0) {
            return;
        }
        w_02.xh -= n3;
        if (w_02.xh <= 0) {
            w_02.clear();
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

    private static int rand20() {
        return h_0.w(20) + 1;
    }

    private static int rand15to40() {
        return h_0.w(26) + 15;
    }

    private static void addRandomStat(w_0 w_02, int n2) {
        int n3;
        int n4 = h_0.w(8);
        switch (n4) {
            case 0: {
                n3 = 50;
                break;
            }
            case 1: {
                n3 = 14;
                break;
            }
            case 2: {
                n3 = 77;
                break;
            }
            case 3: {
                n3 = 103;
                break;
            }
            case 4: {
                n3 = 5;
                break;
            }
            case 5: {
                n3 = 251;
                break;
            }
            case 6: {
                n3 = 252;
                break;
            }
            default: {
                n3 = 100;
            }
        }
        w_02.v(n3, n2 == 3 ? PorataCraft.rand15to40() : PorataCraft.rand20());
    }

    public static boolean execute(int n2, H h, int[] nArray) {
        boolean bl2;
        String string = PorataCraft.validate(n2, h, nArray);
        if (string != null) {
            e_0.B(string);
            return false;
        }
        int[] nArray2 = PorataCraft.parse(h, nArray, n2);
        boolean bl3 = bl2 = h_0.w(100) < 50;
        if (n2 == 521) {
            int n3 = nArray2[3];
            h.bS -= 50000000L;
            h.xv -= 500;
            if (bl2) {
                PorataCraft.consume(h, nArray2[1], 9999);
                int n4 = n3 == 3 ? 1819 : 921;
                w_0 w_02 = w_0.b(n4, 1, -1, 0);
                w_02.xk = 0;
                w_02.v(72, n3);
                PorataCraft.preserveV2Stat(PorataCraft.at(h, nArray2[0]), w_02, n3);
                h.e[nArray2[0]] = w_02;
                e_0.B(n3 == 3 ? "N\u00e2ng c\u1ea5p B\u00f4ng tai Porata [+3] th\u00e0nh c\u00f4ng!" : "N\u00e2ng c\u1ea5p B\u00f4ng tai Porata [+2] th\u00e0nh c\u00f4ng!");
            } else {
                PorataCraft.consume(h, nArray2[1], 299);
                e_0.B(n3 == 3 ? "N\u00e2ng c\u1ea5p th\u1ea5t b\u1ea1i. M\u1ea5t 299 M\u1ea3nh v\u1ee1 b\u00f4ng tai c\u1ea5p 3." : "N\u00e2ng c\u1ea5p th\u1ea5t b\u1ea1i. M\u1ea5t 299 M\u1ea3nh v\u1ee1 b\u00f4ng tai.");
            }
        } else {
            int n5 = nArray2[3];
            h.xv -= 500;
            if (bl2) {
                PorataCraft.consume(h, nArray2[1], 99);
                PorataCraft.consume(h, nArray2[2], 1);
                w_0 w_03 = PorataCraft.at(h, nArray2[0]);
                PorataCraft.prepareStatSlot(w_03, n5);
                PorataCraft.addRandomStat(w_03, n5);
                e_0.B("Thay ch\u1ec9 s\u1ed1 B\u00f4ng tai th\u00e0nh c\u00f4ng!     ");
            } else {
                PorataCraft.consume(h, nArray2[1], 99);
                PorataCraft.consume(h, nArray2[2], 1);
                e_0.B(n5 == 3 ? "M\u1edf/thay ch\u1ec9 s\u1ed1 B\u00f4ng tai [+3] th\u1ea5t b\u1ea1i. B\u00f4ng tai \u0111\u01b0\u1ee3c gi\u1eef nguy\u00ean; m\u1ea5t 99 M\u1ea3nh h\u1ed3n, 1 \u0110\u00e1 xanh lam v\u00e0 500 ng\u1ecdc." : "M\u1edf/thay ch\u1ec9 s\u1ed1 B\u00f4ng tai [+2] th\u1ea5t b\u1ea1i. B\u00f4ng tai \u0111\u01b0\u1ee3c gi\u1eef nguy\u00ean; m\u1ea5t 99 M\u1ea3nh h\u1ed3n, 1 \u0110\u00e1 xanh lam v\u00e0 500 ng\u1ecdc.");
            }
        }
        PorataCraft.save(h);
        try {
            j_0.refreshPorataCraftUI();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return bl2;
    }

    private static w_0 activeEarring(H h) {
        int n2;
        int n3;
        if (h == null || !h.gN || h.e == null) {
            return null;
        }
        if (h.bc == 8) {
            n3 = 921;
            n2 = 2;
        } else if (h.bc == 9) {
            n3 = 1819;
            n2 = 3;
        } else {
            return null;
        }
        w_0 w_02 = null;
        for (int i = 0; i < h.e.length; ++i) {
            w_0 w_03 = h.e[i];
            if (PorataCraft.empty(w_03) || w_03.cG != n3 || PorataCraft.option(w_03, 72) != n2) continue;
            if (PorataCraft.hasOpenedStat(w_03)) {
                return w_03;
            }
            if (w_02 != null) continue;
            w_02 = w_03;
        }
        return w_02;
    }

    public static int fusionOption(H h, int n2) {
        w_0 w_02 = PorataCraft.activeEarring(h);
        return w_02 == null ? 0 : PorataCraft.sumOption(w_02, n2);
    }

    public static int addCrit(H h, int n2) {
        int n3 = PorataCraft.fusionOption(h, 14);
        long l2 = (long)n2 + (long)n3;
        return l2 > 100L ? 100 : (int)l2;
    }

    public static int addCritDamage(H h, int n2) {
        return n2 + PorataCraft.fusionOption(h, 5);
    }

    public static int applyGoldBonusCurrentPlayer(int n2, int n3) {
        if (n2 < 188 || n2 > 190 || n3 <= 0) {
            return n3;
        }
        H h = null;
        try {
            r_0 r_02 = r_0.a();
            if (r_02 != null) {
                h = r_02.var_a_a_H_b;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        int n4 = PorataCraft.fusionOption(h, 100);
        if (n4 <= 0) {
            return n3;
        }
        long l2 = (long)n3 + (long)n3 * (long)n4 / 100L;
        return l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
    }

    public static long addPct(long l2, int n2) {
        long l3;
        if (l2 <= 0L || n2 <= 0) {
            return l2;
        }
        if (l2 > Integer.MAX_VALUE) {
            l2 = Integer.MAX_VALUE;
        }
        return (l3 = l2 + l2 * (long)n2 / 100L) > Integer.MAX_VALUE ? Integer.MAX_VALUE : l3;
    }

    public static boolean shouldRegen(H h) {
        long l2 = ServerGameClock.nowMillis();
        w_0 w_02 = PorataCraft.activeEarring(h);
        if (w_02 == null) {
            lastRegen = l2;
            return false;
        }
        int n2 = PorataCraft.option(w_02, 251);
        int n3 = PorataCraft.option(w_02, 252);
        if (n2 <= 0 && n3 <= 0) {
            lastRegen = l2;
            return false;
        }
        if (lastRegen <= 0L) {
            lastRegen = l2;
            return false;
        }
        if (l2 - lastRegen < 30000L) {
            return false;
        }
        lastRegen = l2;
        return true;
    }

    public static int regenHpPct(H h) {
        return PorataCraft.fusionOption(h, 251);
    }

    public static int regenKiPct(H h) {
        return PorataCraft.fusionOption(h, 252);
    }

    public static long heal(long l2, long l3, int n2) {
        if (l3 <= 0L || n2 <= 0) {
            return l2;
        }
        long l4 = l3 * (long)n2 / 100L;
        long l5 = l2 + l4;
        if (l5 > l3) {
            l5 = l3;
        }
        if (l5 < 0L) {
            l5 = 0L;
        }
        return l5;
    }

    private static boolean isPorataStat(int n2) {
        return n2 == 50 || n2 == 14 || n2 == 77 || n2 == 103 || n2 == 5 || n2 == 100 || n2 == 251 || n2 == 252;
    }

    private static void preserveV2Stat(w_0 w_02, w_0 w_03, int n2) {
        if (n2 == 3 && w_02 != null && w_03 != null) {
            w_02.fU();
            int n3 = w_02.xk;
            if (n3 > 32) {
                n3 = 32;
            }
            for (int i = 0; i < n3; ++i) {
                int n4 = w_02.cE[i];
                if (!PorataCraft.isPorataStat(n4)) continue;
                w_03.v(n4, w_02.cF[i]);
                return;
            }
            w_03.v(73, 0);
        }
    }

    private static void prepareStatSlot(w_0 w_02, int n2) {
        if (w_02 != null) {
            w_02.fU();
            if (n2 != 3) {
                w_02.xk = 1;
            } else {
                int n3 = w_02.xk;
                if (n3 > 32) {
                    n3 = 32;
                }
                int n4 = -1;
                int n5 = -1;
                int n6 = -1;
                for (int i = 0; i < n3; ++i) {
                    int n7 = w_02.cE[i];
                    if (n7 == 73) {
                        n4 = i;
                    }
                    if (!PorataCraft.isPorataStat(n7)) continue;
                    if (n5 < 0) {
                        n5 = i;
                        continue;
                    }
                    n6 = i;
                    break;
                }
                if (n4 >= 0) {
                    w_02.xk = n5 < 0 ? n3 : n5;
                } else if (n5 < 0) {
                    w_02.xk = n3;
                    w_02.v(73, 0);
                } else {
                    w_02.xk = n6 < 0 ? n5 + 1 : n6;
                }
            }
        }
    }

    private static int sumOption(w_0 w_02, int n2) {
        if (w_02 == null) {
            return 0;
        }
        w_02.fU();
        int n3 = w_02.xk;
        if (n3 > 32) {
            n3 = 32;
        }
        int n4 = 0;
        for (int i = 0; i < n3; ++i) {
            if (w_02.cE[i] != n2) continue;
            n4 += w_02.cF[i];
        }
        return n4;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.w_0;

public final class DiscipleStatParity {
    private DiscipleStatParity() {
    }

    public static int compute(H h, int n2) {
        long l2;
        if (h == null) {
            return 1;
        }
        switch (n2) {
            case 0: {
                l2 = h.yq;
                break;
            }
            case 1: {
                l2 = h.yr;
                break;
            }
            case 2: {
                l2 = h.ys;
                break;
            }
            case 3: {
                l2 = (long)h.yt * 4L;
                break;
            }
            default: {
                l2 = h.yu;
            }
        }
        int n3 = 0;
        int n4 = 0;
        w_0[] w_0Array = h.b;
        if (w_0Array != null) {
            for (int i = 0; i < w_0Array.length; ++i) {
                w_0 w_02 = w_0Array[i];
                if (w_02 == null || w_02.av()) continue;
                w_02.fU();
                if (h.bc == 0 && DiscipleStatParity.fusionOnly(w_02)) continue;
                int n5 = w_02.xk;
                if (n5 > w_02.cE.length) {
                    n5 = w_02.cE.length;
                }
                if (n5 > w_02.cF.length) {
                    n5 = w_02.cF.length;
                }
                for (int j = 0; j < n5; ++j) {
                    int n6 = w_02.cE[j];
                    int n7 = w_02.cF[j];
                    if (w_02.cG >= 618 && w_02.cG <= 626 && (n6 == 147 || n6 == 77 || n6 == 103)) {
                        n7 = 3;
                    }
                    if (n2 == 0) {
                        if (n6 == 6 || n6 == 48) {
                            l2 += (long)n7;
                        } else if (n6 == 2 || n6 == 22) {
                            l2 += (long)n7 * 1000L;
                        }
                        if (n6 == 77) {
                            n3 += n7;
                        }
                    } else if (n2 == 1) {
                        if (n6 == 7 || n6 == 48) {
                            l2 += (long)n7;
                        } else if (n6 == 2 || n6 == 23) {
                            l2 += (long)n7 * 1000L;
                        }
                        if (n6 == 103) {
                            n3 += n7;
                        }
                    } else if (n2 == 2) {
                        if (n6 == 0) {
                            l2 += (long)n7;
                        }
                        if (n6 == 49 || n6 == 50 || n6 == 117 || n6 == 147) {
                            n3 += n7;
                        }
                    } else if (n2 == 3) {
                        if (n6 == 47) {
                            l2 += (long)n7;
                        }
                    } else if (n2 == 4 && n6 == 14) {
                        l2 += (long)n7;
                    }
                    if (n2 > 2 || n6 != 155) continue;
                    n4 += 50;
                }
            }
        }
        if (n2 <= 2 && n3 != 0) {
            l2 += l2 * (long)n3 / 100L;
        }
        if (n2 <= 2 && n4 > 0) {
            if (n4 > 100) {
                n4 = 100;
            }
            l2 -= l2 * (long)n4 / 100L;
        }
        if (l2 < 1L) {
            return 1;
        }
        if (l2 > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int)l2;
    }

    private static boolean fusionOnly(w_0 w_02) {
        int n2;
        int n3 = w_02.xk;
        if (n3 > w_02.cE.length) {
            n3 = w_02.cE.length;
        }
        for (n2 = 0; n2 < n3; ++n2) {
            if (w_02.cE[n2] != 38) continue;
            return true;
        }
        n2 = w_02.cG;
        return n2 == 601 || n2 == 602 || n2 == 603 || n2 == 639 || n2 == 640 || n2 == 641 || n2 == 885 || n2 == 1566;
    }
}


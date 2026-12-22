/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.H;
import a.a.r_0;
import a.a.w_0;
import a.a.y;
import a.ab;
import a.am;
import a.bW;
import a.bu_0;
import a.c_0;
import patch.AtomicSetBonus;
import patch.InventoryCompact;

/*
 * Renamed from a.a.v
 */
public final class v_0 {
    private v_0() {
    }

    public static void m(H h) {
        InventoryCompact.compact(h);
        if (h == null) {
            return;
        }
        y.fI();
        c_0 c_02 = c_0.a_c_0_a();
        c_02.var_a_ab_arr_a = v_0.a(h.e);
        v_0.o(c_02);
    }

    public static void n(H h) {
        if (h == null) {
            AtomicSetBonus.syncAtomicCooldowns(h);
            return;
        }
        y.fI();
        c_0 c_02 = c_0.a_c_0_a();
        c_02.var_a_ab_arr_c = v_0.a(h.d);
        c_02.var_a_ab_arr_a = v_0.a(h.e);
        c_02.var_a_ab_arr_b = v_0.a(h.f);
        v_0.o(c_02);
        AtomicSetBonus.syncAtomicCooldowns(h);
    }

    public static void o(H h) {
        if (h == null) {
            return;
        }
        c_0 c_02 = c_0.a_c_0_a();
        v_0.a(c_02.var_a_ab_arr_c, h.d);
        v_0.a(c_02.var_a_ab_arr_a, h.e);
        v_0.a(c_02.var_a_ab_arr_b, h.f);
    }

    static ab[] a(w_0[] w_0Array) {
        ab[] abArray = new ab[w_0Array.length];
        int n2 = 0;
        while (n2 < w_0Array.length) {
            w_0 w_02 = w_0Array[n2];
            if (w_02 != null && !w_02.av() && bW.a((short)w_02.cG) != null) {
                int n3;
                ab ab2 = new ab();
                ab2.a = bW.a((short)w_02.cG);
                ab2.jk = w_02.xh;
                ab2.jj = n2;
                w_02.fU();
                int n4 = 0;
                int n5 = 0;
                while (n5 < w_02.xk) {
                    n3 = w_02.cE[n5];
                    if (am.a_am_a().var_a_bu_0_arr_a != null && n3 >= 0 && n3 < am.a_am_a().var_a_bu_0_arr_a.length && am.a_am_a().var_a_bu_0_arr_a[n3] != null) {
                        ++n4;
                    }
                    ++n5;
                }
                ab2.b = new a.H[n4 == 0 ? 1 : n4];
                n5 = 0;
                n3 = 0;
                while (n3 < w_02.xk) {
                    int n6 = w_02.cE[n3];
                    if (am.a_am_a().var_a_bu_0_arr_a != null && n6 >= 0 && n6 < am.a_am_a().var_a_bu_0_arr_a.length && am.a_am_a().var_a_bu_0_arr_a[n6] != null) {
                        a.H h = new a.H();
                        if (w_02.cG == 521) {
                            bu_0 bu_02 = new bu_0();
                            bu_02.ui = n6;
                            bu_02.hL = am.dL ? "\u0110ang b\u1eadt" : "\u0110ang t\u1eaft";
                            h.a = bu_02;
                        } else {
                            h.a = am.a_am_a().var_a_bu_0_arr_a[n6];
                        }
                        int n7 = w_02.cF[n3];
                        h.fq = v_0.zzSetLineState(w_0Array, n6, n7);
                        ab2.b[n5++] = h;
                    }
                    ++n3;
                }
                if (n5 == 0) {
                    a.H h = new a.H();
                    h.a = am.a_am_a().var_a_bu_0_arr_a[73];
                    h.fq = 0;
                    ab2.b[0] = h;
                }
                abArray[n2] = ab2;
            }
            ++n2;
        }
        return abArray;
    }

    private static void a(ab[] abArray, w_0[] w_0Array) {
        if (abArray == null) {
            return;
        }
        int n2 = 0;
        while (n2 < w_0Array.length) {
            w_0 w_02 = w_0Array[n2];
            if (n2 >= abArray.length) {
                w_0Array[n2] = w_0.a();
            } else {
                ab ab2 = abArray[n2];
                if (ab2 == null || ab2.a == null) {
                    w_0Array[n2] = w_0.a();
                } else {
                    boolean bl2;
                    w_0 w_03 = new w_0();
                    w_03.cG = ab2.a.aj;
                    int n3 = w_03.xh = ab2.jk > 0 ? ab2.jk : 1;
                    if (w_02 != null && !w_02.av()) {
                        w_02.fU();
                    }
                    boolean bl3 = bl2 = w_02 != null && !w_02.av() && w_02.cG == w_03.cG && w_02.xk == 0 && v_0.a(ab2.b);
                    if (ab2.b != null) {
                        int n4 = 0;
                        while (n4 < ab2.b.length) {
                            if (ab2.b[n4] != null && ab2.b[n4].a != null && !bl2) {
                                w_03.v(ab2.b[n4].a.ui, ab2.b[n4].fq);
                            }
                            ++n4;
                        }
                    }
                    w_0Array[n2] = w_03;
                }
            }
            ++n2;
        }
    }

    private static boolean a(a.H[] hArray) {
        return hArray != null && hArray.length == 1 && hArray[0] != null && hArray[0].a != null && hArray[0].a.ui == 73 && hArray[0].fq == 0;
    }

    private static void o(c_0 c_02) {
        int n2 = 0;
        if (c_02.var_a_ab_arr_a != null) {
            int n3 = 0;
            while (n3 < c_02.var_a_ab_arr_a.length) {
                ab ab2 = c_02.var_a_ab_arr_a[n3];
                if (ab2 != null && ab2.a != null && ab2.a.aK == 6 && ab2.jk > 0) {
                    n2 += ab2.jk;
                }
                ++n3;
            }
        }
        am.ln = n2;
    }

    public static int zzSetLineState(w_0[] w_0Array, int n2, int n3) {
        int n4;
        int n5;
        switch (n2) {
            case 139: {
                n5 = 127;
                n4 = 5;
                break;
            }
            case 140: {
                n5 = 128;
                n4 = 5;
                break;
            }
            case 141: {
                n5 = 129;
                n4 = 5;
                break;
            }
            case 142: {
                n5 = 130;
                n4 = 5;
                break;
            }
            case 143: {
                n5 = 131;
                n4 = 5;
                break;
            }
            case 144: {
                n5 = 132;
                n4 = 5;
                break;
            }
            case 136: {
                n5 = 133;
                n4 = 5;
                break;
            }
            case 137: {
                n5 = 134;
                n4 = 5;
                break;
            }
            case 138: {
                n5 = 135;
                n4 = 5;
                break;
            }
            case 234: {
                n5 = 233;
                n4 = 5;
                break;
            }
            case 238: {
                n5 = 237;
                n4 = 2;
                break;
            }
            case 239: {
                n5 = 237;
                n4 = 4;
                break;
            }
            case 240: {
                n5 = 237;
                n4 = 5;
                break;
            }
            case 242: {
                n5 = 241;
                n4 = 2;
                break;
            }
            case 243: {
                n5 = 241;
                n4 = 4;
                break;
            }
            case 244: {
                n5 = 241;
                n4 = 5;
                break;
            }
            case 246: {
                n5 = 245;
                n4 = 2;
                break;
            }
            case 247: {
                n5 = 245;
                n4 = 4;
                break;
            }
            case 248: {
                n5 = 245;
                n4 = 5;
                break;
            }
            case 256: {
                n5 = 255;
                n4 = 2;
                break;
            }
            case 257: {
                n5 = 255;
                n4 = 4;
                break;
            }
            case 258: {
                n5 = 255;
                n4 = 5;
                break;
            }
            case 260: {
                n5 = 259;
                n4 = 2;
                break;
            }
            case 261: {
                n5 = 259;
                n4 = 4;
                break;
            }
            case 262: {
                n5 = 259;
                n4 = 5;
                break;
            }
            case 263: {
                n5 = 135;
                n4 = 2;
                break;
            }
            case 264: {
                n5 = 135;
                n4 = 4;
                break;
            }
            case 265: {
                n5 = 135;
                n4 = 5;
                break;
            }
            case 274: {
                n5 = 133;
                n4 = 2;
                break;
            }
            case 275: {
                n5 = 133;
                n4 = 4;
                break;
            }
            default: {
                return n3;
            }
        }
        try {
            w_0[] w_0Array2;
            H h = null;
            try {
                w_0Array2 = r_0.a();
                if (w_0Array2 != null) {
                    h = w_0Array2.var_a_a_H_b;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            w_0Array2 = w_0Array;
            if (h != null) {
                if (w_0Array == h.b || w_0Array == h.c) {
                    w_0Array2 = h.b;
                } else if (w_0Array == h.d || w_0Array == h.e || w_0Array == h.f || w_0Array == h.g) {
                    w_0Array2 = h.d;
                }
            }
            if (w_0Array2 == null) {
                return 0;
            }
            int n6 = w_0Array2.length > 5 ? 5 : w_0Array2.length;
            int n7 = 0;
            block36: for (int i = 0; i < n6; ++i) {
                w_0 w_02 = w_0Array2[i];
                if (w_02 == null || w_02.cE == null) continue;
                int n8 = w_02.xk;
                if (n8 < 0) {
                    n8 = 0;
                }
                if (n8 > w_02.cE.length) {
                    n8 = w_02.cE.length;
                }
                for (int j = 0; j < n8; ++j) {
                    if (w_02.cE[j] != n5) continue;
                    ++n7;
                    continue block36;
                }
            }
            return n7 >= n4 ? 1 : 0;
        }
        catch (Throwable throwable) {
            return 0;
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.e_0;
import a.a.w_0;
import patch.DH23Chest;

public final class BeanPack {
    private BeanPack() {
    }

    public static boolean isPack(int n2) {
        return n2 >= 293 && n2 <= 299 || n2 == 596 || n2 == 597;
    }

    public static int beanId(int n2) {
        switch (n2) {
            case 293: {
                return 13;
            }
            case 294: {
                return 60;
            }
            case 295: {
                return 61;
            }
            case 296: {
                return 62;
            }
            case 297: {
                return 63;
            }
            case 298: {
                return 64;
            }
            case 299: {
                return 65;
            }
            case 596: {
                return 352;
            }
            case 597: {
                return 523;
            }
        }
        return -1;
    }

    public static int level(int n2) {
        if (n2 >= 293 && n2 <= 299) {
            return n2 - 292;
        }
        if (n2 != 596) {
            if (n2 != 597) {
                return 0;
            }
        } else {
            return 8;
        }
        return 9;
    }

    public static boolean sanitize(w_0 w_02) {
        if (w_02 != null && BeanPack.isPack(w_02.cG)) {
            w_02.xi = -1;
            w_02.xj = 0;
            w_02.xk = 0;
            return true;
        }
        return false;
    }

    public static boolean use(H h, w_0 w_02) {
        block5: {
            block6: {
                block9: {
                    int n2;
                    block8: {
                        int n3;
                        block7: {
                            if (w_02 == null || !BeanPack.isPack(w_02.cG)) break block5;
                            int n4 = w_02.cG;
                            n3 = BeanPack.beanId(n4);
                            n2 = BeanPack.level(n4);
                            BeanPack.sanitize(w_02);
                            if (h == null) {
                                return true;
                            }
                            if (w_02.xh <= 0) {
                                return true;
                            }
                            if (n3 < 0) break block6;
                            if (w_02.xh != 1) break block7;
                            w_02.clear();
                            if (DH23Chest.addStack(h, n3, 30)) break block8;
                            w_02.cG = n4;
                            w_02.xh = 1;
                            w_02.xi = -1;
                            w_02.xj = 0;
                            w_02.xk = 0;
                            break block9;
                        }
                        if (!DH23Chest.addStack(h, n3, 30)) break block9;
                        --w_02.xh;
                    }
                    e_0.B("\u0110\u00e3 nh\u1eadn 30 \u0111\u1eadu th\u1ea7n c\u1ea5p " + n2);
                    return true;
                }
                e_0.B("H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y, c\u1ea7n 1 \u00f4 tr\u1ed1ng \u0111\u1ec3 m\u1edf g\u00f3i \u0111\u1eadu th\u1ea7n");
                return true;
            }
            return true;
        }
        return false;
    }
}


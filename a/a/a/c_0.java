/*
 * Decompiled with CFR 0.152.
 */
package a.a.a;

import a.a.H;
import a.a.O;
import a.a.a.TS;
import a.a.a.d_0;
import a.a.a.t_0;
import patch.BrolyMap214;
import patch.KarinMenus;
import patch.KarinStoryQuest;
import patch.MYUU;
import patch.PowerLimit;
import patch.WhisMenuAdapter;

/*
 * Renamed from a.a.a.C
 */
public final class c_0 {
    public static final int Al = 0;
    public static final int Am = 1;
    public static final int An = 2;
    public static final int Ao = 3;
    public static final int Ap = 4;
    public static final int Aq = 5;
    public static final int Ar = 6;
    public static final int As = 7;
    public static final int At = 8;
    public static final int Au = 9;
    public static final int Av = 10;
    public static final int Aw = 11;
    public static final int Ax = 12;
    public static final String hV = "Ch\u1ee9c n\u0103ng n\u00e0y ch\u01b0a c\u00f3 trong b\u1ea3n offline";
    public static final String hW = "20 n\u0103m tr\u01b0\u1edbc b\u1ecdn Android s\u00e1t th\u1ee7 \u0111\u00e3 \u0111\u00e1nh b\u1ea1i nh\u00f3m b\u1ea3o v\u1ec7 tr\u00e1i \u0111\u1ea5t c\u1ee7a S\u00f4ngoku v\u00e0 Ca\u0111\u00edc, P\u00f4c\u00f4l\u00f4 ...\nRi\u00eang S\u00f4ngoku v\u00ec b\u1ec7nh tim n\u00ean \u0111\u00e3 ch\u1ebft tr\u01b0\u1edbc \u0111\u00f3 n\u00ean kh\u00f4ng th\u1ec3 tham gia tr\u1eadn \u0111\u00e1nh...\nT\u1eeb \u0111\u00f3 \u0111\u1ebfn nay b\u1ecdn ch\u00fang t\u00e0n ph\u00e1 Tr\u00e1i \u0110\u1ea5t kh\u00f4ng h\u1ec1 th\u01b0\u01a1ng ti\u1ebfc\nCh\u00e1u v\u00e0 m\u1eb9 may m\u1eafn s\u1ed1ng s\u00f3t nh\u1edd l\u1ea9n tr\u1ed1n t\u1ea1i t\u1ea7ng h\u1ea7m c\u1ee7a c\u00f4ng ty Capsule...\nCh\u00e1u tuy c\u0169ng l\u00e0 si\u00eau xayda nh\u01b0ng c\u0169ng kh\u00f4ng th\u1ec3 l\u00e0m g\u00ec \u0111\u01b0\u1ee3c b\u1ecdn Android s\u00e1t th\u1ee7...\nCh\u1ec9 c\u00f3 S\u00f4ngoku m\u1edbi c\u00f3 th\u1ec3 \u0111\u00e1nh b\u1ea1i b\u1ecdn ch\u00fang\nm\u1eb9 ch\u00e1u \u0111\u00e3 ch\u1ebf t\u1ea1o th\u00e0nh c\u00f4ng c\u1ed7 m\u00e1y th\u1eddi gian\nv\u00e0 ch\u00e1u quay v\u1ec1 qu\u00e1 kh\u1ee9 \u0111\u1ec3 c\u1ee9u S\u00f4ngoku...\nB\u1ec7nh c\u1ee7a G\u00f4ku \u1edf qu\u00e1 kh\u1ee9 l\u00e0 nan y, nh\u01b0ng v\u1edbi tr\u00ecnh \u0111\u1ed9 y h\u1ecdc t\u01b0\u01a1ng lai ch\u1ec9 c\u1ea7n u\u1ed1ng thu\u1ed1c l\u00e0 kh\u1ecfi...\nH\u00e3y \u0111i theo ch\u00e1u \u0111\u1ebfn t\u01b0\u01a1ng lai gi\u00fap nh\u00f3m c\u1ee7a G\u00f4ku \u0111\u00e1nh b\u1ea1i b\u1ecdn Android s\u00e1t th\u1ee7\nKhi n\u00e0o ch\u00fa c\u1ea7n s\u1ef1 gi\u00fap \u0111\u1ee1 c\u1ee7a ch\u00e1u h\u00e3y \u0111\u1ebfn \u0111\u00e2y nh\u00e9";
    public static final String hX = "\u0110\u00e2y l\u00e0 c\u0103n c\u1ee9 c\u1ee7a Babi\u0111\u00e2y, n\u01a1i s\u1ee9c m\u1ea1nh c\u1ee7a m\u1ecdi ng\u01b0\u1eddi \u0111\u1ec1u b\u1ecb phong \u1ea5n.\nH\u00e3y \u0111\u00e1nh b\u1ea1i boss 10 l\u1ea7n \u1edf m\u1ed7i t\u1ea7ng \u0111\u1ec3 ho\u00e0n th\u00e0nh m\u1ee5c ti\u00eau.\nSau \u0111\u00f3 n\u00f3i chuy\u1ec7n v\u1edbi \u00d4sin v\u00e0 ch\u1ecdn xu\u1ed1ng t\u1ea7ng d\u01b0\u1edbi.\nT\u1ea1i ph\u00f2ng ch\u1ec9 huy, phong \u1ea5n s\u1ebd gi\u1ea3i ph\u00f3ng Mab\u01b0.\nH\u1ea1 Mab\u01b0 10 l\u1ea7n r\u1ed3i tr\u1edf v\u1ec1 \u0110\u1ea1i h\u1ed9i v\u00f5 thu\u1eadt b\u00e1o c\u00e1o v\u1edbi \u00d4sin.";

    private static b a_a_a_C$b_a(String string) {
        return new b(string, 5, 0);
    }

    private static b b(String string) {
        return new b(string, 0, 0);
    }

    private static b a(String string, int n2) {
        return new b(string, 1, n2);
    }

    private static b b(String string, int n2) {
        return new b(string, 3, n2);
    }

    private static b c(String string, int n2) {
        return new b(string, 4, n2);
    }

    private static b c(String string) {
        return new b(string, 2, 0);
    }

    private static b d(String string, int n2) {
        return new b(string, 6, n2);
    }

    private static b d(String string) {
        return new b(string, 7, 0);
    }

    private static b e(String string) {
        return new b(string, 8, 0);
    }

    private static b f(String string) {
        return new b(string, 9, 0);
    }

    private static b g(String string) {
        return new b(string, 10, 0);
    }

    private static b e(String string, int n2) {
        return new b(string, 11, n2);
    }

    private static b h(String string) {
        return new b(string, 12, 0);
    }

    private static b f(String string, int n2) {
        int n3 = c_0.aa(n2);
        return n3 < 0 ? new b(string, 5, -1) : new b(string, 1, n3);
    }

    private static a a_a_a_C$a_a(String string) {
        return new a(string, null, null, null);
    }

    private static a a(String string, b b2) {
        return new a(string, new String[]{b2.hZ}, new int[]{b2.Ay}, new int[]{b2.Az});
    }

    private static a a(String string, b b2, b b3) {
        return new a(string, new String[]{b2.hZ, b3.hZ}, new int[]{b2.Ay, b3.Ay}, new int[]{b2.Az, b3.Az});
    }

    private static a a(String string, b b2, b b3, b b4) {
        return new a(string, new String[]{b2.hZ, b3.hZ, b4.hZ}, new int[]{b2.Ay, b3.Ay, b4.Ay}, new int[]{b2.Az, b3.Az, b4.Az});
    }

    private static a a(String string, b b2, b b3, b b4, b b5) {
        return new a(string, new String[]{b2.hZ, b3.hZ, b4.hZ, b5.hZ}, new int[]{b2.Ay, b3.Ay, b4.Ay, b5.Ay}, new int[]{b2.Az, b3.Az, b4.Az, b5.Az});
    }

    private static a a(String string, b b2, b b3, b b4, b b5, b b6) {
        return new a(string, new String[]{b2.hZ, b3.hZ, b4.hZ, b5.hZ, b6.hZ}, new int[]{b2.Ay, b3.Ay, b4.Ay, b5.Ay, b6.Ay}, new int[]{b2.Az, b3.Az, b4.Az, b5.Az, b6.Az});
    }

    private static a a(String string, b b2, b b3, b b4, b b5, b b6, b b7) {
        return new a(string, new String[]{b2.hZ, b3.hZ, b4.hZ, b5.hZ, b6.hZ, b7.hZ}, new int[]{b2.Ay, b3.Ay, b4.Ay, b5.Ay, b6.Ay, b7.Ay}, new int[]{b2.Az, b3.Az, b4.Az, b5.Az, b6.Az, b7.Az});
    }

    private static a a(String string, b b2, b b3, b b4, b b5, b b6, b b7, b b8) {
        return new a(string, new String[]{b2.hZ, b3.hZ, b4.hZ, b5.hZ, b6.hZ, b7.hZ, b8.hZ}, new int[]{b2.Ay, b3.Ay, b4.Ay, b5.Ay, b6.Ay, b7.Ay, b8.Ay}, new int[]{b2.Az, b3.Az, b4.Az, b5.Az, b6.Az, b7.Az, b8.Az});
    }

    public static int aa(int n2) {
        int n3 = 0;
        while (n3 < t_0.u.length) {
            String[] stringArray = t_0.u[n3];
            if (d_0.b(stringArray[1], -1) == n2) {
                return d_0.b(stringArray[0], -1);
            }
            ++n3;
        }
        return -1;
    }

    private static int t(H h) {
        return h == null ? 21 : 21 + h.aX;
    }

    private static int u(H h) {
        return 5;
    }

    public static a a0(int n2, int n3, H h) {
        KarinStoryQuest.onStoryNpcTalk(h, n2, n3);
        KarinStoryQuest.onKarinTalk(h, n2, n3);
        if (KarinMenus.handles(n2, n3)) {
            return new a(KarinMenus.text(n2, n3), KarinMenus.labels(n2, n3), KarinMenus.actions(n2, n3), KarinMenus.data(n2, n3));
        }
        if (n2 == 43 && PowerLimit.kaioMenuActive(h)) {
            int[] nArray = new int[7];
            nArray[0] = 5;
            nArray[1] = 5;
            nArray[2] = 5;
            nArray[3] = 5;
            nArray[4] = 5;
            nArray[5] = 5;
            return new a("T\u1ed5 S\u01b0 Kaio s\u1ebd gi\u00fap con m\u1edf c\u00e1c gi\u1edbi h\u1ea1n s\u1ee9c m\u1ea1nh cao h\u01a1n", new String[]{"\u0110\u0103ng k\u00fd\nt\u1eadp\nt\u1ef1 \u0111\u1ed9ng", "\u0110\u1ed3ng \u00fd\nluy\u1ec7n t\u1eadp", "B\u1ea3n th\u00e2n\nCh\u1edd 2h30", "B\u1ea3n th\u00e2n\nN\u00e2ng ngay\n500tr v\u00e0ng", "\u0110\u1ec7 t\u1eed\nCh\u1edd 2h30", "\u0110\u1ec7 t\u1eed\nN\u00e2ng ngay\n500tr v\u00e0ng", "Kh\u00f4ng\n\u0111\u1ed3ng \u00fd"}, nArray, new int[7]);
        }
        if (n2 == 42) {
            if (!PowerLimit.kingVisible(h)) {
                return null;
            }
            int[] nArray = new int[5];
            nArray[0] = 5;
            nArray[1] = 5;
            nArray[2] = 5;
            nArray[3] = 5;
            return new a("Con mu\u1ed1n m\u1edf gi\u1edbi h\u1ea1n s\u1ee9c m\u1ea1nh b\u1eb1ng c\u00e1ch n\u00e0o?", new String[]{"B\u1ea3n th\u00e2n\nCh\u1edd 2h30", "B\u1ea3n th\u00e2n\nN\u00e2ng ngay\n500tr v\u00e0ng", "\u0110\u1ec7 t\u1eed\nCh\u1edd 2h30", "\u0110\u1ec7 t\u1eed\nN\u00e2ng ngay\n500tr v\u00e0ng", "T\u1eeb ch\u1ed1i"}, nArray, new int[5]);
        }
        switch (n2) {
            case 0: {
                return c_0.a_a_a_C$a_a("Con c\u1ed1 g\u1eafng theo Quy L\u00e3o Kame h\u1ecdc th\u00e0nh t\u00e0i, \u0111\u1eebng lo l\u1eafng cho ta.");
            }
            case 1: {
                return c_0.a_a_a_C$a_a("Con c\u1ed1 g\u1eafng theo Vua Vegeta h\u1ecdc th\u00e0nh t\u00e0i, \u0111\u1eebng lo l\u1eafng cho ta.");
            }
            case 2: {
                return c_0.a_a_a_C$a_a("Con c\u1ed1 g\u1eafng theo Tr\u01b0\u1edfng L\u00e3o Guru h\u1ecdc th\u00e0nh t\u00e0i, \u0111\u1eebng lo l\u1eafng cho ta.");
            }
            case 3: 
            case 4: {
                return null;
            }
            case 7: 
            case 8: 
            case 9: {
                String string;
                if (h != null && h.aX != n2 - 7) {
                    return c_0.a_a_a_C$a_a(n2 == 7 ? "Xin l\u1ed7i c\u01b0ng, ch\u1ecb ch\u1ec9 b\u00e1n \u0111\u1ed3 cho ng\u01b0\u1eddi Tr\u00e1i \u0110\u1ea5t" : (n2 == 8 ? "Xin l\u1ed7i anh, em ch\u1ec9 b\u00e1n \u0111\u1ed3 cho d\u00e2n t\u1ed9c Nam\u1ebfc" : "V\u1ec1 h\u00e0nh tinh h\u1ea1 \u0111\u1eb3ng c\u1ee7a ng\u01b0\u01a1i m\u00e0 mua \u0111\u1ed3 c\u00f9i nh\u00e9. T\u1ea1i \u0111\u00e2y ta ch\u1ec9 b\u00e1n \u0111\u1ed3 cho ng\u01b0\u1eddi Xayda th\u00f4i"));
                }
                int n4 = c_0.aa(n2);
                if (n4 < 0) {
                    return c_0.a_a_a_C$a_a("Hi\u1ec7n ch\u01b0a c\u00f3 m\u1eb7t h\u00e0ng offline.");
                }
                String string2 = n2 == 7 ? "C\u1eadu c\u1ea7n trang b\u1ecb g\u00ec c\u1ee9 \u0111\u1ebfn ch\u1ed7 t\u00f4i nh\u00e9" : (string = n2 == 8 ? "Anh c\u1ea7n trang b\u1ecb g\u00ec c\u1ee9 \u0111\u1ebfn ch\u1ed7 em nh\u00e9" : "Ng\u01b0\u01a1i c\u1ea7n trang b\u1ecb g\u00ec c\u1ee9 \u0111\u1ebfn ch\u1ed7 ta nh\u00e9");
                if (O.j(h)) {
                    return c_0.a(string, c_0.a("C\u1eeda\nh\u00e0ng", n4), c_0.c("Mua l\u1ea1i v\u1eadt ph\u1ea9m \u0111\u00e3 b\u00e1n"));
                }
                return c_0.a(string, c_0.a("C\u1eeda\nh\u00e0ng", n4));
            }
            case 10: {
                if (n3 == 84) {
                    String string = h == null || h.aX == 0 ? "\u0110\u1ebfn\nTr\u00e1i \u0110\u1ea5t" : (h.aX == 1 ? "\u0110\u1ebfn\nNam\u1ebfc" : "\u0110\u1ebfn\nXayda");
                    return c_0.a("T\u00e0u V\u0169 Tr\u1ee5 c\u1ee7a ta c\u00f3 th\u1ec3 \u0111\u01b0a c\u1eadu \u0111\u1ebfn h\u00e0nh tinh kh\u00e1c ch\u1ec9 trong 3 gi\u00e2y. C\u1eadu mu\u1ed1n \u0111i \u0111\u00e2u?", c_0.b(string, 24 + (h == null ? (byte)0 : h.aX)));
                }
                if (n3 == 24) {
                    return c_0.a("T\u00e0u V\u0169 Tr\u1ee5 c\u1ee7a ta c\u00f3 th\u1ec3 \u0111\u01b0a c\u1eadu \u0111\u1ebfn h\u00e0nh tinh kh\u00e1c ch\u1ec9 trong 3 gi\u00e2y. C\u1eadu mu\u1ed1n \u0111i \u0111\u00e2u?", c_0.b("\u0110\u1ebfn\nNam\u1ebfc", 25), c_0.b("\u0110\u1ebfn\nXayda", 26), c_0.b("Si\u00eau th\u1ecb", 84));
                }
                return null;
            }
            case 11: {
                if (n3 == 25) {
                    return c_0.a("T\u00e0u V\u0169 Tr\u1ee5 c\u1ee7a ta c\u00f3 th\u1ec3 \u0111\u01b0a c\u1eadu \u0111\u1ebfn h\u00e0nh tinh kh\u00e1c ch\u1ec9 trong 3 gi\u00e2y. C\u1eadu mu\u1ed1n \u0111i \u0111\u00e2u?", c_0.b("\u0110\u1ebfn\nTr\u00e1i \u0110\u1ea5t", 24), c_0.b("\u0110\u1ebfn\nXayda", 26), c_0.b("Si\u00eau th\u1ecb", 84));
                }
                return null;
            }
            case 12: {
                if (n3 == 19) {
                    String string = "\u0110\u1ed9i qu\u00e2n c\u1ee7a Fide \u0111ang \u1edf Thung l\u0169ng Nappa, ta s\u1ebd \u0111\u01b0a ng\u01b0\u01a1i \u0111\u1ebfn \u0111\u00f3";
                    if (h != null && h.yk == 19 && h.an == 0) {
                        return c_0.a(string, c_0.d("\u0110\u1ebfn ch\u1ed7\nKuku\n(50m v\u00e0ng)", -20), c_0.b("\u0110\u1ebfn Cold", 109), c_0.b("\u0110\u1ebfn\nNappa", 68), c_0.b("T\u1eeb ch\u1ed1i"));
                    }
                    if (h != null && h.yk == 19 && h.an == 1) {
                        return c_0.a(string, c_0.d("\u0110\u1ebfn ch\u1ed7\nM\u1eadp \u0111\u1ea7u \u0111inh\n(50m v\u00e0ng)", -21), c_0.b("\u0110\u1ebfn Cold", 109), c_0.b("\u0110\u1ebfn\nNappa", 68), c_0.b("T\u1eeb ch\u1ed1i"));
                    }
                    if (h != null && h.yk == 19 && h.an == 2) {
                        return c_0.a(string, c_0.d("\u0110\u1ebfn ch\u1ed7\nRambo\n(50m v\u00e0ng)", -22), c_0.b("\u0110\u1ebfn Cold", 109), c_0.b("\u0110\u1ebfn\nNappa", 68), c_0.b("T\u1eeb ch\u1ed1i"));
                    }
                    return c_0.a(string, c_0.b("\u0110\u1ebfn Cold", 109), c_0.b("\u0110\u1ebfn\nNappa", 68), c_0.b("T\u1eeb ch\u1ed1i"));
                }
                if (n3 == 68) {
                    return c_0.a("Ng\u01b0\u01a1i mu\u1ed1n v\u1ec1 Th\u00e0nh Ph\u1ed1 Vegeta", c_0.b("\u0110\u1ed3ng \u00fd", 19), c_0.b("T\u1eeb ch\u1ed1i"));
                }
                if (n3 == 26) {
                    return c_0.a("T\u00e0u v\u0169 tr\u1ee5 Xayda s\u1eed d\u1ee5ng c\u00f4ng ngh\u1ec7 m\u1edbi nh\u1ea5t, c\u00f3 th\u1ec3 \u0111\u01b0a ng\u01b0\u01a1i \u0111i b\u1ea5t k\u1ef3 \u0111\u00e2u, ch\u1ec9 c\u1ea7n tr\u1ea3 ti\u1ec1n l\u00e0 \u0111\u01b0\u1ee3c.", c_0.b("\u0110\u1ebfn\nTr\u00e1i \u0110\u1ea5t", 24), c_0.b("\u0110\u1ebfn\nNam\u1ebfc", 25), c_0.b("Si\u00eau th\u1ecb", 84));
                }
                return null;
            }
            case 13: {
                return c_0.a("Con mu\u1ed1n h\u1ecfi g\u00ec n\u00e0o?", c_0.g("N\u00f3i\nchuy\u1ec7n"), c_0.a_a_a_C$b_a("\u0110\u1ed5i \u0111i\u1ec3m\ns\u1ef1 ki\u1ec7n\n[0]"), c_0.a_a_a_C$b_a("Nh\u1eadn qu\u00e0\nKOL"), c_0.a_a_a_C$b_a("Nh\u1eadn qu\u00e0\nKOL VIP"));
            }
            case 14: {
                if (h != null && h.aX != 1) {
                    return c_0.a_a_a_C$a_a("Con h\u00e3y v\u1ec1 h\u00e0nh tinh c\u1ee7a m\u00ecnh m\u00e0 th\u1ec3 hi\u1ec7n");
                }
                return c_0.a("Ch\u00e0o con, ta r\u1ea5t vui khi g\u1eb7p \u0111\u01b0\u1ee3c con\nCon mu\u1ed1n l\u00e0m g\u00ec n\u00e0o ?", c_0.a_a_a_C$b_a("Nhi\u1ec7m v\u1ee5"), c_0.f("H\u1ecdc\nK\u1ef9 n\u0103ng"));
            }
            case 15: {
                if (h != null && h.aX != 2) {
                    return c_0.a_a_a_C$a_a("Con h\u00e3y v\u1ec1 h\u00e0nh tinh c\u1ee7a m\u00ecnh m\u00e0 th\u1ec3 hi\u1ec7n");
                }
                return c_0.a("Ch\u00e0o con, ta r\u1ea5t vui khi g\u1eb7p \u0111\u01b0\u1ee3c con\nCon mu\u1ed1n l\u00e0m g\u00ec n\u00e0o ?", c_0.a_a_a_C$b_a("Nhi\u1ec7m v\u1ee5"), c_0.f("H\u1ecdc\nK\u1ef9 n\u0103ng"));
            }
            case 16: {
                return null;
            }
            case 17: {
                if (n3 == 47 || n3 == 84) {
                    return c_0.a("Ng\u01b0\u01a1i mu\u1ed1n c\u00f3 th\u00eam ng\u1ecdc th\u00ec ch\u1ecbu kh\u00f3 l\u00e0m v\u00e0i nhi\u1ec7m v\u1ee5 s\u1ebd \u0111\u01b0\u1ee3c ng\u1ecdc th\u01b0\u1edfng", c_0.a_a_a_C$b_a("Nhi\u1ec7m v\u1ee5\nh\u00e0ng ng\u00e0y"), c_0.a_a_a_C$b_a("Nhi\u1ec7m v\u1ee5\nth\u00e0nh t\u00edch"), c_0.a_a_a_C$b_a("N\u1ea1p Ng\u1ecdc"), c_0.a_a_a_C$b_a("\u0110i\u1ec3m danh"), c_0.b("T\u1eeb ch\u1ed1i"));
                }
                return null;
            }
            case 18: {
                if (n3 == 46) {
                    return c_0.a("Mu\u1ed1n chi\u1ebfn th\u1eafng T\u00e0u P\u1ea3y P\u1ea3y ph\u1ea3i \u0111\u00e1nh b\u1ea1i \u0111\u01b0\u1ee3c ta \u0111\u00e3", c_0.a_a_a_C$b_a("\u0110\u0103ng k\u00fd\nt\u1eadp\nt\u1ef1 \u0111\u1ed9ng"), c_0.a_a_a_C$b_a("Nhi\u1ec7m v\u1ee5"), c_0.a_a_a_C$b_a("T\u1eadp luy\u1ec7n\nv\u1edbi\nTh\u1ea7n M\u00e8o"), c_0.a_a_a_C$b_a("Th\u00e1ch \u0111\u1ea5u\nTh\u1ea7n M\u00e8o"));
                }
                return null;
            }
            case 19: {
                if (n3 == 45) {
                    return c_0.a("Con \u0111\u00e3 m\u1ea1nh h\u01a1n ta, ta s\u1ebd ch\u1ec9 \u0111\u01b0\u1eddng cho con \u0111\u1ebfn Kaio\n\u0111\u1ec3 g\u1eb7p th\u1ea7n V\u0169 Tr\u1ee5 Ph\u01b0\u01a1ng B\u1eafc\nNg\u00e0i l\u00e0 th\u1ea7n cai qu\u1ea3n v\u0169 tr\u1ee5 n\u00e0y, h\u00e3y theo ng\u00e0i \u1ea5y h\u1ecdc v\u00f5 c\u00f4ng.", c_0.a_a_a_C$b_a("\u0110\u0103ng k\u00fd\nt\u1eadp\nt\u1ef1 \u0111\u1ed9ng"), c_0.a_a_a_C$b_a("T\u1eadp luy\u1ec7n\nv\u1edbi\nMr.P\u00f4P\u00f4"), c_0.a_a_a_C$b_a("T\u1eadp luy\u1ec7n\nv\u1edbi\nTh\u01b0\u1ee3ng \u0110\u1ebf"), c_0.b("\u0110\u1ebfn\nKaio", 48), c_0.a_a_a_C$b_a("Quay ng\u1ecdc\nMay m\u1eafn"));
                }
                if (n3 == 141) {
                    return c_0.a("H\u00e3y n\u1eafm l\u1ea5y tay ta mau!", c_0.b("v\u1ec1\nth\u1ea7n \u0111i\u1ec7n", 45));
                }
                return null;
            }
            case 20: {
                if (n3 == 48) {
                    return c_0.a("Con m\u1ea1nh nh\u1ea5t ph\u00eda b\u1eafc v\u0169 tr\u1ee5 n\u00e0y r\u1ed3i \u0111\u1ea5y\nnh\u01b0ng ngo\u00e0i v\u0169 tr\u1ee5 bao la kia v\u1eabn c\u00f3 nh\u1eefng k\u1ebb m\u1ea1nh h\u01a1n nh\u00ecu\ncon c\u1ea7n ph\u1ea3i t\u1eadp luy\u1ec7n \u0111\u1ec3 m\u1ea1nh h\u01a1n n\u1eefa", c_0.a_a_a_C$b_a("\u0110\u0103ng k\u00fd\nt\u1eadp\nt\u1ef1 \u0111\u1ed9ng"), c_0.a_a_a_C$b_a("T\u1eadp luy\u1ec7n\nv\u1edbi\nBubbles"), c_0.a_a_a_C$b_a("T\u1eadp luy\u1ec7n\nv\u1edbi\nTh\u1ea7n V\u0169 Tr\u1ee5"), c_0.a_a_a_C$b_a("Di chuy\u1ec3n"));
                }
                return null;
            }
            case 21: {
                if (n3 == 5) {
                    return c_0.a("Ng\u01b0\u1eddi t\u00ecm ta c\u00f3 vi\u1ec7c g\u00ec?", c_0.e("Ch\u1ee9c n\u0103ng\npha l\u00ea", 590), c_0.e("Chuy\u1ec3n ho\u00e1\ntrang b\u1ecb", 591), c_0.a_a_a_C$b_a("V\u00f5 \u0111\u00e0i\nSinh t\u1eed"), c_0.a_a_a_C$b_a("Ph\u00e2n r\u00e3\nTrang b\u1ecb\nK\u00edch ho\u1ea1t"), c_0.a_a_a_C$b_a("T\u00e1i t\u1ea1o\nCapsule\nK\u00edch ho\u1ea1t"));
                }
                if (n3 == 112 || n3 == 174 || n3 == 181) {
                    return c_0.a("Ng\u01b0\u01a1i t\u00ecm ta c\u00f3 vi\u1ec7c g\u00ec?", c_0.a_a_a_C$b_a("Quay v\u1ec1"), c_0.b("T\u1eeb ch\u1ed1i"));
                }
                return c_0.a("Ng\u01b0\u01a1i t\u00ecm ta c\u00f3 vi\u1ec7c g\u00ec?", c_0.a("B\u00f9a\n1 gi\u1edd", 6), c_0.a("B\u00f9a\n8 gi\u1edd", 7), c_0.a("B\u00f9a\n1 th\u00e1ng", 8), c_0.e("N\u00e2ng c\u1ea5p\nV\u1eadt ph\u1ea9m", 510), c_0.e("N\u00e2ng c\u1ea5p\nB\u00f4ng tai\nPorata", 521), c_0.e("M\u1edf ch\u1ec9 s\u1ed1\nB\u00f4ng tai\nPorata", 522), c_0.e("L\u00e0m ph\u00e9p\nNh\u1eadp \u0111\u00e1", 512), c_0.e("Nh\u1eadp\nNg\u1ecdc R\u1ed3ng", 513));
            }
            case 22: {
                if (n3 == 113) {
                    return c_0.a("\u0110\u1ea1i h\u1ed9i v\u00f5 thu\u1eadt Si\u00eau H\u1ea1ng\ndi\u1ec5n ra 24/7 k\u1ec3 c\u1ea3 ng\u00e0y l\u1ec5 v\u00e0 ch\u1ee7 nh\u1eadt\nH\u00e3y thi \u0111\u1ea5u ngay \u0111\u1ec3 kh\u1eb3ng \u0111\u1ecbnh \u0111\u1eb3ng c\u1ea5p c\u1ee7a m\u00ecnh nh\u00e9", c_0.a_a_a_C$b_a("Top 100\nCao Th\u1ee7"), c_0.a_a_a_C$b_a("H\u01b0\u1edbng\nd\u1eabn\nth\u00eam"), c_0.b("Thi \u0111\u1ea5u"), c_0.a_a_a_C$b_a("\u01afu ti\u00ean\n\u0111\u1ea5u ngay"), c_0.c("V\u1ec1\n\u0110\u1ea1i H\u1ed9i\nV\u00f5 Thu\u1eadt", 52));
                }
                return null;
            }
            case 23: {
                if (n3 == 42 || n3 == 43 || n3 == 44) {
                    return c_0.a("T\u00ednh \u0111i\u1ec3m m\u00e1y \u0111\u1ea5m n\u00e0o c\u00e1c th\u00ed sinh\nM\u00e1y \u0111\u1ea5m \u0111\u1eb1ng kia kh\u00f4ng ph\u1ea3i t\u00f4i.", c_0.a_a_a_C$b_a("Top 100\n Tr\u00e1i \u0111\u1ea5t"), c_0.a_a_a_C$b_a("Top 100\nNamek"), c_0.a_a_a_C$b_a("Top 100\nXayda"), c_0.a_a_a_C$b_a("Xem \u0111i\u1ec3m"), c_0.b("\u0110\u00f3ng"));
                }
                if (n3 == 52) {
                    return c_0.a("\u0110\u00e3 h\u1ebft h\u1ea1n \u0111\u0103ng k\u00fd thi \u0111\u1ea5u, xin vui l\u00f2ng ch\u1edd \u0111\u1ebfn gi\u1ea3i sau", c_0.a_a_a_C$b_a("Th\u00f4ng tin\nChi ti\u1ebft"), c_0.a_a_a_C$b_a("Gi\u1ea3i\nSi\u00eau H\u1ea1ng"), c_0.a_a_a_C$b_a("\u0110\u1ea1i H\u1ed9i\nV\u00f5 Thu\u1eadt\nL\u1ea7n th\u1ee9\n23"), c_0.b("\u0110\u00f3ng"));
                }
                if (n3 == 129) {
                    return c_0.a("\u0110\u1ea1i h\u1ed9i v\u00f5 thu\u1eadt l\u1ea7n th\u1ee9 23\nDi\u1ec5n ra b\u1ea5t k\u1ec3 ng\u00e0y \u0111\u00eam, ng\u00e0y ngh\u1ec9, ng\u00e0y l\u1ec5\nPh\u1ea7n th\u01b0\u1edfng v\u00f4 c\u00f9ng qu\u00fd gi\u00e1\nNhanh ch\u00f3ng tham gia n\u00e0o", c_0.a_a_a_C$b_a("H\u01b0\u1edbng\nd\u1eabn\nth\u00eam"), c_0.a_a_a_C$b_a("Thi \u0111\u1ea5u\n2 ng\u1ecdc"), c_0.a_a_a_C$b_a("Thi \u0111\u1ea5u\n50.000 v\u00e0ng"), c_0.c("V\u1ec1\n\u0110\u1ea1i H\u1ed9i\nV\u00f5 Thu\u1eadt", 52), c_0.b("T\u1eeb ch\u1ed1i"));
                }
                return null;
            }
            case 25: {
                if (n3 == 27) {
                    return c_0.a("Doanh tr\u1ea1i \u0110\u1ed9c Nh\u00e3n r\u1ea5t nguy hi\u1ec3m. Ng\u01b0\u01a1i mu\u1ed1n v\u00e0o th\u1eed s\u1ee9c m\u1ed9t m\u00ecnh?", c_0.h("V\u00e0o\ndoanh tr\u1ea1i"), c_0.b("Kh\u00f4ng"));
                }
                return null;
            }
            case 26: {
                return null;
            }
            case 28: {
                return c_0.a("C\u1eeda h\u00e0ng ch\u00fang t\u00f4i chuy\u00ean mua b\u00e1n h\u00e0ng hi\u1ec7u, h\u00e0ng \u0111\u1ed9c, c\u1ea3m \u01a1n b\u1ea1n \u0111\u00e3 gh\u00e9 th\u0103m.", c_0.a_a_a_C$b_a("H\u01b0\u1edbng\nd\u1eabn\nth\u00eam"), c_0.a_a_a_C$b_a("Mua b\u00e1n\nK\u00fd g\u1eedi"), c_0.b("T\u1eeb ch\u1ed1i"));
            }
            case 29: {
                if (n3 == 24 || n3 == 25 || n3 == 26) {
                    return c_0.a("Ta c\u00f3 th\u1ec3 gi\u00fap g\u00ec cho ng\u01b0\u01a1i?", c_0.a_a_a_C$b_a("H\u01b0\u1edbng\nd\u1eabn\nth\u00eam"), c_0.b("T\u1eeb ch\u1ed1i"));
                }
                return null;
            }
            case 30: 
            case 31: 
            case 32: 
            case 33: 
            case 34: 
            case 35: 
            case 36: {
                return c_0.a("Ta c\u00f3 th\u1ec3 gi\u00fap g\u00ec cho ng\u01b0\u01a1i?", c_0.c("V\u1ec1 nh\u00e0", c_0.t(h)), c_0.b("T\u1eeb ch\u1ed1i"));
            }
            case 37: {
                if (n3 == 102) {
                    return c_0.a("learn", c_0.f("C\u1eeda h\u00e0ng", 37));
                }
                return null;
            }
            case 38: {
                if (n3 == 102) {
                    return c_0.a("Ch\u00e0o ch\u00fa, ch\u00e1u c\u00f3 th\u1ec3 gi\u00fap g\u00ec?", c_0.d("K\u1ec3\nChuy\u1ec7n"), c_0.c("Quay v\u1ec1\nQu\u00e1 kh\u1ee9", c_0.u(h)));
                }
                return c_0.a("Ch\u00e0o ch\u00fa, ch\u00e1u c\u00f3 th\u1ec3 gi\u00fap g\u00ec?", c_0.d("K\u1ec3\nChuy\u1ec7n"), c_0.c("\u0110i \u0111\u1ebfn\nT\u01b0\u01a1ng lai", 102), c_0.b("T\u1eeb ch\u1ed1i"));
            }
            case 39: {
                if (c_0.q(h, 459)) {
                    return c_0.a("Xin ch\u00e0o, ta c\u00f3 m\u1ed9t s\u1ed1 v\u1eadt ph\u1ea9m \u0111\u1eb7c bi\u1ec7t c\u1eadu c\u00f3 mu\u1ed1n xem kh\u00f4ng?", c_0.a("C\u1eeda h\u00e0ng", 9), c_0.a("Gi\u1ea3m gi\u00e1\n80%", 30), c_0.a("M\u1edf r\u1ed9ng\nH\u00e0nh trang\nR\u01b0\u01a1ng \u0111\u1ed3", 22), c_0.a_a_a_C$b_a("Nh\u1eadp m\u00e3\nqu\u00e0 t\u1eb7ng"), c_0.a("C\u1eeda h\u00e0ng\nH\u1ea1n s\u1eed d\u1ee5ng", 23), c_0.a("Ti\u1ec7m\nH\u1edbt t\u00f3c", 5), c_0.a("Danh\nhi\u1ec7u", 26));
                }
                return c_0.a("Xin ch\u00e0o, ta c\u00f3 m\u1ed9t s\u1ed1 v\u1eadt ph\u1ea9m \u0111\u1eb7c bi\u1ec7t c\u1eadu c\u00f3 mu\u1ed1n xem kh\u00f4ng?", c_0.a("C\u1eeda h\u00e0ng", 9), c_0.a("M\u1edf r\u1ed9ng\nH\u00e0nh trang\nR\u01b0\u01a1ng \u0111\u1ed3", 22), c_0.a_a_a_C$b_a("Nh\u1eadp m\u00e3\nqu\u00e0 t\u1eb7ng"), c_0.a("C\u1eeda h\u00e0ng\nH\u1ea1n s\u1eed d\u1ee5ng", 23), c_0.a("Ti\u1ec7m\nH\u1edbt t\u00f3c", 5), c_0.a("Danh\nhi\u1ec7u", 26));
            }
            case 42: {
                return c_0.a("Con mu\u1ed1n n\u00e2ng gi\u1edbi h\u1ea1n s\u1ee9c m\u1ea1nh cho b\u1ea3n th\u00e2n hay \u0111\u1ec7 t\u1eed?", c_0.a_a_a_C$b_a("B\u1ea3n th\u00e2n"), c_0.a_a_a_C$b_a("\u0110\u1ec7 t\u1eed"), c_0.b("T\u1eeb ch\u1ed1i"));
            }
            case 43: {
                return c_0.a("T\u1eadp luy\u1ec7n v\u1edbi T\u1ed5 s\u01b0 Kaio s\u1ebd t\u0103ng s\u1ee9c m\u1ea1nh m\u1ed7i ph\u00fat, c\u00f3 th\u1ec3 t\u0103ng gi\u1ea3m t\u00f9y v\u00e0o kh\u1ea3 n\u0103ng \u0111\u00e1nh qu\u00e1i c\u1ee7a con", c_0.a_a_a_C$b_a("\u0110\u0103ng k\u00fd\nt\u1eadp\nt\u1ef1 \u0111\u1ed9ng"), c_0.a_a_a_C$b_a("\u0110\u1ed3ng \u00fd\nluy\u1ec7n t\u1eadp"), c_0.a_a_a_C$b_a("N\u00e2ng\nGi\u1edbi h\u1ea1n\nS\u1ee9c m\u1ea1nh"), c_0.b("Kh\u00f4ng\n\u0111\u1ed3ng \u00fd"));
            }
            case 44: {
                if (n3 == 50) {
                    return c_0.a("Ta c\u00f3 th\u1ec3 gi\u00fap g\u00ec cho ng\u01b0\u01a1i ?", c_0.c("\u0110\u1ebfn\nKaio", 48), c_0.c("\u0110\u1ebfn\nh\u00e0nh tinh\nBill", 154), c_0.b("T\u1eeb ch\u1ed1i"));
                }
                if (n3 == 154) {
                    return c_0.a("Ta c\u00f3 th\u1ec3 gi\u00fap g\u00ec cho ng\u01b0\u01a1i ?", c_0.c("\u0110\u1ebfn\nh\u00e0nh tinh\nng\u1ee5c t\u00f9", 155), c_0.b("T\u1eeb ch\u1ed1i"));
                }
                if (n3 == 155) {
                    return c_0.a("Ta c\u00f3 th\u1ec3 gi\u00fap g\u00ec cho ng\u01b0\u01a1i ?", c_0.c("Quay v\u1ec1", 154), c_0.b("T\u1eeb ch\u1ed1i"));
                }
                if (n3 == 165) {
                    return c_0.a("Mau h\u00fat n\u0103ng l\u01b0\u1ee3ng t\u00e0 \u00e1c trong ng\u01b0\u1eddi c\u1eadu \u1ea5y (D\u00f9ng t\u1ef1 \u0111\u1ed9ng luy\u1ec7n t\u1eadp)", c_0.b("V\u1ec1 nh\u00e0", c_0.t(h)), c_0.a_a_a_C$b_a("B\u00f9a h\u1ed7\ntr\u1ee3"), c_0.b("T\u1eeb ch\u1ed1i"));
                }
                if (n3 == 52) {
                    if (h != null && h.yk == 28 && h.an >= 1 && h.an <= 6) {
                        return c_0.a("B\u00e2y gi\u1edd t\u00f4i s\u1ebd b\u00ed m\u1eadt...\n\u0111u\u1ed5i theo 2 t\u00ean \u0111\u1ed3 t\u1ec3...\nQu\u00fd v\u1ecb n\u00e0o mu\u1ed1n \u0111i theo th\u00ec xin m\u1eddi !", c_0.c("\u0110i theo\n\u00d4sin", 114));
                    }
                    return c_0.a("V\u00e0o l\u00fac 12h t\u00f4i s\u1ebd b\u00ed m\u1eadt...\n\u0111u\u1ed5i theo 2 t\u00ean \u0111\u1ed3 t\u1ec3...\nQu\u00fd v\u1ecb n\u00e0o mu\u1ed1n \u0111i theo th\u00ec xin m\u1eddi !", c_0.b("Ok"));
                }
                if (n3 == 127) {
                    return c_0.a("Ta s\u1ebd ph\u00f9 h\u1ed9 ng\u01b0\u01a1i b\u1eb1ng\nngu\u1ed3n s\u1ee9c m\u1ea1nh c\u1ee7a Th\u1ea7n Kai\u00f4\n+1 tri\u1ec7u HP, +1 tri\u1ec7u KI, +10k S\u1ee9c \u0111\u00e1nh\nL\u01b0u \u00fd: s\u1ee9c m\u1ea1nh n\u00e0y s\u1ebd bi\u1ebfn m\u1ea5t khi ng\u01b0\u01a1i r\u1eddi kh\u1ecfi \u0111\u00e2y", c_0.a_a_a_C$b_a("Ph\u00f9 h\u1ed9\n10 ng\u1ecdc"), c_0.b("T\u1eeb ch\u1ed1i"), c_0.c("V\u1ec1\n\u0110\u1ea1i H\u1ed9i\nV\u00f5 Thu\u1eadt", 52));
                }
                if (n3 == 114 || n3 == 115 || n3 == 117 || n3 == 118 || n3 == 119) {
                    int n5 = h == null || h.yk != 28 ? -1 : (n3 == 114 && h.an >= 2 ? 115 : (n3 == 115 && h.an >= 3 ? 117 : (n3 == 117 && h.an >= 4 ? 118 : (n3 == 118 && h.an >= 5 ? 119 : (n3 == 119 && h.an >= 6 ? 120 : -1)))));
                    String string = "\u0110\u1eebng v\u1ed9i xem th\u01b0\u1eddng Babi\u0111\u00e2y, ngay \u0111\u1ebfn cha h\u1eafn l\u00e0 th\u1ea7n ma \u0111\u1ea1o s\u0129 Bibi\u0111\u00e2y khi c\u00f2n s\u1ed1ng c\u0169ng ph\u1ea3i s\u1ee3 h\u1eafn \u0111\u1ea5y!";
                    if (n5 < 0) {
                        return c_0.a(string, c_0.e("H\u01b0\u1edbng\nd\u1eabn\nth\u00eam"));
                    }
                    String string3 = n3 == 114 ? "Xu\u1ed1ng\nt\u1ea7ng 2" : (n3 == 115 ? "Xu\u1ed1ng\nt\u1ea7ng 3" : (n3 == 117 ? "Xu\u1ed1ng\nt\u1ea7ng 4" : (n3 == 118 ? "Xu\u1ed1ng\nt\u1ea7ng 5" : "Xu\u1ed1ng\nt\u1ea7ng cu\u1ed1i")));
                    return c_0.a(string, c_0.e("H\u01b0\u1edbng\nd\u1eabn\nth\u00eam"), c_0.c(string3, n5));
                }
                if (n3 == 120) {
                    return c_0.a("\u0110\u1eebng v\u1ed9i xem th\u01b0\u1eddng Babi\u0111\u00e2y, ngay \u0111\u1ebfn cha h\u1eafn l\u00e0 th\u1ea7n ma \u0111\u1ea1o s\u0129 Bibi\u0111\u00e2y khi c\u00f2n s\u1ed1ng c\u0169ng ph\u1ea3i s\u1ee3 h\u1eafn \u0111\u1ea5y!", c_0.e("H\u01b0\u1edbng\nd\u1eabn\nth\u00eam"), c_0.c("V\u1ec1 \u0110\u1ea1i h\u1ed9i\nv\u00f5 thu\u1eadt", 52));
                }
                return null;
            }
            case 45: {
                if (n3 == 50) {
                    return c_0.a("Ta c\u00f3 th\u1ec3 gi\u00fap g\u00ec cho ng\u01b0\u01a1i ?", c_0.c("\u0110\u1ebfn\nKaio", 48), c_0.b("T\u1eeb ch\u1ed1i"));
                }
                if (n3 == 52) {
                    return c_0.a("Ta c\u00f3 th\u1ec3 gi\u00fap g\u00ec cho ng\u01b0\u01a1i ?", c_0.b("T\u1eeb ch\u1ed1i"));
                }
                if (n3 == 114) {
                    if (h != null && h.yk == 28) {
                        return c_0.a("Ta c\u00f3 th\u1ec3 gi\u00fap g\u00ec cho ng\u01b0\u01a1i ?", c_0.c("V\u1ec1 nh\u00e0", c_0.t(h)), c_0.b("T\u1eeb ch\u1ed1i"));
                    }
                    return c_0.a_a_a_C$a_a("Ng\u01b0\u01a1i h\u00e3y v\u1ec1 phe c\u1ee7a m\u00ecnh m\u00e0 th\u1ec3 hi\u1ec7n");
                }
                return null;
            }
            case 46: {
                if (n3 == 114 || n3 == 115 || n3 == 117 || n3 == 118 || n3 == 119 || n3 == 120) {
                    return c_0.a("B\u1ecdn Kai\u00f4 do con nh\u00f3c \u00d4sin c\u1ea7m \u0111\u1ea7u \u0111\u00e3 c\u00f3 m\u1eb7t t\u1ea1i \u0111\u00e2y...H\u00e3y chu\u1ea9n b\u1ecb 'Ti\u1ebfp kh\u00e1ch' nh\u00e9!", c_0.e("H\u01b0\u1edbng\nd\u1eabn\nth\u00eam"), c_0.c("V\u1ec1 nh\u00e0", c_0.t(h)));
                }
                return null;
            }
            case 47: {
                return c_0.a("Ng\u01b0\u01a1i \u0111ang mu\u1ed1n t\u00ecm m\u1ea3nh v\u1ee1 v\u00e0 m\u1ea3nh h\u1ed3n b\u00f4ng tai Porata trong truy\u1ec1n thuy\u1ebft, ta s\u1ebd \u0111\u01b0a ng\u01b0\u01a1i \u0111\u1ebfn \u0111\u00f3 ?", c_0.a_a_a_C$b_a("Khi\u00eau chi\u1ebfn\nBoss"), c_0.a_a_a_C$b_a("\u0110i\u1ec3m danh\n+1 Capsule\nBang"), c_0.b("OK"), c_0.a_a_a_C$b_a("C\u1eeda H\u00e0ng\nBang h\u1ed9i"), c_0.b("T\u1eeb ch\u1ed1i"));
            }
            case 49: {
                return null;
            }
            case 50: {
                if (n3 == c_0.t(h)) {
                    return c_0.a("B\u01b0 b\u01b0 b\u01b0...", c_0.a_a_a_C$b_a("H\u1ee7y b\u1ecf\ntr\u1ee9ng"), c_0.a_a_a_C$b_a("\u1ea4p nhanh\n1.000.000.000 v\u00e0ng"), c_0.b("\u0110\u00f3ng"));
                }
                return null;
            }
            case 51: {
                return c_0.a("D\u01b0a h\u1ea5u \u0111ang l\u1edbn.\nC\u00f2n kho\u1ea3ng 00:00:00 n\u1eefa s\u1ebd ch\u00edn.", c_0.b("\u0110\u00f3ng"));
            }
            case 52: {
                return c_0.a("Ng\u01b0\u01a1i mu\u1ed1n d\u00e2ng s\u00ednh l\u1ec5?", c_0.a_a_a_C$b_a("\u0110\u1ed5i\nD\u01b0a h\u1ea5u"), c_0.a_a_a_C$b_a("D\u00e2ng\ns\u00ednh l\u1ec5"), c_0.a_a_a_C$b_a("D\u00e2ng\ns\u00ednh l\u1ec5\nx\u1ecbn"), c_0.a_a_a_C$b_a("D\u00e2ng\nb\u00e1nh d\u1ea7y"), c_0.a_a_a_C$b_a("D\u00e2ng\nb\u00e1nh ch\u01b0ng"));
            }
            case 53: {
                if (n3 == 19) {
                    return c_0.a("\u00c1c qu\u1ef7 truy\u1ec1n thuy\u1ebft Hirudegarn\n\u0111\u00e3 tho\u00e1t kh\u1ecfi phong \u1ea5n ng\u00e0n n\u0103m\nH\u00e3y gi\u00fap t\u00f4i ch\u1ebf ng\u1ef1 n\u00f3", c_0.c("OK", 126), c_0.b("T\u1eeb ch\u1ed1i"));
                }
                if (n3 == 126) {
                    return c_0.a("T\u00f4i s\u1ebd \u0111\u01b0a b\u1ea1n v\u1ec1", c_0.c("OK", 19), c_0.b("T\u1eeb ch\u1ed1i"));
                }
                return null;
            }
            case 55: {
                if (n3 == 154) {
                    return c_0.a("...", c_0.c("V\u1ec1\nth\u00e1nh \u0111\u1ecba\nKaio", 50), c_0.b("T\u1eeb ch\u1ed1i"));
                }
                if (n3 == 48) {
                    return c_0.a("Ch\u01b0a t\u1edbi gi\u1edd thi \u0111\u1ea5u, xem h\u01b0\u1edbng d\u1eabn \u0111\u1ec3 bi\u1ebft th\u00eam chi ti\u1ebft", c_0.a_a_a_C$b_a("N\u00f3i\nchuy\u1ec7n"), c_0.a_a_a_C$b_a("H\u01b0\u1edbng\nd\u1eabn\nth\u00eam"), c_0.a_a_a_C$b_a("\u0110\u1ed5i th\u1ee9c \u0103n\nl\u1ea5y phi\u1ebfu \u0103n"), c_0.f("\u0110\u1ed5i phi\u1ebfu \u0103n\nl\u1ea5y qu\u00e0", 55), c_0.b("T\u1eeb ch\u1ed1i"));
                }
                return null;
            }
            case 56: {
                if (n3 == 154) {
                    return c_0.a("Th\u1eed \u0111\u00e1nh v\u1edbi ta xem n\u00e0o.\nNg\u01b0\u01a1i c\u00f2n 1 l\u01b0\u1ee3t n\u1eefa c\u01a1 m\u00e0.", c_0.a_a_a_C$b_a("N\u00f3i chuy\u1ec7n"), c_0.a_a_a_C$b_a("H\u1ecdc\ntuy\u1ec7t k\u1ef9"), c_0.a_a_a_C$b_a("Top 100"), c_0.b("[LV:1]"));
                }
                if (n3 == 48) {
                    return c_0.a_a_a_C$a_a("Coming Soon");
                }
                return null;
            }
            case 60: {
                if (n3 == 80) {
                    return c_0.a("Ta m\u1edbi h\u1ea1 Fide, nh\u01b0ng n\u00f3 \u0111\u00e3 k\u1ecbp \u0111\u00e0o 1 c\u00e1i l\u1ed7\nH\u00e0nh tinh n\u00e0y s\u1eafp n\u1ed5 tung r\u1ed3i\nMau l\u01b0\u1ee3n th\u00f4i", c_0.b("Chu\u1ed3n", 131));
                }
                if (n3 == 131) {
                    return c_0.a("\u0110\u00e2y l\u00e0 \u0111\u00e2u? Xong cmnr", c_0.b("B\u00f3 tay"), c_0.b("V\u1ec1 ch\u1ed7 c\u0169", 80));
                }
                return null;
            }
            case 61: {
                return c_0.a("H\u00e3y c\u1ed1 g\u1eafng luy\u1ec7n t\u1eadp\nThu th\u1eadp 9.999 b\u00ed ki\u1ebfp \u0111\u1ec3 \u0111\u1ed5i trang ph\u1ee5c Yardrat nh\u00e9!", c_0.a_a_a_C$b_a("Nh\u1eadn\nth\u01b0\u1edfng"), c_0.b("OK"));
            }
            case 62: {
                if (n3 == 140) {
                    return c_0.a("H\u00e3y gi\u00fap ta \u0111\u00e1nh b\u1ea1i b\u1ea3n sao\nNg\u01b0\u01a1i ch\u1ec9 c\u00f3 5 ph\u00fat \u0111\u1ec3 h\u1ea1 h\u1eafn\nPh\u1ea7n th\u01b0\u1edfng cho ng\u01b0\u01a1i l\u00e0 1 b\u00ecnh Commeson", c_0.a_a_a_C$b_a("H\u01b0\u1edbng\nd\u1eabn\nth\u00eam"), c_0.b("OK"), c_0.b("T\u1eeb ch\u1ed1i"));
                }
                return null;
            }
            case 63: {
                if (n3 == 24) {
                    return c_0.a("G\u00f4 T\u00ean, Cal\u00edch v\u00e0 Monaka \u0111ang g\u1eb7p chuy\u1ec7n \u1edf h\u00e0nh tinh\nPotaufeu\nH\u00e3y \u0111\u1ebfn \u0111\u00f3 ngay", c_0.c("\u0110\u1ebfn\nPotaufeu", 140), c_0.b("T\u1eeb ch\u1ed1i"));
                }
                if (n3 == 139) {
                    return c_0.a("T\u00e0u V\u0169 Tr\u1ee5 c\u1ee7a ta c\u00f3 th\u1ec3 \u0111\u01b0a c\u1eadu \u0111\u1ebfn h\u00e0nh tinh kh\u00e1c ch\u1ec9 trong 3 gi\u00e2y.\nC\u1eadu mu\u1ed1n \u0111i \u0111\u00e2u?", c_0.b("\u0110\u1ebfn\nTr\u00e1i \u0110\u1ea5t", 24), c_0.b("\u0110\u1ebfn\nNam\u1ebfc", 25), c_0.b("\u0110\u1ebfn\nXayda", 26), c_0.b("T\u1eeb ch\u1ed1i"));
                }
                return null;
            }
            case 64: {
                return null;
            }
            case 67: {
                if (n3 == 0) {
                    return c_0.a("Th\u01b0\u1ee3ng \u0110\u1ebf v\u1eeba ph\u00e1t hi\u1ec7n ra 1 lo\u1ea1i kh\u00ed \u0111ang \u00e2m th\u1ea7m\nh\u1ee7y di\u1ec7t m\u1ecdi m\u1ea7m s\u1ed1ng tr\u00ean Tr\u00e1i \u0110\u1ea5t,\nn\u00f3 \u0111\u01b0\u1ee3c g\u1ecdi l\u00e0 Destron Gas.\nTa s\u1ebd \u0111\u01b0a c\u00e1c c\u1eadu \u0111\u1ebfn n\u01a1i \u1ea5y, c\u00e1c c\u1eadu \u0111\u00e3 s\u1eb5n s\u00e0ng ch\u01b0a?", c_0.a_a_a_C$b_a("Th\u00f4ng tin\nChi ti\u1ebft"), c_0.a_a_a_C$b_a("Top 100\nBang h\u1ed9i"), c_0.b("OK"), c_0.b("T\u1eeb ch\u1ed1i"));
                }
                return null;
            }
            case 70: {
                return c_0.a("Ng\u01b0\u1eddi t\u00ecm ta c\u00f3 vi\u1ec7c g\u00ec?", c_0.b("ok"));
            }
            case 71: {
                return null;
            }
            case 74: {
                return TS.menu();
            }
            case 81: {
                if (n3 == 5) {
                    return c_0.a("B\u1ea1n mu\u1ed1n h\u1ecfi chi?", c_0.a_a_a_C$b_a("Top\nH\u1ed9p qu\u00e0\nthi\u1ebfu nhi\n2025"), c_0.a_a_a_C$b_a("Top\nN\u01b0\u1edbc m\u00eda"), c_0.a_a_a_C$b_a("Top\nKem tr\u00e1i c\u00e2y"), c_0.f("C\u1eeda h\u00e0ng", 81), c_0.b("\u0110\u00f3ng"));
                }
                return null;
            }
            case 82: {
                return null;
            }
            case 84: {
                return c_0.a("C\u1eadu mu\u1ed1n u\u1ed1ng g\u00ec n\u00e0o", c_0.a_a_a_C$b_a("Mua 1 ly\nn\u01b0\u1edbc m\u00eda"), c_0.a_a_a_C$b_a("Mua 10 ly\nn\u01b0\u1edbc m\u00eda"));
            }
        }
        return null;
    }

    private static boolean q(H h, int n2) {
        if (h == null || h.e == null) {
            return false;
        }
        int n3 = 0;
        while (n3 < h.e.length) {
            if (h.e[n3] != null && !h.e[n3].av() && h.e[n3].cG == n2 && h.e[n3].xh > 0) {
                return true;
            }
            ++n3;
        }
        return false;
    }

    private c_0() {
    }

    public static a a(int n2, int n3, H h) {
        return (a)BrolyMap214.decorate(WhisMenuAdapter.decorate(MYUU.menuRoute(n2, n3, h), n2, n3), n2, n3);
    }

    private static a a(String string, b b2, b b3, b b4, b b5, b b6, b b7, b b8, b b9) {
        return new a(string, new String[]{b2.hZ, b3.hZ, b4.hZ, b5.hZ, b6.hZ, b7.hZ, b8.hZ, b9.hZ}, new int[]{b2.Ay, b3.Ay, b4.Ay, b5.Ay, b6.Ay, b7.Ay, b8.Ay, b9.Ay}, new int[]{b2.Az, b3.Az, b4.Az, b5.Az, b6.Az, b7.Az, b8.Az, b9.Az});
    }

    public static final class a {
        public final String hY;
        public final String[] aH;
        public final int[] df;
        public final int[] dg;

        public a(String string, String[] stringArray, int[] nArray, int[] nArray2) {
            this.hY = string;
            this.aH = stringArray;
            this.df = nArray;
            this.dg = nArray2;
        }
    }

    private static final class b {
        final String hZ;
        final int Ay;
        final int Az;

        b(String string, int n2, int n3) {
            this.hZ = string;
            this.Ay = n2;
            this.Az = n3;
        }
    }
}


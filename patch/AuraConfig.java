/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.e_0;
import a.a.r_0;
import a.a.x_0;
import a.ai_0;
import a.am;
import a.aq_0;
import a.ax_0;
import a.bv;
import a.c_0;
import a.q_0;
import a.t_0;
import patch.AuraPicker;
import patch.PlayerScope;
import patch.Store;

public final class AuraConfig {
    public static final int vX = 9;
    public static final int vY = 21;
    private static final long[] g = new long[]{1000L, 3000L, 15000L, 40000L, 90000L, 170000L, 340000L, 700000L, 1500000L, 15000000L, 150000000L, 1500000000L, 5000000000L, 10000000000L, 40000000000L, 50010000000L, 60010000000L, 70010000000L, 80010000000L, 100010000000L, 120000000000L, 160000000000L, 200000000000L};
    private static int vZ = -1;
    private static boolean loaded;
    private static String loadedKey;
    private static int selected;

    private AuraConfig() {
    }

    public static void fT() {
        int n2 = AuraConfig.maxUnlocked();
        if (n2 < 9) {
            e_0.B("Ch\u01b0a \u0111\u1ee7 s\u1ee9c m\u1ea1nh \u0111\u1ec3 ch\u1ecdn h\u00e0o quang");
            return;
        }
        AuraPicker.ap(n2);
    }

    static boolean o(int n2) {
        int n3 = AuraConfig.maxUnlocked();
        if (n2 < 9 || n2 > n3) {
            e_0.B("H\u00e0o quang ch\u01b0a \u0111\u01b0\u1ee3c m\u1edf");
            return false;
        }
        selected = n2;
        AuraConfig.save();
        e_0.B("\u0110\u00e3 ch\u1ecdn " + AuraConfig.h(n2));
        return true;
    }

    public static int int_a(c_0 c_02, int n2) {
        if (c_02 == null) {
            return n2;
        }
        AuraConfig.ensure();
        c_0 c_03 = c_0.a_c_0_a();
        c_0 c_04 = c_0.a_c_0_b();
        if (c_02 == c_03 && vZ >= 9 && vZ <= 21) {
            return vZ;
        }
        if (selected >= 9 && selected <= 21 && (c_02 == c_03 || c_02 == c_04)) {
            if (selected >= 20) {
                return selected;
            }
            if (selected > n2) {
                return n2;
            }
            return selected;
        }
        return n2;
    }

    static int a(long l2) {
        int n2 = -1;
        int n3 = 0;
        while (n3 < g.length && l2 >= g[n3]) {
            n2 = n3++;
        }
        if (n2 > 21) {
            return 21;
        }
        return n2;
    }

    static long b(int n2) {
        return n2 >= 0 && n2 < g.length ? g[n2] : Long.MAX_VALUE;
    }

    static String h(int n2) {
        block9: {
            int n3;
            String string;
            block7: {
                block5: {
                    block8: {
                        block6: {
                            byte by2;
                            block2: {
                                block4: {
                                    block3: {
                                        by2 = 0;
                                        r_0 r_02 = r_0.a();
                                        if (r_02 != null && r_02.var_a_a_H_b != null) {
                                            by2 = r_02.var_a_a_H_b.aX;
                                        }
                                        if (n2 < 9 || n2 > 12) break block2;
                                        if (by2 == 1) break block3;
                                        if (by2 == 2) break block4;
                                        string = "Si\u00eau nh\u00e2n c\u1ea5p ";
                                        break block5;
                                    }
                                    string = "Si\u00eau Nam\u1ebfc c\u1ea5p ";
                                    break block5;
                                }
                                string = "Si\u00eau Xayda c\u1ea5p ";
                                break block5;
                            }
                            if (n2 < 13 || n2 > 15) break block6;
                            if (by2 != 1) {
                                string = by2 != 2 ? "Th\u1ea7n Tr\u00e1i \u0110\u1ea5t c\u1ea5p " : "Th\u1ea7n Xayda c\u1ea5p ";
                            }
                            string = "Th\u1ea7n Nam\u1ebfc c\u1ea5p ";
                            n3 = n2 - 12;
                            break block7;
                        }
                        if (n2 < 16 || n2 > 18) break block8;
                        string = "Gi\u1edbi V\u01b0\u01a1ng Th\u1ea7n c\u1ea5p ";
                        n3 = n2 - 15;
                        break block7;
                    }
                    if (n2 < 19 || n2 > 21) break block9;
                    string = "Mr. Hollywood c\u1ea5p ";
                    n3 = n2 - 18;
                    break block7;
                }
                n3 = n2 - 8;
            }
            return string + n3;
        }
        return "";
    }

    static void b(x_0 x_02) {
    }

    static void i(q_0 q_02, int n2, int n3, int n4) {
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null) {
            return;
        }
        int n5 = c_02.var_int_p;
        int n6 = c_02.var_int_q;
        int n7 = c_02.var_int_g;
        int n8 = c_02.var_int_h;
        int n9 = c_02.var_int_x;
        int n10 = c_02.var_int_w;
        short s = c_02.var_short_n;
        int n11 = q_02.i();
        int n12 = q_02.j();
        vZ = n4;
        try {
            q_02.e(-n11, -n12);
            q_02.e(-am.kZ, -am.la);
            c_02.var_int_p = am.kZ + n2;
            c_02.var_int_q = am.la + n3;
            c_02.var_int_g = c_02.var_int_p;
            c_02.var_int_h = c_02.var_int_q;
            c_02.var_int_x = 1;
            c_02.var_int_w = 1;
            c_02.var_short_n = (short)-1;
            c_02.c(q_02);
            AuraConfig.f(q_02, c_02.var_int_p, c_02.var_int_q, n4, c_02.var_int_D);
        }
        finally {
            c_02.var_int_p = n5;
            c_02.var_int_q = n6;
            c_02.var_int_g = n7;
            c_02.var_int_h = n8;
            c_02.var_int_x = n9;
            c_02.var_int_w = n10;
            c_02.var_short_n = s;
            q_02.e(-q_02.i(), -q_02.j());
            q_02.e(n11, n12);
            vZ = -1;
        }
    }

    private static void f(q_0 q_02, int n2, int n3, int n4, int n5) {
        if (n4 < 9 || n4 > 13) {
            return;
        }
        AuraConfig.j(q_02, AuraConfig.p(n5), n2, n3);
        if (n4 >= 13) {
            if (n5 == 0) {
                AuraConfig.j(q_02, 132, n2, n3);
            } else if (n5 == 1) {
                AuraConfig.j(q_02, 114, n2, n3);
                AuraConfig.j(q_02, 131, n2, n3);
            } else {
                AuraConfig.j(q_02, 114, n2, n3);
            }
        }
    }

    private static void j(q_0 q_02, int n2, int n3, int n4) {
        if (am.var_a_bv_arr_a == null || n2 <= 0 || n2 > am.var_a_bv_arr_a.length) {
            return;
        }
        bv bv2 = am.var_a_bv_arr_a[n2 - 1];
        if (bv2 == null || bv2.a == null || bv2.a.length == 0) {
            return;
        }
        int n5 = ai_0.jW / 2 % bv2.a.length;
        t_0 t_02 = bv2.a[n5];
        aq_0.b(q_02, t_02.gk, n3 + t_02.gi, n4 + ai_0.ko + t_02.gj, 0, 3);
    }

    private static void void_a(c_0 c_02, int n2) {
        if (c_02 == null || n2 < 9 || n2 > 13) {
            return;
        }
        ax_0.a(AuraConfig.p(c_02.var_int_D), c_02, 1);
        if (n2 >= 13) {
            if (c_02.var_int_D == 0) {
                ax_0.a(132, c_02, 1);
            } else if (c_02.var_int_D == 1) {
                ax_0.a(114, c_02, 1);
                ax_0.a(131, c_02, 1);
            } else {
                ax_0.a(114, c_02, 1);
            }
        }
    }

    private static int p(int n2) {
        return n2 == 1 ? 132 : (n2 == 2 ? 131 : 114);
    }

    private static void ensure() {
        if (PlayerScope.changed("aura_select_scope")) {
            loaded = false;
            loadedKey = null;
            selected = -1;
            vZ = -1;
        }
        String string = PlayerScope.key("aura_selected_v1");
        if (!loaded || loadedKey == null || !loadedKey.equals(string)) {
            loaded = true;
            loadedKey = string;
            selected = -1;
            byte[] byArray = Store.read(string);
            if (byArray != null && byArray.length > 0) {
                int n2 = byArray[0] & 0xFF;
                selected = n2 == 255 ? -1 : n2;
            }
            if (selected >= 9 && (selected > 21 || selected > AuraConfig.maxUnlockedRaw())) {
                selected = -1;
            }
        }
    }

    private static void save() {
        if (loadedKey != null) {
            byte[] byArray = new byte[]{(byte)(selected < 0 ? 255 : selected)};
            Store.write(loadedKey, byArray);
        }
    }

    public static long power() {
        r_0 r_02 = r_0.a();
        if (r_02 != null && r_02.var_a_a_H_b != null) {
            return r_02.var_a_a_H_b.bS;
        }
        return 0L;
    }

    private static int maxUnlockedRaw() {
        try {
            c_0 c_02 = c_0.a_c_0_a();
            if (c_02 != null) {
                int n2;
                String string = c_02.var_java_lang_String_i;
                String[] stringArray = c_02.var_java_lang_String_arr_a;
                if (string != null && stringArray != null) {
                    for (n2 = 0; n2 < stringArray.length && n2 <= 21; ++n2) {
                        if (!string.equals(stringArray[n2])) continue;
                        return n2;
                    }
                }
                if ((n2 = c_02.var_int_J) >= 0 && n2 <= 21) {
                    return n2;
                }
            }
        }
        catch (Throwable throwable) {}
        return AuraConfig.a(AuraConfig.power());
    }

    public static int maxUnlocked() {
        AuraConfig.ensure();
        return AuraConfig.maxUnlockedRaw();
    }

    public static int selected() {
        AuraConfig.ensure();
        return selected;
    }

    public static void setPreview(int n2) {
        vZ = n2;
    }

    public static String[] append(String[] stringArray) {
        if (stringArray == null) {
            return new String[]{"Ch\u1ecdn h\u00e0o quang"};
        }
        String[] stringArray2 = new String[stringArray.length + 1];
        int n2 = 0;
        while (n2 < stringArray.length) {
            stringArray2[n2] = stringArray[n2];
            ++n2;
        }
        stringArray2[stringArray.length] = "Ch\u1ecdn h\u00e0o quang";
        return stringArray2;
    }

    public static boolean handleMenu(String string) {
        if ("Ch\u1ecdn h\u00e0o quang".equals(string)) {
            AuraConfig.fT();
            return true;
        }
        return false;
    }

    public static long renderPower(c_0 c_02) {
        if (c_02 == null) {
            return 0L;
        }
        AuraConfig.ensure();
        c_0 c_03 = c_0.a_c_0_a();
        c_0 c_04 = c_0.a_c_0_b();
        if (c_02 == c_03 && vZ >= 9 && vZ <= 21) {
            return AuraConfig.b(vZ);
        }
        if (selected >= 9 && selected <= 21 && (c_02 == c_03 || c_02 == c_04)) {
            return AuraConfig.b(selected);
        }
        return c_02.var_long_a;
    }

    public static void refreshLogin() {
        loaded = false;
        loadedKey = null;
        selected = -1;
        vZ = -1;
        try {
            c_0 c_02 = c_0.a_c_0_a();
            if (c_02 != null) {
                int n2;
                c_02.void_m();
                String[] stringArray = c_02.var_java_lang_String_arr_a;
                if (stringArray != null && (n2 = c_02.var_int_J) >= 0 && n2 < stringArray.length) {
                    c_02.var_java_lang_String_i = stringArray[n2];
                }
            }
        }
        catch (Throwable throwable) {}
    }
}


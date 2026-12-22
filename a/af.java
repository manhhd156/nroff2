/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.io.ConnectionNotFoundException
 *  javax.microedition.lcdui.Image
 */
package a;

import a.aS;
import a.aX;
import a.ai_0;
import a.am;
import a.ar_0;
import a.bM;
import a.bP;
import a.g_0;
import a.k;
import a.q_0;
import a.u_0;
import a.x_0;
import javax.microedition.io.ConnectionNotFoundException;
import javax.microedition.lcdui.Image;
import main.GameMidlet;

public final class af {
    public static boolean cc = false;
    public static boolean cd = false;
    private static Image ar = af.b("/mainImage/black.png");
    public static int jK = 1;
    public static byte Z = 0;
    public static byte var_byte_aa;
    public static byte ab;
    public static String var_java_lang_String_aa;
    public static boolean ce;

    static {
        var_byte_aa = 0;
        ab = (byte)5;
        ce = false;
    }

    public static void cp() {
        var_byte_aa = 0;
    }

    public static int e(Image image) {
        return jK == 5 ? image.getWidth() : image.getWidth();
    }

    public static int f(Image image) {
        return jK == 5 ? image.getHeight() : image.getWidth();
    }

    public static String a(long l2, int n2, boolean bl2, boolean bl3) {
        long l3 = (l2 + (long)(n2 * 1000) - System.currentTimeMillis()) / 1000L;
        return l3 <= 0L ? "" : String.valueOf(l3);
    }

    public static String d(long l2) {
        String string = "" + l2;
        boolean bl2 = false;
        try {
            int n2;
            String string2;
            if (l2 < 0L) {
                bl2 = true;
                l2 = -l2;
                string = "" + l2;
            }
            if (l2 >= 1000000000L) {
                string2 = "b";
                n2 = ("" + (l2 /= 1000000000L)).length();
            } else if (l2 >= 1000000L) {
                string2 = "m";
                n2 = ("" + (l2 /= 1000000L)).length();
            } else {
                if (l2 < 1000L) {
                    if (bl2) {
                        return "-" + string;
                    }
                    return string;
                }
                string2 = "k";
                n2 = ("" + (l2 /= 1000L)).length();
            }
            int n3 = Integer.parseInt(string.substring(n2, 2));
            string = n3 == 0 ? String.valueOf(string.substring(0, n2)) + string2 : (n3 % 10 == 0 ? String.valueOf(string.substring(0, n2)) + "," + string.substring(n2, 1) + string2 : String.valueOf(string.substring(0, n2)) + "," + string.substring(n2, 2) + string2);
        }
        catch (Exception exception) {}
        return bl2 ? "-" + string : string;
    }

    public static void cq() {
        try {
            GameMidlet.var_main_GameMidlet_a.platformRequest(aX.hl);
        }
        catch (ConnectionNotFoundException connectionNotFoundException) {
            connectionNotFoundException.printStackTrace();
        }
    }

    public static void f(q_0 q_02, int n2, int n3, int n4) {
        n4 = n4 / q_0.a(ar) + 1;
        int n5 = 0;
        while (n5 < n4) {
            q_02.a(ar, n2 + n5 * q_0.a(ar), n3, 0);
            ++n5;
        }
    }

    public static void cr() {
        while (g_0.au) {
            try {
                Thread.sleep(1000L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
        }
    }

    public static void j(boolean bl2) {
        System.out.println(">>>> OFFLINE: skip connection-fail flow");
    }

    public static void k(boolean bl2) {
        System.out.println(">>>> OFFLINE: skip connection-fail flow");
    }

    public static Image javax_microedition_lcdui_Image_a(String string) {
        String string2 = "/x" + q_0.fT + string;
        u_0.c("path load resource= " + string);
        Image image = aS.d(string);
        if (image == null) {
            String[] stringArray = u_0.a(u_0.a(string2, ".", 0)[0], "/", 0);
            byte[] byArray = x_0.byte_arr_a("x" + q_0.fT + stringArray[stringArray.length - 1]);
            if (byArray != null) {
                image = Image.createImage((byte[])byArray, (int)0, (int)byArray.length);
            }
        }
        return image;
    }

    public static Image b(String string) {
        Image image = null;
        try {
            image = aS.d(string);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return image;
    }

    public static Image c(String string) {
        string = "/x" + q_0.fT + string;
        Image image = null;
        try {
            image = Image.createImage((String)string);
        }
        catch (Exception exception) {}
        return image;
    }

    public static void al(q_0 q_02) {
        int n2 = 0;
        while (n2 < 5) {
            if (am.var_int_arr_bh[n2] != -1 && ai_0.a(am.var_int_arr_bc[n2], am.var_int_arr_bd[n2])) {
                if (am.var_int_arr_bi[n2] == 0) {
                    bP.z.b(q_02, am.E[n2], am.var_int_arr_bc[n2], am.var_int_arr_bd[n2], 2);
                } else if (am.var_int_arr_bi[n2] == 1) {
                    bP.B.b(q_02, am.E[n2], am.var_int_arr_bc[n2], am.var_int_arr_bd[n2], 2);
                } else if (am.var_int_arr_bi[n2] == 2) {
                    bP.C.b(q_02, am.E[n2], am.var_int_arr_bc[n2], am.var_int_arr_bd[n2], 2);
                } else if (am.var_int_arr_bi[n2] == 3) {
                    bP.B.b(q_02, am.E[n2], am.var_int_arr_bc[n2], am.var_int_arr_bd[n2], 2, bP.C);
                } else if (am.var_int_arr_bi[n2] == 8) {
                    bP.r.b(q_02, am.E[n2], am.var_int_arr_bc[n2], am.var_int_arr_bd[n2], 2, bP.f);
                } else if (am.var_int_arr_bi[n2] == 4) {
                    bP.s.b(q_02, am.E[n2], am.var_int_arr_bc[n2], am.var_int_arr_bd[n2], 2, bP.o);
                } else if (am.var_int_arr_bi[n2] == 5) {
                    bP.D.b(q_02, am.E[n2], am.var_int_arr_bc[n2], am.var_int_arr_bd[n2], 2);
                } else if (am.var_int_arr_bi[n2] == 6) {
                    bP.B.b(q_02, am.E[n2], am.var_int_arr_bc[n2], am.var_int_arr_bd[n2], 2, bP.z);
                } else if (am.var_int_arr_bi[n2] == 7) {
                    bP.c.b(q_02, am.E[n2], am.var_int_arr_bc[n2], am.var_int_arr_bd[n2], 2, bP.f);
                } else if (am.var_int_arr_bi[n2] == 9) {
                    bP.p.b(q_02, am.E[n2], am.var_int_arr_bc[n2], am.var_int_arr_bd[n2], 2, bP.f);
                } else if (am.var_int_arr_bi[n2] == 10) {
                    bP.l.b(q_02, am.E[n2], am.var_int_arr_bc[n2], am.var_int_arr_bd[n2], 2, bP.f);
                }
            }
            ++n2;
        }
    }

    public static long a() {
        return System.currentTimeMillis();
    }

    public static bM a_bM_a(String string) {
        bM bM2 = null;
        ar_0 ar_02 = null;
        ar_02 = k.a(string, k.c);
        if (ar_02.bD != null) {
            int n2 = ar_02.bD.getHeight() / ar_02.aw;
            if (n2 <= 0) {
                n2 = 1;
            }
            bM2 = new bM(ar_02.bD, ar_02.bD.getWidth(), n2);
        }
        return bM2;
    }

    public static void e(String string) {
    }
}


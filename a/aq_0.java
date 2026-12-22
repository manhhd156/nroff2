/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.J;
import a.O;
import a.a.r_0;
import a.aY;
import a.af;
import a.ai_0;
import a.am;
import a.c_0;
import a.q_0;
import a.x_0;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import javax.microedition.lcdui.Image;

/*
 * Renamed from a.aQ
 */
public final class aq_0 {
    public static int[][] l;
    public static Image[] j;
    public static J[] a;
    public static O ag;
    private static Image bC;
    public static byte[] k;
    public static O ah;
    private static int pf;
    public static short W;

    static {
        ag = new O("vKeys");
        bC = null;
        ah = new O("");
    }

    public static void dv() {
        j = null;
    }

    public static void dw() {
        System.gc();
        bC = Image.createRGBImage((int[])new int[]{-2013265920}, (int)1, (int)1, (boolean)true);
    }

    public aq_0() {
        aq_0.dy();
    }

    public static void dx() {
        new aq_0();
    }

    private static void dy() {
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(x_0.byte_arr_a("NR_image")));
            int n2 = dataInputStream.readShort();
            l = new int[n2][5];
            int n3 = 0;
            while (n3 < n2) {
                aq_0.l[n3][0] = dataInputStream.readUnsignedByte();
                aq_0.l[n3][1] = dataInputStream.readShort();
                aq_0.l[n3][2] = dataInputStream.readShort();
                aq_0.l[n3][3] = dataInputStream.readShort();
                aq_0.l[n3][4] = dataInputStream.readShort();
                if (!(n3 >= 84 && n3 <= 90 || n3 >= 372 && n3 <= 384 || n3 >= 371 && n3 <= 377 || l[n3][1] < 256 && l[n3][3] < 256 && l[n3][2] < 256 && l[n3][4] < 256)) {
                    aq_0.l[n3] = null;
                }
                ++n3;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static void B(int n2) {
        if (q_0.fT == 1) {
            Image image = af.b("/SmallImage/Small" + n2 + ".png");
            if (image != null) {
                aq_0.a[n2] = new J(image, n2);
            } else {
                aq_0.a[n2] = new J(bC, n2);
                if (ai_0.var_a_aG_a == ai_0.var_a_ah_a) {
                    aY.a().S(n2);
                } else {
                    ah.b(a[n2]);
                }
            }
        } else {
            Image image = af.b("/SmallImage/Small" + n2 + ".png");
            if (image != null) {
                aq_0.a[n2] = new J(image, n2);
            } else {
                boolean bl2 = false;
                byte[] byArray = x_0.byte_arr_a(String.valueOf(q_0.fT) + "Small" + n2);
                if (byArray != null) {
                    if (k != null && byArray.length % 127 != k[n2]) {
                        bl2 = true;
                    }
                    if (!bl2) {
                        Image image2 = Image.createImage((byte[])byArray, (int)0, (int)byArray.length);
                        if (image2 != null) {
                            aq_0.a[n2] = new J(image2, n2);
                        } else {
                            bl2 = true;
                        }
                    }
                } else {
                    bl2 = true;
                }
                if (bl2) {
                    aq_0.a[n2] = new J(bC, n2);
                    if (ai_0.var_a_aG_a == ai_0.var_a_ah_a) {
                        aY.a().S(n2);
                        return;
                    }
                    ah.b(a[n2]);
                }
            }
        }
    }

    public static void a(q_0 q_02, int n2, int n3, int n4, int n5, int n6) {
        aq_0.b(q_02, n2, n3, n4, 0, n6);
    }

    public static void b(q_0 q_02, int n2, int n3, int n4, int n5, int n6) {
        try {
            if (r_0.a().gk) {
                if (l == null) {
                    aq_0.dx();
                }
                if (j == null && !ai_0.cg) {
                    aq_0.dv();
                }
            }
            if (j == null) {
                J j = a[n2];
                if (j == null) {
                    aq_0.B(n2);
                    return;
                }
                q_02.a(j.V, 0, 0, q_0.a(j.V), q_0.b(j.V), n5, n3, n4, n6);
                return;
            }
            if (l != null) {
                if (n2 < l.length && l[n2] != null && l[n2][1] < 256 && l[n2][3] < 256 && l[n2][2] < 256 && l[n2][4] < 256) {
                    if (l[n2][0] != 4 && j[l[n2][0]] != null) {
                        q_02.a(j[l[n2][0]], l[n2][1], l[n2][2], l[n2][3], l[n2][4], n5, n3, n4, n6);
                        return;
                    }
                    J j = a[n2];
                    if (j == null) {
                        aq_0.B(n2);
                        return;
                    }
                    j.b(q_02, n5, n3, n4, n6);
                    return;
                }
                J j = a[n2];
                if (j == null) {
                    aq_0.B(n2);
                    return;
                }
                j.b(q_02, n5, n3, n4, n6);
                return;
            }
            if (ai_0.var_a_aG_a != am.a_am_a()) {
                J j = a[n2];
                if (j == null) {
                    aq_0.B(n2);
                    return;
                }
                j.b(q_02, n5, n3, n4, n6);
                return;
            }
        }
        catch (Exception exception) {}
    }

    public static void a(q_0 q_02, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        try {
            if (j == null) {
                J j = a[n2];
                if (j == null) {
                    aq_0.B(n2);
                    return;
                }
                q_02.a(j.V, 0, n3 * n6, n6, n7, n8, n4, n5, n9);
                return;
            }
            if (l != null) {
                if (n2 < l.length && l[n2] != null && l[n2][1] < 256 && l[n2][3] < 256 && l[n2][2] < 256 && l[n2][4] < 256) {
                    if (l[n2][0] != 4 && j[l[n2][0]] != null) {
                        q_02.a(j[l[n2][0]], 0, n3 * n6, n6, n7, n8, n4, n5, n9);
                        return;
                    }
                    J j = a[n2];
                    if (j == null) {
                        aq_0.B(n2);
                        return;
                    }
                    j.a(q_02, n8, n3, n4, n5, n6, n7, n9);
                    return;
                }
                J j = a[n2];
                if (j == null) {
                    aq_0.B(n2);
                    return;
                }
                j.a(q_02, n8, n3, n4, n5, n6, n7, n9);
                return;
            }
            if (ai_0.var_a_aG_a != am.a_am_a()) {
                J j = a[n2];
                if (j == null) {
                    aq_0.B(n2);
                    return;
                }
                j.a(q_02, n8, n3, n4, n5, n6, n7, n9);
                return;
            }
        }
        catch (Exception exception) {}
    }

    public static void dz() {
        int n2 = 0;
        if (ai_0.jW % 1000 == 0) {
            int n3 = 0;
            while (n3 < a.length) {
                if (a[n3] != null) {
                    ++n2;
                    J j = a[n3];
                    ++j.fx;
                    if (j.fx - j.fw > 1 && !c_0.a_c_0_a().boolean_a(j.fv)) {
                        aq_0.a[j.fv] = null;
                    }
                    ++pf;
                }
                ++n3;
            }
            if (n2 > 256) {
                a = new J[W];
            }
        }
    }
}


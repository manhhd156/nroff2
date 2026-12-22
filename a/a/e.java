/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.H;
import a.a.S;
import a.a.a.d_0;
import a.a.a.y;
import a.a.aJ;
import a.a.b_0;
import a.a.e_0;
import a.a.h_0;
import a.a.r_0;
import a.ai_0;
import a.i_0;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import patch.NamekCycle;

public final class e {
    private static final int[] ct;
    private static final int[] cu;
    private static int vX;
    private static int vY;
    private static boolean gs;
    private static boolean gt;

    static {
        int[] nArray = new int[16];
        nArray[0] = -1;
        nArray[1] = 47;
        nArray[2] = 45;
        nArray[4] = 7;
        nArray[5] = 14;
        nArray[6] = 5;
        nArray[7] = 20;
        nArray[8] = 13;
        nArray[9] = -2;
        nArray[10] = 27;
        nArray[11] = 19;
        nArray[12] = 79;
        nArray[13] = 84;
        nArray[14] = 154;
        nArray[15] = 52;
        ct = nArray;
        cu = new int[20];
        vY = -1;
    }

    private e() {
    }

    public static void fr() {
        if (NamekCycle.blockNativeCapsule()) {
            return;
        }
        aJ.hl();
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        vX = 0;
        gs = false;
        if (vY >= 0 && vY != 21 && vY != 22 && vY != 23 && !e.s(vY)) {
            gs = e.h(vY, h.vP);
        }
        int n2 = 0;
        while (n2 < ct.length) {
            int n3 = ct[n2];
            if (n3 == -1) {
                n3 = 21 + h.aX;
            } else if (n3 == -2) {
                n3 = 24 + h.aX;
            }
            e.h(n3, h.vP);
            ++n2;
        }
        if (vX == 0) {
            e_0.B("Kh\u00f4ng c\u00f3 \u0111\u1ecba \u0111i\u1ec3m c\u00f3 th\u1ec3 \u0111\u1ebfn");
            return;
        }
        ai_0.var_a_aa_0_a.var_java_lang_String_arr_p = new String[vX];
        ai_0.var_a_aa_0_a.q = new String[vX];
        n2 = 0;
        while (n2 < vX) {
            String string;
            String[] stringArray = y.e(cu[n2]);
            String string2 = string = stringArray == null ? "B\u1ea3n \u0111\u1ed3" : stringArray[1];
            if (n2 == 0 && gs) {
                string = "V\u1ec1 ch\u1ed7 c\u0169: " + string;
            } else if (cu[n2] >= 21 && cu[n2] <= 23) {
                string = "V\u1ec1 nh\u00e0";
            }
            ai_0.var_a_aa_0_a.var_java_lang_String_arr_p[n2] = string;
            ai_0.var_a_aa_0_a.q[n2] = e.a(stringArray);
            ++n2;
        }
        gt = true;
        ai_0.var_a_aa_0_a.aW();
        ai_0.var_a_aa_0_a.bq();
        System.out.println(">>>> OFFLINE CAPSULE: native map panel count=" + vX);
    }

    public static boolean a(byte[] byArray) {
        H h;
        int n2;
        block7: {
            block6: {
                if (gt && NamekCycle.blockNativeCapsule()) {
                    gt = false;
                    return true;
                }
                if (!gt) {
                    return false;
                }
                gt = false;
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                n2 = dataInputStream.readUnsignedByte();
                if (n2 >= 0 && n2 < vX) break block6;
                e_0.B("Kh\u00f4ng th\u1ec3 th\u1ef1c hi\u1ec7n");
                return true;
            }
            h = r_0.a().var_a_a_H_b;
            if (h != null) break block7;
            return true;
        }
        try {
            int n3 = cu[n2];
            int n4 = h.vP;
            boolean bl2 = n2 == 0 && gs;
            int n5 = e.v(n3);
            boolean bl3 = b_0.m(n4) && !b_0.m(n3);
            vY = bl2 || bl3 ? -1 : n4;
            S.i(n3, n5, 5);
            System.out.println(">>>> OFFLINE CAPSULE: " + n4 + " -> " + n3 + " at " + n5 + ",5");
        }
        catch (Exception exception) {
            e_0.B("Kh\u00f4ng th\u1ec3 th\u1ef1c hi\u1ec7n");
        }
        return true;
    }

    private static boolean h(int n2, int n3) {
        if (n2 == n3 || y.e(n2) == null) {
            return false;
        }
        int n4 = 0;
        while (n4 < vX) {
            if (cu[n4] == n2) {
                return false;
            }
            ++n4;
        }
        if (vX >= cu.length) {
            return false;
        }
        e.cu[e.vX++] = n2;
        return true;
    }

    private static String a(String[] stringArray) {
        int n2;
        int n3 = n2 = stringArray == null ? -1 : d_0.b(stringArray[6], -1);
        if (n2 == 0) {
            return "Tr\u00e1i \u0111\u1ea5t";
        }
        if (n2 == 1) {
            return "Nam\u1ebfc";
        }
        if (n2 == 2) {
            return "Xayda";
        }
        return "V\u0169 tr\u1ee5";
    }

    private static boolean s(int n2) {
        return n2 >= 92 && n2 <= 94 || n2 >= 96 && n2 <= 100 || n2 == 102 || n2 == 103 || n2 >= 135 && n2 <= 138;
    }

    static int v(int n2) {
        InputStream inputStream;
        block4: {
            try {
                inputStream = i_0.a("/mymap/" + n2);
                if (inputStream == null) {
                    inputStream = i_0.a("/map/tile_map_data/" + n2);
                }
                if (inputStream != null) break block4;
                return 200;
            }
            catch (Exception exception) {
                return 200;
            }
        }
        int n3 = inputStream.read();
        inputStream.close();
        int n4 = n3 * 24;
        return n4 - 100 > 100 ? 100 + e.w(n4 - 200) : 100;
    }

    private static int w(int n2) {
        return n2 <= 0 ? 0 : h_0.w(n2);
    }
}


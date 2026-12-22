/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a.a;

import a.i_0;
import a.k;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import javax.microedition.lcdui.Image;

public final class t {
    private static final String[][] t = new String[][]{{"mount_10_0", "3"}, {"mount_10_1", "3"}, {"mount_1_0", "3"}, {"mount_11_0", "4"}, {"mount_11_1", "4"}, {"mount_1_1", "3"}, {"mount_12_0", "4"}, {"mount_12_1", "4"}, {"mount_13_0", "4"}, {"mount_13_1", "4"}, {"mount_14_0", "4"}, {"mount_14_1", "4"}, {"mount_15_0", "4"}, {"mount_15_1", "4"}, {"mount_16_0", "4"}, {"mount_16_1", "4"}, {"mount_17_0", "4"}, {"mount_17_1", "4"}, {"mount_18_0", "4"}, {"mount_18_1", "4"}, {"mount_19_0", "4"}, {"mount_19_1", "4"}, {"mount_20_0", "2"}, {"mount_20_1", "2"}, {"mount_2_0", "3"}, {"mount_21_0", "4"}, {"mount_21_1", "4"}, {"mount_2_1", "3"}, {"mount_22_0", "4"}, {"mount_22_1", "4"}, {"mount_23_0", "4"}, {"mount_23_1", "4"}, {"mount_24_0", "4"}, {"mount_24_1", "4"}, {"mount_25_0", "4"}, {"mount_25_1", "4"}, {"mount_26_0", "4"}, {"mount_26_1", "4"}, {"mount_27_0", "4"}, {"mount_27_1", "4"}, {"mount_28_0", "4"}, {"mount_28_1", "4"}, {"mount_29_0", "4"}, {"mount_29_1", "4"}, {"mount_30_0", "6"}, {"mount_30_1", "6"}, {"mount_3_0", "3"}, {"mount_31_0", "4"}, {"mount_31_1", "4"}, {"mount_3_1", "3"}, {"mount_32_0", "6"}, {"mount_32_1", "6"}, {"mount_33_0", "6"}, {"mount_33_1", "6"}, {"mount_34_0", "3"}, {"mount_34_1", "3"}, {"mount_35_0", "6"}, {"mount_35_1", "6"}, {"mount_36_0", "4"}, {"mount_36_1", "4"}, {"mount_37_0", "4"}, {"mount_37_1", "4"}, {"mount_38_0", "4"}, {"mount_38_1", "4"}, {"mount_39_0", "4"}, {"mount_39_1", "4"}, {"mount_40_0", "4"}, {"mount_40_1", "4"}, {"mount_4_0", "2"}, {"mount_41_0", "4"}, {"mount_41_1", "4"}, {"mount_4_1", "2"}, {"mount_42_0", "4"}, {"mount_42_1", "4"}, {"mount_43_0", "4"}, {"mount_43_1", "4"}, {"mount_44_0", "4"}, {"mount_44_1", "4"}, {"mount_45_0", "4"}, {"mount_45_1", "4"}, {"mount_46_0", "6"}, {"mount_46_1", "6"}, {"mount_47_0", "4"}, {"mount_47_1", "4"}, {"mount_5_0", "3"}, {"mount_5_1", "3"}, {"mount_6_0", "3"}, {"mount_6_1", "3"}, {"mount_7_0", "4"}, {"mount_7_1", "4"}, {"mount_8_0", "3"}, {"mount_8_1", "3"}, {"mount_9_0", "4"}, {"mount_9_1", "4"}};

    private t() {
    }

    public static boolean h(byte[] byArray) {
        byte[] byArray2;
        String string;
        block3: {
            try {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                string = dataInputStream.readUTF();
                byArray2 = a.a.t.c(string);
                if (byArray2 != null) break block3;
                System.out.println(">> OFFLINE IMGBYNAME: not bundled " + string);
                return false;
            }
            catch (Exception exception) {
                System.out.println(">> OFFLINE IMGBYNAME: unreadable request");
                return false;
            }
        }
        Image image = Image.createImage((byte[])byArray2, (int)0, (int)byArray2.length);
        byte by2 = a.a.t.a(string);
        k.a(string, image, by2);
        k.a(string, by2, byArray2);
        System.out.println(">>>> OFFLINE IMGBYNAME: served " + string + " frames=" + by2 + " (" + byArray2.length + "b)");
        return true;
    }

    private static byte[] c(String string) {
        int n2;
        byte[] byArray;
        int n3;
        block7: {
            InputStream inputStream;
            block6: {
                inputStream = i_0.a("/img_by_name/x1/" + string + ".png");
                if (inputStream != null) break block6;
                return null;
            }
            try {
                n3 = inputStream.available();
                byArray = new byte[n3];
                n2 = 0;
                while (n2 < n3) {
                    int n4 = inputStream.read(byArray, n2, n3 - n2);
                    if (n4 < 0) break;
                    n2 += n4;
                }
                inputStream.close();
                if (n2 != 0) break block7;
                return null;
            }
            catch (Exception exception) {
                return null;
            }
        }
        if (n2 < n3) {
            byte[] byArray2 = new byte[n2];
            System.arraycopy(byArray, 0, byArray2, 0, n2);
            return byArray2;
        }
        return byArray;
    }

    private static byte a(String string) {
        int n2 = 0;
        while (n2 < t.length) {
            if (t[n2][0].equals(string)) {
                return Byte.parseByte(t[n2][1]);
            }
            ++n2;
        }
        return 0;
    }
}


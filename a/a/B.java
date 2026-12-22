/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a.a;

import a.bq_0;
import a.i_0;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import javax.microedition.lcdui.Image;
import patch.MobTailFix;

public final class B {
    private B() {
    }

    public static boolean a(int n2, bq_0 bq_02) {
        byte[] byArray;
        byte[] byArray2;
        block7: {
            byte by2;
            byte[] byArray3;
            String string;
            block6: {
                try {
                    string = "/x1/mob/" + n2;
                    byArray3 = B.a(i_0.a(String.valueOf(string) + "/data"));
                    if (byArray3 != null && byArray3.length != 0) break block6;
                    return false;
                }
                catch (Exception exception) {
                    System.out.println(">> OFFLINE: cannot load mob asset id=" + n2);
                    return false;
                }
            }
            byArray2 = B.a(i_0.a(String.valueOf(string) + "/meta"));
            byte by3 = by2 = byArray2 != null && byArray2.length > 0 ? byArray2[0] : (byte)0;
            if (by2 == 0) {
                bq_02.f(byArray3);
            } else {
                bq_02.a(byArray3, by2);
            }
            byArray = B.a(i_0.a(String.valueOf(string) + "/img.png"));
            if (byArray != null && byArray.length != 0) break block7;
            return false;
        }
        bq_02.bW = Image.createImage((byte[])byArray, (int)0, (int)byArray.length);
        bq_02.sg = byArray2 != null && byArray2.length > 1 ? byArray2[1] : 0;
        MobTailFix.load(n2, bq_02);
        return true;
    }

    private static byte[] a(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                int n2;
                byte[] byArray = new byte[1024];
                while ((n2 = inputStream.read(byArray)) > 0) {
                    byteArrayOutputStream.write(byArray, 0, n2);
                }
            }
            catch (Exception exception) {
                try {
                    inputStream.close();
                }
                catch (Exception exception2) {}
                return null;
            }
        }
        catch (Throwable throwable) {
            try {
                inputStream.close();
            }
            catch (Exception exception) {}
            throw throwable;
        }
        try {
            inputStream.close();
        }
        catch (Exception exception) {}
        return byteArrayOutputStream.toByteArray();
    }
}


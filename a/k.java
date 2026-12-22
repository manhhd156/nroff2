/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.O;
import a.aY;
import a.ai_0;
import a.aq;
import a.ar_0;
import a.q_0;
import a.x_0;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.Enumeration;
import javax.microedition.lcdui.Image;

public final class k {
    public static aq c = new aq("h ImgByName");

    public static void a(String string, Image image, byte by2) {
        c.put(string, new ar_0(image, by2));
    }

    public static ar_0 a(String string, aq aq2) {
        ar_0 ar_02 = (ar_0)aq2.get(string);
        if (ar_02 == null) {
            ar_02 = new ar_0();
            ar_0 ar_03 = k.a(string);
            if (ar_03 != null) {
                ar_02.bD = ar_03.bD;
                ar_02.aw = ar_03.aw;
            }
            aq2.put(string, ar_02);
        }
        ar_02.aB = ai_0.var_long_P / 1000L;
        if (ar_02.bD == null) {
            --ar_02.pg;
            if (ar_02.pg <= 0) {
                aY.a().s(string);
                ar_02.pg = 200;
            }
        }
        return ar_02;
    }

    private static ar_0 a(String string) {
        byte[] byArray = x_0.byte_arr_a(String.valueOf(q_0.fT) + "ImgByName_" + string);
        if (byArray == null) {
            return null;
        }
        try {
            ar_0 ar_02 = new ar_0();
            new ar_0().aw = byArray[0];
            ar_02.bD = Image.createImage((byte[])byArray, (int)1, (int)(byArray.length - 1));
            return ar_02;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static void a(String string, byte by2, byte[] byArray) {
        string = String.valueOf(q_0.fT) + "ImgByName_" + string;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(by2);
            int n2 = 0;
            while (n2 < byArray.length) {
                dataOutputStream.writeByte(byArray[n2]);
                ++n2;
            }
            x_0.a(string, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static void a(aq aq2, int n2) {
        O o = new O("checkDelHash");
        Enumeration enumeration = aq2.keys();
        while (enumeration.hasMoreElements()) {
            String string = (String)enumeration.nextElement();
            ar_0 ar_02 = (ar_0)aq2.get(string);
            if (ai_0.var_long_P / 1000L - ar_02.aB <= 600L) continue;
            o.b(string);
        }
        int n3 = 0;
        while (n3 < o.size()) {
            aq2.remove((String)o.elementAt(n3));
            ++n3;
        }
    }
}


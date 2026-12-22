/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.O;
import a.aY;
import a.u_0;
import a.x_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public final class ar {
    private byte ap;
    public String al;
    public static O ac = new O("");
    private static O ad = new O("");

    public ar(String string, byte by2) {
        this.al = string;
        this.ap = by2;
    }

    public static void db() {
        O o = new O("");
        byte[] byArray = x_0.byte_arr_a("ImageSource");
        if (byArray == null) {
            aY.a().b(o);
        } else {
            ad = new O("");
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
            DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
            try {
                int n2 = dataInputStream.readShort();
                String[] stringArray = new String[n2];
                byte[] byArray2 = new byte[n2];
                int n3 = 0;
                while (n3 < n2) {
                    stringArray[n3] = dataInputStream.readUTF();
                    byArray2[n3] = dataInputStream.readByte();
                    ad.b(new ar(stringArray[n3], byArray2[n3]));
                    ++n3;
                }
                dataInputStream.close();
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
            u_0.c("vS size= " + ac.size() + " vRMS size= " + ad.size());
            aY.a().b(o);
        }
    }

    public static void dc() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeShort(ac.size());
            int n2 = 0;
            while (n2 < ac.size()) {
                dataOutputStream.writeUTF(((ar)ar.ac.elementAt((int)n2)).al);
                dataOutputStream.writeByte(((ar)ar.ac.elementAt((int)n2)).ap);
                ++n2;
            }
            x_0.a("ImageSource", byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}


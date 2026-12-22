/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.a.R;
import a.q_0;
import java.io.DataInputStream;
import java.io.IOException;
import javax.microedition.lcdui.Image;

public final class aS {
    public static Image d(String string) {
        Image image = null;
        image = R.e(string);
        if (image != null) {
            return image;
        }
        string = "/x" + q_0.fT + string;
        try {
            DataInputStream dataInputStream = new DataInputStream("".getClass().getResourceAsStream(string));
            int n2 = dataInputStream.available();
            byte[] byArray = new byte[n2];
            dataInputStream.read(byArray, 0, n2);
            image = Image.createImage((byte[])byArray, (int)0, (int)n2);
        }
        catch (IOException iOException) {
        }
        catch (IllegalArgumentException illegalArgumentException) {
        }
        catch (NullPointerException nullPointerException) {}
        if (image == null) {
            try {
                image = Image.createImage((String)string);
            }
            catch (IOException iOException) {
                return null;
            }
        }
        return image;
    }
}


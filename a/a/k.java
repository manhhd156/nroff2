/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.i_0;
import a.x_0;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

public final class k {
    private static final String[] ax = new String[]{"part", "image", "skill", "dart", "effect", "arrow"};
    private static boolean gy;

    private k() {
    }

    public static void fz() {
        if (gy) {
            return;
        }
        gy = true;
        int n2 = 0;
        while (n2 < ax.length) {
            String string = ax[n2];
            try {
                byte[] byArray = k.b("/update_data/" + string);
                if (byArray == null || byArray.length < 2) {
                    System.out.println(">> OFFLINE: NR_" + string + " resource missing");
                } else {
                    x_0.a("NR_" + string, byArray);
                    System.out.println(">> OFFLINE: injected NR_" + string + " (" + byArray.length + " bytes)");
                }
            }
            catch (Exception exception) {
                System.out.println(">> OFFLINE: NR_" + string + " inject failed");
                exception.printStackTrace();
            }
            ++n2;
        }
    }

    private static byte[] b(String string) throws Exception {
        int n2;
        InputStream inputStream = i_0.a(string);
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] byArray = new byte[512];
        while ((n2 = inputStream.read(byArray)) != -1) {
            byteArrayOutputStream.write(byArray, 0, n2);
        }
        inputStream.close();
        return byteArrayOutputStream.toByteArray();
    }
}


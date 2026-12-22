/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.bq_0;
import a.g_0;
import a.i_0;
import java.io.DataInputStream;
import java.io.InputStream;

public final class MobTailFix {
    private MobTailFix() {
    }

    public static void load(int n2, bq_0 bq_02) {
        if (bq_02 != null && bq_02.sg == 2) {
            try {
                String string = "/x1/mob/" + n2 + "/tail";
                InputStream inputStream = i_0.a(string);
                if (inputStream != null) {
                    DataInputStream dataInputStream = new DataInputStream(inputStream);
                    if (dataInputStream.readUnsignedByte() != 2) {
                        dataInputStream.close();
                    } else {
                        int n3 = dataInputStream.readUnsignedByte();
                        if (n3 <= 0) {
                            dataInputStream.close();
                        } else if (n3 > 32) {
                            dataInputStream.close();
                        } else {
                            int[][] nArrayArray = new int[n3][];
                            int n4 = 0;
                            while (n4 < n3) {
                                int n5 = dataInputStream.readUnsignedByte();
                                nArrayArray[n4] = new int[n5];
                                int n6 = 0;
                                while (n6 < n5) {
                                    nArrayArray[n4][n6] = dataInputStream.readUnsignedByte();
                                    ++n6;
                                }
                                ++n4;
                            }
                            g_0.b.put(String.valueOf(n2), nArrayArray);
                            dataInputStream.close();
                        }
                    }
                }
            }
            catch (Exception exception) {}
        }
    }
}


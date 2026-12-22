/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.ba;
import a.i_0;
import java.io.DataInputStream;
import java.io.InputStream;

/*
 * Renamed from a.a.Y
 */
public final class y_0 {
    private static boolean gy;

    private y_0() {
    }

    public static void fI() throws Exception {
        if (gy && ba.b != null && ba.m != null) {
            return;
        }
        InputStream inputStream = i_0.a("/map/tile_set_info");
        if (inputStream == null) {
            throw new Exception("Missing resource /map/tile_set_info");
        }
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        try {
            int n2 = dataInputStream.readByte();
            if (n2 <= 0) {
                throw new Exception("Invalid tile set count: " + n2);
            }
            int[][][] nArrayArray = new int[n2][][];
            int[][] nArrayArray2 = new int[n2][];
            int n3 = 0;
            while (n3 < n2) {
                int n4 = dataInputStream.readByte();
                if (n4 < 0) {
                    throw new Exception("Invalid tile type count: " + n4);
                }
                nArrayArray2[n3] = new int[n4];
                nArrayArray[n3] = new int[n4][];
                int n5 = 0;
                while (n5 < n4) {
                    nArrayArray2[n3][n5] = dataInputStream.readInt();
                    int n6 = dataInputStream.readByte();
                    if (n6 < 0) {
                        throw new Exception("Invalid tile index count: " + n6);
                    }
                    nArrayArray[n3][n5] = new int[n6];
                    int n7 = 0;
                    while (n7 < n6) {
                        nArrayArray[n3][n5][n7] = dataInputStream.readByte();
                        ++n7;
                    }
                    ++n5;
                }
                ++n3;
            }
            ba.b = nArrayArray;
            ba.m = nArrayArray2;
            gy = true;
            System.out.println(">>>> OFFLINE: tile collision data loaded, sets=" + n2);
        }
        finally {
            dataInputStream.close();
        }
    }
}


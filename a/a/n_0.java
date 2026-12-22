/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.H;
import a.a.V;
import a.a.w_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import patch.SaveV6Extras;
import patch.ServerGameClock;
import patch.UpgradeStatMigration;

/*
 * Renamed from a.a.N
 */
public final class n_0 {
    private static final int zi = 20051;
    private static final int zj = 5;
    private static final int zk = 4;
    private static final int zl = 3;
    private static final int zm = 2;
    private static final int zn = 1;
    private static final int zo = 1831565813;
    private static final int zc = 60000;
    private static final int zp = 30000;
    private static final char[] a = "0123456789ABCDEF".toCharArray();

    private n_0() {
    }

    public static String e(H h) throws Exception {
        if (h == null) {
            throw new Exception("Ch\u01b0a c\u00f3 d\u1eef li\u1ec7u nh\u00e2n v\u1eadt");
        }
        V.K(h);
        byte[] byArray = n_0.a(h);
        if (byArray.length > 30000) {
            throw new Exception("Save qu\u00e1 l\u1edbn \u0111\u1ec3 t\u1ea1o m\u00e3");
        }
        int n2 = n_0.int_a(byArray, byArray.length);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(byArray.length + 4);
        byteArrayOutputStream.write(byArray);
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeInt(n2);
        dataOutputStream.flush();
        byte[] byArray2 = byteArrayOutputStream.toByteArray();
        int n3 = (int)ServerGameClock.nowMillis() ^ n2 ^ byArray.length * 73244475;
        if (n3 == 0) {
            n3 = 324508639;
        }
        n_0.void_a(byArray2, n3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(byArray2.length + 7);
        DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream2);
        dataOutputStream2.writeShort(20051);
        dataOutputStream2.writeByte(6);
        dataOutputStream2.writeInt(n3);
        dataOutputStream2.write(byArray2);
        dataOutputStream2.flush();
        return n_0.a(byteArrayOutputStream2.toByteArray());
    }

    public static H a(String string) throws Exception {
        SaveV6Extras.clearPending();
        String string2 = n_0.java_lang_String_d(string);
        if (string2.length() < 24) {
            throw new Exception("M\u00e3 save qu\u00e1 ng\u1eafn");
        }
        if (string2.length() > 60000) {
            throw new Exception("M\u00e3 save qu\u00e1 d\u00e0i");
        }
        byte[] byArray = n_0.byte_arr_d(string2);
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
        if (dataInputStream.readUnsignedShort() != 20051) {
            throw new Exception("Kh\u00f4ng \u0111\u00fang m\u00e3 save NRO Offline");
        }
        int n2 = dataInputStream.readUnsignedByte();
        if (n2 != 6 && n2 != 5 && n2 != 4 && n2 != 3 && n2 != 2 && n2 != 1) {
            throw new Exception("Phi\u00ean b\u1ea3n m\u00e3 save ch\u01b0a \u0111\u01b0\u1ee3c h\u1ed7 tr\u1ee3");
        }
        int n3 = dataInputStream.readInt();
        byte[] byArray2 = new byte[byArray.length - 7];
        dataInputStream.readFully(byArray2);
        n_0.void_a(byArray2, n3);
        if (byArray2.length < 5) {
            throw new Exception("M\u00e3 save thi\u1ebfu d\u1eef li\u1ec7u");
        }
        int n4 = byArray2.length - 4;
        int n5 = n_0.b(byArray2, n4);
        if (n5 != n_0.int_a(byArray2, n4)) {
            throw new Exception("M\u00e3 save \u0111\u00e3 b\u1ecb s\u1eeda ho\u1eb7c nh\u1eadp thi\u1ebfu");
        }
        if (n4 > 30000) {
            throw new Exception("D\u1eef li\u1ec7u save v\u01b0\u1ee3t gi\u1edbi h\u1ea1n");
        }
        byte[] byArray3 = new byte[n4];
        System.arraycopy(byArray2, 0, byArray3, 0, n4);
        H h = n_0.a_a_H_a(byArray3, n2);
        UpgradeStatMigration.migrate(h);
        return h;
    }

    private static byte[] a(H h) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeUTF(h.r == null ? "" : h.r);
        n_0.a(dataOutputStream, (long)h.aX);
        n_0.a(dataOutputStream, (long)h.xu);
        n_0.a(dataOutputStream, (long)h.vP);
        n_0.b(dataOutputStream, (long)h.cp);
        n_0.b(dataOutputStream, (long)h.cq);
        n_0.a(dataOutputStream, h.bS);
        n_0.a(dataOutputStream, (long)h.xv);
        n_0.a(dataOutputStream, (long)h.xw);
        n_0.a(dataOutputStream, h.bT);
        n_0.a(dataOutputStream, h.bU);
        n_0.a(dataOutputStream, (long)h.xx);
        n_0.a(dataOutputStream, (long)h.xy);
        n_0.a(dataOutputStream, (long)h.xz);
        n_0.a(dataOutputStream, (long)h.xA);
        n_0.a(dataOutputStream, (long)h.xB);
        n_0.a(dataOutputStream, (long)h.xC);
        n_0.b(dataOutputStream, (long)h.xF);
        n_0.b(dataOutputStream, (long)h.xG);
        n_0.a(dataOutputStream, (long)h.vO);
        n_0.a(dataOutputStream, (long)h.yf);
        n_0.a(dataOutputStream, (long)h.yg);
        n_0.a(dataOutputStream, (long)h.yh);
        n_0.b(dataOutputStream, (long)h.yi);
        n_0.a(dataOutputStream, h);
        n_0.a(dataOutputStream, (long)h.yk);
        n_0.b(dataOutputStream, (long)h.an);
        n_0.b(dataOutputStream, (long)h.ao);
        n_0.a(dataOutputStream, h.d);
        n_0.a(dataOutputStream, h.e);
        n_0.a(dataOutputStream, h.f);
        n_0.a(dataOutputStream, h.g);
        n_0.a(dataOutputStream, (long)h.aY);
        n_0.a(dataOutputStream, (long)h.yp);
        dataOutputStream.writeBoolean(h.gM);
        n_0.a(dataOutputStream, h.ch);
        n_0.a(dataOutputStream, h.ci);
        n_0.b(dataOutputStream, h);
        n_0.b(dataOutputStream, (long)h.yl);
        n_0.b(dataOutputStream, (long)h.ym);
        n_0.b(dataOutputStream, (long)h.yn);
        n_0.a(dataOutputStream, (long)h.yo);
        n_0.c(dataOutputStream, h);
        int n2 = (h.gK ? 1 : 0) | (h.gL ? 2 : 0) | (h.gN ? 4 : 0);
        n_0.a(dataOutputStream, (long)n2);
        int n3 = 0;
        while (n3 < h.y.length) {
            n_0.b(dataOutputStream, (long)h.y[n3]);
            ++n3;
        }
        n_0.d(dataOutputStream, h);
        n_0.b(dataOutputStream, (long)h.yj);
        n_0.a(dataOutputStream, h.bV);
        n_0.b(dataOutputStream, h.bW);
        if (h.gN) {
            n_0.f(dataOutputStream, h);
        }
        n_0.a(dataOutputStream, h.cl);
        n_0.a(dataOutputStream, (long)h.bc);
        n_0.a(dataOutputStream, h.cm);
        n_0.e(dataOutputStream, h);
        n_0.a(dataOutputStream, h.c);
        SaveV6Extras.write(h, dataOutputStream);
        dataOutputStream.flush();
        return byteArrayOutputStream.toByteArray();
    }

    private static H a_a_H_a(byte[] byArray, int n2) throws Exception {
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
        H h = new H();
        h.r = dataInputStream.readUTF();
        if (h.r.length() == 0 || h.r.length() > 40) {
            throw new Exception("T\u00ean nh\u00e2n v\u1eadt trong m\u00e3 kh\u00f4ng h\u1ee3p l\u1ec7");
        }
        h.aX = (byte)n_0.a(dataInputStream, 0L, 2L, "h\u00e0nh tinh");
        h.xu = n_0.int_a(dataInputStream, "t\u00f3c");
        h.vP = n_0.int_a(dataInputStream, "map");
        h.cp = n_0.b(dataInputStream, "t\u1ecda \u0111\u1ed9 X");
        h.cq = n_0.b(dataInputStream, "t\u1ecda \u0111\u1ed9 Y");
        h.bS = n_0.long_a(dataInputStream, "v\u00e0ng");
        h.xv = n_0.int_a(dataInputStream, "ng\u1ecdc");
        h.xw = n_0.int_a(dataInputStream, "h\u1ed3ng ng\u1ecdc");
        h.bT = n_0.long_a(dataInputStream, "s\u1ee9c m\u1ea1nh");
        h.bU = n_0.long_a(dataInputStream, "ti\u1ec1m n\u0103ng");
        h.xx = n_0.int_a(dataInputStream, "HP g\u1ed1c");
        h.xy = n_0.int_a(dataInputStream, "KI g\u1ed1c");
        h.xz = n_0.int_a(dataInputStream, "s\u1ee9c \u0111\u00e1nh g\u1ed1c");
        h.xA = n_0.int_a(dataInputStream, "gi\u00e1p g\u1ed1c");
        h.xB = n_0.int_a(dataInputStream, "ch\u00ed m\u1ea1ng g\u1ed1c");
        h.xC = n_0.int_a(dataInputStream, "t\u1ed1c \u0111\u1ed9");
        h.xF = n_0.b(dataInputStream, "HP");
        h.xG = n_0.b(dataInputStream, "KI");
        h.vO = n_0.int_a(dataInputStream, "c\u1ea5p");
        h.yf = n_0.int_a(dataInputStream, "\u0111i\u1ec3m k\u1ef9 n\u0103ng");
        h.yg = n_0.int_a(dataInputStream, "th\u1ec3 l\u1ef1c");
        h.yh = n_0.int_a(dataInputStream, "th\u1ec3 l\u1ef1c t\u1ed1i \u0111a");
        h.yi = n_0.b(dataInputStream, "k\u1ef9 n\u0103ng ch\u1ecdn");
        n_0.a(dataInputStream, h);
        h.yk = n_0.int_a(dataInputStream, "nhi\u1ec7m v\u1ee5");
        h.an = (short)n_0.b(dataInputStream, -32768L, 32767L, "b\u01b0\u1edbc nhi\u1ec7m v\u1ee5");
        h.ao = (short)n_0.b(dataInputStream, -32768L, 32767L, "ti\u1ebfn \u0111\u1ed9 nhi\u1ec7m v\u1ee5");
        w_0[] w_0Array = n_0.a(dataInputStream, 11, 11, "trang b\u1ecb");
        n_0.a(w_0Array, h.d);
        h.e = n_0.a(dataInputStream, 30, 80, "h\u00e0nh trang");
        h.f = n_0.a(dataInputStream, 30, 100, "r\u01b0\u01a1ng \u0111\u1ed3");
        w_0[] w_0Array2 = n_0.a(dataInputStream, 10, 10, "\u0111\u1ed3 \u0111\u00e3 b\u00e1n");
        n_0.a(w_0Array2, h.g);
        h.aY = (byte)n_0.a(dataInputStream, 1L, 10L, "c\u1ea5p c\u00e2y \u0111\u1eadu");
        h.yp = n_0.int_a(dataInputStream, "\u0111\u1eadu th\u1ea7n");
        h.gM = dataInputStream.readBoolean();
        h.ch = n_0.long_a(dataInputStream, "th\u1eddi gian c\u00e2y \u0111\u1eadu");
        h.ci = n_0.long_a(dataInputStream, "th\u1eddi gian n\u00e2ng c\u00e2y");
        n_0.b(dataInputStream, h);
        h.yl = n_0.b(dataInputStream, "n\u1ed9i t\u1ea1i");
        h.ym = n_0.b(dataInputStream, "n\u1ed9i t\u1ea1i 1");
        h.yn = n_0.b(dataInputStream, "n\u1ed9i t\u1ea1i 2");
        h.yo = n_0.int_a(dataInputStream, "s\u1ed1 l\u1ea7n m\u1edf n\u1ed9i t\u1ea1i");
        n_0.c(dataInputStream, h);
        int n3 = (int)n_0.a(dataInputStream, 0L, 7L, "c\u1edd tr\u1ea1ng th\u00e1i");
        h.gK = (n3 & 1) != 0;
        h.gL = (n3 & 2) != 0;
        h.gN = (n3 & 4) != 0;
        int n4 = 0;
        while (n4 < h.y.length) {
            h.y[n4] = (byte)n_0.b(dataInputStream, -1L, 127L, "ph\u00edm k\u1ef9 n\u0103ng");
            ++n4;
        }
        n_0.d(dataInputStream, h);
        h.yj = n_0.b(dataInputStream, "s\u00e1ch \u0111ang h\u1ecdc");
        h.bV = n_0.long_a(dataInputStream, "ti\u1ec1m n\u0103ng h\u1ecdc");
        h.bW = n_0.b(dataInputStream);
        if (h.gN) {
            n_0.f(dataInputStream, h);
        } else {
            h.gf();
        }
        h.cl = n_0.long_a(dataInputStream, "tr\u1ee9ng Mab\u01b0");
        h.bc = (byte)n_0.a(dataInputStream, 0L, 9L, "h\u1ee3p th\u1ec3");
        h.cm = n_0.long_a(dataInputStream, "th\u1eddi gian h\u1ee3p th\u1ec3");
        if (n2 >= 4) {
            n_0.e(dataInputStream, h);
        }
        if (n2 >= 5) {
            w_0[] w_0Array3 = n_0.a(dataInputStream, 30, 30, "h\u00e0nh trang \u0111\u1ec7 t\u1eed");
            n_0.a(w_0Array3, h.c);
        }
        if (n2 >= 6) {
            SaveV6Extras.read(h, dataInputStream);
        }
        if (dataInputStream.available() != 0) {
            throw new Exception("M\u00e3 save c\u00f3 d\u1eef li\u1ec7u th\u1eeba");
        }
        h.xH = h.xx;
        h.xI = h.xy;
        h.vR = h.xz;
        h.xD = h.xA;
        h.xE = h.xB;
        V.L(h);
        return h;
    }

    private static void a(DataOutputStream dataOutputStream, H h) throws Exception {
        int n2 = 0;
        int n3 = 0;
        while (n3 < h.cP.length) {
            if (h.cP[n3] >= 0 || h.cQ[n3] > 0 || h.cR[n3] > 0 || h.m[n3] > 0L) {
                ++n2;
            }
            ++n3;
        }
        n_0.a(dataOutputStream, (long)n2);
        n3 = 0;
        while (n3 < h.cP.length) {
            if (h.cP[n3] >= 0 || h.cQ[n3] > 0 || h.cR[n3] > 0 || h.m[n3] > 0L) {
                n_0.a(dataOutputStream, (long)n3);
                n_0.b(dataOutputStream, (long)h.cP[n3]);
                n_0.a(dataOutputStream, (long)h.cQ[n3]);
                n_0.a(dataOutputStream, (long)h.cR[n3]);
                n_0.a(dataOutputStream, h.m[n3]);
            }
            ++n3;
        }
    }

    private static void a(DataInputStream dataInputStream, H h) throws Exception {
        int n2 = (int)n_0.a(dataInputStream, 0L, (long)h.cP.length, "k\u1ef9 n\u0103ng");
        boolean[] blArray = new boolean[h.cP.length];
        int n3 = 0;
        while (n3 < n2) {
            int n4 = (int)n_0.a(dataInputStream, 0L, (long)(h.cP.length - 1), "\u00f4 k\u1ef9 n\u0103ng");
            if (blArray[n4]) {
                throw new Exception("K\u1ef9 n\u0103ng b\u1ecb tr\u00f9ng \u00f4");
            }
            blArray[n4] = true;
            h.cP[n4] = n_0.b(dataInputStream, "ID k\u1ef9 n\u0103ng");
            h.cQ[n4] = n_0.int_a(dataInputStream, "c\u1ea5p k\u1ef9 n\u0103ng");
            h.cR[n4] = n_0.int_a(dataInputStream, "\u0111\u1ed9 th\u00e0nh th\u1ea1o");
            h.m[n4] = n_0.long_a(dataInputStream, "h\u1ed3i chi\u00eau");
            ++n3;
        }
    }

    private static void b(DataOutputStream dataOutputStream, H h) throws Exception {
        int n2 = 0;
        int n3 = 0;
        while (n3 < h.n.length) {
            if (h.n[n3] != 0L || h.k[n3]) {
                ++n2;
            }
            ++n3;
        }
        n_0.a(dataOutputStream, (long)n2);
        n3 = 0;
        while (n3 < h.n.length) {
            if (h.n[n3] != 0L || h.k[n3]) {
                n_0.a(dataOutputStream, (long)n3);
                n_0.a(dataOutputStream, h.n[n3]);
                dataOutputStream.writeBoolean(h.k[n3]);
            }
            ++n3;
        }
    }

    private static void b(DataInputStream dataInputStream, H h) throws Exception {
        int n2 = (int)n_0.a(dataInputStream, 0L, (long)h.n.length, "th\u00e0nh t\u1ef1u");
        boolean[] blArray = new boolean[h.n.length];
        int n3 = 0;
        while (n3 < n2) {
            int n4 = (int)n_0.a(dataInputStream, 0L, (long)(h.n.length - 1), "\u00f4 th\u00e0nh t\u1ef1u");
            if (blArray[n4]) {
                throw new Exception("Th\u00e0nh t\u1ef1u b\u1ecb tr\u00f9ng \u00f4");
            }
            blArray[n4] = true;
            h.n[n4] = n_0.long_a(dataInputStream, "ti\u1ebfn \u0111\u1ed9 th\u00e0nh t\u1ef1u");
            h.k[n4] = dataInputStream.readBoolean();
            ++n3;
        }
    }

    private static void c(DataOutputStream dataOutputStream, H h) throws Exception {
        int n2 = 0;
        int n3 = 0;
        while (n3 < h.cS.length) {
            if (h.cS[n3] >= 0) {
                ++n2;
            }
            ++n3;
        }
        n_0.a(dataOutputStream, (long)n2);
        n3 = 0;
        while (n3 < h.cS.length) {
            if (h.cS[n3] >= 0) {
                n_0.a(dataOutputStream, (long)n3);
                n_0.a(dataOutputStream, (long)h.cS[n3]);
                n_0.b(dataOutputStream, (long)h.cT[n3]);
                n_0.a(dataOutputStream, h.p[n3]);
                n_0.a(dataOutputStream, (long)h.cU[n3]);
            }
            ++n3;
        }
    }

    private static void c(DataInputStream dataInputStream, H h) throws Exception {
        int n2 = (int)n_0.a(dataInputStream, 0L, (long)h.cS.length, "hi\u1ec7u \u1ee9ng");
        boolean[] blArray = new boolean[h.cS.length];
        int n3 = 0;
        while (n3 < n2) {
            int n4 = (int)n_0.a(dataInputStream, 0L, (long)(h.cS.length - 1), "\u00f4 hi\u1ec7u \u1ee9ng");
            if (blArray[n4]) {
                throw new Exception("Hi\u1ec7u \u1ee9ng b\u1ecb tr\u00f9ng \u00f4");
            }
            blArray[n4] = true;
            h.cS[n4] = n_0.int_a(dataInputStream, "ID hi\u1ec7u \u1ee9ng");
            h.cT[n4] = n_0.b(dataInputStream, "tham s\u1ed1 hi\u1ec7u \u1ee9ng");
            h.p[n4] = n_0.long_a(dataInputStream, "b\u1eaft \u0111\u1ea7u hi\u1ec7u \u1ee9ng");
            h.cU[n4] = n_0.int_a(dataInputStream, "th\u1eddi l\u01b0\u1ee3ng hi\u1ec7u \u1ee9ng");
            ++n3;
        }
    }

    private static void d(DataOutputStream dataOutputStream, H h) throws Exception {
        long[] lArray = new long[]{h.bX, h.bY, h.bZ, h.ca, h.cb, h.cc, h.cd, h.ce, h.cf, h.cg};
        int n2 = 0;
        int n3 = 0;
        while (n3 < lArray.length) {
            if (lArray[n3] > 0L) {
                ++n2;
            }
            ++n3;
        }
        n_0.a(dataOutputStream, (long)n2);
        n3 = 0;
        while (n3 < lArray.length) {
            if (lArray[n3] > 0L) {
                n_0.a(dataOutputStream, (long)n3);
                n_0.a(dataOutputStream, lArray[n3]);
            }
            ++n3;
        }
    }

    private static void d(DataInputStream dataInputStream, H h) throws Exception {
        long[] lArray = new long[10];
        int n2 = (int)n_0.a(dataInputStream, 0L, (long)lArray.length, "b\u00f9a");
        boolean[] blArray = new boolean[lArray.length];
        int n3 = 0;
        while (n3 < n2) {
            int n4 = (int)n_0.a(dataInputStream, 0L, (long)(lArray.length - 1), "\u00f4 b\u00f9a");
            if (blArray[n4]) {
                throw new Exception("B\u00f9a b\u1ecb tr\u00f9ng \u00f4");
            }
            blArray[n4] = true;
            lArray[n4] = n_0.long_a(dataInputStream, "th\u1eddi gian b\u00f9a");
            ++n3;
        }
        h.bX = lArray[0];
        h.bY = lArray[1];
        h.bZ = lArray[2];
        h.ca = lArray[3];
        h.cb = lArray[4];
        h.cc = lArray[5];
        h.cd = lArray[6];
        h.ce = lArray[7];
        h.cf = lArray[8];
        h.cg = lArray[9];
    }

    private static void e(DataOutputStream dataOutputStream, H h) throws Exception {
        int n2 = 0;
        int n3 = 0;
        while (n3 < h.o.length) {
            if (h.o[n3] > 0L) {
                ++n2;
            }
            ++n3;
        }
        n_0.a(dataOutputStream, (long)n2);
        n3 = 0;
        while (n3 < h.o.length) {
            if (h.o[n3] > 0L) {
                n_0.a(dataOutputStream, (long)n3);
                n_0.a(dataOutputStream, h.o[n3]);
            }
            ++n3;
        }
    }

    private static void e(DataInputStream dataInputStream, H h) throws Exception {
        int n2 = (int)n_0.a(dataInputStream, 0L, (long)h.o.length, "HUD b\u00f9a");
        boolean[] blArray = new boolean[h.o.length];
        int n3 = 0;
        while (n3 < n2) {
            int n4 = (int)n_0.a(dataInputStream, 0L, (long)(h.o.length - 1), "\u00f4 HUD b\u00f9a");
            if (blArray[n4]) {
                throw new Exception("HUD b\u00f9a b\u1ecb tr\u00f9ng \u00f4");
            }
            blArray[n4] = true;
            h.o[n4] = n_0.long_a(dataInputStream, "th\u1eddi gian \u1ea9n HUD b\u00f9a");
            ++n3;
        }
    }

    private static void f(DataOutputStream dataOutputStream, H h) throws Exception {
        dataOutputStream.writeUTF(h.hQ == null ? "\u0110\u1ec7 t\u1eed" : h.hQ);
        n_0.a(dataOutputStream, (long)h.aZ);
        n_0.a(dataOutputStream, (long)h.ba);
        n_0.a(dataOutputStream, (long)h.bb);
        n_0.a(dataOutputStream, h.cj);
        n_0.a(dataOutputStream, h.ck);
        n_0.a(dataOutputStream, (long)h.yq);
        n_0.a(dataOutputStream, (long)h.yr);
        n_0.a(dataOutputStream, (long)h.ys);
        n_0.a(dataOutputStream, (long)h.yt);
        n_0.a(dataOutputStream, (long)h.yu);
        n_0.b(dataOutputStream, (long)h.yv);
        n_0.b(dataOutputStream, (long)h.yw);
        n_0.a(dataOutputStream, (long)h.yx);
        n_0.a(dataOutputStream, (long)h.yy);
        int n2 = 0;
        int n3 = 0;
        while (n3 < h.cV.length) {
            if (h.cV[n3] >= 0 || h.cW[n3] > 0) {
                ++n2;
            }
            ++n3;
        }
        n_0.a(dataOutputStream, (long)n2);
        n3 = 0;
        while (n3 < h.cV.length) {
            if (h.cV[n3] >= 0 || h.cW[n3] > 0) {
                n_0.a(dataOutputStream, (long)n3);
                n_0.b(dataOutputStream, (long)h.cV[n3]);
                n_0.a(dataOutputStream, (long)h.cW[n3]);
            }
            ++n3;
        }
        n_0.a(dataOutputStream, h.b);
    }

    private static void f(DataInputStream dataInputStream, H h) throws Exception {
        h.hQ = dataInputStream.readUTF();
        if (h.hQ.length() == 0 || h.hQ.length() > 40) {
            throw new Exception("T\u00ean \u0111\u1ec7 t\u1eed kh\u00f4ng h\u1ee3p l\u1ec7");
        }
        h.aZ = (byte)n_0.a(dataInputStream, 0L, 4L, "lo\u1ea1i \u0111\u1ec7 t\u1eed");
        h.ba = (byte)n_0.a(dataInputStream, 0L, 2L, "h\u00e0nh tinh \u0111\u1ec7 t\u1eed");
        h.bb = (byte)n_0.a(dataInputStream, 0L, 4L, "tr\u1ea1ng th\u00e1i \u0111\u1ec7 t\u1eed");
        h.cj = n_0.long_a(dataInputStream, "s\u1ee9c m\u1ea1nh \u0111\u1ec7 t\u1eed");
        h.ck = n_0.long_a(dataInputStream, "ti\u1ec1m n\u0103ng \u0111\u1ec7 t\u1eed");
        h.yq = n_0.int_a(dataInputStream, "HP g\u1ed1c \u0111\u1ec7 t\u1eed");
        h.yr = n_0.int_a(dataInputStream, "KI g\u1ed1c \u0111\u1ec7 t\u1eed");
        h.ys = n_0.int_a(dataInputStream, "s\u1ee9c \u0111\u00e1nh \u0111\u1ec7 t\u1eed");
        h.yt = n_0.int_a(dataInputStream, "gi\u00e1p \u0111\u1ec7 t\u1eed");
        h.yu = n_0.int_a(dataInputStream, "ch\u00ed m\u1ea1ng \u0111\u1ec7 t\u1eed");
        h.yv = n_0.b(dataInputStream, "HP \u0111\u1ec7 t\u1eed");
        h.yw = n_0.b(dataInputStream, "KI \u0111\u1ec7 t\u1eed");
        h.yx = n_0.int_a(dataInputStream, "th\u1ec3 l\u1ef1c \u0111\u1ec7 t\u1eed");
        h.yy = n_0.int_a(dataInputStream, "th\u1ec3 l\u1ef1c t\u1ed1i \u0111a \u0111\u1ec7 t\u1eed");
        int n2 = (int)n_0.a(dataInputStream, 0L, (long)h.cV.length, "k\u1ef9 n\u0103ng \u0111\u1ec7 t\u1eed");
        boolean[] blArray = new boolean[h.cV.length];
        int n3 = 0;
        while (n3 < n2) {
            int n4 = (int)n_0.a(dataInputStream, 0L, (long)(h.cV.length - 1), "\u00f4 k\u1ef9 n\u0103ng \u0111\u1ec7 t\u1eed");
            if (blArray[n4]) {
                throw new Exception("K\u1ef9 n\u0103ng \u0111\u1ec7 t\u1eed b\u1ecb tr\u00f9ng \u00f4");
            }
            blArray[n4] = true;
            h.cV[n4] = n_0.b(dataInputStream, "ID k\u1ef9 n\u0103ng \u0111\u1ec7 t\u1eed");
            h.cW[n4] = n_0.int_a(dataInputStream, "c\u1ea5p k\u1ef9 n\u0103ng \u0111\u1ec7 t\u1eed");
            ++n3;
        }
        w_0[] w_0Array = n_0.a(dataInputStream, 7, 10, "trang b\u1ecb \u0111\u1ec7 t\u1eed");
        n_0.a(w_0Array, h.b);
    }

    private static void a(DataOutputStream dataOutputStream, w_0[] w_0Array) throws Exception {
        n_0.a(dataOutputStream, (long)w_0Array.length);
        int n2 = 0;
        int n3 = 0;
        while (n3 < w_0Array.length) {
            if (w_0Array[n3] != null && !w_0Array[n3].av()) {
                ++n2;
            }
            ++n3;
        }
        n_0.a(dataOutputStream, (long)n2);
        n3 = 0;
        while (n3 < w_0Array.length) {
            w_0 w_02 = w_0Array[n3];
            if (w_02 != null && !w_02.av()) {
                w_02.fU();
                n_0.a(dataOutputStream, (long)n3);
                n_0.a(dataOutputStream, (long)w_02.cG);
                n_0.a(dataOutputStream, (long)w_02.xh);
                n_0.a(dataOutputStream, (long)w_02.xk);
                int n4 = 0;
                while (n4 < w_02.xk) {
                    n_0.a(dataOutputStream, (long)w_02.cE[n4]);
                    n_0.b(dataOutputStream, (long)w_02.cF[n4]);
                    ++n4;
                }
            }
            ++n3;
        }
    }

    private static w_0[] a(DataInputStream dataInputStream, int n2, int n3, String string) throws Exception {
        int n4 = (int)n_0.a(dataInputStream, (long)n2, (long)n3, String.valueOf(string) + " dung l\u01b0\u1ee3ng");
        w_0[] w_0Array = new w_0[n4];
        int n5 = 0;
        while (n5 < n4) {
            w_0Array[n5] = w_0.a();
            ++n5;
        }
        n5 = (int)n_0.a(dataInputStream, 0L, (long)n4, String.valueOf(string) + " s\u1ed1 l\u01b0\u1ee3ng");
        boolean[] blArray = new boolean[n4];
        int n6 = 0;
        while (n6 < n5) {
            int n7 = (int)n_0.a(dataInputStream, 0L, (long)(n4 - 1), String.valueOf(string) + " \u00f4");
            if (blArray[n7]) {
                throw new Exception(String.valueOf(string) + " b\u1ecb tr\u00f9ng \u00f4");
            }
            blArray[n7] = true;
            int n8 = n_0.int_a(dataInputStream, String.valueOf(string) + " ID");
            int n9 = n_0.int_a(dataInputStream, String.valueOf(string) + " s\u1ed1 l\u01b0\u1ee3ng");
            if (n9 <= 0) {
                throw new Exception(String.valueOf(string) + " c\u00f3 s\u1ed1 l\u01b0\u1ee3ng kh\u00f4ng h\u1ee3p l\u1ec7");
            }
            int n10 = (int)n_0.a(dataInputStream, 0L, 32L, String.valueOf(string) + " option");
            w_0 w_02 = new w_0();
            w_02.cG = n8;
            w_02.xh = n9;
            int n11 = 0;
            while (n11 < n10) {
                w_02.v(n_0.int_a(dataInputStream, String.valueOf(string) + " option ID"), n_0.b(dataInputStream, String.valueOf(string) + " option value"));
                ++n11;
            }
            w_0Array[n7] = w_02;
            ++n6;
        }
        return w_0Array;
    }

    private static void a(w_0[] w_0Array, w_0[] w_0Array2) {
        int n2 = 0;
        while (n2 < w_0Array2.length) {
            w_0Array2[n2] = n2 < w_0Array.length ? w_0Array[n2] : w_0.a();
            ++n2;
        }
    }

    private static void a(DataOutputStream dataOutputStream, long l2) throws Exception {
        if (l2 < 0L) {
            l2 = 0L;
        }
        do {
            int n2 = (int)(l2 & 0x7FL);
            if ((l2 >>>= 7) != 0L) {
                n2 |= 0x80;
            }
            dataOutputStream.writeByte(n2);
        } while (l2 != 0L);
    }

    private static void b(DataOutputStream dataOutputStream, long l2) throws Exception {
        n_0.a(dataOutputStream, l2 << 1 ^ l2 >> 63);
    }

    private static long a(DataInputStream dataInputStream) throws Exception {
        long l2 = 0L;
        int n2 = 0;
        while (n2 < 63) {
            int n3 = dataInputStream.readUnsignedByte();
            l2 |= (long)(n3 & 0x7F) << n2;
            if ((n3 & 0x80) == 0) {
                return l2;
            }
            n2 += 7;
        }
        throw new Exception("S\u1ed1 trong m\u00e3 save v\u01b0\u1ee3t gi\u1edbi h\u1ea1n");
    }

    private static long b(DataInputStream dataInputStream) throws Exception {
        long l2 = n_0.a(dataInputStream);
        return l2 >>> 1 ^ -(l2 & 1L);
    }

    private static long long_a(DataInputStream dataInputStream, String string) throws Exception {
        long l2 = n_0.a(dataInputStream);
        if (l2 < 0L) {
            throw new Exception(String.valueOf(string) + " v\u01b0\u1ee3t gi\u1edbi h\u1ea1n");
        }
        return l2;
    }

    private static int int_a(DataInputStream dataInputStream, String string) throws Exception {
        long l2 = n_0.long_a(dataInputStream, string);
        if (l2 > Integer.MAX_VALUE) {
            throw new Exception(String.valueOf(string) + " v\u01b0\u1ee3t gi\u1edbi h\u1ea1n");
        }
        return (int)l2;
    }

    private static int b(DataInputStream dataInputStream, String string) throws Exception {
        long l2 = n_0.b(dataInputStream);
        if (l2 < Integer.MIN_VALUE || l2 > Integer.MAX_VALUE) {
            throw new Exception(String.valueOf(string) + " v\u01b0\u1ee3t gi\u1edbi h\u1ea1n");
        }
        return (int)l2;
    }

    private static long a(DataInputStream dataInputStream, long l2, long l3, String string) throws Exception {
        long l4 = n_0.a(dataInputStream);
        if (l4 < l2 || l4 > l3) {
            throw new Exception(String.valueOf(string) + " kh\u00f4ng h\u1ee3p l\u1ec7");
        }
        return l4;
    }

    private static long b(DataInputStream dataInputStream, long l2, long l3, String string) throws Exception {
        long l4 = n_0.b(dataInputStream);
        if (l4 < l2 || l4 > l3) {
            throw new Exception(String.valueOf(string) + " kh\u00f4ng h\u1ee3p l\u1ec7");
        }
        return l4;
    }

    private static void void_a(byte[] byArray, int n2) {
        int n3 = n2 ^ 0x6D2B79F5;
        int n4 = 0;
        int n5 = 0;
        while (n5 < byArray.length) {
            if ((n5 & 3) == 0) {
                n3 ^= n3 << 13;
                n3 ^= n3 >>> 17;
                n3 ^= n3 << 5;
                n4 = n3;
            }
            byArray[n5] = (byte)(byArray[n5] ^ n4 >>> (n5 & 3) * 8 & 0xFF);
            ++n5;
        }
    }

    private static String a(byte[] byArray) {
        StringBuffer stringBuffer = new StringBuffer(byArray.length * 2);
        int n2 = 0;
        while (n2 < byArray.length) {
            int n3 = byArray[n2] & 0xFF;
            stringBuffer.append(a[n3 >>> 4]);
            stringBuffer.append(a[n3 & 0xF]);
            ++n2;
        }
        return stringBuffer.toString();
    }

    private static String java_lang_String_d(String string) throws Exception {
        if (string == null) {
            throw new Exception("Ch\u01b0a nh\u1eadp m\u00e3 save");
        }
        StringBuffer stringBuffer = new StringBuffer(string.length());
        int n2 = 0;
        while (n2 < string.length()) {
            char c2 = string.charAt(n2);
            if (c2 != ' ' && c2 != '\n' && c2 != '\r' && c2 != '\t' && c2 != '-') {
                if (c2 >= 'a' && c2 <= 'f') {
                    c2 = (char)(c2 - 97 + 65);
                }
                if (!(c2 >= '0' && c2 <= '9' || c2 >= 'A' && c2 <= 'F')) {
                    throw new Exception("M\u00e3 save ch\u1ee9a k\u00fd t\u1ef1 kh\u00f4ng h\u1ee3p l\u1ec7");
                }
                stringBuffer.append(c2);
            }
            ++n2;
        }
        if ((stringBuffer.length() & 1) != 0) {
            throw new Exception("M\u00e3 save b\u1ecb thi\u1ebfu m\u1ed9t k\u00fd t\u1ef1");
        }
        return stringBuffer.toString();
    }

    private static byte[] byte_arr_d(String string) throws Exception {
        byte[] byArray = new byte[string.length() / 2];
        int n2 = 0;
        while (n2 < byArray.length) {
            byArray[n2] = (byte)(n_0.a(string.charAt(n2 * 2)) << 4 | n_0.a(string.charAt(n2 * 2 + 1)));
            ++n2;
        }
        return byArray;
    }

    private static int a(char c2) throws Exception {
        if (c2 >= '0' && c2 <= '9') {
            return c2 - 48;
        }
        if (c2 >= 'A' && c2 <= 'F') {
            return c2 - 65 + 10;
        }
        throw new Exception("K\u00fd t\u1ef1 hex kh\u00f4ng h\u1ee3p l\u1ec7");
    }

    private static int int_a(byte[] byArray, int n2) {
        int n3 = -1;
        int n4 = 0;
        while (n4 < n2) {
            n3 ^= byArray[n4] & 0xFF;
            int n5 = 0;
            while (n5 < 8) {
                n3 = n3 >>> 1 ^ ((n3 & 1) != 0 ? -306674912 : 0);
                ++n5;
            }
            ++n4;
        }
        return ~n3;
    }

    private static int b(byte[] byArray, int n2) {
        return (byArray[n2] & 0xFF) << 24 | (byArray[n2 + 1] & 0xFF) << 16 | (byArray[n2 + 2] & 0xFF) << 8 | byArray[n2 + 3] & 0xFF;
    }
}


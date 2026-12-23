/*
 * a.a.N — mã save NRO Offline (thay thế class gốc qua build/stubs).
 * Source gốc: CFR decompile a/a/n_0.java; thay đổi duy nhất: định dạng V7
 * (LZSS + Base64url) cho e(H) và nhận cả V7 lẫn mã hex V1–V6 ở a(String).
 */
package a.a;

import a.a.H;
import a.a.V;
import a.a.w;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import patch.SaveV6Extras;
import patch.ServerGameClock;
import patch.UpgradeStatMigration;

public final class N {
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

    private N() {
    }

    public static String e(H h) throws Exception {
        if (h == null) {
            throw new Exception("Ch\u01b0a c\u00f3 d\u1eef li\u1ec7u nh\u00e2n v\u1eadt");
        }
        V.K(h);
        byte[] byArray = N.a(h);
        if (byArray.length > 30000) {
            throw new Exception("Save qu\u00e1 l\u1edbn \u0111\u1ec3 t\u1ea1o m\u00e3");
        }
        // V7: payload (giống V6) → LZSS → + CRC32(payload) → XOR seed → header → Base64url
        int n2 = N.int_a(byArray, byArray.length);
        byte[] packed = N.lzssPack(byArray);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(packed.length + 4);
        byteArrayOutputStream.write(packed);
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeInt(n2);
        dataOutputStream.flush();
        byte[] byArray2 = byteArrayOutputStream.toByteArray();
        int n3 = (int)ServerGameClock.nowMillis() ^ n2 ^ byArray.length * 73244475;
        if (n3 == 0) {
            n3 = 324508639;
        }
        N.void_a(byArray2, n3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(byArray2.length + 7);
        DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream2);
        dataOutputStream2.writeShort(20051);
        dataOutputStream2.writeByte(7);
        dataOutputStream2.writeInt(n3);
        dataOutputStream2.write(byArray2);
        dataOutputStream2.flush();
        return N.b64Encode(byteArrayOutputStream2.toByteArray());
    }

    public static H a(String string) throws Exception {
        SaveV6Extras.clearPending();
        if (string == null) {
            throw new Exception("Ch\u01b0a nh\u1eadp m\u00e3 save");
        }
        String compact = N.stripSpace(string);
        // Mã hex cũ (V1–V6) luôn bắt đầu bằng magic 4E53; mã V7 (Base64url) bắt đầu bằng "TlM".
        if (!compact.toUpperCase().startsWith("4E53")) {
            return N.readV7(compact);
        }
        String string2 = N.java_lang_String_d(string);
        if (string2.length() < 24) {
            throw new Exception("M\u00e3 save qu\u00e1 ng\u1eafn");
        }
        if (string2.length() > 60000) {
            throw new Exception("M\u00e3 save qu\u00e1 d\u00e0i");
        }
        byte[] byArray = N.byte_arr_d(string2);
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
        N.void_a(byArray2, n3);
        if (byArray2.length < 5) {
            throw new Exception("M\u00e3 save thi\u1ebfu d\u1eef li\u1ec7u");
        }
        int n4 = byArray2.length - 4;
        int n5 = N.b(byArray2, n4);
        if (n5 != N.int_a(byArray2, n4)) {
            throw new Exception("M\u00e3 save \u0111\u00e3 b\u1ecb s\u1eeda ho\u1eb7c nh\u1eadp thi\u1ebfu");
        }
        if (n4 > 30000) {
            throw new Exception("D\u1eef li\u1ec7u save v\u01b0\u1ee3t gi\u1edbi h\u1ea1n");
        }
        byte[] byArray3 = new byte[n4];
        System.arraycopy(byArray2, 0, byArray3, 0, n4);
        H h = N.a_a_H_a(byArray3, n2);
        UpgradeStatMigration.migrate(h);
        return h;
    }

    private static byte[] a(H h) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeUTF(h.r == null ? "" : h.r);
        N.a(dataOutputStream, (long)h.aX);
        N.a(dataOutputStream, (long)h.xu);
        N.a(dataOutputStream, (long)h.vP);
        N.b(dataOutputStream, (long)h.cp);
        N.b(dataOutputStream, (long)h.cq);
        N.a(dataOutputStream, h.bS);
        N.a(dataOutputStream, (long)h.xv);
        N.a(dataOutputStream, (long)h.xw);
        N.a(dataOutputStream, h.bT);
        N.a(dataOutputStream, h.bU);
        N.a(dataOutputStream, (long)h.xx);
        N.a(dataOutputStream, (long)h.xy);
        N.a(dataOutputStream, (long)h.xz);
        N.a(dataOutputStream, (long)h.xA);
        N.a(dataOutputStream, (long)h.xB);
        N.a(dataOutputStream, (long)h.xC);
        N.b(dataOutputStream, (long)h.xF);
        N.b(dataOutputStream, (long)h.xG);
        N.a(dataOutputStream, (long)h.vO);
        N.a(dataOutputStream, (long)h.yf);
        N.a(dataOutputStream, (long)h.yg);
        N.a(dataOutputStream, (long)h.yh);
        N.b(dataOutputStream, (long)h.yi);
        N.a(dataOutputStream, h);
        N.a(dataOutputStream, (long)h.yk);
        N.b(dataOutputStream, (long)h.an);
        N.b(dataOutputStream, (long)h.ao);
        N.a(dataOutputStream, h.d);
        N.a(dataOutputStream, h.e);
        N.a(dataOutputStream, h.f);
        N.a(dataOutputStream, h.g);
        N.a(dataOutputStream, (long)h.aY);
        N.a(dataOutputStream, (long)h.yp);
        dataOutputStream.writeBoolean(h.gM);
        N.a(dataOutputStream, h.ch);
        N.a(dataOutputStream, h.ci);
        N.b(dataOutputStream, h);
        N.b(dataOutputStream, (long)h.yl);
        N.b(dataOutputStream, (long)h.ym);
        N.b(dataOutputStream, (long)h.yn);
        N.a(dataOutputStream, (long)h.yo);
        N.c(dataOutputStream, h);
        int n2 = (h.gK ? 1 : 0) | (h.gL ? 2 : 0) | (h.gN ? 4 : 0);
        N.a(dataOutputStream, (long)n2);
        int n3 = 0;
        while (n3 < h.y.length) {
            N.b(dataOutputStream, (long)h.y[n3]);
            ++n3;
        }
        N.d(dataOutputStream, h);
        N.b(dataOutputStream, (long)h.yj);
        N.a(dataOutputStream, h.bV);
        N.b(dataOutputStream, h.bW);
        if (h.gN) {
            N.f(dataOutputStream, h);
        }
        N.a(dataOutputStream, h.cl);
        N.a(dataOutputStream, (long)h.bc);
        N.a(dataOutputStream, h.cm);
        N.e(dataOutputStream, h);
        N.a(dataOutputStream, h.c);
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
        h.aX = (byte)N.a(dataInputStream, 0L, 2L, "h\u00e0nh tinh");
        h.xu = N.int_a(dataInputStream, "t\u00f3c");
        h.vP = N.int_a(dataInputStream, "map");
        h.cp = N.b(dataInputStream, "t\u1ecda \u0111\u1ed9 X");
        h.cq = N.b(dataInputStream, "t\u1ecda \u0111\u1ed9 Y");
        h.bS = N.long_a(dataInputStream, "v\u00e0ng");
        h.xv = N.int_a(dataInputStream, "ng\u1ecdc");
        h.xw = N.int_a(dataInputStream, "h\u1ed3ng ng\u1ecdc");
        h.bT = N.long_a(dataInputStream, "s\u1ee9c m\u1ea1nh");
        h.bU = N.long_a(dataInputStream, "ti\u1ec1m n\u0103ng");
        h.xx = N.int_a(dataInputStream, "HP g\u1ed1c");
        h.xy = N.int_a(dataInputStream, "KI g\u1ed1c");
        h.xz = N.int_a(dataInputStream, "s\u1ee9c \u0111\u00e1nh g\u1ed1c");
        h.xA = N.int_a(dataInputStream, "gi\u00e1p g\u1ed1c");
        h.xB = N.int_a(dataInputStream, "ch\u00ed m\u1ea1ng g\u1ed1c");
        h.xC = N.int_a(dataInputStream, "t\u1ed1c \u0111\u1ed9");
        h.xF = N.b(dataInputStream, "HP");
        h.xG = N.b(dataInputStream, "KI");
        h.vO = N.int_a(dataInputStream, "c\u1ea5p");
        h.yf = N.int_a(dataInputStream, "\u0111i\u1ec3m k\u1ef9 n\u0103ng");
        h.yg = N.int_a(dataInputStream, "th\u1ec3 l\u1ef1c");
        h.yh = N.int_a(dataInputStream, "th\u1ec3 l\u1ef1c t\u1ed1i \u0111a");
        h.yi = N.b(dataInputStream, "k\u1ef9 n\u0103ng ch\u1ecdn");
        N.a(dataInputStream, h);
        h.yk = N.int_a(dataInputStream, "nhi\u1ec7m v\u1ee5");
        h.an = (short)N.b(dataInputStream, -32768L, 32767L, "b\u01b0\u1edbc nhi\u1ec7m v\u1ee5");
        h.ao = (short)N.b(dataInputStream, -32768L, 32767L, "ti\u1ebfn \u0111\u1ed9 nhi\u1ec7m v\u1ee5");
        w[] w_0Array = N.a(dataInputStream, 11, 11, "trang b\u1ecb");
        N.a(w_0Array, h.d);
        h.e = N.a(dataInputStream, 30, 80, "h\u00e0nh trang");
        h.f = N.a(dataInputStream, 30, 100, "r\u01b0\u01a1ng \u0111\u1ed3");
        w[] w_0Array2 = N.a(dataInputStream, 10, 10, "\u0111\u1ed3 \u0111\u00e3 b\u00e1n");
        N.a(w_0Array2, h.g);
        h.aY = (byte)N.a(dataInputStream, 1L, 10L, "c\u1ea5p c\u00e2y \u0111\u1eadu");
        h.yp = N.int_a(dataInputStream, "\u0111\u1eadu th\u1ea7n");
        h.gM = dataInputStream.readBoolean();
        h.ch = N.long_a(dataInputStream, "th\u1eddi gian c\u00e2y \u0111\u1eadu");
        h.ci = N.long_a(dataInputStream, "th\u1eddi gian n\u00e2ng c\u00e2y");
        N.b(dataInputStream, h);
        h.yl = N.b(dataInputStream, "n\u1ed9i t\u1ea1i");
        h.ym = N.b(dataInputStream, "n\u1ed9i t\u1ea1i 1");
        h.yn = N.b(dataInputStream, "n\u1ed9i t\u1ea1i 2");
        h.yo = N.int_a(dataInputStream, "s\u1ed1 l\u1ea7n m\u1edf n\u1ed9i t\u1ea1i");
        N.c(dataInputStream, h);
        int n3 = (int)N.a(dataInputStream, 0L, 7L, "c\u1edd tr\u1ea1ng th\u00e1i");
        h.gK = (n3 & 1) != 0;
        h.gL = (n3 & 2) != 0;
        h.gN = (n3 & 4) != 0;
        int n4 = 0;
        while (n4 < h.y.length) {
            h.y[n4] = (byte)N.b(dataInputStream, -1L, 127L, "ph\u00edm k\u1ef9 n\u0103ng");
            ++n4;
        }
        N.d(dataInputStream, h);
        h.yj = N.b(dataInputStream, "s\u00e1ch \u0111ang h\u1ecdc");
        h.bV = N.long_a(dataInputStream, "ti\u1ec1m n\u0103ng h\u1ecdc");
        h.bW = N.b(dataInputStream);
        if (h.gN) {
            N.f(dataInputStream, h);
        } else {
            h.gf();
        }
        h.cl = N.long_a(dataInputStream, "tr\u1ee9ng Mab\u01b0");
        h.bc = (byte)N.a(dataInputStream, 0L, 9L, "h\u1ee3p th\u1ec3");
        h.cm = N.long_a(dataInputStream, "th\u1eddi gian h\u1ee3p th\u1ec3");
        if (n2 >= 4) {
            N.e(dataInputStream, h);
        }
        if (n2 >= 5) {
            w[] w_0Array3 = N.a(dataInputStream, 30, 30, "h\u00e0nh trang \u0111\u1ec7 t\u1eed");
            N.a(w_0Array3, h.c);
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
        N.a(dataOutputStream, (long)n2);
        n3 = 0;
        while (n3 < h.cP.length) {
            if (h.cP[n3] >= 0 || h.cQ[n3] > 0 || h.cR[n3] > 0 || h.m[n3] > 0L) {
                N.a(dataOutputStream, (long)n3);
                N.b(dataOutputStream, (long)h.cP[n3]);
                N.a(dataOutputStream, (long)h.cQ[n3]);
                N.a(dataOutputStream, (long)h.cR[n3]);
                N.a(dataOutputStream, h.m[n3]);
            }
            ++n3;
        }
    }

    private static void a(DataInputStream dataInputStream, H h) throws Exception {
        int n2 = (int)N.a(dataInputStream, 0L, (long)h.cP.length, "k\u1ef9 n\u0103ng");
        boolean[] blArray = new boolean[h.cP.length];
        int n3 = 0;
        while (n3 < n2) {
            int n4 = (int)N.a(dataInputStream, 0L, (long)(h.cP.length - 1), "\u00f4 k\u1ef9 n\u0103ng");
            if (blArray[n4]) {
                throw new Exception("K\u1ef9 n\u0103ng b\u1ecb tr\u00f9ng \u00f4");
            }
            blArray[n4] = true;
            h.cP[n4] = N.b(dataInputStream, "ID k\u1ef9 n\u0103ng");
            h.cQ[n4] = N.int_a(dataInputStream, "c\u1ea5p k\u1ef9 n\u0103ng");
            h.cR[n4] = N.int_a(dataInputStream, "\u0111\u1ed9 th\u00e0nh th\u1ea1o");
            h.m[n4] = N.long_a(dataInputStream, "h\u1ed3i chi\u00eau");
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
        N.a(dataOutputStream, (long)n2);
        n3 = 0;
        while (n3 < h.n.length) {
            if (h.n[n3] != 0L || h.k[n3]) {
                N.a(dataOutputStream, (long)n3);
                N.a(dataOutputStream, h.n[n3]);
                dataOutputStream.writeBoolean(h.k[n3]);
            }
            ++n3;
        }
    }

    private static void b(DataInputStream dataInputStream, H h) throws Exception {
        int n2 = (int)N.a(dataInputStream, 0L, (long)h.n.length, "th\u00e0nh t\u1ef1u");
        boolean[] blArray = new boolean[h.n.length];
        int n3 = 0;
        while (n3 < n2) {
            int n4 = (int)N.a(dataInputStream, 0L, (long)(h.n.length - 1), "\u00f4 th\u00e0nh t\u1ef1u");
            if (blArray[n4]) {
                throw new Exception("Th\u00e0nh t\u1ef1u b\u1ecb tr\u00f9ng \u00f4");
            }
            blArray[n4] = true;
            h.n[n4] = N.long_a(dataInputStream, "ti\u1ebfn \u0111\u1ed9 th\u00e0nh t\u1ef1u");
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
        N.a(dataOutputStream, (long)n2);
        n3 = 0;
        while (n3 < h.cS.length) {
            if (h.cS[n3] >= 0) {
                N.a(dataOutputStream, (long)n3);
                N.a(dataOutputStream, (long)h.cS[n3]);
                N.b(dataOutputStream, (long)h.cT[n3]);
                N.a(dataOutputStream, h.p[n3]);
                N.a(dataOutputStream, (long)h.cU[n3]);
            }
            ++n3;
        }
    }

    private static void c(DataInputStream dataInputStream, H h) throws Exception {
        int n2 = (int)N.a(dataInputStream, 0L, (long)h.cS.length, "hi\u1ec7u \u1ee9ng");
        boolean[] blArray = new boolean[h.cS.length];
        int n3 = 0;
        while (n3 < n2) {
            int n4 = (int)N.a(dataInputStream, 0L, (long)(h.cS.length - 1), "\u00f4 hi\u1ec7u \u1ee9ng");
            if (blArray[n4]) {
                throw new Exception("Hi\u1ec7u \u1ee9ng b\u1ecb tr\u00f9ng \u00f4");
            }
            blArray[n4] = true;
            h.cS[n4] = N.int_a(dataInputStream, "ID hi\u1ec7u \u1ee9ng");
            h.cT[n4] = N.b(dataInputStream, "tham s\u1ed1 hi\u1ec7u \u1ee9ng");
            h.p[n4] = N.long_a(dataInputStream, "b\u1eaft \u0111\u1ea7u hi\u1ec7u \u1ee9ng");
            h.cU[n4] = N.int_a(dataInputStream, "th\u1eddi l\u01b0\u1ee3ng hi\u1ec7u \u1ee9ng");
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
        N.a(dataOutputStream, (long)n2);
        n3 = 0;
        while (n3 < lArray.length) {
            if (lArray[n3] > 0L) {
                N.a(dataOutputStream, (long)n3);
                N.a(dataOutputStream, lArray[n3]);
            }
            ++n3;
        }
    }

    private static void d(DataInputStream dataInputStream, H h) throws Exception {
        long[] lArray = new long[10];
        int n2 = (int)N.a(dataInputStream, 0L, (long)lArray.length, "b\u00f9a");
        boolean[] blArray = new boolean[lArray.length];
        int n3 = 0;
        while (n3 < n2) {
            int n4 = (int)N.a(dataInputStream, 0L, (long)(lArray.length - 1), "\u00f4 b\u00f9a");
            if (blArray[n4]) {
                throw new Exception("B\u00f9a b\u1ecb tr\u00f9ng \u00f4");
            }
            blArray[n4] = true;
            lArray[n4] = N.long_a(dataInputStream, "th\u1eddi gian b\u00f9a");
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
        N.a(dataOutputStream, (long)n2);
        n3 = 0;
        while (n3 < h.o.length) {
            if (h.o[n3] > 0L) {
                N.a(dataOutputStream, (long)n3);
                N.a(dataOutputStream, h.o[n3]);
            }
            ++n3;
        }
    }

    private static void e(DataInputStream dataInputStream, H h) throws Exception {
        int n2 = (int)N.a(dataInputStream, 0L, (long)h.o.length, "HUD b\u00f9a");
        boolean[] blArray = new boolean[h.o.length];
        int n3 = 0;
        while (n3 < n2) {
            int n4 = (int)N.a(dataInputStream, 0L, (long)(h.o.length - 1), "\u00f4 HUD b\u00f9a");
            if (blArray[n4]) {
                throw new Exception("HUD b\u00f9a b\u1ecb tr\u00f9ng \u00f4");
            }
            blArray[n4] = true;
            h.o[n4] = N.long_a(dataInputStream, "th\u1eddi gian \u1ea9n HUD b\u00f9a");
            ++n3;
        }
    }

    private static void f(DataOutputStream dataOutputStream, H h) throws Exception {
        dataOutputStream.writeUTF(h.hQ == null ? "\u0110\u1ec7 t\u1eed" : h.hQ);
        N.a(dataOutputStream, (long)h.aZ);
        N.a(dataOutputStream, (long)h.ba);
        N.a(dataOutputStream, (long)h.bb);
        N.a(dataOutputStream, h.cj);
        N.a(dataOutputStream, h.ck);
        N.a(dataOutputStream, (long)h.yq);
        N.a(dataOutputStream, (long)h.yr);
        N.a(dataOutputStream, (long)h.ys);
        N.a(dataOutputStream, (long)h.yt);
        N.a(dataOutputStream, (long)h.yu);
        N.b(dataOutputStream, (long)h.yv);
        N.b(dataOutputStream, (long)h.yw);
        N.a(dataOutputStream, (long)h.yx);
        N.a(dataOutputStream, (long)h.yy);
        int n2 = 0;
        int n3 = 0;
        while (n3 < h.cV.length) {
            if (h.cV[n3] >= 0 || h.cW[n3] > 0) {
                ++n2;
            }
            ++n3;
        }
        N.a(dataOutputStream, (long)n2);
        n3 = 0;
        while (n3 < h.cV.length) {
            if (h.cV[n3] >= 0 || h.cW[n3] > 0) {
                N.a(dataOutputStream, (long)n3);
                N.b(dataOutputStream, (long)h.cV[n3]);
                N.a(dataOutputStream, (long)h.cW[n3]);
            }
            ++n3;
        }
        N.a(dataOutputStream, h.b);
    }

    private static void f(DataInputStream dataInputStream, H h) throws Exception {
        h.hQ = dataInputStream.readUTF();
        if (h.hQ.length() == 0 || h.hQ.length() > 40) {
            throw new Exception("T\u00ean \u0111\u1ec7 t\u1eed kh\u00f4ng h\u1ee3p l\u1ec7");
        }
        h.aZ = (byte)N.a(dataInputStream, 0L, 4L, "lo\u1ea1i \u0111\u1ec7 t\u1eed");
        h.ba = (byte)N.a(dataInputStream, 0L, 2L, "h\u00e0nh tinh \u0111\u1ec7 t\u1eed");
        h.bb = (byte)N.a(dataInputStream, 0L, 4L, "tr\u1ea1ng th\u00e1i \u0111\u1ec7 t\u1eed");
        h.cj = N.long_a(dataInputStream, "s\u1ee9c m\u1ea1nh \u0111\u1ec7 t\u1eed");
        h.ck = N.long_a(dataInputStream, "ti\u1ec1m n\u0103ng \u0111\u1ec7 t\u1eed");
        h.yq = N.int_a(dataInputStream, "HP g\u1ed1c \u0111\u1ec7 t\u1eed");
        h.yr = N.int_a(dataInputStream, "KI g\u1ed1c \u0111\u1ec7 t\u1eed");
        h.ys = N.int_a(dataInputStream, "s\u1ee9c \u0111\u00e1nh \u0111\u1ec7 t\u1eed");
        h.yt = N.int_a(dataInputStream, "gi\u00e1p \u0111\u1ec7 t\u1eed");
        h.yu = N.int_a(dataInputStream, "ch\u00ed m\u1ea1ng \u0111\u1ec7 t\u1eed");
        h.yv = N.b(dataInputStream, "HP \u0111\u1ec7 t\u1eed");
        h.yw = N.b(dataInputStream, "KI \u0111\u1ec7 t\u1eed");
        h.yx = N.int_a(dataInputStream, "th\u1ec3 l\u1ef1c \u0111\u1ec7 t\u1eed");
        h.yy = N.int_a(dataInputStream, "th\u1ec3 l\u1ef1c t\u1ed1i \u0111a \u0111\u1ec7 t\u1eed");
        int n2 = (int)N.a(dataInputStream, 0L, (long)h.cV.length, "k\u1ef9 n\u0103ng \u0111\u1ec7 t\u1eed");
        boolean[] blArray = new boolean[h.cV.length];
        int n3 = 0;
        while (n3 < n2) {
            int n4 = (int)N.a(dataInputStream, 0L, (long)(h.cV.length - 1), "\u00f4 k\u1ef9 n\u0103ng \u0111\u1ec7 t\u1eed");
            if (blArray[n4]) {
                throw new Exception("K\u1ef9 n\u0103ng \u0111\u1ec7 t\u1eed b\u1ecb tr\u00f9ng \u00f4");
            }
            blArray[n4] = true;
            h.cV[n4] = N.b(dataInputStream, "ID k\u1ef9 n\u0103ng \u0111\u1ec7 t\u1eed");
            h.cW[n4] = N.int_a(dataInputStream, "c\u1ea5p k\u1ef9 n\u0103ng \u0111\u1ec7 t\u1eed");
            ++n3;
        }
        w[] w_0Array = N.a(dataInputStream, 7, 10, "trang b\u1ecb \u0111\u1ec7 t\u1eed");
        N.a(w_0Array, h.b);
    }

    private static void a(DataOutputStream dataOutputStream, w[] w_0Array) throws Exception {
        N.a(dataOutputStream, (long)w_0Array.length);
        int n2 = 0;
        int n3 = 0;
        while (n3 < w_0Array.length) {
            if (w_0Array[n3] != null && !w_0Array[n3].av()) {
                ++n2;
            }
            ++n3;
        }
        N.a(dataOutputStream, (long)n2);
        n3 = 0;
        while (n3 < w_0Array.length) {
            w w_02 = w_0Array[n3];
            if (w_02 != null && !w_02.av()) {
                w_02.fU();
                N.a(dataOutputStream, (long)n3);
                N.a(dataOutputStream, (long)w_02.cG);
                N.a(dataOutputStream, (long)w_02.xh);
                N.a(dataOutputStream, (long)w_02.xk);
                int n4 = 0;
                while (n4 < w_02.xk) {
                    N.a(dataOutputStream, (long)w_02.cE[n4]);
                    N.b(dataOutputStream, (long)w_02.cF[n4]);
                    ++n4;
                }
            }
            ++n3;
        }
    }

    private static w[] a(DataInputStream dataInputStream, int n2, int n3, String string) throws Exception {
        int n4 = (int)N.a(dataInputStream, (long)n2, (long)n3, N.cat(string, " dung l\u01b0\u1ee3ng"));
        w[] w_0Array = new w[n4];
        int n5 = 0;
        while (n5 < n4) {
            w_0Array[n5] = w.a();
            ++n5;
        }
        n5 = (int)N.a(dataInputStream, 0L, (long)n4, N.cat(string, " s\u1ed1 l\u01b0\u1ee3ng"));
        boolean[] blArray = new boolean[n4];
        int n6 = 0;
        while (n6 < n5) {
            int n7 = (int)N.a(dataInputStream, 0L, (long)(n4 - 1), N.cat(string, " \u00f4"));
            if (blArray[n7]) {
                throw new Exception(N.cat(string, " b\u1ecb tr\u00f9ng \u00f4"));
            }
            blArray[n7] = true;
            int n8 = N.int_a(dataInputStream, N.cat(string, " ID"));
            int n9 = N.int_a(dataInputStream, N.cat(string, " s\u1ed1 l\u01b0\u1ee3ng"));
            if (n9 <= 0) {
                throw new Exception(N.cat(string, " c\u00f3 s\u1ed1 l\u01b0\u1ee3ng kh\u00f4ng h\u1ee3p l\u1ec7"));
            }
            int n10 = (int)N.a(dataInputStream, 0L, 32L, N.cat(string, " option"));
            w w_02 = new w();
            w_02.cG = n8;
            w_02.xh = n9;
            int n11 = 0;
            while (n11 < n10) {
                w_02.v(N.int_a(dataInputStream, N.cat(string, " option ID")), N.b(dataInputStream, N.cat(string, " option value")));
                ++n11;
            }
            w_0Array[n7] = w_02;
            ++n6;
        }
        return w_0Array;
    }

    private static void a(w[] w_0Array, w[] w_0Array2) {
        int n2 = 0;
        while (n2 < w_0Array2.length) {
            w_0Array2[n2] = n2 < w_0Array.length ? w_0Array[n2] : w.a();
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
        N.a(dataOutputStream, l2 << 1 ^ l2 >> 63);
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
        long l2 = N.a(dataInputStream);
        return l2 >>> 1 ^ -(l2 & 1L);
    }

    private static long long_a(DataInputStream dataInputStream, String string) throws Exception {
        long l2 = N.a(dataInputStream);
        if (l2 < 0L) {
            throw new Exception(N.cat(string, " v\u01b0\u1ee3t gi\u1edbi h\u1ea1n"));
        }
        return l2;
    }

    private static int int_a(DataInputStream dataInputStream, String string) throws Exception {
        long l2 = N.long_a(dataInputStream, string);
        if (l2 > Integer.MAX_VALUE) {
            throw new Exception(N.cat(string, " v\u01b0\u1ee3t gi\u1edbi h\u1ea1n"));
        }
        return (int)l2;
    }

    private static int b(DataInputStream dataInputStream, String string) throws Exception {
        long l2 = N.b(dataInputStream);
        if (l2 < Integer.MIN_VALUE || l2 > Integer.MAX_VALUE) {
            throw new Exception(N.cat(string, " v\u01b0\u1ee3t gi\u1edbi h\u1ea1n"));
        }
        return (int)l2;
    }

    private static long a(DataInputStream dataInputStream, long l2, long l3, String string) throws Exception {
        long l4 = N.a(dataInputStream);
        if (l4 < l2 || l4 > l3) {
            throw new Exception(N.cat(string, " kh\u00f4ng h\u1ee3p l\u1ec7"));
        }
        return l4;
    }

    private static long b(DataInputStream dataInputStream, long l2, long l3, String string) throws Exception {
        long l4 = N.b(dataInputStream);
        if (l4 < l2 || l4 > l3) {
            throw new Exception(N.cat(string, " kh\u00f4ng h\u1ee3p l\u1ec7"));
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
            byArray[n2] = (byte)(N.a(string.charAt(n2 * 2)) << 4 | N.a(string.charAt(n2 * 2 + 1)));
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

    /* Nối chuỗi bằng StringBuffer (CLDC 1.1 không có StringBuilder). */
    private static String cat(String a, String b) {
        return new StringBuffer(String.valueOf(a)).append(b).toString();
    }

    // ===================== V7: LZSS + Base64url =====================

    private static H readV7(String string) throws Exception {
        if (string.length() < 16) {
            throw new Exception("M\u00e3 save qu\u00e1 ng\u1eafn");
        }
        if (string.length() > 60000) {
            throw new Exception("M\u00e3 save qu\u00e1 d\u00e0i");
        }
        byte[] byArray = N.b64Decode(string);
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
        if (dataInputStream.readUnsignedShort() != 20051) {
            throw new Exception("Kh\u00f4ng \u0111\u00fang m\u00e3 save NRO Offline");
        }
        if (dataInputStream.readUnsignedByte() != 7) {
            throw new Exception("Phi\u00ean b\u1ea3n m\u00e3 save ch\u01b0a \u0111\u01b0\u1ee3c h\u1ed7 tr\u1ee3");
        }
        int n3 = dataInputStream.readInt();
        byte[] byArray2 = new byte[byArray.length - 7];
        dataInputStream.readFully(byArray2);
        N.void_a(byArray2, n3);
        if (byArray2.length < 5) {
            throw new Exception("M\u00e3 save thi\u1ebfu d\u1eef li\u1ec7u");
        }
        int n4 = byArray2.length - 4;
        int crc = N.b(byArray2, n4);
        byte[] packed = new byte[n4];
        System.arraycopy(byArray2, 0, packed, 0, n4);
        byte[] byArray3 = N.lzssUnpack(packed, 30000);
        if (crc != N.int_a(byArray3, byArray3.length)) {
            throw new Exception("M\u00e3 save \u0111\u00e3 b\u1ecb s\u1eeda ho\u1eb7c nh\u1eadp thi\u1ebfu");
        }
        H h = N.a_a_H_a(byArray3, 6);
        UpgradeStatMigration.migrate(h);
        return h;
    }

    private static String stripSpace(String string) {
        StringBuffer stringBuffer = new StringBuffer(string.length());
        for (int i = 0; i < string.length(); ++i) {
            char c = string.charAt(i);
            if (c != ' ' && c != '\n' && c != '\r' && c != '\t') {
                stringBuffer.append(c);
            }
        }
        return stringBuffer.toString();
    }

    /*
     * LZSS: mỗi nhóm 8 phần tử có 1 byte cờ (bit i = 1 → phần tử i là tham chiếu).
     * Literal = 1 byte. Tham chiếu = 2 byte: khoảng cách 12 bit (1..4095), độ dài 4 bit (3..18).
     * Tìm chuỗi khớp bằng hash 3 byte + chuỗi liên kết (tối đa 64 bước) cho nhanh trên máy yếu.
     */
    private static byte[] lzssPack(byte[] in) {
        int n = in.length;
        ByteArrayOutputStream out = new ByteArrayOutputStream(n + n / 8 + 2);
        int[] head = new int[4096];
        for (int i = 0; i < head.length; ++i) {
            head[i] = -1;
        }
        int[] prev = new int[n];
        byte[] grp = new byte[17];
        int gl = 1;
        int flag = 0;
        int cnt = 0;
        int i = 0;
        while (i < n) {
            int bestLen = 0;
            int bestDist = 0;
            if (i + 2 < n) {
                int j = head[N.lzHash(in, i)];
                int chain = 0;
                while (j >= 0 && i - j <= 4095 && chain++ < 64) {
                    int l = 0;
                    while (l < 18 && i + l < n && in[j + l] == in[i + l]) {
                        ++l;
                    }
                    if (l > bestLen) {
                        bestLen = l;
                        bestDist = i - j;
                        if (l == 18) {
                            break;
                        }
                    }
                    j = prev[j];
                }
            }
            int step;
            if (bestLen >= 3) {
                flag |= 1 << cnt;
                grp[gl++] = (byte)(bestDist >> 4);
                grp[gl++] = (byte)((bestDist & 15) << 4 | bestLen - 3);
                step = bestLen;
            } else {
                grp[gl++] = in[i];
                step = 1;
            }
            for (int k = 0; k < step; ++k) {
                int q = i + k;
                if (q + 2 < n) {
                    int hh = N.lzHash(in, q);
                    prev[q] = head[hh];
                    head[hh] = q;
                }
            }
            i += step;
            if (++cnt == 8) {
                grp[0] = (byte)flag;
                out.write(grp, 0, gl);
                gl = 1;
                flag = 0;
                cnt = 0;
            }
        }
        if (cnt > 0) {
            grp[0] = (byte)flag;
            out.write(grp, 0, gl);
        }
        return out.toByteArray();
    }

    private static int lzHash(byte[] b, int i) {
        return ((b[i] & 0xFF) << 4 ^ (b[i + 1] & 0xFF) << 2 ^ b[i + 2] & 0xFF) & 0xFFF;
    }

    private static byte[] lzssUnpack(byte[] in, int max) throws Exception {
        byte[] out = new byte[Math.max(64, in.length * 3)];
        int o = 0;
        int p = 0;
        while (p < in.length) {
            int flag = in[p++] & 0xFF;
            for (int b = 0; b < 8 && p < in.length; ++b) {
                if ((flag & 1 << b) != 0) {
                    if (p + 1 >= in.length) {
                        throw new Exception("M\u00e3 save b\u1ecb h\u1ecfng");
                    }
                    int x = in[p++] & 0xFF;
                    int y = in[p++] & 0xFF;
                    int dist = x << 4 | y >>> 4;
                    int len = (y & 15) + 3;
                    if (dist == 0 || dist > o) {
                        throw new Exception("M\u00e3 save b\u1ecb h\u1ecfng");
                    }
                    if (o + len > max) {
                        throw new Exception("D\u1eef li\u1ec7u save v\u01b0\u1ee3t gi\u1edbi h\u1ea1n");
                    }
                    out = N.grow(out, o + len);
                    for (int k = 0; k < len; ++k) {
                        out[o] = out[o - dist];
                        ++o;
                    }
                } else {
                    if (o + 1 > max) {
                        throw new Exception("D\u1eef li\u1ec7u save v\u01b0\u1ee3t gi\u1edbi h\u1ea1n");
                    }
                    out = N.grow(out, o + 1);
                    out[o++] = in[p++];
                }
            }
        }
        byte[] res = new byte[o];
        System.arraycopy(out, 0, res, 0, o);
        return res;
    }

    private static byte[] grow(byte[] b, int need) {
        if (need <= b.length) {
            return b;
        }
        byte[] nb = new byte[Math.max(need, b.length * 2)];
        System.arraycopy(b, 0, nb, 0, b.length);
        return nb;
    }

    private static final char[] B64 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".toCharArray();

    /* Base64url, không padding. */
    private static String b64Encode(byte[] b) {
        StringBuffer sb = new StringBuffer((b.length * 4 + 2) / 3);
        int i = 0;
        while (i + 2 < b.length) {
            int v = (b[i] & 0xFF) << 16 | (b[i + 1] & 0xFF) << 8 | b[i + 2] & 0xFF;
            sb.append(B64[v >>> 18 & 63]).append(B64[v >>> 12 & 63]).append(B64[v >>> 6 & 63]).append(B64[v & 63]);
            i += 3;
        }
        int r = b.length - i;
        if (r == 1) {
            int v = (b[i] & 0xFF) << 16;
            sb.append(B64[v >>> 18 & 63]).append(B64[v >>> 12 & 63]);
        } else if (r == 2) {
            int v = (b[i] & 0xFF) << 16 | (b[i + 1] & 0xFF) << 8;
            sb.append(B64[v >>> 18 & 63]).append(B64[v >>> 12 & 63]).append(B64[v >>> 6 & 63]);
        }
        return sb.toString();
    }

    private static int b64Val(char c) throws Exception {
        if (c >= 'A' && c <= 'Z') {
            return c - 'A';
        }
        if (c >= 'a' && c <= 'z') {
            return c - 'a' + 26;
        }
        if (c >= '0' && c <= '9') {
            return c - '0' + 52;
        }
        if (c == '-' || c == '+') {
            return 62;
        }
        if (c == '_' || c == '/') {
            return 63;
        }
        throw new Exception("M\u00e3 save ch\u1ee9a k\u00fd t\u1ef1 kh\u00f4ng h\u1ee3p l\u1ec7");
    }

    private static byte[] b64Decode(String s) throws Exception {
        int len = s.length();
        while (len > 0 && s.charAt(len - 1) == '=') {
            --len;
        }
        if (len % 4 == 1) {
            throw new Exception("M\u00e3 save b\u1ecb thi\u1ebfu k\u00fd t\u1ef1");
        }
        byte[] out = new byte[len * 3 / 4];
        int o = 0;
        int i = 0;
        while (i + 3 < len) {
            int v = N.b64Val(s.charAt(i)) << 18 | N.b64Val(s.charAt(i + 1)) << 12 | N.b64Val(s.charAt(i + 2)) << 6 | N.b64Val(s.charAt(i + 3));
            out[o++] = (byte)(v >>> 16);
            out[o++] = (byte)(v >>> 8);
            out[o++] = (byte)v;
            i += 4;
        }
        int r = len - i;
        if (r == 2) {
            int v = N.b64Val(s.charAt(i)) << 18 | N.b64Val(s.charAt(i + 1)) << 12;
            out[o++] = (byte)(v >>> 16);
        } else if (r == 3) {
            int v = N.b64Val(s.charAt(i)) << 18 | N.b64Val(s.charAt(i + 1)) << 12 | N.b64Val(s.charAt(i + 2)) << 6;
            out[o++] = (byte)(v >>> 16);
            out[o++] = (byte)(v >>> 8);
        }
        return out;
    }
}

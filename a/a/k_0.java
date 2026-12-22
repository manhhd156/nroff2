/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.rms.InvalidRecordIDException
 *  javax.microedition.rms.RecordStore
 */
package a.a;

import a.a.H;
import a.a.V;
import a.a.w_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordStore;
import patch.KKRBDKB;
import patch.NewDisciple;
import patch.OfflineTraining;
import patch.PowerLimit;
import patch.SaveIsolation;
import patch.ServerGameClock;

/*
 * Renamed from a.a.K
 */
public final class k_0 {
    private static final String hR = "nro_offline_player_v1";
    private static final int yA = 1314017074;
    private static final int yB = 1314017075;
    private static final int yC = 1314017076;
    private static final int yD = 1314017077;
    private static final int yE = 1314017078;
    private static final int yF = 1314017079;
    private static final int yG = 1314017080;
    private static final int yH = 1314017081;
    private static final int yI = 1314017089;
    private static final int yJ = 1314017090;
    private static final int yK = 1314017091;
    private static final int yL = 1314017092;
    private static final int yM = 1314017093;
    private static final int yN = 1314017094;
    private static final int yO = 1314017095;
    private static final int yP = 1314017096;
    private static final int yQ = 1314017097;
    private static final int yR = 1314017098;
    private static final int yS = 1314017099;
    private static final int yT = 1314017100;
    private static final int yU = 1314017101;
    private static final int yV = 1129464625;
    private static final int yW = 1;
    private static final int yX = 2;
    private static final int yY = 3;
    public static int yZ;

    private k_0() {
    }

    public static void gi() {
        try {
            RecordStore.deleteRecordStore((String)hR);
            yZ = 0;
            System.out.println(">>>> OFFLINE SAVE: deleted player RMS");
        }
        catch (Exception exception) {
            System.out.println(">>>> OFFLINE SAVE: player slot already empty");
        }
    }

    /*
     * Loose catch block
     */
    public static boolean i(H h) {
        RecordStore recordStore;
        block14: {
            OfflineTraining.nativeSavePoint();
            recordStore = null;
            V.L(h);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1314017101);
            dataOutputStream.writeUTF(h.r == null ? "" : h.r);
            dataOutputStream.writeByte(h.aX);
            dataOutputStream.writeInt(h.xu);
            dataOutputStream.writeInt(h.vP);
            dataOutputStream.writeInt(h.cp);
            dataOutputStream.writeInt(h.cq);
            dataOutputStream.writeLong(h.bS);
            dataOutputStream.writeInt(h.xv);
            dataOutputStream.writeInt(h.xw);
            dataOutputStream.writeLong(h.bT);
            dataOutputStream.writeLong(h.bU);
            dataOutputStream.writeInt(h.xx);
            dataOutputStream.writeInt(h.xy);
            dataOutputStream.writeInt(h.xz);
            dataOutputStream.writeInt(h.xA);
            dataOutputStream.writeInt(h.xB);
            dataOutputStream.writeInt(h.xC);
            dataOutputStream.writeInt(h.vR);
            dataOutputStream.writeInt(h.xD);
            dataOutputStream.writeInt(h.xE);
            dataOutputStream.writeInt(h.xF);
            dataOutputStream.writeInt(h.xG);
            dataOutputStream.writeInt(h.xH);
            dataOutputStream.writeInt(h.xI);
            dataOutputStream.writeInt(h.vO);
            dataOutputStream.writeInt(h.yf);
            dataOutputStream.writeInt(h.yg);
            dataOutputStream.writeInt(h.yh);
            dataOutputStream.writeInt(h.yi);
            k_0.a(dataOutputStream, h.cP);
            k_0.a(dataOutputStream, h.cQ);
            k_0.a(dataOutputStream, h.m);
            dataOutputStream.writeInt(h.yk);
            dataOutputStream.writeShort(h.an);
            dataOutputStream.writeShort(h.ao);
            k_0.a(dataOutputStream, h.d);
            k_0.a(dataOutputStream, h.e);
            k_0.a(dataOutputStream, h.f);
            k_0.a(dataOutputStream, h.g);
            dataOutputStream.writeByte(h.aY);
            dataOutputStream.writeInt(h.yp);
            dataOutputStream.writeBoolean(h.gM);
            dataOutputStream.writeLong(h.ch);
            dataOutputStream.writeLong(h.ci);
            k_0.a(dataOutputStream, h.n);
            k_0.a(dataOutputStream, h.k);
            dataOutputStream.writeInt(h.yl);
            dataOutputStream.writeInt(h.ym);
            dataOutputStream.writeInt(h.yn);
            dataOutputStream.writeInt(h.yo);
            k_0.a(dataOutputStream, h.cS);
            k_0.a(dataOutputStream, h.cT);
            k_0.a(dataOutputStream, h.p);
            k_0.a(dataOutputStream, h.cU);
            dataOutputStream.writeBoolean(h.gK);
            dataOutputStream.writeBoolean(h.gL);
            int n2 = 0;
            while (n2 < h.y.length) {
                dataOutputStream.writeByte(h.y[n2]);
                ++n2;
            }
            dataOutputStream.writeLong(h.bX);
            dataOutputStream.writeLong(h.bY);
            dataOutputStream.writeLong(h.bZ);
            dataOutputStream.writeLong(h.ca);
            dataOutputStream.writeLong(h.cb);
            dataOutputStream.writeLong(h.cc);
            dataOutputStream.writeLong(h.cd);
            dataOutputStream.writeLong(h.ce);
            dataOutputStream.writeLong(h.cf);
            dataOutputStream.writeLong(h.cg);
            dataOutputStream.writeInt(h.yj);
            dataOutputStream.writeLong(h.bV);
            dataOutputStream.writeLong(h.bW);
            k_0.a(dataOutputStream, h.cR);
            dataOutputStream.writeBoolean(h.gN);
            dataOutputStream.writeUTF(h.hQ == null ? "\u0110\u1ec7 t\u1eed" : h.hQ);
            dataOutputStream.writeByte(h.ba);
            dataOutputStream.writeByte(h.bb);
            dataOutputStream.writeLong(h.cj);
            dataOutputStream.writeLong(h.ck);
            dataOutputStream.writeInt(h.yq);
            dataOutputStream.writeInt(h.yr);
            dataOutputStream.writeInt(h.ys);
            dataOutputStream.writeInt(h.yt);
            dataOutputStream.writeInt(h.yu);
            dataOutputStream.writeInt(h.yv);
            dataOutputStream.writeInt(h.yw);
            dataOutputStream.writeInt(h.yx);
            dataOutputStream.writeInt(h.yy);
            k_0.a(dataOutputStream, h.cV);
            k_0.a(dataOutputStream, h.cW);
            k_0.a(dataOutputStream, h.b);
            dataOutputStream.writeByte(h.bc);
            dataOutputStream.writeLong(h.cm);
            dataOutputStream.writeByte(h.aZ);
            dataOutputStream.writeLong(h.cl);
            k_0.a(dataOutputStream, h.o);
            k_0.a(dataOutputStream, h.c);
            KKRBDKB.writePlayerSave(h, dataOutputStream);
            PowerLimit.writePlayerSave(h, dataOutputStream);
            dataOutputStream.flush();
            byte[] byArray = k_0.byte_arr_a(byteArrayOutputStream.toByteArray());
            recordStore = RecordStore.openRecordStore((String)hR, (boolean)true);
            byte[] byArray2 = k_0.a(recordStore, 1);
            byte[] byArray3 = k_0.a(recordStore, 2);
            if (k_0.w(byArray3)) {
                k_0.a(recordStore, 3, byArray3);
            }
            if (k_0.w(byArray2)) {
                k_0.a(recordStore, 2, byArray2);
            }
            k_0.a(recordStore, 1, byArray);
            if (recordStore == null) break block14;
            try {
                recordStore.closeRecordStore();
            }
            catch (Exception exception) {}
        }
        return true;
        catch (Exception exception) {
            block15: {
                try {
                    System.out.println(">>>> OFFLINE SAVE: RMS write failed");
                    exception.printStackTrace();
                    if (recordStore == null) break block15;
                }
                catch (Throwable throwable) {
                    if (recordStore != null) {
                        try {
                            recordStore.closeRecordStore();
                        }
                        catch (Exception exception2) {}
                    }
                    throw throwable;
                }
                try {
                    recordStore.closeRecordStore();
                }
                catch (Exception exception3) {}
            }
            return false;
        }
    }

    public static H a() {
        SaveIsolation.boot();
        RecordStore recordStore = null;
        byte[][] byArrayArray = new byte[3][];
        try {
            try {
                recordStore = RecordStore.openRecordStore((String)hR, (boolean)false);
                byArrayArray[0] = k_0.a(recordStore, 1);
                byArrayArray[1] = k_0.a(recordStore, 2);
                byArrayArray[2] = k_0.a(recordStore, 3);
            }
            catch (Exception exception) {
                if (recordStore != null) {
                    try {
                        recordStore.closeRecordStore();
                    }
                    catch (Exception exception2) {}
                }
                return null;
            }
        }
        catch (Throwable throwable) {
            if (recordStore != null) {
                try {
                    recordStore.closeRecordStore();
                }
                catch (Exception exception) {}
            }
            throw throwable;
        }
        if (recordStore != null) {
            try {
                recordStore.closeRecordStore();
            }
            catch (Exception exception) {}
        }
        int n2 = 0;
        while (n2 < byArrayArray.length) {
            byte[] byArray = byArrayArray[n2];
            if (byArray != null) {
                if ((k_0.u(byArray) || k_0.t(byArray)) && !k_0.v(byArray)) {
                    System.out.println(">>>> OFFLINE SAVE: record " + (n2 + 1) + " CRC failed");
                } else {
                    H h = k_0.a_a_H_a(byArray);
                    if (h != null) {
                        boolean bl2;
                        int n3 = yZ;
                        boolean bl3 = n2 > 0;
                        boolean bl4 = bl2 = bl3 || n3 != 22;
                        if (bl2 && k_0.i(h)) {
                            if (bl3) {
                                System.out.println(">>>> OFFLINE SAVE: recovered from snapshot " + n2);
                            } else if (n3 != 22) {
                                System.out.println(">>>> OFFLINE SAVE: migrated V" + n3 + " -> V22");
                            }
                        }
                        return h;
                    }
                }
            }
            ++n2;
        }
        System.out.println(">>>> OFFLINE SAVE: no valid RMS snapshot");
        return null;
    }

    private static H a_a_H_a(byte[] byArray) {
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            int n2 = dataInputStream.readInt();
            if (n2 != 1314017074 && n2 != 1314017075 && n2 != 1314017076 && n2 != 1314017077 && n2 != 1314017078 && n2 != 1314017079 && n2 != 1314017080 && n2 != 1314017081 && n2 != 1314017089 && n2 != 1314017090 && n2 != 1314017091 && n2 != 1314017092 && n2 != 1314017093 && n2 != 1314017094 && n2 != 1314017095 && n2 != 1314017096 && n2 != 1314017097 && n2 != 1314017098 && n2 != 1314017099 && n2 != 1314017100 && n2 != 1314017101) {
                H h = k_0.b(byArray);
                k_0.F(h);
                V.L(h);
                yZ = 1;
                return h;
            }
            H h = new H();
            h.r = dataInputStream.readUTF();
            h.aX = dataInputStream.readByte();
            h.xu = dataInputStream.readInt();
            h.vP = dataInputStream.readInt();
            h.cp = dataInputStream.readInt();
            h.cq = dataInputStream.readInt();
            h.bS = dataInputStream.readLong();
            h.xv = dataInputStream.readInt();
            h.xw = dataInputStream.readInt();
            h.bT = n2 >= 1314017076 ? dataInputStream.readLong() : (long)dataInputStream.readInt();
            h.bU = n2 >= 1314017078 ? dataInputStream.readLong() : (long)dataInputStream.readInt();
            h.xx = dataInputStream.readInt();
            h.xy = dataInputStream.readInt();
            h.xz = dataInputStream.readInt();
            if (n2 >= 1314017076) {
                h.xA = dataInputStream.readInt();
                h.xB = dataInputStream.readInt();
                h.xC = dataInputStream.readInt();
                h.vR = dataInputStream.readInt();
                h.xD = dataInputStream.readInt();
                h.xE = dataInputStream.readInt();
            }
            h.xF = dataInputStream.readInt();
            h.xG = dataInputStream.readInt();
            h.xH = dataInputStream.readInt();
            h.xI = dataInputStream.readInt();
            h.vO = dataInputStream.readInt();
            h.yf = dataInputStream.readInt();
            h.yg = dataInputStream.readInt();
            h.yh = dataInputStream.readInt();
            h.yi = dataInputStream.readInt();
            k_0.a(dataInputStream, h.cP);
            k_0.a(dataInputStream, h.cQ);
            if (n2 >= 1314017076) {
                k_0.a(dataInputStream, h.m);
            }
            h.yk = dataInputStream.readInt();
            h.an = dataInputStream.readShort();
            h.ao = dataInputStream.readShort();
            if (n2 >= 1314017077) {
                k_0.b(dataInputStream, h.d);
                if (n2 >= 1314017095) {
                    h.e = k_0.a(dataInputStream, 30, 80);
                    h.f = k_0.a(dataInputStream, 30, 100);
                } else {
                    k_0.b(dataInputStream, h.e);
                    k_0.b(dataInputStream, h.f);
                }
            } else {
                k_0.a(dataInputStream, h.d);
                k_0.a(dataInputStream, h.e);
                k_0.a(dataInputStream, h.f);
            }
            if (n2 >= 1314017079) {
                k_0.b(dataInputStream, h.g);
            }
            if (n2 >= 1314017075) {
                h.aY = dataInputStream.readByte();
                h.yp = dataInputStream.readInt();
                h.gM = dataInputStream.readBoolean();
                h.ch = dataInputStream.readLong();
                h.ci = dataInputStream.readLong();
            }
            if (n2 >= 1314017076) {
                k_0.a(dataInputStream, h.n);
                k_0.a(dataInputStream, h.k);
                h.yl = dataInputStream.readInt();
                h.ym = dataInputStream.readInt();
                h.yn = dataInputStream.readInt();
                h.yo = dataInputStream.readInt();
                k_0.a(dataInputStream, h.cS);
                k_0.a(dataInputStream, h.cT);
                k_0.a(dataInputStream, h.p);
                k_0.a(dataInputStream, h.cU);
            }
            if (n2 >= 1314017080) {
                h.gK = dataInputStream.readBoolean();
            }
            if (n2 >= 1314017081) {
                h.gL = dataInputStream.readBoolean();
            }
            if (n2 >= 1314017089) {
                int n3 = 0;
                while (n3 < h.y.length) {
                    h.y[n3] = dataInputStream.readByte();
                    ++n3;
                }
            }
            if (n2 >= 1314017090) {
                h.bX = dataInputStream.readLong();
                h.bY = dataInputStream.readLong();
                h.bZ = dataInputStream.readLong();
                h.ca = dataInputStream.readLong();
                h.cb = dataInputStream.readLong();
                h.cc = dataInputStream.readLong();
                h.cd = dataInputStream.readLong();
                h.ce = dataInputStream.readLong();
                h.cf = dataInputStream.readLong();
                h.cg = dataInputStream.readLong();
            }
            if (n2 >= 1314017091) {
                h.yj = dataInputStream.readInt();
                h.bV = dataInputStream.readLong();
                h.bW = dataInputStream.readLong();
            }
            if (n2 >= 1314017092) {
                k_0.a(dataInputStream, h.cR);
            }
            if (n2 >= 1314017093) {
                h.gN = dataInputStream.readBoolean();
                h.hQ = dataInputStream.readUTF();
                h.ba = dataInputStream.readByte();
                h.bb = dataInputStream.readByte();
                h.cj = dataInputStream.readLong();
                h.ck = dataInputStream.readLong();
                h.yq = dataInputStream.readInt();
                h.yr = dataInputStream.readInt();
                h.ys = dataInputStream.readInt();
                h.yt = dataInputStream.readInt();
                h.yu = dataInputStream.readInt();
                h.yv = dataInputStream.readInt();
                h.yw = dataInputStream.readInt();
                h.yx = dataInputStream.readInt();
                h.yy = dataInputStream.readInt();
                k_0.a(dataInputStream, h.cV);
                k_0.a(dataInputStream, h.cW);
                k_0.b(dataInputStream, h.b);
            }
            if (n2 >= 1314017094) {
                h.bc = dataInputStream.readByte();
                h.cm = dataInputStream.readLong();
            }
            if (n2 >= 1314017096) {
                h.aZ = dataInputStream.readByte();
                h.cl = dataInputStream.readLong();
            }
            if (n2 >= 1314017100) {
                k_0.a(dataInputStream, h.o);
            }
            if (n2 >= 1314017101) {
                k_0.b(dataInputStream, h.c);
            }
            k_0.F(h);
            KKRBDKB.readPlayerSave(h, dataInputStream);
            PowerLimit.readPlayerSave(h, dataInputStream);
            V.L(h);
            int n4 = n2 == 1314017101 ? 22 : (n2 == 1314017100 ? 21 : (n2 == 1314017099 ? 20 : (n2 == 1314017098 ? 19 : (n2 == 1314017097 ? 18 : (n2 == 1314017096 ? 17 : (n2 == 1314017095 ? 16 : (n2 == 1314017094 ? 15 : (n2 == 1314017093 ? 14 : (n2 == 1314017092 ? 13 : (n2 == 1314017091 ? 12 : (n2 == 1314017090 ? 11 : (n2 == 1314017089 ? 10 : (n2 == 1314017081 ? 9 : (n2 == 1314017080 ? 8 : (n2 == 1314017079 ? 7 : (n2 == 1314017078 ? 6 : (n2 == 1314017077 ? 5 : (n2 == 1314017076 ? 4 : (yZ = n2 == 1314017075 ? 3 : 2)))))))))))))))))));
            if (n2 == 1314017101) {
                System.out.println(">>>> OFFLINE SAVE: loaded V22");
            }
            return h;
        }
        catch (Exception exception) {
            System.out.println(">>>> OFFLINE SAVE: snapshot parse failed");
            return null;
        }
    }

    private static byte[] byte_arr_a(byte[] byArray) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(byArray.length + 8);
        byteArrayOutputStream.write(byArray);
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeInt(1129464625);
        dataOutputStream.writeInt(k_0.a(byArray, byArray.length));
        dataOutputStream.flush();
        return byteArrayOutputStream.toByteArray();
    }

    private static boolean t(byte[] byArray) {
        return byArray != null && byArray.length >= 8 && k_0.b(byArray, byArray.length - 8) == 1129464625;
    }

    private static boolean u(byte[] byArray) {
        if (byArray == null || byArray.length < 4) {
            return false;
        }
        int n2 = k_0.b(byArray, 0);
        return n2 == 1314017097 || n2 == 1314017098 || n2 == 1314017099 || n2 == 1314017100 || n2 == 1314017101;
    }

    private static boolean v(byte[] byArray) {
        if (!k_0.t(byArray)) {
            return false;
        }
        int n2 = byArray.length - 8;
        return k_0.b(byArray, byArray.length - 4) == k_0.a(byArray, n2);
    }

    private static boolean w(byte[] byArray) {
        return byArray != null && (!k_0.u(byArray) && !k_0.t(byArray) || k_0.v(byArray));
    }

    private static int a(byte[] byArray, int n2) {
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

    private static byte[] a(RecordStore recordStore, int n2) throws Exception {
        try {
            return recordStore.getRecord(n2);
        }
        catch (InvalidRecordIDException invalidRecordIDException) {
            return null;
        }
    }

    private static void a(RecordStore recordStore, int n2, byte[] byArray) throws Exception {
        block2: {
            try {
                recordStore.setRecord(n2, byArray, 0, byArray.length);
            }
            catch (InvalidRecordIDException invalidRecordIDException) {
                int n3 = recordStore.addRecord(byArray, 0, byArray.length);
                if (n3 == n2) break block2;
                throw new Exception("Unexpected RMS record id " + n3);
            }
        }
    }

    private static H b(byte[] byArray) throws Exception {
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
        H h = new H();
        h.r = dataInputStream.readUTF();
        h.aX = dataInputStream.readByte();
        h.xu = dataInputStream.readInt();
        h.vP = dataInputStream.readInt();
        h.cp = dataInputStream.readInt();
        h.cq = dataInputStream.readInt();
        h.bS = dataInputStream.readInt();
        h.xv = dataInputStream.readInt();
        h.xw = dataInputStream.readInt();
        h.bT = dataInputStream.readInt();
        h.bU = dataInputStream.readInt();
        h.xx = dataInputStream.readInt();
        h.xy = dataInputStream.readInt();
        h.xz = dataInputStream.readInt();
        h.xF = dataInputStream.readInt();
        h.xG = dataInputStream.readInt();
        h.xH = dataInputStream.readInt();
        h.xI = dataInputStream.readInt();
        h.yk = dataInputStream.readInt();
        h.an = dataInputStream.readShort();
        h.ao = dataInputStream.readShort();
        k_0.a(dataInputStream, h.d);
        k_0.a(dataInputStream, h.e);
        k_0.a(dataInputStream, h.f);
        return h;
    }

    private static void a(DataOutputStream dataOutputStream, w_0[] w_0Array) throws Exception {
        dataOutputStream.writeShort(w_0Array.length);
        int n2 = 0;
        while (n2 < w_0Array.length) {
            w_0 w_02 = w_0Array[n2];
            if (w_02 == null) {
                w_02 = w_0.a();
            }
            w_02.fU();
            dataOutputStream.writeInt(w_02.cG);
            dataOutputStream.writeInt(w_02.xh);
            dataOutputStream.writeByte(w_02.xk);
            int n3 = 0;
            while (n3 < w_02.xk) {
                dataOutputStream.writeInt(w_02.cE[n3]);
                dataOutputStream.writeInt(w_02.cF[n3]);
                ++n3;
            }
            ++n2;
        }
    }

    private static void a(DataInputStream dataInputStream, w_0[] w_0Array) throws Exception {
        int n2 = dataInputStream.readUnsignedShort();
        int n3 = 0;
        while (n3 < w_0Array.length) {
            w_0Array[n3] = w_0.a();
            ++n3;
        }
        n3 = 0;
        while (n3 < n2) {
            w_0 w_02 = new w_0();
            w_02.cG = dataInputStream.readInt();
            w_02.xh = dataInputStream.readInt();
            w_02.xi = dataInputStream.readInt();
            w_02.xj = dataInputStream.readInt();
            w_02.fU();
            if (n3 < w_0Array.length) {
                w_0Array[n3] = w_02;
            }
            ++n3;
        }
    }

    private static void b(DataInputStream dataInputStream, w_0[] w_0Array) throws Exception {
        int n2 = dataInputStream.readUnsignedShort();
        int n3 = 0;
        while (n3 < w_0Array.length) {
            w_0Array[n3] = w_0.a();
            ++n3;
        }
        n3 = 0;
        while (n3 < n2) {
            w_0 w_02 = new w_0();
            w_02.cG = dataInputStream.readInt();
            w_02.xh = dataInputStream.readInt();
            int n4 = dataInputStream.readUnsignedByte();
            int n5 = 0;
            while (n5 < n4) {
                int n6 = dataInputStream.readInt();
                int n7 = dataInputStream.readInt();
                if (n5 < 32) {
                    w_02.v(n6, n7);
                }
                ++n5;
            }
            if (n3 < w_0Array.length) {
                w_0Array[n3] = w_02;
            }
            ++n3;
        }
    }

    private static w_0[] a(DataInputStream dataInputStream, int n2, int n3) throws Exception {
        int n4 = dataInputStream.readUnsignedShort();
        int n5 = n4 < n2 ? n2 : (n4 > n3 ? n3 : n4);
        w_0[] w_0Array = new w_0[n5];
        int n6 = 0;
        while (n6 < n5) {
            w_0Array[n6] = w_0.a();
            ++n6;
        }
        n6 = 0;
        while (n6 < n4) {
            w_0 w_02 = new w_0();
            w_02.cG = dataInputStream.readInt();
            w_02.xh = dataInputStream.readInt();
            int n7 = dataInputStream.readUnsignedByte();
            int n8 = 0;
            while (n8 < n7) {
                int n9 = dataInputStream.readInt();
                int n10 = dataInputStream.readInt();
                if (n8 < 32) {
                    w_02.v(n9, n10);
                }
                ++n8;
            }
            if (n6 < n5) {
                w_0Array[n6] = w_02;
            }
            ++n6;
        }
        return w_0Array;
    }

    private static void a(DataOutputStream dataOutputStream, int[] nArray) throws Exception {
        dataOutputStream.writeShort(nArray.length);
        int n2 = 0;
        while (n2 < nArray.length) {
            dataOutputStream.writeInt(nArray[n2]);
            ++n2;
        }
    }

    private static void a(DataInputStream dataInputStream, int[] nArray) throws Exception {
        int n2 = dataInputStream.readUnsignedShort();
        int n3 = 0;
        while (n3 < nArray.length) {
            nArray[n3] = 0;
            ++n3;
        }
        n3 = 0;
        while (n3 < n2) {
            int n4 = dataInputStream.readInt();
            if (n3 < nArray.length) {
                nArray[n3] = n4;
            }
            ++n3;
        }
    }

    private static void a(DataOutputStream dataOutputStream, long[] lArray) throws Exception {
        dataOutputStream.writeShort(lArray.length);
        int n2 = 0;
        while (n2 < lArray.length) {
            dataOutputStream.writeLong(lArray[n2]);
            ++n2;
        }
    }

    private static void a(DataInputStream dataInputStream, long[] lArray) throws Exception {
        int n2 = dataInputStream.readUnsignedShort();
        int n3 = 0;
        while (n3 < lArray.length) {
            lArray[n3] = 0L;
            ++n3;
        }
        n3 = 0;
        while (n3 < n2) {
            long l2 = dataInputStream.readLong();
            if (n3 < lArray.length) {
                lArray[n3] = l2;
            }
            ++n3;
        }
    }

    private static void a(DataOutputStream dataOutputStream, boolean[] blArray) throws Exception {
        dataOutputStream.writeShort(blArray.length);
        int n2 = 0;
        while (n2 < blArray.length) {
            dataOutputStream.writeBoolean(blArray[n2]);
            ++n2;
        }
    }

    private static void a(DataInputStream dataInputStream, boolean[] blArray) throws Exception {
        int n2 = dataInputStream.readUnsignedShort();
        int n3 = 0;
        while (n3 < blArray.length) {
            blArray[n3] = false;
            ++n3;
        }
        n3 = 0;
        while (n3 < n2) {
            boolean bl2 = dataInputStream.readBoolean();
            if (n3 < blArray.length) {
                blArray[n3] = bl2;
            }
            ++n3;
        }
    }

    private static void F(H h) {
        if (h == null) {
            return;
        }
        if (h.xH <= 0) {
            int n2 = h.xH = h.xx > 0 ? h.xx : 1;
        }
        if (h.xI <= 0) {
            int n3 = h.xI = h.xy > 0 ? h.xy : 1;
        }
        if (h.xF <= 0) {
            h.xF = h.xH;
        }
        if (h.xG <= 0) {
            h.xG = h.xI;
        }
        if (h.xC < 5) {
            h.xC = 5;
        }
        if (h.vR <= 0) {
            h.vR = h.xz;
        }
        if (h.hQ == null || h.hQ.length() == 0) {
            h.hQ = "\u0110\u1ec7 t\u1eed";
        } else if (h.hQ.charAt(0) == '$') {
            h.hQ = h.hQ.substring(1);
        }
        if (h.gN) {
            if (!NewDisciple.validateType(h) && h.aZ != 1) {
                h.aZ = 0;
            }
            if (h.aZ == 1 && (h.hQ == null || "\u0110\u1ec7 t\u1eed".equals(h.hQ))) {
                h.hQ = "Mab\u01b0";
            }
            if (h.cj < 1L) {
                h.cj = 2000L;
            }
            if (h.yq < 1) {
                h.yq = 800;
            }
            if (h.yr < 1) {
                h.yr = 800;
            }
            if (h.ys < 1) {
                h.ys = 20;
            }
            if (h.yv < 1) {
                h.yv = h.yq;
            }
            if (h.yw < 1) {
                h.yw = h.yr;
            }
            if (h.yy < 1) {
                h.yy = 1000;
            }
            if (h.yx < 1) {
                h.yx = h.yy;
            }
        }
        if (h.cl < 0L) {
            h.cl = 0L;
        }
        if (!h.gN) {
            h.bc = 0;
            h.cm = 0L;
        }
        if (h.bc != 4 && h.bc != 6 && h.bc != 8 && h.bc != 9) {
            h.bc = 0;
            h.cm = 0L;
        }
        if (h.bc == 4 && h.cm <= ServerGameClock.nowMillis()) {
            h.bc = 0;
            h.cm = 0L;
            if (h.gN) {
                h.bb = 1;
            }
        }
        boolean bl2 = false;
        int n4 = 0;
        while (n4 < h.cP.length) {
            if (h.cQ[n4] > 0) {
                bl2 = true;
                break;
            }
            ++n4;
        }
        if (!bl2) {
            n4 = 0;
            while (n4 < h.cP.length) {
                h.cP[n4] = -1;
                h.cQ[n4] = 0;
                h.m[n4] = 0L;
                h.cR[n4] = 0;
                ++n4;
            }
            h.cP[0] = h.aX == 0 ? 0 : (h.aX == 1 ? 14 : 28);
            h.cQ[0] = 1;
            h.yi = h.cP[0];
        }
    }
}


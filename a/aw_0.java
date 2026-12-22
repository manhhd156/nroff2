/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.a.a_0;
import a.aC;
import a.aI;
import a.av_0;
import a.bI;
import a.y;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/*
 * Renamed from a.aW
 */
public final class aw_0
implements bI {
    private static aw_0 var_a_aw_0_c;
    private static aw_0 d;
    private DataOutputStream var_java_io_DataOutputStream_b;
    public DataInputStream var_java_io_DataInputStream_b;
    public aI var_a_aI_a;
    public boolean eW = true;
    private aC var_a_aC_a;
    public boolean eX;
    public boolean eY;
    private final y var_a_y_a = new y(this);
    private Thread var_java_lang_Thread_a;
    public Thread var_java_lang_Thread_b;
    public Thread var_java_lang_Thread_c;
    public int pq;
    public int pr;
    boolean eZ;
    public byte[] l = null;
    private byte ax;
    private byte ay;
    long aC;
    public String hd = "";
    private long aD = 0L;
    public static boolean fa;
    private static int ps;

    static {
        var_a_aw_0_c = new aw_0();
        d = new aw_0();
    }

    public static aw_0 a() {
        return var_a_aw_0_c;
    }

    public static aw_0 b() {
        return d;
    }

    public final void dF() {
        y.a(this.var_a_y_a).removeAllElements();
    }

    public final boolean P() {
        return true;
    }

    public final void a(aI aI2) {
        this.var_a_aI_a = aI2;
    }

    public final void c(String string, int n2) {
        System.out.println(">> OFFLINE: connect bypassed");
        this.eX = true;
        this.eY = false;
        this.eZ = false;
        this.var_a_aC_a = null;
    }

    public final void q(av_0 av_02) {
        a_0.s(av_02);
        if (av_02 != null) {
            av_02.dk();
        }
    }

    private synchronized void r(av_0 av_02) {
        System.out.println("DO SEND MSG: " + av_02.as);
        byte[] byArray = av_02.byte_arr_a();
        try {
            int n2;
            if (this.eZ) {
                n2 = this.a(av_02.as);
                this.var_java_io_DataOutputStream_b.writeByte(n2);
            } else {
                this.var_java_io_DataOutputStream_b.writeByte(av_02.as);
            }
            if (byArray != null) {
                int n3;
                n2 = byArray.length;
                if (this.eZ) {
                    n3 = this.a((byte)(n2 >> 8));
                    this.var_java_io_DataOutputStream_b.writeByte(n3);
                    byte by2 = this.a((byte)n2);
                    this.var_java_io_DataOutputStream_b.writeByte(by2);
                } else {
                    this.var_java_io_DataOutputStream_b.writeShort(n2);
                }
                if (this.eZ) {
                    n3 = 0;
                    while (n3 < byArray.length) {
                        byArray[n3] = this.a(byArray[n3]);
                        ++n3;
                    }
                }
                this.var_java_io_DataOutputStream_b.write(byArray);
                this.pq += 5 + byArray.length;
            } else {
                this.var_java_io_DataOutputStream_b.writeShort(0);
                this.pq += 5;
            }
            this.var_java_io_DataOutputStream_b.flush();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    private byte a(byte by2) {
        byte by3 = this.ay;
        this.ay = (byte)(by3 + 1);
        by2 = (byte)(this.l[by3] & 0xFF ^ by2 & 0xFF);
        if (this.ay >= this.l.length) {
            this.ay = (byte)(this.ay % this.l.length);
        }
        return by2;
    }

    public final void dG() {
        System.out.println("OFFLINE: disconnect ignored");
    }

    private void dH() {
        System.out.println("### OFFLINE M633 ignored");
        this.eX = true;
        this.eY = false;
    }

    static aC a_aC_a(aw_0 aw_02) {
        return aw_02.var_a_aC_a;
    }

    static void a(aw_0 aw_02, aC aC2) {
        aw_02.var_a_aC_a = aC2;
    }

    static void a(aw_0 aw_02, DataOutputStream dataOutputStream) {
        aw_02.var_java_io_DataOutputStream_b = dataOutputStream;
    }

    static y a_y_a(aw_0 aw_02) {
        return aw_02.var_a_y_a;
    }

    static void a(aw_0 aw_02, av_0 av_02) {
        aw_02.r(av_02);
    }

    static void void_a(aw_0 aw_02) {
        aw_02.dH();
    }

    static byte a(aw_0 aw_02, byte by2) {
        byte by3 = aw_02.ax;
        aw_02.ax = (byte)(by3 + 1);
        by2 = (byte)(aw_02.l[by3] & 0xFF ^ by2 & 0xFF);
        if (aw_02.ax >= aw_02.l.length) {
            aw_02.ax = (byte)(aw_02.ax % aw_02.l.length);
        }
        return by2;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package a;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/*
 * Renamed from a.av
 */
public final class av_0 {
    public byte as;
    private ByteArrayOutputStream var_java_io_ByteArrayOutputStream_a = null;
    private DataOutputStream var_java_io_DataOutputStream_a = null;
    private ByteArrayInputStream var_java_io_ByteArrayInputStream_a = null;
    private DataInputStream var_java_io_DataInputStream_a = null;

    public av_0() {
    }

    public av_0(byte by2) {
        this.as = by2;
        this.var_java_io_ByteArrayOutputStream_a = new ByteArrayOutputStream(1024);
        this.var_java_io_DataOutputStream_a = new DataOutputStream(this.var_java_io_ByteArrayOutputStream_a);
    }

    public av_0(byte by2, byte[] byArray) {
        this.as = by2;
        this.var_java_io_ByteArrayInputStream_a = new ByteArrayInputStream(byArray);
        this.var_java_io_DataInputStream_a = new DataInputStream(this.var_java_io_ByteArrayInputStream_a);
    }

    public final byte[] byte_arr_a() {
        return this.var_java_io_ByteArrayOutputStream_a.toByteArray();
    }

    public final int t() throws IOException {
        return this.var_java_io_DataInputStream_a.readInt();
    }

    public final DataInputStream java_io_DataInputStream_a() {
        return this.var_java_io_DataInputStream_a;
    }

    public final DataOutputStream java_io_DataOutputStream_a() {
        return this.var_java_io_DataOutputStream_a;
    }

    public final void dk() {
        try {
            if (this.var_java_io_DataInputStream_a != null) {
                this.var_java_io_DataInputStream_a.close();
            }
            if (this.var_java_io_DataOutputStream_a != null) {
                this.var_java_io_DataOutputStream_a.close();
                return;
            }
        }
        catch (IOException iOException) {}
    }
}


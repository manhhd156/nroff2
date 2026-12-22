/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.ai_0;
import a.aw;
import a.bp_0;
import a.by;
import a.i_0;
import a.q_0;
import a.u_0;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import javax.microedition.lcdui.Image;

/*
 * Renamed from a.bq
 */
public final class bq_0 {
    public Image bW;
    private aw[] var_a_aw_arr_a;
    private by[] var_a_by_arr_a;
    public short[] q;
    public short[][] e = new short[16][];
    public int sf;
    public int sg = 0;
    public int sh;
    public int si;

    public final void u(String string) {
        try {
            InputStream inputStream = i_0.a(string);
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.d(dataInputStream);
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void v(String string) {
        try {
            InputStream inputStream = i_0.a(string);
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.c(dataInputStream);
        }
        catch (Exception exception) {
            return;
        }
    }

    private void c(DataInputStream dataInputStream) {
        short s = 0;
        short s2 = 0;
        int n2 = 0;
        int n3 = 0;
        try {
            int n4 = dataInputStream.readByte();
            this.var_a_aw_arr_a = new aw[n4];
            int n5 = 0;
            while (n5 < n4) {
                this.var_a_aw_arr_a[n5] = new aw();
                this.var_a_aw_arr_a[n5].no = dataInputStream.readByte();
                this.var_a_aw_arr_a[n5].np = (short)dataInputStream.readUnsignedByte();
                this.var_a_aw_arr_a[n5].nq = (short)dataInputStream.readUnsignedByte();
                this.var_a_aw_arr_a[n5].nr = (short)dataInputStream.readUnsignedByte();
                this.var_a_aw_arr_a[n5].ns = (short)dataInputStream.readUnsignedByte();
                ++n5;
            }
            n5 = dataInputStream.readShort();
            this.var_a_by_arr_a = new by[n5];
            int n6 = 0;
            while (n6 < this.var_a_by_arr_a.length) {
                this.var_a_by_arr_a[n6] = new by();
                int n7 = dataInputStream.readByte();
                this.var_a_by_arr_a[n6].r = new short[n7];
                this.var_a_by_arr_a[n6].var_short_arr_s = new short[n7];
                this.var_a_by_arr_a[n6].var_byte_arr_s = new byte[n7];
                int n8 = 0;
                while (n8 < n7) {
                    this.var_a_by_arr_a[n6].r[n8] = dataInputStream.readShort();
                    this.var_a_by_arr_a[n6].var_short_arr_s[n8] = dataInputStream.readShort();
                    this.var_a_by_arr_a[n6].var_byte_arr_s[n8] = dataInputStream.readByte();
                    if (n6 == 0) {
                        if (s > this.var_a_by_arr_a[n6].r[n8]) {
                            s = this.var_a_by_arr_a[n6].r[n8];
                        }
                        if (s2 > this.var_a_by_arr_a[n6].var_short_arr_s[n8]) {
                            s2 = this.var_a_by_arr_a[n6].var_short_arr_s[n8];
                        }
                        if (n2 < this.var_a_by_arr_a[n6].r[n8] + this.var_a_aw_arr_a[this.var_a_by_arr_a[n6].var_byte_arr_s[n8]].nr) {
                            n2 = this.var_a_by_arr_a[n6].r[n8] + this.var_a_aw_arr_a[this.var_a_by_arr_a[n6].var_byte_arr_s[n8]].nr;
                        }
                        if (n3 < this.var_a_by_arr_a[n6].var_short_arr_s[n8] + this.var_a_aw_arr_a[this.var_a_by_arr_a[n6].var_byte_arr_s[n8]].ns) {
                            n3 = this.var_a_by_arr_a[n6].var_short_arr_s[n8] + this.var_a_aw_arr_a[this.var_a_by_arr_a[n6].var_byte_arr_s[n8]].ns;
                        }
                        this.sh = n2 - s;
                        this.si = n3 - s2;
                    }
                    ++n8;
                }
                ++n6;
            }
            this.q = new short[dataInputStream.readShort()];
            n6 = 0;
            while (n6 < this.q.length) {
                this.q[n6] = dataInputStream.readShort();
                ++n6;
            }
        }
        catch (Exception exception) {}
    }

    private void d(DataInputStream dataInputStream) {
        short s = 0;
        short s2 = 0;
        int n2 = 0;
        int n3 = 0;
        try {
            int n4;
            int n5 = dataInputStream.readByte();
            u_0.c("small num= " + n5);
            this.var_a_aw_arr_a = new aw[n5];
            int n6 = 0;
            while (n6 < n5) {
                this.var_a_aw_arr_a[n6] = new aw();
                this.var_a_aw_arr_a[n6].no = dataInputStream.readByte();
                this.var_a_aw_arr_a[n6].np = (short)dataInputStream.readUnsignedByte();
                this.var_a_aw_arr_a[n6].nq = (short)dataInputStream.readUnsignedByte();
                this.var_a_aw_arr_a[n6].nr = (short)dataInputStream.readUnsignedByte();
                this.var_a_aw_arr_a[n6].ns = (short)dataInputStream.readUnsignedByte();
                ++n6;
            }
            n6 = dataInputStream.readShort();
            this.var_a_by_arr_a = new by[n6];
            int n7 = 0;
            while (n7 < n6) {
                this.var_a_by_arr_a[n7] = new by();
                int n8 = dataInputStream.readByte();
                this.var_a_by_arr_a[n7].r = new short[n8];
                this.var_a_by_arr_a[n7].var_short_arr_s = new short[n8];
                this.var_a_by_arr_a[n7].var_byte_arr_s = new byte[n8];
                n4 = 0;
                while (n4 < n8) {
                    this.var_a_by_arr_a[n7].r[n4] = dataInputStream.readShort();
                    this.var_a_by_arr_a[n7].var_short_arr_s[n4] = dataInputStream.readShort();
                    this.var_a_by_arr_a[n7].var_byte_arr_s[n4] = dataInputStream.readByte();
                    if (n7 == 0) {
                        if (s > this.var_a_by_arr_a[n7].r[n4]) {
                            s = this.var_a_by_arr_a[n7].r[n4];
                        }
                        if (s2 > this.var_a_by_arr_a[n7].var_short_arr_s[n4]) {
                            s2 = this.var_a_by_arr_a[n7].var_short_arr_s[n4];
                        }
                        if (n2 < this.var_a_by_arr_a[n7].r[n4] + this.var_a_aw_arr_a[this.var_a_by_arr_a[n7].var_byte_arr_s[n4]].nr) {
                            n2 = this.var_a_by_arr_a[n7].r[n4] + this.var_a_aw_arr_a[this.var_a_by_arr_a[n7].var_byte_arr_s[n4]].nr;
                        }
                        if (n3 < this.var_a_by_arr_a[n7].var_short_arr_s[n4] + this.var_a_aw_arr_a[this.var_a_by_arr_a[n7].var_byte_arr_s[n4]].ns) {
                            n3 = this.var_a_by_arr_a[n7].var_short_arr_s[n4] + this.var_a_aw_arr_a[this.var_a_by_arr_a[n7].var_byte_arr_s[n4]].ns;
                        }
                        this.sh = n2 - s;
                        this.si = n3 - s2;
                    }
                    ++n4;
                }
                ++n7;
            }
            n5 = dataInputStream.readShort();
            this.q = new short[n5];
            if (this.sf >= 201) {
                short[] sArray = new short[n5];
                s = 0;
                String string = "";
                n4 = 0;
                int n9 = 0;
                while (n9 < n5) {
                    n6 = dataInputStream.readShort();
                    string = String.valueOf(string) + n6 + ",";
                    this.q[n9] = n6;
                    if (n6 + 500 >= 500) {
                        sArray[s++] = n6;
                        n4 = 1;
                    } else {
                        short s3 = (short)u_0.j(n6 + 500);
                        this.e[s3] = new short[s];
                        System.arraycopy(sArray, 0, this.e[s3], 0, s);
                        s = 0;
                    }
                    ++n9;
                }
                if (n4 == 0) {
                    this.e[0] = new short[s];
                    System.arraycopy(sArray, 0, this.e[0], 0, s);
                } else {
                    n9 = 0;
                    while (n9 < 16) {
                        if (this.e[n9] == null) {
                            this.e[n9] = this.e[2];
                        }
                        ++n9;
                    }
                }
            } else {
                n7 = 0;
                while (n7 < n5) {
                    this.q[n7] = dataInputStream.readShort();
                    ++n7;
                }
            }
        }
        catch (Exception exception) {}
    }

    public final void a(byte[] byArray, byte by2) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        this.a(dataInputStream, by2);
    }

    public final void f(byte[] byArray) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        this.d(dataInputStream);
    }

    public final void c(q_0 q_02, int n2, int n3, int n4, int n5, int n6) {
        if (this.var_a_by_arr_a != null && this.var_a_by_arr_a.length != 0) {
            by by2 = this.var_a_by_arr_a[n2];
            int n7 = 0;
            while (n7 < by2.r.length) {
                aw aw2;
                block13: {
                    byte by3 = by2.var_byte_arr_s[n7];
                    bq_0 bq_02 = this;
                    int n8 = 0;
                    while (n8 < bq_02.var_a_aw_arr_a.length) {
                        if (bq_02.var_a_aw_arr_a[n8].no == by3) {
                            aw2 = bq_02.var_a_aw_arr_a[n8];
                            break block13;
                        }
                        ++n8;
                    }
                    aw2 = null;
                }
                aw aw3 = aw2;
                try {
                    if (n5 == -1) {
                        q_02.a(this.bW, aw3.np, aw3.nq, aw3.nr, aw3.ns, 0, n3 + by2.r[n7], n4 + by2.var_short_arr_s[n7], 0);
                    } else if (n5 == 0) {
                        q_02.a(this.bW, aw3.np, aw3.nq, aw3.nr, aw3.ns, 0, n3 + by2.r[n7], n4 + by2.var_short_arr_s[n7] - (n6 < 4 && n6 > 0 ? ai_0.ko : 0), 0);
                    } else if (n5 == 1) {
                        q_02.a(this.bW, aw3.np, aw3.nq, aw3.nr, aw3.ns, 2, n3 - by2.r[n7], n4 + by2.var_short_arr_s[n7] - (n6 < 4 && n6 > 0 ? ai_0.ko : 0), bp_0.sa);
                    } else if (n5 == 2) {
                        q_02.a(this.bW, aw3.np, aw3.nq, aw3.nr, aw3.ns, 7, n3 - by2.r[n7], n4 + by2.var_short_arr_s[n7] - (n6 < 4 && n6 > 0 ? ai_0.ko : 0), bp_0.se);
                    }
                }
                catch (Exception exception) {}
                ++n7;
            }
        }
    }

    private void a(DataInputStream dataInputStream, byte by2) {
        short s = 0;
        short s2 = 0;
        int n2 = 0;
        int n3 = 0;
        try {
            int n4 = dataInputStream.readByte();
            this.var_a_aw_arr_a = new aw[n4];
            int n5 = 0;
            while (n5 < n4) {
                this.var_a_aw_arr_a[n5] = new aw();
                this.var_a_aw_arr_a[n5].no = dataInputStream.readByte();
                if (by2 == 1) {
                    this.var_a_aw_arr_a[n5].np = (short)dataInputStream.readUnsignedByte();
                    this.var_a_aw_arr_a[n5].nq = (short)dataInputStream.readUnsignedByte();
                } else {
                    this.var_a_aw_arr_a[n5].np = dataInputStream.readShort();
                    this.var_a_aw_arr_a[n5].nq = dataInputStream.readShort();
                }
                this.var_a_aw_arr_a[n5].nr = (short)dataInputStream.readUnsignedByte();
                this.var_a_aw_arr_a[n5].ns = (short)dataInputStream.readUnsignedByte();
                ++n5;
            }
            n5 = dataInputStream.readShort();
            this.var_a_by_arr_a = new by[n5];
            int n6 = 0;
            while (n6 < this.var_a_by_arr_a.length) {
                this.var_a_by_arr_a[n6] = new by();
                n4 = dataInputStream.readByte();
                this.var_a_by_arr_a[n6].r = new short[n4];
                this.var_a_by_arr_a[n6].var_short_arr_s = new short[n4];
                this.var_a_by_arr_a[n6].var_byte_arr_s = new byte[n4];
                int n7 = 0;
                while (n7 < n4) {
                    this.var_a_by_arr_a[n6].r[n7] = dataInputStream.readShort();
                    this.var_a_by_arr_a[n6].var_short_arr_s[n7] = dataInputStream.readShort();
                    this.var_a_by_arr_a[n6].var_byte_arr_s[n7] = dataInputStream.readByte();
                    if (n6 == 0) {
                        if (s > this.var_a_by_arr_a[n6].r[n7]) {
                            s = this.var_a_by_arr_a[n6].r[n7];
                        }
                        if (s2 > this.var_a_by_arr_a[n6].var_short_arr_s[n7]) {
                            s2 = this.var_a_by_arr_a[n6].var_short_arr_s[n7];
                        }
                        if (n2 < this.var_a_by_arr_a[n6].r[n7] + this.var_a_aw_arr_a[this.var_a_by_arr_a[n6].var_byte_arr_s[n7]].nr) {
                            n2 = this.var_a_by_arr_a[n6].r[n7] + this.var_a_aw_arr_a[this.var_a_by_arr_a[n6].var_byte_arr_s[n7]].nr;
                        }
                        if (n3 < this.var_a_by_arr_a[n6].var_short_arr_s[n7] + this.var_a_aw_arr_a[this.var_a_by_arr_a[n6].var_byte_arr_s[n7]].ns) {
                            n3 = this.var_a_by_arr_a[n6].var_short_arr_s[n7] + this.var_a_aw_arr_a[this.var_a_by_arr_a[n6].var_byte_arr_s[n7]].ns;
                        }
                        this.sh = n2 - s;
                        this.si = n3 - s2;
                    }
                    ++n7;
                }
                ++n6;
            }
            this.q = new short[dataInputStream.readShort()];
            n6 = 0;
            while (n6 < this.q.length) {
                this.q[n6] = dataInputStream.readShort();
                ++n6;
            }
        }
        catch (Exception exception) {}
    }
}


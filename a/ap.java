/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.ai_0;
import a.av_0;
import a.aw_0;
import java.io.IOException;
import main.GameMidlet;
import patch.ServerGameClock;

final class ap
implements Runnable {
    private aw_0 b;

    ap(aw_0 aw_02) {
        this.b = aw_02;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void run() {
        block24: {
            while (true) {
                block27: {
                    block23: {
                        try lbl-1000:
                        // 3 sources

                        {
                            while (this.b.P()) {
                                block25: {
                                    var1_1 = this;
                                    var2_3 = this.b.var_java_io_DataInputStream_b.readByte();
                                    if (this.b.eZ) {
                                        var2_3 = aw_0.a(this.b, var2_3);
                                    }
                                    if (var2_3 == -32 || var2_3 == -66 || var2_3 == 11 || var2_3 == -67 || var2_3 == -74 || var2_3 == -87 || var2_3 == 66) break block25;
                                    if (this.b.eZ) {
                                        var5_7 = this.b.var_java_io_DataInputStream_b.readByte();
                                        var6_11 = this.b.var_java_io_DataInputStream_b.readByte();
                                        var4_6 = (aw_0.a(this.b, var5_7) & 255) << 8 | aw_0.a(this.b, (byte)var6_11) & 255;
                                    } else {
                                        var4_6 = this.b.var_java_io_DataInputStream_b.readUnsignedShort();
                                    }
                                    var5_8 = new byte[var4_6];
                                    var6_11 = 0;
                                    var7_12 = 0;
                                    if (true) ** GOTO lbl49
                                }
                                var1_1 = this;
                                var4_6 = aw_0.a(this.b, this.b.var_java_io_DataInputStream_b.readByte()) + 128;
                                var5_9 = aw_0.a(this.b, this.b.var_java_io_DataInputStream_b.readByte()) + 128;
                                var6_11 = ((aw_0.a(this.b, this.b.var_java_io_DataInputStream_b.readByte()) + 128 << 8) + var5_9 << 8) + var4_6;
                                var7_13 = new byte[var6_11];
                                var8_16 = 0;
                                var9_17 = 0;
                                while (true) {
                                    block26: {
                                        if (var8_16 != -1 && var9_17 < var6_11) break block26;
                                        if (!var1_1.b.eZ) break block23;
                                        var10_20 = 0;
                                        if (true) ** GOTO lbl73
                                    }
                                    var8_16 = var1_1.b.var_java_io_DataInputStream_b.read(var7_13, var9_17, var6_11 - var9_17);
                                    if (var8_16 <= 0) continue;
                                    var1_1.b.pr += (var9_17 += var8_16) + 5;
                                    var10_19 = aw_0.a().pr + aw_0.a().pq;
                                    var1_1.b.hd = String.valueOf(var10_19 / 1024) + "." + var10_19 % 1024 / 102 + "Kb";
                                }
                            }
                            break block24;
                        }
                        catch (Exception var1_2) {
                            System.out.println("### TheXiao147 recv-loop EXIT with " + var1_2);
                            var1_2.printStackTrace();
                            break block24;
                        }
                        do {
                            if ((var6_11 = var1_1.b.var_java_io_DataInputStream_b.read(var5_8, var7_12, var4_6 - var7_12)) <= 0) continue;
                            var1_1.b.pr += (var7_12 += var6_11) + 5;
                            var8_14 = aw_0.a().pr + aw_0.a().pq;
                            var1_1.b.hd = String.valueOf(var8_14 / 1024) + "." + var8_14 % 1024 / 102 + "Kb";
lbl49:
                            // 3 sources

                        } while (var6_11 != -1 && var7_12 < var4_6);
                        if (var1_1.b.eZ) {
                            var8_14 = 0;
                            while (var8_14 < var5_8.length) {
                                var5_8[var8_14] = aw_0.a(var1_1.b, var5_8[var8_14]);
                                ++var8_14;
                            }
                        }
                        var3_4 = new av_0(var2_3, var5_8);
                        if (var2_3 == -30) {
                            var8_15 = new StringBuffer();
                            var9_17 = 0;
                            while (var9_17 < var5_8.length) {
                                var10_18 = Integer.toHexString(var5_8[var9_17] & 255);
                                if (var10_18.length() < 2) {
                                    var10_18 = "0" + var10_18;
                                }
                                var8_15.append(var10_18).append(" ");
                                ++var9_17;
                            }
                            System.out.println("DUP-30 len=" + var5_8.length + " [" + var8_15.toString() + "]");
                        }
                        break block27;
                        do {
                            var7_13[var10_20] = aw_0.a(var1_1.b, var7_13[var10_20]);
                            ++var10_20;
lbl73:
                            // 2 sources

                        } while (var10_20 < var7_13.length);
                    }
                    var3_4 = new av_0(var2_3, var7_13);
                }
                var4_5 = var3_4;
                if (var3_4 == null) {
                    System.out.println("### TheXiao147 BREAK: var10000 is null");
                    break block24;
                }
                try {
                    block28: {
                        if (var4_5.as != -27) break block28;
                        this.p(var4_5);
                        ** GOTO lbl-1000
                    }
                    this.b.var_a_aI_a.b(var4_5);
                }
                catch (Exception var5_10) {
                    var5_10.printStackTrace();
                    break;
                }
            }
            ** GOTO lbl-1000
        }
        if (this.b.eX) {
            if (this.b.var_a_aI_a != null) {
                if (ServerGameClock.nowMillis() - this.b.aC > 500L) {
                    this.b.var_a_aI_a.f(this.b.eW);
                } else {
                    this.b.var_a_aI_a.e(this.b.eW);
                }
            }
            if (aw_0.a_aC_a(this.b) != null) {
                aw_0.void_a(this.b);
            }
        }
    }

    private void p(av_0 av_02) throws IOException {
        int n2 = av_02.java_io_DataInputStream_a().readByte();
        this.b.l = new byte[n2];
        int n3 = 0;
        while (n3 < n2) {
            this.b.l[n3] = av_02.java_io_DataInputStream_a().readByte();
            ++n3;
        }
        n3 = 0;
        while (n3 < this.b.l.length - 1) {
            this.b.l[n3 + 1] = (byte)(this.b.l[n3 + 1] ^ this.b.l[n3]);
            ++n3;
        }
        this.b.eZ = true;
        GameMidlet.var_java_lang_String_b = av_02.java_io_DataInputStream_a().readUTF();
        GameMidlet.var_int_b = av_02.java_io_DataInputStream_a().readInt();
        GameMidlet.var_boolean_b = av_02.java_io_DataInputStream_a().readByte() != 0;
        System.out.println("====> getKey " + this.b.eZ + " co nect 2 is " + GameMidlet.var_boolean_b);
        if (this.b.eW && GameMidlet.var_boolean_b) {
            ai_0.ct();
        }
    }
}


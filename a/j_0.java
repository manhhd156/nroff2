/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.ai_0;
import a.am;
import a.av_0;
import a.br;
import a.c_0;
import a.h_0;
import a.m;
import a.q_0;
import java.io.IOException;
import patch.ServerGameClock;

/*
 * Renamed from a.j
 */
public class j_0 {
    int cl;
    int cm;
    int cn;
    int co;
    int cp;
    int cq;
    int cr;
    int bV;
    int ay;
    int cs;
    float b;
    long o;
    long A;
    boolean aB;
    int[] r;
    int[] s;

    public j_0(int n2, int n3, int n4, int n5, int n6) {
        this.ay = 0;
        this.cs = 0xFF0000;
        this.o = 0L;
        this.A = 150L;
        this.aB = true;
        this.r = new int[2];
        this.s = new int[2];
        this.cr = n3;
        this.co = n2;
        this.b = 1.0f;
        this.cn = n4;
        this.bV = n5;
        this.cl = ai_0.jZ;
        this.cm = ai_0.ka;
        this.o = ServerGameClock.nowMillis();
        int n7 = 0;
        while (n7 < 2) {
            this.r[n7] = n2;
            this.s[n7] = n3;
            ++n7;
        }
        this.cs = n6;
    }

    public static void c(q_0 q_02, int n2, int n3, int n4) {
        q_02.p(n4);
        q_02.e(n2, n3, 1, 2);
    }

    public j_0() {
    }

    /*
     * Exception decompiling
     */
    public static void b(av_0 var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 8[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static void m(av_0 av_02) {
        try {
            byte by2 = av_02.java_io_DataInputStream_a().readByte();
            if (by2 == 0) {
                by2 = av_02.java_io_DataInputStream_a().readByte();
                short[] sArray = new short[by2];
                byte by3 = 0;
                while (by3 < by2) {
                    sArray[by3] = av_02.java_io_DataInputStream_a().readShort();
                    ++by3;
                }
                by3 = av_02.java_io_DataInputStream_a().readByte();
                by2 = (byte)av_02.java_io_DataInputStream_a().readInt();
                short s = av_02.java_io_DataInputStream_a().readShort();
                h_0.a_h_0_a().a(sArray, by3, by2, s);
                return;
            }
            if (by2 == 1) {
                int n2 = av_02.java_io_DataInputStream_a().readByte();
                short[] sArray = new short[n2];
                int n3 = 0;
                while (n3 < n2) {
                    sArray[n3] = av_02.java_io_DataInputStream_a().readShort();
                    ++n3;
                }
                h_0.a_h_0_a().a(sArray);
                return;
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    private static void c(av_0 av_02, int n2) {
        try {
            int n3;
            br br2 = m.a(av_02.java_io_DataInputStream_a().readByte());
            if (br2 == null) {
                return;
            }
            if (n2 == 10) {
                n3 = av_02.java_io_DataInputStream_a().readShort();
                short s = av_02.java_io_DataInputStream_a().readShort();
                br2.c((short)n3, s);
            }
            if (n2 >= 11 && n2 <= 20) {
                byte by2 = av_02.java_io_DataInputStream_a().readByte();
                n3 = by2;
                c_0[] c_0Array = new c_0[by2];
                long[] lArray = new long[n3];
                int n4 = 0;
                while (n4 < n3) {
                    int n5 = av_02.java_io_DataInputStream_a().readInt();
                    c_0Array[n4] = null;
                    c_0Array[n4] = n5 != c_0.a_c_0_a().var_int_y ? am.a_c_0_a(n5) : c_0.a_c_0_a();
                    lArray[n4] = av_02.java_io_DataInputStream_a().readLong();
                    ++n4;
                }
                n4 = av_02.java_io_DataInputStream_a().readByte();
                br2.a(c_0Array, lArray, (byte)(n2 - 10), (byte)n4);
            }
            if (n2 == 21) {
                br2.sj = av_02.java_io_DataInputStream_a().readShort();
                br2.sk = av_02.java_io_DataInputStream_a().readShort();
                br2.ap();
            }
            if (n2 == 23) {
                br2.eR();
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}


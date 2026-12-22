/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.A;
import a.D;
import a.F;
import a.G;
import a.H;
import a.O;
import a.W;
import a.a.ah;
import a.aA;
import a.aI;
import a.aK;
import a.aU;
import a.aX;
import a.aY;
import a.aZ;
import a.aa_0;
import a.ab;
import a.ad_0;
import a.ae_0;
import a.af;
import a.ai_0;
import a.al;
import a.al_0;
import a.am;
import a.aq;
import a.aq_0;
import a.as_0;
import a.au_0;
import a.av_0;
import a.aw_0;
import a.bF;
import a.bH;
import a.bK;
import a.bP;
import a.bW;
import a.b_0;
import a.ba;
import a.bb_0;
import a.bc_0;
import a.bg_0;
import a.bh_0;
import a.bi_0;
import a.bj;
import a.bk_0;
import a.bl_0;
import a.bm_0;
import a.br;
import a.bt_0;
import a.bu_0;
import a.bv_0;
import a.c_0;
import a.e;
import a.k;
import a.l_0;
import a.m;
import a.n_0;
import a.o_0;
import a.q;
import a.q_0;
import a.s_0;
import a.u_0;
import a.x_0;
import a.y_0;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Image;

/*
 * Renamed from a.g
 */
public final class g_0
implements aI {
    private static g_0 var_a_g_0_a;
    private av_0 var_a_av_0_a;
    public static boolean at;
    private float var_float_a;
    public static boolean au;
    public static boolean av;
    public static aq b;

    static {
        at = false;
        av = false;
        b = new aq("frame new boss");
    }

    public static g_0 a() {
        if (var_a_g_0_a == null) {
            var_a_g_0_a = new g_0();
        }
        return var_a_g_0_a;
    }

    public final void d(boolean bl2) {
        if (ai_0.var_a_aG_a != ai_0.var_a_y_0_a || !ai_0.var_a_y_0_a.bo) {
            if (bl2) {
                System.out.println("connect 1 ok");
                aX.pA = 2;
                aY.a().dX();
                aY.a();
                return;
            }
            aY aY2 = aY.a();
            if (x_0.int_a(x_0.K) != -1) {
                af.jK = x_0.int_a(x_0.K);
            }
            try {
                u_0.c("setType");
                av_0 av_02 = aY.a((byte)2);
                av_02.java_io_DataOutputStream_a().writeByte(af.jK);
                av_02.java_io_DataOutputStream_a().writeByte(q_0.fT);
                av_02.java_io_DataOutputStream_a().writeBoolean(false);
                av_02.java_io_DataOutputStream_a().writeInt(ai_0.jZ);
                av_02.java_io_DataOutputStream_a().writeInt(ai_0.ka);
                av_02.java_io_DataOutputStream_a().writeBoolean(bj.fy);
                av_02.java_io_DataOutputStream_a().writeBoolean(ai_0.cj);
                av_02.java_io_DataOutputStream_a().writeUTF(String.valueOf(System.getProperty("microedition.platform")) + "|" + "2.4.3");
                InputStream inputStream = aY2.getClass().getResourceAsStream("res\\info");
                if (inputStream != null) {
                    inputStream.read(null);
                    av_02.java_io_DataOutputStream_a().writeShort((null).length);
                    av_02.java_io_DataOutputStream_a().write(null);
                    u_0.b("write " + (null).length + "|" + "2.4.3");
                }
                aY2.var_a_bI_a = aw_0.b();
                aY2.var_a_bI_a.q(av_02);
                aY2.var_a_bI_a = aw_0.a();
                av_02.dk();
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
            aY.a();
        }
    }

    public final void e(boolean bl2) {
        if (!bl2) {
            if (ai_0.var_a_aG_a == ai_0.var_a_aX_a && aX.fg && !aY.fj) {
                aX.pA = 0;
                ai_0.var_a_aX_a.dQ();
            }
            af.j(bl2);
        } else {
            af.j(bl2);
        }
    }

    public final void f(boolean bl2) {
        if (!bl2) {
            if (ai_0.var_a_aG_a == ai_0.var_a_aX_a && !aY.fj) {
                ai_0.var_a_aX_a.dQ();
            }
            if (ai_0.var_a_aG_a != ai_0.var_a_au_0_a || aY.fj) {
                return;
            }
        }
        af.k(bl2);
    }

    private void void_a(av_0 av_02) {
        try {
            int n2 = av_02.java_io_DataInputStream_a().readUnsignedByte();
            ab ab2 = am.o.var_a_ab_arr_c[n2];
            am.o.var_a_ab_arr_c[n2].js = av_02.java_io_DataInputStream_a().readInt();
            ab2.jm = av_02.java_io_DataInputStream_a().readByte();
            ab2.L = new O("item.options");
            try {
                while (true) {
                    H h;
                    if ((h = g_0.a_H_a(av_02)) == null) {
                        continue;
                    }
                    ab2.L.b(h);
                }
            }
            catch (Exception exception) {
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    /*
     * Exception decompiling
     */
    public final void b(av_0 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 102[CASE]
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

    private static void c(av_0 av_02) throws IOException {
        int n2 = av_02.java_io_DataInputStream_a().readByte();
        e.var_a_al_0_arr_a = new al_0[n2];
        u_0.c("[LEN] sl nguoi choi " + n2);
        int n3 = 0;
        while (n3 < n2) {
            int n4 = av_02.java_io_DataInputStream_a().readInt();
            String string = av_02.java_io_DataInputStream_a().readUTF();
            short s = av_02.java_io_DataInputStream_a().readShort();
            short s2 = av_02.java_io_DataInputStream_a().readShort();
            short s3 = av_02.java_io_DataInputStream_a().readShort();
            long l2 = av_02.java_io_DataInputStream_a().readLong();
            e.var_a_al_0_arr_a[n3] = new al_0(n4, string, s, s2, s3, l2);
            ++n3;
        }
    }

    private static void void_a(DataInputStream dataInputStream) throws IOException {
        am.var_byte_ae = dataInputStream.readByte();
        am.a_am_a().var_a_n_0_arr_a = new n_0[dataInputStream.readByte()];
        int n2 = 0;
        while (n2 < am.a_am_a().var_a_n_0_arr_a.length) {
            am.a_am_a().var_a_n_0_arr_a[n2] = new n_0();
            am.a_am_a();
            am.a_am_a();
            dataInputStream.readUTF();
            ++n2;
        }
        am.var_a_bH_arr_a = new bH[dataInputStream.readByte()];
        n2 = 0;
        while (n2 < am.var_a_bH_arr_a.length) {
            am.var_a_bH_arr_a[n2] = new bH();
            am.var_a_bH_arr_a[n2].tE = n2;
            dataInputStream.readUTF();
            am.var_a_bH_arr_a[n2].a = new W[dataInputStream.readByte()];
            int n3 = 0;
            while (n3 < am.var_a_bH_arr_a[n2].a.length) {
                am.var_a_bH_arr_a[n2].a[n3] = new W();
                am.var_a_bH_arr_a[n2].a[n3].K = dataInputStream.readByte();
                am.var_a_bH_arr_a[n2].a[n3].H = dataInputStream.readUTF();
                am.var_a_bH_arr_a[n2].a[n3].gD = dataInputStream.readByte();
                am.var_a_bH_arr_a[n2].a[n3].gE = dataInputStream.readByte();
                am.var_a_bH_arr_a[n2].a[n3].gF = dataInputStream.readByte();
                am.var_a_bH_arr_a[n2].a[n3].gG = dataInputStream.readShort();
                am.var_a_bH_arr_a[n2].a[n3].I = dataInputStream.readUTF();
                int n4 = 130;
                if (ai_0.jZ == 128 || ai_0.ka <= 208) {
                    n4 = 100;
                }
                am.var_a_bH_arr_a[n2].a[n3].l = bP.m.a(dataInputStream.readUTF(), n4);
                am.var_a_bH_arr_a[n2].a[n3].b = new aK[dataInputStream.readByte()];
                int n5 = 0;
                while (n5 < am.var_a_bH_arr_a[n2].a[n3].b.length) {
                    am.var_a_bH_arr_a[n2].a[n3].b[n5] = new aK();
                    am.var_a_bH_arr_a[n2].a[n3].b[n5].Q = dataInputStream.readShort();
                    am.var_a_bH_arr_a[n2].a[n3].b[n5].a = am.var_a_bH_arr_a[n2].a[n3];
                    am.var_a_bH_arr_a[n2].a[n3].b[n5].og = dataInputStream.readByte();
                    am.var_a_bH_arr_a[n2].a[n3].b[n5].ay = dataInputStream.readLong();
                    am.var_a_bH_arr_a[n2].a[n3].b[n5].ok = dataInputStream.readShort();
                    am.var_a_bH_arr_a[n2].a[n3].b[n5].oh = dataInputStream.readInt();
                    am.var_a_bH_arr_a[n2].a[n3].b[n5].oi = dataInputStream.readShort();
                    am.var_a_bH_arr_a[n2].a[n3].b[n5].oj = dataInputStream.readShort();
                    dataInputStream.readByte();
                    am.var_a_bH_arr_a[n2].a[n3].b[n5].R = dataInputStream.readShort();
                    dataInputStream.readShort();
                    am.var_a_bH_arr_a[n2].a[n3].b[n5].gZ = dataInputStream.readUTF();
                    al.b(am.var_a_bH_arr_a[n2].a[n3].b[n5]);
                    ++n5;
                }
                ++n3;
            }
            ++n2;
        }
    }

    private static void b(DataInputStream dataInputStream) throws IOException {
        System.out.println(">>>createMap: " + dataInputStream.available());
        am.var_byte_ad = dataInputStream.readByte();
        ba.var_java_lang_String_arr_aj = new String[dataInputStream.readUnsignedByte()];
        System.out.println("CM mapCount=" + ba.var_java_lang_String_arr_aj.length + " avail=" + dataInputStream.available());
        int n2 = 0;
        while (n2 < ba.var_java_lang_String_arr_aj.length) {
            ba.var_java_lang_String_arr_aj[n2] = dataInputStream.readUTF();
            ++n2;
        }
        bv_0.var_a_o_0_arr_a = new o_0[dataInputStream.readByte()];
        System.out.println("CM npcCount=" + bv_0.var_a_o_0_arr_a.length + " avail=" + dataInputStream.available());
        n2 = 0;
        while (n2 < bv_0.var_a_o_0_arr_a.length) {
            bv_0.var_a_o_0_arr_a[n2] = new o_0();
            bv_0.var_a_o_0_arr_a[n2].cU = n2;
            bv_0.var_a_o_0_arr_a[n2].r = dataInputStream.readUTF();
            bv_0.var_a_o_0_arr_a[n2].cV = dataInputStream.readShort();
            bv_0.var_a_o_0_arr_a[n2].cW = dataInputStream.readShort();
            bv_0.var_a_o_0_arr_a[n2].cX = dataInputStream.readShort();
            bv_0.var_a_o_0_arr_a[n2].b = new String[dataInputStream.readByte()][];
            int n3 = 0;
            while (n3 < bv_0.var_a_o_0_arr_a[n2].b.length) {
                bv_0.var_a_o_0_arr_a[n2].b[n3] = new String[dataInputStream.readByte()];
                int n4 = 0;
                while (n4 < bv_0.var_a_o_0_arr_a[n2].b[n3].length) {
                    bv_0.var_a_o_0_arr_a[n2].b[n3][n4] = dataInputStream.readUTF();
                    ++n4;
                }
                ++n3;
            }
            ++n2;
        }
        m.var_a_A_arr_a = new A[dataInputStream.readUnsignedByte()];
        System.out.println("CM mobCount=" + m.var_a_A_arr_a.length + " avail=" + dataInputStream.available());
        n2 = 0;
        while (n2 < m.var_a_A_arr_a.length) {
            m.var_a_A_arr_a[n2] = new A();
            m.var_a_A_arr_a[n2].y = dataInputStream.readByte();
            m.var_a_A_arr_a[n2].v = dataInputStream.readUTF();
            m.var_a_A_arr_a[n2].H = dataInputStream.readInt();
            m.var_a_A_arr_a[n2].w = dataInputStream.readByte();
            m.var_a_A_arr_a[n2].x = dataInputStream.readByte();
            m.var_a_A_arr_a[n2].z = dataInputStream.readByte();
            ++n2;
        }
    }

    private static void a(DataInputStream dataInputStream, boolean bl2) throws IOException {
        am.var_byte_ac = dataInputStream.readByte();
        if (bl2) {
            u_0.c("vcData= " + am.var_byte_ac + " vData=" + am.var_byte_ag);
            x_0.a("NR_dart", q.a(dataInputStream));
            x_0.a("NR_arrow", q.a(dataInputStream));
            x_0.a("NR_effect", q.a(dataInputStream));
            x_0.a("NR_image", q.a(dataInputStream));
            x_0.a("NR_part", q.a(dataInputStream));
            x_0.a("NR_skill", q.a(dataInputStream));
            x_0.d("NRdata");
        }
    }

    private static Image a(byte[] byArray) {
        try {
            return Image.createImage((byte[])byArray, (int)0, (int)byArray.length);
        }
        catch (Exception exception) {
            return null;
        }
    }

    private static void a(av_0 av_02, int n2) {
        try {
            bh_0 bh_02 = new bh_0();
            byte by2 = av_02.java_io_DataInputStream_a().readByte();
            bh_02.qk = by2;
            bh_02.qj = av_02.java_io_DataInputStream_a().readInt();
            bh_02.ql = av_02.java_io_DataInputStream_a().readInt();
            bh_02.hq = av_02.java_io_DataInputStream_a().readUTF();
            bh_02.aE = av_02.java_io_DataInputStream_a().readByte();
            bh_02.aJ = av_02.java_io_DataInputStream_a().readInt() + 1000000000;
            u_0.c("type= " + bh_02.qk + " id= " + bh_02.qj + " playID= " + bh_02.ql + " time= " + bh_02.aJ);
            boolean bl2 = false;
            am.dC = false;
            if (by2 == 0) {
                String string = av_02.java_io_DataInputStream_a().readUTF();
                u_0.c("str chat " + string);
                am.dC = true;
                if (bP.k.b(string) > aa_0.id - 60) {
                    bh_02.an = bP.k.a(string, aa_0.id - 10);
                } else {
                    bh_02.an = new String[1];
                    bh_02.an[0] = string;
                }
                bh_02.aD = av_02.java_io_DataInputStream_a().readByte();
            } else if (by2 == 1) {
                bh_02.qn = av_02.java_io_DataInputStream_a().readByte();
                bh_02.qo = av_02.java_io_DataInputStream_a().readByte();
                bl2 = av_02.java_io_DataInputStream_a().readByte() == 1;
                if (bl2) {
                    am.dC = true;
                }
                if (bh_02.ql != c_0.a_c_0_a().var_int_y) {
                    bh_02.ao = bh_02.qn < bh_02.qo ? new String[]{aA.dz} : null;
                }
                if (ai_0.var_a_aa_0_a.var_a_d_0_e != null) {
                    ai_0.var_a_aa_0_a.g(bh_02.qn, bh_02.qo);
                }
            } else if (by2 == 2 && c_0.a_c_0_a().var_byte_c == 0) {
                am.dC = true;
                bh_02.ao = new String[]{aA.cv, aA.dA};
            }
            if (ai_0.var_a_aG_a != am.var_a_am_a) {
                am.dC = false;
            } else if (ai_0.var_a_aa_0_a.br && ai_0.var_a_aa_0_a.hX == 0 && ai_0.var_a_aa_0_a.hY == 3) {
                am.dC = false;
            }
            bh_0.a(bh_02, n2, bl2);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private static synchronized void c(byte n2) {
        u_0.c("is loading map = " + c_0.var_boolean_H);
        am.a_am_a().lK = 0;
        am.dM = false;
        bc_0.a = null;
        am.var_a_R_a.bk = false;
        am.var_a_R_b.bk = false;
        am.lo = 0;
        ai_0.var_a_aa_0_a.br = false;
        aZ.a();
        ah.iN();
        if (!am.cI && !bc_0.fQ) {
            am.a_am_a().cF();
        }
        am.l(n2 == 1 ? c_0.a_c_0_a().var_int_p : -1, n2 == 0 ? -1 : 0);
        ba.eA();
        ba.ac(ba.pO);
        u_0.c("LOAD GAMESCR 2");
        c_0.a_c_0_a().var_int_r = 0;
        c_0.a_c_0_a().var_int_w = 4;
        c_0.a_c_0_a().var_a_bT_a = null;
        c_0.a_c_0_a().var_a_m_a = null;
        c_0.a_c_0_a().var_a_c_0_a = null;
        c_0.a_c_0_a().var_a_bv_0_a = null;
        c_0.a_c_0_a().var_a_bk_0_a = null;
        c_0.a_c_0_a().var_a_bo_0_a = null;
        c_0.a_c_0_a().c(false);
        c_0.a_c_0_a().var_a_bo_0_b = null;
        ai_0.cD();
        if (c_0.a_c_0_a().var_int_q >= ba.pN - 100) {
            c_0.a_c_0_a().var_boolean_x = true;
            c_0 c_02 = c_0.a_c_0_a();
            c_02.var_int_p += u_0.j(u_0.b(0, 80));
            aY.a().eb();
        }
        am.a_am_a().cP();
        ai_0.x(ba.pX);
        c_0.var_boolean_G = false;
        int n3 = 0;
        while (n3 < c_0.a_c_0_a().var_a_O_c.size()) {
            c_0.a_c_0_a().var_a_O_c.elementAt(n3);
            ++n3;
        }
        ai_0.cx();
        ai_0.cw();
        am.a_am_a().var_long_aj = c_0.a_c_0_a().var_long_c;
        am.a_am_a().var_long_ah = c_0.a_c_0_a().var_long_b;
        c_0.var_boolean_F = false;
        am.a_am_a().al();
        if (c_0.a_c_0_a().var_int_q <= 10 && n2 != 0 && n2 != 2) {
            n3 = n2 == 1 ? c_0.a_c_0_a().var_int_D : n2;
            bt_0.a(new bt_0(c_0.a_c_0_a().var_int_p, c_0.a_c_0_a().var_int_q, c_0.a_c_0_a().aB, c_0.a_c_0_a().var_int_x, 1, true, n3));
            c_0.a_c_0_a().var_boolean_h = true;
        }
        if (n2 == 2) {
            c_0.a_c_0_a().z();
        }
        if (am.a_am_a().dF) {
            if (ba.pU == am.a_am_a().lT && ba.pW == am.a_am_a().lU) {
                am.a_am_a().o(am.a_am_a().lR, am.a_am_a().lS);
            }
            if (q_0.fT > 1) {
                am.a_am_a().cV();
            }
        }
        aU.dE();
        aU.a(ba.hp, String.valueOf(aA.de) + " " + ba.pW, 30);
        ai_0.cy();
        ai_0.ci = false;
        as_0.de();
        as_0.dd();
        ai_0.kf = 2;
        ai_0.S = af.a() + 1000L;
    }

    private synchronized void d(av_0 av_02) {
        try {
            bk_0 bk_02;
            String[] stringArray;
            u_0.c("123 char= " + c_0.a_c_0_a() == null ? "null" : "!null");
            c_0 c_02 = c_0.a_c_0_a();
            c_0 c_03 = c_0.a_c_0_a();
            c_0.a_c_0_a();
            short s = av_02.java_io_DataInputStream_a().readShort();
            c_03.ar = s;
            c_02.var_int_p = s;
            c_02 = c_0.a_c_0_a();
            c_03 = c_0.a_c_0_a();
            c_0.a_c_0_a();
            short s2 = av_02.java_io_DataInputStream_a().readShort();
            c_03.as = s2;
            c_02.var_int_q = s2;
            c_0.a_c_0_a().var_int_g = c_0.a_c_0_a().var_int_p;
            c_0.a_c_0_a().var_int_h = c_0.a_c_0_a().var_int_q;
            u_0.c("head= " + c_0.a_c_0_a().aB + " body= " + c_0.a_c_0_a().aD + " left= " + c_0.a_c_0_a().aC + " x= " + c_0.a_c_0_a().var_int_p + " y= " + c_0.a_c_0_a().var_int_q + " chung toc= " + c_0.a_c_0_a().var_int_D);
            if (c_0.a_c_0_a().var_int_p >= 0 && c_0.a_c_0_a().var_int_p <= 100) {
                c_0.a_c_0_a().var_int_x = 1;
            } else if (c_0.a_c_0_a().var_int_p >= ba.pK - 100 && c_0.a_c_0_a().var_int_p <= ba.pK) {
                c_0.a_c_0_a().var_int_x = -1;
            }
            int n2 = av_02.java_io_DataInputStream_a().readByte();
            u_0.c("vGo size= " + n2);
            if (!am.var_a_R_a.bj) {
                am.var_a_R_a.gc = c_0.a_c_0_a().var_int_p - am.kZ;
                am.var_a_R_a.fY = c_0.a_c_0_a().var_int_q - am.la;
            }
            int n3 = 0;
            while (n3 < n2) {
                new bb_0(av_02.java_io_DataInputStream_a().readShort(), av_02.java_io_DataInputStream_a().readShort(), av_02.java_io_DataInputStream_a().readShort(), av_02.java_io_DataInputStream_a().readShort(), av_02.java_io_DataInputStream_a().readBoolean(), av_02.java_io_DataInputStream_a().readBoolean(), av_02.java_io_DataInputStream_a().readUTF());
                ++n3;
            }
            n2 = av_02.java_io_DataInputStream_a().readByte();
            m.var_a_O_k.aL();
            n3 = 0;
            while (n3 < n2) {
                m m2 = null;
                m2 = new m(n3, av_02.java_io_DataInputStream_a().readBoolean(), av_02.java_io_DataInputStream_a().readBoolean(), av_02.java_io_DataInputStream_a().readBoolean(), av_02.java_io_DataInputStream_a().readBoolean(), av_02.java_io_DataInputStream_a().readBoolean(), av_02.java_io_DataInputStream_a().readUnsignedByte(), av_02.java_io_DataInputStream_a().readByte(), av_02.java_io_DataInputStream_a().readInt(), av_02.java_io_DataInputStream_a().readByte(), av_02.java_io_DataInputStream_a().readInt(), av_02.java_io_DataInputStream_a().readShort(), av_02.java_io_DataInputStream_a().readShort(), av_02.java_io_DataInputStream_a().readByte(), av_02.java_io_DataInputStream_a().readByte());
                new m(n3, av_02.java_io_DataInputStream_a().readBoolean(), av_02.java_io_DataInputStream_a().readBoolean(), av_02.java_io_DataInputStream_a().readBoolean(), av_02.java_io_DataInputStream_a().readBoolean(), av_02.java_io_DataInputStream_a().readBoolean(), av_02.java_io_DataInputStream_a().readUnsignedByte(), av_02.java_io_DataInputStream_a().readByte(), av_02.java_io_DataInputStream_a().readInt(), av_02.java_io_DataInputStream_a().readByte(), av_02.java_io_DataInputStream_a().readInt(), av_02.java_io_DataInputStream_a().readShort(), av_02.java_io_DataInputStream_a().readShort(), av_02.java_io_DataInputStream_a().readByte(), av_02.java_io_DataInputStream_a().readByte()).var_int_g = m2.cp;
                m2.h = m2.cq;
                m2.aI = av_02.java_io_DataInputStream_a().readBoolean();
                if (m.var_a_A_arr_a[m2.cG].y != 0) {
                    m2.cw = n3 % 3 == 0 ? -1 : 1;
                    m2.cp += 10 - n3 % 20;
                }
                m2.aJ = false;
                bi_0 bi_02 = null;
                b_0 b_02 = null;
                bg_0 bg_02 = null;
                br br2 = null;
                if (m2.cG == 70) {
                    bi_02 = new bi_0(n3, (short)m2.cp, (short)m2.cq, 70, m2.var_long_B, m2.var_long_C, m2.cH);
                }
                if (m2.cG == 71) {
                    b_02 = new b_0(n3, (short)m2.cp, (short)m2.cq, 71, m2.var_long_B, m2.var_long_C);
                }
                if (m2.cG == 72) {
                    bg_02 = new bg_0(n3, (short)m2.cp, (short)m2.cq, 72, m2.var_long_B, m2.var_long_C);
                }
                if (m2.aI) {
                    br2 = new br(n3, (short)m2.cp, (short)m2.cq, m2.cG, m2.var_long_B, m2.var_long_C);
                }
                if (br2 != null) {
                    am.var_a_O_X.b(br2);
                } else if (bi_02 != null) {
                    am.var_a_O_X.b(bi_02);
                } else if (b_02 != null) {
                    am.var_a_O_X.b(b_02);
                } else if (bg_02 != null) {
                    am.var_a_O_X.b(bg_02);
                } else {
                    am.var_a_O_X.b(m2);
                }
                ++n3;
            }
            if (c_0.a_c_0_a().var_a_m_b != null && am.a_m_a(c_0.a_c_0_a().var_a_m_b.cF) == null) {
                c_0.a_c_0_a().var_a_m_b.ao();
                c_0.a_c_0_a().var_a_m_b.cp = c_0.a_c_0_a().var_int_p;
                c_0.a_c_0_a().var_a_m_b.cq = c_0.a_c_0_a().var_int_q - 40;
                am.var_a_O_X.b(c_0.a_c_0_a().var_a_m_b);
            }
            av_02.java_io_DataInputStream_a().readByte();
            n2 = av_02.java_io_DataInputStream_a().readByte();
            u_0.c("NPC size= " + n2);
            n3 = 0;
            while (n3 < n2) {
                block71: {
                    short s3;
                    byte by2;
                    short s4;
                    short s5;
                    byte by3;
                    block72: {
                        by3 = av_02.java_io_DataInputStream_a().readByte();
                        s5 = av_02.java_io_DataInputStream_a().readShort();
                        s4 = av_02.java_io_DataInputStream_a().readShort();
                        by2 = av_02.java_io_DataInputStream_a().readByte();
                        u_0.c("tempalte = " + by2);
                        s3 = av_02.java_io_DataInputStream_a().readShort();
                        u_0.c("1");
                        if (by2 == 6) break block71;
                        u_0.c("2");
                        if (c_0.a_c_0_a().var_a_q_a.u >= 7 && (c_0.a_c_0_a().var_a_q_a.u != 7 || c_0.a_c_0_a().var_a_q_a.dr > 1)) break block72;
                        if (by2 == 7 || by2 == 8 || by2 == 9) break block71;
                        u_0.c("3");
                    }
                    if (c_0.a_c_0_a().var_a_q_a.u >= 6 || by2 != 16) {
                        if (by2 == 4) {
                            am.a_am_a().var_a_ae_0_a = new ae_0(n3, by3, s5, s4, by2, s3);
                            aY.a().k((byte)2);
                            am.var_a_O_Y.b(am.a_am_a().var_a_ae_0_a);
                            u_0.c("5");
                        } else {
                            stringArray = new bv_0(n3, by3, s5, s4 + 3, by2, s3);
                            am.var_a_O_Y.b(stringArray);
                            u_0.c("6");
                        }
                    }
                }
                ++n3;
            }
            n2 = av_02.java_io_DataInputStream_a().readByte();
            u_0.c("item size = " + n2);
            n3 = 0;
            while (n3 < n2) {
                short s6 = av_02.java_io_DataInputStream_a().readShort();
                short s7 = av_02.java_io_DataInputStream_a().readShort();
                short s8 = av_02.java_io_DataInputStream_a().readShort();
                short s9 = av_02.java_io_DataInputStream_a().readShort();
                int n4 = av_02.java_io_DataInputStream_a().readInt();
                short s10 = 0;
                if (n4 == -2) {
                    s10 = av_02.java_io_DataInputStream_a().readShort();
                }
                bk_02 = new bk_0(n4, s6, s7, (int)s8, (int)s9, s10);
                boolean bl2 = false;
                int n5 = 0;
                while (n5 < am.V.size()) {
                    if (((bk_0)am.V.elementAt((int)n5)).qW == bk_02.qW) {
                        bl2 = true;
                        break;
                    }
                    ++n5;
                }
                if (!bl2) {
                    am.V.b(bk_02);
                }
                ++n3;
            }
            ba.al.aL();
            if (q_0.fT == 1) {
                bF.eX();
            }
            bF.ap.aL();
            if (!(!ai_0.cg || ai_0.cg && ba.Q() || ba.pU == 45 || ba.pU == 46 || ba.pU == 47 || ba.pU == 48 || ba.pU == 120 || ba.pU == 128 || ba.pU == 170 || ba.pU == 49)) {
                n3 = av_02.java_io_DataInputStream_a().readShort();
                int n6 = 0;
                while (n6 < n3) {
                    av_02.java_io_DataInputStream_a().readShort();
                    av_02.java_io_DataInputStream_a().readShort();
                    av_02.java_io_DataInputStream_a().readShort();
                    ++n6;
                }
                n6 = av_02.java_io_DataInputStream_a().readShort();
                int n7 = 0;
                while (n7 < n6) {
                    av_02.java_io_DataInputStream_a().readUTF();
                    av_02.java_io_DataInputStream_a().readUTF();
                    ++n7;
                }
            } else {
                n3 = av_02.java_io_DataInputStream_a().readShort();
                int n8 = 0;
                while (n8 < n3) {
                    short s11 = av_02.java_io_DataInputStream_a().readShort();
                    short s12 = av_02.java_io_DataInputStream_a().readShort();
                    short s13 = av_02.java_io_DataInputStream_a().readShort();
                    if (ba.a(s11) != null) {
                        bF bF2 = ba.a(s11);
                        stringArray = new bF();
                        new bF().tn = s11;
                        stringArray.ai = bF2.ai;
                        stringArray.tr = bF2.tr;
                        stringArray.ts = bF2.ts;
                        stringArray.tp = s12 * ba.aA;
                        stringArray.tq = s13 * ba.aA;
                        stringArray.aI = bF2.aI;
                        if (ba.h(stringArray.tn)) {
                            int n9 = stringArray.to = n8 % 2 == 0 ? 0 : 2;
                            if (ba.pU == 45) {
                                stringArray.to = 0;
                            }
                        }
                        if (!bF.f.containsKey(String.valueOf(stringArray.ai))) {
                            if (q_0.fT == 1) {
                                bk_02 = af.c("/mapBackGround/" + stringArray.ai + ".png");
                                if (bk_02 == null) {
                                    bk_02 = Image.createRGBImage((int[])new int[]{-2013265920}, (int)1, (int)1, (boolean)true);
                                    aw_0.b().P();
                                    aY.a().f(stringArray.ai);
                                }
                                bF.f.put(String.valueOf(stringArray.ai), bk_02);
                            } else {
                                boolean bl3 = false;
                                byte[] byArray = x_0.byte_arr_a(String.valueOf(q_0.fT) + "bgItem" + stringArray.ai);
                                if (byArray != null) {
                                    if (bF.t != null) {
                                        u_0.c("Small  last= " + byArray.length % 127 + "new Version= " + bF.t[stringArray.ai]);
                                        if (byArray.length % 127 != bF.t[stringArray.ai]) {
                                            bl3 = true;
                                        }
                                    }
                                    if (!bl3) {
                                        Image image = Image.createImage((byte[])byArray, (int)0, (int)byArray.length);
                                        if (image != null) {
                                            bF.f.put(String.valueOf(stringArray.ai), image);
                                        } else {
                                            bl3 = true;
                                        }
                                    }
                                } else {
                                    bl3 = true;
                                }
                                if (bl3) {
                                    Image image = af.c("/mapBackGround/" + stringArray.ai + ".png");
                                    if (image == null) {
                                        image = Image.createRGBImage((int[])new int[]{-2013265920}, (int)1, (int)1, (boolean)true);
                                        aY.a().f(stringArray.ai);
                                    }
                                    bF.f.put(String.valueOf(stringArray.ai), image);
                                }
                            }
                            bF.aq.b(String.valueOf(stringArray.ai));
                        }
                        if (!bF.c(String.valueOf(stringArray.ai))) {
                            bF.ap.b(String.valueOf(stringArray.ai));
                        }
                        ba.al.b(stringArray);
                    }
                    ++n8;
                }
                n8 = 0;
                while (n8 < bF.aq.size()) {
                    String string = (String)bF.aq.elementAt(n8);
                    if (!bF.c(string)) {
                        bF.f.remove(string);
                        if (bF.f.containsKey(String.valueOf(string) + "blend" + 1)) {
                            bF.f.remove(String.valueOf(string) + "blend" + 1);
                        }
                        if (bF.f.containsKey(String.valueOf(string) + "blend" + 3)) {
                            bF.f.remove(String.valueOf(string) + "blend" + 3);
                        }
                        bF.aq.o(n8);
                        --n8;
                    }
                    ++n8;
                }
                G.bf = false;
                G.fl = 0;
                l_0.v.aL();
                G.t.aL();
                D.r.aL();
                n8 = av_02.java_io_DataInputStream_a().readShort();
                System.out.println("nKey= " + n8);
                int n10 = 0;
                while (n10 < n8) {
                    String string = av_02.java_io_DataInputStream_a().readUTF();
                    String string2 = av_02.java_io_DataInputStream_a().readUTF();
                    System.out.println("key= " + string + " value= " + string2 + "--------------------------------------------------------------------");
                    String string3 = string;
                    if (string3.equals("eff")) {
                        if (aa_0.ia <= 0) {
                            int n11;
                            stringArray = u_0.a(string2, ".", 0);
                            int n12 = Integer.parseInt(stringArray[0]);
                            int n13 = Integer.parseInt(stringArray[1]);
                            int n14 = Integer.parseInt(stringArray[2]);
                            int n15 = Integer.parseInt(stringArray[3]);
                            if (stringArray.length <= 4) {
                                n3 = -1;
                                n11 = 1;
                            } else {
                                n3 = Integer.parseInt(stringArray[4]);
                                n11 = Integer.parseInt(stringArray[5]);
                            }
                            D d2 = new D(n12, n14, n15, n13, n3, n11);
                            if (stringArray.length > 6) {
                                d2.eB = Integer.parseInt(stringArray[6]);
                                if (stringArray.length > 7) {
                                    d2.eC = Integer.parseInt(stringArray[7]);
                                    d2.eD = Integer.parseInt(stringArray[8]);
                                }
                            }
                            l_0.b(d2);
                        }
                    } else if (string3.equals("beff") && aa_0.ia <= 1) {
                        G.m(Integer.parseInt(string2));
                    }
                    ++n10;
                }
            }
            ba.pY = av_02.java_io_DataInputStream_a().readByte();
            g_0.c(av_02.java_io_DataInputStream_a().readByte());
        }
        catch (Exception exception) {
            System.out.println("### loadInfoMap Loadmap FAILED: " + exception);
            exception.printStackTrace();
            u_0.b(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> Loadmap khong thanh cong");
            ai_0.cv();
            aX.fe = true;
            ai_0.cy();
        }
        ai_0.ci = false;
        u_0.b(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> Loadmap thanh cong");
    }

    private void e(av_0 av_02) {
        try {
            try {
                byte by2 = av_02.java_io_DataInputStream_a().readByte();
                af.e("messageNotMap: cmd:" + by2);
                switch (by2) {
                    case 4: {
                        break;
                    }
                    case 6: {
                        System.out.println("CASE6 UPDATE_MAP bytes=" + av_02.java_io_DataInputStream_a().available());
                        av_02.java_io_DataInputStream_a().mark(100000);
                        g_0.b(av_02.java_io_DataInputStream_a());
                        System.out.println("CASE6 after createMap");
                        av_02.java_io_DataInputStream_a().reset();
                        byte[] byArray = new byte[av_02.java_io_DataInputStream_a().available()];
                        av_02.java_io_DataInputStream_a().readFully(byArray);
                        x_0.a("NRmap", byArray);
                        byte[] byArray2 = new byte[]{am.var_byte_ad};
                        x_0.a("NRmapVersion", byArray2);
                        System.out.println("CASE6 saved NRmap, calling M124");
                        au_0.eq = false;
                        am.a_am_a();
                        am.cN();
                        System.out.println("CASE6 done");
                        break;
                    }
                    case 7: {
                        u_0.c("GET UPDATE_SKILL " + av_02.java_io_DataInputStream_a().available() + " bytes");
                        av_02.java_io_DataInputStream_a().mark(100000);
                        g_0.void_a(av_02.java_io_DataInputStream_a());
                        av_02.java_io_DataInputStream_a().reset();
                        byte[] byArray = new byte[av_02.java_io_DataInputStream_a().available()];
                        av_02.java_io_DataInputStream_a().readFully(byArray);
                        x_0.a("NRskill", byArray);
                        byte[] byArray3 = new byte[]{am.var_byte_ae};
                        x_0.a("NRskillVersion", byArray3);
                        au_0.er = false;
                        am.a_am_a();
                        am.cN();
                        break;
                    }
                    case 8: {
                        u_0.c("GET UPDATE_ITEM " + av_02.java_io_DataInputStream_a().available() + " bytes");
                        DataInputStream dataInputStream = av_02.java_io_DataInputStream_a();
                        g_0 g_02 = this;
                        try {
                            g_02.b(dataInputStream, true);
                            break;
                        }
                        catch (Exception exception) {
                            exception.printStackTrace();
                        }
                    }
                    default: {
                        break;
                    }
                    case 10: {
                        try {
                            c_0.var_boolean_H = true;
                            u_0.c("REQUEST MAP TEMPLATE");
                            ai_0.ci = true;
                            ba.bB = null;
                            ba.bC = null;
                            System.gc();
                            ba.pK = av_02.java_io_DataInputStream_a().readByte();
                            ba.pL = av_02.java_io_DataInputStream_a().readByte();
                            ba.bB = new int[ba.pK * ba.pL];
                            u_0.c("Cmd.REQUEST_MAPTEMPLATE=10  w|H= " + ba.pK + "|" + ba.pL + "\n Dien Tich = " + ba.pK * ba.pL);
                            int n2 = 0;
                            while (n2 < ba.bB.length) {
                                short s = av_02.java_io_DataInputStream_a().readByte();
                                if (s < 0) {
                                    s = (short)(s + 256);
                                }
                                ba.bB[n2] = (char)s;
                                ++n2;
                            }
                            ba.bC = new int[ba.bB.length];
                            av_02 = this.var_a_av_0_a;
                            this.d(av_02);
                            try {
                                ba.fl = av_02.java_io_DataInputStream_a().readByte() != 0;
                            }
                            catch (Exception exception) {}
                        }
                        catch (Exception exception) {
                            exception.printStackTrace();
                        }
                        av_02.dk();
                        this.var_a_av_0_a.dk();
                        this.var_a_av_0_a = null;
                        av_02 = null;
                        break;
                    }
                    case 16: {
                        s_0.a().al();
                        break;
                    }
                    case 17: {
                        c_0.a_c_0_a();
                        c_0.aa();
                        break;
                    }
                    case 18: {
                        ai_0.ci = false;
                        ai_0.cy();
                        Integer n3 = Integer.valueOf(av_02.java_io_DataInputStream_a().readUTF());
                        ad_0 ad_02 = new ad_0();
                        ad_02.c.af(6);
                        ad_02.a(aA.bH, new bl_0(aA.cs, ai_0.var_a_ai_0_b, 88829, n3), 0);
                        break;
                    }
                    case 20: {
                        c_0.a_c_0_a().var_byte_d = av_02.java_io_DataInputStream_a().readByte();
                        am.var_a_R_a.a(String.valueOf(aA.cG) + " " + c_0.a_c_0_a().var_byte_d, 0);
                        break;
                    }
                    case 35: {
                        ai_0.cy();
                        am.a_am_a().cS();
                        am.var_a_R_a.a(av_02.java_io_DataInputStream_a().readUTF(), 0);
                        break;
                    }
                    case 36: {
                        am.var_byte_ak = av_02.java_io_DataInputStream_a().readByte();
                        u_0.c("load Me Active: " + am.var_byte_ak);
                        break;
                    }
                }
            }
            catch (Exception exception) {
                System.out.println("messageNotMap EXCEPTION: " + exception);
                exception.printStackTrace();
            }
        }
        finally {
            if (av_02 != null) {
                av_02.dk();
            }
        }
    }

    private static void f(av_0 av_02) {
        try {
            switch (av_02.java_io_DataInputStream_a().readByte()) {
                case 2: {
                    aX.hk = av_02.java_io_DataInputStream_a().readUTF();
                    aX.l(aX.hk);
                    try {
                        aa_0.bw = av_02.java_io_DataInputStream_a().readByte() == 1;
                    }
                    catch (Exception exception) {}
                    av = true;
                    return;
                }
            }
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            if (av_02 != null) {
                av_02.dk();
            }
        }
    }

    /*
     * Exception decompiling
     */
    private void g(av_0 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 28[SWITCH]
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

    private static void a(aK aK2) {
        if (c_0.a_c_0_a().var_a_aK_a == null) {
            c_0.a_c_0_a().var_a_aK_a = aK2;
        } else if (aK2.a.equals(c_0.a_c_0_a().var_a_aK_a.a)) {
            c_0.a_c_0_a().var_a_aK_a = aK2;
        }
        c_0.a_c_0_a().var_a_O_a.b(aK2);
        if ((aK2.a.gF == 1 || aK2.a.gF == 4 || aK2.a.gF == 2 || aK2.a.gF == 3) && (aK2.a.gD == 0 || aK2.a.gD > 0 && aK2.og > 0)) {
            if (aK2.a.K == c_0.a_c_0_a().var_int_X) {
                aY.a().L(c_0.a_c_0_a().var_int_X);
            }
            c_0.a_c_0_a().var_a_O_b.b(aK2);
        }
    }

    private static boolean a(c_0 c_02, av_0 av_02) {
        try {
            c_02.var_int_J = av_02.java_io_DataInputStream_a().readByte();
            c_02.var_boolean_u = av_02.java_io_DataInputStream_a().readBoolean();
            c_02.var_byte_e = av_02.java_io_DataInputStream_a().readByte();
            u_0.c("ADD TYPE PK= " + c_02.var_byte_e + " to player " + c_02.var_int_y);
            c_02.var_a_bH_a = am.var_a_bH_arr_a[av_02.java_io_DataInputStream_a().readByte()];
            c_02.var_int_D = av_02.java_io_DataInputStream_a().readByte();
            c_02.aB = av_02.java_io_DataInputStream_a().readShort();
            c_02.var_java_lang_String_h = av_02.java_io_DataInputStream_a().readUTF();
            c_02.var_long_t = c_02.var_long_c = av_02.java_io_DataInputStream_a().readLong();
            if (c_02.var_long_c == 0L) {
                c_02.var_int_w = 14;
            }
            c_02.var_long_d = av_02.java_io_DataInputStream_a().readLong();
            if (c_02.var_int_q >= ba.pN - 100) {
                c_02.var_boolean_x = true;
            }
            c_02.aD = av_02.java_io_DataInputStream_a().readShort();
            c_02.aC = av_02.java_io_DataInputStream_a().readShort();
            c_02.aE = av_02.java_io_DataInputStream_a().readShort();
            u_0.c(" body= " + c_02.aD + " leg= " + c_02.aC + " bag=" + c_02.aE + "BAG ==" + c_02.aE + "*********************************");
            c_02.var_boolean_f = true;
            av_02.java_io_DataInputStream_a().readByte();
            if (c_02.aF == -1) {
                c_02.M();
            }
            if (c_02.aD == -1) {
                c_02.N();
            }
            if (c_02.aC == -1) {
                c_02.O();
            }
            u_0.c("1");
            c_02.var_int_p = av_02.java_io_DataInputStream_a().readShort();
            c_02.var_int_q = av_02.java_io_DataInputStream_a().readShort();
            c_02.var_int_g = c_02.var_int_p;
            c_02.var_int_h = c_02.var_int_q;
            c_02.var_int_L = av_02.java_io_DataInputStream_a().readShort();
            c_02.var_int_M = av_02.java_io_DataInputStream_a().readShort();
            int n2 = av_02.java_io_DataInputStream_a().readByte();
            int n3 = 0;
            while (n3 < n2) {
                F f = new F(av_02.java_io_DataInputStream_a().readByte(), av_02.java_io_DataInputStream_a().readInt(), av_02.java_io_DataInputStream_a().readInt(), av_02.java_io_DataInputStream_a().readShort());
                c_02.var_a_O_c.b(f);
                ++n3;
            }
            u_0.c("Controller readCharInfo body: body|leg|bag " + c_02.aD + c_02.aC + c_02.aE);
            return true;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return false;
        }
    }

    private void h(av_0 av_02) {
        try {
            String string = av_02.java_io_DataInputStream_a().readUTF();
            byte by2 = av_02.java_io_DataInputStream_a().readByte();
            byte[] byArray = q.a(av_02);
            Image image = g_0.a(byArray);
            k.a(string, image, by2);
            if (byArray != null) {
                k.a(string, by2, byArray);
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void b(DataInputStream dataInputStream, boolean bl2) {
        block20: {
            try {
                dataInputStream.mark(1000000);
                am.var_byte_af = dataInputStream.readByte();
                int n2 = dataInputStream.readByte();
                af.e(">>loadItemNew:  type:" + n2);
                if (n2 == 0) {
                    am.a_am_a().var_a_bu_0_arr_a = new bu_0[dataInputStream.readUnsignedByte()];
                    int n3 = 0;
                    while (n3 < am.a_am_a().var_a_bu_0_arr_a.length) {
                        am.a_am_a().var_a_bu_0_arr_a[n3] = new bu_0();
                        am.a_am_a().var_a_bu_0_arr_a[n3].ui = n3;
                        am.a_am_a().var_a_bu_0_arr_a[n3].hL = dataInputStream.readUTF();
                        am.a_am_a();
                        dataInputStream.readByte();
                        ++n3;
                    }
                    try {
                        n2 = dataInputStream.readShort();
                        n3 = 0;
                        while (n3 < n2) {
                            short s = dataInputStream.readShort();
                            am.a_am_a().var_a_bu_0_arr_a[s].uj = dataInputStream.readUnsignedByte();
                            ++n3;
                        }
                    }
                    catch (Exception exception) {}
                    if (bl2) {
                        dataInputStream.reset();
                        byte[] byArray = new byte[dataInputStream.available()];
                        dataInputStream.readFully(byArray);
                        x_0.a("NRitem0", byArray);
                        return;
                    }
                    break block20;
                }
                if (n2 == 1) {
                    bW.g.clear();
                    n2 = dataInputStream.readShort();
                    int n4 = 0;
                    while (n4 < n2) {
                        short s = dataInputStream.readShort();
                        bW.a(new bK(s, dataInputStream.readByte(), dataInputStream.readByte(), dataInputStream.readUTF(), dataInputStream.readUTF(), dataInputStream.readByte(), dataInputStream.readInt(), dataInputStream.readShort(), dataInputStream.readShort(), dataInputStream.readBoolean()));
                        ++n4;
                    }
                    if (bl2) {
                        dataInputStream.reset();
                        byte[] byArray = new byte[dataInputStream.available()];
                        dataInputStream.readFully(byArray);
                        x_0.a("NRitem1", byArray);
                        byte[] byArray2 = new byte[]{am.var_byte_af};
                        x_0.a("NRitemVersion", byArray2);
                        return;
                    }
                    break block20;
                }
                if (n2 == 2) {
                    int n5 = dataInputStream.readShort();
                    short s = dataInputStream.readShort();
                    int n6 = n5;
                    while (n6 < s) {
                        short s2 = dataInputStream.readShort();
                        bW.a(new bK(s2, dataInputStream.readByte(), dataInputStream.readByte(), dataInputStream.readUTF(), dataInputStream.readUTF(), dataInputStream.readByte(), dataInputStream.readInt(), dataInputStream.readShort(), dataInputStream.readShort(), dataInputStream.readBoolean()));
                        ++n6;
                    }
                    if (bl2) {
                        dataInputStream.reset();
                        byte[] byArray = new byte[dataInputStream.available()];
                        dataInputStream.readFully(byArray);
                        x_0.a("NRitem2", byArray);
                        return;
                    }
                    break block20;
                }
                if (n2 == 100) {
                    c_0.var_int_arr_arr_a = g_0.int_arr_arr_a(dataInputStream);
                    if (bl2) {
                        dataInputStream.reset();
                        byte[] byArray = new byte[dataInputStream.available()];
                        dataInputStream.readFully(byArray);
                        x_0.a("NRitem100", byArray);
                        return;
                    }
                    break block20;
                }
                if (n2 != 101) break block20;
                try {
                    n2 = dataInputStream.readShort();
                    c_0.var_short_arr_d = new short[n2];
                    int n7 = 0;
                    while (n7 < n2) {
                        short s;
                        c_0.var_short_arr_d[n7] = s = dataInputStream.readShort();
                        ++n7;
                    }
                    if (bl2) {
                        dataInputStream.reset();
                        byte[] byArray = new byte[dataInputStream.available()];
                        dataInputStream.readFully(byArray);
                        x_0.a("NRitem101", byArray);
                        return;
                    }
                }
                catch (Exception exception) {
                    c_0.var_short_arr_d = new short[0];
                    return;
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    private static void b(av_0 av_02, int n2) {
        try {
            int n3 = av_02.java_io_DataInputStream_a().readByte();
            int[][] nArrayArray = new int[n3][];
            int n4 = 0;
            while (n4 < n3) {
                int n5 = av_02.java_io_DataInputStream_a().readByte();
                nArrayArray[n4] = new int[n5];
                int n6 = 0;
                while (n6 < n5) {
                    nArrayArray[n4][n6] = av_02.java_io_DataInputStream_a().readByte();
                    ++n6;
                }
                ++n4;
            }
            b.put(String.valueOf(n2), nArrayArray);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private static int[][] int_arr_arr_a(DataInputStream dataInputStream) {
        int[][] nArrayArray = new int[][]{{542, 543}};
        try {
            nArrayArray = new int[dataInputStream.readShort()][];
            int n2 = 0;
            while (n2 < nArrayArray.length) {
                int n3 = dataInputStream.readByte();
                nArrayArray[n2] = new int[n3];
                int n4 = 0;
                while (n4 < n3) {
                    nArrayArray[n2][n4] = dataInputStream.readShort();
                    ++n4;
                }
                ++n2;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return nArrayArray;
    }

    private void i(av_0 av_02) {
        block18: {
            byte by2 = av_02.java_io_DataInputStream_a().readByte();
            if (by2 != 0) break block18;
            try {
                byte by3 = av_02.java_io_DataInputStream_a().readByte();
                if (by3 == 0) {
                    by3 = (byte)av_02.java_io_DataInputStream_a().readShort();
                    String string = av_02.java_io_DataInputStream_a().readUTF();
                    String string2 = av_02.java_io_DataInputStream_a().readUTF();
                    int n2 = av_02.java_io_DataInputStream_a().readInt();
                    short s = av_02.java_io_DataInputStream_a().readShort();
                    byte by4 = av_02.java_io_DataInputStream_a().readByte();
                    am.var_a_bm_0_a = new bm_0(by2, by3, string, string2, n2, s);
                    new bm_0(by2, by3, string, string2, n2, s).rm = by4;
                    am.var_a_bm_0_a.f(by2, 0, 0);
                    return;
                }
                if (by3 == 1) {
                    by3 = (byte)av_02.java_io_DataInputStream_a().readInt();
                    int n3 = av_02.java_io_DataInputStream_a().readInt();
                    if (am.var_a_bm_0_a != null) {
                        bm_0 bm_02 = am.var_a_bm_0_a;
                        am.var_a_bm_0_a.rg = by2;
                        bm_02.ri = by3;
                        bm_02.rj = n3;
                        return;
                    }
                } else {
                    if (by3 == 2) {
                        byte by5 = av_02.java_io_DataInputStream_a().readByte();
                        int n4 = 0;
                        if (by5 == 1) {
                            n4 = 1;
                        } else if (by5 == 2) {
                            n4 = 2;
                        }
                        am.var_a_bm_0_a = null;
                        am.a(n4, -1, 0, ai_0.kb, ai_0.kc, 0, 0, (short)-1, null);
                        return;
                    }
                    if (by3 == 5) {
                        short s = av_02.java_io_DataInputStream_a().readShort();
                        if (am.var_a_bm_0_a != null) {
                            bm_0 bm_03 = am.var_a_bm_0_a;
                            am.var_a_bm_0_a.rg = by2;
                            bm_03.ae = s;
                            bm_03.aK = ai_0.var_long_P;
                            return;
                        }
                    } else if (by3 == 4) {
                        byte by6 = av_02.java_io_DataInputStream_a().readByte();
                        byte by7 = av_02.java_io_DataInputStream_a().readByte();
                        if (am.var_a_bm_0_a != null) {
                            am.var_a_bm_0_a.f(by2, by6, by7);
                            return;
                        }
                    }
                }
            }
            catch (Exception exception) {}
            try {
                return;
            }
            catch (Exception exception) {}
        }
    }

    private void j(av_0 av_02) {
        block22: {
            try {
                byte by2 = av_02.java_io_DataInputStream_a().readByte();
                if (by2 == 0) {
                    short s;
                    c_0.a_c_0_a().var_short_p = s = av_02.java_io_DataInputStream_a().readShort();
                    aZ.a();
                    aZ.ex();
                    break block22;
                }
                if (by2 == 2) {
                    int n2 = av_02.java_io_DataInputStream_a().readInt();
                    byte by3 = av_02.java_io_DataInputStream_a().readByte();
                    by2 = (byte)av_02.java_io_DataInputStream_a().readShort();
                    String string = String.valueOf(by2) + "," + by3;
                    k.a("banner_" + by2, k.c);
                    ai_0.var_a_aq_d.put(String.valueOf(n2), string);
                    break block22;
                }
                if (by2 == 3) {
                    short s = av_02.java_io_DataInputStream_a().readShort();
                    aq_0.B(s);
                    G.B = s;
                    break block22;
                }
                if (by2 == 4) {
                    String string = av_02.java_io_DataInputStream_a().readUTF();
                    ai_0.M.b(string);
                    break block22;
                }
                if (by2 != 5) {
                    g_0.a(by2, av_02);
                    break block22;
                }
                String string = "\n|ChienTruong|Log: ";
                byte by4 = av_02.java_io_DataInputStream_a().readByte();
                if (by4 == 0) {
                    am.var_java_lang_String_ag = av_02.java_io_DataInputStream_a().readUTF();
                    byte by5 = av_02.java_io_DataInputStream_a().readByte();
                    am.mJ = by5;
                    am.mK = by5;
                    am.mL = by5 << 1;
                    am.dX = false;
                    string = String.valueOf(string) + "\tsub    0|  nCT_team= " + am.var_java_lang_String_ag + "|nCT_TeamA =" + am.mK + "  isPaint_CT=false \n";
                } else if (by4 == 1) {
                    by2 = (byte)av_02.java_io_DataInputStream_a().readInt();
                    am.var_byte_ao = by4 = av_02.java_io_DataInputStream_a().readByte();
                    am.var_long_ao = (long)(by2 * 1000) + af.a();
                    am.dX = true;
                    string = String.valueOf(string) + "\tsub    1 floor= " + by4 + "|timeBallte= " + by2 + "isPaint_CT=true \n";
                } else if (by4 == 2) {
                    am.mK = av_02.java_io_DataInputStream_a().readByte();
                    am.mJ = av_02.java_io_DataInputStream_a().readByte();
                    am.var_a_O_ab.aL();
                    int n3 = av_02.java_io_DataInputStream_a().readByte();
                    int n4 = 0;
                    while (n4 < n3) {
                        String string2 = "";
                        string2 = String.valueOf(string2) + av_02.java_io_DataInputStream_a().readByte() + "|";
                        string2 = String.valueOf(string2) + av_02.java_io_DataInputStream_a().readUTF() + "|";
                        string2 = String.valueOf(string2) + av_02.java_io_DataInputStream_a().readShort() + "|";
                        string2 = String.valueOf(string2) + av_02.java_io_DataInputStream_a().readInt();
                        am.var_a_O_ab.b(string2);
                        ++n4;
                    }
                    string = String.valueOf(string) + "\tsub   2|  A= " + am.mK + "|B =" + am.mJ + "  isPaint_CT=true \n";
                } else if (by4 == 3) {
                    aY aY2 = aY.a();
                    byte by6 = by2;
                    aY aY3 = aY2;
                    av_0 av_03 = null;
                    try {
                        try {
                            av_03 = new av_0(24);
                            av_03.java_io_DataOutputStream_a().writeByte(by6);
                            av_03.java_io_DataOutputStream_a().writeByte(by4);
                            u_0.b(" =====> SEND OPTION_HAT " + by6 + "_" + by4);
                            aY3.var_a_bI_a.q(av_03);
                        }
                        catch (Exception exception) {}
                    }
                    finally {
                        av_03.dk();
                    }
                    am.var_byte_ao = 0;
                    am.var_long_ao = 0L;
                    am.dX = false;
                    string = String.valueOf(string) + "\tsub    3|  isPaint_CT=false \n";
                } else if (by4 == 4) {
                    am.mN = av_02.java_io_DataInputStream_a().readByte();
                    am.mO = av_02.java_io_DataInputStream_a().readByte();
                }
                u_0.b(String.valueOf(string) + "END LOG CT.");
            }
            catch (Exception exception) {}
        }
    }

    private static void k(av_0 av_02) {
        try {
            short s = av_02.java_io_DataInputStream_a().readShort();
            int n2 = -1;
            try {
                n2 = av_02.java_io_DataInputStream_a().readByte();
            }
            catch (Exception exception) {}
            if (n2 == 0) {
                short s2 = av_02.java_io_DataInputStream_a().readShort();
                int n3 = 0;
                while (n3 < c_0.a_c_0_a().var_a_O_a.size()) {
                    aK aK2 = (aK)c_0.a_c_0_a().var_a_O_a.elementAt(n3);
                    if (aK2.Q == s) {
                        aK2.S = s2;
                        return;
                    }
                    ++n3;
                }
                return;
            }
            if (n2 == 1) {
                byte by2 = av_02.java_io_DataInputStream_a().readByte();
                int n4 = 0;
                while (n4 < c_0.a_c_0_a().var_a_O_a.size()) {
                    aK aK3 = (aK)c_0.a_c_0_a().var_a_O_a.elementAt(n4);
                    if (aK3.Q == s) {
                        int n5 = 0;
                        while (n5 < 20) {
                            k.a("Skills_" + aK3.a.K + "_" + by2 + "_" + n5, k.c);
                            ++n5;
                        }
                        return;
                    }
                    ++n4;
                }
                return;
            }
            if (n2 == -1) {
                aK aK4 = al.a(s);
                int n6 = 0;
                while (n6 < c_0.a_c_0_a().var_a_O_a.size()) {
                    if (((aK)c_0.a_c_0_a().var_a_O_a.elementAt((int)n6)).a.K == aK4.a.K) {
                        c_0.a_c_0_a().var_a_O_a.setElementAt(aK4, n6);
                        break;
                    }
                    ++n6;
                }
                n6 = 0;
                while (n6 < c_0.a_c_0_a().var_a_O_b.size()) {
                    if (((aK)c_0.a_c_0_a().var_a_O_b.elementAt((int)n6)).a.K == aK4.a.K) {
                        c_0.a_c_0_a().var_a_O_b.setElementAt(aK4, n6);
                        break;
                    }
                    ++n6;
                }
                n6 = 0;
                while (n6 < am.var_a_aK_arr_d.length) {
                    if (am.var_a_aK_arr_d[n6] != null && am.var_a_aK_arr_d[n6].a.K == aK4.a.K) {
                        am.var_a_aK_arr_d[n6] = aK4;
                        break;
                    }
                    ++n6;
                }
                n6 = 0;
                while (n6 < am.var_a_aK_arr_c.length) {
                    if (am.var_a_aK_arr_c[n6] != null && am.var_a_aK_arr_c[n6].a.K == aK4.a.K) {
                        am.var_a_aK_arr_c[n6] = aK4;
                        break;
                    }
                    ++n6;
                }
                if (c_0.a_c_0_a().var_a_aK_a.a.K == aK4.a.K) {
                    c_0.a_c_0_a().var_a_aK_a = aK4;
                }
                am.var_a_R_a.a(String.valueOf(aA.fn) + aK4.a.H + aA.fo + aK4.og, 0);
                return;
            }
        }
        catch (Exception exception) {}
    }

    private static void a(byte n2, av_0 av_02) {
        block12: {
            try {
                int n3;
                String string;
                if (n2 != 127) break block12;
                ai_0.cy();
                aX.hk = string = av_02.java_io_DataInputStream_a().readUTF();
                aX.l(string);
                u_0.c(">>>>read.isEXTRA_LINK " + string);
                n2 = av_02.java_io_DataInputStream_a().readByte();
                u_0.c(">>>>read.isEXTRA_LINK  numSv: " + n2);
                if (n2 > 0) {
                    aX.n = new byte[n2];
                    aX.c = new c_0[n2];
                    n3 = 0;
                    while (n3 < n2) {
                        aX.n[n3] = av_02.java_io_DataInputStream_a().readByte();
                        u_0.c(String.valueOf(aX.ah[n3]) + ">>>>read.isEXTRA_LINK  typeClass: " + aX.n[n3]);
                        if (aX.n[n3] >= 0) {
                            aX.fc = true;
                            aX.c[n3] = new c_0();
                            aX.c[n3].var_int_D = aX.n[n3];
                            aX.c[n3].aB = av_02.java_io_DataInputStream_a().readShort();
                            aX.c[n3].aD = av_02.java_io_DataInputStream_a().readShort();
                            aX.c[n3].aC = av_02.java_io_DataInputStream_a().readShort();
                            aX.c[n3].aE = av_02.java_io_DataInputStream_a().readShort();
                            aX.c[n3].var_java_lang_String_h = av_02.java_io_DataInputStream_a().readUTF();
                        }
                        ++n3;
                    }
                }
                aX.dV();
                aX.fb = false;
                c_0.var_boolean_H = false;
                au_0.el = false;
                aX.fe = false;
                n3 = 0;
                boolean bl2 = false;
                try {
                    if (!x_0.b(x_0.N).equals("")) {
                        n3 = 1;
                    }
                    if (!x_0.b(String.valueOf(x_0.M) + aX.pw).equals("")) {
                        bl2 = true;
                    }
                }
                catch (Exception exception) {}
                if (!aX.fc && n3 == 0 && !bl2) {
                    aX.dU();
                    return;
                }
                if (x_0.int_a(aX.hn) == -1) {
                    y_0.bq = false;
                    ai_0.var_a_y_0_a.al();
                    return;
                }
                aX.b(x_0.int_a(aX.hn), false);
                if (aX.c != null && aX.c[aX.pw] != null) {
                    ai_0.var_a_ah_a.g(aX.c[aX.pw]);
                    return;
                }
                aX.dU();
                return;
            }
            catch (Exception exception) {
                u_0.c(">>>>read.isEXTRA_LINK  errr:");
                ai_0.var_a_y_0_a.al();
            }
        }
    }

    public static H a_H_a(av_0 av_02) {
        H h = null;
        try {
            int n2 = av_02.java_io_DataInputStream_a().readUnsignedByte();
            short s = av_02.java_io_DataInputStream_a().readShort();
            h = new H(n2, s);
        }
        catch (Exception exception) {
            u_0.b(">>>>read.ItemOption  errr:");
        }
        return h;
    }

    private void l(av_0 av_02) {
        try {
            byte by2 = av_02.java_io_DataInputStream_a().readByte();
            af.e(">>---read_cmdExtraBig-sub:" + by2 + "  " + av_02.java_io_DataInputStream_a().available());
            if (by2 == 0) {
                this.b(av_02.java_io_DataInputStream_a(), true);
                return;
            }
        }
        catch (Exception exception) {}
    }

    private static H readOption16(av_0 av_02) {
        int n2 = av_02.java_io_DataInputStream_a().readUnsignedShort();
        short s = av_02.java_io_DataInputStream_a().readShort();
        return new H(n2, s);
    }
}


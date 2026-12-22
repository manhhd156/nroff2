/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.O;
import a.a.H;
import a.a.m_0;
import a.a.o_0;
import a.a.r_0;
import a.aA;
import a.aE;
import a.aG;
import a.aU;
import a.aY;
import a.af;
import a.ai_0;
import a.am;
import a.au_0;
import a.aw_0;
import a.bO;
import a.bP;
import a.ba;
import a.bc_0;
import a.bl_0;
import a.c_0;
import a.p_0;
import a.q_0;
import a.u_0;
import a.x_0;
import a.y_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import main.GameMidlet;
import patch.SaveIsolation;

public final class aX
extends aG
implements aE {
    public static String[] ah;
    private static String[] ai;
    public static byte az;
    private static short[] l;
    private static int pt;
    public static boolean fb;
    public static byte[] m;
    public static byte[] n;
    public static c_0[] c;
    public static boolean fc;
    private bl_0[] b;
    private bl_0 W;
    private int pu;
    public static byte[] o;
    public static byte[] p;
    private static String he;
    private static String hf;
    private static String hg;
    private static String hh;
    private static String hi;
    private static String hj;
    public static String hk;
    public static boolean fd;
    public static String hl;
    public static boolean fe;
    private static int pv;
    private static long aE;
    private static String hm;
    public static int pw;
    public static boolean ff;
    public static int px;
    public static int py;
    public static int pz;
    public static boolean fg;
    private static bl_0 X;
    public static int pA;
    public static boolean fh;
    public static boolean fi;
    public static String hn;
    private static String ho;

    static {
        he = "V\u0169 tr\u1ee5 1:127.0.0.1:14445:0:0:0,V\u0169 tr\u1ee5 2:127.0.0.1:14445:0:0:0,V\u0169 tr\u1ee5 3:127.0.0.1:14445:0:0:0,V\u0169 tr\u1ee5 4:127.0.0.1:14445:0:0:0,V\u0169 tr\u1ee5 5:127.0.0.1:14445:0:0:0,V\u0169 tr\u1ee5 6:127.0.0.1:14445:0:0:0,V\u0169 tr\u1ee5 7:127.0.0.1:14445:0:0:0,V\u0169 tr\u1ee5 8:127.0.0.1:14445:0:0:0,V\u0169 tr\u1ee5 9:127.0.0.1:14445:0:0:0,V\u0169 tr\u1ee5 10:127.0.0.1:14445:0:0:0,V\u0169 tr\u1ee5 11:127.0.0.1:14445:0:0:0,V\u00f5 \u0111\u00e0i li\u00ean v\u0169 tr\u1ee5:127.0.0.1:14445:0:0:0,Universe 1:127.0.0.1:14445:1:0:0,Naga:127.0.0.1:14445:2:0:0,0,0";
        hf = "V\u0169 tr\u1ee5 1:127.0.0.1:14445:0:0:0,V\u0169 tr\u1ee5 2:127.0.0.1:14445:0:0:0,V\u0169 tr\u1ee5 3:127.0.0.1:14445:0:0:0,V\u0169 tr\u1ee5 4:127.0.0.1:14445:0:0:0,V\u0169 tr\u1ee5 5:127.0.0.1:14445:0:0:0,V\u0169 tr\u1ee5 6:127.0.0.1:14445:0:0:0,V\u0169 tr\u1ee5 7:127.0.0.1:14445:0:0:0,V\u0169 tr\u1ee5 8:127.0.0.1:14445:0:0:0,V\u0169 tr\u1ee5 9:127.0.0.1:14445:0:0:0,V\u0169 tr\u1ee5 10:127.0.0.1:14445:0:0:0,V\u0169 tr\u1ee5 11:127.0.0.1:14445:0:0:0,V\u00f5 \u0111\u00e0i li\u00ean v\u0169 tr\u1ee5:127.0.0.1:14445:0:0:0,Universe 1:127.0.0.1:14445:1:0:0,Naga:127.0.0.1:14445:2:0:0,0,0";
        hg = "Naga:127.0.0.1:14445:2:0:0,2,0";
        hh = "Naga:127.0.0.1:14445:2:0:0,2,0";
        hi = "Universe 1:127.0.0.1:14445:1:0:0,1,0";
        hj = "Universe 1:127.0.0.1:14445:1:0:0,1,0";
        hk = hf;
        hm = "NRlink3";
        fg = false;
        pA = -1;
        fi = true;
        hn = "svselect";
        ho = "NRlink_extra";
    }

    public aX() {
        boolean bl2;
        this.dI();
        if (!ai_0.cj) {
            pt = 0;
            this.dK();
        }
        am.l(-1, -1);
        am.kZ = 100;
        am.la = 200;
        if (this.W == null) {
            this.W = new bl_0("G\u1ecdi hotline", this, 13, null);
            this.W.tH = ai_0.jZ - 75;
            this.W.tI = af.jK == 1 && !ai_0.cj ? ai_0.ka - 20 : 8;
        }
        if (bl2 = false) {
            hk = hj;
            hk = af.jK == 1 ? hj : hi;
        } else {
            hk = hf;
            hk = af.jK == 1 ? hf : he;
        }
    }

    private void dI() {
        this.pu = 0;
        String string = x_0.b(x_0.N);
        if (string == null ? x_0.byte_arr_a(String.valueOf(x_0.M) + pw) != null : !string.equals("") || x_0.byte_arr_a(String.valueOf(x_0.M) + pw) != null) {
            this.pu = 1;
        }
        this.pu = r_0.a().au() ? 1 : 0;
        int n2 = 3 + this.pu;
        this.b = new bl_0[n2];
        int n3 = ai_0.kc - 15 * this.b.length + 28;
        int n4 = 0;
        while (n4 < this.b.length) {
            switch (n4) {
                case 0: {
                    this.b[0] = new bl_0("", this, 3, null);
                    if (string == null) {
                        this.b[0].hG = aA.gP;
                        if (x_0.byte_arr_a(String.valueOf(x_0.M) + pw) != null) {
                            this.b[0].hG = aA.aD;
                        }
                    } else if (string.equals("")) {
                        this.b[0].hG = aA.gP;
                        if (x_0.byte_arr_a(String.valueOf(x_0.M) + pw) != null) {
                            this.b[0].hG = aA.aD;
                        }
                    } else {
                        this.b[0].hG = String.valueOf(aA.gQ) + ": " + string;
                        if (this.b[0].hG.length() > 23) {
                            this.b[0].hG = this.b[0].hG.substring(0, 23);
                            this.b[0].hG = String.valueOf(this.b[0].hG) + "...";
                        }
                    }
                    H h = r_0.a().var_a_a_H_b;
                    if (r_0.a().au()) {
                        this.b[0].hG = "Ch\u01a1i ti\u1ebfp: " + h.r;
                        break;
                    }
                    this.b[0].hG = "Ch\u01a1i m\u1edbi";
                    break;
                }
                case 1: {
                    if (this.pu == 1) {
                        this.b[1] = new bl_0("Ch\u01a1i m\u1edbi", this, 30001, null);
                        break;
                    }
                    this.b[1] = new bl_0("\u0110\u1ed5i t\u00e0i kho\u1ea3n", this, 7, null);
                    break;
                }
                case 2: {
                    if (this.pu == 1) {
                        this.b[2] = new bl_0("\u0110\u1ed5i t\u00e0i kho\u1ea3n", this, 7, null);
                        break;
                    }
                    this.b[2] = new bl_0(aA.cU, this, 8, null);
                    break;
                }
                case 3: {
                    if (this.pu == 1) {
                        this.b[3] = new bl_0(aA.cU, this, 8, null);
                        break;
                    }
                    this.b[3] = new bl_0(aA.cU, this, 8, null);
                    break;
                }
                case 4: {
                    this.b[4] = new bl_0(aA.cU, this, 8, null);
                }
            }
            this.b[n4].tI = n3;
            this.b[n4].eZ();
            this.b[n4].tH = (ai_0.jZ - this.b[n4].tJ) / 2;
            n3 += 30;
            ++n4;
        }
    }

    public static void dJ() {
        aX.l(hk);
    }

    public static void l(String string) {
        String[] stringArray = u_0.a(string.trim(), ",", 0);
        u_0.c(">>> getServerList= " + string);
        aA.g(Byte.parseByte(stringArray[stringArray.length - 2]));
        ah = new String[stringArray.length - 2];
        ai = new String[stringArray.length - 2];
        l = new short[stringArray.length - 2];
        m = new byte[stringArray.length - 2];
        o = new byte[stringArray.length - 2];
        p = new byte[stringArray.length - 2];
        int n2 = 0;
        while (n2 < stringArray.length - 2) {
            String[] stringArray2 = u_0.a(stringArray[n2].trim(), ":", 0);
            aX.ah[n2] = stringArray2[0];
            aX.ai[n2] = stringArray2[1];
            aX.l[n2] = Short.parseShort(stringArray2[2]);
            aX.m[n2] = Byte.parseByte(stringArray2[3].trim());
            try {
                aX.o[n2] = Byte.parseByte(stringArray2[4].trim());
            }
            catch (Exception exception) {
                aX.o[n2] = 0;
            }
            try {
                aX.p[n2] = Byte.parseByte(stringArray2[5].trim());
            }
            catch (Exception exception) {
                aX.p[n2] = 0;
            }
            ++n2;
        }
        az = Byte.parseByte(stringArray[stringArray.length - 1]);
        u_0.c(">>> getServerList= serverPriority: " + az);
        aX.dM();
    }

    public final void a(q_0 q_02) {
        if (!fh) {
            q_02.p(0);
            q_02.e(0, 0, ai_0.jZ, ai_0.ka);
        } else {
            ai_0.aq(q_02);
        }
        bP.s.a(q_02, "v2.4.3(" + q_0.fT + ")", ai_0.jZ - 2, 17, 1, bP.o);
        try {
            String string = "";
            if (pA == 0) {
                String cfr_ignored_0 = String.valueOf(string) + ah[pw] + " disconnect";
            } else {
                String cfr_ignored_1 = String.valueOf(string) + ah[pw] + " connected";
            }
        }
        catch (Exception exception) {}
        if (fg && !fh) {
            bP.s.a(q_02, hl, ai_0.jZ - 2, 2, 1, bP.o);
        } else if (af.jK == 1 && !ai_0.cj) {
            bP.s.a(q_02, hl, ai_0.jZ - 2, ai_0.ka - 15, 1, bP.o);
        } else {
            bP.s.a(q_02, hl, ai_0.jZ - 2, 2, 1, bP.o);
        }
        if (!fh) {
            if (!ff) {
                q_02.a(au_0.bx, ai_0.kb, ai_0.kc - 32, 3);
                if (fg) {
                    if (X != null) {
                        X.aL(q_02);
                    }
                    q_02.f(0, 0, ai_0.jZ, ai_0.ka);
                    bP.c.a(q_02, String.valueOf(aA.bQ) + px + "%", ai_0.jZ / 2, ai_0.kc + 24, 2);
                    am.a(am.aC, am.aD, am.aE, ai_0.jZ / 2 - 50, ai_0.kc + 45, 100, 100.0f, q_02);
                    am.a(am.az, am.aA, am.aB, ai_0.jZ / 2 - 50, ai_0.kc + 45, 100, px, q_02);
                    return;
                }
                bP.c.a(q_02, aA.gK, ai_0.kb, ai_0.kc + 24, 2);
                if (X != null) {
                    X.aL(q_02);
                    return;
                }
            }
        } else {
            int n2 = ai_0.kc - 15 * this.b.length - 15;
            if (n2 < 25) {
                n2 = 25;
            }
            if (au_0.bx != null) {
                q_02.a(au_0.bx, ai_0.kb, n2, 3);
            }
            n2 = this.b.length;
            int n3 = 0;
            while (n3 < n2) {
                this.b[n3].aL(q_02);
                ++n3;
            }
            q_02.f(0, 0, ai_0.jZ, ai_0.ka);
        }
    }

    public final void void_d() {
        if (fe) {
            if (++pv == 50) {
                ai_0.var_a_aX_a.dR();
                fe = false;
            }
            if (pv == 100) {
                if (ai_0.var_a_au_0_a == null) {
                    ai_0.var_a_au_0_a = new au_0();
                }
                ai_0.var_a_au_0_a.df();
                aY.a().em();
                fe = false;
            }
        }
        int n2 = 0;
        while (n2 < this.b.length) {
            this.b[n2].gb = n2 == pt;
            ++n2;
        }
        if (++am.kZ > ai_0.jZ * 3 + 100) {
            am.kZ = 100;
        }
        if (!fh && (ff || px == 100)) {
            X = null;
        }
        super.void_d();
        if (!c_0.var_boolean_H && fh && fi && ai_0.var_a_aG_a == this) {
            if (!aw_0.a().P()) {
                if (af.a() <= aE) {
                    return;
                }
                aX.b(pw, true);
                aw_0.a().dG();
                aX.dT();
            }
            aE = af.a() + 5000L;
        }
    }

    private void dK() {
        u_0.c("load Screen= " + fh + " select= " + pt);
        this.N = fh ? new bl_0("", this, this.b[aX.pt].tG, null) : X;
    }

    public static void aB(q_0 q_02) {
    }

    public static void dL() {
    }

    public final void ak() {
        if (ai_0.cj) {
            if (this.W != null && this.W.Z()) {
                this.W.eY();
            }
            if (!fh) {
                if (X != null && X.Z()) {
                    X.eY();
                }
                super.ak();
                return;
            }
            int n2 = this.b.length;
            int n3 = 0;
            while (n3 < n2) {
                if (this.b[n3] != null && this.b[n3].Z()) {
                    this.b[n3].eY();
                }
                ++n3;
            }
        } else {
            if (af.jK == 1 && ai_0.var_boolean_arr_d[13]) {
                ai_0.var_boolean_arr_d[13] = false;
                this.W.eY();
            }
            if (fh) {
                int n4;
                if (ai_0.var_boolean_arr_d[8]) {
                    n4 = this.b.length - 1;
                    ai_0.var_boolean_arr_d[8] = false;
                    if (++pt > n4) {
                        pt = 0;
                    }
                    this.dK();
                }
                if (ai_0.var_boolean_arr_d[2]) {
                    n4 = this.b.length - 1;
                    ai_0.var_boolean_arr_d[2] = false;
                    if (--pt < 0) {
                        pt = n4;
                    }
                    this.dK();
                }
            }
        }
        super.ak();
    }

    private static void dM() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(aA.var_byte_au);
            dataOutputStream.writeByte(ah.length);
            int n2 = 0;
            while (n2 < ah.length) {
                dataOutputStream.writeUTF(ah[n2]);
                dataOutputStream.writeUTF(ai[n2]);
                dataOutputStream.writeShort(l[n2]);
                dataOutputStream.writeByte(m[n2]);
                try {
                    dataOutputStream.writeByte(o[n2]);
                }
                catch (Exception exception) {
                    dataOutputStream.writeByte(0);
                }
                try {
                    dataOutputStream.writeByte(p[n2]);
                }
                catch (Exception exception) {
                    dataOutputStream.writeByte(0);
                }
                ++n2;
            }
            dataOutputStream.writeByte(az);
            x_0.a(hm, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            p_0.aN();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static void dN() {
        byte[] byArray = x_0.byte_arr_a(hm);
        if (byArray == null) {
            aX.l(hk);
        } else {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
            DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
            try {
                aA.g(dataInputStream.readByte());
                int n2 = dataInputStream.readByte();
                ah = new String[n2];
                ai = new String[n2];
                l = new short[n2];
                m = new byte[n2];
                o = new byte[n2];
                p = new byte[n2];
                int n3 = 0;
                while (n3 < n2) {
                    aX.ah[n3] = dataInputStream.readUTF();
                    aX.ai[n3] = dataInputStream.readUTF();
                    aX.l[n3] = dataInputStream.readShort();
                    aX.m[n3] = dataInputStream.readByte();
                    try {
                        aX.o[n3] = dataInputStream.readByte();
                    }
                    catch (Exception exception) {
                        aX.o[n3] = 0;
                    }
                    try {
                        aX.p[n3] = dataInputStream.readByte();
                    }
                    catch (Exception exception) {
                        aX.p[n3] = 0;
                    }
                    ++n3;
                }
                az = dataInputStream.readByte();
                dataInputStream.close();
                p_0.aN();
            }
            catch (IOException iOException) {}
        }
    }

    public final void al() {
        SaveIsolation.boot();
        bO.fd();
        am.l(-1, -1);
        am.la = 200;
        am.kZ = 100;
        this.dI();
        aX.dP();
        fb = false;
        ai_0.var_a_au_0_a = null;
        String string = x_0.b(x_0.J);
        if ((string != null && string != "" ? Integer.parseInt(string) : -1) > 0) {
            fh = true;
        }
        ff = true;
        this.N = new bl_0("", this, this.b[aX.pt].tG, null);
        this.b[1 + this.pu].hG = "\u0110\u1ed5i t\u00e0i kho\u1ea3n";
        this.b[2 + this.pu].hG = aA.cU;
        c_0.var_boolean_H = false;
        af.cp();
        super.al();
    }

    public final void dO() {
        am.l(-1, -1);
        am.la = 200;
        am.kZ = 100;
        this.dI();
        aX.dP();
        fb = false;
        ai_0.var_a_au_0_a = null;
        String string = x_0.b(x_0.J);
        if ((string != null && string != "" ? Integer.parseInt(string) : -1) > 0) {
            fh = true;
        }
        ff = true;
        this.N = new bl_0("", this, this.b[aX.pt].tG, null);
        this.b[1 + this.pu].hG = "\u0110\u1ed5i t\u00e0i kho\u1ea3n";
        this.b[2 + this.pu].hG = aA.cU;
        super.al();
    }

    private static void dP() {
        fh = true;
        ba.pY = 0;
        ai_0.x(0);
        System.out.println(">> OFFLINE LOGIN: native J2ME parallax b00-b03 ready");
    }

    public final void dQ() {
        if (ai_0.var_a_aX_a == null) {
            ai_0.var_a_aX_a = new aX();
        }
        pz = 0;
        px = 0;
        fd = true;
        ai_0.var_a_aX_a.dS();
        fg = false;
        aX.X.gb = true;
        this.N = new bl_0("", this, 2, null);
    }

    public final void dR() {
        ai_0.g(aA.bO);
        aw_0.a().dG();
        GameMidlet.var_java_lang_String_a = ai[pw];
        GameMidlet.var_int_a = l[pw];
        x_0.b(hn, pw);
        if (m[pw] != aA.var_byte_au) {
            aA.g(m[pw]);
        }
        au_0.am = ah[pw];
        this.dI();
        fh = true;
        pA = -1;
        fi = true;
    }

    public final void a(int n2, Object object) {
        int n3;
        if (n2 == 7) {
            m_0.fr();
            return;
        }
        u_0.c("perform trong ServerListScreen" + n2);
        if (n2 == 1000) {
            ai_0.cs();
        }
        if (n2 == 1 || n2 == 4) {
            aw_0.a().dG();
            fi = false;
            fh = true;
            pA = 0;
            fg = false;
            x_0.aQ();
            this.al();
        }
        if (n2 == 2) {
            fd = false;
            X = new bl_0(aA.gL, this, 4, null);
            new bl_0(aA.gL, this, 4, null).tH = ai_0.jZ / 2 - aG.nW / 2;
            aX.X.tI = ai_0.kc + 65;
            this.O = null;
            if (!ai_0.cj) {
                aX.X.tH = ai_0.jZ / 2 - aG.nW / 2;
                aX.X.tI = ai_0.ka - aG.nX - 1;
            }
            this.N = new bl_0("", this, 4, null);
            if (!fg) {
                aY.a().b((byte)1, null);
                if (!ai_0.cj) {
                    aX.X.gb = true;
                    this.N = new bl_0("", this, 4, null);
                }
                fg = true;
            }
        }
        if (n2 == 3) {
            if (r_0.a().au()) {
                System.out.println(">> OFFLINE LOGIN: continue saved player");
                o_0.fJ();
            } else {
                System.out.println(">> OFFLINE LOGIN: create new player");
                bc_0.a().al();
            }
        }
        if (n2 == 10100) {
            if (ai_0.var_a_au_0_a == null) {
                ai_0.var_a_au_0_a = new au_0();
            }
            ai_0.var_a_au_0_a.al();
            ai_0.cs();
            aY.a().r("");
            u_0.c("tao user ao");
            ai_0.cz();
            au_0.am = ah[pw];
        }
        if (n2 == 30001) {
            String string = r_0.a().var_a_a_H_b == null ? "" : r_0.a().var_a_a_H_b.r;
            ai_0.b("Ch\u01a1i m\u1edbi s\u1ebd x\u00f3a to\u00e0n b\u1ed9 ti\u1ebfn tr\u00ecnh c\u1ee7a " + string + ".\nB\u1ea1n c\u00f3 ch\u1eafc mu\u1ed1n ti\u1ebfp t\u1ee5c?", new bl_0(aA.cn, this, 30002, null), new bl_0(aA.co, this, 16, null));
            return;
        }
        if (n2 == 30002) {
            aU.dE();
            ai_0.var_a_ak_0_a = null;
            r_0.a().fN();
            System.out.println(">> OFFLINE LOGIN: old player removed; opening create screen");
            bc_0.a().al();
            return;
        }
        if (n2 == 5) {
            aX.dJ();
            if (ah.length == 1) {
                return;
            }
            object = new O("");
            n3 = 0;
            while (n3 < ah.length) {
                ((O)object).b(new bl_0(ah[n3], this, 6, null));
                ++n3;
            }
            ai_0.var_a_aD_a.a((O)object);
            if (!ai_0.cj) {
                ai_0.var_a_aD_a.nE = pw;
            }
        }
        if (n2 == 6) {
            aX.b(ai_0.var_a_aD_a.nE, false);
            this.dR();
        }
        if (n2 == 7) {
            m_0.fr();
            return;
        }
        if (n2 == 8) {
            n3 = x_0.int_a("lowGraphic") == 1 ? 1 : 0;
            O o = new O("cau hinh");
            o.b(new bl_0(aA.aL, this, 9, null));
            o.b(new bl_0(aA.aM, this, 10, null));
            o.b(new bl_0(aA.aN, this, 16, null));
            ai_0.var_a_aD_a.a(o);
            ai_0.var_a_aD_a.nE = n3 != 0 ? 0 : 1;
        }
        if (n2 == 9) {
            x_0.b("lowGraphic", 1);
            System.out.println(">> OFFLINE GRAPHICS: low selected; restart required");
            ai_0.a(aA.dF, 8885, null);
        }
        if (n2 == 10) {
            x_0.b("lowGraphic", 0);
            System.out.println(">> OFFLINE GRAPHICS: high selected; restart required");
            ai_0.a(aA.dF, 8885, null);
        }
        if (n2 == 11) {
            if (ai_0.var_a_au_0_a == null) {
                ai_0.var_a_au_0_a = new au_0();
            }
            ai_0.var_a_au_0_a.al();
            String string = x_0.b(String.valueOf(x_0.M) + pw);
            if (string != null && !string.equals("")) {
                ai_0.var_a_au_0_a.et = true;
                ai_0.cs();
                aY.a().dX();
                aY.a().a(string, "", "2.4.3", (byte)1);
            } else {
                aY.a().r("");
            }
            ai_0.g(aA.bO);
            u_0.c("tao user ao");
        }
        if (n2 == 12) {
            GameMidlet.var_main_GameMidlet_a.a();
        }
        if (n2 == 13 && (!fg || fh)) {
            switch (af.jK) {
                case 1: {
                    af.cq();
                }
            }
        }
        if (n2 == 14) {
            aU.dE();
            ai_0.var_a_ak_0_a = null;
            return;
        }
        if (n2 == 15) {
            aU.dE();
            ai_0.var_a_ak_0_a = null;
            return;
        }
        if (n2 == 16) {
            aU.dE();
            ai_0.var_a_ak_0_a = null;
        }
        if (n2 == 17) {
            if (ai_0.var_a_y_0_a == null) {
                ai_0.var_a_y_0_a = new y_0();
            }
            ai_0.var_a_y_0_a.al();
        }
        if (n2 == 18) {
            ai_0.cy();
            aU.dE();
            if (ai_0.var_a_y_0_a == null) {
                ai_0.var_a_y_0_a = new y_0();
            }
            ai_0.var_a_y_0_a.al();
        }
        if (n2 == 19) {
            if (af.jK == 1) {
                aU.dE();
                ai_0.var_a_ak_0_a = null;
                return;
            }
            pA = 0;
            fi = true;
        }
    }

    public final void dS() {
        am.kZ = 0;
        am.la = 0;
        this.dI();
        fh = false;
        px = 0;
        ff = false;
        fg = false;
        pz = 0;
        c_0.var_boolean_H = false;
        if (!fh) {
            X = new bl_0(aA.gM, this, 2, null);
            new bl_0(aA.gM, this, 2, null).gb = true;
            aX.X.tH = ai_0.jZ / 2 - aG.nW / 2;
            aX.X.tI = ai_0.kc + 45;
            if (aX.X.tI > ai_0.ka - 26) {
                aX.X.tI = ai_0.ka - 26;
            }
        }
        if (!ai_0.cj) {
            pt = 0;
            this.dK();
        }
        super.al();
    }

    public static void dT() {
        GameMidlet.var_java_lang_String_a = ai[pw];
        GameMidlet.var_int_a = l[pw];
        aA.g(m[pw]);
        au_0.am = ah[pw];
        ai_0.cs();
    }

    public static void b(int n2, boolean bl2) {
        pw = n2;
        if (bl2) {
            x_0.b(hn, pw);
            u_0.b("2>>>saveRMSInt:  RMS_svselect == " + pw);
        }
    }

    public static void dU() {
        System.out.println(">>>> OFFLINE: skip connection bootstrap");
    }

    public static void dV() {
        if (n != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeByte((byte)n.length);
                int n2 = 0;
                while (n2 < n.length) {
                    dataOutputStream.writeByte(n[n2]);
                    if (n[n2] >= 0 && c != null && c[n2] != null) {
                        dataOutputStream.writeShort((short)aX.c[n2].aB);
                        dataOutputStream.writeShort((short)aX.c[n2].aD);
                        dataOutputStream.writeShort((short)aX.c[n2].aC);
                        dataOutputStream.writeShort((short)aX.c[n2].aE);
                        dataOutputStream.writeUTF(aX.c[n2].var_java_lang_String_h);
                    }
                    ++n2;
                }
                x_0.a(ho, byteArrayOutputStream.toByteArray());
                dataOutputStream.close();
                p_0.aN();
            }
            catch (Exception exception) {}
        }
    }
}


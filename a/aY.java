/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.O;
import a.a.aa;
import a.a.e_0;
import a.a.f_0;
import a.a.h_0;
import a.a.l;
import a.a.o_0;
import a.a.r_0;
import a.a.x_0;
import a.aA;
import a.aV;
import a.ab;
import a.af;
import a.ai_0;
import a.am;
import a.ar;
import a.av_0;
import a.aw_0;
import a.bI;
import a.bj;
import a.c_0;
import a.m;
import a.q_0;
import a.u_0;
import java.io.IOException;
import java.io.InputStream;
import patch.BG;
import patch.BadgeSystem;
import patch.CC;
import patch.CDRD;
import patch.CH;
import patch.CR;
import patch.CollectionScopeEntry;
import patch.DH23;
import patch.DT;
import patch.GC;
import patch.LegendQuest;
import patch.NamekCycle;
import patch.NamekPickupGuard;
import patch.OfflineFlag;
import patch.OfflineZone;
import patch.PT;
import patch.SwitchCooldown;
import patch.WukongMountain;

public final class aY {
    bI var_a_bI_a = aw_0.a();
    private static aY var_a_aY_a;
    public static long aF;
    public static long aG;
    public static long aH;
    public static long aI;
    public static boolean fj;

    public static aY a() {
        if (var_a_aY_a == null) {
            var_a_aY_a = new aY();
        }
        return var_a_aY_a;
    }

    public final void D(int n2) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(18);
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void a(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(42);
            av_02.java_io_DataOutputStream_a().writeUTF(string);
            av_02.java_io_DataOutputStream_a().writeUTF(string2);
            av_02.java_io_DataOutputStream_a().writeUTF(string3);
            av_02.java_io_DataOutputStream_a().writeUTF(string4);
            av_02.java_io_DataOutputStream_a().writeUTF(string5);
            av_02.java_io_DataOutputStream_a().writeUTF(string6);
            av_02.java_io_DataOutputStream_a().writeUTF(string7);
            av_02.java_io_DataOutputStream_a().writeUTF(string8);
            av_02.java_io_DataOutputStream_a().writeUTF(string9);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void a(byte by2, O o) {
        u_0.c("combine");
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-81);
            av_02.java_io_DataOutputStream_a().writeByte(1);
            av_02.java_io_DataOutputStream_a().writeByte(o.size());
            int n2 = 0;
            while (n2 < o.size()) {
                av_02.java_io_DataOutputStream_a().writeByte(((ab)o.elementAt((int)n2)).jj);
                u_0.c("gui id " + ((ab)o.elementAt((int)n2)).jj);
                ++n2;
            }
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void a(byte by2, int n2, byte by3, int n3) {
        u_0.c("giao dich action = " + by2);
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-86);
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            if (by2 == 0 || by2 == 1) {
                av_02.java_io_DataOutputStream_a().writeInt(n2);
            }
            if (by2 == 2) {
                u_0.c("gui len indxe =" + by3 + " num= " + n3);
                av_02.java_io_DataOutputStream_a().writeByte(by3);
                av_02.java_io_DataOutputStream_a().writeInt(n3);
            }
            if (by2 == 4) {
                av_02.java_io_DataOutputStream_a().writeByte(by3);
            }
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void a(bj[] bjArray) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-125);
            av_02.java_io_DataOutputStream_a().writeByte(bjArray.length);
            int n2 = 0;
            while (n2 < bjArray.length) {
                av_02.java_io_DataOutputStream_a().writeUTF(bjArray[n2].d());
                ++n2;
            }
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void h(byte by2) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(112);
            av_02.java_io_DataOutputStream_a().writeByte(0);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void a(char c2) {
        u_0.c("cap char c= " + c2);
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-85);
            av_02.java_io_DataOutputStream_a().writeChar(c2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void a(byte by2, int n2) {
        u_0.c("add friend");
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-80);
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            if (n2 != -1) {
                av_02.java_io_DataOutputStream_a().writeInt(n2);
            }
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void E(int n2) {
        u_0.c("get ngoc");
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-76);
            av_02.java_io_DataOutputStream_a().writeByte(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void F(int n2) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-79);
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void i(byte by2) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-62);
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void j(byte by2) {
        u_0.c("Skill not focus so " + by2);
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-45);
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void G(int n2) {
        av_0 av_02 = null;
        try {
            u_0.c("CLAN DONATE");
            av_02 = new av_0(-54);
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void a(int n2, String string, int n3) {
        av_0 av_02 = null;
        try {
            u_0.c("CLAN MESSAGE");
            av_02 = new av_0(-51);
            av_02.java_io_DataOutputStream_a().writeByte(n2);
            if (n2 == 0) {
                av_02.java_io_DataOutputStream_a().writeUTF(string);
            }
            if (n2 == 2) {
                av_02.java_io_DataOutputStream_a().writeInt(n3);
            }
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void a(byte by2, byte by3, byte by4, short s) {
        if (c_0.a_c_0_a().var_int_w != 14) {
            av_0 av_02 = null;
            try {
                av_02 = new av_0(-43);
                av_02.java_io_DataOutputStream_a().writeByte(by2);
                av_02.java_io_DataOutputStream_a().writeByte(by3);
                av_02.java_io_DataOutputStream_a().writeByte(by4);
                if (by4 == -1) {
                    av_02.java_io_DataOutputStream_a().writeShort(s);
                }
                this.var_a_bI_a.q(av_02);
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            finally {
                av_02.dk();
            }
        }
    }

    public final void b(int n2, byte by2) {
        u_0.c("JOIN CLAN " + n2);
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-49);
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void H(int n2) {
        u_0.c("MEMBER CLAN " + n2);
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-50);
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void m(String string) {
        u_0.c("send SEARCH CLAN " + string);
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-47);
            av_02.java_io_DataOutputStream_a().writeUTF(string);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void c(int n2, byte by2) {
        u_0.c("REMOTE CLAN id = " + n2 + " role= " + by2);
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-56);
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void dW() {
        u_0.c("LEAVE CLAN");
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-55);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void a(byte by2, int n2, int n3, int n4) {
        u_0.c("invite action = " + by2 + "layerid= " + n2 + " clanID= " + n3 + " code= " + n4);
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-57);
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            if (by2 == 0) {
                av_02.java_io_DataOutputStream_a().writeInt(n2);
            }
            if (by2 == 1 || by2 == 2) {
                av_02.java_io_DataOutputStream_a().writeInt(n3);
                av_02.java_io_DataOutputStream_a().writeInt(n4);
            }
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void a(byte by2, int n2, String string) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-46);
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            if (by2 == 2 || by2 == 4) {
                av_02.java_io_DataOutputStream_a().writeShort((short)n2);
                av_02.java_io_DataOutputStream_a().writeUTF(string);
                u_0.c("SEND SLOGAN= " + string);
            }
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void c(byte by2, byte by3) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-40);
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            av_02.java_io_DataOutputStream_a().writeByte(by3);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public static av_0 a(byte by2) throws IOException {
        av_0 av_02 = new av_0(-29);
        av_02.java_io_DataOutputStream_a().writeByte(by2);
        return av_02;
    }

    private static av_0 b(byte by2) throws IOException {
        av_0 av_02 = new av_0(-28);
        av_02.java_io_DataOutputStream_a().writeByte(by2);
        return av_02;
    }

    public final void dX() {
        if (a.x_0.int_a(a.x_0.K) != -1) {
            af.jK = a.x_0.int_a(a.x_0.K);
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
            InputStream inputStream = this.getClass().getResourceAsStream("res\\info");
            if (inputStream != null) {
                inputStream.read(null);
                av_02.java_io_DataOutputStream_a().writeShort((null).length);
                av_02.java_io_DataOutputStream_a().write(null);
                u_0.b("write " + (null).length + "|" + "2.4.3");
            }
            this.var_a_bI_a.q(av_02);
            av_02.dk();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public final void dY() {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-120);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
        }
        finally {
            aF = af.a();
            av_02.dk();
        }
    }

    public final void dZ() {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-121);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
        }
        finally {
            aG = af.a();
            av_02.dk();
        }
    }

    public final void a(String string, String string2, String string3, byte by2) {
        u_0.c("Login " + string + " " + string2 + " " + string3);
        try {
            av_0 av_02 = aY.a((byte)0);
            av_02.java_io_DataOutputStream_a().writeUTF(string);
            av_02.java_io_DataOutputStream_a().writeUTF(string2);
            av_02.java_io_DataOutputStream_a().writeUTF(string3);
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            av_02.java_io_DataOutputStream_a().writeByte(aA.var_byte_au);
            this.var_a_bI_a.q(av_02);
            av_02.dk();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public final void a(String string, String string2, String string3, String string4) {
        u_0.c("Request Register " + string + " " + string2 + " " + string4);
        try {
            av_0 av_02 = aY.a((byte)1);
            av_02.java_io_DataOutputStream_a().writeUTF(string);
            av_02.java_io_DataOutputStream_a().writeUTF(string2);
            if (string3 != null && !string3.equals("")) {
                av_02.java_io_DataOutputStream_a().writeUTF(string3);
                av_02.java_io_DataOutputStream_a().writeUTF("a");
            }
            this.var_a_bI_a.q(av_02);
            av_02.dk();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public final void ea() {
        av_0 av_02 = new av_0(-23);
        this.var_a_bI_a.q(av_02);
        av_02.dk();
    }

    public final void k(byte by2) {
        av_0 av_02 = new av_0(-34);
        try {
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            this.var_a_bI_a.q(av_02);
            av_02.dk();
        }
        catch (Exception exception) {}
    }

    public final void I(int n2) {
        if (!SwitchCooldown.beginZoneChange(n2)) {
            return;
        }
        OfflineZone.selectIndex(n2);
    }

    public final void J(int n2) {
        av_0 av_02 = new av_0(-78);
        try {
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            this.var_a_bI_a.q(av_02);
            av_02.dk();
        }
        catch (Exception exception) {}
    }

    public final void eb() {
        x_0.gK();
        h_0.fx();
        c_0.a_c_0_a().ar = c_0.a_c_0_a().var_int_p;
        c_0.a_c_0_a().as = c_0.a_c_0_a().var_int_q;
    }

    public final void b(String string, int n2, int n3) {
        u_0.c("name= " + string + " gender= " + n2 + " hair=" + n3);
        System.out.println(">> OFFLINE CREATE CHARACTER DIRECT: " + string);
        if (r_0.a().au()) {
            System.out.println(">> OFFLINE: ignored duplicate create; keeping saved player");
            o_0.fJ();
            return;
        }
        if (string == null) {
            string = "";
        }
        if (string.length() < 5 || string.length() > 10) {
            ai_0.f("T\u00ean nh\u00e2n v\u1eadt ph\u1ea3i t\u1eeb 5 \u0111\u1ebfn 10 k\u00fd t\u1ef1");
            return;
        }
        r_0.a().a(string, (byte)n2, n3);
        o_0.fJ();
    }

    public final void K(int n2) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(11);
            av_02.java_io_DataOutputStream_a().writeByte(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void a(byte by2, byte by3, short s) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(7);
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            av_02.java_io_DataOutputStream_a().writeByte(by3);
            av_02.java_io_DataOutputStream_a().writeShort(s);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void a(byte by2, int n2, int n3) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(6);
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            av_02.java_io_DataOutputStream_a().writeShort(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void L(int n2) {
        u_0.c(String.valueOf(c_0.a_c_0_a().var_java_lang_String_h) + " SELECT SKILL " + n2);
        av_0 av_02 = null;
        try {
            av_02 = new av_0(34);
            av_02.java_io_DataOutputStream_a().writeShort(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void d(short s) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-66);
            av_02.java_io_DataOutputStream_a().writeShort(s);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void ec() {
        OfflineZone.fill();
    }

    public final void a(short s, byte by2) {
        u_0.c("confirme menu=" + by2 + " npc= " + s);
        av_0 av_02 = null;
        try {
            av_02 = new av_0(32);
            av_02.java_io_DataOutputStream_a().writeShort(s);
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void M(int n2) {
        u_0.c("npc id" + n2);
        av_0 av_02 = null;
        try {
            av_02 = new av_0(33);
            av_02.java_io_DataOutputStream_a().writeShort(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void c(int n2, int n3, int n4) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(22);
            av_02.java_io_DataOutputStream_a().writeByte(n2);
            av_02.java_io_DataOutputStream_a().writeByte(n3);
            av_02.java_io_DataOutputStream_a().writeByte(n4);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void e(short s) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(27);
            av_02.java_io_DataOutputStream_a().writeShort(s);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void a(short s, String string) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(88);
            av_02.java_io_DataOutputStream_a().writeShort(s);
            av_02.java_io_DataOutputStream_a().writeUTF(string);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void a(ab[] abArray) {
        ai_0.var_a_ah_0_a.cfr_renamed_0();
        av_0 av_02 = null;
        try {
            av_02 = new av_0(13);
            int n2 = 0;
            while (n2 < abArray.length) {
                if (abArray[n2] != null) {
                    av_02.java_io_DataOutputStream_a().writeByte(abArray[n2].jj);
                }
                ++n2;
            }
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void N(int n2) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(37);
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void ed() {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(50);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void a(O o, O o2, int n2) {
        block19: {
            try {
                u_0.c("SEND ATTACT vChar=  " + o2.size());
                av_0 av_02 = null;
                if (n2 == 0) break block19;
                if (o.size() > 0 && o2.size() > 0) {
                    aV aV2;
                    if (n2 == 1) {
                        av_02 = new av_0(-4);
                    } else if (n2 == 2) {
                        av_02 = new av_0(67);
                    }
                    av_02.java_io_DataOutputStream_a().writeByte(o.size());
                    int n3 = 0;
                    while (n3 < o.size()) {
                        aV2 = (m)o.elementAt(n3);
                        av_02.java_io_DataOutputStream_a().writeByte(aV2.cF);
                        ++n3;
                    }
                    n3 = 0;
                    while (n3 < o2.size()) {
                        aV2 = (c_0)o2.elementAt(n3);
                        if (aV2 != null) {
                            av_02.java_io_DataOutputStream_a().writeInt(((c_0)aV2).var_int_y);
                        } else {
                            av_02.java_io_DataOutputStream_a().writeInt(-1);
                        }
                        ++n3;
                    }
                } else if (o.size() > 0) {
                    u_0.c("PLAYER ATTACK NPC");
                    av_02 = new av_0(54);
                    int n4 = 0;
                    while (n4 < o.size()) {
                        m m2 = (m)o.elementAt(n4);
                        if (!m2.aJ) {
                            av_02.java_io_DataOutputStream_a().writeByte(m2.cF);
                        } else {
                            av_02.java_io_DataOutputStream_a().writeByte(-1);
                            av_02.java_io_DataOutputStream_a().writeInt(m2.cF);
                        }
                        ++n4;
                    }
                } else if (o2.size() > 0) {
                    u_0.c("player attack player ");
                    av_02 = new av_0(-60);
                    int n5 = 0;
                    while (n5 < o2.size()) {
                        c_0 c_02 = (c_0)o2.elementAt(n5);
                        av_02.java_io_DataOutputStream_a().writeInt(c_02.var_int_y);
                        ++n5;
                    }
                }
                av_02.java_io_DataOutputStream_a().writeByte((byte)c_0.a_c_0_a().var_int_x);
                if (av_02 != null) {
                    this.var_a_bI_a.q(av_02);
                }
            }
            catch (Exception exception) {}
        }
    }

    public final void O(int n2) {
        if (NamekPickupGuard.block(n2)) {
            return;
        }
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-20);
            av_02.java_io_DataOutputStream_a().writeShort(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void ee() {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-15);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void ef() {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-16);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void n(String string) {
        Object object;
        BadgeSystem.onLocalChat(string);
        if ("tuy y".equals(string) || "t\u00f9y \u00fd".equals(string)) {
            l.zzDiscCombatMode = 0;
            c_0 c_02 = l.f();
            if (c_02 != null) {
                c_02.a("Tu\u00e2n l\u1ec7nh th\u01b0a s\u01b0 ph\u1ee5");
            }
            return;
        }
        if (("chuong".equals(string) || "ch\u01b0\u1edfng".equals(string) || "dam".equals(string) || "d\u1ea5m".equals(string)) && (object = l.f()) != null) {
            ((c_0)object).a("Tu\u00e2n l\u1ec7nh th\u01b0a s\u01b0 ph\u1ee5");
        }
        if ("chuong".equals(string)) {
            l.zzDiscCombatMode = 1;
            return;
        }
        if ("ch\u01b0\u1edfng".equals(string)) {
            l.zzDiscCombatMode = 1;
            return;
        }
        if ("dam".equals(string)) {
            l.zzDiscCombatMode = 2;
            return;
        }
        if ("d\u1ea5m".equals(string)) {
            l.zzDiscCombatMode = 2;
            return;
        }
        if ("dtime".equals(string)) {
            CR.debugClearTime();
            GC.debugClearTime();
            CC.debugClearTime();
            CH.debugClearTime();
            BG.debugClearTime();
            DH23.debugClearTime();
            PT.debugClearTime();
            DT.debugClearTime();
            WukongMountain.debugClearTime();
            NamekCycle.debugClearTime();
            CR.tick();
            GC.tick();
            CC.tick();
            CH.tick();
            CDRD.debugClearTime();
            e_0.B("DTime: da xoa thoi gian cho boss, DHVT23, Commeson, Doanh trai, Ngu Hanh Son, Rong Namek va CDRD.");
            return;
        }
        if (string.startsWith("dmap ")) {
            block18: {
                try {
                    int n2 = Integer.parseInt(string.substring(5).trim());
                    if (!aa.debugWarp(n2, 60, 336)) break block18;
                    return;
                }
                catch (Exception exception) {
                    e_0.B("Cu phap: dmap <id map>");
                    return;
                }
            }
            e_0.B("Map ID khong ton tai hoac khong the di chuyen.");
            return;
        }
        if ("__nv29_disabled__".equals(string)) {
            LegendQuest.resetForTest();
            return;
        }
        if ("devtest".equals(string)) {
            f_0.fr();
            return;
        }
        object = null;
        try {
            u_0.c("Send chat " + string);
            object = new av_0(44);
            ((av_0)object).java_io_DataOutputStream_a().writeUTF(string);
            this.var_a_bI_a.q((av_0)object);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            ((av_0)object).dk();
        }
    }

    public final void eg() {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-87);
            this.var_a_bI_a = aw_0.b().P() && !aw_0.b().eY ? aw_0.b() : aw_0.a();
            this.var_a_bI_a.q(av_02);
            this.var_a_bI_a = aw_0.a();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void eh() {
        av_0 av_02 = null;
        try {
            av_02 = aY.b((byte)6);
            this.var_a_bI_a = aw_0.b().P() && !aw_0.b().eY ? aw_0.b() : aw_0.a();
            this.var_a_bI_a.q(av_02);
            this.var_a_bI_a = aw_0.a();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void ei() {
        av_0 av_02 = null;
        try {
            av_02 = aY.b((byte)7);
            this.var_a_bI_a = aw_0.b().P() && !aw_0.b().eY ? aw_0.b() : aw_0.a();
            this.var_a_bI_a.q(av_02);
            this.var_a_bI_a = aw_0.a();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void ej() {
        av_0 av_02 = null;
        try {
            av_02 = aY.b((byte)8);
            this.var_a_bI_a = aw_0.b().P() && !aw_0.b().eY ? aw_0.b() : aw_0.a();
            this.var_a_bI_a.q(av_02);
            this.var_a_bI_a = aw_0.a();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void ek() {
        av_0 av_02 = null;
        try {
            av_02 = aY.b((byte)13);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void o(String string) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(53);
            av_02.java_io_DataOutputStream_a().writeUTF(string);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void P(int n2) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(76);
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void Q(int n2) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(77);
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void a(byte by2, byte by3, int n2) {
        u_0.c("PLAYER VS PLAYER");
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-59);
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            av_02.java_io_DataOutputStream_a().writeByte(by3);
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void R(int n2) {
        av_0 av_02 = null;
        try {
            av_02 = aY.b((byte)10);
            av_02.java_io_DataOutputStream_a().writeByte(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void p(String string) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(17);
            av_02.java_io_DataOutputStream_a().writeUTF(string);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void d(String string, int n2) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-72);
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            av_02.java_io_DataOutputStream_a().writeUTF(string);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void q(String string) {
        if (!BadgeSystem.beforeWorldChat(string)) {
            return;
        }
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-71);
            av_02.java_io_DataOutputStream_a().writeUTF(string);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void d(String string, String string2) {
        av_0 av_02 = null;
        try {
            av_02 = aY.b((byte)16);
            av_02.java_io_DataOutputStream_a().writeUTF(string);
            av_02.java_io_DataOutputStream_a().writeUTF(string2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void e(String string, int n2) {
        av_0 av_02 = null;
        try {
            av_02 = aY.b((byte)18);
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            av_02.java_io_DataOutputStream_a().writeUTF(string);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void S(int n2) {
        ai_0.cs();
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-67);
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            this.var_a_bI_a = aw_0.b().P() && !aw_0.b().eY ? aw_0.b() : aw_0.a();
            this.var_a_bI_a.q(av_02);
            this.var_a_bI_a = aw_0.a();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void T(int n2) {
        av_0 av_02 = null;
        try {
            av_02 = aY.b((byte)37);
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void U(int n2) {
        av_0 av_02 = null;
        try {
            av_02 = aY.b((byte)41);
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void V(int n2) {
        av_0 av_02 = null;
        try {
            av_02 = aY.b((byte)39);
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void f(short s) {
        u_0.c("get image id= " + s);
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-32);
            av_02.java_io_DataOutputStream_a().writeShort(s);
            this.var_a_bI_a = aw_0.b().P() && !aw_0.b().eY ? aw_0.b() : aw_0.a();
            this.var_a_bI_a.q(av_02);
            this.var_a_bI_a = aw_0.a();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void el() {
        u_0.c("send map offline");
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-33);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void em() {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-38);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void W(int n2) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-38);
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
        }
        finally {
            av_02.dk();
        }
    }

    public final void en() {
        u_0.c("finishLoadMap");
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-39);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void X(int n2) {
        u_0.c("request bag image");
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-63);
            av_02.java_io_DataOutputStream_a().writeShort(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void r(String string) {
        u_0.c("Login 2");
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-101);
            av_02.java_io_DataOutputStream_a().writeUTF(string);
            av_02.java_io_DataOutputStream_a().writeByte(1);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void l(byte by2) {
        u_0.c("request magic tree");
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-34);
            av_02.java_io_DataOutputStream_a().writeByte(2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void q(int n2, int n3) {
        av_0 av_02 = null;
        try {
            av_0 av_03 = new av_0(-30);
            av_03.java_io_DataOutputStream_a().writeByte(16);
            av_02 = av_03;
            av_03.java_io_DataOutputStream_a().writeByte(n2);
            av_03.java_io_DataOutputStream_a().writeShort(n3);
            u_0.c("g\u1eedi t\u0103ng ti\u1ec1m n\u0103ng NUM= " + n3 + " type= " + n2);
            this.var_a_bI_a.q(av_03);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void b(byte by2, O o) {
        u_0.c("request resource action= " + by2);
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-74);
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            if (aw_0.b().P() && !aw_0.b().eY) {
                this.var_a_bI_a = aw_0.b();
            } else {
                fj = true;
                this.var_a_bI_a = aw_0.a();
            }
            this.var_a_bI_a.q(av_02);
            this.var_a_bI_a = aw_0.a();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void Y(int n2) {
        u_0.c("request magic tree");
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-91);
            av_02.java_io_DataOutputStream_a().writeByte(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void eo() {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-107);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void a(String string, byte by2) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-96);
            av_02.java_io_DataOutputStream_a().writeUTF(string);
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void Z(int n2) {
        u_0.c("GUI THACH DAUA");
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-118);
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void b(byte by2, int n2) {
        u_0.c("add friend");
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-99);
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            if (by2 == 1 || by2 == 2) {
                av_02.java_io_DataOutputStream_a().writeInt(n2);
            }
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void a(byte by2, int n2, byte by3, int n3, int n4) {
        av_0 av_02 = null;
        try {
            u_0.c("ki gui action= " + by2 + " item id= " + n2);
            av_02 = new av_0(-100);
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            if (by2 == 0) {
                av_02.java_io_DataOutputStream_a().writeShort(n2);
                av_02.java_io_DataOutputStream_a().writeByte(by3);
                av_02.java_io_DataOutputStream_a().writeInt(n3);
                av_02.java_io_DataOutputStream_a().writeInt(n4);
                u_0.c("ki gui so luong " + n4);
            }
            if (by2 == 1 || by2 == 2) {
                av_02.java_io_DataOutputStream_a().writeShort(n2);
            }
            if (by2 == 3) {
                av_02.java_io_DataOutputStream_a().writeShort(n2);
                av_02.java_io_DataOutputStream_a().writeByte(by3);
                av_02.java_io_DataOutputStream_a().writeInt(n3);
            }
            if (by2 == 4) {
                av_02.java_io_DataOutputStream_a().writeByte(by3);
                av_02.java_io_DataOutputStream_a().writeByte(n3);
                u_0.c("currTab= " + by3 + " page= " + n3);
            }
            if (by2 == 5) {
                av_02.java_io_DataOutputStream_a().writeShort(n2);
            }
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void d(byte by2, byte by3) {
        OfflineFlag.handle(by2, by3);
    }

    public final void aa(int n2) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-104);
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void m(byte by2) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-108);
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void ep() {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-105);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void n(byte by2) {
        av_0 av_02 = null;
        try {
            u_0.c("FUNSION");
            av_02 = new av_0(125);
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void b(O o) {
        av_0 av_02 = null;
        try {
            u_0.c("IMAGE SOURCE size= " + o.size());
            av_02 = new av_0(-111);
            av_02.java_io_DataOutputStream_a().writeShort(o.size());
            if (o.size() > 0) {
                int n2 = 0;
                while (n2 < o.size()) {
                    u_0.c("gui len str " + ((ar)o.elementAt((int)n2)).al);
                    av_02.java_io_DataOutputStream_a().writeUTF(((ar)o.elementAt((int)n2)).al);
                    ++n2;
                }
            }
            if (aw_0.b().P() && !aw_0.b().eY) {
                this.var_a_bI_a = aw_0.b();
            } else {
                this.var_a_bI_a = aw_0.a();
                fj = true;
            }
            this.var_a_bI_a.q(av_02);
            this.var_a_bI_a = aw_0.a();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void a(byte by2, int n2, byte[] byArray) {
        av_0 av_02 = null;
        try {
            u_0.c("SERVER DATA");
            av_02 = new av_0(-110);
            av_02.java_io_DataOutputStream_a().writeByte(1);
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            if (byArray != null) {
                n2 = byArray.length;
                av_02.java_io_DataOutputStream_a().writeShort(n2);
                av_02.java_io_DataOutputStream_a().write(byArray, 0, n2);
            }
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void e(byte[] byArray) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-113);
            int n2 = 0;
            while (n2 < am.var_a_aK_arr_d.length) {
                av_02.java_io_DataOutputStream_a().writeByte(byArray[n2]);
                ++n2;
            }
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void eq() {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-114);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void ab(int n2) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-30);
            av_02.java_io_DataOutputStream_a().writeByte(63);
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void a(int n2, short s) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-30);
            av_02.java_io_DataOutputStream_a().writeByte(64);
            av_02.java_io_DataOutputStream_a().writeInt(n2);
            av_02.java_io_DataOutputStream_a().writeShort(s);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void s(String string) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(66);
            av_02.java_io_DataOutputStream_a().writeUTF(string);
            u_0.c(">>>getGetImgByName = " + string);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void e(byte by2, byte by3) {
        av_0 av_02 = new av_0(-127);
        try {
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            if (by3 > 0) {
                av_02.java_io_DataOutputStream_a().writeByte(by3);
            }
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            av_02.dk();
        }
    }

    public final void r(int n2, int n3) {
        CollectionScopeEntry.handle(n2, n3);
    }

    public final void er() {
        av_0 av_02 = new av_0(69);
        try {
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
        }
        finally {
            av_02.dk();
        }
    }

    public final void a(byte by2, byte by3, short s, short s2) {
        av_0 av_02 = null;
        try {
            av_02 = new av_0(-45);
            av_02.java_io_DataOutputStream_a().writeByte(20);
            av_02.java_io_DataOutputStream_a().writeByte(by2);
            av_02.java_io_DataOutputStream_a().writeShort(c_0.a_c_0_a().var_int_p);
            av_02.java_io_DataOutputStream_a().writeShort(c_0.a_c_0_a().var_int_q);
            av_02.java_io_DataOutputStream_a().writeByte(by3);
            av_02.java_io_DataOutputStream_a().writeShort(s);
            av_02.java_io_DataOutputStream_a().writeShort(s2);
            this.var_a_bI_a.q(av_02);
            return;
        }
        catch (Exception exception) {
        }
        finally {
            av_02.dk();
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.O;
import a.a.ah;
import a.aZ;
import a.ai_0;
import a.am;
import a.aq_0;
import a.ax_0;
import a.ba;
import a.bd;
import a.bj_0;
import a.c_0;
import a.q_0;
import a.u_0;
import a.z_0;
import java.util.Random;
import patch.ServerGameClock;

public final class n
extends bj_0 {
    private int cP;
    private bd a;
    public static Random b = new Random(ServerGameClock.nowMillis());
    private int bV;
    private int cQ;
    private int cR;
    private int cp;
    private int cq;
    private int cS;
    private boolean aN = false;
    private long D;
    private long E;
    private c_0 h;
    private O l = new O("vDarts");
    private int cu = 0;
    private int cT = 0;
    private static int[] z;
    public static final int[] A;
    public static final byte[] g;

    static {
        int[] nArray = new int[18];
        nArray[1] = 15;
        nArray[2] = 37;
        nArray[3] = 52;
        nArray[4] = 75;
        nArray[5] = 105;
        nArray[6] = 127;
        nArray[7] = 142;
        nArray[8] = 165;
        nArray[9] = 195;
        nArray[10] = 217;
        nArray[11] = 232;
        nArray[12] = 255;
        nArray[13] = 285;
        nArray[14] = 307;
        nArray[15] = 322;
        nArray[16] = 345;
        nArray[17] = 370;
        z = nArray;
        int[] nArray2 = new int[16];
        nArray2[3] = 7;
        nArray2[4] = 6;
        nArray2[5] = 6;
        nArray2[6] = 6;
        nArray2[7] = 2;
        nArray2[8] = 2;
        nArray2[9] = 3;
        nArray2[10] = 3;
        nArray2[11] = 4;
        nArray2[12] = 5;
        nArray2[13] = 5;
        nArray2[14] = 5;
        nArray2[15] = 1;
        A = nArray2;
        byte[] byArray = new byte[25];
        byArray[1] = 1;
        byArray[2] = 2;
        byArray[3] = 1;
        byArray[5] = 1;
        byArray[6] = 2;
        byArray[7] = 1;
        byArray[9] = 1;
        byArray[10] = 2;
        byArray[11] = 1;
        byArray[13] = 1;
        byArray[14] = 2;
        byArray[15] = 1;
        byArray[17] = 1;
        byArray[18] = 2;
        byArray[19] = 1;
        byArray[21] = 1;
        byArray[22] = 2;
        byArray[23] = 1;
        g = byArray;
    }

    public static void a(int n2, int n3, boolean bl2, long l2, long l3, c_0 c_02, int n4) {
        bj_0.as.b(new n(n2, n3, bl2, l2, l3, c_02, n4));
    }

    private n(int n2, int n3, boolean bl2, long l2, long l3, c_0 c_02, int n4) {
        int n5;
        this.a = am.var_a_bd_arr_a[n4];
        this.cp = n2;
        this.cq = n3;
        this.D = l2;
        this.E = l3;
        this.h = c_02;
        this.cP = this.a.qh;
        this.bV = n5 = u_0.a(c_02.var_int_p - n2, c_02.var_int_q - n3);
        this.cQ = this.cP * u_0.e(n5) >> 10;
        this.cR = this.cP * u_0.d(n5) >> 10;
        if (n2 >= am.kZ && n2 <= am.kZ + ai_0.jZ) {
            aZ.a();
        }
    }

    public final void d() {
        int n2 = 0;
        while (n2 < this.a.ac) {
            if (this.a.m.length > 0) {
                this.l.b(new z_0(this.cp, this.cq));
            }
            this.cu = (this.h != null ? this.h.var_int_p : 0) - this.cp;
            this.cT = (this.h != null ? this.h.var_int_q : 0) - 10 - this.cq;
            int n3 = 60;
            if (ba.pU == 0) {
                n3 = 600;
            }
            ++this.cS;
            if (this.h != null && (this.h.var_int_w == 5 || this.h.var_int_w == 14) || this.h == null) {
                this.cp += ((this.h != null ? this.h.var_int_p : 0) - this.cp) / 2;
                this.cq += ((this.h != null ? this.h.var_int_q : 0) - this.cq) / 2;
            }
            if (u_0.j(this.cu) < 16 && u_0.j(this.cT) < 16 || this.cS > n3) {
                if (this.h != null && this.h.var_int_y >= 0 && this.E != -1L) {
                    if (this.E != -100L) {
                        this.h.a(this.D, this.E, false, true);
                    } else {
                        ax_0.a(80, this.h, 1);
                    }
                }
                bj_0.as.a(this);
                if (this.E != -100L) {
                    ax_0.a(81, this.h, 1);
                    if (this.cp >= am.kZ && this.cp <= am.kZ + ai_0.jZ) {
                        aZ.a();
                        ah.s(17, 50);
                    }
                }
            }
            if (Math.abs((n3 = u_0.a(this.cu, this.cT)) - this.bV) < 90 || this.cu * this.cu + this.cT * this.cT > 4096) {
                this.bV = Math.abs(n3 - this.bV) < 15 ? n3 : ((n3 - this.bV < 0 || n3 - this.bV >= 180) && n3 - this.bV >= -180 ? u_0.f(this.bV - 15) : u_0.f(this.bV + 15));
            }
            if (this.cP < 8192) {
                this.cP += 1024;
            }
            this.cQ = this.cP * u_0.e(this.bV) >> 10;
            this.cR = this.cP * u_0.d(this.bV) >> 10;
            this.cu += this.cQ;
            n3 = this.cu >> 10;
            this.cp += n3;
            this.cu &= 0x3FF;
            this.cT += this.cR;
            n3 = this.cT >> 10;
            this.cq += n3;
            this.cT &= 0x3FF;
            ++n2;
        }
        n2 = 0;
        while (n2 < this.l.size()) {
            z_0 z_02 = (z_0)this.l.elementAt(n2);
            ++z_02.en;
            if (z_02.en >= this.a.m.length) {
                this.l.o(n2);
            }
            ++n2;
        }
    }

    public static int c(int n2) {
        int n3 = 0;
        while (n3 < z.length - 1) {
            if (n2 >= z[n3] && n2 <= z[n3 + 1]) {
                if (n3 >= 16) {
                    return 0;
                }
                return n3;
            }
            ++n3;
        }
        return 0;
    }

    public final void k(q_0 q_02) {
        z_0 z_02;
        int n2 = n.c(360 - this.bV);
        byte by2 = g[n2];
        n2 = A[n2];
        int n3 = this.l.size() / 2;
        while (n3 < this.l.size()) {
            z_0 z_03 = (z_0)this.l.elementAt(n3);
            aq_0.b(q_02, this.a.n[z_03.en], z_03.eo, z_03.ep, 0, 3);
            ++n3;
        }
        n3 = ai_0.jW % this.a.c.length;
        aq_0.b(q_02, this.a.c[n3][by2], this.cp, this.cq, n2, 3);
        int n4 = 0;
        while (n4 < this.l.size()) {
            z_02 = (z_0)this.l.elementAt(n4);
            aq_0.b(q_02, this.a.m[z_02.en], z_02.eo, z_02.ep, 0, 3);
            ++n4;
        }
        aq_0.b(q_02, this.a.b[n3][by2], this.cp, this.cq, n2, 3);
        n4 = 0;
        while (n4 < this.l.size()) {
            z_02 = (z_0)this.l.elementAt(n4);
            if (u_0.j(b.nextInt(100)) < this.a.ab) {
                aq_0.b(q_02, ai_0.jW % 2 == 0 ? this.a.o[z_02.en] : this.a.p[z_02.en], z_02.eo, z_02.ep, 0, 3);
            }
            ++n4;
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.aA;
import a.aE;
import a.aY;
import a.aZ;
import a.af;
import a.ai_0;
import a.aq_0;
import a.at_0;
import a.ax_0;
import a.bP;
import a.bl_0;
import a.bp_0;
import a.bv_0;
import a.c_0;
import a.m;
import a.q;
import a.q_0;
import javax.microedition.lcdui.Image;
import patch.ServerGameClock;

/*
 * Renamed from a.ae
 */
public final class ae_0
extends bv_0
implements aE {
    private static Image aq = af.b("/mainImage/myTexture2dhatdau.png");
    public int jE;
    public int jF;
    public int jG;
    public int jH;
    public String Z;
    public boolean bX;
    public int[] aw;
    public int[] ax;
    private at_0 a = new at_0("", 0, 0);
    public boolean bY;
    public static boolean bZ = true;
    public boolean ca;
    public int jI;
    public long N;
    public long O;
    private boolean cb;
    private int jJ = 0;

    public ae_0(int n2, int n3, int n4, int n5, int n6, int n7) {
        super(n2, n3, n4, n5, n6, n7);
        this.a.V = new bl_0(null, this, 1, null);
        at_0.a(this.a);
    }

    public final void c(q_0 q_02) {
        if (this.jE != 0) {
            aq_0.b(q_02, this.jE, this.p, this.q, 0, bp_0.sb);
            if (c_0.a_c_0_a().var_a_bv_0_a != null && c_0.a_c_0_a().var_a_bv_0_a.equals(this)) {
                q_02.a(a.m.r, 0, 0, 9, 6, 0, this.p, this.q - aq_0.l[this.jE][4] - 1, 33);
                if (this.Z != null) {
                    bP.n.a(q_02, this.Z, this.p, this.q - aq_0.l[this.jE][4] - 20, 2, bP.o);
                }
            } else if (this.Z != null) {
                bP.n.a(q_02, this.Z, this.p, this.q - aq_0.l[this.jE][4] - 17, 2, bP.o);
            }
            try {
                int n2 = 0;
                while (n2 < this.jF) {
                    q_02.a(aq, this.p + this.aw[n2] - aq_0.l[this.jE][3] / 2, this.q + this.ax[n2] - aq_0.l[this.jE][4], 0);
                    ++n2;
                }
            }
            catch (Exception exception) {}
            if (this.aH >= 0 && this.b != null && this.e == 0) {
                aq_0.b(q_02, this.b.a[this.aH].gk, this.p + this.b.a[this.aH].gi, this.q - 15 + this.b.a[this.aH].gj, 0, 3);
                if (ai_0.jW % 2 == 0) {
                    ++this.aH;
                    if (this.aH >= this.b.a.length) {
                        this.aH = 0;
                    }
                }
            }
        }
    }

    public final void void_d() {
        this.a.eS = bZ;
        this.O = ServerGameClock.nowMillis();
        if (this.O - this.N >= 1000L) {
            --this.jI;
            this.N = this.O;
            if (this.jI < 0) {
                this.jI = 0;
            }
        }
        if (!this.bX) {
            if (this.jF < this.jH && this.jI == 0) {
                this.cb = true;
            }
        } else if (this.jI == 0) {
            this.bX = false;
            this.cb = true;
        }
        if (this.cb) {
            ++this.jJ;
            if (this.jJ == 20) {
                this.jJ = 0;
                this.cb = false;
                aY.a().l((byte)2);
            }
        }
        if (this.bY) {
            this.bY = false;
            if (!(this.jI >= 0 && this.jF < this.jH || this.jI >= 0 && this.bX || this.ca)) {
                if (this.jF == this.jH && !this.bX) {
                    this.a.a(new String[]{a.aA.dC, String.valueOf(this.jF) + "/" + this.jH}, this.p, this.q - 20 - aq_0.l[this.jE][4]);
                }
            } else {
                this.a.a(new String[]{!this.bX ? String.valueOf(this.jF) + "/" + this.jH : a.aA.ds, a.q.b(this.jI)}, this.p, this.q - 20 - aq_0.l[this.jE][4]);
            }
        }
        if (this.jI >= 0 && this.jF < this.jH || this.jI >= 0 && this.bX) {
            this.a.ag[this.a.ag.length - 1] = a.q.b(this.jI);
        }
        if (this.ca) {
            this.a.eS = false;
            ax_0.h(98, this.p + this.aw[this.jF - 1] - aq_0.l[this.jE][3] / 2, this.q + this.ax[this.jF - 1] - aq_0.l[this.jE][4], 1);
            --this.jF;
            if (ai_0.jW % 2 == 0) {
                aZ.a();
            }
            if (this.jF == this.jG) {
                this.a.eS = true;
                this.bY = true;
                this.ca = false;
            }
        }
        super.void_d();
    }

    public final void a(int n2, Object object) {
        if (n2 == 1) {
            aY.a().k((byte)1);
        }
    }
}


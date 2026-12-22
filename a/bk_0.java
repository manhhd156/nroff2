/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.a.ah;
import a.aV;
import a.af;
import a.ai_0;
import a.am;
import a.aq_0;
import a.ax_0;
import a.bK;
import a.bW;
import a.ba;
import a.c_0;
import a.m;
import a.q_0;
import a.u_0;
import javax.microedition.lcdui.Image;
import patch.SatelliteSystem;

/*
 * Renamed from a.bk
 */
public final class bk_0
implements aV {
    public int qP;
    public int qQ;
    private int qR;
    private int qS;
    private int qT;
    private int qU;
    public int qV;
    public int qW;
    public bK b;
    private byte aG;
    private int qX;
    private int qY;
    private int qZ;
    private int ra;
    private int rb;
    private int rc;
    private int[] bO;
    private int[] bP;
    private int[] bQ;
    private int[] bR;
    private int rd;
    private int re;
    public static Image bS = af.b("/mainImage/myTexture2dflare.png");
    private static Image bT = af.b("/mainImage/myTexture2ditemaura1.png");
    private static Image bU = af.b("/mainImage/myTexture2ditemaura2.png");
    private static Image bV = af.b("/mainImage/myTexture2ditemaura3.png");

    public bk_0(short s, short s2, int n2, int n3, int n4, int n5) {
        this.qW = s;
        this.b = bW.a(s2);
        this.qP = n4;
        this.qQ = n3;
        this.qR = n4;
        this.qS = n5;
        this.qT = n4 - n2 >> 2;
        this.qU = 5;
    }

    public bk_0(int n2, short s, short s2, int n3, int n4, short s3) {
        this.qW = s;
        this.b = bW.a(s2);
        this.qP = this.qR = n3;
        this.qQ = this.qS = n4;
        this.aG = 1;
        this.qV = n2;
        if (this.X()) {
            this.qX = s3;
            this.qY = this.qP;
            this.qZ = this.qQ;
            this.rc = 120;
            this.ra = 0;
            if (!ai_0.cg) {
                this.rb = 360 / this.rc;
                this.bO = new int[this.rc];
                this.bP = new int[this.rc];
                this.bQ = new int[this.rc];
                this.bR = new int[this.rc];
                this.eK();
            }
        }
    }

    public final void s(int n2, int n3) {
        ah.s(0, 30);
        this.qR = n2;
        this.qS = n3;
        this.qT = n2 - this.qP >> 2;
        this.qU = n3 - this.qQ >> 2;
        this.aG = (byte)2;
    }

    public final void eJ() {
        SatelliteSystem.tick(this);
        if (this.aG == 2 && this.qP == this.qR && this.qQ == this.qS) {
            am.V.a(this);
            if (c_0.a_c_0_a().var_a_bk_0_a != null && c_0.a_c_0_a().var_a_bk_0_a.equals(this)) {
                c_0.a_c_0_a().var_a_bk_0_a = null;
            }
        } else {
            if (this.aG > 0) {
                if (this.qT == 0) {
                    this.qP = this.qR;
                }
                if (this.qU == 0) {
                    this.qQ = this.qS;
                }
                if (this.qP != this.qR) {
                    this.qP += this.qT;
                    if (this.qT > 0 && this.qP > this.qR || this.qT < 0 && this.qP < this.qR) {
                        this.qP = this.qR;
                    }
                }
                if (this.qQ != this.qS) {
                    this.qQ += this.qU;
                    if (this.qU > 0 && this.qQ > this.qS || this.qU < 0 && this.qQ < this.qS) {
                        this.qQ = this.qS;
                    }
                }
            } else {
                this.aG = (byte)(this.aG - 4);
                if (this.aG < -12) {
                    this.qQ -= 12;
                    this.aG = 1;
                }
            }
            if (this.X()) {
                ++this.rd;
                ++this.re;
                if (this.re >= 40) {
                    this.re = 0;
                }
                if (this.rd >= this.rc) {
                    this.rd = 0;
                }
                if (this.rd % 10 == 0 && !ai_0.cg) {
                    ax_0.h(114, this.qP - 5, this.qQ - 30, 1);
                }
            }
        }
    }

    public final void aF(q_0 q_02) {
        if (this.X()) {
            q_02.a(ba.bN, this.qP + 3, this.qQ, 3);
            if (this.aG <= 0) {
                if (this.re < 10) {
                    q_02.a(bT, this.qP, this.qQ + this.aG + 3, 33);
                } else {
                    q_02.a(bU, this.qP, this.qQ + this.aG + 3, 33);
                }
            } else if (this.re < 10) {
                q_02.a(bT, this.qP, this.qQ + 3, 33);
            } else {
                q_02.a(bU, this.qP, this.qQ + 3, 33);
            }
            q_0 q_03 = q_02;
            bk_0 bk_02 = this;
            if (!ai_0.cg && this.X()) {
                int n2 = 0;
                while (n2 < bk_02.bP.length) {
                    if (bk_02.rd == n2) {
                        if (bk_02.re <= 20) {
                            q_03.a(bV, bk_02.bQ[n2], bk_02.bR[n2] + 3, 33);
                        } else {
                            aq_0.b(q_03, bk_02.b.ak, bk_02.bQ[n2], bk_02.bR[n2] + 3, 0, 33);
                        }
                    }
                    ++n2;
                }
            }
        } else if (!this.X()) {
            if (ai_0.jW % 4 == 0) {
                q_02.a(bS, this.qP, this.qQ + this.aG + 13, 33);
            }
            if (this.aG <= 0) {
                aq_0.b(q_02, this.b.ak, this.qP, this.qQ + this.aG + 3, 0, 33);
            } else {
                aq_0.b(q_02, this.b.ak, this.qP, this.qQ + 3, 0, 33);
            }
            if (c_0.a_c_0_a().var_a_bk_0_a != null && c_0.a_c_0_a().var_a_bk_0_a.equals(this) && this.aG != 2) {
                q_02.a(m.r, 0, 24, 9, 6, 0, this.qP, this.qQ - 17, 3);
            }
        }
    }

    private boolean X() {
        boolean bl2 = this.b.aK == 22;
        return bl2;
    }

    private void eK() {
        if (!ai_0.cg) {
            int n2 = 0;
            while (n2 < this.bP.length) {
                this.bP[n2] = u_0.j(this.qX * u_0.d(this.ra) / 1024);
                this.bO[n2] = u_0.j(this.qX * u_0.e(this.ra) / 1024);
                if (this.ra < 90) {
                    this.bQ[n2] = this.qY + this.bO[n2];
                    this.bR[n2] = this.qZ - this.bP[n2];
                } else if (this.ra >= 90 && this.ra < 180) {
                    this.bQ[n2] = this.qY - this.bO[n2];
                    this.bR[n2] = this.qZ - this.bP[n2];
                } else if (this.ra >= 180 && this.ra < 270) {
                    this.bQ[n2] = this.qY - this.bO[n2];
                    this.bR[n2] = this.qZ + this.bP[n2];
                } else {
                    this.bQ[n2] = this.qY + this.bO[n2];
                    this.bR[n2] = this.qZ + this.bP[n2];
                }
                this.ra += this.rb;
                ++n2;
            }
        }
    }

    public final int int_a() {
        return this.qP;
    }

    public final int int_b() {
        return this.qQ;
    }

    public final int int_c() {
        return 20;
    }

    public final int int_d() {
        return 20;
    }

    public final void void_i() {
    }

    public final boolean boolean_e() {
        return false;
    }
}


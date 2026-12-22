/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.w_0;
import patch.ServerGameClock;

public final class H {
    public String r = "";
    public byte aX = 0;
    public int xu = 0;
    public int vP = 39;
    public int cp = 100;
    public int cq = 384;
    public long bS = 2000L;
    public int xv = 2000;
    public int xw = 0;
    public long bT = 2000L;
    public long bU = 2000L;
    public int xx;
    public int xy;
    public int xz;
    public int xA;
    public int xB;
    public int xC = 5;
    public int vR;
    public int xD;
    public int xE;
    public int xF;
    public int xG;
    public int xH;
    public int xI;
    public int xJ;
    public int xK;
    public int xL;
    public int xM;
    public int xN;
    public int xO;
    public int xP;
    public int xQ;
    public int xR;
    public int xS;
    public int xT;
    public int xU;
    public int xV;
    public int xW;
    public int xX;
    public int xY;
    public int xZ;
    public int ya;
    public int yb;
    public int yc;
    public int yd;
    public int ye = 5;
    public boolean gI;
    public boolean gJ;
    public int vO = 1;
    public int yf;
    public int yg = 1200;
    public int yh = 1200;
    public int yi = -1;
    public final int[] cP = new int[10];
    public final int[] cQ = new int[10];
    public final int[] cR = new int[10];
    public final long[] m = new long[10];
    public int yj = -1;
    public long bV;
    public long bW = -1L;
    public int yk = 0;
    public short an = 0;
    public short ao = 0;
    public final long[] n = new long[20];
    public final boolean[] k = new boolean[20];
    public int yl;
    public int ym;
    public int yn;
    public int yo;
    public boolean gK;
    public boolean gL;
    public final byte[] y = new byte[10];
    public long bX;
    public long bY;
    public long bZ;
    public long ca;
    public long cb;
    public long cc;
    public long cd;
    public long ce;
    public long cf;
    public long cg;
    public final long[] o = new long[10];
    public final int[] cS = new int[16];
    public final int[] cT = new int[16];
    public final long[] p = new long[16];
    public final int[] cU = new int[16];
    public byte aY = 1;
    public int yp = 5;
    public boolean gM;
    public long ch = ServerGameClock.nowMillis();
    public long ci;
    public boolean gN;
    public String hQ = "\u0110\u1ec7 t\u1eed";
    public byte aZ;
    public byte ba;
    public byte bb;
    public long cj;
    public long ck;
    public int yq;
    public int yr;
    public int ys;
    public int yt;
    public int yu;
    public int yv;
    public int yw;
    public int yx;
    public int yy;
    public final int[] cV = new int[7];
    public final int[] cW = new int[7];
    public final w_0[] b = new w_0[10];
    public final w_0[] c = new w_0[30];
    public long cl;
    public byte bc;
    public long cm;
    public final w_0[] d = new w_0[11];
    public w_0[] e = new w_0[30];
    public w_0[] f = new w_0[30];
    public final w_0[] g = new w_0[10];
    public int zzBuffHpPct;
    public int zzBuffKiPct;
    public int zzBuffDamPct;
    public int zzBuffReducePct;

    public H() {
        this.gd();
        this.yj = -1;
        this.bV = 0L;
        this.bW = -1L;
        this.ge();
        int n2 = 0;
        while (n2 < this.y.length) {
            this.y[n2] = -1;
            ++n2;
        }
        n2 = 0;
        while (n2 < this.g.length) {
            this.g[n2] = w_0.a();
            ++n2;
        }
        n2 = 0;
        while (n2 < this.c.length) {
            this.c[n2] = w_0.a();
            ++n2;
        }
        this.gf();
        this.cl = 0L;
    }

    public void p(byte by2) {
        this.aX = by2;
        this.vP = 39 + by2;
        this.cp = 100;
        this.cq = 384;
        this.bS = 2000L;
        this.xv = 2000;
        this.xw = 0;
        this.bT = 2000L;
        this.bU = 2000L;
        this.xx = by2 == 0 ? 200 : 100;
        this.xy = by2 == 1 ? 200 : 100;
        this.xz = by2 == 2 ? 15 : 10;
        this.xA = 0;
        this.xB = 0;
        this.xC = 5;
        this.vR = this.xz;
        this.xD = 0;
        this.xE = 0;
        this.xF = this.xx;
        this.xG = this.xy;
        this.xH = this.xx;
        this.xI = this.xy;
        this.vO = 1;
        this.yf = 0;
        this.yh = 1200;
        this.yg = 1200;
        this.yi = by2 == 0 ? 0 : (by2 == 1 ? 14 : 28);
        this.aY = 1;
        this.yp = 5;
        this.gM = false;
        this.ch = ServerGameClock.nowMillis();
        this.ci = 0L;
        this.gd();
        this.yj = -1;
        this.bV = 0L;
        this.bW = -1L;
        this.cP[0] = this.yi;
        this.cQ[0] = 1;
        int n2 = 0;
        while (n2 < this.n.length) {
            this.n[n2] = 0L;
            this.k[n2] = false;
            ++n2;
        }
        this.yo = 0;
        this.yn = 0;
        this.ym = 0;
        this.yl = 0;
        this.gK = false;
        this.gL = false;
        this.gg();
        this.ge();
        n2 = 0;
        while (n2 < this.d.length) {
            this.d[n2] = w_0.a();
            ++n2;
        }
        n2 = 0;
        while (n2 < this.e.length) {
            this.e[n2] = w_0.a();
            ++n2;
        }
        n2 = 0;
        while (n2 < this.f.length) {
            this.f[n2] = w_0.a();
            ++n2;
        }
        n2 = 0;
        while (n2 < this.g.length) {
            this.g[n2] = w_0.a();
            ++n2;
        }
        n2 = 0;
        while (n2 < this.c.length) {
            this.c[n2] = w_0.a();
            ++n2;
        }
        this.gf();
        int n3 = by2 == 0 ? 0 : (n2 = by2 == 1 ? 1 : 2);
        int n4 = by2 == 0 ? 6 : (by2 == 1 ? 7 : 8);
        int n5 = by2 == 2 ? 3 : 2;
        int n6 = by2 == 0 ? 30 : 20;
        this.d[0] = w_0.b(n2, 1, 47, n5);
        this.d[1] = w_0.b(n4, 1, 6, n6);
        this.e[0] = w_0.b(63, 10, 2, 8);
        this.f[0] = w_0.b(12, 1, 14, 1);
    }

    private void gd() {
        int n2 = 0;
        while (n2 < this.cP.length) {
            this.cP[n2] = -1;
            this.cQ[n2] = 0;
            this.m[n2] = 0L;
            ++n2;
        }
    }

    private void ge() {
        int n2 = 0;
        while (n2 < this.cS.length) {
            this.cS[n2] = -1;
            this.cT[n2] = 0;
            this.p[n2] = 0L;
            this.cU[n2] = 0;
            ++n2;
        }
    }

    public void gf() {
        this.gN = false;
        this.bc = 0;
        this.cm = 0L;
        this.hQ = "\u0110\u1ec7 t\u1eed";
        this.aZ = 0;
        this.ba = 0;
        this.bb = 0;
        this.ck = 0L;
        this.cj = 0L;
        this.ys = 0;
        this.yr = 0;
        this.yq = 0;
        this.yu = 0;
        this.yt = 0;
        this.yw = 0;
        this.yv = 0;
        this.yy = 1000;
        this.yx = 1000;
        int n2 = 0;
        while (n2 < this.cV.length) {
            this.cV[n2] = -1;
            this.cW[n2] = 0;
            ++n2;
        }
        n2 = 0;
        while (n2 < this.b.length) {
            this.b[n2] = w_0.a();
            ++n2;
        }
    }

    public void x(int n2, int n3) {
        long l2 = ServerGameClock.nowMillis();
        long l3 = (long)(n3 * 60) * 1000L;
        switch (n2) {
            case 213: {
                if (this.bX < l2) {
                    this.bX = l2;
                }
                this.bX += l3;
                break;
            }
            case 214: {
                if (this.bY < l2) {
                    this.bY = l2;
                }
                this.bY += l3;
                break;
            }
            case 215: {
                if (this.bZ < l2) {
                    this.bZ = l2;
                }
                this.bZ += l3;
                break;
            }
            case 216: {
                if (this.ca < l2) {
                    this.ca = l2;
                }
                this.ca += l3;
                break;
            }
            case 217: {
                if (this.cb < l2) {
                    this.cb = l2;
                }
                this.cb += l3;
                break;
            }
            case 218: {
                if (this.cc < l2) {
                    this.cc = l2;
                }
                this.cc += l3;
                break;
            }
            case 219: {
                if (this.cd < l2) {
                    this.cd = l2;
                }
                this.cd += l3;
                break;
            }
            case 522: {
                if (this.ce < l2) {
                    this.ce = l2;
                }
                this.ce += l3;
                break;
            }
            case 671: {
                if (this.cf < l2) {
                    this.cf = l2;
                }
                this.cf += l3;
                break;
            }
            case 672: {
                if (this.cg < l2) {
                    this.cg = l2;
                }
                this.cg += l3;
            }
        }
    }

    public void gg() {
        this.cb = 0L;
        this.ca = 0L;
        this.bZ = 0L;
        this.bY = 0L;
        this.bX = 0L;
        this.cg = 0L;
        this.cf = 0L;
        this.ce = 0L;
        this.cd = 0L;
        this.cc = 0L;
        int n2 = 0;
        while (n2 < this.o.length) {
            this.o[n2] = 0L;
            ++n2;
        }
    }
}


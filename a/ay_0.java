/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.a.H;
import a.a.aa;
import a.a.k_0;
import a.a.r_0;
import a.aA;
import a.aE;
import a.aG;
import a.aY;
import a.af;
import a.ai_0;
import a.am;
import a.bl_0;
import a.c_0;
import a.g_0;
import a.q_0;
import a.u_0;
import javax.microedition.lcdui.Image;
import patch.ServerGameClock;

/*
 * Renamed from a.ay
 */
public final class ay_0
extends aG
implements aE {
    private static ay_0 a;
    private static Image by;
    private static Image bz;
    public byte at;
    private int nx = 5;
    private int[] bu = new int[this.nz];
    private int[] bv = new int[this.nz];
    private int[] bw;
    private int[] bx;
    private int ny;
    private int nz = 20;
    public short M;
    public short N;
    public long au;
    public long av;
    private boolean eu;
    private boolean ev;
    private int nA;
    private static boolean offlineFuturePending;
    private static int offlineFutureMap;
    private static int offlineFutureX;
    private static int offlineFutureY;

    static {
        by = af.b("/mainImage/myTexture2dfutherShip.png");
        bz = af.b("/mainImage/taungam.png");
    }

    public ay_0() {
        int n2 = 0;
        while (n2 < this.nz) {
            this.bu[n2] = u_0.b(0, ai_0.jZ);
            this.bv[n2] = n2 * (ai_0.ka / this.nz);
            ++n2;
        }
        this.bw = new int[this.nz];
        this.bx = new int[this.nz];
        n2 = 0;
        while (n2 < this.nz) {
            this.bw[n2] = u_0.b(0, ai_0.jZ);
            this.bx[n2] = n2 * (ai_0.ka / this.nz);
            ++n2;
        }
    }

    public static ay_0 a() {
        if (a == null) {
            a = new ay_0();
        }
        return a;
    }

    public final void al() {
        this.eu = false;
        this.ev = false;
        ((aG)this).N = c_0.a_c_0_a().int_h() > 0 && this.at == 0 ? new bl_0(aA.gI, this, 1, null) : null;
        this.nA = 0;
        super.al();
    }

    public final void a(q_0 q_02) {
        q_02.p(this.at == 0 ? 0 : 3056895);
        q_02.e(0, 0, ai_0.jZ, ai_0.ka);
        int n2 = 0;
        while (n2 < this.nz) {
            q_02.p(this.at == 0 ? 0xE1DEDE : 11140863);
            q_02.e(this.bu[n2], this.bv[n2], 10, 2);
            ++n2;
        }
        if (this.at == 0) {
            q_02.a(by, 0, 0, 72, 95, 7, this.ny + this.nA, ai_0.ka / 2, 3);
        }
        if (this.at == 1) {
            q_02.a(bz, 0, 0, 144, 79, 2, this.ny + this.nA, ai_0.ka / 2, 3);
        }
        n2 = 0;
        while (n2 < this.nz) {
            q_02.p(this.at == 0 ? 0xE3E3E3 : 7536127);
            q_02.e(this.bw[n2], this.bx[n2], 18, 3);
            ++n2;
        }
        super.a(q_02);
    }

    public final void void_d() {
        if (this.at == 0) {
            if (!this.eu) {
                this.nA = ai_0.jZ / 2 * this.M / this.N;
            }
        } else {
            this.nA += 2;
        }
        g_0.au = false;
        this.ny = (((ai_0.jZ / 2 + this.ny) / 2 + this.ny) / 2 + this.ny) / 2;
        if (this.at == 1) {
            this.ny = 0;
        }
        int n2 = 0;
        while (n2 < this.nz) {
            this.bu[n2] = this.bu[n2] - this.nx / 2;
            if (this.bu[n2] < -20) {
                this.bu[n2] = ai_0.jZ;
            }
            ++n2;
        }
        n2 = 0;
        while (n2 < this.nz) {
            this.bw[n2] = this.bw[n2] - this.nx;
            if (this.bw[n2] < -20) {
                this.bw[n2] = ai_0.jZ;
            }
            ++n2;
        }
        if (ai_0.jW % 3 == 0) {
            this.nx += this.eu ? 2 : 1;
        }
        if (this.nx > (this.eu ? 80 : 25)) {
            this.nx = this.eu ? 80 : 25;
        }
        this.av = ServerGameClock.nowMillis();
        if (this.av - this.au >= 1000L) {
            this.M = (short)(this.M + 1);
            this.au = this.av;
        }
        if (this.eu) {
            this.nA += 3;
        }
        if (this.nA >= ai_0.jZ / 2 + 30 && !this.ev) {
            this.ev = true;
            if (!ay_0.completeOfflineFuture()) {
                aY.a().ep();
            }
        }
        super.void_d();
    }

    public final void ak() {
        super.ak();
    }

    public final void a(int n2, Object object) {
        if (n2 == 1) {
            ai_0.b(aA.gJ, new bl_0(aA.cn, this, 2, null), new bl_0(aA.co, this, 3, null));
        }
        if (n2 == 2 && c_0.a_c_0_a().int_h() > 0) {
            if (offlineFuturePending) {
                ay_0.spendOfflineSpeedGem();
            }
            this.eu = true;
            ai_0.cy();
            ((aG)this).N = null;
        }
        if (n2 == 3) {
            ai_0.cy();
        }
    }

    public static boolean startOfflineFuture() {
        return ay_0.startOfflineTrip(102, 200, 336);
    }

    public static boolean offlineWarpOrDirect(int n2, int n3, int n4, int n5) {
        if (n5 == 111 && n2 == 5) {
            return aa.d(5, n3, 5);
        }
        if (n5 == 38) {
            if (n2 == 102) {
                return ay_0.startOfflineTrip(102, 200, 336);
            }
            if (n2 == 201) {
                return ay_0.startOfflineTrip(203, 60, 432);
            }
            return aa.d(n2, n3, 5);
        }
        return aa.d(n2, n3, n4);
    }

    public static boolean completeOfflineFuture() {
        if (offlineFuturePending) {
            offlineFuturePending = false;
            aa.d(offlineFutureMap, offlineFutureX, offlineFutureY);
            am.a_am_a().al();
            return true;
        }
        return false;
    }

    private static boolean spendOfflineSpeedGem() {
        block6: {
            H h;
            block8: {
                block7: {
                    r_0 r_02 = r_0.a();
                    if (r_02 == null || (h = r_02.var_a_a_H_b) == null) break block6;
                    if (h.xv <= 0) break block7;
                    --h.xv;
                    c_0 c_02 = c_0.a_c_0_a();
                    if (c_02 != null) {
                        c_02.var_int_U = h.xv;
                        c_02.void_m();
                    }
                    break block8;
                }
                if (h.xw <= 0) break block6;
                --h.xw;
                c_0 c_03 = c_0.a_c_0_a();
                if (c_03 != null) {
                    c_03.var_int_V = h.xw;
                    c_03.void_m();
                }
            }
            k_0.i(h);
            return true;
        }
        return false;
    }

    public static boolean startOfflineTrip(int n2, int n3, int n4) {
        long l2;
        offlineFutureMap = n2;
        offlineFutureX = n3;
        offlineFutureY = n4;
        ay_0 ay_02 = ay_0.a();
        offlineFuturePending = true;
        ay_02.M = 0;
        ay_02.N = (short)5;
        ay_02.au = l2 = ServerGameClock.nowMillis();
        ay_02.av = l2;
        ay_02.at = 0;
        ay_02.al();
        return true;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.aq_0;
import a.bB;
import a.c_0;
import a.q_0;
import a.u_0;

/*
 * Renamed from a.bX
 */
public final class bx_0 {
    public int up = 0;
    public int uq;
    public int ur;
    private int us;
    private int ut;
    private int uu;
    private int uv;
    private int uw;
    private int ux;
    private c_0 var_a_c_0_u;
    private bB a = null;
    private static byte[] var_byte_arr_u;
    private static int[] cq;
    private static int[] cr;

    static {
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
        var_byte_arr_u = byArray;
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
        cq = nArray;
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
        cr = nArray2;
    }

    public bx_0(c_0 c_02, bB bB2) {
        this.var_a_c_0_u = c_02;
        this.a = bB2;
    }

    public final void fg() {
        if (this.var_a_c_0_u.var_a_m_a != null || this.var_a_c_0_u.var_a_c_0_a != null) {
            if (this.var_a_c_0_u.var_a_m_a != null) {
                this.us = this.var_a_c_0_u.var_a_m_a.cp;
                this.ut = this.var_a_c_0_u.var_a_m_a.cq - this.var_a_c_0_u.var_a_m_a.cm / 4;
            } else if (this.var_a_c_0_u.var_a_c_0_a != null) {
                this.us = this.var_a_c_0_u.var_a_c_0_a.var_int_p;
                this.ut = this.var_a_c_0_u.var_a_c_0_a.var_int_q - this.var_a_c_0_u.var_a_c_0_a.var_int_P / 4;
            }
            int n2 = this.us - this.uq;
            int n3 = this.ut - this.ur;
            int n4 = 4;
            if (n2 + n3 < 60) {
                n4 = 3;
            } else if (n2 + n3 < 30) {
                n4 = 2;
            }
            if (this.uq != this.us) {
                if (n2 > 0 && n2 < 5) {
                    this.uq = this.us;
                } else if (n2 < 0 && n2 > -5) {
                    this.uq = this.us;
                } else {
                    this.uu = this.us - this.uq << 2;
                    this.uw += this.uu;
                    this.uq += this.uw >> n4;
                    this.uw &= 0xF;
                }
            }
            if (this.ur != this.ut) {
                if (n3 > 0 && n3 < 5) {
                    this.ur = this.ut;
                } else if (n3 < 0 && n3 > -5) {
                    this.ur = this.ut;
                } else {
                    this.uv = this.ut - this.ur << 2;
                    this.ux += this.uv;
                    this.ur += this.ux >> n4;
                    this.ux &= 0xF;
                }
            }
            n2 = 0;
            n3 = 0;
            n4 = 0;
            int n5 = 0;
            if (this.var_a_c_0_u.var_a_m_a != null) {
                n2 = this.us - this.var_a_c_0_u.var_a_m_a.cl / 4;
                n4 = this.us + this.var_a_c_0_u.var_a_m_a.cl / 4;
                n3 = this.ut - this.var_a_c_0_u.var_a_m_a.cm / 4;
                n5 = this.ut + this.var_a_c_0_u.var_a_m_a.cm / 4;
            } else if (this.var_a_c_0_u.var_a_c_0_a != null) {
                n2 = this.us - this.var_a_c_0_u.var_a_c_0_a.var_int_O / 4;
                n4 = this.us + this.var_a_c_0_u.var_a_c_0_a.var_int_O / 4;
                n3 = this.ut - this.var_a_c_0_u.var_a_c_0_a.var_int_P / 4;
                n5 = this.ut + this.var_a_c_0_u.var_a_c_0_a.var_int_P / 4;
            }
            if (this.up > 0) {
                --this.up;
            }
            if (this.up != 0 && (this.uq < n2 || this.uq > n4 || this.ur < n3 || this.ur > n5)) {
                return;
            }
        }
        this.fh();
    }

    private void fh() {
        this.var_a_c_0_u.var_a_bx_0_a = null;
        this.ux = 0;
        this.uw = 0;
        this.uv = 0;
        this.uu = 0;
        this.ut = 0;
        this.us = 0;
        this.ur = 0;
        this.uq = 0;
        this.var_a_c_0_u.S();
    }

    public final void aN(q_0 q_02) {
        int n2;
        int n3 = this.us - this.uq;
        int n4 = this.ut - this.ur;
        n3 = u_0.a(n3, -n4);
        n4 = 0;
        while (true) {
            if (n4 >= cq.length - 1) {
                n2 = 0;
                break;
            }
            if (n3 >= cq[n4] && n3 <= cq[n4 + 1]) {
                n2 = n4 >= 16 ? 0 : n4;
                break;
            }
            ++n4;
        }
        n3 = n2;
        aq_0.b(q_02, this.a.bY[var_byte_arr_u[n3]], this.uq, this.ur, cr[n3], 3);
    }
}


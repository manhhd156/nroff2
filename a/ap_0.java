/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.bM;
import a.q_0;

/*
 * Renamed from a.aP
 */
public final class ap_0 {
    public byte av;
    public int oU;
    public int oV;
    public int oW;
    public int oX;
    public int oY;
    public int oZ;
    public int pa;
    public int pb;
    public int pc;
    public int pd;
    public int pe;
    public boolean eO = false;
    public boolean eP = false;
    public boolean eQ = false;
    public bM o;
    public bM p;
    private byte[] h;
    public byte[] i;
    public byte[] j;

    public ap_0() {
        byte[] byArray = new byte[24];
        byArray[0] = 12;
        byArray[1] = 11;
        byArray[2] = 10;
        byArray[3] = 9;
        byArray[4] = 8;
        byArray[5] = 7;
        byArray[6] = 6;
        byArray[7] = 5;
        byArray[8] = 4;
        byArray[9] = 3;
        byArray[10] = 2;
        byArray[11] = 1;
        byArray[13] = 23;
        byArray[14] = 22;
        byArray[15] = 21;
        byArray[16] = 20;
        byArray[17] = 19;
        byArray[18] = 18;
        byArray[19] = 17;
        byArray[20] = 16;
        byArray[21] = 15;
        byArray[22] = 14;
        byArray[23] = 13;
        this.h = byArray;
        byte[] byArray2 = new byte[24];
        byArray2[2] = 2;
        byArray2[3] = 1;
        byArray2[4] = 1;
        byArray2[5] = 2;
        byArray2[8] = 2;
        byArray2[9] = 1;
        byArray2[10] = 1;
        byArray2[11] = 2;
        byArray2[14] = 2;
        byArray2[15] = 1;
        byArray2[16] = 1;
        byArray2[17] = 2;
        byArray2[20] = 2;
        byArray2[21] = 1;
        byArray2[22] = 1;
        byArray2[23] = 2;
        this.i = byArray2;
        byte[] byArray3 = new byte[24];
        byArray3[0] = 2;
        byArray3[1] = 2;
        byArray3[2] = 3;
        byArray3[3] = 3;
        byArray3[4] = 3;
        byArray3[5] = 4;
        byArray3[6] = 5;
        byArray3[7] = 5;
        byArray3[8] = 5;
        byArray3[9] = 5;
        byArray3[10] = 5;
        byArray3[11] = 1;
        byArray3[17] = 7;
        byArray3[18] = 6;
        byArray3[19] = 6;
        byArray3[20] = 6;
        byArray3[21] = 6;
        byArray3[22] = 6;
        byArray3[23] = 2;
        this.j = byArray3;
    }

    public final void du() {
        ++this.pb;
        this.oU += this.oX;
        this.oV += this.oY;
    }

    public final int m(int n2) {
        int n3;
        if (n2 > 15 && n2 <= 345) {
            byte by2 = (byte)((n2 - 15) / 15 + 1);
            n3 = by2;
            if (by2 > 24) {
                n3 = 24;
            }
            n3 = this.h[n3];
        } else {
            n3 = 12;
        }
        return n3;
    }

    public final void a(q_0 q_02, bM bM2, int n2, boolean bl2) {
        if (bM2 != null) {
            n2 = bM2.tN / 3;
            if (n2 <= 0) {
                n2 = 1;
            }
            int n3 = bM2.tN > 3 ? (this.pb / 3 % 2 == 0 ? 0 : 3) : this.pb % n2;
            n2 = n2 * this.i[this.pd] + n3;
            if (bM2.tN < 3) {
                n2 = this.pb / 3 % bM2.tN;
            }
            bM2.a(n2, this.oU, this.oV, this.j[this.pd], 3, q_02);
        }
    }
}


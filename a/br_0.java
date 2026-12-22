/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.ai_0;
import a.ax_0;
import a.m_0;
import a.u_0;

/*
 * Renamed from a.bR
 */
public final class br_0 {
    public short am;
    public int tR;
    public int tS;
    public int tT;
    public int tU;
    public int tV;
    public int tW;
    public int tX;
    public int tY;
    public int tZ;
    public int ua;
    public int ub;
    public int uc;
    public int ud;
    int[] ck;
    int ue;

    public final void a(int n2, int[] nArray, int n3, int n4) {
        if (n2 > 0) {
            this.ub = n2;
            this.ck = nArray;
            this.uc = n3;
            this.ud = n4;
        }
    }

    public br_0() {
        new m_0();
        this.ub = -1;
        this.uc = 0;
        this.ud = 0;
        int[] nArray = new int[4];
        nArray[1] = 1;
        nArray[2] = 2;
        nArray[3] = 1;
        this.ck = nArray;
        this.tS = u_0.b(0, 3);
    }

    public final void fe() {
        ax_0.h(60, this.tY, this.tU + 3 + (ai_0.jW % 10 > 5 ? 1 : 0), 1);
    }
}


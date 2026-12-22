/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.O;
import a.ai_0;

/*
 * Renamed from a.bm
 */
public final class bm_0 {
    public int rg;
    public int rh;
    public int ri;
    public int rj;
    public int rk;
    public int rl;
    public int rm = 1;
    public int rn;
    public int ro;
    public String hx;
    public String hy;
    public short ad;
    public short ae;
    public long aK;

    public bm_0(int n2, short s, String string, String string2, int n3, short s2) {
        new O("vecInfo chientruong");
        this.rg = n2;
        this.ad = s;
        this.hx = string;
        this.hy = string2;
        this.ae = s2;
        this.aK = ai_0.var_long_P;
        this.rh = n3;
        if (this.rh <= 0) {
            this.rh = 1;
        }
        this.ri = 0;
        this.rj = 0;
        this.rk = 4;
        this.rl = 6;
    }

    public final void f(int n2, int n3, int n4) {
        this.rg = n2;
        this.rn = n3;
        this.ro = n4;
    }
}


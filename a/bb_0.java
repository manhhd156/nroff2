/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.a.aa;
import a.a.r_0;
import a.aE;
import a.aU;
import a.aY;
import a.ai_0;
import a.am;
import a.at_0;
import a.bT;
import a.ba;
import a.bl_0;
import a.c_0;
import a.u_0;

/*
 * Renamed from a.bb
 */
public final class bb_0
implements aE {
    public short X;
    public short Y;
    public short Z;
    public short aa;
    public boolean fm;
    public boolean fn;
    public at_0 b;

    public bb_0(short s, short s2, short s3, short s4, boolean bl2, boolean bl3, String string) {
        this.X = s;
        this.Y = s2;
        this.Z = s3;
        this.aa = s4;
        string = u_0.a(string);
        this.fm = bl2;
        this.fn = bl3;
        if (!(!r_0.a().gk && (ba.pU == 21 || ba.pU == 22 || ba.pU == 23) && this.X >= 0 && this.X <= 24 || (ba.pU == 0 && c_0.a_c_0_a().var_int_D != 0 || ba.pU == 7 && c_0.a_c_0_a().var_int_D != 1 || ba.pU == 14 && c_0.a_c_0_a().var_int_D != 2) && bl3)) {
            if (!ba.U() && ba.pU != 47) {
                if (!bl2 && !bl3) {
                    this.b = new at_0(string, s, s2 - 24);
                    this.b.V = new bl_0(null, this, 1, this);
                    this.b.eR = !r_0.a().gk;
                    this.b.eS = r_0.a().gk;
                    at_0.a(this.b);
                } else {
                    if (ba.R()) {
                        this.b = new at_0(string, s, s2 - 16);
                    } else {
                        s = (short)(s + (s3 - s) / 2);
                        this.b = new at_0(string, s, s2 - (s2 != 0 ? 16 : -32));
                    }
                    this.b.V = new bl_0(null, this, 2, this);
                    this.b.eR = !r_0.a().gk;
                    this.b.eS = r_0.a().gk;
                    at_0.a(this.b);
                }
                ba.var_a_O_aj.b(this);
            } else if (s2 <= 150 || !ba.U()) {
                this.b = new at_0(string, s + (s3 - s) / 2, s4 - (s > 100 ? 24 : 48));
                this.b.V = new bl_0(null, this, 1, this);
                this.b.eR = !r_0.a().gk;
                this.b.eS = r_0.a().gk;
                at_0.a(this.b);
                ba.var_a_O_aj.b(this);
            }
        }
    }

    public final void a(int n2, Object object) {
        switch (n2) {
            case 1: {
                n2 = (this.X + this.Z) / 2;
                int n3 = this.aa;
                if (this.aa > this.Y + 24) {
                    n3 = (this.Y + this.aa) / 2;
                }
                am.a_am_a().lK = 0;
                c_0.a_c_0_a().var_a_bT_a = new bT(n2, n3);
                c_0.a_c_0_a().var_int_x = c_0.a_c_0_a().var_int_p - c_0.a_c_0_a().var_a_bT_a.uf > 0 ? -1 : 1;
                aY.a().eb();
                return;
            }
            case 2: {
                am.a_am_a().lK = 0;
                if (c_0.a_c_0_a().a_bb_0_a() != null) {
                    aY.a().eb();
                    if (r_0.a().gk && a.a.aa.c(this.X, this.Y, this.Z, this.aa)) {
                        return;
                    }
                    aU.dC();
                    aY.a().el();
                    c_0.var_boolean_F = true;
                    return;
                }
                if (c_0.a_c_0_a().a_bb_0_b() != null) {
                    aY.a().eb();
                    if (r_0.a().gk && a.a.aa.c(this.X, this.Y, this.Z, this.aa)) {
                        return;
                    }
                    aY.a().ea();
                    c_0.var_boolean_G = true;
                    c_0.var_boolean_F = true;
                    ai_0.cx();
                    ai_0.cw();
                    aU.dC();
                    return;
                }
                n2 = (this.X + this.Z) / 2;
                short s = this.aa;
                c_0.a_c_0_a().var_a_bT_a = new bT(n2, s);
                c_0.a_c_0_a().var_int_x = c_0.a_c_0_a().var_int_p - c_0.a_c_0_a().var_a_bT_a.uf > 0 ? -1 : 1;
                c_0.a_c_0_a().var_a_bl_0_b = new bl_0(null, this, 2, null);
            }
        }
    }
}


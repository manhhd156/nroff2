/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.ai_0;
import a.am;
import a.bP;
import a.c_0;
import a.q_0;
import patch.MidAutumnBuff;
import patch.ServerGameClock;

public final class bE {
    public short ah;
    public int ti = 0;
    public int tj;
    private long aN;
    private long aO;
    private boolean fR;
    private int tk;
    private int tl;
    private boolean fS;
    private boolean fT;
    private String hD;
    private int tm = 100;

    public bE(short s, int n2) {
        this.ah = s;
        this.tj = n2 / 60;
        this.ti = n2 % 60;
        this.tk = n2;
        this.tl = n2;
        this.aN = this.aO = ServerGameClock.nowMillis();
        this.fR = s == 14;
    }

    public bE() {
    }

    public static boolean j(int n2) {
        int n3 = 0;
        while (n3 < c_0.var_java_util_Vector_a.size()) {
            if (((bE)c_0.var_java_util_Vector_a.elementAt((int)n3)).ah == n2) {
                return true;
            }
            ++n3;
        }
        return false;
    }

    public static boolean k(int n2) {
        int n3 = 0;
        while (n3 < am.var_a_O_aa.size()) {
            if (((bE)am.var_a_O_aa.elementAt((int)n3)).ah == n2) {
                return true;
            }
            ++n3;
        }
        return false;
    }

    public static bE a(int n2) {
        int n3 = 0;
        while (n3 < c_0.var_java_util_Vector_a.size()) {
            bE bE2 = (bE)c_0.var_java_util_Vector_a.elementAt(n3);
            if (bE2.ah == n2) {
                return bE2;
            }
            ++n3;
        }
        return null;
    }

    public static bE b(int n2) {
        int n3 = 0;
        while (n3 < am.var_a_O_aa.size()) {
            bE bE2 = (bE)am.var_a_O_aa.elementAt(n3);
            if (bE2.ah == n2) {
                return bE2;
            }
            ++n3;
        }
        return null;
    }

    public final void a(byte by2, String string, int n2) {
        this.fT = n2 == -1;
        this.fS = true;
        this.tj = n2 / 60;
        this.ti = n2 % 60;
        this.ah = by2;
        this.tk = n2;
        this.tl = n2;
        this.hD = string;
        this.aN = this.aO = ServerGameClock.nowMillis();
        this.fR = this.ah == 14;
    }

    public void x(String string) {
        this.hD = string;
        this.fS = true;
        this.fT = true;
    }

    public String e() {
        return this.fT ? (this.hD == null ? "" : this.hD) : null;
    }

    public final void c(int n2, boolean bl2) {
        this.tj = n2 / 60;
        this.ti = n2 % 60;
        this.tk = n2;
        this.tl = n2;
        this.fS = false;
        this.aN = this.aO = ServerGameClock.nowMillis();
    }

    public final void i(q_0 q_02, int n2, int n3) {
        if (this.fR) {
            if (c_0.a_c_0_a() != null) {
                n2 = ai_0.jZ / 2 - 40;
                n3 = ai_0.ka - 80;
                q_02.p(0x808080);
                q_02.e(n2, n3, 80, 2);
                q_02.p(0xFFFFFF);
                if (this.tm > 0) {
                    q_02.e(n2, n3, 80 * this.tm / 100, 2);
                    return;
                }
            }
        } else {
            String string = String.valueOf(this.tj) + "'";
            if (this.tj <= 0) {
                string = String.valueOf(this.ti) + "s";
            }
            if (this.tj < 0) {
                string = "";
            }
            if (this.fT) {
                string = "";
            }
            bP.c.a(q_02, String.valueOf(this.hD) + " " + string, n2, n3, 0, bP.f);
        }
    }

    public final void eW() {
        MidAutumnBuff.tick();
        this.aN = ServerGameClock.nowMillis();
        if (this.aN - this.aO >= 1000L) {
            this.aO = ServerGameClock.nowMillis();
            --this.ti;
            --this.tl;
            if (this.ti <= 0) {
                this.ti = 60;
                --this.tj;
            }
            if (this.tk > 0) {
                this.tm = this.tl * 100 / this.tk;
            }
        }
        if (this.tj < 0 && !this.fS) {
            c_0.var_java_util_Vector_a.removeElement(this);
        }
        if (this.tj < 0 && this.fS && !this.fT) {
            am.var_a_O_aa.a(this);
        }
    }
}


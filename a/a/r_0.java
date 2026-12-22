/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.H;
import a.a.J;
import a.a.V;
import a.a.aa;
import a.a.f_0;
import a.a.k_0;
import a.a.m;
import a.a.n;
import a.a.x;
import a.a.x_0;
import a.a.y;
import a.am;
import patch.AuraConfig;
import patch.ServerGameClock;
import patch.StaminaBootstrap;
import patch.StarterCostume;

/*
 * Renamed from a.a.r
 */
public final class r_0 {
    private static final long bH = 5000L;
    private static r_0 var_a_a_r_0_b;
    public H var_a_a_H_b;
    public boolean gk;
    public boolean gE;
    private boolean gF;
    private long bI;

    private r_0() {
    }

    public static r_0 a() {
        if (var_a_a_r_0_b == null) {
            var_a_a_r_0_b = new r_0();
        }
        return var_a_a_r_0_b;
    }

    public void fK() {
        if (this.gk) {
            return;
        }
        this.gk = true;
        V.gE();
        this.var_a_a_H_b = k_0.a();
        try {
            am.cN();
            n.fI();
        }
        catch (Exception exception) {
            System.out.println(">> OFFLINE: M124 failed at boot");
            exception.printStackTrace();
        }
    }

    public void a(String string, byte by2, int n2) {
        this.gE = false;
        this.gF = false;
        this.bI = 0L;
        m.au();
        f_0.fu();
        this.var_a_a_H_b = new H();
        this.var_a_a_H_b.r = string == null ? "" : string;
        this.var_a_a_H_b.xu = n2;
        this.var_a_a_H_b.p(by2);
        StarterCostume.saveNew(this.var_a_a_H_b);
        StaminaBootstrap.onNew(this.var_a_a_H_b);
    }

    public synchronized boolean as() {
        if (this.var_a_a_H_b == null) {
            return false;
        }
        if (this.gE && !aa.aJ()) {
            V.J(this.var_a_a_H_b);
        } else {
            V.K(this.var_a_a_H_b);
        }
        boolean bl2 = k_0.i(this.var_a_a_H_b);
        if (bl2) {
            this.gF = false;
            this.bI = 0L;
        } else {
            this.gF = true;
            this.bI = ServerGameClock.nowMillis() + 5000L;
        }
        return bl2;
    }

    public synchronized boolean at() {
        if (!this.as()) {
            return false;
        }
        this.gE = false;
        m.au();
        f_0.fu();
        x_0.fi();
        return true;
    }

    public synchronized void fL() {
        if (this.var_a_a_H_b == null) {
            return;
        }
        V.K(this.var_a_a_H_b);
        if (!this.gE) {
            if (k_0.i(this.var_a_a_H_b)) {
                this.gF = false;
                this.bI = 0L;
            } else {
                this.gF = true;
                this.bI = ServerGameClock.nowMillis() + 5000L;
            }
            return;
        }
        if (!this.gF) {
            this.bI = ServerGameClock.nowMillis() + 5000L;
        }
        this.gF = true;
    }

    public synchronized void fM() {
        if (!this.gF || this.var_a_a_H_b == null || ServerGameClock.nowMillis() < this.bI) {
            return;
        }
        if (aa.aJ()) {
            return;
        }
        V.K(this.var_a_a_H_b);
        if (k_0.i(this.var_a_a_H_b)) {
            this.gF = false;
            this.bI = 0L;
            System.out.println(">>>> OFFLINE SAVE: flushed action batch");
        } else {
            this.bI = ServerGameClock.nowMillis() + 5000L;
            System.out.println(">>>> OFFLINE SAVE: action batch retry queued");
        }
    }

    public void fN() {
        this.gE = false;
        this.gF = false;
        this.bI = 0L;
        m.au();
        f_0.fu();
        J.gh();
        this.var_a_a_H_b = null;
        k_0.gi();
        x_0.fi();
    }

    public synchronized boolean c(H h) {
        StaminaBootstrap.onImport(h);
        if (h == null) {
            return false;
        }
        m.au();
        y.fI();
        V.L(h);
        x.p(h);
        V.L(h);
        if (!k_0.i(h)) {
            return false;
        }
        this.gE = false;
        this.gF = false;
        this.bI = 0L;
        f_0.fu();
        this.var_a_a_H_b = h;
        x_0.fi();
        AuraConfig.refreshLogin();
        return true;
    }

    public boolean au() {
        return this.var_a_a_H_b != null && this.var_a_a_H_b.r != null && this.var_a_a_H_b.r.length() > 0;
    }
}


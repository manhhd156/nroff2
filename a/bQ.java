/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.ai_0;
import a.h_0;

final class bQ
implements Runnable {
    private int tQ;
    private boolean gf;
    private h_0 b;

    bQ(h_0 h_02) {
        this.b = h_02;
        this.tQ = 0;
        this.gf = false;
    }

    public final void run() {
        try {
            while (h_0.az) {
                if (ai_0.var_a_aG_a != h_0.var_a_h_0_a) {
                    return;
                }
                this.b.bZ = 2;
                while (this.tQ < 7 && this.b.var_byte_s != 5) {
                    h_0.a(this.b, this.tQ);
                    ++this.tQ;
                    Thread.sleep(300L);
                }
                if (this.tQ == 7) {
                    Thread.sleep(800L);
                    h_0.a(h_0.a_h_0_a());
                    Thread.sleep(4000L);
                    if (h_0.aA) {
                        this.b.an();
                        Thread.yield();
                        return;
                    }
                    if (this.b.var_byte_s == 5) {
                        h_0.a(h_0.a_h_0_a());
                        this.tQ = 0;
                    }
                    Thread.sleep(1000L);
                }
                if (this.b.var_byte_s != 5 || this.tQ != 0 || this.gf) continue;
                this.gf = true;
                h_0.a(h_0.a_h_0_a());
            }
        }
        catch (Exception exception) {}
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.aw_0;
import a.bl;

final class bz
implements Runnable {
    private bl a;

    bz(bl bl2) {
        this.a = bl2;
    }

    public final void run() {
        try {
            Thread.sleep(20000L);
        }
        catch (InterruptedException interruptedException) {}
        if (this.a.e.eY) {
            try {
                aw_0.a_aC_a(this.a.e).dl();
            }
            catch (Exception exception) {}
            aw_0.fa = true;
            this.a.e.eY = false;
            this.a.e.eX = false;
            this.a.e.var_a_aI_a.e(this.a.e.eW);
        }
    }
}


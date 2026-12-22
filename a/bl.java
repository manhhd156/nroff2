/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.aC;
import a.ap;
import a.av_0;
import a.aw_0;
import a.bz;
import a.u_0;
import patch.ServerGameClock;

final class bl
implements Runnable {
    private final String hw;
    private int rf;
    final aw_0 e;

    bl(aw_0 aw_02, String string, int n2) {
        this.e = aw_02;
        this.hw = string;
        this.rf = n2;
    }

    public final void run() {
        block4: {
            aw_0.fa = false;
            new Thread(new bz(this)).start();
            this.e.eY = true;
            this.e.eX = true;
            try {
                int n2 = this.rf;
                String string = this.hw;
                aw_0.a(this.e, new aC(string, n2));
                aw_0.a(this.e, aw_0.a_aC_a(this.e).java_io_DataOutputStream_b());
                this.e.var_java_io_DataInputStream_b = aw_0.a_aC_a(this.e).java_io_DataInputStream_b();
                this.e.var_java_lang_Thread_c = new Thread(aw_0.a_y_a(this.e));
                this.e.var_java_lang_Thread_c.start();
                this.e.var_java_lang_Thread_b = new Thread(new ap(this.e));
                this.e.var_java_lang_Thread_b.start();
                this.e.aC = ServerGameClock.nowMillis();
                aw_0.a(this.e, new av_0(-27));
                u_0.c("=======================> gui message cmd = -27 to server");
                this.e.eY = false;
                this.e.var_a_aI_a.d(this.e.eW);
            }
            catch (Exception exception) {
                try {
                    Thread.sleep(500L);
                }
                catch (InterruptedException interruptedException) {}
                if (aw_0.fa || this.e.var_a_aI_a == null) break block4;
                this.e.dG();
            }
        }
    }
}


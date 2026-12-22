/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.av_0;
import a.aw_0;
import java.util.Vector;

final class y
implements Runnable {
    private final Vector d;
    private aw_0 a;

    public y(aw_0 aw_02) {
        this.a = aw_02;
        this.d = new Vector();
    }

    public final void n(av_0 av_02) {
        this.d.addElement(av_02);
    }

    public final void run() {
        while (this.a.eX) {
            try {
                if (this.a.eZ) {
                    while (this.d.size() > 0) {
                        av_0 av_02 = (av_0)this.d.elementAt(0);
                        this.d.removeElementAt(0);
                        aw_0.a(this.a, av_02);
                    }
                }
                try {
                    Thread.sleep(10L);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    static Vector a(y y2) {
        return y2.d;
    }
}


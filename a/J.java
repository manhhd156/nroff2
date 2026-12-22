/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.ai_0;
import a.q_0;
import javax.microedition.lcdui.Image;

public final class J {
    public Image V;
    public int fv;
    public int fw;
    public int fx;

    public J(Image image, int n2) {
        this.V = image;
        this.fv = n2;
        this.fw = 0;
        this.fx = 0;
    }

    public final void b(q_0 q_02, int n2, int n3, int n4, int n5) {
        q_02.b(this.V, 0, 0, q_0.a(this.V), q_0.b(this.V), n2, n3, n4, n5);
        if (ai_0.jW % 1000 == 0) {
            ++this.fw;
            this.fx = this.fw;
        }
    }

    public final void a(q_0 q_02, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        if (q_0.a(this.V) != 1) {
            q_02.b(this.V, 0, n3 * n6, n6, n7, n2, n4, n5, n8);
            if (ai_0.jW % 1000 == 0) {
                ++this.fw;
                this.fx = this.fw;
            }
        }
    }
}


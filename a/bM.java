/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.bn_0;
import a.q_0;
import javax.microedition.lcdui.Image;

public final class bM {
    public int tL;
    public int tM;
    public int tN;
    public Image cj;

    public bM(int n2) {
        Image image = bn_0.a(n2);
        if (image != null) {
            this.cj = image;
            this.tL = bn_0.d[n2][0];
            this.tM = bn_0.d[n2][1] / bn_0.d[n2][2];
            this.tN = bn_0.d[n2][2];
        }
    }

    public bM(Image image, int n2, int n3) {
        if (image != null) {
            this.cj = image;
            this.tL = n2;
            this.tM = n3;
            this.tN = image.getHeight() / n3;
            if (this.tN <= 0) {
                this.tN = 1;
            }
        }
    }

    public final void a(int n2, int n3, int n4, int n5, int n6, q_0 q_02) {
        try {
            if (this.cj != null) {
                if (n2 > this.tN) {
                    n2 = this.tN;
                }
                q_02.a(this.cj, 0, n2 * this.tM, this.tL, this.tM, n5, n3, n4, n6);
                return;
            }
        }
        catch (Exception exception) {}
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.O;
import a.bn_0;
import a.q_0;

public final class bO
extends O {
    public static bO a = new bO("low");
    public static bO b = new bO("mid");
    public static bO c = new bO("mid2");
    public static bO d = new bO("hi");

    private void fa() {
        int n2 = this.size() - 1;
        while (n2 >= 0) {
            bn_0 bn_02 = (bn_0)this.elementAt(n2);
            if (bn_02 != null) {
                bn_02.eM();
                if (bn_02.fC) {
                    this.o(n2);
                }
            }
            --n2;
        }
    }

    public static void fb() {
        d.fa();
        b.fa();
        c.fa();
        a.fa();
    }

    public final void aM(q_0 q_02) {
        int n2 = 0;
        while (n2 < this.size()) {
            bn_0 bn_02 = (bn_0)this.elementAt(n2);
            if (bn_02 != null && !bn_02.fC) {
                ((bn_0)this.elementAt(n2)).aG(q_02);
            }
            ++n2;
        }
    }

    private void fc() {
        int n2 = this.size() - 1;
        while (n2 >= 0) {
            bn_0 bn_02 = (bn_0)this.elementAt(n2);
            if (bn_02 != null) {
                bn_02.fC = true;
                this.o(n2);
            }
            --n2;
        }
    }

    public static void fd() {
        d.fc();
        a.fc();
        b.fc();
        c.fc();
    }

    public static void b(bn_0 bn_02) {
        d.b(bn_02);
    }

    public static void c(bn_0 bn_02) {
        b.b(bn_02);
    }

    public static void d(bn_0 bn_02) {
        c.b(bn_02);
    }

    public static void e(bn_0 bn_02) {
        a.b(bn_02);
    }

    private bO(String string) {
        super(string);
    }
}


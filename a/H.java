/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.am;
import a.bu_0;
import a.q;

public final class H {
    public int fq;
    public byte C;
    public bu_0 a;

    public H() {
    }

    public H(int n2, int n3) {
        if (n2 == 22) {
            n2 = 6;
            n3 *= 1000;
        }
        if (n2 == 23) {
            n2 = 7;
            n3 *= 1000;
        }
        this.fq = n3;
        this.a = am.a_am_a().var_a_bu_0_arr_a[n2];
    }

    public final String b() {
        return q.a(this.a.hL, "#", String.valueOf(this.fq));
    }
}


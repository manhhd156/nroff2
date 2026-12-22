/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.ai_0;
import a.u_0;

/*
 * Renamed from a.aM
 */
public final class am_0 {
    private int om;
    private int on;
    private int oo;
    private int op;
    private int oq;
    public int or;
    public int os;
    public int ot;
    private int ou;
    private int ov;
    private int[] bA = new int[3];
    private boolean eG;
    private boolean eH;
    private int ow;
    private int ox;
    private int oy;

    public am_0() {
    }

    public am_0(int n2, int n3, int n4, int n5, int n6, int n7, int n8, boolean bl2) {
        this.oo = n2;
        this.op = n3;
        this.om = n4;
        this.on = n5;
        this.ot = 0;
        if (this.ot < 0) {
            this.ot = 0;
        }
    }

    public final void dq() {
        if (this.ot > 0) {
            int n2;
            int n3;
            if (ai_0.cm) {
                if (!this.eG && ai_0.b(this.oo, this.op, this.om, this.on)) {
                    n3 = 0;
                    while (n3 < this.bA.length) {
                        this.bA[n3] = ai_0.jR;
                        ++n3;
                    }
                    this.ov = ai_0.jR;
                    this.eG = true;
                    this.eH = this.ow != 0;
                    this.ow = 0;
                } else if (this.eG) {
                    ++this.ou;
                    if (this.ou > 5 && this.ov == ai_0.jR && !this.eH) {
                        this.ov = -1000;
                    }
                    if ((n3 = ai_0.jR - this.bA[0]) != 0 && this.oq != -1) {
                        this.oq = -1;
                    }
                    n2 = this.bA.length - 1;
                    while (n2 > 0) {
                        this.bA[n2] = this.bA[n2 - 1];
                        --n2;
                    }
                    this.bA[0] = ai_0.jR;
                    this.or -= n3;
                    if (this.or < 0) {
                        this.or = 0;
                    }
                    if (this.or > this.ot) {
                        this.or = this.ot;
                    }
                    if (this.os < 0 || this.os > this.ot) {
                        n3 /= 2;
                    }
                    this.os -= n3;
                }
            }
            if (ai_0.cn && this.eG) {
                n3 = ai_0.jR - this.bA[0];
                ai_0.cn = false;
                if (u_0.j(n3) < 20 && u_0.j(ai_0.jR - this.ov) < 20 && !this.eH && ai_0.cq) {
                    this.ow = 0;
                    this.or = this.os;
                    this.ov = -1000;
                    this.ou = 0;
                } else if (this.oq != -1 && this.ou > 5) {
                    this.ou = 0;
                } else if (this.oq == -1 && !this.eH) {
                    if (this.os < 0) {
                        this.or = 0;
                    } else if (this.os > this.ot) {
                        this.or = this.ot;
                    } else {
                        n2 = ai_0.jR - this.bA[0] + (this.bA[0] - this.bA[1]) + (this.bA[1] - this.bA[2]);
                        int n4 = n2 > 10 ? 10 : (n2 < -10 ? -10 : 0);
                        this.ow = -n4 * 100;
                    }
                }
                this.eG = false;
                this.ou = 0;
                ai_0.cn = false;
            }
            if (this.os <= 0) {
                this.os = 0;
            }
            if (this.os >= this.ot) {
                this.os = this.ot;
            }
        }
    }

    public final void dr() {
        if (this.ow != 0 && !this.eG) {
            this.or += this.ow / 100;
            if (this.or < 0) {
                this.or = 0;
            } else if (this.or > this.ot) {
                this.or = this.ot;
            } else {
                this.os = this.or;
            }
            this.ow = this.ow * 9 / 10;
            if (this.ow < 100 && this.ow > -100) {
                this.ow = 0;
            }
        }
        if (this.os != this.or && !this.eG) {
            this.ox = this.or - this.os << 2;
            this.oy += this.ox;
            this.os += this.oy >> 4;
            this.oy &= 0xF;
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.ai_0;
import a.bg;
import a.u_0;

public final class x {
    public int dT;
    public int dU;
    public int dV;
    public int dW;
    public int dX;
    public int dY;
    public int dZ;
    public int ea;
    private int eb;
    private int ec;
    public int ed;
    public int ee;
    public int ef;
    public int eg;
    private int eh;
    private int ei;
    private int[] I = new int[3];
    public boolean aV;
    private boolean aW;
    private int ej;
    public int ek;
    public int el;
    private int em;
    private boolean aX = true;

    public final bg a() {
        int n2;
        int n3;
        if (this.aX) {
            int n4;
            int n5 = 0;
            x x2 = this;
            int n6 = this.eb;
            int n7 = this.ec;
            int n8 = this.ed;
            int n9 = this.ee;
            if (ai_0.cm) {
                if (!this.aV && ai_0.b(n6, n7, n8, n9)) {
                    n4 = 0;
                    while (n4 < x2.I.length) {
                        x2.I[0] = ai_0.jR;
                        ++n4;
                    }
                    x2.ei = ai_0.jR;
                    x2.aV = true;
                    x2.ek = -1;
                    x2.aW = x2.ej != 0;
                    x2.ej = 0;
                } else if (this.aV) {
                    ++this.eh;
                    if (this.eh > 5 && this.ei == ai_0.jR && !this.aW) {
                        this.ei = -1000;
                        if (this.em > 1) {
                            n8 = (this.dU + ai_0.jR - n7) / this.el;
                            n5 = (this.dT + ai_0.jQ - n6) / this.el;
                            this.ek = n8 * this.em + n5;
                        } else {
                            this.ek = (this.dU + ai_0.jR - n7) / this.el;
                        }
                    }
                    if ((n8 = ai_0.jR - this.I[0]) != 0 && this.ek != -1) {
                        this.ek = -1;
                    }
                    n4 = this.I.length - 1;
                    while (n4 > 0) {
                        x2.I[n4] = x2.I[n4 - 1];
                        --n4;
                    }
                    x2.I[0] = ai_0.jR;
                    x2.dU -= n8;
                    if (x2.dU < 0) {
                        x2.dU = 0;
                    }
                    if (x2.dU > x2.eg) {
                        x2.dU = x2.eg;
                    }
                    if (x2.dW < 0 || x2.dW > x2.eg) {
                        n8 /= 2;
                    }
                    x2.dW -= n8;
                }
            }
            n4 = 0;
            if (ai_0.co && x2.aV) {
                n5 = ai_0.jR - x2.I[0];
                ai_0.co = false;
                if (u_0.j(n5) < 20 && u_0.j(ai_0.jR - x2.ei) < 20 && !x2.aW) {
                    x2.ej = 0;
                    x2.dU = x2.dW;
                    x2.ei = -1000;
                    if (x2.em > 1) {
                        n5 = (x2.dU + ai_0.jR - n7) / x2.el;
                        n6 = (x2.dT + ai_0.jQ - n6) / x2.el;
                        x2.ek = n5 * x2.em + n6;
                    } else {
                        x2.ek = (x2.dU + ai_0.jR - n7) / x2.el;
                    }
                    x2.eh = 0;
                    n4 = 1;
                } else if (x2.ek != -1 && x2.eh > 5) {
                    x2.eh = 0;
                    n4 = 1;
                } else if (x2.ek == -1 && !x2.aW) {
                    if (x2.dW < 0) {
                        x2.dU = 0;
                    } else if (x2.dW > x2.eg) {
                        x2.dU = x2.eg;
                    } else {
                        n5 = ai_0.jR - x2.I[0] + (x2.I[0] - x2.I[1]) + (x2.I[1] - x2.I[2]);
                        int n10 = n5 > 10 ? 10 : (n5 < -10 ? -10 : 0);
                        x2.ej = -n10 * 100;
                    }
                }
                x2.aV = false;
                x2.eh = 0;
                ai_0.co = false;
            }
            bg bg2 = new bg();
            new bg().qi = x2.ek;
            bg2.fp = n4;
            bg2.fo = x2.aV;
            return bg2;
        }
        x x3 = this;
        int n11 = this.eb;
        int n12 = this.ec;
        int n13 = this.ed;
        int n14 = this.ee;
        if (ai_0.cm) {
            if (!this.aV && ai_0.b(n11, n12, n13, n14)) {
                n3 = 0;
                while (n3 < x3.I.length) {
                    x3.I[0] = ai_0.jQ;
                    ++n3;
                }
                x3.ei = ai_0.jQ;
                x3.aV = true;
                x3.ek = -1;
                x3.aW = x3.ej != 0;
                x3.ej = 0;
            } else if (this.aV) {
                ++this.eh;
                if (this.eh > 5 && this.ei == ai_0.jQ && !this.aW) {
                    this.ei = -1000;
                    this.ek = (this.dT + ai_0.jQ - n11) / this.el;
                }
                if ((n3 = ai_0.jQ - this.I[0]) != 0 && this.ek != -1) {
                    this.ek = -1;
                }
                n2 = this.I.length - 1;
                while (n2 > 0) {
                    x3.I[n2] = x3.I[n2 - 1];
                    --n2;
                }
                x3.I[0] = ai_0.jQ;
                x3.dT -= n3;
                if (x3.dT < 0) {
                    x3.dT = 0;
                }
                if (x3.dT > x3.ef) {
                    x3.dT = x3.ef;
                }
                if (x3.dV < 0 || x3.dV > x3.ef) {
                    n3 /= 2;
                }
                x3.dV -= n3;
            }
        }
        n3 = 0;
        if (ai_0.co && x3.aV) {
            n14 = ai_0.jQ - x3.I[0];
            ai_0.co = false;
            if (u_0.j(n14) < 20 && u_0.j(ai_0.jQ - x3.ei) < 20 && !x3.aW) {
                x3.ej = 0;
                x3.dT = x3.dV;
                x3.ei = -1000;
                x3.ek = (x3.dT + ai_0.jQ - n11) / x3.el;
                x3.eh = 0;
                n3 = 1;
            } else if (x3.ek != -1 && x3.eh > 5) {
                x3.eh = 0;
                n3 = 1;
            } else if (x3.ek == -1 && !x3.aW) {
                if (x3.dV < 0) {
                    x3.dT = 0;
                } else if (x3.dV > x3.ef) {
                    x3.dT = x3.ef;
                } else {
                    n11 = ai_0.jQ - x3.I[0] + (x3.I[0] - x3.I[1]) + (x3.I[1] - x3.I[2]);
                    n2 = n11 > 10 ? 10 : (n11 < -10 ? -10 : 0);
                    x3.ej = -n2 * 100;
                }
            }
            x3.aV = false;
            x3.eh = 0;
            ai_0.co = false;
        }
        bg bg3 = new bg();
        new bg().qi = x3.ek;
        bg3.fp = n3;
        bg3.fo = x3.aV;
        return bg3;
    }

    public final void az() {
        if (this.ej != 0 && !this.aV) {
            if (this.aX) {
                this.dU += this.ej / 100;
                if (this.dU < 0) {
                    this.dU = 0;
                } else if (this.dU > this.eg) {
                    this.dU = this.eg;
                } else {
                    this.dW = this.dU;
                }
            } else {
                this.dT += this.ej / 100;
                if (this.dT < 0) {
                    this.dT = 0;
                } else if (this.dT > this.ef) {
                    this.dT = this.ef;
                } else {
                    this.dV = this.dT;
                }
            }
            this.ej = this.ej * 9 / 10;
            if (this.ej < 100 && this.ej > -100) {
                this.ej = 0;
            }
        }
        if (this.dV != this.dT && !this.aV) {
            this.dX = this.dT - this.dV << 2;
            this.dZ += this.dX;
            this.dV += this.dZ >> 4;
            this.dZ &= 0xF;
        }
        if (this.dW != this.dU && !this.aV) {
            this.dY = this.dU - this.dW << 2;
            this.ea += this.dY;
            this.dW += this.ea >> 4;
            this.ea &= 0xF;
        }
    }

    public final void a(int n2, int n3, int n4, int n5, int n6, int n7, boolean bl2, int n8) {
        this.eb = n4;
        this.ec = n5;
        this.el = n3;
        this.ed = n6;
        this.ee = n7;
        this.aX = true;
        this.em = 1;
        n4 = n2;
        this.eg = n4 * n3 - n7;
        if (this.eg < 0) {
            this.eg = 0;
        }
        if (this.ef < 0) {
            this.ef = 0;
        }
    }

    public final void k(int n2) {
        if (this.aX) {
            this.dU = n2 -= (this.ee - this.el) / 2;
            if (this.dU < 0) {
                this.dU = 0;
            }
            if (this.dU > this.eg) {
                this.dU = this.eg;
                return;
            }
        } else {
            this.dT = n2 -= (this.ed - this.el) / 2;
            if (this.dT < 0) {
                this.dT = 0;
            }
            if (this.dT > this.ef) {
                this.dT = this.ef;
            }
        }
    }
}


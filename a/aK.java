/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.W;
import patch.BrolyCollection397;

public final class aK {
    public W a;
    public short Q;
    public int og;
    public long ay;
    public int oh;
    public long az;
    public int oi;
    public int oj;
    public int ok;
    public boolean eF = false;
    public short R;
    public String gZ;
    public short S;

    public final String c() {
        if (BrolyCollection397.cooldownUi(this) % 1000 == 0) {
            return String.valueOf(BrolyCollection397.cooldownUi(this) / 1000);
        }
        int n2 = BrolyCollection397.cooldownUi(this) % 1000;
        return String.valueOf(BrolyCollection397.cooldownUi(this) / 1000) + "." + (n2 % 100 == 0 ? n2 / 100 : n2 / 10);
    }
}


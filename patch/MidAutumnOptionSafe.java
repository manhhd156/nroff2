/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.w_0;

public final class MidAutumnOptionSafe {
    private MidAutumnOptionSafe() {
    }

    private static int count(w_0 w_02) {
        if (w_02 == null || w_02.cE == null || w_02.cF == null) {
            return 0;
        }
        int n2 = w_02.xk;
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 > w_02.cE.length) {
            n2 = w_02.cE.length;
        }
        if (n2 > w_02.cF.length) {
            n2 = w_02.cF.length;
        }
        return n2;
    }

    private static void syncPrimary(w_0 w_02) {
        if (w_02 == null) {
            return;
        }
        int n2 = MidAutumnOptionSafe.count(w_02);
        if (n2 > 0) {
            w_02.xi = w_02.cE[0];
            w_02.xj = w_02.cF[0];
        } else {
            w_02.xi = -1;
            w_02.xj = 0;
        }
    }

    public static void dedupeAll(w_0 w_02) {
        int n2;
        if (w_02 == null || w_02.cE == null || w_02.cF == null) {
            return;
        }
        int n3 = MidAutumnOptionSafe.count(w_02);
        int n4 = 0;
        for (n2 = 0; n2 < n3; ++n2) {
            int n5 = w_02.cE[n2];
            int n6 = w_02.cF[n2];
            if (n5 < 0) continue;
            int n7 = -1;
            for (int i = 0; i < n4; ++i) {
                if (w_02.cE[i] != n5) continue;
                n7 = i;
                break;
            }
            if (n7 >= 0) {
                w_02.cF[n7] = n6;
                continue;
            }
            if (n4 != n2) {
                w_02.cE[n4] = n5;
                w_02.cF[n4] = n6;
            }
            ++n4;
        }
        for (n2 = n4; n2 < n3; ++n2) {
            w_02.cE[n2] = -1;
            w_02.cF[n2] = 0;
        }
        w_02.xk = n4;
        MidAutumnOptionSafe.syncPrimary(w_02);
    }

    public static void upsert(w_0 w_02, int n2, int n3) {
        if (w_02 == null) {
            return;
        }
        MidAutumnOptionSafe.dedupeAll(w_02);
        int n4 = MidAutumnOptionSafe.count(w_02);
        for (int i = 0; i < n4; ++i) {
            if (w_02.cE[i] != n2) continue;
            w_02.cF[i] = n3;
            MidAutumnOptionSafe.syncPrimary(w_02);
            return;
        }
        try {
            w_02.v(n2, n3);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        MidAutumnOptionSafe.dedupeAll(w_02);
    }

    public static void ensure(w_0 w_02, int n2, int n3) {
        if (w_02 == null) {
            return;
        }
        MidAutumnOptionSafe.dedupeAll(w_02);
        int n4 = MidAutumnOptionSafe.count(w_02);
        for (int i = 0; i < n4; ++i) {
            if (w_02.cE[i] != n2) continue;
            return;
        }
        try {
            w_02.v(n2, n3);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        MidAutumnOptionSafe.dedupeAll(w_02);
    }

    public static void removeAll(w_0 w_02, int n2) {
        int n3;
        if (w_02 == null || w_02.cE == null || w_02.cF == null) {
            return;
        }
        int n4 = MidAutumnOptionSafe.count(w_02);
        int n5 = 0;
        for (n3 = 0; n3 < n4; ++n3) {
            if (w_02.cE[n3] == n2) continue;
            if (n5 != n3) {
                w_02.cE[n5] = w_02.cE[n3];
                w_02.cF[n5] = w_02.cF[n3];
            }
            ++n5;
        }
        for (n3 = n5; n3 < n4; ++n3) {
            w_02.cE[n3] = -1;
            w_02.cF[n3] = 0;
        }
        w_02.xk = n5;
        MidAutumnOptionSafe.syncPrimary(w_02);
    }
}


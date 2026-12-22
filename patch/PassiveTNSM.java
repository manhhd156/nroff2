/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.aa;
import a.a.r_0;

public final class PassiveTNSM {
    private static final int CAP = 128;
    private static int[] ids = new int[128];
    private static int[] dmgs = new int[128];
    private static boolean[] f1 = new boolean[128];
    private static boolean[] f2 = new boolean[128];
    private static int count = 0;

    private PassiveTNSM() {
    }

    public static synchronized boolean hit(int n2, int n3, boolean bl2, boolean bl3) {
        if (n3 <= 0) {
            return false;
        }
        if (count >= 128) {
            return false;
        }
        PassiveTNSM.ids[PassiveTNSM.count] = n2;
        PassiveTNSM.dmgs[PassiveTNSM.count] = n3;
        PassiveTNSM.f1[PassiveTNSM.count] = bl2;
        PassiveTNSM.f2[PassiveTNSM.count] = bl3;
        ++count;
        return true;
    }

    public static synchronized void tick() {
        if (count <= 0) {
            return;
        }
        int n2 = count;
        count = 0;
        H h = null;
        long l2 = 0L;
        long l3 = 0L;
        try {
            r_0 r_02 = r_0.a();
            if (r_02 != null && (h = r_02.var_a_a_H_b) != null) {
                l2 = h.bT;
                l3 = h.bU;
            }
        }
        catch (Throwable throwable) {
            h = null;
        }
        for (int i = 0; i < n2; ++i) {
            int n3 = ids[i];
            int n4 = dmgs[i];
            boolean bl2 = f1[i];
            boolean bl3 = f2[i];
            try {
                aa.a(n3, n4, bl2, bl3);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (h == null) continue;
            h.bT = l2;
            h.bU = l3;
        }
    }
}


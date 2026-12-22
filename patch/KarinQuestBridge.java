/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.W;
import a.a.r_0;
import a.a.x;

public final class KarinQuestBridge {
    public static Object player() {
        r_0 r_02 = r_0.a();
        if (r_02 == null) {
            return null;
        }
        return r_02.var_a_a_H_b;
    }

    public static int task(Object object) {
        if (object == null) {
            return -1;
        }
        return ((H)object).yk;
    }

    public static int step(Object object) {
        if (object == null) {
            return -1;
        }
        return ((H)object).an;
    }

    public static int progress(Object object) {
        if (object == null) {
            return -1;
        }
        return ((H)object).ao;
    }

    public static int planet(Object object) {
        if (object == null) {
            return -1;
        }
        return ((H)object).aX;
    }

    public static void setTask(Object object, int n2) {
        if (object != null) {
            ((H)object).yk = n2;
        }
    }

    public static void setStep(Object object, int n2) {
        if (object != null) {
            ((H)object).an = (short)n2;
        }
    }

    public static void setProgress(Object object, int n2) {
        if (object != null) {
            ((H)object).ao = (short)n2;
        }
    }

    public static void sync(Object object, boolean bl2) {
        if (object != null) {
            H h = (H)object;
            if (bl2) {
                x.b(h, true);
            }
            W.N(h);
            r_0 r_02 = r_0.a();
            if (r_02 != null) {
                r_02.fL();
            }
        }
    }

    public static long power(Object object) {
        if (object == null) {
            return 0L;
        }
        return ((H)object).bS;
    }
}


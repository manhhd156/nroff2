/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import a.m;
import patch.BGAccess;
import patch.DT;

public final class BlackRoseCollectionDrop {
    private static final int ROSE_BOSS_ID = -30111;
    private static final int FRAGMENT_ID = 2100;

    private BlackRoseCollectionDrop() {
    }

    private static boolean isRose(c_0 c_02) {
        if (c_02 == null) {
            return false;
        }
        try {
            if (c_02.var_int_z == -30111) {
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            String string = c_02.var_java_lang_String_h;
            return string != null && ("GOKU BLACK ROSE".equalsIgnoreCase(string) || "Goku Black Rose".equalsIgnoreCase(string));
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static void tryDrop(c_0 c_02) {
        if (!BlackRoseCollectionDrop.isRose(c_02)) {
            return;
        }
        try {
            m m2 = new m();
            m2.cp = c_02.var_int_p;
            m2.cq = c_02.var_int_q;
            m2.cI = 1;
            int n2 = 1 + BGAccess.random(2);
            int n3 = BGAccess.drop5(m2, 2100, n2, -1, 0);
            if (n3 >= 0) {
                DT.autoAttract(n3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


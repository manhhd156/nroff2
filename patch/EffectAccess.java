/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;

public final class EffectAccess {
    private EffectAccess() {
    }

    public static int count() {
        try {
            return c_0.var_java_util_Vector_a == null ? 0 : c_0.var_java_util_Vector_a.size();
        }
        catch (Throwable throwable) {
            return 0;
        }
    }
}


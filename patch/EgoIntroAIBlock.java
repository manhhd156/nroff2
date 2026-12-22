/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.lang.reflect.Field;

public final class EgoIntroAIBlock {
    private static Field stunField;

    private EgoIntroAIBlock() {
    }

    public static long nativeAIGate(c_0 c_02) {
        if (c_02 == null) {
            return 0L;
        }
        if (c_02.var_int_z != -30402) {
            return c_02.var_long_c;
        }
        try {
            if (stunField == null) {
                stunField = c_0.class.getDeclaredField("blackRoseStunUntil");
                stunField.setAccessible(true);
            }
            stunField.setLong(c_02, Long.MAX_VALUE);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return 1L;
    }
}


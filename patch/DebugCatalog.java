/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.BackVisualRegistry;
import patch.NewDisciple2;

public final class DebugCatalog {
    private DebugCatalog() {
    }

    public static String[][] tabs(String[][] stringArray) {
        try {
            BackVisualRegistry.ensureAll();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return stringArray;
    }

    public static String[][] shop(String[][] stringArray) {
        return NewDisciple2.shopRows(stringArray);
    }

    public static String[] options(String[] stringArray) {
        return stringArray;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.MidAutumnSpecialBox;
import patch.MidAutumnUnique;

public final class MidAutumnUseBox {
    private MidAutumnUseBox() {
    }

    public static boolean use(Object object, Object object2) {
        if (MidAutumnSpecialBox.use(object, object2)) {
            return true;
        }
        return MidAutumnUnique.use(object, object2);
    }
}


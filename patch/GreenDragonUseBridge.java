/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.w_0;
import patch.CollectionFragmentSystem;
import patch.GreenDragonBox;

public final class GreenDragonUseBridge {
    private GreenDragonUseBridge() {
    }

    public static boolean use(Object object, Object object2) {
        try {
            if (object instanceof H && object2 instanceof w_0 && GreenDragonBox.use((H)object, (w_0)object2)) {
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return CollectionFragmentSystem.use(object, object2);
    }
}


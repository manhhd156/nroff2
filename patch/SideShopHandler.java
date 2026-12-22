/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.aE;
import patch.GodWheel;
import patch.GodWheelFix;

public final class SideShopHandler
implements aE {
    public static final SideShopHandler INSTANCE = new SideShopHandler();

    private SideShopHandler() {
    }

    public void a(int n2, Object object) {
        GodWheelFix.noteSelected(object);
        GodWheel.handleSideShopAction(n2, object);
    }
}


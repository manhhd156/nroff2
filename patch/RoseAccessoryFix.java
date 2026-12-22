/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.aY;
import a.c_0;
import a.f_0;
import a.q_0;
import patch.BackVisualRegistry;
import patch.RoseAccessoryGate;

public final class RoseAccessoryFix {
    private static boolean accessoryPass;
    private static c_0 pendingCh;
    private static q_0 pendingG;
    private static int pendingX;
    private static int pendingY;
    private static int pendingDir;
    private static boolean pending;

    private RoseAccessoryFix() {
    }

    public static boolean isAccessoryPass() {
        return accessoryPass;
    }

    public static void beginFrame(c_0 c_02, q_0 q_02) {
        pendingCh = c_02;
        pendingG = q_02;
        pending = false;
    }

    public static void renderBack(c_0 c_02, q_0 q_02, int n2, int n3, int n4, boolean bl2) {
        if (c_02 == null || q_02 == null || !bl2 || !RoseAccessoryGate.canDrawBack(c_02)) {
            return;
        }
        pendingCh = c_02;
        pendingG = q_02;
        pendingX = n2;
        pendingY = n3;
        pendingDir = n4;
        pending = true;
    }

    public static void flushBack(c_0 c_02, q_0 q_02) {
        if (!pending || c_02 == null || q_02 == null || pendingCh != c_02 || pendingG != q_02) {
            return;
        }
        int n2 = pendingX;
        int n3 = pendingY;
        int n4 = pendingDir;
        pending = false;
        RoseAccessoryFix.drawNow(c_02, q_02, n2, n3, n4);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void drawNow(c_0 c_02, q_0 q_02, int n2, int n3, int n4) {
        if (!RoseAccessoryGate.canDrawBack(c_02)) {
            return;
        }
        int n5 = c_02.aE;
        if (n5 < 0) {
            return;
        }
        BackVisualRegistry.ensure(n5);
        String string = String.valueOf(n5);
        f_0 f_02 = (f_0)f_0.a.get(string);
        if (f_02 == null) {
            f_02 = new f_0();
            f_0.a.put(string, f_02);
            aY.a().X(n5);
            return;
        }
        if (f_02.e == null) {
            return;
        }
        accessoryPass = true;
        try {
            c_02.a(q_02, f_02.e, n2, n3, n4, true);
        }
        finally {
            accessoryPass = false;
        }
    }
}


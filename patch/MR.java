/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.MyuuRoam;
import patch.TB;

public final class MR {
    private MR() {
    }

    public static void tick() {
        TB.tick();
        MyuuRoam.tick();
    }
}


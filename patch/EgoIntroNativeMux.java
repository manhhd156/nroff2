/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import patch.BrolyWorldBoss214;
import patch.BrolyZWorldBoss215;
import patch.DH23Access;
import patch.GokuUiBossBridge;

public final class EgoIntroNativeMux {
    private EgoIntroNativeMux() {
    }

    public static boolean skipNativeActor(boolean bl2, c_0 c_02) {
        if (BrolyZWorldBoss215.isBossActor(c_02)) {
            return true;
        }
        if (c_02 != null && (DH23Access.z(c_02) == -30402 || BrolyWorldBoss214.isBossActor(c_02))) {
            return true;
        }
        return GokuUiBossBridge.skipNativeActor(bl2, c_02);
    }
}


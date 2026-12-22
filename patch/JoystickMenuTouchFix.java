/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ai_0;
import a.aj_0;
import a.am;

public final class JoystickMenuTouchFix {
    private JoystickMenuTouchFix() {
    }

    public static boolean shouldConsumeJoystickEvent() {
        boolean bl2;
        if (!ai_0.joystickOwnedTouchPatch) {
            return false;
        }
        int n2 = ai_0.jS;
        int n3 = ai_0.jT;
        boolean bl3 = bl2 = n2 >= 0 && n2 <= 80 && n3 >= ai_0.kc && n3 <= ai_0.ka;
        if (bl2) {
            return true;
        }
        ai_0.joystickOwnedTouchPatch = false;
        aj_0 aj_02 = am.var_a_aj_0_a;
        if (aj_02 != null) {
            aj_02.forceReleasePatch();
        }
        return false;
    }
}


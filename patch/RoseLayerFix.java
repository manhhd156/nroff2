/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import a.q_0;
import patch.BlackRoseBoss;
import patch.PetFollower;
import patch.RoseCollectionAuraMux;

public final class RoseLayerFix {
    private RoseLayerFix() {
    }

    public static void renderMountBefore(c_0 c_02, q_0 q_02) {
        if (c_02 == null || q_02 == null) {
            return;
        }
        if (!BlackRoseBoss.hasRoseCostume(c_02)) {
            c_02.b(q_02);
        }
    }

    public static void renderMountAfter(c_0 c_02, q_0 q_02) {
        if (c_02 == null || q_02 == null) {
            return;
        }
        if (BlackRoseBoss.hasRoseCostume(c_02)) {
            c_02.b(q_02);
        }
    }

    public static void drawPetBefore(c_0 c_02, q_0 q_02) {
        if (c_02 == null || q_02 == null) {
            return;
        }
        RoseCollectionAuraMux.drawBehind(c_02, q_02);
        if (!BlackRoseBoss.hasRoseCostume(c_02)) {
            PetFollower.draw(q_02);
        }
    }

    public static void drawPetAfter(c_0 c_02, q_0 q_02) {
        if (c_02 == null || q_02 == null) {
            return;
        }
        if (BlackRoseBoss.hasRoseCostume(c_02)) {
            PetFollower.draw(q_02);
        }
    }

    public static void suppressDashOnMount(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        if (BlackRoseBoss.hasRoseCostume(c_02) && c_02.patchRoseMountFlying()) {
            BlackRoseBoss.costumeMoveUntil = 0L;
        }
    }
}


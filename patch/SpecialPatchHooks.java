/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import a.q_0;
import patch.DH23Access;
import patch.GokuUiAltSpecial;
import patch.GokuUiEffectLayer;
import patch.GokuUiGodlyCombat;
import patch.GokuUiGuidingCombat;
import patch.GokuUiKameCombat;
import patch.GokuUiSecretCombat;
import patch.GokuUiSparkingCombat;
import patch.GokuUiSpecialCombat;
import patch.GokuUiThirdSpecial;

public final class SpecialPatchHooks {
    private static boolean selected;
    private static boolean pendingGuiding;
    private static boolean pendingGodly;

    private SpecialPatchHooks() {
    }

    public static void reset() {
        selected = false;
        pendingGuiding = false;
        pendingGodly = false;
        GokuUiGodlyCombat.reset();
        GokuUiGuidingCombat.reset();
        GokuUiSparkingCombat.reset();
        GokuUiThirdSpecial.reset();
        GokuUiKameCombat.reset();
        GokuUiSecretCombat.reset();
        GokuUiAltSpecial.reset();
        GokuUiSpecialCombat.resetOriginal();
    }

    public static void arm(c_0 c_02, c_0 c_03, long l2) {
        SpecialPatchHooks.reset();
        if (DH23Access.random(2) == 0) {
            GokuUiSpecialCombat.armOriginal(c_02, c_03, l2);
        } else {
            int n2 = DH23Access.random(4);
            pendingGuiding = n2 == 0;
            pendingGodly = n2 == 1;
            GokuUiSparkingCombat.arm(c_02, c_03, l2);
        }
    }

    public static boolean ownsTurn() {
        return GokuUiGodlyCombat.active() || GokuUiGuidingCombat.active() || GokuUiSparkingCombat.active() || GokuUiThirdSpecial.active() || GokuUiKameCombat.active() || GokuUiSecretCombat.active() || GokuUiAltSpecial.active() || GokuUiSpecialCombat.ownsTurnOriginal();
    }

    private static boolean switchPending(c_0 c_02, c_0 c_03, long l2) {
        boolean bl2 = pendingGuiding;
        boolean bl3 = pendingGodly;
        if (!bl2 && !bl3 || GokuUiSparkingCombat.phaseForTest() == 0) {
            return false;
        }
        GokuUiSparkingCombat.reset();
        pendingGuiding = false;
        pendingGodly = false;
        if (bl2) {
            GokuUiGuidingCombat.arm(c_02, c_03, l2);
        } else {
            GokuUiGodlyCombat.arm(c_02, c_03, l2);
        }
        return true;
    }

    public static boolean tick(c_0 c_02, c_0 c_03, long l2) {
        if (GokuUiGodlyCombat.active()) {
            return GokuUiGodlyCombat.tick(c_02, c_03, l2);
        }
        if (GokuUiGuidingCombat.active()) {
            return GokuUiGuidingCombat.tick(c_02, c_03, l2);
        }
        if (GokuUiSparkingCombat.active()) {
            if (SpecialPatchHooks.switchPending(c_02, c_03, l2)) {
                return SpecialPatchHooks.tick(c_02, c_03, l2);
            }
            boolean bl2 = GokuUiSparkingCombat.tick(c_02, c_03, l2);
            SpecialPatchHooks.switchPending(c_02, c_03, l2);
            return bl2;
        }
        if (GokuUiSecretCombat.active()) {
            return GokuUiSecretCombat.tick(c_02, c_03, l2);
        }
        if (GokuUiKameCombat.active()) {
            return GokuUiKameCombat.tick(c_02, c_03, l2);
        }
        if (GokuUiThirdSpecial.active()) {
            return GokuUiThirdSpecial.tick(c_02, c_03, l2);
        }
        if (GokuUiAltSpecial.active()) {
            return GokuUiAltSpecial.tick(c_02, c_03, l2);
        }
        boolean bl3 = GokuUiSpecialCombat.tickOriginal(c_02, c_03, l2);
        if (!selected && GokuUiSpecialCombat.ownsTurnOriginal() && GokuUiSpecialCombat.phaseForTest() == 3) {
            selected = true;
            int n2 = DH23Access.random(5);
            if (n2 > 0) {
                GokuUiSpecialCombat.resetOriginal();
                if (n2 == 1) {
                    GokuUiAltSpecial.arm(c_02, c_03, l2);
                } else if (n2 == 2) {
                    GokuUiThirdSpecial.arm(c_02, c_03, l2);
                } else if (n2 == 3) {
                    GokuUiKameCombat.arm(c_02, c_03, l2);
                } else {
                    GokuUiSecretCombat.arm(c_02, c_03, l2);
                }
            }
        }
        return bl3;
    }

    public static boolean render(c_0 c_02, q_0 q_02) {
        if (GokuUiGodlyCombat.active()) {
            boolean bl2 = GokuUiGodlyCombat.render(c_02, q_02);
            GokuUiEffectLayer.render(q_02);
            return bl2;
        }
        if (GokuUiGuidingCombat.active()) {
            boolean bl3 = GokuUiGuidingCombat.render(c_02, q_02);
            GokuUiEffectLayer.render(q_02);
            return bl3;
        }
        if (GokuUiSparkingCombat.active()) {
            boolean bl4 = GokuUiSparkingCombat.render(c_02, q_02);
            GokuUiEffectLayer.render(q_02);
            return bl4;
        }
        if (GokuUiSecretCombat.active()) {
            boolean bl5 = GokuUiSecretCombat.render(c_02, q_02);
            GokuUiEffectLayer.render(q_02);
            return bl5;
        }
        if (GokuUiKameCombat.active()) {
            boolean bl6 = GokuUiKameCombat.render(c_02, q_02);
            GokuUiEffectLayer.render(q_02);
            return bl6;
        }
        if (GokuUiThirdSpecial.active()) {
            boolean bl7 = GokuUiThirdSpecial.render(c_02, q_02);
            GokuUiEffectLayer.render(q_02);
            return bl7;
        }
        if (GokuUiAltSpecial.active()) {
            boolean bl8 = GokuUiAltSpecial.render(c_02, q_02);
            GokuUiEffectLayer.render(q_02);
            return bl8;
        }
        boolean bl9 = GokuUiSpecialCombat.renderOriginal(c_02, q_02);
        GokuUiEffectLayer.render(q_02);
        return bl9;
    }
}


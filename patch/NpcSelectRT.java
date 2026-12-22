/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.e_0;
import a.ba;
import patch.BeastExitGuard;
import patch.BeastSecretBase;
import patch.BrolyMap214;
import patch.DeathArena;
import patch.KKRBridge;
import patch.KaioLimitMenu;
import patch.KaioTravel;
import patch.KarinLadder;
import patch.WhisReturnNpc;

public final class NpcSelectRT {
    private NpcSelectRT() {
    }

    public static boolean onNpcSelectPacket(byte[] byArray) {
        if (BrolyMap214.onNpcSelectPacket(byArray)) {
            return true;
        }
        if (BeastSecretBase.onPacket(byArray, ba.pU)) {
            return true;
        }
        if (byArray == null || byArray.length < 3) {
            return false;
        }
        int n2 = (byArray[0] & 0xFF) << 8 | byArray[1] & 0xFF;
        int n3 = ba.pU;
        int n4 = byArray[2] & 0xFF;
        if (WhisReturnNpc.handle(n2, n3, n4)) {
            return true;
        }
        if (n3 == 154 && n2 == 56 && n4 == 5) {
            if (!KKRBridge.teleport(211, 360, 480)) {
                e_0.B("Kh\u00f4ng th\u1ec3 v\u00e0o \u0110\u1ea5u Tr\u01b0\u1eddng S\u1ee9c M\u1ea1nh l\u00fac n\u00e0y.");
            }
            return true;
        }
        if (BeastExitGuard.handle(n2, n3, n4)) {
            return true;
        }
        if (DeathArena.onNpcSelect(n2, n3, n4)) {
            return true;
        }
        if (n3 == 112 && n2 == 21 && n4 == 0) {
            KKRBridge.capsuleTravel(5, 1156, 5);
            return true;
        }
        if (KaioTravel.handle(n2, n3, n4)) {
            return true;
        }
        if (KaioLimitMenu.handle(n2, n3, n4)) {
            return true;
        }
        return KarinLadder.onNpcSelect(n2, n3, n4);
    }
}


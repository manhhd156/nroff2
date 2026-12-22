/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ai_0;
import a.bP;
import a.ba;
import a.c_0;
import a.q_0;
import patch.BrolyIntro214;
import patch.BrolyKiEnergy214;
import patch.BrolyWorldBoss214;
import patch.DH23Access;
import patch.OfflineZone;

public final class BrolyStatusHud214 {
    private static final long MAX_HP = 10000000000L;
    private static final int MAX_WIDTH = 170;

    private BrolyStatusHud214() {
    }

    private static int clamp(int n2, int n3) {
        return Math.max(0, Math.min(n3, n2));
    }

    private static void rect(q_0 q_02, int n2, int n3, int n4, int n5, int n6) {
        if (n4 > 0 && n5 > 0) {
            q_02.a(n2, n3, n4, n5, n6);
        }
    }

    private static void health(q_0 q_02, int n2, int n3, long l2) {
        BrolyStatusHud214.rect(q_02, n2 - 5, 23, n3 + 10, 14, 329735);
        BrolyStatusHud214.rect(q_02, n2 - 4, 22, n3 + 8, 13, 1187094);
        BrolyStatusHud214.rect(q_02, n2 - 3, 21, n3 + 6, 2, 4084804);
        BrolyStatusHud214.rect(q_02, n2 - 2, 22, n3 + 4, 1, 7375735);
        BrolyStatusHud214.rect(q_02, n2 - 3, 34, n3 + 6, 2, 926230);
        BrolyStatusHud214.rect(q_02, n2 - 2, 33, n3 + 4, 1, 3895366);
        BrolyStatusHud214.rect(q_02, n2, 23, n3, 10, 132869);
        BrolyStatusHud214.rect(q_02, n2 + 2, 24, n3 - 4, 1, 3496258);
        BrolyStatusHud214.rect(q_02, n2 + 3, 25, n3 - 6, 7, 464140);
        int n4 = n3 - 8;
        for (int i = 0; i < n4 / 12; ++i) {
            int n5 = n2 + 5 + i * 12;
            BrolyStatusHud214.rect(q_02, n5, 27, 1, 3, 1057818);
            BrolyStatusHud214.rect(q_02, n5 + 1, 28, 1, 2, 859412);
        }
        long l3 = Math.max(0L, Math.min(10000000000L, l2));
        int n6 = (int)(l3 * (long)n4 / 10000000000L);
        if (n6 > 0) {
            BrolyStatusHud214.rect(q_02, n2 + 4, 25, n6, 1, 11927432);
            BrolyStatusHud214.rect(q_02, n2 + 4, 26, n6, 2, 6942522);
            BrolyStatusHud214.rect(q_02, n2 + 4, 28, n6, 2, 2870308);
            BrolyStatusHud214.rect(q_02, n2 + 4, 30, n6, 1, 1153580);
            BrolyStatusHud214.rect(q_02, n2 + 4, 31, n6, 1, 550444);
            if (n6 > 3) {
                BrolyStatusHud214.rect(q_02, n2 + 4 + n6 - 2, 26, 1, 4, 14417825);
            }
        }
        for (int i = 1; i < 9; ++i) {
            int n7 = n2 + 4 + n4 * i / 9;
            BrolyStatusHud214.rect(q_02, n7, 25, 1, 7, 463371);
            BrolyStatusHud214.rect(q_02, n7, 22, 1, 2, 4682317);
            BrolyStatusHud214.rect(q_02, n7, 33, 1, 2, 3364929);
        }
        BrolyStatusHud214.rect(q_02, n2 + 3, 32, n3 - 6, 1, 3703114);
        BrolyStatusHud214.rect(q_02, n2 - 7, 25, 3, 8, 528653);
        BrolyStatusHud214.rect(q_02, n2 - 6, 26, 3, 6, 3427643);
        BrolyStatusHud214.rect(q_02, n2 - 5, 28, 2, 2, 8448349);
        BrolyStatusHud214.rect(q_02, n2 + n3 + 4, 25, 3, 8, 528653);
        BrolyStatusHud214.rect(q_02, n2 + n3 + 3, 26, 3, 6, 3427643);
        BrolyStatusHud214.rect(q_02, n2 + n3 + 3, 28, 2, 2, 8448349);
    }

    private static void energy(q_0 q_02, int n2, int n3, int n4, int n5) {
        int n6;
        int n7;
        int n8 = n2 + n3 / 2;
        int n9 = n3 - n3 / 2;
        BrolyStatusHud214.rect(q_02, n8 - 4, 39, n9 + 8, 11, 264459);
        BrolyStatusHud214.rect(q_02, n8 - 3, 38, n9 + 6, 10, 1322036);
        BrolyStatusHud214.rect(q_02, n8 - 2, 38, n9 + 4, 1, 6266027);
        BrolyStatusHud214.rect(q_02, n8 - 2, 47, n9 + 4, 1, 2181462);
        BrolyStatusHud214.rect(q_02, n8, 39, n9, 8, 133650);
        BrolyStatusHud214.rect(q_02, n8 + 2, 40, n9 - 4, 5, 598327);
        int n10 = n9 - 4;
        int n11 = n5 > 0 ? BrolyStatusHud214.clamp(n4 * n10 / n5, n10) : 0;
        for (n7 = 0; n7 < n10 / 10; ++n7) {
            n6 = n8 + 3 + n7 * 10;
            BrolyStatusHud214.rect(q_02, n6, 41, 1, 3, 1258570);
            BrolyStatusHud214.rect(q_02, n6 + 1, 42, 1, 2, 929091);
        }
        if (n11 > 0) {
            BrolyStatusHud214.rect(q_02, n8 + 2, 40, n11, 1, 13171455);
            BrolyStatusHud214.rect(q_02, n8 + 2, 41, n11, 1, 6807551);
            BrolyStatusHud214.rect(q_02, n8 + 2, 42, n11, 2, 1477836);
            BrolyStatusHud214.rect(q_02, n8 + 2, 44, n11, 1, 480391);
            if (n11 > 3) {
                BrolyStatusHud214.rect(q_02, n8 + 1 + n11, 41, 1, 3, 10548223);
            }
        }
        for (n7 = 1; n7 < 7; ++n7) {
            n6 = n8 + 2 + n10 * n7 / 7;
            BrolyStatusHud214.rect(q_02, n6, 40, 1, 5, 201505);
            BrolyStatusHud214.rect(q_02, n6, 38, 1, 1, 6858171);
            BrolyStatusHud214.rect(q_02, n6, 47, 1, 1, 3303546);
        }
        BrolyStatusHud214.rect(q_02, n8 - 5, 40, 1, 6, 530464);
        BrolyStatusHud214.rect(q_02, n8 - 4, 41, 1, 4, 4161951);
        BrolyStatusHud214.rect(q_02, n8 - 3, 42, 1, 2, 8841467);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void paintTop(q_0 q_02) {
        if (q_02 == null || ba.pU != 214) {
            return;
        }
        try {
            if (OfflineZone.current() != 0 || !BrolyIntro214.isFinished()) {
                return;
            }
            c_0 c_02 = BrolyWorldBoss214.actorForHud();
            if (c_02 == null) {
                return;
            }
            int n2 = ai_0.jZ;
            if (n2 < 90 || ai_0.ka < 56) {
                return;
            }
            int n3 = Math.min(170, Math.max(65, n2 - 24));
            int n4 = (n2 - n3) / 2;
            int n5 = q_02.i();
            int n6 = q_02.j();
            try {
                if (n5 != 0 || n6 != 0) {
                    q_02.e(-n5, -n6);
                }
                BrolyStatusHud214.health(q_02, n4, n3, DH23Access.hp(c_02));
                BrolyStatusHud214.energy(q_02, n4, n3, BrolyKiEnergy214.currentKi(), BrolyKiEnergy214.maximumKi());
                if (bP.g != null) {
                    bP.g.a(q_02, "BROLY DBS", n2 / 2, 7, 2);
                }
            }
            finally {
                if (n5 != 0 || n6 != 0) {
                    q_02.e(n5, n6);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


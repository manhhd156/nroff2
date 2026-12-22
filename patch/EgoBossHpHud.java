/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ai_0;
import a.bP;
import a.ba;
import a.c_0;
import a.q_0;
import java.lang.reflect.Field;
import patch.BillVegetaUltraEgoBoss;
import patch.DH23Access;
import patch.EgoIntro;
import patch.OfflineZone;

public final class EgoBossHpHud {
    private static final long MAX_HP = 10000000000L;
    private static final int MAP = 212;
    private static final int GAUGE_Y = 29;
    private static final int BAR_WIDTH = 176;
    private static final int VISUAL_SECTIONS = 9;
    private static Field activeField;
    private static Field actorField;
    private static Field remainingField;

    private EgoBossHpHud() {
    }

    private static void fields() throws Exception {
        if (activeField != null && actorField != null && remainingField != null) {
            return;
        }
        Class<BillVegetaUltraEgoBoss> clazz = BillVegetaUltraEgoBoss.class;
        activeField = clazz.getDeclaredField("active");
        actorField = clazz.getDeclaredField("actor");
        remainingField = clazz.getDeclaredField("remaining");
        activeField.setAccessible(true);
        actorField.setAccessible(true);
        remainingField.setAccessible(true);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static long currentHp() {
        try {
            if (ba.pU != 212 || OfflineZone.current() != 0) {
                return -1L;
            }
            Class<BillVegetaUltraEgoBoss> clazz = BillVegetaUltraEgoBoss.class;
            synchronized (BillVegetaUltraEgoBoss.class) {
                long l2;
                EgoBossHpHud.fields();
                if (!activeField.getBoolean(null)) {
                    // ** MonitorExit[var0] (shouldn't be in output)
                    return -1L;
                }
                Object object = actorField.get(null);
                long l3 = remainingField.getLong(null);
                if (object instanceof c_0 && (l2 = DH23Access.hp((c_0)object)) >= 0L && l2 <= 10000000000L) {
                    l3 = l2;
                }
                if (l3 < 0L) {
                    // ** MonitorExit[var0] (shouldn't be in output)
                    return -1L;
                }
                // ** MonitorExit[var0] (shouldn't be in output)
                return Math.min(10000000000L, l3);
            }
        }
        catch (Throwable throwable) {
            return -1L;
        }
    }

    private static void rect(q_0 q_02, int n2, int n3, int n4, int n5, int n6) {
        if (n4 > 0 && n5 > 0) {
            q_02.a(n2, n3, n4, n5, n6);
        }
    }

    static int filledWidth(long l2, int n2) {
        if (l2 <= 0L || n2 <= 0) {
            return 0;
        }
        long l3 = Math.min(l2, 10000000000L);
        return Math.max(1, (int)(l3 * (long)n2 / 10000000000L));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void paintTop(q_0 q_02) {
        if (q_02 == null) {
            return;
        }
        try {
            if (EgoIntro.playing()) {
                return;
            }
            long l2 = EgoBossHpHud.currentHp();
            if (l2 < 0L) {
                return;
            }
            int n2 = ai_0.jZ;
            if (n2 < 145) {
                return;
            }
            int n3 = ai_0.ka;
            if (n3 < 57) {
                return;
            }
            int n4 = Math.max(1, q_0.fT);
            int n5 = q_02.k() / n4;
            int n6 = q_02.l() / n4;
            int n7 = q_02.m() / n4;
            int n8 = q_02.n() / n4;
            int n9 = q_02.i();
            int n10 = q_02.j();
            if (n9 != 0 || n10 != 0) {
                q_02.e(-n9, -n10);
            }
            try {
                q_02.f(0, 0, n2, n3);
                int n11 = Math.min(176, n2 - 48);
                int n12 = (n2 - n11) / 2;
                EgoBossHpHud.rect(q_02, n12 - 3, 29, n11 + 6, 12, 1050393);
                EgoBossHpHud.rect(q_02, n12 - 2, 27, n11 + 4, 16, 2691387);
                EgoBossHpHud.rect(q_02, n12 - 1, 28, n11 + 2, 14, 9851068);
                EgoBossHpHud.rect(q_02, n12, 29, n11, 12, 2494511);
                EgoBossHpHud.rect(q_02, n12 + 1, 30, n11 - 2, 10, 1182496);
                EgoBossHpHud.rect(q_02, n12 - 8, 33, 4, 4, 2560311);
                EgoBossHpHud.rect(q_02, n12 - 6, 32, 4, 6, 7091862);
                EgoBossHpHud.rect(q_02, n12 - 4, 31, 2, 8, 12881895);
                EgoBossHpHud.rect(q_02, n12 + n11 + 4, 33, 4, 4, 2560311);
                EgoBossHpHud.rect(q_02, n12 + n11 + 2, 32, 4, 6, 7091862);
                EgoBossHpHud.rect(q_02, n12 + n11 + 2, 31, 2, 8, 12881895);
                int n13 = n11 - 2;
                int n14 = EgoBossHpHud.filledWidth(l2, n13);
                EgoBossHpHud.rect(q_02, n12 + 1, 30, n14, 10, 7020688);
                EgoBossHpHud.rect(q_02, n12 + 1, 30, n14, 2, 14323963);
                EgoBossHpHud.rect(q_02, n12 + 1, 32, n14, 3, 0xAD44DA);
                EgoBossHpHud.rect(q_02, n12 + 1, 37, n14, 2, 5247592);
                EgoBossHpHud.rect(q_02, n12 + 1, 39, n14, 1, 3280957);
                if (n14 >= 3) {
                    EgoBossHpHud.rect(q_02, n12 + n14 - 1, 32, 2, 5, 14060281);
                }
                for (int i = 1; i < 9; ++i) {
                    int n15 = n12 + 1 + n13 * i / 9;
                    int n16 = n15 < n12 + 1 + n14 ? 6496636 : 4204359;
                    EgoBossHpHud.rect(q_02, n15, 31, 1, 8, n16);
                    EgoBossHpHud.rect(q_02, n15, 28, 1, 2, 12750046);
                    EgoBossHpHud.rect(q_02, n15, 40, 1, 2, 8145567);
                }
                bP bP2 = bP.c;
                bP bP3 = bP.f;
                if (bP2 != null) {
                    bP2.a(q_02, "VEGETA ULTRA EGO", n2 / 2, 14, 2, bP3);
                }
            }
            finally {
                if (n9 != 0 || n10 != 0) {
                    q_02.e(n9, n10);
                }
                if (n7 > 0 && n8 > 0) {
                    q_02.f(n5, n6, n7, n8);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


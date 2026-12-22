/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.lang.reflect.Field;
import patch.DH23Access;
import patch.EgoLightCombat;

public final class HakaiAssistStun {
    private static final long REFRESH_MS = 350L;
    private static Field stunUntil;
    private static c_0 trackedVictim;
    private static long lastWritten;

    private HakaiAssistStun() {
    }

    private static Field field() throws Exception {
        if (stunUntil == null) {
            stunUntil = c_0.class.getDeclaredField("blackRoseStunUntil");
            stunUntil.setAccessible(true);
        }
        return stunUntil;
    }

    private static void clear(boolean bl2) {
        c_0 c_02 = trackedVictim;
        if (c_02 == null) {
            return;
        }
        try {
            Field field = HakaiAssistStun.field();
            long l2 = field.getLong(c_02);
            if (bl2 || l2 <= lastWritten) {
                field.setLong(c_02, 0L);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        trackedVictim = null;
        lastWritten = 0L;
    }

    public static synchronized void begin(c_0 c_02, long l2) {
        if (EgoLightCombat.currentMoveForTest() != 17 || c_02 == null) {
            return;
        }
        if (trackedVictim != c_02) {
            HakaiAssistStun.clear(false);
        }
        trackedVictim = c_02;
        lastWritten = 0L;
        HakaiAssistStun.refresh(c_02, l2);
    }

    public static synchronized void refresh(c_0 c_02, long l2) {
        if (c_02 == null || c_02 != trackedVictim) {
            return;
        }
        if (DH23Access.hp(c_02) <= 0L) {
            HakaiAssistStun.clear(true);
            return;
        }
        try {
            Field field = HakaiAssistStun.field();
            long l3 = Math.max(field.getLong(c_02), l2 + 350L);
            field.setLong(c_02, l3);
            lastWritten = l3;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void refreshBall(c_0 c_02, long l2) {
        if (EgoLightCombat.currentMoveForTest() == 17) {
            HakaiAssistStun.refresh(c_02, l2);
        }
    }

    public static synchronized void refreshFinish(c_0 c_02, long l2, boolean bl2) {
        if (bl2) {
            HakaiAssistStun.refresh(c_02, l2);
        }
    }

    public static synchronized void end() {
        HakaiAssistStun.clear(false);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Method;
import java.util.Vector;
import patch.BGAccess;
import patch.OfflineZone;
import patch.WorldBossNativeClock;

public final class GohanBeastZoneFallback {
    private GohanBeastZoneFallback() {
    }

    public static int choose() {
        int n2;
        int n3;
        int n4 = -1;
        try {
            if (OfflineZone.currentMap() == 27 && (n3 = OfflineZone.current()) >= 1 && n3 <= 7 && GohanBeastZoneFallback.isCurrentZoneOccupied()) {
                n4 = n3;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        n3 = n4 > 0 ? 6 : 7;
        try {
            n2 = BGAccess.random(n3);
        }
        catch (Throwable throwable) {
            n2 = (int)(WorldBossNativeClock.nowMillis() & Integer.MAX_VALUE);
        }
        n2 = (n2 & Integer.MAX_VALUE) % n3;
        int n5 = n2 + 1;
        if (n4 > 0 && n5 >= n4) {
            ++n5;
        }
        return n5;
    }

    private static boolean isCurrentZoneOccupied() throws Exception {
        Class<?> clazz = Class.forName("a.am");
        Object object = clazz.getField("U").get(null);
        if (!(object instanceof Vector)) {
            return false;
        }
        Vector vector = (Vector)object;
        Class<?> clazz2 = Class.forName("a.c");
        Method method = Class.forName("patch.WorldBossBadgeRegistry").getMethod("isWorldBossActor", clazz2);
        for (int i = 0; i < vector.size(); ++i) {
            Object object2;
            Object e2 = vector.elementAt(i);
            if (e2 == null || !clazz2.isInstance(e2) || !Boolean.TRUE.equals(object2 = method.invoke(null, e2))) continue;
            return true;
        }
        return false;
    }
}


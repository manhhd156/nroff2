/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.c_0;
import java.lang.reflect.Field;
import patch.DH23Access;
import patch.GohanBeastSpawnRecovery;
import patch.GohanBeastWorldBoss;
import patch.OfflineZone;

public final class GohanBeastActorPlacement {
    private static c_0 lastActor;
    private static boolean checked;
    private static volatile int lastX;
    private static volatile String result;

    private GohanBeastActorPlacement() {
    }

    public static synchronized void observeActor(Object object) {
        GohanBeastSpawnRecovery.observeActor(object);
        if (!(object instanceof c_0)) {
            lastActor = null;
            checked = false;
            return;
        }
        c_0 c_02 = (c_0)object;
        if (lastActor != c_02) {
            lastActor = c_02;
            checked = false;
        }
        if (checked) {
            return;
        }
        try {
            boolean bl2;
            if (!GohanBeastWorldBoss.isBossActor(c_02) || !GohanBeastWorldBoss.isAlive() || OfflineZone.currentMap() != 213 || OfflineZone.current() != GohanBeastWorldBoss.currentZone()) {
                return;
            }
            c_0 c_03 = DH23Access.player();
            if (c_03 == null || c_03 == c_02) {
                return;
            }
            int n2 = GohanBeastActorPlacement.getIntField(c_02, "p");
            int n3 = GohanBeastActorPlacement.getIntField(c_02, "q");
            lastX = n2;
            int n4 = GohanBeastActorPlacement.getIntField(c_03, "p");
            int n5 = GohanBeastActorPlacement.getIntField(c_03, "q");
            int n6 = ba.pM;
            int n7 = n6 > 240 ? n6 - 65 : Integer.MAX_VALUE;
            boolean bl3 = n2 < 90 || n6 > 240 && n2 >= n7;
            boolean bl4 = n3 <= 0;
            boolean bl5 = bl2 = Math.abs((long)n2 - (long)n4) > 430L;
            if (!(bl3 || bl4 || bl2)) {
                checked = true;
                result = "native position OK";
                return;
            }
            int n8 = n4 + 82;
            if (n6 > 240 && n8 >= n7) {
                n8 = n4 - 82;
            }
            n8 = n6 > 240 ? Math.max(65, Math.min(n7, n8)) : Math.max(65, n8);
            int n9 = n5;
            DH23Access.setX(c_02, n8);
            DH23Access.setY(c_02, n9);
            GohanBeastActorPlacement.putIntAnchor(c_02, "g", n8);
            GohanBeastActorPlacement.putIntAnchor(c_02, "h", n9);
            checked = true;
            lastX = n8;
            result = "position corrected";
        }
        catch (Throwable throwable) {
            result = "placement error: " + throwable.getClass().getSimpleName();
        }
    }

    private static int getIntField(c_0 c_02, String string) throws Exception {
        Field[] fieldArray = c_02.getClass().getDeclaredFields();
        for (int i = 0; i < fieldArray.length; ++i) {
            Field field = fieldArray[i];
            if (!field.getName().equals(string) || field.getType() != Integer.TYPE) continue;
            field.setAccessible(true);
            return field.getInt(c_02);
        }
        throw new NoSuchFieldException(string);
    }

    private static int getSafeX(c_0 c_02) {
        try {
            return GohanBeastActorPlacement.getIntField(c_02, "p");
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    private static void putIntAnchor(c_0 c_02, String string, int n2) {
        try {
            Field[] fieldArray = c_02.getClass().getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!field.getName().equals(string) || field.getType() != Integer.TYPE) continue;
                field.setAccessible(true);
                field.setInt(c_02, n2);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized String appendStatus(String string) {
        if (string == null) {
            return null;
        }
        if (lastActor == null || string.indexOf("[actor OK]") < 0) {
            return string;
        }
        return string.replace("[actor OK]", "[X=" + GohanBeastActorPlacement.getSafeX(lastActor) + "]");
    }

    static {
        lastX = -1;
        result = "not observed";
    }
}


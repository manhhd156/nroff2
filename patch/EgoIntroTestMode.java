/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.c_0;
import java.lang.reflect.Field;
import patch.BillVegetaUltraEgoBoss;
import patch.DH23Access;
import patch.OfflineZone;

public final class EgoIntroTestMode {
    private static Field actorField;
    private static c_0 tracked;
    private static int fixedX;
    private static int fixedY;

    private EgoIntroTestMode() {
    }

    public static void freezeEgo() {
        try {
            Object object;
            if (ba.pU != 212 || OfflineZone.current() != 0) {
                tracked = null;
                return;
            }
            if (actorField == null) {
                actorField = BillVegetaUltraEgoBoss.class.getDeclaredField("actor");
                actorField.setAccessible(true);
            }
            if (!((object = actorField.get(null)) instanceof c_0)) {
                tracked = null;
                return;
            }
            c_0 c_02 = (c_0)object;
            if (DH23Access.z(c_02) != -30402 || DH23Access.hp(c_02) <= 0L) {
                tracked = null;
                return;
            }
            if (tracked != c_02) {
                tracked = c_02;
                fixedX = DH23Access.x(c_02);
                fixedY = DH23Access.ypos(c_02);
            } else {
                DH23Access.setX(c_02, fixedX);
                DH23Access.setY(c_02, fixedY);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


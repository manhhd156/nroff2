/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import patch.BossStateStorage;
import patch.DH23Access;
import patch.PlayerScope;

public final class EgoIntroView {
    private static final int DEFAULT_X = 960;
    private static final int DEFAULT_Y = 504;
    private static final int MAP_WIDTH = 1920;
    private static final int EGO_SAVE_MAGIC = 1447380815;

    private EgoIntroView() {
    }

    private static int clamp(int n2, int n3, int n4) {
        return Math.max(n3, Math.min(n4, n2));
    }

    static int beside(int n2) {
        int n3 = n2 < 960 ? 65 : -65;
        return EgoIntroView.clamp(n2 + n3, 70, 1850);
    }

    private static int[] savedPosition() {
        try {
            byte[] byArray = BossStateStorage.read(PlayerScope.key("vego1"));
            if (byArray == null || byArray.length < 53) {
                return null;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1447380815 || dataInputStream.readInt() != 1) {
                return null;
            }
            if (!dataInputStream.readBoolean() || dataInputStream.readInt() != 0) {
                return null;
            }
            if (dataInputStream.readLong() <= 0L) {
                return null;
            }
            dataInputStream.readLong();
            int n2 = dataInputStream.readInt();
            int n3 = dataInputStream.readInt();
            if (n2 < 20 || n2 > 1900 || n3 < 0 || n3 > 720) {
                return null;
            }
            return new int[]{n2, n3};
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public static int entryX() {
        int[] nArray = EgoIntroView.savedPosition();
        return nArray == null ? 960 : EgoIntroView.beside(nArray[0]);
    }

    public static int entryY() {
        return 504;
    }

    public static void onIntroStart(c_0 c_02) {
        try {
            c_0 c_03 = DH23Access.player();
            if (c_03 == null || c_02 == null || c_03 == c_02) {
                return;
            }
            int n2 = DH23Access.x(c_02);
            int n3 = DH23Access.ypos(c_02);
            int n4 = DH23Access.x(c_03);
            int n5 = DH23Access.ypos(c_03);
            if (Math.abs(n4 - n2) > 90) {
                DH23Access.setX(c_03, EgoIntroView.beside(n2));
            }
            if (Math.abs(n5 - n3) > 115) {
                DH23Access.setY(c_03, EgoIntroView.clamp(n3 + 45, 80, 504));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


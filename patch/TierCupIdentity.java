/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.lang.reflect.Field;
import patch.DH23Access;
import patch.KKRTierCup;

public final class TierCupIdentity {
    private static final String[] TOP = new String[]{"Mr. Hollywood", "DucTiep", "PiLong", "tuanlong", "PeterGriffin", "tphucv", "Th\u1eafng Ng\u1ecdt", "Hisam", "Cer", "EiuAPhuc", "Vincent", "Hachiware"};

    private TierCupIdentity() {
    }

    public static void applyNames() {
        try {
            Field field = KKRTierCup.class.getDeclaredField("entrants");
            field.setAccessible(true);
            String[] stringArray = (String[])field.get(null);
            if (stringArray == null) {
                return;
            }
            int n2 = Math.min(TOP.length, stringArray.length - 1);
            for (int i = 0; i < n2; ++i) {
                stringArray[i + 1] = TOP[i];
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void ensureEquipment(c_0 c_02, int n2) {
        int n3;
        int n4;
        if (c_02 == null) {
            return;
        }
        int n5 = DH23Access.head(c_02);
        if (n2 == 1) {
            n4 = 10;
            n3 = 11;
        } else if (n2 == 2) {
            n4 = 147;
            n3 = 148;
        } else if (n5 == 64) {
            n4 = 71;
            n3 = 72;
        } else {
            n4 = 157;
            n3 = 158;
        }
        DH23Access.setBody(c_02, n4);
        DH23Access.setLeg(c_02, n3);
    }
}


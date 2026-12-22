/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.h_0;
import a.a.l;
import a.a.w_0;
import a.a.x;
import a.aK;
import a.c_0;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class KakarotSetBonus {
    private static final int SET_KAKAROT = 133;
    private static final int EFFECT_5 = 136;
    private static final int EFFECT_2 = 274;
    private static final int EFFECT_4 = 275;

    private KakarotSetBonus() {
    }

    private static Field field(Object object, String string) throws Exception {
        return object.getClass().getField(string);
    }

    private static boolean cleared(Object object) {
        if (object == null) {
            return true;
        }
        try {
            Object object2 = object.getClass().getMethod("av", new Class[0]).invoke(object, new Object[0]);
            return object2 instanceof Boolean && (Boolean)object2 != false;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static boolean hasOption(Object object, int n2) {
        if (object == null || KakarotSetBonus.cleared(object)) {
            return false;
        }
        try {
            int[] nArray = (int[])KakarotSetBonus.field(object, "cE").get(object);
            int n3 = KakarotSetBonus.field(object, "xk").getInt(object);
            if (n3 < 0) {
                n3 = 0;
            }
            if (n3 > nArray.length) {
                n3 = nArray.length;
            }
            for (int i = 0; i < n3; ++i) {
                if (nArray[i] != n2) continue;
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    private static void removeOption(Object object, int n2) {
        if (object == null) {
            return;
        }
        try {
            Field field = KakarotSetBonus.field(object, "xk");
            int[] nArray = (int[])KakarotSetBonus.field(object, "cE").get(object);
            int[] nArray2 = (int[])KakarotSetBonus.field(object, "cF").get(object);
            int n3 = field.getInt(object);
            if (n3 < 0) {
                n3 = 0;
            }
            if (n3 > nArray.length) {
                n3 = nArray.length;
            }
            int n4 = 0;
            while (n4 < n3) {
                if (nArray[n4] != n2) {
                    ++n4;
                    continue;
                }
                for (int i = n4; i < n3 - 1; ++i) {
                    nArray[i] = nArray[i + 1];
                    nArray2[i] = nArray2[i + 1];
                }
                nArray[n3 - 1] = -1;
                nArray2[n3 - 1] = 0;
                field.setInt(object, --n3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void ensureOption(Object object, int n2) {
        if (object == null || KakarotSetBonus.hasOption(object, n2)) {
            return;
        }
        try {
            Method method = object.getClass().getMethod("v", Integer.TYPE, Integer.TYPE);
            method.invoke(object, n2, 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void ensureKakarotOptions(Object object) {
        if (object == null || KakarotSetBonus.cleared(object)) {
            return;
        }
        if (!KakarotSetBonus.hasOption(object, 133) && !KakarotSetBonus.hasOption(object, 136)) {
            return;
        }
        KakarotSetBonus.removeOption(object, 274);
        KakarotSetBonus.removeOption(object, 275);
        KakarotSetBonus.removeOption(object, 136);
        KakarotSetBonus.ensureOption(object, 274);
        KakarotSetBonus.ensureOption(object, 275);
        KakarotSetBonus.ensureOption(object, 136);
    }

    public static void ensureItemOptions(Object object) {
        KakarotSetBonus.ensureKakarotOptions(object);
    }

    public static void ensureActivationOptions(Object object) {
        KakarotSetBonus.ensureKakarotOptions(object);
    }

    public static void refreshOptions(Object object) {
        KakarotSetBonus.ensureKakarotOptions(object);
    }

    private static int pieces(Object object) {
        if (object == null) {
            return 0;
        }
        try {
            Object object2 = KakarotSetBonus.field(object, "d").get(object);
            if (object2 == null || !object2.getClass().isArray()) {
                return 0;
            }
            int n2 = Math.min(5, Array.getLength(object2));
            int n3 = 0;
            for (int i = 0; i < n2; ++i) {
                Object object3 = Array.get(object2, i);
                if (!KakarotSetBonus.hasOption(object3, 133) && !KakarotSetBonus.hasOption(object3, 136)) continue;
                ++n3;
            }
            return n3;
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    public static void applyStats(Object object) {
        int n2;
        if (object == null) {
            return;
        }
        int n3 = KakarotSetBonus.pieces(object);
        int n4 = n3 >= 5 ? 30 : (n3 >= 4 ? 20 : (n2 = n3 >= 2 ? 10 : 0));
        if (n2 <= 0) {
            return;
        }
        try {
            Field field = KakarotSetBonus.field(object, "xJ");
            long l2 = (long)field.getInt(object) + (long)n2;
            field.setInt(object, l2 >= 100L ? 100 : (int)l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean isGalick(Object object) {
        if (object == null) {
            return false;
        }
        try {
            Object object2 = KakarotSetBonus.field(object, "a").get(object);
            return object2 != null && KakarotSetBonus.field(object2, "K").getByte(object2) == 4;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static long mulDivSat(long l2, long l3, long l4) {
        if (l2 <= 0L || l3 <= 0L || l4 <= 0L) {
            return l2;
        }
        long l5 = l2 / l4;
        long l6 = l2 % l4;
        if (l5 > Long.MAX_VALUE / l3) {
            return Long.MAX_VALUE;
        }
        long l7 = l5 * l3;
        long l8 = l6 * l3 / l4;
        if (Long.MAX_VALUE - l7 < l8) {
            return Long.MAX_VALUE;
        }
        return l7 + l8;
    }

    public static long applyOutgoingDamage(Object object, long l2, Object object2) {
        if (l2 <= 0L || !KakarotSetBonus.isGalick(object2)) {
            return l2;
        }
        int n2 = KakarotSetBonus.pieces(object);
        if (n2 >= 5) {
            return KakarotSetBonus.mulDivSat(l2, 5L, 4L);
        }
        if (n2 >= 4) {
            return KakarotSetBonus.mulDivSat(l2, 170L, 100L);
        }
        if (n2 >= 2) {
            return KakarotSetBonus.mulDivSat(l2, 135L, 100L);
        }
        return l2;
    }

    private static int disciplePieces(H h) {
        if (h == null) {
            return 0;
        }
        w_0[] w_0Array = h.b;
        if (w_0Array == null) {
            return 0;
        }
        int n2 = Math.min(5, w_0Array.length);
        int n3 = 0;
        for (int i = 0; i < n2; ++i) {
            w_0 w_02 = w_0Array[i];
            if (!KakarotSetBonus.hasOption(w_02, 133) && !KakarotSetBonus.hasOption(w_02, 136)) continue;
            ++n3;
        }
        return n3;
    }

    public static long applyDiscipleOutgoingDamage(H h, long l2, aK aK2) {
        if (l2 > 0L && KakarotSetBonus.isGalick(aK2)) {
            int n2 = KakarotSetBonus.disciplePieces(h);
            if (n2 >= 5) {
                return KakarotSetBonus.mulDivSat(l2, 5L, 4L);
            }
            if (n2 >= 4) {
                return KakarotSetBonus.mulDivSat(l2, 170L, 100L);
            }
            if (n2 >= 2) {
                return KakarotSetBonus.mulDivSat(l2, 135L, 100L);
            }
        }
        return l2;
    }

    public static boolean dodgeForTarget(H h, c_0 c_02) {
        block4: {
            block8: {
                int n2;
                block6: {
                    int n3;
                    block7: {
                        block5: {
                            c_0 c_03 = l.f();
                            if (c_03 == null || c_02 != c_03) break block4;
                            n3 = KakarotSetBonus.disciplePieces(h);
                            if (n3 < 5) break block5;
                            n2 = 30;
                            break block6;
                        }
                        if (n3 < 4) break block7;
                        n2 = 20;
                        break block6;
                    }
                    if (n3 < 2) break block8;
                    n2 = 10;
                }
                if (h_0.w(100) < n2) {
                    return true;
                }
            }
            return false;
        }
        return x.f(h);
    }
}


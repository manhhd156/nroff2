/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.e_0;
import a.a.w_0;
import a.a.x;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import patch.MidAutumnBuff;

public final class MidAutumnBasket {
    private static final int BASKET_ID = 1316;
    private static final int BROKEN_CAPSULE = 1634;
    private static final int RING_FRAGMENT = 1069;
    private static final int GLOVE_FRAGMENT = 1070;
    private static final int[] NORMAL_POOL = new int[]{441, 442, 443, 444, 445, 446, 447, 220, 221, 222, 223, 224, 1069, 1070};
    private static final Random RNG = new Random();

    private MidAutumnBasket() {
    }

    public static boolean use(Object object, Object object2) {
        int n2;
        int n32;
        if (!(object2 instanceof w_0)) {
            return MidAutumnBuff.use(object, object2);
        }
        w_0 w_02 = (w_0)object2;
        if (w_02.cG != 1316) {
            return MidAutumnBuff.use(object, object2);
        }
        if (!(object instanceof H)) {
            return true;
        }
        H h = (H)object;
        if (w_02.xh <= 0) {
            return true;
        }
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (int n32 : NORMAL_POOL) {
            arrayList.add(n32);
        }
        Collections.shuffle(arrayList, RNG);
        int[] nArray = new int[5];
        int[] nArray2 = new int[5];
        int n4 = 0;
        if (RNG.nextInt(100) < 10) {
            nArray[n4] = 1634;
            nArray2[n4] = 1;
            ++n4;
        }
        for (n32 = 0; n4 < 5 && n32 < arrayList.size(); ++n4, ++n32) {
            nArray[n4] = n2 = ((Integer)arrayList.get(n32)).intValue();
            nArray2[n4] = n2 == 1069 || n2 == 1070 ? 5 + RNG.nextInt(6) : 1;
        }
        n32 = MidAutumnBasket.freeSlots(h) + (w_02.xh == 1 ? 1 : 0);
        n2 = 0;
        for (int i = 0; i < 5; ++i) {
            if (MidAutumnBasket.hasStack(h, nArray[i])) continue;
            ++n2;
        }
        if (n32 < n2) {
            e_0.B("H\u00e0nh trang kh\u00f4ng \u0111\u1ee7 ch\u1ed7 tr\u1ed1ng \u0111\u1ec3 nh\u1eadn 5 ph\u1ea7n th\u01b0\u1edfng");
            return true;
        }
        if (w_02.xh <= 1) {
            w_02.clear();
        } else {
            --w_02.xh;
        }
        StringBuffer stringBuffer = new StringBuffer("B\u1ea1n nh\u1eadn \u0111\u01b0\u1ee3c: ");
        for (int i = 0; i < 5; ++i) {
            if (!MidAutumnBasket.addStack(h, nArray[i], nArray2[i])) {
                e_0.B("Kh\u00f4ng th\u1ec3 th\u00eam ph\u1ea7n th\u01b0\u1edfng v\u00e0o h\u00e0nh trang");
                x.b(h, false);
                return true;
            }
            if (i > 0) {
                stringBuffer.append(", ");
            }
            stringBuffer.append(MidAutumnBasket.name(nArray[i]));
            if (nArray2[i] <= 1) continue;
            stringBuffer.append(" x").append(nArray2[i]);
        }
        x.b(h, false);
        e_0.B(stringBuffer.toString());
        return true;
    }

    private static boolean addStack(H h, int n2, int n3) {
        try {
            Class<?> clazz = Class.forName("patch.DH23Chest");
            Method[] methodArray = clazz.getMethods();
            for (int i = 0; i < methodArray.length; ++i) {
                Class<?>[] classArray;
                Method method = methodArray[i];
                if (!"addStack".equals(method.getName()) || (classArray = method.getParameterTypes()).length != 3 || !classArray[0].isAssignableFrom(h.getClass()) || classArray[1] != Integer.TYPE || classArray[2] != Integer.TYPE) continue;
                Object object = method.invoke(null, h, n2, n3);
                return object instanceof Boolean && (Boolean)object != false;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    private static int freeSlots(H h) {
        if (h == null || h.e == null) {
            return 0;
        }
        int n2 = 0;
        for (int i = 0; i < h.e.length; ++i) {
            w_0 w_02 = h.e[i];
            if (w_02 != null && !w_02.av()) continue;
            ++n2;
        }
        return n2;
    }

    private static boolean hasStack(H h, int n2) {
        if (h == null || h.e == null) {
            return false;
        }
        for (int i = 0; i < h.e.length; ++i) {
            w_0 w_02 = h.e[i];
            if (w_02 == null || w_02.av() || w_02.cG != n2 || w_02.xh <= 0) continue;
            return true;
        }
        return false;
    }

    private static String name(int n2) {
        switch (n2) {
            case 441: {
                return "Sao pha l\u00ea \u0111\u1ecf";
            }
            case 442: {
                return "Sao pha l\u00ea lam";
            }
            case 443: {
                return "Sao pha l\u00ea h\u1ed3ng";
            }
            case 444: {
                return "Sao pha l\u00ea t\u00edm";
            }
            case 445: {
                return "Sao pha l\u00ea cam";
            }
            case 446: {
                return "Sao pha l\u00ea v\u00e0ng";
            }
            case 447: {
                return "Sao pha l\u00ea l\u1ee5c";
            }
            case 220: {
                return "L\u1ee5c b\u1ea3o";
            }
            case 221: {
                return "Saphia";
            }
            case 222: {
                return "Ruby";
            }
            case 223: {
                return "Titan";
            }
            case 224: {
                return "Th\u1ea1ch anh t\u00edm";
            }
            case 1634: {
                return "C\u00e1psule V\u1ee1";
            }
            case 1069: {
                return "M\u1ea3nh nh\u1eabn thi\u00ean s\u1ee9";
            }
            case 1070: {
                return "M\u1ea3nh g\u0103ng thi\u00ean s\u1ee9";
            }
        }
        return "V\u1eadt ph\u1ea9m #" + n2;
    }
}


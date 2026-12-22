/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Method;
import patch.BadgeSystem;
import patch.KKRBridge;

public final class BadgeStatBonus {
    private static int lastEffect = Integer.MIN_VALUE;
    private static Object lastPlayer;
    private static Method recalcMethod;
    private static boolean recalcBusy;

    private BadgeStatBonus() {
    }

    public static int sum(int n2) {
        int n3;
        try {
            n3 = BadgeSystem.activeEffectForRender();
        }
        catch (Throwable throwable) {
            return 0;
        }
        if (n3 < 0) {
            return 0;
        }
        switch (n3) {
            case 215: {
                if (n2 == 50) {
                    return 10;
                }
                if (n2 == 5) {
                    return 5;
                }
                if (n2 == 93) {
                    return 30;
                }
                return 0;
            }
            case 216: {
                if (n2 == 77) {
                    return 5;
                }
                if (n2 == 103) {
                    return 5;
                }
                if (n2 == 50) {
                    return 5;
                }
                if (n2 == 93) {
                    return 30;
                }
                return 0;
            }
            case 218: {
                if (n2 == 50) {
                    return 15;
                }
                if (n2 == 93) {
                    return 30;
                }
                return 0;
            }
            case 219: {
                if (n2 == 77) {
                    return 6;
                }
                if (n2 == 93) {
                    return 30;
                }
                return 0;
            }
            case 220: {
                if (n2 == 50) {
                    return 5;
                }
                if (n2 == 93) {
                    return 30;
                }
                return 0;
            }
            case 221: {
                if (n2 == 77) {
                    return 10;
                }
                if (n2 == 103) {
                    return 10;
                }
                if (n2 == 93) {
                    return 30;
                }
                return 0;
            }
            case 222: {
                if (n2 == 77) {
                    return 8;
                }
                if (n2 == 93) {
                    return 3;
                }
                return 0;
            }
            case 223: {
                if (n2 == 77) {
                    return 5;
                }
                if (n2 == 103) {
                    return 5;
                }
                if (n2 == 93) {
                    return 30;
                }
                return 0;
            }
            case 224: {
                if (n2 == 108) {
                    return 3;
                }
                if (n2 == 77) {
                    return 3;
                }
                if (n2 == 93) {
                    return 30;
                }
                return 0;
            }
            case 225: {
                if (n2 == 108) {
                    return 5;
                }
                if (n2 == 77) {
                    return 5;
                }
                if (n2 == 93) {
                    return 5;
                }
                return 0;
            }
            case 226: {
                if (n2 == 50) {
                    return 10;
                }
                if (n2 == 77) {
                    return 10;
                }
                if (n2 == 103) {
                    return 10;
                }
                if (n2 == 93) {
                    return 30;
                }
                return 0;
            }
            case 228: {
                if (n2 == 50) {
                    return 3;
                }
                if (n2 == 77) {
                    return 3;
                }
                if (n2 == 103) {
                    return 3;
                }
                if (n2 == 93) {
                    return 30;
                }
                return 0;
            }
            case 229: {
                if (n2 == 50) {
                    return 3;
                }
                if (n2 == 77) {
                    return 3;
                }
                if (n2 == 103) {
                    return 3;
                }
                if (n2 == 93) {
                    return 3;
                }
                return 0;
            }
            case 240: {
                if (n2 == 50) {
                    return 10;
                }
                if (n2 == 77) {
                    return 10;
                }
                if (n2 == 103) {
                    return 10;
                }
                if (n2 == 93) {
                    return 30;
                }
                return 0;
            }
            case 242: {
                if (n2 == 50) {
                    return 10;
                }
                if (n2 == 77) {
                    return 10;
                }
                if (n2 == 103) {
                    return 10;
                }
                if (n2 == 93) {
                    return 30;
                }
                return 0;
            }
            case 243: {
                if (n2 == 50) {
                    return 10;
                }
                if (n2 == 77) {
                    return 10;
                }
                if (n2 == 103) {
                    return 10;
                }
                if (n2 == 93) {
                    return 10;
                }
                return 0;
            }
            case 247: {
                if (n2 == 50) {
                    return 12;
                }
                if (n2 == 77) {
                    return 12;
                }
                if (n2 == 103) {
                    return 12;
                }
                if (n2 == 93) {
                    return 30;
                }
                return 0;
            }
            case 253: {
                if (n2 == 50) {
                    return 11;
                }
                if (n2 == 77) {
                    return 11;
                }
                if (n2 == 103) {
                    return 11;
                }
                if (n2 == 117) {
                    return 11;
                }
                if (n2 == 93) {
                    return 30;
                }
                return 0;
            }
            case 256: {
                if (n2 == 50) {
                    return 13;
                }
                if (n2 == 77) {
                    return 13;
                }
                if (n2 == 5) {
                    return 7;
                }
                if (n2 == 93) {
                    return 30;
                }
                return 0;
            }
        }
        return 0;
    }

    private static void recalc(Object object) {
        if (object == null || recalcBusy) {
            return;
        }
        recalcBusy = true;
        try {
            if (recalcMethod == null) {
                Class<?> clazz = Class.forName("a.a.H");
                Class<?> clazz2 = Class.forName("a.a.x");
                recalcMethod = clazz2.getMethod("p", clazz);
                recalcMethod.setAccessible(true);
            }
            recalcMethod.invoke(null, object);
        }
        catch (Throwable throwable) {
        }
        finally {
            recalcBusy = false;
        }
    }

    public static void tick() {
        try {
            Object object = KKRBridge.player();
            if (object == null) {
                return;
            }
            int n2 = BadgeSystem.activeEffectForRender();
            if (object != lastPlayer || n2 != lastEffect) {
                lastPlayer = object;
                lastEffect = n2;
                BadgeStatBonus.recalc(object);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


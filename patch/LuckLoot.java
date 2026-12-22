/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.ServerGameClock;

public final class LuckLoot {
    private static boolean reflectionReady;
    private static boolean reflectionFailed;
    private static Method sessionGet;
    private static Field sessionPlayer;
    private static Field playerEquipped;
    private static Method itemRefresh;
    private static Field itemOptionIds;
    private static Field itemOptionVals;
    private static Field itemOptionCount;
    private static long cacheUntil;
    private static int cachedLuck;

    private LuckLoot() {
    }

    private static void initReflection() {
        if (reflectionReady || reflectionFailed) {
            return;
        }
        try {
            Class<?> clazz = Class.forName("a.a.r");
            Class<?> clazz2 = Class.forName("a.a.H");
            Class<?> clazz3 = Class.forName("a.a.w");
            sessionGet = clazz.getMethod("a", new Class[0]);
            sessionPlayer = clazz.getField("b");
            playerEquipped = clazz2.getField("d");
            itemRefresh = clazz3.getMethod("fU", new Class[0]);
            itemOptionIds = clazz3.getField("cE");
            itemOptionVals = clazz3.getField("cF");
            itemOptionCount = clazz3.getField("xk");
            reflectionReady = true;
        }
        catch (Throwable throwable) {
            reflectionFailed = true;
        }
    }

    public static int luckPercent() {
        long l2 = ServerGameClock.nowMillis();
        if (l2 < cacheUntil) {
            return cachedLuck;
        }
        cacheUntil = l2 + 350L;
        int n2 = 0;
        try {
            LuckLoot.initReflection();
            if (!reflectionReady) {
                cachedLuck = 0;
                return 0;
            }
            Object object = sessionGet.invoke(null, new Object[0]);
            if (object == null) {
                cachedLuck = 0;
                return 0;
            }
            Object object2 = sessionPlayer.get(object);
            if (object2 == null) {
                cachedLuck = 0;
                return 0;
            }
            Object object3 = playerEquipped.get(object2);
            if (object3 == null) {
                cachedLuck = 0;
                return 0;
            }
            int n3 = Array.getLength(object3);
            for (int i = 0; i < n3; ++i) {
                Object object4 = Array.get(object3, i);
                if (object4 == null) continue;
                try {
                    itemRefresh.invoke(object4, new Object[0]);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                int[] nArray = (int[])itemOptionIds.get(object4);
                int[] nArray2 = (int[])itemOptionVals.get(object4);
                int n4 = itemOptionCount.getInt(object4);
                if (nArray == null || nArray2 == null || n4 <= 0) continue;
                if (n4 > nArray.length) {
                    n4 = nArray.length;
                }
                if (n4 > nArray2.length) {
                    n4 = nArray2.length;
                }
                for (int j = 0; j < n4; ++j) {
                    if (nArray[j] != 236 || nArray2[j] <= 0 || (n2 += nArray2[j]) < 1000) continue;
                    n2 = 1000;
                    break;
                }
                if (n2 < 1000) {
                    continue;
                }
                break;
            }
        }
        catch (Throwable throwable) {
            n2 = 0;
        }
        cachedLuck = n2;
        return n2;
    }

    public static int scaleNumerator(int n2, int n3) {
        if (n2 <= 0 || n3 <= 0) {
            return 0;
        }
        if (n3 >= n2) {
            return n2;
        }
        long l2 = (long)n3 * (100L + (long)LuckLoot.luckPercent());
        if ((l2 = (l2 + 99L) / 100L) > (long)n2) {
            l2 = n2;
        }
        return (int)l2;
    }

    public static boolean roll(int n2, int n3) {
        long l2;
        if (n2 <= 0 || n3 <= 0) {
            return false;
        }
        if (n3 >= n2) {
            return true;
        }
        long l3 = (long)n3 * (100L + (long)LuckLoot.luckPercent());
        if (l3 >= (l2 = (long)n2 * 100L)) {
            return true;
        }
        return Math.random() < (double)l3 / (double)l2;
    }

    public static boolean rollStacked(int n2, int n3, int n4, boolean bl2) {
        if (n2 <= 0 || n4 <= 0) {
            return false;
        }
        if (n4 >= n2) {
            return true;
        }
        long l2 = n2;
        long l3 = n4;
        if (bl2) {
            if (n3 < 0) {
                n3 = 0;
            }
            if ((l3 = (long)n4 * 2L + (long)n3 * 3L) >= (l2 *= 2L)) {
                return true;
            }
        }
        if ((l3 *= 100L + (long)LuckLoot.luckPercent()) >= (l2 *= 100L)) {
            return true;
        }
        return Math.random() < (double)l3 / (double)l2;
    }
}


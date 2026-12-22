/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.BadgeOptionRuntime;
import patch.BadgeSystem;
import patch.BadgeUI;
import patch.DailyQuestBridge;

public final class BadgeBridge {
    private static int lastRank = -1;
    private static boolean dqPrimed;
    private static int dqTask;
    private static int dqDifficulty;
    private static int dqProgress;
    private static int dqTarget;
    private static long dqGold;
    private static int dqGreen;

    private BadgeBridge() {
    }

    public static void tick() {
        try {
            BadgeSystem.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            BadgeUI.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            BadgeOptionRuntime.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            BadgeBridge.pollHardQuestClaim();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            BadgeBridge.pollSuperLeague();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void pollSuperLeague() throws Exception {
        Class<?> clazz = Class.forName("patch.KKRSuperLeagueExact");
        Method method = clazz.getMethod("rank", new Class[0]);
        Object object = method.invoke(null, new Object[0]);
        if (object instanceof Integer) {
            int n2 = (Integer)object;
            if (n2 == 1 && lastRank != 1) {
                BadgeSystem.onSuperLeagueFinish(true, 1);
            }
            lastRank = n2;
        }
    }

    private static void pollHardQuestClaim() throws Exception {
        Class<?> clazz = Class.forName("patch.DailyQuest");
        int n2 = BadgeBridge.readStaticInt(clazz, "task");
        int n3 = BadgeBridge.readStaticInt(clazz, "difficulty");
        int n4 = BadgeBridge.readStaticInt(clazz, "progress");
        int n5 = BadgeBridge.readStaticInt(clazz, "target");
        Object object = DailyQuestBridge.player();
        long l2 = BadgeBridge.readLong(object, "bS", 0L);
        int n6 = BadgeBridge.readInt(object, "xv", 0);
        if (dqPrimed) {
            boolean bl2;
            boolean bl3;
            boolean bl4 = dqTask >= 0 && dqDifficulty == 2 && dqTarget > 0 && dqProgress >= dqTarget;
            boolean bl5 = n2 < 0;
            boolean bl6 = bl3 = n6 >= dqGreen && (long)n6 - (long)dqGreen >= 30L;
            if (dqGold > 9223372036854725807L) {
                bl2 = true;
            } else {
                boolean bl7 = bl2 = l2 >= dqGold + 50000L;
            }
            if (bl4 && bl5 && bl3 && bl2) {
                BadgeSystem.onDailyQuestClaim(2);
            }
        }
        dqTask = n2;
        dqDifficulty = n3;
        dqProgress = n4;
        dqTarget = n5;
        dqGold = l2;
        dqGreen = n6;
        dqPrimed = true;
    }

    private static int readStaticInt(Class<?> clazz, String string) throws Exception {
        Field field = clazz.getDeclaredField(string);
        field.setAccessible(true);
        return field.getInt(null);
    }

    private static int readInt(Object object, String string, int n2) {
        if (object == null) {
            return n2;
        }
        try {
            Field field;
            try {
                field = object.getClass().getField(string);
            }
            catch (Throwable throwable) {
                field = object.getClass().getDeclaredField(string);
                field.setAccessible(true);
            }
            return field.getInt(object);
        }
        catch (Throwable throwable) {
            return n2;
        }
    }

    private static long readLong(Object object, String string, long l2) {
        if (object == null) {
            return l2;
        }
        try {
            Field field;
            try {
                field = object.getClass().getField(string);
            }
            catch (Throwable throwable) {
                field = object.getClass().getDeclaredField(string);
                field.setAccessible(true);
            }
            return field.getLong(object);
        }
        catch (Throwable throwable) {
            return l2;
        }
    }
}


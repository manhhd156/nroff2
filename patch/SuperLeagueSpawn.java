/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.KKRSuperLeagueExact;
import patch.ServerGameClock;
import patch.SuperLeagueAccess;
import patch.SuperLeagueActorRuntime;
import patch.SuperLeagueCombat;

public final class SuperLeagueSpawn {
    private SuperLeagueSpawn() {
    }

    public static boolean start() {
        try {
            int n2 = SuperLeagueSpawn.profile();
            if (n2 < 1 || n2 > 99) {
                return false;
            }
            SuperLeagueActorRuntime.cleanup();
            if (!SuperLeagueActorRuntime.spawn()) {
                return false;
            }
            c_0 c_02 = SuperLeagueActorRuntime.find();
            if (c_02 == null) {
                SuperLeagueActorRuntime.cleanup();
                return false;
            }
            Field field = KKRSuperLeagueExact.class.getDeclaredField("bot");
            field.setAccessible(true);
            field.set(null, c_02);
            SuperLeagueCombat.reset();
            c_0 c_03 = SuperLeagueAccess.player();
            if (c_03 != null) {
                SuperLeagueSpawn.move(c_03, 334, 264);
            }
            SuperLeagueSpawn.move(c_02, 434, 264);
            long l2 = ServerGameClock.nowMillis();
            SuperLeagueSpawn.setLong("prepareUntil", l2 + 5000L);
            SuperLeagueSpawn.setLong("fightUntil", l2 + 185000L);
            try {
                Method method = KKRSuperLeagueExact.class.getDeclaredMethod("nativeArenaStart", new Class[0]);
                method.setAccessible(true);
                method.invoke(null, new Object[0]);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            SuperLeagueAccess.message(KKRSuperLeagueExact.opponentName());
            return true;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            SuperLeagueActorRuntime.cleanup();
            return false;
        }
    }

    private static void move(c_0 c_02, int n2, int n3) {
        SuperLeagueAccess.setX(c_02, n2);
        SuperLeagueAccess.setY(c_02, n3);
        SuperLeagueAccess.setAs(c_02, n3);
    }

    private static int profile() throws Exception {
        Field field = KKRSuperLeagueExact.class.getDeclaredField("targetProfile");
        field.setAccessible(true);
        return field.getInt(null);
    }

    private static void setLong(String string, long l2) throws Exception {
        Field field = KKRSuperLeagueExact.class.getDeclaredField(string);
        field.setAccessible(true);
        field.setLong(null, l2);
    }
}


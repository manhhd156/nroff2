/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.W;
import java.lang.reflect.Field;
import patch.KKRSuperLeagueExact;
import patch.KKRTierCup;

public final class TournamentSelfDestructScope {
    private TournamentSelfDestructScope() {
    }

    private static boolean tierActive() {
        try {
            Field field = KKRTierCup.class.getDeclaredField("active");
            field.setAccessible(true);
            return field.getBoolean(null);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static byte tierSkill(W w) {
        if (w == null || !TournamentSelfDestructScope.tierActive()) {
            return -1;
        }
        return w.K;
    }

    public static byte superLeagueSkill(W w) {
        if (w == null || !KKRSuperLeagueExact.isRuntimeActive()) {
            return -1;
        }
        return w.K;
    }
}


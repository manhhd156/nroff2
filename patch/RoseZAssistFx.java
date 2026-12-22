/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.bj_0;
import a.c_0;
import a.q_0;
import patch.BlackRoseBoss;
import patch.ServerGameClock;

public final class RoseZAssistFx
extends bj_0 {
    private static RoseZAssistFx active;
    private final c_0 owner;
    private final long startedAt;
    private boolean released;
    private long releasedAt;
    private long hideUntil;

    private RoseZAssistFx(c_0 c_02, long l2) {
        this.owner = c_02;
        this.startedAt = l2;
        this.hideUntil = l2 + 5200L;
    }

    public static void begin(c_0 c_02) {
        RoseZAssistFx roseZAssistFx;
        if (c_02 == null) {
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        RoseZAssistFx roseZAssistFx2 = active;
        if (roseZAssistFx2 != null && roseZAssistFx2.owner == c_02 && l2 < roseZAssistFx2.hideUntil && l2 - roseZAssistFx2.startedAt < 1000L) {
            return;
        }
        active = roseZAssistFx = new RoseZAssistFx(c_02, l2);
        bj_0.as.b(roseZAssistFx);
    }

    public static void release(c_0 c_02) {
        RoseZAssistFx roseZAssistFx = active;
        if (roseZAssistFx == null || roseZAssistFx.owner != c_02) {
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        roseZAssistFx.released = true;
        roseZAssistFx.releasedAt = l2;
        long l3 = l2 + 1200L;
        if (l3 > roseZAssistFx.hideUntil) {
            roseZAssistFx.hideUntil = l3;
        }
    }

    public static void noteImpact(c_0 c_02) {
        RoseZAssistFx roseZAssistFx = active;
        if (roseZAssistFx == null || roseZAssistFx.owner != c_02) {
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        long l3 = l2 + 900L;
        if (l3 > roseZAssistFx.hideUntil) {
            roseZAssistFx.hideUntil = l3;
        }
    }

    public static boolean hasActiveFor(c_0 c_02) {
        RoseZAssistFx roseZAssistFx = active;
        return roseZAssistFx != null && roseZAssistFx.owner == c_02 && ServerGameClock.nowMillis() < roseZAssistFx.hideUntil;
    }

    public static boolean isSuppressing() {
        RoseZAssistFx roseZAssistFx = active;
        return roseZAssistFx != null && ServerGameClock.nowMillis() < roseZAssistFx.hideUntil;
    }

    public static boolean shouldHideProjectile(c_0 c_02) {
        RoseZAssistFx roseZAssistFx = active;
        return roseZAssistFx != null && roseZAssistFx.owner == c_02 && ServerGameClock.nowMillis() < roseZAssistFx.hideUntil;
    }

    private void removeSelf() {
        if (active == this) {
            active = null;
        }
        try {
            bj_0.as.a(this);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    @Override
    public void d() {
        long l2 = ServerGameClock.nowMillis();
        if (this.owner == null || !BlackRoseBoss.hasRoseCostume(this.owner)) {
            this.removeSelf();
            return;
        }
        if (active != this) {
            try {
                bj_0.as.a(this);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            return;
        }
        if (l2 >= this.hideUntil) {
            this.removeSelf();
        }
    }

    @Override
    public void k(q_0 q_02) {
    }
}


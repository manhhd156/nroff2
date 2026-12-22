/*
 * Decompiled with CFR 0.152.
 */
package patch;

public final class GokuUiUltimateClock {
    private static Object actor;
    private static long nextAt;
    private static boolean pending;
    private static boolean inUltimate;

    private GokuUiUltimateClock() {
    }

    public static synchronized void observe(Object object, long l2) {
        if (object == null) {
            GokuUiUltimateClock.reset();
            return;
        }
        if (object != actor) {
            actor = object;
            nextAt = l2 + 300000L;
            pending = false;
            inUltimate = false;
        }
        if (!inUltimate && l2 >= nextAt) {
            pending = true;
        }
    }

    public static synchronized boolean ready() {
        return actor != null && pending && !inUltimate;
    }

    public static synchronized boolean begin(Object object, long l2) {
        if (object != actor || !GokuUiUltimateClock.ready()) {
            return false;
        }
        pending = false;
        inUltimate = true;
        nextAt = l2 + 300000L;
        return true;
    }

    public static synchronized void finish() {
        inUltimate = false;
    }

    public static synchronized boolean active() {
        return inUltimate;
    }

    public static synchronized void reset() {
        actor = null;
        nextAt = 0L;
        pending = false;
        inUltimate = false;
    }
}


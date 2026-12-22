/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.TimeZone;

public final class ServerGameClock {
    private static volatile boolean initialized;
    private static volatile long baseServerMs;
    private static volatile long baseElapsedMs;
    private static volatile long lastDelta;
    private static boolean elapsedResolved;
    private static Method elapsedMethod;

    private ServerGameClock() {
    }

    private static long delta() {
        try {
            return am.var_long_Z;
        }
        catch (Throwable throwable) {
            return 0L;
        }
    }

    private static long wallMillis() {
        return System.currentTimeMillis();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private static long elapsedMillis() {
        try {
            Class<?> clazz;
            Object object;
            if (!elapsedResolved) {
                object = ServerGameClock.class;
                // MONITORENTER : patch.ServerGameClock.class
                if (!elapsedResolved) {
                    elapsedResolved = true;
                    try {
                        clazz = Class.forName("android.os.SystemClock");
                        elapsedMethod = clazz.getMethod("elapsedRealtime", new Class[0]);
                    }
                    catch (Throwable throwable) {
                        elapsedMethod = null;
                    }
                }
                // MONITOREXIT : object
            }
            if ((object = elapsedMethod) != null && (clazz = ((Method)object).invoke(null, new Object[0])) instanceof Long) {
                return (Long)((Object)clazz);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            return System.nanoTime() / 1000000L;
        }
        catch (Throwable throwable) {
            return ServerGameClock.wallMillis();
        }
    }

    private static synchronized void reanchor(long l2, long l3) {
        baseServerMs = ServerGameClock.wallMillis() - l2;
        baseElapsedMs = l3;
        lastDelta = l2;
        initialized = true;
    }

    public static long nowMillis() {
        long l2;
        long l3 = ServerGameClock.delta();
        long l4 = ServerGameClock.elapsedMillis();
        if (!initialized || l3 != lastDelta) {
            ServerGameClock.reanchor(l3, l4);
        }
        if ((l2 = l4 - baseElapsedMs) < 0L) {
            ServerGameClock.reanchor(l3, l4);
            return baseServerMs;
        }
        return baseServerMs + l2;
    }

    public static long compatMillis() {
        return ServerGameClock.nowMillis() + ServerGameClock.delta();
    }

    public static Calendar calendarVN() {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT+7"));
        calendar.setTimeInMillis(ServerGameClock.nowMillis());
        return calendar;
    }

    static {
        lastDelta = Long.MIN_VALUE;
    }
}


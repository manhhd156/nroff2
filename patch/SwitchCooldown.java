/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.reflect.Method;
import patch.ServerGameClock;
import patch.Store;

public final class SwitchCooldown {
    private static final long ZONE_COOLDOWN_MS = 1000L;
    private static final long FLAG_COOLDOWN_MS = 60000L;
    private static final int MAGIC = 1396917297;
    private static final String KEY = "switch_cd_v1";
    private static boolean loaded;
    private static long lastZoneChange;
    private static long lastFlagChange;
    private static boolean pendingFlagChange;

    private SwitchCooldown() {
    }

    private static synchronized void ensureLoaded() {
        if (loaded) {
            return;
        }
        loaded = true;
        lastZoneChange = 0L;
        try {
            byte[] byArray = Store.read(KEY);
            if (byArray == null || byArray.length < 20) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1396917297) {
                return;
            }
            dataInputStream.readLong();
            lastFlagChange = dataInputStream.readLong();
        }
        catch (Throwable throwable) {
            lastZoneChange = 0L;
            lastFlagChange = 0L;
        }
    }

    private static synchronized void saveFlagOnly() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(20);
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1396917297);
            dataOutputStream.writeLong(0L);
            dataOutputStream.writeLong(lastFlagChange);
            dataOutputStream.flush();
            Store.write(KEY, byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean ready(long l2, long l3, long l4) {
        if (l2 <= 0L) {
            return true;
        }
        long l5 = l4 - l2;
        if (l5 < 0L) {
            return true;
        }
        return l5 >= l3;
    }

    private static int secondsLeft(long l2, long l3, long l4) {
        if (l2 <= 0L) {
            return 0;
        }
        long l5 = l4 - l2;
        if (l5 < 0L || l5 >= l3) {
            return 0;
        }
        return (int)((l3 - l5 + 999L) / 1000L);
    }

    private static void nativeBird(String string) {
        try {
            Class<?> clazz = Class.forName("a.a.E");
            Method method = clazz.getMethod("B", String.class);
            method.invoke(null, string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean beginZoneChange(int n2) {
        try {
            if (n2 == ba.pW) {
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        long l2 = ServerGameClock.nowMillis();
        if (!SwitchCooldown.ready(lastZoneChange, ZONE_COOLDOWN_MS, l2)) {
            int n3 = SwitchCooldown.secondsLeft(lastZoneChange, ZONE_COOLDOWN_MS, l2);
            SwitchCooldown.nativeBird("C\u00f2n " + n3 + " gi\u00e2y n\u1eefa m\u1edbi c\u00f3 th\u1ec3 \u0111\u1ed5i khu");
            return false;
        }
        lastZoneChange = l2;
        return true;
    }

    public static synchronized boolean canFlagCommand(byte by2, byte by3, byte by4) {
        SwitchCooldown.ensureLoaded();
        pendingFlagChange = false;
        if (by2 != 1) {
            return true;
        }
        byte by5 = by3;
        if (by5 < 0 || by5 >= 14) {
            return true;
        }
        if (by4 == by3) {
            return true;
        }
        long l2 = ServerGameClock.nowMillis();
        if (!SwitchCooldown.ready(lastFlagChange, 60000L, l2)) {
            int n2 = SwitchCooldown.secondsLeft(lastFlagChange, 60000L, l2);
            SwitchCooldown.nativeBird("C\u00f2n " + n2 + " gi\u00e2y n\u1eefa m\u1edbi c\u00f3 th\u1ec3 \u0111\u1ed5i c\u1edd");
            return false;
        }
        pendingFlagChange = true;
        return true;
    }

    public static synchronized void markFlagChanged() {
        if (!pendingFlagChange) {
            return;
        }
        SwitchCooldown.ensureLoaded();
        pendingFlagChange = false;
        lastFlagChange = ServerGameClock.nowMillis();
        SwitchCooldown.saveFlagOnly();
    }
}


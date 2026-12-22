/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import patch.PlayerScope;
import patch.Store;

public final class BrolyZCycle215 {
    private static final int MAGIC = 1113207345;
    private static final String PREFIX = "brz215_";
    private static String owner;
    private static String key;
    private static boolean introPlayed;
    private static long respawnAt;

    private BrolyZCycle215() {
    }

    private static void ensureOwner() {
        String string;
        try {
            string = PlayerScope.id();
        }
        catch (Throwable throwable) {
            string = "current";
        }
        if (string == null) {
            string = "current";
        }
        if (string.equals(owner)) {
            return;
        }
        owner = string;
        key = PREFIX + Integer.toHexString(string.hashCode());
        introPlayed = false;
        respawnAt = 0L;
        try {
            byte[] byArray = Store.read(key);
            if (byArray == null || byArray.length != 13) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1113207345) {
                return;
            }
            boolean bl2 = dataInputStream.readBoolean();
            long l2 = dataInputStream.readLong();
            if (l2 < 0L) {
                return;
            }
            introPlayed = bl2;
            respawnAt = l2;
        }
        catch (Throwable throwable) {
            introPlayed = false;
            respawnAt = 0L;
        }
    }

    private static void save() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(13);
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1113207345);
            dataOutputStream.writeBoolean(introPlayed);
            dataOutputStream.writeLong(respawnAt);
            dataOutputStream.flush();
            Store.write(key, byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean isWaitingRespawn() {
        BrolyZCycle215.ensureOwner();
        return respawnAt > System.currentTimeMillis();
    }

    public static synchronized boolean hasPlayedIntro() {
        BrolyZCycle215.ensureOwner();
        return introPlayed;
    }

    public static synchronized void markIntroStarted() {
        BrolyZCycle215.ensureOwner();
        if (introPlayed && respawnAt == 0L) {
            return;
        }
        introPlayed = true;
        respawnAt = 0L;
        BrolyZCycle215.save();
    }

    public static synchronized boolean onDefeated(long l2, long l3) {
        BrolyZCycle215.ensureOwner();
        if (respawnAt > l2) {
            return false;
        }
        introPlayed = false;
        respawnAt = l2 + l3;
        BrolyZCycle215.save();
        return true;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.reflect.Method;
import patch.BadgeSystem;
import patch.DH23Access;
import patch.PlayerScope;
import patch.RoamingMiniBoss;
import patch.Store;

public final class RoamingMiniBadge {
    public static final int THIEF_EFFECT = 225;
    public static final int ODO_EFFECT = 229;
    private static final int TARGET = 30;
    private static final int MAGIC = 1380794929;
    private static final String KEY = "roaming_miniboss_badge_v1";
    private static String loadedScope = "";
    private static int thiefKills;
    private static int odoKills;
    private static c_0 lastActor;
    private static long lastAt;

    private RoamingMiniBadge() {
    }

    public static synchronized boolean onDead(c_0 c_02) {
        int n2;
        if (c_02 == null || !RoamingMiniBoss.isMiniActor(c_02)) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        if (c_02 == lastActor && l2 - lastAt < 5000L) {
            return true;
        }
        RoamingMiniBadge.ensureLoaded();
        try {
            n2 = DH23Access.z(c_02);
        }
        catch (Throwable throwable) {
            return false;
        }
        boolean bl2 = false;
        if (n2 == -30365) {
            if (thiefKills < 30) {
                ++thiefKills;
                bl2 = true;
            }
            if (thiefKills >= 30) {
                RoamingMiniBadge.unlock(225);
            }
        } else if (n2 == -30366) {
            if (odoKills < 30) {
                ++odoKills;
                bl2 = true;
            }
            if (odoKills >= 30) {
                RoamingMiniBadge.unlock(229);
            }
        } else {
            return false;
        }
        lastActor = c_02;
        lastAt = l2;
        if (bl2) {
            RoamingMiniBadge.save();
        }
        return true;
    }

    public static synchronized int progressPercent(int n2) {
        int n3;
        RoamingMiniBadge.ensureLoaded();
        if (n2 == 225) {
            n3 = thiefKills;
        } else if (n2 == 229) {
            n3 = odoKills;
        } else {
            return -1;
        }
        if (n3 <= 0) {
            return 0;
        }
        if (n3 >= 30) {
            return 100;
        }
        return n3 * 100 / 30;
    }

    public static synchronized int count(int n2) {
        RoamingMiniBadge.ensureLoaded();
        if (n2 == 225) {
            return thiefKills;
        }
        if (n2 == 229) {
            return odoKills;
        }
        return 0;
    }

    public static String conditionText(int n2) {
        if (n2 == 225) {
            return "Ti\u00eau di\u1ec7t 30 Boss \u0102n Tr\u1ed9m";
        }
        if (n2 == 229) {
            return "Ti\u00eau di\u1ec7t 30 Boss \u1ede D\u01a1";
        }
        return null;
    }

    private static void ensureLoaded() {
        String string;
        try {
            string = PlayerScope.id();
        }
        catch (Throwable throwable) {
            string = "none";
        }
        if (string == null) {
            string = "none";
        }
        if (string.equals(loadedScope)) {
            return;
        }
        loadedScope = string;
        thiefKills = 0;
        odoKills = 0;
        lastActor = null;
        lastAt = 0L;
        byte[] byArray = null;
        try {
            byArray = Store.read(PlayerScope.key(KEY));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (byArray == null || byArray.length == 0) {
            return;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1380794929) {
                return;
            }
            thiefKills = RoamingMiniBadge.clamp(dataInputStream.readInt());
            odoKills = RoamingMiniBadge.clamp(dataInputStream.readInt());
        }
        catch (Throwable throwable) {
            thiefKills = 0;
            odoKills = 0;
        }
        if (thiefKills >= 30) {
            RoamingMiniBadge.unlock(225);
        }
        if (odoKills >= 30) {
            RoamingMiniBadge.unlock(229);
        }
    }

    private static int clamp(int n2) {
        if (n2 < 0) {
            return 0;
        }
        if (n2 > 30) {
            return 30;
        }
        return n2;
    }

    private static void save() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1380794929);
            dataOutputStream.writeInt(thiefKills);
            dataOutputStream.writeInt(odoKills);
            dataOutputStream.flush();
            Store.write(PlayerScope.key(KEY), byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void unlock(int n2) {
        try {
            if (BadgeSystem.isOwned(n2)) {
                return;
            }
            Method method = BadgeSystem.class.getDeclaredMethod("unlock", Integer.TYPE);
            method.setAccessible(true);
            method.invoke(null, n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


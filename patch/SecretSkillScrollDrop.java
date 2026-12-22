/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.m;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Calendar;
import patch.KKRBridge;
import patch.PlayerScope;
import patch.ServerGameClock;

public final class SecretSkillScrollDrop {
    private static final int ITEM = 1229;
    private static final long MIN_POWER = 40000000000L;
    private static final int MAGIC = 1113148240;
    private static final int VERSION = 1;
    private static final int[] CAPS = new int[]{100, 100, 100, 100, 150};
    private static final int[] used = new int[5];
    private static String lastScope;
    private static int lastDay;
    private static boolean initialized;

    private SecretSkillScrollDrop() {
    }

    private static int category(int n2) {
        if (n2 >= 141 && n2 <= 144) {
            return 0;
        }
        if (n2 >= 135 && n2 <= 138) {
            return 1;
        }
        if (n2 >= 53 && n2 <= 62) {
            return 2;
        }
        if (n2 >= 122 && n2 <= 124) {
            return 3;
        }
        return 4;
    }

    private static int day() {
        Calendar calendar = ServerGameClock.calendarVN();
        return calendar.get(1) * 1000 + calendar.get(6);
    }

    private static String key(String string) {
        return "bikip1229_" + Integer.toHexString(string.hashCode());
    }

    private static void clear() {
        for (int i = 0; i < used.length; ++i) {
            SecretSkillScrollDrop.used[i] = 0;
        }
    }

    private static void load(String string, int n2) {
        byte[] byArray;
        SecretSkillScrollDrop.clear();
        try {
            byArray = KKRBridge.rmsRead(SecretSkillScrollDrop.key(string));
        }
        catch (Throwable throwable) {
            return;
        }
        if (byArray == null || byArray.length < 32) {
            return;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1113148240 || dataInputStream.readInt() != 1 || dataInputStream.readInt() != n2) {
                return;
            }
            for (int i = 0; i < used.length; ++i) {
                int n3 = dataInputStream.readInt();
                SecretSkillScrollDrop.used[i] = n3 < 0 ? 0 : (n3 > CAPS[i] ? CAPS[i] : n3);
            }
            dataInputStream.close();
        }
        catch (Throwable throwable) {
            SecretSkillScrollDrop.clear();
        }
    }

    private static void save() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(36);
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1113148240);
            dataOutputStream.writeInt(1);
            dataOutputStream.writeInt(lastDay);
            for (int i = 0; i < used.length; ++i) {
                dataOutputStream.writeInt(used[i]);
            }
            dataOutputStream.flush();
            KKRBridge.rmsWrite(SecretSkillScrollDrop.key(lastScope), byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void ensure() {
        String string = PlayerScope.id();
        int n2 = SecretSkillScrollDrop.day();
        if (!initialized || !string.equals(lastScope) || lastDay != n2) {
            initialized = true;
            lastScope = string;
            lastDay = n2;
            SecretSkillScrollDrop.load(string, n2);
        }
    }

    public static synchronized void onMobDefeated(m m2) {
        try {
            if (m2 == null || KKRBridge.player() == null) {
                return;
            }
            if (KKRBridge.playerPower(KKRBridge.player()) <= 40000000000L) {
                return;
            }
            SecretSkillScrollDrop.ensure();
            int n2 = SecretSkillScrollDrop.category(ba.pU);
            if (used[n2] >= CAPS[n2]) {
                return;
            }
            int n3 = KKRBridge.dropGround(m2, 1229, 1);
            if (n3 < 0) {
                return;
            }
            int n4 = n2;
            used[n4] = used[n4] + 1;
            SecretSkillScrollDrop.save();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized int remainingForMap(int n2) {
        try {
            SecretSkillScrollDrop.ensure();
            int n3 = SecretSkillScrollDrop.category(n2);
            return CAPS[n3] - used[n3];
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    static {
        lastDay = -1;
    }
}


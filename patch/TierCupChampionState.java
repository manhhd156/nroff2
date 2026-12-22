/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Calendar;
import patch.KKRBridge;
import patch.PlayerScope;
import patch.ServerGameClock;

public final class TierCupChampionState {
    private static final String KEY = PlayerScope.key("kkr_tier_champion_v1");
    private static final long[] DAY = new long[5];
    private static boolean loaded;

    private TierCupChampionState() {
    }

    public static synchronized boolean isChampionToday(int n2) {
        if (n2 < 0 || n2 >= DAY.length) {
            return false;
        }
        TierCupChampionState.load();
        return DAY[n2] == TierCupChampionState.todayCode();
    }

    public static synchronized void markChampionToday(int n2) {
        if (n2 < 0 || n2 >= DAY.length) {
            return;
        }
        TierCupChampionState.load();
        TierCupChampionState.DAY[n2] = TierCupChampionState.todayCode();
        TierCupChampionState.save();
    }

    private static void load() {
        if (loaded) {
            return;
        }
        loaded = true;
        try {
            byte[] byArray = KKRBridge.rmsRead(KEY);
            if (byArray == null || byArray.length == 0) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            int n2 = dataInputStream.readInt();
            if (n2 != 1) {
                return;
            }
            int n3 = dataInputStream.readInt();
            for (int i = 0; i < n3 && i < DAY.length; ++i) {
                TierCupChampionState.DAY[i] = dataInputStream.readLong();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void save() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1);
            dataOutputStream.writeInt(DAY.length);
            for (int i = 0; i < DAY.length; ++i) {
                dataOutputStream.writeLong(DAY[i]);
            }
            dataOutputStream.flush();
            KKRBridge.rmsWrite(KEY, byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static long todayCode() {
        Calendar calendar = ServerGameClock.calendarVN();
        return (long)calendar.get(1) * 1000L + (long)calendar.get(6);
    }
}


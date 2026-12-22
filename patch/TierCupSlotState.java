/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import patch.KKRBridge;
import patch.PlayerScope;
import patch.TierCupNativeClock;
import patch.TierCupPopup;

public final class TierCupSlotState {
    private static final String KEY = PlayerScope.key("kkr_tier_slot_result_v1");
    private static boolean loaded;
    private static long savedSlot;
    private static int savedDivision;
    private static int savedStatus;
    private static long activeSlot;
    private static int activeDivision;

    private TierCupSlotState() {
    }

    public static synchronized boolean allowRegister(int n2) {
        long l2 = TierCupNativeClock.slotCode();
        int n3 = TierCupSlotState.statusFor(n2, l2);
        if (n3 != 0) {
            TierCupPopup.showSlotResult(n2, n3);
            return false;
        }
        activeSlot = l2;
        activeDivision = n2;
        return true;
    }

    public static synchronized void markFinish(int n2, boolean bl2, String string) {
        long l2;
        boolean bl3;
        if (n2 < 0 || n2 > 4) {
            return;
        }
        boolean bl4 = bl3 = !bl2 && string != null && (string.indexOf("x\u1eed thua") >= 0 || string.indexOf("thua") >= 0);
        if (!bl2 && !bl3) {
            return;
        }
        long l3 = TierCupNativeClock.slotCode();
        savedSlot = l2 = activeDivision == n2 && activeSlot != 0L ? activeSlot : l3;
        savedDivision = n2;
        savedStatus = bl2 ? 2 : 1;
        loaded = true;
        TierCupSlotState.save();
        activeSlot = 0L;
        activeDivision = -1;
    }

    public static synchronized int currentStatus(int n2) {
        return TierCupSlotState.statusFor(n2, TierCupNativeClock.slotCode());
    }

    private static int statusFor(int n2, long l2) {
        TierCupSlotState.load();
        if (savedSlot == l2 && savedDivision == n2) {
            return savedStatus;
        }
        return 0;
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
            savedSlot = dataInputStream.readLong();
            savedDivision = dataInputStream.readInt();
            savedStatus = dataInputStream.readInt();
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
            dataOutputStream.writeLong(savedSlot);
            dataOutputStream.writeInt(savedDivision);
            dataOutputStream.writeInt(savedStatus);
            dataOutputStream.flush();
            KKRBridge.rmsWrite(KEY, byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        savedDivision = -1;
        activeDivision = -1;
    }
}


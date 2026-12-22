/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import patch.AuraConfig;
import patch.GodWheel;
import patch.KKRBDKB;
import patch.KKRBridge;
import patch.NamekCycle;
import patch.OfflineTraining;
import patch.PlayerScope;
import patch.PowerLimit;
import patch.SatelliteSystem;
import patch.Store;
import patch.VitalsV6;

public final class SaveV6ExtrasBase {
    private static final int MAGIC = 1446402097;
    private static final int EXT_VERSION = 2;
    private static final int MAX_BLOCK = 20000;
    private static final String[] BASE_KEYS;
    private static byte[] pendingPower;
    private static byte[] pendingBDKB;
    private static byte[][] pendingStores;
    private static String pendingName;
    private static byte pendingPlanet;
    private static boolean pending;
    private static boolean pendingVitals;
    private static long pendingHp;
    private static long pendingKi;
    private static long pendingMaxHp;
    private static long pendingMaxKi;

    private SaveV6ExtrasBase() {
    }

    public static void clearPending() {
        pendingPower = null;
        pendingBDKB = null;
        pendingStores = null;
        pendingName = null;
        pendingPlanet = 0;
        pending = false;
        SaveV6ExtrasBase.clearVitals();
    }

    private static void clearVitals() {
        pendingVitals = false;
        pendingHp = 0L;
        pendingKi = 0L;
        pendingMaxHp = 0L;
        pendingMaxKi = 0L;
    }

    private static void clearNonVitals() {
        pendingPower = null;
        pendingBDKB = null;
        pendingStores = null;
        pendingName = null;
        pendingPlanet = 0;
        pending = false;
    }

    private static byte[] capturePower(Object object) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        PowerLimit.writePlayerSave(object, dataOutputStream);
        dataOutputStream.flush();
        return byteArrayOutputStream.toByteArray();
    }

    private static byte[] captureBDKB(Object object) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        KKRBDKB.writePlayerSave(object, dataOutputStream);
        dataOutputStream.flush();
        return byteArrayOutputStream.toByteArray();
    }

    private static void writeBlock(DataOutputStream dataOutputStream, byte[] byArray) throws Exception {
        if (byArray == null) {
            dataOutputStream.writeInt(-1);
            return;
        }
        if (byArray.length > 20000) {
            throw new IOException("Du lieu phu save qua lon");
        }
        dataOutputStream.writeInt(byArray.length);
        if (byArray.length > 0) {
            dataOutputStream.write(byArray);
        }
    }

    private static byte[] readBlock(DataInputStream dataInputStream) throws Exception {
        int n2 = dataInputStream.readInt();
        if (n2 < 0) {
            return null;
        }
        if (n2 > 20000 || n2 > dataInputStream.available()) {
            throw new IOException("Du lieu phu save khong hop le");
        }
        byte[] byArray = new byte[n2];
        if (n2 > 0) {
            dataInputStream.readFully(byArray);
        }
        return byArray;
    }

    private static long positive(long l2, long l3) {
        return l2 > 0L ? l2 : (l3 > 0L ? l3 : 1L);
    }

    private static long nonNegative(long l2) {
        return l2 < 0L ? 0L : l2;
    }

    private static long[] captureVitals(Object object) {
        try {
            return VitalsV6.capture(object);
        }
        catch (Throwable throwable) {
            return new long[]{0L, 0L, 1L, 1L};
        }
    }

    public static void write(Object object, DataOutputStream dataOutputStream) throws Exception {
        OfflineTraining.nativeSavePoint();
        try {
            SatelliteSystem.save();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            GodWheel.syncChest();
            GodWheel.saveChest();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            NamekCycle.save();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            AuraConfig.selected();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        long[] lArray = SaveV6ExtrasBase.captureVitals(object);
        dataOutputStream.writeInt(1446402097);
        dataOutputStream.writeByte(2);
        dataOutputStream.writeLong(lArray[0]);
        dataOutputStream.writeLong(lArray[1]);
        dataOutputStream.writeLong(lArray[2]);
        dataOutputStream.writeLong(lArray[3]);
        SaveV6ExtrasBase.writeBlock(dataOutputStream, SaveV6ExtrasBase.capturePower(object));
        SaveV6ExtrasBase.writeBlock(dataOutputStream, SaveV6ExtrasBase.captureBDKB(object));
        dataOutputStream.writeByte(BASE_KEYS.length);
        for (int i = 0; i < BASE_KEYS.length; ++i) {
            byte[] byArray = null;
            try {
                byArray = Store.read(PlayerScope.key(BASE_KEYS[i]));
            }
            catch (Throwable throwable) {
                byArray = null;
            }
            SaveV6ExtrasBase.writeBlock(dataOutputStream, byArray);
        }
    }

    public static void read(Object object, DataInputStream dataInputStream) throws Exception {
        SaveV6ExtrasBase.clearPending();
        if (dataInputStream.available() < 5) {
            throw new IOException("Save v6 thieu du lieu phu");
        }
        int n2 = dataInputStream.readInt();
        if (n2 != 1446402097) {
            throw new IOException("Save v6 sai khoi du lieu phu");
        }
        int n3 = dataInputStream.readUnsignedByte();
        if (n3 != 1 && n3 != 2) {
            throw new IOException("Phien ban du lieu phu chua duoc ho tro");
        }
        if (n3 >= 2) {
            if (dataInputStream.available() < 32) {
                throw new IOException("Save v6 thieu du lieu HP KI");
            }
            pendingHp = dataInputStream.readLong();
            pendingKi = dataInputStream.readLong();
            pendingMaxHp = dataInputStream.readLong();
            pendingMaxKi = dataInputStream.readLong();
            pendingMaxHp = SaveV6ExtrasBase.positive(pendingMaxHp, pendingHp);
            pendingMaxKi = SaveV6ExtrasBase.positive(pendingMaxKi, pendingKi);
            pendingHp = SaveV6ExtrasBase.nonNegative(pendingHp);
            pendingKi = SaveV6ExtrasBase.nonNegative(pendingKi);
            if (pendingHp > pendingMaxHp) {
                pendingHp = pendingMaxHp;
            }
            if (pendingKi > pendingMaxKi) {
                pendingKi = pendingMaxKi;
            }
            pendingVitals = true;
        }
        pendingPower = SaveV6ExtrasBase.readBlock(dataInputStream);
        pendingBDKB = SaveV6ExtrasBase.readBlock(dataInputStream);
        int n4 = dataInputStream.readUnsignedByte();
        if (n4 > 64) {
            throw new IOException("Save v6 co qua nhieu khoi du lieu");
        }
        pendingStores = new byte[BASE_KEYS.length][];
        for (int i = 0; i < n4; ++i) {
            byte[] byArray = SaveV6ExtrasBase.readBlock(dataInputStream);
            if (i >= BASE_KEYS.length) continue;
            SaveV6ExtrasBase.pendingStores[i] = byArray;
        }
        try {
            pendingName = object == null ? null : KKRBridge.playerName(object);
        }
        catch (Throwable throwable) {
            pendingName = null;
        }
        pendingPlanet = 0;
        pending = true;
    }

    private static boolean same(Object object) {
        if (!pending || object == null || pendingName == null) {
            return false;
        }
        try {
            String string = KKRBridge.playerName(object);
            return string != null && pendingName.equals(string);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static void prepareCommit(Object object) {
        if (!SaveV6ExtrasBase.same(object)) {
            return;
        }
        try {
            if (pendingBDKB != null) {
                KKRBDKB.readPlayerSave(object, new DataInputStream(new ByteArrayInputStream(pendingBDKB)));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (pendingPower != null) {
                PowerLimit.readPlayerSave(object, new DataInputStream(new ByteArrayInputStream(pendingPower)));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void finishCommit(Object object) {
        if (!SaveV6ExtrasBase.same(object)) {
            SaveV6ExtrasBase.clearPending();
            return;
        }
        if (pendingStores != null) {
            for (int i = 0; i < BASE_KEYS.length && i < pendingStores.length; ++i) {
                byte[] byArray = pendingStores[i];
                if (byArray == null) continue;
                try {
                    Store.write(PlayerScope.key(BASE_KEYS[i]), byArray);
                    continue;
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
        try {
            PlayerScope.resetAll();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        SaveV6ExtrasBase.clearNonVitals();
    }

    public static void applyRuntimeVitals() {
        if (!pendingVitals) {
            return;
        }
        try {
            VitalsV6.apply(pendingHp, pendingKi, pendingMaxHp, pendingMaxKi);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        SaveV6ExtrasBase.clearVitals();
    }

    static {
        String[] stringArray = BASE_KEYS = new String[]{"aura_selected_v1", "godwheel_chest_v1", "godwheel_expiry_v1", "godwheel_chest_meta_v2", "satv2", "porunga_tnsm_v2", "dh23_v2", "dh23_v2_cd2h", "ptcd_v2", "dt_kkr_v3", "kkr_clan_v2", "namek_cycle_v3", "ngu_hanh_session_v1", "duong_tang_roam_ngu_hanh_v1"};
        String[] stringArray2 = new String[]{stringArray[0], stringArray[1], stringArray[2], stringArray[3], stringArray[4], stringArray[5], stringArray[6], stringArray[7], stringArray[8], stringArray[9], stringArray[10], stringArray[11], stringArray[12], stringArray[13], "karin_lad2", "karin_qdone2", "karin_mig1", "karin_train1", "cdrd_v1"};
        BASE_KEYS = stringArray2;
        String[] stringArray3 = new String[20];
        System.arraycopy(BASE_KEYS, 0, stringArray3, 0, 19);
        stringArray3[19] = "badge_native_v2";
        BASE_KEYS = stringArray3;
    }
}


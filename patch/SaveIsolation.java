/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.rms.RecordStore
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import javax.microedition.rms.RecordStore;
import patch.CollectionScopeReset;
import patch.KaioLimitMenu;

public final class SaveIsolation {
    private static boolean done;

    private SaveIsolation() {
    }

    private static void safeDelete(String string) {
        try {
            RecordStore.deleteRecordStore((String)string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean bossStore(String string) {
        if (string == null) {
            return false;
        }
        if (string.startsWith("vjbp_")) {
            return true;
        }
        if (string.startsWith("vjworld_boss_runtime_v1")) {
            return true;
        }
        if (string.startsWith("vjrabbit_world_boss_trio_v1")) {
            return true;
        }
        if (string.startsWith("vjblack_goku_chain_v2")) {
            return true;
        }
        if (string.startsWith("vjblack_goku_white_v2")) {
            return true;
        }
        if (string.startsWith("vjfrost_chain_v2")) {
            return true;
        }
        if (string.startsWith("vjcooler_chain_v3")) {
            return true;
        }
        if (string.startsWith("vjgold_cooler_v2")) {
            return true;
        }
        if (string.startsWith("vjchill_chain_v2")) {
            return true;
        }
        if (string.startsWith("vjcdrd_v1")) {
            return true;
        }
        if (string.startsWith("vjtori_bot_roam_v2")) {
            return true;
        }
        return string.startsWith("vjptcd_v2");
    }

    private static boolean preserved(String string) {
        if (string != null && string.startsWith("vjwhis_ladder_level_v1")) {
            return true;
        }
        if (string != null && string.startsWith("vjkkr_dh23_v1")) {
            return true;
        }
        if (string == null) {
            return false;
        }
        if (string.startsWith("vjkarin_")) {
            return true;
        }
        if (SaveIsolation.bossStore(string)) {
            return true;
        }
        if (string.startsWith("vjkkr_super_exact_v2")) {
            return true;
        }
        if (string.equals("vjResVersion")) {
            return true;
        }
        if (string.equals("vjclienttype")) {
            return true;
        }
        if (string.equals("vjlastZoomlevel")) {
            return true;
        }
        if (string.equals("vjlowGraphic")) {
            return true;
        }
        if (string.equals("vjserverchat")) {
            return true;
        }
        if (string.equals("vjisPaintAura")) {
            return true;
        }
        if (string.equals("vjisPaintAura2")) {
            return true;
        }
        if (string.equals("vjanalog")) {
            return true;
        }
        if (string.equals("vjisPlaySound")) {
            return true;
        }
        if (string.equals("vjfake")) {
            return true;
        }
        if (string.equals("vjsvselect")) {
            return true;
        }
        if (string.equals("vjNRlink3")) {
            return true;
        }
        return string.equals("vjNRlink_extra");
    }

    public static void boot() {
        if (done) {
            return;
        }
        done = true;
        if (SaveIsolation.markerExists()) {
            return;
        }
        try {
            String[] stringArray = RecordStore.listRecordStores();
            if (stringArray != null) {
                for (int i = 0; i < stringArray.length; ++i) {
                    String string = stringArray[i];
                    if (string == null) continue;
                    if (string.startsWith("nro_offline_")) {
                        if (string.equals("nro_offline_player_v1") || string.equals("nro_single_save_purge_v1")) continue;
                        SaveIsolation.safeDelete(string);
                        continue;
                    }
                    if (!string.startsWith("vj") || SaveIsolation.preserved(string)) continue;
                    SaveIsolation.safeDelete(string);
                }
            }
            SaveIsolation.createMarker();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void wipeGameplayStores() {
        try {
            String[] stringArray = RecordStore.listRecordStores();
            if (stringArray == null) {
                return;
            }
            for (int i = 0; i < stringArray.length; ++i) {
                String string = stringArray[i];
                if (string == null) continue;
                if (string.startsWith("nro_offline_")) {
                    if (string.equals("nro_offline_player_v1") || string.equals("nro_single_save_purge_v1")) continue;
                    SaveIsolation.safeDelete(string);
                    continue;
                }
                if (!string.startsWith("vj") || SaveIsolation.preserved(string)) continue;
                SaveIsolation.safeDelete(string);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void resetTransient() {
        try {
            CollectionScopeReset.resetAll();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            KaioLimitMenu.reset();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean markerExists() {
        try {
            RecordStore recordStore = RecordStore.openRecordStore((String)"nro_single_save_purge_v1", (boolean)false);
            recordStore.closeRecordStore();
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void createMarker() {
        try {
            RecordStore recordStore = RecordStore.openRecordStore((String)"nro_single_save_purge_v1", (boolean)true);
            recordStore.closeRecordStore();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void resetUi() {
        Field[] fieldArray;
        Class<?> clazz;
        try {
            clazz = Class.forName("a.ai");
            try {
                clazz.getMethod("cw", new Class[0]).invoke(null, new Object[0]);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                clazz.getMethod("cx", new Class[0]).invoke(null, new Object[0]);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                clazz.getField("co").setBoolean(null, false);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                clazz.getField("cn").setBoolean(null, false);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                fieldArray = clazz.getFields();
                for (int i = 0; i < fieldArray.length; ++i) {
                    Field field = fieldArray[i];
                    if (!"a".equals(field.getName()) || !Modifier.isStatic(field.getModifiers())) continue;
                    Class<?> clazz2 = field.getType();
                    String string = clazz2.getName();
                    if ("a.aa".equals(string)) {
                        Object object = field.get(null);
                        if (object == null) continue;
                        try {
                            clazz2.getField("br").setBoolean(object, false);
                        }
                        catch (Throwable throwable) {}
                        continue;
                    }
                    if (!"a.ak".equals(string)) continue;
                    field.set(null, null);
                }
            }
            catch (Throwable throwable) {
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            clazz = Class.forName("a.aG");
            fieldArray = clazz.getField("nY");
            fieldArray.setInt(null, -1);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


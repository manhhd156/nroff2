/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.bE;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.KKRBridge;
import patch.PlayerScope;
import patch.TB;
import patch.WMBridge;

public final class PrivateZone {
    private static final int TICKET_ID = 1787;
    private static final int MAP_PRIVATE = 164;
    private static final int MAP_KAME = 5;
    private static final long SESSION_MS = 3600000L;
    private static final int MAGIC = 1348097585;
    private static final byte HUD_ID = 1;
    private static String loadedScope;
    private static boolean active;
    private static long endAt;
    private static boolean ejectRequested;
    private static long nextEjectAt;
    private static long nextMsgAt;
    private static bE hud;
    private static int hudSeconds;

    private PrivateZone() {
    }

    private static long now() {
        return System.currentTimeMillis();
    }

    private static String rmsName() {
        String string;
        String string2;
        try {
            string2 = PlayerScope.id();
        }
        catch (Throwable throwable) {
            string2 = "none";
        }
        if (string2 == null || string2.length() == 0) {
            string2 = "none";
        }
        if ((string = "pz_" + string2).length() > 28) {
            string = "pz_" + Integer.toHexString(string.hashCode());
        }
        return string;
    }

    private static Object openRms(boolean bl2) throws Exception {
        Class<?> clazz = Class.forName("javax.microedition.rms.RecordStore");
        Method method = clazz.getMethod("openRecordStore", String.class, Boolean.TYPE);
        return method.invoke(null, PrivateZone.rmsName(), bl2 ? Boolean.TRUE : Boolean.FALSE);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    private static byte[] rmsRead() {
        byte[] byArray;
        Method method;
        Object object;
        block17: {
            Class<?> clazz;
            block15: {
                byte[] byArray2;
                block16: {
                    object = null;
                    object = PrivateZone.openRms(false);
                    clazz = object.getClass();
                    method = clazz.getMethod("getNumRecords", new Class[0]);
                    int n2 = (Integer)method.invoke(object, new Object[0]);
                    if (n2 > 0) break block15;
                    byArray2 = null;
                    if (object == null) break block16;
                    try {
                        object.getClass().getMethod("closeRecordStore", new Class[0]).invoke(object, new Object[0]);
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                }
                return byArray2;
            }
            Method method2 = clazz.getMethod("getRecord", Integer.TYPE);
            Object object2 = method2.invoke(object, 1);
            byte[] byArray3 = byArray = object2 instanceof byte[] ? (byte[])object2 : null;
            if (object == null) break block17;
            try {
                object.getClass().getMethod("closeRecordStore", new Class[0]).invoke(object, new Object[0]);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return byArray;
        catch (Throwable throwable) {
            try {
                method = null;
                return method;
            }
            catch (Throwable throwable2) {
                throw throwable2;
            }
            finally {
                if (object != null) {
                    try {
                        object.getClass().getMethod("closeRecordStore", new Class[0]).invoke(object, new Object[0]);
                    }
                    catch (Throwable throwable3) {}
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void rmsWrite(byte[] byArray) {
        Object object = null;
        try {
            object = PrivateZone.openRms(true);
            Class<?> clazz = object.getClass();
            Method method = clazz.getMethod("getNumRecords", new Class[0]);
            int n2 = (Integer)method.invoke(object, new Object[0]);
            if (n2 <= 0) {
                Method method2 = clazz.getMethod("addRecord", byte[].class, Integer.TYPE, Integer.TYPE);
                method2.invoke(object, byArray, 0, byArray.length);
            } else {
                Method method3 = clazz.getMethod("setRecord", Integer.TYPE, byte[].class, Integer.TYPE, Integer.TYPE);
                method3.invoke(object, 1, byArray, 0, byArray.length);
            }
        }
        catch (Throwable throwable) {
        }
        finally {
            if (object != null) {
                try {
                    object.getClass().getMethod("closeRecordStore", new Class[0]).invoke(object, new Object[0]);
                }
                catch (Throwable throwable) {}
            }
        }
    }

    private static void save() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1348097585);
            dataOutputStream.writeLong(active ? endAt : 0L);
            dataOutputStream.flush();
            PrivateZone.rmsWrite(byteArrayOutputStream.toByteArray());
            try {
                dataOutputStream.close();
            }
            catch (Throwable throwable) {}
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void load() {
        active = false;
        endAt = 0L;
        byte[] byArray = PrivateZone.rmsRead();
        if (byArray == null || byArray.length < 12) {
            return;
        }
        try {
            long l2;
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1348097585) {
                return;
            }
            long l3 = dataInputStream.readLong();
            if (l3 > (l2 = PrivateZone.now())) {
                endAt = l3;
                active = true;
            } else if (l3 > 0L) {
                PrivateZone.save();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void scopeSync() {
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
        if (loadedScope == null || !loadedScope.equals(string)) {
            PrivateZone.removeHud();
            loadedScope = string;
            active = false;
            endAt = 0L;
            ejectRequested = false;
            nextEjectAt = 0L;
            nextMsgAt = 0L;
            PrivateZone.load();
        }
    }

    private static boolean valid(long l2) {
        return active && endAt > l2;
    }

    public static boolean active() {
        PrivateZone.scopeSync();
        return PrivateZone.valid(PrivateZone.now());
    }

    public static long remaining() {
        PrivateZone.scopeSync();
        long l2 = endAt - PrivateZone.now();
        return l2 > 0L && active ? l2 : 0L;
    }

    private static int seconds(long l2) {
        if (l2 <= 0L) {
            return 0;
        }
        long l3 = (l2 + 999L) / 1000L;
        return l3 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l3;
    }

    private static boolean hudAttached() {
        try {
            return hud != null && am.var_a_O_aa != null && am.var_a_O_aa.contains(hud);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void removeHud() {
        try {
            if (am.var_a_O_aa != null) {
                bE bE2;
                if (hud != null) {
                    am.var_a_O_aa.a(hud);
                }
                if ((bE2 = bE.b(1)) != null) {
                    am.var_a_O_aa.a(bE2);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        hud = null;
        hudSeconds = -1;
    }

    private static void syncHud(long l2) {
        try {
            int n2 = PrivateZone.seconds(endAt - l2);
            if (n2 <= 0) {
                PrivateZone.removeHud();
                return;
            }
            if (am.var_a_O_aa == null) {
                return;
            }
            if (!PrivateZone.hudAttached()) {
                bE bE2 = bE.b(1);
                if (bE2 != null) {
                    am.var_a_O_aa.a(bE2);
                }
                hud = new bE();
                hud.a((byte)1, "Map ri\u00eang t\u01b0:", n2);
                am.var_a_O_aa.b(hud);
                hudSeconds = n2;
                return;
            }
            int n3 = PrivateZone.hud.tj * 60 + PrivateZone.hud.ti;
            int n4 = n3 - n2;
            if (n4 < 0) {
                n4 = -n4;
            }
            if (n4 > 2) {
                hud.a((byte)1, "Map ri\u00eang t\u01b0:", n2);
            }
            hudSeconds = n2;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void fly(int n2) {
        try {
            KKRBridge.capsuleTravel(n2, 120, 5);
        }
        catch (Throwable throwable) {
            try {
                KKRBridge.teleport(n2, 120, 5);
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
        }
    }

    private static void messageOnce(String string, long l2) {
        if (l2 < nextMsgAt) {
            return;
        }
        nextMsgAt = l2 + 5000L;
        try {
            KKRBridge.msg(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void eject(String string, long l2) {
        PrivateZone.removeHud();
        if (string != null) {
            PrivateZone.messageOnce(string, l2);
        }
        if (!ejectRequested || l2 >= nextEjectAt) {
            ejectRequested = true;
            nextEjectAt = l2 + 8000L;
            PrivateZone.fly(5);
        }
    }

    public static void tick() {
        try {
            PrivateZone.scopeSync();
            int n2 = TB.currentMap();
            long l2 = PrivateZone.now();
            if (n2 != 164) {
                PrivateZone.removeHud();
                ejectRequested = false;
                nextEjectAt = 0L;
                if (active && endAt <= l2) {
                    active = false;
                    endAt = 0L;
                    PrivateZone.save();
                }
                return;
            }
            if (!PrivateZone.valid(l2)) {
                if (active || endAt != 0L) {
                    active = false;
                    endAt = 0L;
                    PrivateZone.save();
                    PrivateZone.eject("\u0110\u00e3 h\u1ebft 60 ph\u00fat \u1edf Map ri\u00eang t\u01b0.", l2);
                } else {
                    PrivateZone.eject("B\u1ea1n kh\u00f4ng c\u00f3 phi\u00ean Map ri\u00eang t\u01b0 h\u1ee3p l\u1ec7.", l2);
                }
                return;
            }
            ejectRequested = false;
            nextEjectAt = 0L;
            PrivateZone.syncHud(l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean use(Object object, Object object2) {
        try {
            if (WMBridge.itemId(object2) != 1787) {
                return false;
            }
            PrivateZone.scopeSync();
            long l2 = PrivateZone.now();
            int n2 = TB.currentMap();
            if (n2 == 164 && !PrivateZone.valid(l2)) {
                PrivateZone.eject("Kh\u00f4ng th\u1ec3 k\u00edch ho\u1ea1t V\u00e9 ri\u00eang t\u01b0 t\u1eeb b\u00ean trong map.", l2);
                return true;
            }
            if (PrivateZone.valid(l2)) {
                if (n2 != 164) {
                    PrivateZone.fly(164);
                } else {
                    PrivateZone.syncHud(l2);
                }
                return true;
            }
            if (!WMBridge.consumeItem(object, 1787, 1)) {
                KKRBridge.msg("Kh\u00f4ng t\u00ecm th\u1ea5y V\u00e9 ri\u00eang t\u01b0.");
                return true;
            }
            active = true;
            endAt = l2 + 3600000L;
            ejectRequested = false;
            nextEjectAt = 0L;
            PrivateZone.save();
            try {
                WMBridge.saveRefresh(object);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                KKRBridge.msg("V\u00e9 ri\u00eang t\u01b0 c\u00f3 hi\u1ec7u l\u1ef1c trong 60 ph\u00fat.");
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            PrivateZone.fly(164);
            return true;
        }
        catch (Throwable throwable) {
            return true;
        }
    }

    public static boolean allowActivationPowerBypass() {
        try {
            PrivateZone.scopeSync();
            long l2 = PrivateZone.now();
            return TB.currentMap() == 164 && PrivateZone.valid(l2);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static int intField(Object object, String string) {
        if (object == null) {
            return -1;
        }
        try {
            Field[] fieldArray = object.getClass().getFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!string.equals(field.getName()) || field.getType() != Integer.TYPE) continue;
                return field.getInt(object);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return -1;
    }

    private static int byteField(Object object, String string) {
        if (object == null) {
            return -1;
        }
        try {
            Field[] fieldArray = object.getClass().getFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!string.equals(field.getName()) || field.getType() != Byte.TYPE) continue;
                return field.getByte(object);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return -1;
    }

    public static int activationRace() {
        try {
            Object object;
            Class<?> clazz;
            if (!PrivateZone.allowActivationPowerBypass()) {
                return -1;
            }
            int n2 = -1;
            int n3 = -1;
            try {
                clazz = KKRBridge.playerChar();
                int n4 = PrivateZone.intField(clazz, "D");
                if (n4 >= 0 && n4 <= 2) {
                    n2 = n4;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (n2 < 0) {
                try {
                    int n5;
                    clazz = Class.forName("a.a.r");
                    Method method = clazz.getMethod("a", new Class[0]);
                    object = method.invoke(null, new Object[0]);
                    Object object2 = null;
                    Field[] fieldArray = clazz.getFields();
                    for (n5 = 0; n5 < fieldArray.length; ++n5) {
                        if (!"b".equals(fieldArray[n5].getName()) || fieldArray[n5].getType().isPrimitive()) continue;
                        object2 = fieldArray[n5].get(object);
                        break;
                    }
                    if ((n5 = PrivateZone.byteField(object2, "aX")) >= 0 && n5 <= 2) {
                        n2 = n5;
                    }
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            try {
                clazz = Class.forName("a.a.l");
                Method method = clazz.getMethod("f", new Class[0]);
                object = method.invoke(null, new Object[0]);
                int n6 = PrivateZone.intField(object, "D");
                if (n6 >= 0 && n6 <= 2) {
                    n3 = n6;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (n2 < 0 && n3 < 0) {
                return -1;
            }
            if (n2 < 0) {
                return n3;
            }
            if (n3 < 0 || n3 == n2) {
                return n2;
            }
            return KKRBridge.random(2) == 0 ? n2 : n3;
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    static {
        hudSeconds = -1;
    }
}


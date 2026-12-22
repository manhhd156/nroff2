/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.m;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import patch.GemDropPolicy;
import patch.PlayerScope;
import patch.ServerGameClock;

public final class GemDailyLimit {
    private static final int ITEM_GEM = 77;
    private static final int LIMIT = 10000;
    private static final int VERSION = 1;
    private static String scope = "";
    private static int dayKey = -1;
    private static int used;
    private static int reserved;
    private static final Hashtable drops;
    private static Method rollMethod;
    private static Method createDropMethod;
    private static Method removeMethod;
    private static Method pickupBookkeepingMethod;
    private static Field groundItemIdsField;
    private static Field groundQtyField;
    private static Class mobClass;

    private GemDailyLimit() {
    }

    private static int serverDayKey() {
        Calendar calendar = ServerGameClock.calendarVN();
        return calendar.get(1) * 1000 + calendar.get(6);
    }

    private static String currentScope() {
        String string = PlayerScope.id();
        return string == null ? "none" : string;
    }

    private static String storeName(String string) {
        return "gemcap_" + Integer.toHexString(string.hashCode());
    }

    private static byte[] rmsRead(String string) {
        Object object = null;
        try {
            Class<?> clazz = Class.forName("javax.microedition.rms.RecordStore");
            Method method = clazz.getMethod("openRecordStore", String.class, Boolean.TYPE);
            object = method.invoke(null, string, Boolean.FALSE);
            Method method2 = clazz.getMethod("getRecord", Integer.TYPE);
            byte[] byArray = (byte[])method2.invoke(object, new Integer(1));
            Method method3 = clazz.getMethod("closeRecordStore", new Class[0]);
            method3.invoke(object, new Object[0]);
            return byArray;
        }
        catch (Throwable throwable) {
            try {
                if (object != null) {
                    Method method = object.getClass().getMethod("closeRecordStore", new Class[0]);
                    method.invoke(object, new Object[0]);
                }
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
            return null;
        }
    }

    private static void rmsWrite(String string, byte[] byArray) {
        Object object = null;
        try {
            Method method;
            Class<?> clazz = Class.forName("javax.microedition.rms.RecordStore");
            Method method2 = clazz.getMethod("openRecordStore", String.class, Boolean.TYPE);
            object = method2.invoke(null, string, Boolean.TRUE);
            Method method3 = clazz.getMethod("getNumRecords", new Class[0]);
            int n2 = (Integer)method3.invoke(object, new Object[0]);
            if (n2 > 0) {
                method = clazz.getMethod("setRecord", Integer.TYPE, byte[].class, Integer.TYPE, Integer.TYPE);
                method.invoke(object, new Integer(1), byArray, new Integer(0), new Integer(byArray.length));
            } else {
                method = clazz.getMethod("addRecord", byte[].class, Integer.TYPE, Integer.TYPE);
                method.invoke(object, byArray, new Integer(0), new Integer(byArray.length));
            }
            method = clazz.getMethod("closeRecordStore", new Class[0]);
            method.invoke(object, new Object[0]);
        }
        catch (Throwable throwable) {
            try {
                if (object != null) {
                    Method method = object.getClass().getMethod("closeRecordStore", new Class[0]);
                    method.invoke(object, new Object[0]);
                }
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
        }
    }

    private static void load() {
        try {
            byte[] byArray = GemDailyLimit.rmsRead(GemDailyLimit.storeName(scope));
            if (byArray == null || byArray.length < 12) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            int n2 = dataInputStream.readInt();
            int n3 = dataInputStream.readInt();
            int n4 = dataInputStream.readInt();
            dataInputStream.close();
            if (n2 == 1 && n3 == dayKey) {
                used = n4;
                if (used < 0) {
                    used = 0;
                }
                if (used > 10000) {
                    used = 10000;
                }
            }
        }
        catch (Throwable throwable) {
            used = 0;
        }
    }

    private static void save() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16);
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1);
            dataOutputStream.writeInt(dayKey);
            dataOutputStream.writeInt(used);
            dataOutputStream.flush();
            GemDailyLimit.rmsWrite(GemDailyLimit.storeName(scope), byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void pruneReservations() {
        if (drops.isEmpty()) {
            return;
        }
        try {
            Integer n2;
            Object object;
            if (groundItemIdsField == null || groundQtyField == null) {
                object = Class.forName("a.a.h");
                groundItemIdsField = ((Class)object).getDeclaredField("cv");
                groundQtyField = ((Class)object).getDeclaredField("cw");
                groundItemIdsField.setAccessible(true);
                groundQtyField.setAccessible(true);
            }
            object = (int[])groundItemIdsField.get(null);
            int[] nArray = (int[])groundQtyField.get(null);
            Vector<Integer> vector = new Vector<Integer>();
            Enumeration enumeration = drops.keys();
            while (enumeration.hasMoreElements()) {
                Integer n3 = (Integer)enumeration.nextElement();
                n2 = (Integer)drops.get(n3);
                int n4 = n3;
                if (n4 >= 0 && n4 < ((Object)object).length && object[n4] == 77 && nArray[n4] == n2) continue;
                vector.addElement(n3);
            }
            for (int i = 0; i < vector.size(); ++i) {
                n2 = (Integer)vector.elementAt(i);
                Integer n5 = (Integer)drops.remove(n2);
                if (n5 == null) continue;
                reserved -= n5.intValue();
            }
            if (reserved < 0) {
                reserved = 0;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static synchronized void ensure() {
        String string = GemDailyLimit.currentScope();
        int n2 = GemDailyLimit.serverDayKey();
        if (!string.equals(scope)) {
            scope = string;
            dayKey = n2;
            used = 0;
            reserved = 0;
            drops.clear();
            GemDailyLimit.load();
        }
        if (dayKey != n2) {
            dayKey = n2;
            used = 0;
            reserved = 0;
            drops.clear();
            GemDailyLimit.save();
        }
        GemDailyLimit.pruneReservations();
        if (used < 0) {
            used = 0;
        }
        if (used > 10000) {
            used = 10000;
        }
        if (reserved < 0) {
            reserved = 0;
        }
    }

    public static synchronized boolean rollDrop(int n2, int n3) {
        GemDailyLimit.ensure();
        if (used + reserved >= 10000) {
            return false;
        }
        try {
            if (rollMethod == null) {
                Class<?> clazz = Class.forName("a.a.w");
                rollMethod = clazz.getMethod("rollDrop", Integer.TYPE, Integer.TYPE);
            }
            return (Boolean)rollMethod.invoke(null, new Integer(n2), new Integer(n3));
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized int qty() {
        GemDailyLimit.ensure();
        int n2 = 10000 - used - reserved;
        if (n2 <= 0) {
            return 0;
        }
        int n3 = GemDropPolicy.qty();
        if (n3 <= 0) {
            return 0;
        }
        return n3 > n2 ? n2 : n3;
    }

    public static synchronized int createMobGemDrop(m m2, int n2, int n3) {
        GemDailyLimit.ensure();
        if (m2 == null || n2 != 77 || n3 <= 0 || used + reserved >= 10000) {
            return -1;
        }
        int n4 = 10000 - used - reserved;
        if (n3 > n4) {
            n3 = n4;
        }
        if (n3 <= 0) {
            return -1;
        }
        try {
            int n5;
            if (createDropMethod == null) {
                Class<?> clazz = Class.forName("a.a.h");
                if (mobClass == null) {
                    mobClass = Class.forName("a.m");
                }
                createDropMethod = clazz.getMethod("a", mobClass, Integer.TYPE, Integer.TYPE);
            }
            if ((n5 = ((Integer)createDropMethod.invoke(null, m2, new Integer(n2), new Integer(n3))).intValue()) >= 0) {
                Integer n6 = new Integer(n5);
                Integer n7 = (Integer)drops.remove(n6);
                if (n7 != null) {
                    reserved -= n7.intValue();
                }
                drops.put(n6, new Integer(n3));
                reserved += n3;
            }
            return n5;
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    private static synchronized void releaseGroundIndex(int n2) {
        GemDailyLimit.ensure();
        Integer n3 = (Integer)drops.remove(new Integer(n2));
        if (n3 != null && (reserved -= n3.intValue()) < 0) {
            reserved = 0;
        }
    }

    public static void onGroundRemoved(int n2) {
        GemDailyLimit.releaseGroundIndex(n2);
        try {
            Method method = removeMethod;
            if (method == null) {
                Class<?> clazz = Class.forName("a.a.h");
                method = clazz.getDeclaredMethod("an", Integer.TYPE);
                method.setAccessible(true);
                removeMethod = method;
            }
            method.invoke(null, new Integer(n2));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void onGroundPicked(int n2, int n3) {
        Class<Object> clazz;
        try {
            if (pickupBookkeepingMethod == null) {
                clazz = Class.forName("a.a.X");
                pickupBookkeepingMethod = clazz.getMethod("y", Integer.TYPE, Integer.TYPE);
            }
            pickupBookkeepingMethod.invoke(null, new Integer(n2), new Integer(n3));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (n2 != 77 || n3 <= 0) {
            return;
        }
        clazz = GemDailyLimit.class;
        synchronized (GemDailyLimit.class) {
            GemDailyLimit.ensure();
            long l2 = (long)used + (long)n3;
            used = l2 >= 10000L ? 10000 : (int)l2;
            GemDailyLimit.save();
            // ** MonitorExit[var2_2 /* !! */ ] (shouldn't be in output)
            return;
        }
    }

    public static synchronized int usedToday() {
        GemDailyLimit.ensure();
        return used;
    }

    public static synchronized int remainingToday() {
        GemDailyLimit.ensure();
        int n2 = 10000 - used;
        return n2 < 0 ? 0 : n2;
    }

    static {
        drops = new Hashtable();
    }
}


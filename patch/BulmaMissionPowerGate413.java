/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.BrolyMap214;
import patch.KKRBridge;

public final class BulmaMissionPowerGate413 {
    private static final long REQUIRED_POWER = 80000000000L;
    private static final String DENIED = "H\u00e3y luy\u1ec7n t\u1eadp th\u00eam \u0111\u1ec3 \u0111\u1ea1t 80 t\u1ef7 s\u1ee9c m\u1ea1nh";
    private static Method original;
    private static Field missionIndex;
    private static Field missionStage;

    private BulmaMissionPowerGate413() {
    }

    private static int state(Field field, String string) throws Exception {
        if (field == null) {
            field = BrolyMap214.class.getDeclaredField(string);
            field.setAccessible(true);
            if ("missionOptionIndex".equals(string)) {
                missionIndex = field;
            } else {
                missionStage = field;
            }
        }
        return field.getInt(null);
    }

    private static boolean deny(byte[] byArray) {
        if (byArray == null || byArray.length < 3) {
            return false;
        }
        try {
            if (ba.pU != 0) {
                return false;
            }
            int n2 = (byArray[0] & 0xFF) << 8 | byArray[1] & 0xFF;
            if (n2 != 7) {
                return false;
            }
            if (BulmaMissionPowerGate413.state(missionStage, "missionStage") != 0) {
                return false;
            }
            int n3 = BulmaMissionPowerGate413.state(missionIndex, "missionOptionIndex");
            if (n3 < 0 || (byArray[2] & 0xFF) != n3) {
                return false;
            }
        }
        catch (Throwable throwable) {
            return false;
        }
        try {
            Object object;
            Class<?> clazz = Class.forName("a.a.r");
            Object object2 = clazz.getMethod("a", new Class[0]).invoke(null, new Object[0]);
            if (object2 != null && (object = clazz.getField("b").get(object2)) != null && object.getClass().getField("bT").getLong(object) > 80000000000L) {
                return false;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        KKRBridge.msg(DENIED);
        return true;
    }

    public static synchronized boolean handle(byte[] byArray) {
        if (BulmaMissionPowerGate413.deny(byArray)) {
            return true;
        }
        try {
            Method method = original;
            if (method == null) {
                method = BrolyMap214.class.getDeclaredMethod("onNpcSelectPacket$rawR412", byte[].class);
                method.setAccessible(true);
                original = method;
            }
            return (Boolean)method.invoke(null, new Object[]{byArray});
        }
        catch (Throwable throwable) {
            return false;
        }
    }
}


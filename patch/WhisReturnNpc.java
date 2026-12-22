/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.ba;
import a.bv_0;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import patch.BillCerealExitNpc;
import patch.KKRBridge;

public final class WhisReturnNpc {
    private static final int MAP_ID = 211;
    private static final int NPC_ID = 56;
    private static final int NPC_X = 948;
    private static final int NPC_Y = 240;
    private static bv_0 activeNpc;

    private WhisReturnNpc() {
    }

    private static void rename(bv_0 bv_02) {
        if (bv_02 == null) {
            return;
        }
        try {
            Field[] fieldArray = bv_0.class.getFields();
            Object object = null;
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (Modifier.isStatic(field.getModifiers()) || !field.getName().equals("a") || !field.getType().getName().equals("a.o")) continue;
                object = field.get(bv_02);
                break;
            }
            if (object != null) {
                Field field = object.getClass().getField("r");
                field.set(object, "Whis");
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void tick() {
        try {
            if (ba.pU != 211 || am.var_a_O_Y == null) {
                activeNpc = null;
                return;
            }
            if (activeNpc != null && am.var_a_O_Y.contains(activeNpc)) {
                WhisReturnNpc.rename(activeNpc);
                return;
            }
            bv_0 bv_02 = new bv_0(56, 0, 948, 240, 56, 0);
            WhisReturnNpc.rename(bv_02);
            activeNpc = bv_02;
            am.var_a_O_Y.b(bv_02);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static Object decorate(Object object, int n2, int n3) {
        if (n2 != 56 || n3 != 211) {
            return null;
        }
        try {
            Class<?> clazz = Class.forName("a.a.a.C$a");
            Constructor<?> constructor = clazz.getConstructor(String.class, String[].class, int[].class, int[].class);
            return constructor.newInstance("Ng\u01b0\u01a1i mu\u1ed1n tr\u1edf v\u1ec1 \u01b0?", new String[]{"Tr\u1edf v\u1ec1", "\u0110\u00f3ng"}, new int[]{0, 1}, new int[]{0, 0});
        }
        catch (Throwable throwable) {
            return object;
        }
    }

    public static boolean handle(int n2, int n3, int n4) {
        if (n2 == 56 && n3 == 211) {
            if (n4 == 0) {
                KKRBridge.capsuleTravel(154, 480, 336);
            }
            return true;
        }
        return BillCerealExitNpc.handle(n2, n3, n4);
    }
}


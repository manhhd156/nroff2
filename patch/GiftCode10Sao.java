/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.GiftCodeClaimStore;
import patch.GiftPlayerResolver;

public final class GiftCode10Sao {
    private static final String KEY = "giftcode_10sao_2026_v1";
    private static final int DRILL = 2073;
    private static final int GREEN_BOX = 2081;
    private static final int GOLDEN_CRYSTAL = 2082;

    private GiftCode10Sao() {
    }

    public static String redeem() {
        if (GiftCode10Sao.claimed()) {
            return "M\u00e3 10sao ch\u1ec9 \u0111\u01b0\u1ee3c s\u1eed d\u1ee5ng 1 l\u1ea7n.";
        }
        Object object = GiftPlayerResolver.current();
        if (object == null) {
            return "Kh\u00f4ng t\u00ecm th\u1ea5y nh\u00e2n v\u1eadt hi\u1ec7n t\u1ea1i.";
        }
        try {
            int n2 = GiftCode10Sao.requiredSlots(object);
            if (GiftCode10Sao.freeSlots(object) < n2) {
                return "H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y. H\u00e3y ch\u1eeba \u0111\u1ee7 \u00f4 \u0111\u1ec3 nh\u1eadn qu\u00e0.";
            }
            if (!GiftCode10Sao.addStack(object, 2081, 1)) {
                return "Kh\u00f4ng th\u1ec3 th\u00eam H\u1ed9p ng\u1ecdc r\u1ed3ng xanh v\u00e0o h\u00e0nh trang.";
            }
            if (!GiftCode10Sao.addStack(object, 2082, 1)) {
                return "Kh\u00f4ng th\u1ec3 th\u00eam Sao pha l\u00ea \u00e1nh kim v\u00e0o h\u00e0nh trang.";
            }
            if (!GiftCode10Sao.addStack(object, 2073, 1)) {
                return "Kh\u00f4ng th\u1ec3 th\u00eam M\u0169i khoan si\u00eau c\u1ea5p v\u00e0o h\u00e0nh trang.";
            }
            GiftCode10Sao.saveAndRefresh(object);
            GiftCodeClaimStore.a(KEY, new byte[]{1});
            return "Nh\u1eadn m\u00e3 10sao th\u00e0nh c\u00f4ng: 1 H\u1ed9p ng\u1ecdc r\u1ed3ng xanh, 1 Sao pha l\u00ea \u00e1nh kim v\u00e0 1 M\u0169i khoan si\u00eau c\u1ea5p.";
        }
        catch (Throwable throwable) {
            return "Kh\u00f4ng th\u1ec3 nh\u1eadn ph\u1ea7n th\u01b0\u1edfng m\u00e3 10sao.";
        }
    }

    private static boolean claimed() {
        byte[] byArray = GiftCodeClaimStore.a(KEY);
        return byArray != null && byArray.length > 0 && byArray[0] != 0;
    }

    private static Object inventory(Object object) throws Exception {
        Field field = object.getClass().getField("e");
        return field.get(object);
    }

    private static int itemId(Object object) throws Exception {
        return object.getClass().getField("cG").getInt(object);
    }

    private static int itemQty(Object object) throws Exception {
        return object.getClass().getField("xh").getInt(object);
    }

    private static int requiredSlots(Object object) throws Exception {
        int n2 = 0;
        if (!GiftCode10Sao.hasItem(object, 2081)) {
            ++n2;
        }
        if (!GiftCode10Sao.hasItem(object, 2082)) {
            ++n2;
        }
        if (!GiftCode10Sao.hasItem(object, 2073)) {
            ++n2;
        }
        return n2;
    }

    private static boolean hasItem(Object object, int n2) throws Exception {
        Object object2 = GiftCode10Sao.inventory(object);
        if (object2 == null || !object2.getClass().isArray()) {
            return false;
        }
        int n3 = Array.getLength(object2);
        for (int i = 0; i < n3; ++i) {
            Object object3 = Array.get(object2, i);
            if (object3 == null || GiftCode10Sao.itemId(object3) != n2 || GiftCode10Sao.itemQty(object3) <= 0) continue;
            return true;
        }
        return false;
    }

    private static int freeSlots(Object object) throws Exception {
        Object object2 = GiftCode10Sao.inventory(object);
        if (object2 == null || !object2.getClass().isArray()) {
            return 0;
        }
        int n2 = 0;
        int n3 = Array.getLength(object2);
        for (int i = 0; i < n3; ++i) {
            Object object3 = Array.get(object2, i);
            if (object3 != null && GiftCode10Sao.itemId(object3) >= 0 && GiftCode10Sao.itemQty(object3) > 0) continue;
            ++n2;
        }
        return n2;
    }

    private static boolean addStack(Object object, int n2, int n3) throws Exception {
        Class<?> clazz = Class.forName("patch.DH23Chest");
        Method[] methodArray = clazz.getMethods();
        for (int i = 0; i < methodArray.length; ++i) {
            Method method = methodArray[i];
            if (!"addStack".equals(method.getName()) || method.getParameterTypes().length != 3) continue;
            Object object2 = method.invoke(null, object, new Integer(n2), new Integer(n3));
            return object2 instanceof Boolean && (Boolean)object2 != false;
        }
        return false;
    }

    private static void saveAndRefresh(Object object) throws Exception {
        Class<?> clazz = Class.forName("patch.DH23Chest");
        Method[] methodArray = clazz.getMethods();
        for (int i = 0; i < methodArray.length; ++i) {
            Method method = methodArray[i];
            if (!"saveAndRefresh".equals(method.getName()) || method.getParameterTypes().length != 1) continue;
            method.invoke(null, object);
            return;
        }
        throw new Exception("refresh method missing");
    }
}


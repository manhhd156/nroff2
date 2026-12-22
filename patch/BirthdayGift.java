/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import patch.GiftCodeClaimStore;
import patch.GiftPlayerResolver;
import patch.PlayerScope;

public final class BirthdayGift {
    private static final String CODE = "birthday";
    private static final String CLAIM_BASE = "giftcode_birthday_drabura_2026_v1";
    private static final int ITEM_ID = 1205;

    private BirthdayGift() {
    }

    public static String redeemIfBirthday(String string) {
        String string2;
        String string3 = string2 = string == null ? "" : string.trim().toLowerCase();
        if (!CODE.equals(string2)) {
            return null;
        }
        Object object = GiftPlayerResolver.current();
        if (object == null) {
            return "Kh\u00f4ng t\u00ecm th\u1ea5y nh\u00e2n v\u1eadt hi\u1ec7n t\u1ea1i.";
        }
        if (BirthdayGift.claimed()) {
            return "M\u00e3 birthday ch\u1ec9 \u0111\u01b0\u1ee3c s\u1eed d\u1ee5ng 1 l\u1ea7n.";
        }
        try {
            Object object2 = object.getClass().getField("e").get(object);
            int n2 = BirthdayGift.emptySlot(object2);
            if (n2 < 0) {
                return "H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y. H\u00e3y ch\u1eeba \u00edt nh\u1ea5t 1 \u00f4 \u0111\u1ec3 nh\u1eadn Drabura Frost.";
            }
            Class<?> clazz = Class.forName("a.a.w");
            Method method = clazz.getMethod("b", Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            Object object3 = method.invoke(null, 1205, 1, -1, 0);
            if (object3 == null) {
                return "Kh\u00f4ng th\u1ec3 t\u1ea1o c\u1ea3i trang Drabura Frost.";
            }
            Method method2 = clazz.getMethod("v", Integer.TYPE, Integer.TYPE);
            method2.invoke(object3, 236, 50);
            method2.invoke(object3, 95, 10);
            method2.invoke(object3, 96, 10);
            method2.invoke(object3, 93, 3);
            Array.set(object2, n2, object3);
            BirthdayGift.nativeSaveAndRefresh(object);
            BirthdayGift.markClaimed();
            return "Nh\u1eadn m\u00e3 birthday th\u00e0nh c\u00f4ng: Drabura Frost (+50% May m\u1eafn, h\u00fat 10% HP/KI, h\u1ea1n s\u1eed d\u1ee5ng 3 ng\u00e0y).";
        }
        catch (Throwable throwable) {
            return "Kh\u00f4ng th\u1ec3 th\u00eam Drabura Frost v\u00e0o h\u00e0nh trang.";
        }
    }

    private static int emptySlot(Object object) {
        try {
            if (object == null || !object.getClass().isArray()) {
                return -1;
            }
            int n2 = Array.getLength(object);
            for (int i = 0; i < n2; ++i) {
                Object object2 = Array.get(object, i);
                if (object2 == null) {
                    return i;
                }
                Field field = object2.getClass().getField("cG");
                Field field2 = object2.getClass().getField("xh");
                if (field.getInt(object2) >= 0 && field2.getInt(object2) > 0) continue;
                return i;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return -1;
    }

    private static String key() {
        try {
            return PlayerScope.key(CLAIM_BASE);
        }
        catch (Throwable throwable) {
            return CLAIM_BASE;
        }
    }

    private static boolean claimed() {
        try {
            byte[] byArray = GiftCodeClaimStore.a(BirthdayGift.key());
            return byArray != null && byArray.length > 0 && byArray[0] == 1;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void markClaimed() {
        try {
            GiftCodeClaimStore.a(BirthdayGift.key(), new byte[]{1});
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void nativeSaveAndRefresh(Object object) {
        Object object2;
        GenericDeclaration genericDeclaration;
        Class<?> clazz;
        try {
            clazz = Class.forName("a.a.H");
            genericDeclaration = Class.forName("a.a.x");
            object2 = ((Class)genericDeclaration).getMethod("b", clazz, Boolean.TYPE);
            ((Method)object2).invoke(null, object, Boolean.TRUE);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            clazz = Class.forName("a.a.r");
            genericDeclaration = clazz.getMethod("a", new Class[0]);
            object2 = ((Method)genericDeclaration).invoke(null, new Object[0]);
            if (object2 != null) {
                clazz.getMethod("fL", new Class[0]).invoke(object2, new Object[0]);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


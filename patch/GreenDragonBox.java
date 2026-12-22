/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.e_0;
import a.a.r_0;
import a.a.w_0;
import a.a.x;
import a.aE;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import patch.GreenDragonItems;

public final class GreenDragonBox
implements aE {
    private static final int BOX_ID = 2081;
    private static final GreenDragonBox INSTANCE = new GreenDragonBox();
    private static H owner;
    private static w_0 box;

    private GreenDragonBox() {
    }

    public static boolean use(H h, w_0 w_02) {
        if (w_02 == null || w_02.cG != 2081) {
            return false;
        }
        if (h == null || w_02.xh <= 0) {
            return true;
        }
        owner = h;
        box = w_02;
        GreenDragonBox.openMenu();
        return true;
    }

    private static void openMenu() {
        try {
            Object object;
            Class<?> clazz = Class.forName("a.O");
            Constructor<?> constructor = clazz.getConstructor(String.class);
            Object obj = constructor.newInstance("H\u1ed9p ng\u1ecdc r\u1ed3ng xanh");
            Class<?> clazz2 = Class.forName("a.aE");
            Class<?> clazz3 = Class.forName("a.bL");
            Constructor<?> constructor2 = clazz3.getConstructor(String.class, clazz2, Integer.TYPE, Object.class);
            Method method = clazz.getMethod("b", Object.class);
            for (int i = 1; i <= 7; ++i) {
                object = constructor2.newInstance(i + " sao", INSTANCE, i, null);
                method.invoke(obj, object);
            }
            Object obj2 = constructor2.newInstance("\u0110\u00f3ng", INSTANCE, 8, null);
            method.invoke(obj, obj2);
            object = GreenDragonBox.menuManager();
            if (object != null) {
                Method method2 = object.getClass().getMethod("a", clazz);
                method2.invoke(object, obj);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            e_0.B("Kh\u00f4ng th\u1ec3 m\u1edf h\u1ed9p l\u00fac n\u00e0y");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Object menuManager() {
        try {
            Class<?> clazz = Class.forName("a.ai");
            Field[] fieldArray = clazz.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!"a".equals(field.getName()) || !"a.aD".equals(field.getType().getName()) || !Modifier.isStatic(field.getModifiers())) continue;
                field.setAccessible(true);
                Object object = field.get(null);
                if (object == null) continue;
                return object;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    @Override
    public void a(int n2, Object object) {
        if (n2 == 8) {
            GreenDragonBox.closeMenu();
            owner = null;
            box = null;
            return;
        }
        if (n2 < 1 || n2 > 7) {
            return;
        }
        GreenDragonBox.choose(n2);
    }

    private static void choose(int n2) {
        w_0 w_02;
        H h = owner;
        w_0 w_03 = box;
        if (h == null || h.e == null || w_03 == null || w_03.cG != 2081 || w_03.xh <= 0) {
            GreenDragonBox.closeMenu();
            return;
        }
        int n3 = GreenDragonBox.indexOf(h, w_03);
        if (n3 < 0) {
            GreenDragonBox.closeMenu();
            return;
        }
        int n4 = 2073 + n2;
        try {
            w_02 = w_0.b(n4, 1, -1, 0);
            if (w_02 == null) {
                e_0.B("Kh\u00f4ng th\u1ec3 t\u1ea1o v\u1eadt ph\u1ea9m");
                return;
            }
            GreenDragonItems.ensureItemOptions(w_02);
        }
        catch (Throwable throwable) {
            try {
                e_0.B("Kh\u00f4ng th\u1ec3 t\u1ea1o v\u1eadt ph\u1ea9m");
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
            return;
        }
        if (w_03.xh <= 1) {
            h.e[n3] = w_02;
        } else {
            int n5 = GreenDragonBox.findEmpty(h);
            if (n5 < 0) {
                try {
                    e_0.B("H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y");
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                return;
            }
            h.e[n5] = w_02;
            --w_03.xh;
        }
        try {
            x.b(h, true);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            r_0.a().fL();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        GreenDragonBox.closeMenu();
        try {
            e_0.B("\u0110\u00e3 nh\u1eadn ng\u1ecdc r\u1ed3ng xanh " + n2 + " sao");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        owner = null;
        box = null;
    }

    private static int indexOf(H h, w_0 w_02) {
        if (h == null || h.e == null || w_02 == null) {
            return -1;
        }
        for (int i = 0; i < h.e.length; ++i) {
            if (h.e[i] != w_02) continue;
            return i;
        }
        return -1;
    }

    private static boolean empty(w_0 w_02) {
        return w_02 == null || w_02.cG < 0 || w_02.xh <= 0;
    }

    private static int findEmpty(H h) {
        if (h == null || h.e == null) {
            return -1;
        }
        for (int i = 0; i < h.e.length; ++i) {
            if (!GreenDragonBox.empty(h.e[i])) continue;
            return i;
        }
        return -1;
    }

    private static void closeMenu() {
        try {
            Class<?> clazz = Class.forName("a.ai");
            Method method = clazz.getMethod("cy", new Class[0]);
            method.invoke(null, new Object[0]);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}


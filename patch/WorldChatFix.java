/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import patch.KKRBridge;

public final class WorldChatFix {
    private WorldChatFix() {
    }

    private static Field fieldByType(Class clazz, String string, boolean bl2) throws Exception {
        Field[] fieldArray = clazz.getDeclaredFields();
        for (int i = 0; i < fieldArray.length; ++i) {
            if (!fieldArray[i].getType().getName().equals(string) || Modifier.isStatic(fieldArray[i].getModifiers()) != bl2) continue;
            fieldArray[i].setAccessible(true);
            return fieldArray[i];
        }
        throw new NoSuchFieldException(string);
    }

    private static Field fieldByNameType(Class clazz, String string, String string2) throws Exception {
        Field[] fieldArray = clazz.getDeclaredFields();
        for (int i = 0; i < fieldArray.length; ++i) {
            if (!fieldArray[i].getName().equals(string) || !fieldArray[i].getType().getName().equals(string2)) continue;
            fieldArray[i].setAccessible(true);
            return fieldArray[i];
        }
        throw new NoSuchFieldException(new StringBuilder().append(string).append(":").append(string2).toString());
    }

    private static Object staticValue(Class clazz, String string, String string2) throws Exception {
        return WorldChatFix.fieldByNameType(clazz, string, string2).get(null);
    }

    private static int staticInt(Class clazz, String string) throws Exception {
        return WorldChatFix.fieldByNameType(clazz, string, "int").getInt(null);
    }

    private static boolean staticBoolean(Class clazz, String string) throws Exception {
        return WorldChatFix.fieldByNameType(clazz, string, "boolean").getBoolean(null);
    }

    public static void open() {
        try {
            AccessibleObject accessibleObject;
            GenericDeclaration genericDeclaration;
            Object object;
            Object object2;
            GenericDeclaration genericDeclaration2;
            Class<?> clazz = Class.forName("a.ai");
            Field field = WorldChatFix.fieldByNameType(clazz, "a", "a.aa");
            Object object3 = field.get(null);
            if (object3 == null) {
                return;
            }
            Method method = clazz.getDeclaredMethod("cy", new Class[0]);
            method.setAccessible(true);
            method.invoke(null, new Object[0]);
            Object object4 = KKRBridge.player();
            if (KKRBridge.playerGem(object4) < 5) {
                String string = (String)WorldChatFix.staticValue(Class.forName("a.aA"), "fk", "java.lang.String");
                Method method2 = clazz.getDeclaredMethod("f", String.class);
                method2.setAccessible(true);
                method2.invoke(null, string);
                return;
            }
            Class<?> clazz2 = Class.forName("a.aa");
            Field field2 = WorldChatFix.fieldByNameType(clazz2, "b", "a.bw");
            Object object5 = field2.get(object3);
            Class<?> clazz3 = Class.forName("a.bw");
            if (object5 == null) {
                genericDeclaration2 = clazz3.getDeclaredConstructor(new Class[0]);
                ((Constructor)genericDeclaration2).setAccessible(true);
                object5 = ((Constructor)genericDeclaration2).newInstance(new Object[0]);
                field2.set(object3, object5);
                object2 = WorldChatFix.fieldByNameType(clazz3, "p", "a.bj");
                object = ((Field)object2).get(object5);
                genericDeclaration = Class.forName("a.bj");
                accessibleObject = WorldChatFix.fieldByNameType(genericDeclaration, "qy", "int");
                Field field3 = WorldChatFix.fieldByNameType(genericDeclaration, "qA", "int");
                ((Field)accessibleObject).setInt(object, WorldChatFix.staticInt(clazz, "ka") - 35 - field3.getInt(object));
                Method method3 = clazz3.getDeclaredMethod("eT", new Class[0]);
                method3.setAccessible(true);
                method3.invoke(object5, new Object[0]);
                Field field4 = WorldChatFix.fieldByNameType(clazz3, "a", "a.bc");
                field4.set(object5, object3);
            }
            genericDeclaration2 = Class.forName("a.aA");
            WorldChatFix.fieldByNameType(clazz3, "hA", "java.lang.String").set(object5, WorldChatFix.staticValue((Class)genericDeclaration2, "fl", "java.lang.String"));
            object2 = WorldChatFix.fieldByNameType(clazz3, "p", "a.bj").get(object5);
            object = Class.forName("a.bj");
            WorldChatFix.fieldByNameType(object, "hv", "java.lang.String").set(object2, WorldChatFix.staticValue((Class)genericDeclaration2, "cq", "java.lang.String"));
            WorldChatFix.fieldByNameType(clazz3, "hz", "java.lang.String").set(object5, "");
            WorldChatFix.fieldByNameType(clazz3, "fO", "boolean").setBoolean(object5, true);
            genericDeclaration = ((Class)object).getDeclaredMethod("ag", Integer.TYPE);
            ((Method)genericDeclaration).setAccessible(true);
            ((Method)genericDeclaration).invoke(object2, new Integer(0));
            if (WorldChatFix.staticBoolean(clazz, "cj")) {
                accessibleObject = ((Class)object).getDeclaredMethod("eE", new Class[0]);
                ((Method)accessibleObject).setAccessible(true);
                ((Method)accessibleObject).invoke(object2, new Object[0]);
            }
        }
        catch (Throwable throwable) {
            KKRBridge.msg("Kh\u00f4ng th\u1ec3 m\u1edf chat th\u1ebf gi\u1edbi");
        }
    }
}


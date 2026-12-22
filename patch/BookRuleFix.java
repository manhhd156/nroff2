/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class BookRuleFix {
    private BookRuleFix() {
    }

    public static int bookId(Object object) throws Exception {
        Field field = object.getClass().getField("aX");
        int n2 = field.getByte(object) & 0xFF;
        return 1044 + 250 * n2 - 83 * n2 * n2;
    }

    public static Object chargeAndClear(Object object, Object object2) throws Exception {
        Field field = object.getClass().getField("bS");
        field.setLong(object, field.getLong(object) - 30000000L);
        Method method = object2.getClass().getMethod("clear", new Class[0]);
        method.invoke(object2, new Object[0]);
        return object;
    }
}


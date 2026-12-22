/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class CollectionAuraCompat {
    private static boolean allLoaded;
    private static Class auraClass;
    private static Class imageClass;
    private static Method imageCreate;

    private CollectionAuraCompat() {
    }

    public static Method[] getMainPlayerMethods(Class clazz) {
        try {
            Method[] methodArray = clazz.getDeclaredMethods();
            return methodArray != null ? methodArray : new Method[]{};
        }
        catch (Throwable throwable) {
            return new Method[0];
        }
    }

    private static Object createImage(String string) {
        try {
            if (imageClass == null) {
                imageClass = Class.forName("javax.microedition.lcdui.Image");
            }
            if (imageCreate == null) {
                imageCreate = imageClass.getDeclaredMethod("createImage", String.class);
                imageCreate.setAccessible(true);
            }
            return imageCreate.invoke(null, string);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static boolean loadIfMissing(String string, String string2) {
        try {
            Field field = auraClass.getDeclaredField(string);
            field.setAccessible(true);
            if (field.get(null) != null) {
                return true;
            }
            Object object = CollectionAuraCompat.createImage(string2);
            if (object != null) {
                field.set(null, object);
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    public static void ensureImages() {
        if (allLoaded) {
            return;
        }
        try {
            if (auraClass == null) {
                auraClass = Class.forName("patch.CaptainCollectionAura");
            }
            boolean bl2 = true;
            bl2 &= CollectionAuraCompat.loadIfMissing("captainBack", "/x1/collection_aura/aura_0_0.png");
            bl2 &= CollectionAuraCompat.loadIfMissing("captainFoot", "/x1/collection_aura/aura_0_1.png");
            bl2 &= CollectionAuraCompat.loadIfMissing("porungaBack", "/x1/collection_aura/aura_1_0.png");
            bl2 &= CollectionAuraCompat.loadIfMissing("oozaruLv1Back", "/x1/collection_aura/aura_2_0.png");
            bl2 &= CollectionAuraCompat.loadIfMissing("oozaruLv2Back", "/x1/collection_aura/aura_2_1.png");
            bl2 &= CollectionAuraCompat.loadIfMissing("oozaruLv2Foot", "/x1/collection_aura/aura_2_2.png");
            bl2 &= CollectionAuraCompat.loadIfMissing("oozaruLv3Back", "/x1/collection_aura/aura_2_3.png");
            allLoaded = bl2 &= CollectionAuraCompat.loadIfMissing("oozaruLv3Foot", "/x1/collection_aura/aura_2_4.png");
        }
        catch (Throwable throwable) {
            allLoaded = false;
        }
    }
}


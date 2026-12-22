/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import patch.TournamentSkillFilter;

public final class TierCupNativeVariety {
    private static final int[][] STANDARD = new int[][]{{950, 951, 952}, {31, 157, 158}, {30, 157, 158}, {27, 147, 148}, {64, 71, 72}, {32, 67, 68}, {32, 10, 11}};
    private static final int[][] COSTUME = new int[][]{{1627, 1628, 1629}, {553, 551, 552}, {906, 904, 905}, {903, 904, 905}, {1285, 1286, 1287}, {876, 877, 878}, {1422, 1423, 1424}, {946, 947, 948}};
    private static final int[][] EARTH = new int[][]{{0, 7, 1000, 150}, {1, 7, 2000, 180}, {6, 7, 30000, 0}, {20, 7, 30000, 120}, {22, 7, 30000, 0}, {19, 7, 30000, 0}, {9, 7, 10000, 175}, {10, 7, 30000, 240}};
    private static final int[][] NAMEK = new int[][]{{2, 7, 1000, 150}, {3, 7, 2000, 180}, {7, 7, 30000, 0}, {11, 7, 5000, 210}, {12, 7, 30000, 0}, {19, 7, 30000, 0}, {17, 7, 5000, 190}, {26, 9, 30000, 0}};
    private static final int[][] SAIYAN = new int[][]{{4, 7, 1000, 150}, {5, 7, 2000, 185}, {8, 7, 30000, 0}, {13, 7, 30000, 0}, {23, 7, 30000, 0}, {19, 7, 30000, 0}, {21, 7, 10000, 0}, {25, 9, 5000, 200}};
    private static final int[][] NATIVE_CD = new int[64][16];

    private TierCupNativeVariety() {
    }

    private static int[] parts(int n2) {
        if (n2 <= 1) {
            return STANDARD[0];
        }
        if (n2 % 3 == 0) {
            return COSTUME[(n2 / 3 - 1) % COSTUME.length];
        }
        return STANDARD[(n2 - 1) % STANDARD.length];
    }

    public static int head(int n2) {
        return TierCupNativeVariety.parts(n2)[0];
    }

    public static int body(int n2) {
        return TierCupNativeVariety.parts(n2)[1];
    }

    public static int leg(int n2) {
        return TierCupNativeVariety.parts(n2)[2];
    }

    public static int planet(int n2) {
        int[] nArray = TierCupNativeVariety.parts(n2 < 1 ? 1 : n2);
        return TierCupNativeVariety.planetForParts(nArray[0], nArray[1], nArray[2]);
    }

    public static int planetForParts(int n2, int n3, int n4) {
        if (n2 == 9 || n2 == 29 || n2 == 32 || n2 == 1285) {
            return 1;
        }
        if (n2 == 6 || n2 == 27 || n2 == 28 || n2 == 903 || n2 == 906) {
            return 2;
        }
        if (n3 == 67 && n4 == 68 || n3 == 10 && n4 == 11) {
            return 1;
        }
        if (n3 == 147 && n4 == 148) {
            return 2;
        }
        return 0;
    }

    public static int[][] skills(int n2) {
        int n3 = TierCupNativeVariety.planet(n2 < 1 ? 1 : n2);
        return TierCupNativeVariety.buildSkillsForPlanet(n3, n2 > 50 ? 3 : 8);
    }

    public static int[][] skillsForTierProfile(int n2) {
        int n3 = n2 <= 1 ? 0 : (n2 == 2 ? 1 : 2);
        return TierCupNativeVariety.buildSkillsForPlanet(n3, 8);
    }

    public static int[][] skillsForPlanet(int n2) {
        return TierCupNativeVariety.buildSkillsForPlanet(n2, 8);
    }

    private static int[][] buildSkillsForPlanet(int n2, int n3) {
        int[][] nArray;
        int[][] nArray2 = n2 == 1 ? NAMEK : (nArray = n2 == 2 ? SAIYAN : EARTH);
        if (n3 > nArray.length) {
            n3 = nArray.length;
        }
        int[][] nArray3 = new int[n3][4];
        for (int i = 0; i < n3; ++i) {
            int[] nArray4 = nArray[i];
            nArray3[i][0] = nArray4[0];
            nArray3[i][1] = nArray4[1];
            nArray3[i][2] = TierCupNativeVariety.nativeCooldown(nArray4[0], nArray4[1], nArray4[2]);
            nArray3[i][3] = nArray4[3];
        }
        return TournamentSkillFilter.filter(nArray3);
    }

    public static int range(int n2) {
        if (n2 == 20) {
            return 400;
        }
        if (n2 == 1 || n2 == 3 || n2 == 5 || n2 == 6 || n2 == 10 || n2 == 11 || n2 == 17 || n2 == 22 || n2 == 23 || n2 == 25 || n2 == 26) {
            return 300;
        }
        if (n2 == 19 || n2 == 12 || n2 == 13 || n2 == 8 || n2 == 21 || n2 == 7) {
            return 140;
        }
        return 70;
    }

    private static int nativeCooldown(int n2, int n3, int n4) {
        int n5;
        if (n2 >= 0 && n2 < NATIVE_CD.length && n3 >= 0 && n3 < NATIVE_CD[n2].length && (n5 = NATIVE_CD[n2][n3]) > 0) {
            return n5;
        }
        n5 = TierCupNativeVariety.lookupNativeCooldown(n2, n3);
        if (n5 > 0) {
            if (n2 >= 0 && n2 < NATIVE_CD.length && n3 >= 0 && n3 < NATIVE_CD[n2].length) {
                TierCupNativeVariety.NATIVE_CD[n2][n3] = n5;
            }
            return n5;
        }
        return n4;
    }

    private static int lookupNativeCooldown(int n2, int n3) {
        try {
            Object object = TierCupNativeVariety.findStaticArray("a.am", "a.bH");
            if (object == null) {
                return -1;
            }
            int n4 = Array.getLength(object);
            for (int i = 0; i < n4; ++i) {
                Object object2;
                Object object3 = Array.get(object, i);
                if (object3 == null || (object2 = TierCupNativeVariety.getArrayField(object3, "a.W")) == null) continue;
                int n5 = Array.getLength(object2);
                for (int j = 0; j < n5; ++j) {
                    Field field;
                    Object object4 = Array.get(object2, j);
                    if (object4 == null || (field = TierCupNativeVariety.findField(object4.getClass(), "K", Byte.TYPE)) == null) continue;
                    field.setAccessible(true);
                    if ((field.getByte(object4) & 0xFF) != n2) continue;
                    Object object5 = TierCupNativeVariety.getArrayField(object4, "a.aK");
                    return TierCupNativeVariety.cooldownFromLevels(object5, n3);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return -1;
    }

    private static int cooldownFromLevels(Object object, int n2) throws Exception {
        int n3;
        if (object == null) {
            return -1;
        }
        int n4 = Array.getLength(object);
        if (n4 <= 0) {
            return -1;
        }
        int n5 = n3 = n2 <= 0 ? 0 : n2 - 1;
        if (n3 >= n4) {
            n3 = n4 - 1;
        }
        for (int i = 0; i < n4; ++i) {
            int n6;
            int n7;
            int n8 = n3 - i;
            if (n8 >= 0 && (n7 = TierCupNativeVariety.cooldownOf(Array.get(object, n8))) > 0) {
                return n7;
            }
            n7 = n3 + i;
            if (i == 0 || n7 >= n4 || (n6 = TierCupNativeVariety.cooldownOf(Array.get(object, n7))) <= 0) continue;
            return n6;
        }
        return -1;
    }

    private static int cooldownOf(Object object) throws Exception {
        if (object == null) {
            return -1;
        }
        Field field = TierCupNativeVariety.findField(object.getClass(), "oh", Integer.TYPE);
        if (field == null) {
            return -1;
        }
        field.setAccessible(true);
        return field.getInt(object);
    }

    private static Object findStaticArray(String string, String string2) throws Exception {
        Field[] fieldArray;
        ClassLoader classLoader = TierCupNativeVariety.class.getClassLoader();
        Class<?> clazz = Class.forName(string, false, classLoader);
        for (Field field : fieldArray = clazz.getDeclaredFields()) {
            Class<?> clazz2 = field.getType();
            if (!Modifier.isStatic(field.getModifiers()) || !clazz2.isArray() || clazz2.getComponentType() == null || !string2.equals(clazz2.getComponentType().getName())) continue;
            field.setAccessible(true);
            Object object = field.get(null);
            if (object == null) continue;
            return object;
        }
        return null;
    }

    private static Object getArrayField(Object object, String string) throws Exception {
        if (object == null) {
            return null;
        }
        for (Field field : object.getClass().getDeclaredFields()) {
            Class<?> clazz = field.getType();
            if (!clazz.isArray() || clazz.getComponentType() == null || !string.equals(clazz.getComponentType().getName())) continue;
            field.setAccessible(true);
            return field.get(object);
        }
        return null;
    }

    private static Field findField(Class<?> clazz, String string, Class<?> clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }
}


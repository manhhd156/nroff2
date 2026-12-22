/*
 * Decompiled with CFR 0.152.
 */
package a.a.a;

import a.a.a.Z;
import a.a.a.ab;
import a.a.a.d_0;
import patch.KarinStoryQuest;
import patch.LegendQuest;
import patch.PlantInvasionQuest;

/*
 * Renamed from a.a.a.Y
 */
public final class y_0 {
    private y_0() {
    }

    public static String[] f(int n2) {
        if (n2 >= 8 && n2 <= 11) {
            return KarinStoryQuest.main(n2);
        }
        if (n2 == 30) {
            return PlantInvasionQuest.main();
        }
        if (n2 == 29) {
            return LegendQuest.main();
        }
        return d_0.a(Z.u, n2);
    }

    public static String[][] a(int n2) {
        if (n2 >= 8 && n2 <= 11) {
            return KarinStoryQuest.steps(n2);
        }
        if (n2 == 30) {
            return PlantInvasionQuest.steps();
        }
        if (n2 == 29) {
            return LegendQuest.steps();
        }
        String[][] stringArray = ab.u;
        int n3 = 0;
        int n4 = 0;
        while (n4 < stringArray.length) {
            if (d_0.b(stringArray[n4][0], -1) == n2) {
                ++n3;
            }
            ++n4;
        }
        String[][] stringArray2 = new String[n3][];
        int n5 = 0;
        int n6 = 0;
        while (n6 < stringArray.length) {
            if (d_0.b(stringArray[n6][0], -1) == n2) {
                stringArray2[n5++] = stringArray[n6];
            }
            ++n6;
        }
        return stringArray2;
    }
}


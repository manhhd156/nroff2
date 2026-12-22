/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.a.c_0;

public final class BillDiscipleChallengeMenu {
    private BillDiscipleChallengeMenu() {
    }

    public static c_0.a extend(c_0.a a2, int n2, int n3) {
        a2 = BillDiscipleChallengeMenu.appendBill(a2, n2, n3);
        if (n2 == 56 && n3 == 154) {
            a2 = BillDiscipleChallengeMenu.append(a2, "Ch\u1ebf t\u1ea1o\nThi\u00ean S\u1ee9", 11, 520);
            a2 = BillDiscipleChallengeMenu.append(a2, "Th\u00e1ch \u0111\u1ea5u\n\u0111\u1ec7 t\u1eed", 5, 0);
        }
        return a2;
    }

    private static c_0.a appendBill(c_0.a a2, int n2, int n3) {
        if (n2 != 55 || n3 != 154) {
            return a2;
        }
        return BillDiscipleChallengeMenu.append(a2, "Th\u00e1ch \u0111\u1ea5u\n\u0110\u1ec7 t\u1eed", 5, 0);
    }

    private static c_0.a append(c_0.a a2, String string, int n2, int n3) {
        if (a2 == null || a2.aH == null || a2.df == null || a2.dg == null) {
            return a2;
        }
        int n4 = a2.aH.length;
        if (a2.df.length != n4 || a2.dg.length != n4) {
            return a2;
        }
        String[] stringArray = new String[n4 + 1];
        int[] nArray = new int[n4 + 1];
        int[] nArray2 = new int[n4 + 1];
        System.arraycopy(a2.aH, 0, stringArray, 0, n4);
        System.arraycopy(a2.df, 0, nArray, 0, n4);
        System.arraycopy(a2.dg, 0, nArray2, 0, n4);
        stringArray[n4] = string;
        nArray[n4] = n2;
        nArray2[n4] = n3;
        return new c_0.a(a2.hY, stringArray, nArray, nArray2);
    }
}


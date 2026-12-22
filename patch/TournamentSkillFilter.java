/*
 * Decompiled with CFR 0.152.
 */
package patch;

public final class TournamentSkillFilter {
    private TournamentSkillFilter() {
    }

    public static int[][] filter(int[][] nArray) {
        if (nArray == null || nArray.length == 0) {
            return nArray;
        }
        int n2 = 0;
        for (int i = 0; i < nArray.length; ++i) {
            int[] nArray2 = nArray[i];
            if (nArray2 != null && nArray2.length != 0 && TournamentSkillFilter.blocked(nArray2[0])) continue;
            ++n2;
        }
        if (n2 == nArray.length) {
            return nArray;
        }
        int[][] nArrayArray = new int[n2][];
        int n3 = 0;
        for (int i = 0; i < nArray.length; ++i) {
            int[] nArray3 = nArray[i];
            if (nArray3 != null && nArray3.length != 0 && TournamentSkillFilter.blocked(nArray3[0])) continue;
            nArrayArray[n3++] = nArray3;
        }
        return nArrayArray;
    }

    private static boolean blocked(int n2) {
        return n2 == 12 || n2 == 13 || n2 == 22 || n2 == 23;
    }
}


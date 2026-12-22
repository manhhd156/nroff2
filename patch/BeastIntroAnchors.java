/*
 * Decompiled with CFR 0.152.
 */
package patch;

public final class BeastIntroAnchors {
    private static final int[][] X = new int[][]{new int[0], new int[0], new int[0], new int[0], new int[0], {53, 80}, {83, 83, 83}, {54, 55, 37, 47}, {54, 55, 37, 47}, new int[0], new int[0], new int[0], new int[0]};
    private static final int[][] Y = new int[][]{new int[0], new int[0], new int[0], new int[0], new int[0], {118, 134}, {167, 167, 167}, {85, 87, 92, 91}, {85, 87, 92, 91}, new int[0], new int[0], new int[0], new int[0]};

    private BeastIntroAnchors() {
    }

    public static int x(int n2, int n3) {
        return X[n2][n3];
    }

    public static int y(int n2, int n3) {
        return Y[n2][n3];
    }
}


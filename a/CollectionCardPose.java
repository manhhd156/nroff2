/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.I;

public final class CollectionCardPose {
    private CollectionCardPose() {
    }

    public static int frame(I i) {
        if (i == null || i.Y == null || i.Y.length == 0) {
            return 0;
        }
        int n2 = i.fu;
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 >= i.Y.length) {
            n2 %= i.Y.length;
        }
        return i.Y[n2] == 1 ? 1 : 0;
    }
}


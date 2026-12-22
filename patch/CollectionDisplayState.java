/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.I;
import patch.CollectionFragmentSystem;
import patch.CollectionSessionStore;

public final class CollectionDisplayState {
    private CollectionDisplayState() {
    }

    public static void applyCard(I i, int n2) {
        CollectionFragmentSystem.applyCard(i, n2);
        if (i == null || n2 < 0 || n2 >= 21) {
            return;
        }
        byte[] byArray = CollectionSessionStore.read("collection_progress_v2_display");
        byte[] byArray2 = CollectionSessionStore.read("col1_display");
        if (byArray == null || byArray.length != 48 || byArray[4] != 1 || (byArray[5] & 0xFF) != 21 || byArray2 == null || byArray2.length != 170 || (byArray2[0] & 0xFF) != 3 || (byArray2[1] & 0xFF) != 21) {
            return;
        }
        int n3 = 6 + n2 * 2;
        int n4 = (byArray[n3] & 0xFF) << 8 | byArray[n3 + 1] & 0xFF;
        if (n4 > 300) {
            n4 = 300;
        }
        int n5 = n4 >= 300 ? 3 : n4 / 100;
        int n6 = n4 >= 300 ? 100 : n4 % 100;
        int n7 = 2 + n2 * 8;
        int n8 = (byArray2[n7] & 0xFF) << 8 | byArray2[n7 + 1] & 0xFF;
        if (n8 != n2 + 1) {
            return;
        }
        i.H = (byte)n5;
        i.I = (byte)(n5 > 0 && byArray2[n7 + 3] != 0 ? 1 : 0);
        i.a((byte)n6, (byte)100);
        if (n2 == 18) {
            i.ft = n5 >= 3 ? 14249 : (n5 >= 2 ? 14248 : 14247);
        }
    }
}


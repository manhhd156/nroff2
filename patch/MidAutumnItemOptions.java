/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.w_0;
import patch.MidAutumnOptionSafe;

public final class MidAutumnItemOptions {
    private MidAutumnItemOptions() {
    }

    private static void add(w_0 w_02, int n2, int n3) {
        MidAutumnOptionSafe.ensure(w_02, n2, n3);
    }

    public static void mid$options(w_0 w_02) {
        if (w_02 == null) {
            return;
        }
        switch (w_02.cG) {
            case 1308: {
                MidAutumnItemOptions.add(w_02, 147, 15);
                MidAutumnItemOptions.add(w_02, 267, 10);
                MidAutumnItemOptions.add(w_02, 9, 20);
                break;
            }
            case 1306: {
                MidAutumnItemOptions.add(w_02, 147, 5);
                MidAutumnItemOptions.add(w_02, 266, 30);
                MidAutumnItemOptions.add(w_02, 9, 20);
                break;
            }
            case 1307: {
                MidAutumnItemOptions.add(w_02, 147, 10);
                MidAutumnItemOptions.add(w_02, 192, 10);
                MidAutumnItemOptions.add(w_02, 266, 50);
                MidAutumnItemOptions.add(w_02, 9, 20);
                break;
            }
            case 465: {
                MidAutumnItemOptions.add(w_02, 147, 10);
                MidAutumnItemOptions.add(w_02, 192, 10);
                MidAutumnItemOptions.add(w_02, 9, 60);
                break;
            }
            case 466: {
                MidAutumnItemOptions.add(w_02, 147, 15);
                MidAutumnItemOptions.add(w_02, 192, 15);
                MidAutumnItemOptions.add(w_02, 9, 90);
                break;
            }
            case 472: {
                MidAutumnItemOptions.add(w_02, 147, 20);
                MidAutumnItemOptions.add(w_02, 192, 20);
                MidAutumnItemOptions.add(w_02, 9, 120);
                break;
            }
            case 473: {
                MidAutumnItemOptions.add(w_02, 147, 25);
                MidAutumnItemOptions.add(w_02, 192, 25);
                MidAutumnItemOptions.add(w_02, 9, 150);
                break;
            }
            case 1313: {
                MidAutumnItemOptions.add(w_02, 77, 20);
                MidAutumnItemOptions.add(w_02, 103, 20);
                MidAutumnItemOptions.add(w_02, 9, 20);
                break;
            }
            case 1316: {
                MidAutumnItemOptions.add(w_02, 268, 0);
                break;
            }
        }
    }
}


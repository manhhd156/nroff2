/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.H;
import a.ab;

public final class MidAutumnPreview {
    private MidAutumnPreview() {
    }

    private static H opt(int n2, int n3) {
        return new H(n2, n3);
    }

    public static void configure(ab ab2, int n2) {
        if (ab2 == null) {
            return;
        }
        switch (n2) {
            case 1308: {
                ab2.b = new H[]{MidAutumnPreview.opt(147, 15), MidAutumnPreview.opt(267, 10), MidAutumnPreview.opt(9, 20)};
                return;
            }
            case 1306: {
                ab2.b = new H[]{MidAutumnPreview.opt(147, 5), MidAutumnPreview.opt(266, 30), MidAutumnPreview.opt(9, 20)};
                return;
            }
            case 1307: {
                ab2.b = new H[]{MidAutumnPreview.opt(147, 10), MidAutumnPreview.opt(192, 10), MidAutumnPreview.opt(266, 50), MidAutumnPreview.opt(9, 20)};
                return;
            }
            case 465: {
                ab2.b = new H[]{MidAutumnPreview.opt(147, 10), MidAutumnPreview.opt(192, 10), MidAutumnPreview.opt(9, 60)};
                return;
            }
            case 466: {
                ab2.b = new H[]{MidAutumnPreview.opt(147, 15), MidAutumnPreview.opt(192, 15), MidAutumnPreview.opt(9, 90)};
                return;
            }
            case 472: {
                ab2.b = new H[]{MidAutumnPreview.opt(147, 20), MidAutumnPreview.opt(192, 20), MidAutumnPreview.opt(9, 120)};
                return;
            }
            case 473: {
                ab2.b = new H[]{MidAutumnPreview.opt(147, 25), MidAutumnPreview.opt(192, 25), MidAutumnPreview.opt(9, 150)};
                return;
            }
            case 1313: {
                ab2.b = new H[]{MidAutumnPreview.opt(77, 20), MidAutumnPreview.opt(103, 20), MidAutumnPreview.opt(9, 20)};
                return;
            }
            case 1316: {
                ab2.b = new H[]{MidAutumnPreview.opt(268, 0)};
                return;
            }
        }
    }
}


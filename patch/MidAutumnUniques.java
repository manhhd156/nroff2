/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.H;
import a.ab;
import patch.MidAutumnPreview;

public final class MidAutumnUniques {
    private MidAutumnUniques() {
    }

    private static H opt(int n2, int n3) {
        return new H(n2, n3);
    }

    public static void configure(ab ab2, int n2) {
        MidAutumnPreview.configure(ab2, n2);
        if (ab2 == null) {
            return;
        }
        if (n2 == 1317) {
            ab2.b = new H[]{MidAutumnUniques.opt(269, 0)};
        } else if (n2 == 1701) {
            ab2.b = new H[]{MidAutumnUniques.opt(270, 0)};
        } else if (n2 == 463) {
            ab2.b = new H[]{MidAutumnUniques.opt(116, 0), MidAutumnUniques.opt(115, 0), MidAutumnUniques.opt(114, 25)};
        } else if (n2 == 464) {
            ab2.b = new H[]{MidAutumnUniques.opt(50, 24), MidAutumnUniques.opt(117, 15), MidAutumnUniques.opt(114, 25), MidAutumnUniques.opt(77, 24)};
        } else if (n2 == 1041 || n2 == 1042) {
            ab2.b = MidAutumnUniques.rabbitPinkOptions();
        } else if (n2 == 1043) {
            ab2.b = new H[]{MidAutumnUniques.opt(50, 23), MidAutumnUniques.opt(77, 27), MidAutumnUniques.opt(103, 21), MidAutumnUniques.opt(271, 5), MidAutumnUniques.opt(94, 15), MidAutumnUniques.opt(97, 10)};
        } else if (n2 == 1684) {
            ab2.b = new H[]{MidAutumnUniques.opt(88, 45), MidAutumnUniques.opt(19, 15), MidAutumnUniques.opt(114, 15), MidAutumnUniques.opt(236, 30), MidAutumnUniques.opt(80, 5), MidAutumnUniques.opt(81, 5)};
        } else if (n2 == 1698) {
            ab2.b = new H[]{MidAutumnUniques.opt(88, 40), MidAutumnUniques.opt(100, 20), MidAutumnUniques.opt(236, 30), MidAutumnUniques.opt(95, 10), MidAutumnUniques.opt(96, 10), MidAutumnUniques.opt(19, 10)};
        } else if (n2 == 1700) {
            ab2.b = new H[]{MidAutumnUniques.opt(50, 23), MidAutumnUniques.opt(77, 21), MidAutumnUniques.opt(103, 21), MidAutumnUniques.opt(117, 13), MidAutumnUniques.opt(14, 15)};
        }
    }

    private static H[] rabbitPinkOptions() {
        return new H[]{MidAutumnUniques.opt(50, 25), MidAutumnUniques.opt(77, 23), MidAutumnUniques.opt(103, 22), MidAutumnUniques.opt(94, 18), MidAutumnUniques.opt(114, 20), MidAutumnUniques.opt(108, 12), MidAutumnUniques.opt(196, 2)};
    }
}


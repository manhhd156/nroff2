/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.a.c_0;
import patch.BhmShopCompact;
import patch.DH23;

public final class MYUU {
    private MYUU() {
    }

    public static c_0.a menuRoute(int n2, int n3, H h) {
        if (n2 == 83) {
            String string = "N\u0103m 740, ta t\u00ecm th\u1ea5y c\u00e1c k\u00ed sinh tr\u00f9ng c\u1ee7a King Tuffle,\nsau \u0111\u00f3 ta \u0111\u00e3 nghi\u00ean c\u1ee9u v\u00e0 ch\u1ebf t\u1ea1o ra k\u00ed sinh tr\u00f9ng Baby.\nBaby c\u00f3 kh\u1ea3 n\u0103ng b\u00e1m v\u00e0o c\u01a1 th\u1ec3 ng\u01b0\u1eddi kh\u00e1c,\nki\u1ec3m so\u00e1t s\u1ee9c m\u1ea1nh c\u1ee7a h\u1ecd v\u00e0 l\u00e0m vi\u1ec7c theo \u00fd c\u1ee7a ta.\nTuy nhi\u00ean ta \u0111\u00e3 m\u1ea5t ki\u1ec3m so\u00e1t n\u00f3 ho\u00e0n to\u00e0n...\nNg\u01b0\u01a1i c\u00f3 th\u1ec3 gi\u00fap ta ch\u1ebf ng\u1ef1 n\u00f3 kh\u00f4ng?";
            return (c_0.a)BhmShopCompact.appendHatMitBookMenu(new c_0.a(string, new String[]{"\u0110\u1ed3ng \u00fd", "T\u1eeb ch\u1ed1i"}, new int[]{4, 0}, new int[]{166, 0}), n2, n3);
        }
        return (c_0.a)BhmShopCompact.appendHatMitBookMenu(DH23.menuRoute(n2, n3, h), n2, n3);
    }
}


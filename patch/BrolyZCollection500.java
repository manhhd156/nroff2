/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.H;
import a.I;
import a.O;
import a.aq_0;
import a.c_0;
import a.p;
import a.q_0;
import javax.microedition.lcdui.Image;
import patch.BrolyZCard505;
import patch.CollectionFragmentSystem;
import patch.CollectionSpecialRenderer;

public final class BrolyZCollection500 {
    public static final int CARD_ID = 25;
    private static final int ICON_SENTINEL = -30215;
    private static Image icon;
    private static boolean iconAttempted;
    private static final Image[] IDLE;
    private static final boolean[] IDLE_ATTEMPTED;
    private static final Image[] BEAST_IDLE;
    private static final boolean[] BEAST_IDLE_ATTEMPTED;
    private static final Image[] EGO_IDLE;
    private static final boolean[] EGO_IDLE_ATTEMPTED;

    private BrolyZCollection500() {
    }

    public static void publish(p p2, O o, int n2, int n3) {
        if (p2 == null) {
            return;
        }
        if (o != null && I.a(o, 25) == null) {
            try {
                I i = new I();
                i.fr = 25;
                i.fs = 25;
                i.ft = -30215;
                i.z = "Broly Z";
                i.A = "Broly Z - Si\u00eau Saiyan Huy\u1ec1n Tho\u1ea1i tr\u00ean T\u00e2n H\u00e0nh Tinh Vegeta.\nGi\u00e1p N\u0103ng L\u01b0\u1ee3ng: Khi HP d\u01b0\u1edbi 40%, gi\u1ea3m 10% s\u00e1t th\u01b0\u01a1ng trong 6 gi\u00e2y; h\u1ed3i chi\u00eau 10 gi\u00e2y.";
                i.D = (byte)5;
                i.E = 0;
                i.F = 0;
                i.H = 0;
                i.I = 0;
                i.a = new H[0];
                c_0 c_02 = new c_0();
                c_02.aB = 291;
                c_02.aD = 292;
                c_02.aC = 293;
                c_02.aE = -1;
                i.G = 1;
                i.k = c_02;
                i.aG();
                CollectionFragmentSystem.applyCard(i, 24);
                BrolyZCard505.configure(i);
                i.aG();
                o.b(i);
                ++n3;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        p2.a(o, n2, n3);
    }

    private static Image getIcon() {
        if (!iconAttempted) {
            iconAttempted = true;
            try {
                icon = Image.createImage((String)"/brolyz215/collection/icon.png");
            }
            catch (Throwable throwable) {
                icon = null;
            }
        }
        return icon;
    }

    public static void drawSlot(q_0 q_02, int n2, int n3, int n4, int n5, int n6) {
        if (n2 == -30215) {
            try {
                Image image = BrolyZCollection500.getIcon();
                if (q_02 != null && q_02.a != null && image != null) {
                    q_02.a.drawImage(image, n3, n4, 3);
                    return;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            aq_0.b(q_02, 291, n3, n4, n5, n6);
            return;
        }
        aq_0.b(q_02, n2, n3, n4, n5, n6);
    }

    public static boolean drawCard(I i, q_0 q_02, int n2, int n3) {
        if (i == null) {
            return CollectionSpecialRenderer.draw(i, q_02, n2, n3);
        }
        int n4 = i.fr;
        if (n4 != 25 && n4 != 21 && n4 != 22) {
            return CollectionSpecialRenderer.draw(i, q_02, n2, n3);
        }
        if (q_02 == null || q_02.a == null) {
            return false;
        }
        try {
            Image image;
            if (n4 == 21) {
                int n5 = (int)(System.currentTimeMillis() / 140L % (long)BEAST_IDLE.length);
                if (!BEAST_IDLE_ATTEMPTED[n5]) {
                    BrolyZCollection500.BEAST_IDLE_ATTEMPTED[n5] = true;
                    BrolyZCollection500.BEAST_IDLE[n5] = Image.createImage((String)("/x1/beast_intro/idle/Parado/frame_00" + n5 + ".png"));
                }
                image = BEAST_IDLE[n5];
            } else if (n4 == 22) {
                int n6 = (int)(System.currentTimeMillis() / 190L % (long)EGO_IDLE.length);
                if (!EGO_IDLE_ATTEMPTED[n6]) {
                    BrolyZCollection500.EGO_IDLE_ATTEMPTED[n6] = true;
                    BrolyZCollection500.EGO_IDLE[n6] = Image.createImage((String)("/x1/ego_intro/idle/Parado_0" + n6 + ".png"));
                }
                image = EGO_IDLE[n6];
            } else {
                int n7 = (int)(System.currentTimeMillis() / 190L % (long)IDLE.length);
                if (!IDLE_ATTEMPTED[n7]) {
                    BrolyZCollection500.IDLE_ATTEMPTED[n7] = true;
                    BrolyZCollection500.IDLE[n7] = Image.createImage((String)("/brolyz215/player/Parado/frame_00" + n7 + ".png"));
                }
                image = IDLE[n7];
            }
            if (image == null) {
                return false;
            }
            q_02.a.drawImage(image, n2, n3 - 5, 33);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    static {
        IDLE = new Image[4];
        IDLE_ATTEMPTED = new boolean[4];
        BEAST_IDLE = new Image[8];
        BEAST_IDLE_ATTEMPTED = new boolean[8];
        EGO_IDLE = new Image[4];
        EGO_IDLE_ATTEMPTED = new boolean[4];
    }
}


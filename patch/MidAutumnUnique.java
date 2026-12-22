/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.e_0;
import a.a.w_0;
import a.a.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import patch.MidAutumnBasket;
import patch.MidAutumnOptionSafe;

public final class MidAutumnUnique {
    private static final int UNIQUE_BASKET_ID = 1317;
    private static final int ROSE_SCYTHE_ID = 1702;
    private static final int[] NORMAL_POOL = new int[]{467, 468, 469, 470, 471, 800, 801, 802, 804, 1047};
    private static final Random RNG = new Random();

    private MidAutumnUnique() {
    }

    public static boolean use(Object object, Object object2) {
        if (!(object2 instanceof w_0)) {
            return MidAutumnBasket.use(object, object2);
        }
        w_0 w_02 = (w_0)object2;
        if (w_02.cG != 1317) {
            return MidAutumnBasket.use(object, object2);
        }
        if (!(object instanceof H)) {
            return true;
        }
        H h = (H)object;
        if (w_02.xh <= 0) {
            return true;
        }
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (int i = 0; i < NORMAL_POOL.length; ++i) {
            arrayList.add(NORMAL_POOL[i]);
        }
        Collections.shuffle(arrayList, RNG);
        int[] nArray = new int[3];
        int n2 = 0;
        if (RNG.nextInt(100) < 5) {
            nArray[n2++] = 1702;
        }
        int n3 = 0;
        while (n2 < 3 && n3 < arrayList.size()) {
            nArray[n2++] = (Integer)arrayList.get(n3++);
        }
        int n4 = MidAutumnUnique.freeSlots(h) + (w_02.xh == 1 ? 1 : 0);
        if (n4 < 3) {
            e_0.B("H\u00e0nh trang kh\u00f4ng \u0111\u1ee7 3 \u00f4 tr\u1ed1ng \u0111\u1ec3 nh\u1eadn trang b\u1ecb");
            return true;
        }
        if (w_02.xh <= 1) {
            w_02.clear();
        } else {
            --w_02.xh;
        }
        StringBuffer stringBuffer = new StringBuffer("B\u1ea1n nh\u1eadn \u0111\u01b0\u1ee3c:");
        for (int i = 0; i < 3; ++i) {
            w_0 w_03 = MidAutumnUnique.makeReward(nArray[i]);
            if (!MidAutumnUnique.insert(h, w_03)) {
                e_0.B("Kh\u00f4ng th\u1ec3 th\u00eam trang b\u1ecb v\u00e0o h\u00e0nh trang");
                x.b(h, false);
                return true;
            }
            if (i > 0) {
                stringBuffer.append(",");
            }
            stringBuffer.append(MidAutumnUnique.name(nArray[i]));
        }
        x.b(h, false);
        e_0.B(stringBuffer.toString());
        return true;
    }

    private static w_0 makeReward(int n2) {
        w_0 w_02 = w_0.b(n2, 1, -1, 0);
        switch (n2) {
            case 467: {
                MidAutumnOptionSafe.upsert(w_02, 77, 20);
                break;
            }
            case 468: {
                MidAutumnOptionSafe.upsert(w_02, 103, 20);
                break;
            }
            case 469: {
                MidAutumnOptionSafe.upsert(w_02, 147, 10);
                break;
            }
            case 470: {
                MidAutumnOptionSafe.upsert(w_02, 101, 10);
                break;
            }
            case 471: {
                MidAutumnOptionSafe.upsert(w_02, 94, 10);
                break;
            }
            case 800: {
                MidAutumnOptionSafe.upsert(w_02, 103, 23);
                break;
            }
            case 801: {
                MidAutumnOptionSafe.upsert(w_02, 94, 13);
                break;
            }
            case 802: {
                MidAutumnOptionSafe.upsert(w_02, 147, 13);
                break;
            }
            case 804: {
                MidAutumnOptionSafe.upsert(w_02, 77, 23);
                break;
            }
            case 1047: {
                MidAutumnOptionSafe.upsert(w_02, 147, 12);
                MidAutumnOptionSafe.upsert(w_02, 77, 12);
                MidAutumnOptionSafe.upsert(w_02, 103, 12);
                break;
            }
            case 1702: {
                MidAutumnOptionSafe.upsert(w_02, 147, 20);
                MidAutumnOptionSafe.upsert(w_02, 77, 20);
                MidAutumnOptionSafe.upsert(w_02, 103, 20);
                MidAutumnOptionSafe.upsert(w_02, 14, 20);
                MidAutumnOptionSafe.upsert(w_02, 5, 20);
                MidAutumnOptionSafe.upsert(w_02, 97, 20);
                MidAutumnOptionSafe.removeAll(w_02, 192);
                break;
            }
        }
        MidAutumnOptionSafe.dedupeAll(w_02);
        return w_02;
    }

    private static int freeSlots(H h) {
        if (h == null || h.e == null) {
            return 0;
        }
        int n2 = 0;
        for (int i = 0; i < h.e.length; ++i) {
            w_0 w_02 = h.e[i];
            if (w_02 != null && !w_02.av()) continue;
            ++n2;
        }
        return n2;
    }

    private static boolean insert(H h, w_0 w_02) {
        if (h == null || h.e == null || w_02 == null) {
            return false;
        }
        for (int i = 0; i < h.e.length; ++i) {
            w_0 w_03 = h.e[i];
            if (w_03 != null && !w_03.av()) continue;
            h.e[i] = w_02;
            return true;
        }
        return false;
    }

    private static String name(int n2) {
        switch (n2) {
            case 467: {
                return "L\u1ed3ng \u0111\u00e8n \u00d4ng Sao";
            }
            case 468: {
                return "L\u1ed3ng \u0111\u00e8n C\u00e1 ch\u00e9p";
            }
            case 469: {
                return "L\u1ed3ng \u0111\u00e8n K\u00e9o Qu\u00e2n";
            }
            case 470: {
                return "L\u1ed3ng \u0111\u00e8n \u00d4ng tr\u0103ng";
            }
            case 471: {
                return "L\u1ed3ng \u0111\u00e8n H\u1ed9i An";
            }
            case 800: {
                return "L\u1ed3ng \u0111\u00e8n C\u1ed5 Vy";
            }
            case 801: {
                return "L\u1ed3ng \u0111\u00e8n Con t\u00e0u";
            }
            case 802: {
                return "L\u1ed3ng \u0111\u00e8n Con g\u00e0";
            }
            case 804: {
                return "L\u1ed3ng \u0111\u00e8n \u0110\u00f4r\u00eamon";
            }
            case 1047: {
                return "L\u1ed3ng \u0111\u00e8n l\u1edbn";
            }
            case 1702: {
                return "L\u01b0\u1ee1i h\u00e1i h\u1ed3ng";
            }
        }
        return "V\u1eadt ph\u1ea9m #" + n2;
    }
}


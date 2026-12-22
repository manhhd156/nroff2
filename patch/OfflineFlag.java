/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.av_0;
import a.c_0;
import a.j_0;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import patch.SwitchCooldown;

public final class OfflineFlag {
    private static final short[] ITEM_IDS = new short[]{363, 364, 365, 366, 367, 368, 369, 370, 371, 519, 520, 747, 960, 961};
    private static final short[] IMAGE_IDS = new short[]{2761, 2330, 2323, 2327, 2326, 2324, 2329, 2328, 2331, 4386, 4385, 2325, 9066, 9065};

    private OfflineFlag() {
    }

    private static int selfId() {
        return c_0.a_c_0_a().var_int_y;
    }

    private static int imageForFlag(byte by2) {
        byte by3 = by2;
        if (by3 < 0 || by3 >= IMAGE_IDS.length) {
            return -1;
        }
        return IMAGE_IDS[by3];
    }

    public static long applyExpBonus(long l2) {
        int n2;
        if (l2 <= 0L) {
            return l2;
        }
        int n3 = 0;
        try {
            c_0 c_02 = c_0.a_c_0_a();
            if (c_02 != null) {
                n3 = c_02.var_byte_g;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        int n4 = n3 == 8 ? 10 : (n2 = n3 > 0 && n3 < ITEM_IDS.length ? 5 : 0);
        if (n2 == 0) {
            return l2;
        }
        long l3 = l2 / 100L * (long)n2 + l2 % 100L * (long)n2 / 100L;
        if (l3 > 0L && l2 > Long.MAX_VALUE - l3) {
            return Long.MAX_VALUE;
        }
        return l2 + l3;
    }

    public static boolean handlePvpHit(int n2, long l2, boolean bl2, int n3) {
        try {
            long l3;
            boolean bl3;
            c_0 c_02 = c_0.a_c_0_a();
            c_0 c_03 = am.a_c_0_a(n2);
            if (c_02 == null || c_03 == null || c_03 == c_02) {
                return false;
            }
            if (c_03.var_int_y <= 0) {
                return false;
            }
            boolean bl4 = false;
            try {
                c_0 c_04 = c_0.a_c_0_b();
                bl4 = c_03 == c_04;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            byte by2 = c_02.var_byte_g;
            byte by3 = c_03.var_byte_g;
            if (bl4) {
                bl3 = by2 == 13 && by3 == 13;
            } else {
                boolean bl5 = bl3 = by2 > 0 && by3 > 0 && (by2 != by3 || by2 == 13 && by3 == 13);
            }
            if (!bl3) {
                return true;
            }
            long l4 = l2;
            if (l4 < 1L) {
                l4 = 1L;
            }
            if ((l3 = c_03.var_long_c) <= 0L) {
                return true;
            }
            if (l4 > l3) {
                l4 = l3;
            }
            c_03.a(l4, 0L, bl2, bl2);
            return true;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return false;
        }
    }

    private static void applyLocal(byte by2) {
        c_0 c_02;
        int n2 = by2 == 0 ? -1 : OfflineFlag.imageForFlag(by2);
        try {
            c_02 = c_0.a_c_0_a();
            if (c_02 != null) {
                c_02.var_byte_g = by2;
                c_02.var_int_ap = n2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            c_02 = c_0.a_c_0_b();
            if (c_02 != null) {
                c_02.var_byte_g = by2;
                c_02.var_int_ap = n2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void handle(byte by2, byte by3) {
        block11: {
            if (!SwitchCooldown.canFlagCommand(by2, by3, OfflineFlag.currentFlag())) {
                return;
            }
            try {
                byte by4;
                if (by2 == 0) {
                    for (int i = 1; i < IMAGE_IDS.length; ++i) {
                        OfflineFlag.sendImage((byte)i);
                    }
                    OfflineFlag.sendList();
                    return;
                }
                if (by2 == 1) {
                    byte by5 = by3;
                    if (by5 < 0 || by5 >= ITEM_IDS.length) {
                        return;
                    }
                    byte by6 = by5;
                    if (by6 != 0) {
                        OfflineFlag.sendImage(by6);
                    }
                    OfflineFlag.sendSelected(by6);
                    OfflineFlag.applyLocal(by6);
                    SwitchCooldown.markFlagChanged();
                    return;
                }
                if (by2 != 2 || (by4 = by3) <= 0 || by4 >= IMAGE_IDS.length) break block11;
                OfflineFlag.sendImage(by3);
                try {
                    c_0 c_02 = c_0.a_c_0_a();
                    if (c_02 != null && c_02.var_byte_g == by3) {
                        OfflineFlag.applyLocal(by3);
                    }
                }
                catch (Throwable throwable) {}
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }

    private static void sendList() throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(160);
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(ITEM_IDS.length);
        for (int i = 0; i < ITEM_IDS.length; ++i) {
            dataOutputStream.writeShort(ITEM_IDS[i]);
            dataOutputStream.writeByte(1);
            if (i == 0) {
                dataOutputStream.writeByte(73);
                dataOutputStream.writeShort(0);
                continue;
            }
            dataOutputStream.writeByte(88);
            dataOutputStream.writeShort(i == 8 ? 10 : 5);
        }
        dataOutputStream.flush();
        OfflineFlag.dispatch(byteArrayOutputStream.toByteArray());
    }

    private static void sendSelected(byte by2) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8);
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeByte(1);
        dataOutputStream.writeInt(OfflineFlag.selfId());
        dataOutputStream.writeByte(by2);
        dataOutputStream.flush();
        OfflineFlag.dispatch(byteArrayOutputStream.toByteArray());
    }

    private static void sendImage(byte by2) throws Exception {
        int n2 = OfflineFlag.imageForFlag(by2);
        if (n2 <= 0) {
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(5);
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeByte(2);
        dataOutputStream.writeByte(by2);
        dataOutputStream.writeShort(n2);
        dataOutputStream.flush();
        OfflineFlag.dispatch(byteArrayOutputStream.toByteArray());
    }

    private static void dispatch(byte[] byArray) {
        j_0.b(new av_0(-103, byArray));
    }

    private static byte currentFlag() {
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null) {
            return 0;
        }
        return c_02.var_byte_g;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.d_0;
import a.a.e_0;
import a.a.h_0;
import a.a.r_0;
import a.a.w_0;
import a.ba;
import a.c_0;
import a.x_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import patch.PlayerScope;
import patch.ServerGameClock;

public final class PT {
    private static boolean active;
    private static long deadline;
    private static long cooldownUntil;
    private static boolean rewardPending;

    private PT() {
    }

    private static H player() {
        return r_0.a().var_a_a_H_b;
    }

    private static boolean empty(w_0 w_02) {
        if (w_02 == null) {
            return true;
        }
        return w_02.av();
    }

    private static boolean canReceive(H h) {
        if (h != null && h.e != null) {
            for (int i = 0; i < h.e.length; ++i) {
                w_0 w_02 = h.e[i];
                if (PT.empty(w_02)) {
                    return true;
                }
                if (w_02.cG != 638 || w_02.xh <= 0) continue;
                return true;
            }
        }
        return false;
    }

    private static boolean addCommeson(H h) {
        if (h != null && h.e != null) {
            int n2;
            for (n2 = 0; n2 < h.e.length; ++n2) {
                w_0 w_02 = h.e[n2];
                if (PT.empty(w_02) || w_02.cG != 638 || w_02.xh <= 0) continue;
                ++w_02.xh;
                return true;
            }
            for (n2 = 0; n2 < h.e.length; ++n2) {
                if (!PT.empty(h.e[n2])) continue;
                h.e[n2] = w_0.b(638, 1, -1, 0);
                return true;
            }
        }
        return false;
    }

    public static void showGuide() {
        PT.scopeSync();
        PT.loadCooldown();
        if (cooldownUntil > ServerGameClock.nowMillis()) {
            PT.showCooldownRemaining();
            return;
        }
        e_0.B("B\u1ea3n sao d\u00f9ng HP t\u1ed1i \u0111a, s\u1ee9c \u0111\u00e1nh v\u00e0 ngo\u1ea1i h\u00ecnh hi\u1ec7n t\u1ea1i c\u1ee7a b\u1ea1n. B\u1ea1n c\u00f3 5 ph\u00fat \u0111\u1ec3 h\u1ea1 n\u00f3. Khi th\u1eafng, B\u00ecnh ch\u1ee9a Commeson s\u1ebd r\u01a1i xu\u1ed1ng \u0111\u1ea5t t\u1ea1i v\u1ecb tr\u00ed b\u1ea3n sao. Sau khi nh\u1eb7t b\u00ecnh, th\u1eddi gian ch\u1edd 5 gi\u1edd m\u1edbi b\u1eaft \u0111\u1ea7u.");
    }

    public static boolean startChallenge() {
        PT.scopeSync();
        PT.loadCooldown();
        if (PT.player() == null) {
            return false;
        }
        if (ba.pU != 140) {
            e_0.B("H\u00e3y g\u1eb7p Potage t\u1ea1i Hang \u0111\u1ed9ng Potaufeu.");
            return false;
        }
        if (active) {
            e_0.B("Th\u1eed th\u00e1ch Potage \u0111ang di\u1ec5n ra.");
            return false;
        }
        if (rewardPending) {
            e_0.B("B\u00ecnh ch\u1ee9a Commeson \u0111ang \u1edf tr\u00ean m\u1eb7t \u0111\u1ea5t. H\u00e3y nh\u1eb7t b\u00ecnh tr\u01b0\u1edbc khi th\u00e1ch \u0111\u1ea5u l\u1ea1i.");
            return false;
        }
        long l2 = ServerGameClock.nowMillis();
        if (l2 < cooldownUntil) {
            PT.showCooldownRemaining();
            return false;
        }
        active = true;
        deadline = l2 + 300000L;
        e_0.B("Th\u1eed th\u00e1ch b\u1eaft \u0111\u1ea7u! B\u1ea1n c\u00f3 5 ph\u00fat \u0111\u1ec3 h\u1ea1 b\u1ea3n sao c\u1ee7a ch\u00ednh m\u00ecnh.");
        return true;
    }

    public static void spawnFailed() {
        PT.scopeSync();
        active = false;
        deadline = 0L;
        e_0.B("Kh\u00f4ng th\u1ec3 t\u1ea1o b\u1ea3n sao. H\u00e3y th\u1eed n\u00f3i chuy\u1ec7n l\u1ea1i v\u1edbi Potage.");
    }

    public static boolean isActive() {
        PT.scopeSync();
        return active;
    }

    private static void fail(String string) {
        if (!active) {
            return;
        }
        active = false;
        deadline = 0L;
        d_0.stopPotageClone();
        e_0.B(string);
    }

    public static void tick() {
        PT.scopeSync();
        if (rewardPending && ba.pU != 140) {
            rewardPending = false;
        }
        if (!active) {
            return;
        }
        if (ba.pU != 140) {
            PT.fail("Th\u1eed th\u00e1ch Potage th\u1ea5t b\u1ea1i v\u00ec b\u1ea1n \u0111\u00e3 r\u1eddi khu v\u1ef1c.");
            return;
        }
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null) {
            PT.fail("Th\u1eed th\u00e1ch Potage th\u1ea5t b\u1ea1i v\u00ec nh\u00e2n v\u1eadt kh\u00f4ng c\u00f2n ho\u1ea1t \u0111\u1ed9ng.");
            return;
        }
        if (c_02.var_long_c <= 0L) {
            PT.fail("B\u1ea1n \u0111\u00e3 b\u1ecb \u0111\u00e1nh b\u1ea1i. Th\u1eed th\u00e1ch Potage th\u1ea5t b\u1ea1i.");
            return;
        }
        if (ServerGameClock.nowMillis() >= deadline) {
            PT.fail("\u0110\u00e3 h\u1ebft 5 ph\u00fat. Th\u1eed th\u00e1ch Potage th\u1ea5t b\u1ea1i.");
        }
    }

    public static void onCloneKilled() {
        PT.scopeSync();
        PT.onCloneKilled(null);
    }

    public static void onCloneKilled(c_0 c_02) {
        c_0 clone;
        PT.scopeSync();
        if (!active) {
            return;
        }
        if (ServerGameClock.nowMillis() > deadline) {
            PT.fail("\u0110\u00e3 h\u1ebft 5 ph\u00fat. Th\u1eed th\u00e1ch Potage th\u1ea5t b\u1ea1i.");
            return;
        }
        active = false;
        deadline = 0L;
        int n2 = clone == null ? 120 : clone.var_int_p;
        int n3 = clone == null ? 336 : clone.var_int_q;
        h_0.k(638, 1, n2, n3);
        rewardPending = true;
        e_0.B("B\u1ea1n \u0111\u00e3 \u0111\u00e1nh b\u1ea1i b\u1ea3n sao! B\u00ecnh ch\u1ee9a Commeson \u0111\u00e3 r\u01a1i xu\u1ed1ng \u0111\u1ea5t. Th\u1eddi gian ch\u1edd 5 gi\u1edd ch\u1ec9 b\u1eaft \u0111\u1ea7u sau khi b\u1ea1n nh\u1eb7t b\u00ecnh.");
    }

    public static void onGroundItemPicked(int n2) {
        int itemId;
        PT.scopeSync();
        if (itemId != 638) {
            return;
        }
        rewardPending = false;
        cooldownUntil = ServerGameClock.nowMillis() + 18000000L;
        PT.saveCooldown();
        e_0.B("\u0110\u00e3 nh\u1eb7t B\u00ecnh ch\u1ee9a Commeson. C\u00f3 th\u1ec3 th\u00e1ch \u0111\u1ea5u l\u1ea1i sau 5 gi\u1edd.");
    }

    private static String cooldownKey() {
        return PlayerScope.key("ptcd_v2");
    }

    private static void loadCooldown() {
        byte[] byArray = x_0.byte_arr_a(PT.cooldownKey());
        if (byArray == null) {
            cooldownUntil = 0L;
            return;
        }
        if (byArray.length < 8) {
            cooldownUntil = 0L;
            return;
        }
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
        cooldownUntil = dataInputStream.readLong();
    }

    private static void saveCooldown() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeLong(cooldownUntil);
        dataOutputStream.flush();
        x_0.a(PT.cooldownKey(), byteArrayOutputStream.toByteArray());
    }

    private static void showCooldownRemaining() {
        long l2 = cooldownUntil - ServerGameClock.nowMillis();
        if (l2 <= 0L) {
            e_0.B("B\u1ea1n c\u00f3 th\u1ec3 th\u00e1ch \u0111\u1ea5u Commeson ngay b\u00e2y gi\u1edd.");
            return;
        }
        long l3 = (l2 + 59999L) / 60000L;
        long l4 = l3 / 60L;
        long l5 = l3 % 60L;
        e_0.B("B\u1ea1n c\u00f3 th\u1ec3 th\u00e1ch \u0111\u1ea5u Commeson l\u1ea1i sau " + l4 + " gi\u1edd " + l5 + " ph\u00fat.");
    }

    public static long cooldownRemaining() {
        PT.scopeSync();
        PT.loadCooldown();
        long l2 = cooldownUntil - ServerGameClock.nowMillis();
        if (l2 <= 0L) {
            return 0L;
        }
        return l2;
    }

    private static void scopeSync() {
        if (PlayerScope.changed("potage")) {
            d_0.stopPotageClone();
            active = false;
            deadline = 0L;
            rewardPending = false;
            cooldownUntil = 0L;
            PT.loadCooldown();
        }
    }

    public static synchronized void debugClearTime() {
        PT.scopeSync();
        PT.loadCooldown();
        cooldownUntil = 0L;
        PT.saveCooldown();
    }

    public static long nativeRawDeadline() {
        return deadline;
    }
}


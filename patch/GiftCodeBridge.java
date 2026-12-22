/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.BirthdayGift;
import patch.GiftCodeBirthday;
import patch.GiftCodeRouter;

public final class GiftCodeBridge {
    private GiftCodeBridge() {
    }

    public static String redeem(String string) {
        String string2 = GiftCodeBridge.normalize(string);
        if ("birthday".equals(string2)) {
            boolean bl2;
            String string3 = GiftCodeBirthday.redeem();
            if (string3 == null) {
                string3 = "";
            }
            if (GiftCodeBridge.contains(string3, "h\u1ebft h\u1ea1n") || GiftCodeBridge.contains(string3, "Kh?ng t?m th?y") || GiftCodeBridge.contains(string3, "Kh\u00f4ng t\u00ecm th\u1ea5y") || GiftCodeBridge.contains(string3, "Kh?ng th? c?ng") || GiftCodeBridge.contains(string3, "Kh\u00f4ng th\u1ec3 c\u1ed9ng")) {
                return string3;
            }
            String string4 = BirthdayGift.redeemIfBirthday(string);
            if (string4 == null) {
                return string3;
            }
            boolean bl3 = GiftCodeBridge.contains(string3, "500") && GiftCodeBridge.contains(string3, "50");
            boolean bl4 = GiftCodeBridge.contains(string3, "1 l?n") || GiftCodeBridge.contains(string3, "1 l\u1ea7n");
            boolean bl5 = GiftCodeBridge.contains(string4, "Drabura Frost") && (GiftCodeBridge.contains(string4, "th?nh c?ng") || GiftCodeBridge.contains(string4, "th\u00e0nh c\u00f4ng"));
            boolean bl6 = bl2 = GiftCodeBridge.contains(string4, "1 l?n") || GiftCodeBridge.contains(string4, "1 l\u1ea7n");
            if (bl3 && bl5) {
                return "Nh\u1eadn m\u00e3 birthday th\u00e0nh c\u00f4ng: 500 h\u1ed3ng ng\u1ecdc, 50 tri\u1ec7u v\u00e0ng v\u00e0 Drabura Frost (+50% May m\u1eafn, h\u00fat 10% HP/KI, h\u1ea1n s\u1eed d\u1ee5ng 3 ng\u00e0y).";
            }
            if (bl4 && bl5) {
                return "\u0110\u00e3 b\u1ed5 sung Drabura Frost cho m\u00e3 birthday: +50% May m\u1eafn, h\u00fat 10% HP/KI, h\u1ea1n s\u1eed d\u1ee5ng 3 ng\u00e0y.";
            }
            if (bl3 && bl2) {
                return string3;
            }
            if (bl4 && bl2) {
                return "M\u00e3 birthday ch\u1ec9 \u0111\u01b0\u1ee3c s\u1eed d\u1ee5ng 1 l\u1ea7n.";
            }
            if (!bl5 && !bl2) {
                return string4;
            }
            return string3;
        }
        return GiftCodeRouter.redeem(string);
    }

    private static boolean contains(String string, String string2) {
        return string != null && string2 != null && string.indexOf(string2) >= 0;
    }

    private static String normalize(String string) {
        if (string == null) {
            return "";
        }
        string = string.toLowerCase();
        StringBuffer stringBuffer = new StringBuffer(string.length());
        for (int i = 0; i < string.length(); ++i) {
            char c2 = string.charAt(i);
            if ((c2 < 'a' || c2 > 'z') && (c2 < '0' || c2 > '9')) continue;
            stringBuffer.append(c2);
        }
        return stringBuffer.toString();
    }
}


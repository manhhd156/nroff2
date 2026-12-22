/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.GiftCode10Sao;
import patch.GiftCodeRouteQ;
import patch.GiftCodeCustom;

public final class GiftCodeRouter {
    private GiftCodeRouter() {
    }

    public static String redeem(String string) {
        if (string != null) {
            String trimmed = string.trim().toLowerCase();
            int spaceIdx = trimmed.indexOf(' ');
            String codePart = spaceIdx < 0 ? trimmed : trimmed.substring(0, spaceIdx);
            String codeOnly = GiftCodeRouter.normalize(codePart);
            if ("getitem".equals(codeOnly)) {
                return GiftCodeCustom.redeem(string);
            }
        }
        String string2 = GiftCodeRouter.normalize(string);
        if ("10sao".equals(string2)) {
            return GiftCode10Sao.redeem();
        }
        if (GiftCodeCustom.isValidCode(string2)) {
            return GiftCodeCustom.redeem(string);
        }
        return GiftCodeRouteQ.redeem(string);
    }

    private static String normalize(String string) {
        if (string == null) {
            return "";
        }
        string = string.toLowerCase();
        StringBuffer stringBuffer = new StringBuffer(string.length());
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            if ((c2 < 'a' || c2 > 'z') && (c2 < '0' || c2 > '9')) continue;
            stringBuffer.append(c2);
        }
        return stringBuffer.toString();
    }
}


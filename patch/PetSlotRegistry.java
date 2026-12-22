/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.bK;

public final class PetSlotRegistry {
    private PetSlotRegistry() {
    }

    public static boolean isPetItem(int n2) {
        switch (n2) {
            case 892: 
            case 893: 
            case 908: 
            case 909: 
            case 910: 
            case 916: 
            case 917: 
            case 918: 
            case 919: 
            case 936: 
            case 942: 
            case 943: 
            case 944: 
            case 967: 
            case 1008: 
            case 1039: 
            case 1040: 
            case 1046: 
            case 1107: 
            case 1114: 
            case 1188: 
            case 1202: 
            case 1203: 
            case 1207: 
            case 1224: 
            case 1225: 
            case 1226: 
            case 1243: 
            case 1244: 
            case 1256: 
            case 1318: 
            case 1347: 
            case 1414: 
            case 1435: 
            case 1452: 
            case 1458: 
            case 1482: 
            case 1497: 
            case 1550: 
            case 1551: 
            case 1564: 
            case 1568: 
            case 1573: 
            case 1596: 
            case 1597: 
            case 1611: 
            case 1620: 
            case 1621: 
            case 1622: 
            case 1629: 
            case 1630: 
            case 1631: 
            case 1633: 
            case 1654: 
            case 1668: 
            case 1682: 
            case 1683: 
            case 1686: 
            case 1727: 
            case 1729: 
            case 1750: 
            case 1765: 
            case 1766: 
            case 1767: 
            case 1768: 
            case 1769: 
            case 1770: 
            case 1771: 
            case 1789: {
                return true;
            }
        }
        return false;
    }

    public static int slotFor(bK bK2, int n2) {
        if (bK2 == null) {
            return -1;
        }
        byte by2 = bK2.aK;
        if (by2 >= 0 && by2 <= 5) {
            return by2;
        }
        if (by2 == 32) {
            return 6;
        }
        if (by2 == 27) {
            return PetSlotRegistry.isPetItem(n2) ? 7 : -1;
        }
        if (by2 == 11) {
            return 8;
        }
        if (by2 == 23 || by2 == 24) {
            return 9;
        }
        if (by2 == 25) {
            return 10;
        }
        return -1;
    }

    public static boolean canDiscipleEquip(bK bK2) {
        if (bK2 == null) {
            return false;
        }
        int n2 = bK2.aj & 0xFFFF;
        if (n2 == 570) {
            return true;
        }
        byte by2 = bK2.aK;
        if (by2 >= 0 && by2 < 6) {
            return true;
        }
        if (by2 == 32 || by2 == 35 || by2 == 11 || by2 == 23) {
            return true;
        }
        return by2 == 27 && PetSlotRegistry.isPetItem(n2);
    }
}


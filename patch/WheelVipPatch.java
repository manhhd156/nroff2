/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.H;
import java.util.Random;

public final class WheelVipPatch {
    private static final Random RNG = new Random();
    private static final int[] MATERIAL_POOL = new int[]{220, 221, 222, 223, 224, 441, 442, 443, 444, 445, 446, 447, 188, 189, 190};
    private static final int[] NORMAL_ITEMS = new int[]{1553, 1693, 1632, 1741, 1742, 1743, 1476, 1657, 1667, 1503, 1504, 1744, 1745, 1746, 1587, 1590, 1557};
    private static final int[] VIP_ITEMS = new int[]{1669, 1670, 1675, 1679, 1680, 1751, 1502, 1539, 1531, 1562, 1574, 1577, 1687, 1688, 1689, 1467, 1722, 1681, 1702, 1713, 1735, 1603, 1733, 1734, 1724, 1711, 1550, 1551, 1573, 1631, 1458, 1609, 1613, 1039, 1040, 1046, 1107, 1114, 1188, 1202, 1203, 1207, 1224, 1225, 1226, 1243, 1244, 1256, 1318, 1347, 1414, 1435, 1452, 1482, 1497, 1564, 1568, 1596, 1597, 1611, 1620, 1621, 1622, 1629, 1630, 1633, 1654, 1668, 1682, 1683, 1686, 1712, 1714, 1727, 1729, 1748, 78, 467, 468, 469, 470, 471, 740, 741, 745, 766, 767, 768, 769, 770, 771, 772, 773, 774, 775, 776, 777, 778, 779, 780, 781, 782, 783, 784, 785, 786, 787, 788, 789, 790, 791, 792, 793, 794, 800, 801, 802, 803, 804, 805, 814, 815, 816, 817, 822, 823, 852, 865, 954, 955, 966, 982, 983, 994, 995, 996, 997, 998, 999, 1000, 1001, 1007, 1013, 1021, 1022, 1023, 1024, 1025, 1026, 1027, 1028, 1030, 1031, 1047, 1100, 1108, 1109, 1110, 1111, 1112, 1113, 1128, 1129, 1130, 1137, 1138, 1139, 1140, 1142, 1149, 1158, 1159, 1160, 1161, 1162, 1163, 1164, 1185, 1186, 1197, 1206, 1213, 1223, 1230, 1231, 1254, 1301, 1303, 1344, 1358, 1359, 1360, 1361, 1386, 1456, 1478, 1479, 1515, 1519, 1520, 1572, 1617, 1618, 1619, 1623, 1624, 1626, 1694, 1699, 1706, 1721, 1772, 1773, 1806, 346, 347, 348, 349, 350, 351, 396, 532, 733, 734, 735, 743, 744, 746, 795, 849, 897, 920, 1092, 1131, 1144, 1172, 1252, 1253, 1272, 1273, 1345, 1346, 1363, 1443, 1455, 1465, 1466, 1468, 1477, 1487, 1513, 1534, 1541, 1554, 1555, 1563, 1578, 1625, 1676, 1677, 1678, 1704, 1749, 892, 893, 908, 909, 910, 916, 917, 918, 919, 936, 942, 943, 944, 967, 1008, 1765, 1766, 1767, 1768, 1769, 1770};

    private WheelVipPatch() {
    }

    public static int[] rollOne(int n2) {
        int n3 = RNG.nextInt(100) < 70 ? MATERIAL_POOL[RNG.nextInt(MATERIAL_POOL.length)] : (n2 == 1 ? NORMAL_ITEMS[RNG.nextInt(NORMAL_ITEMS.length)] : VIP_ITEMS[RNG.nextInt(VIP_ITEMS.length)]);
        return new int[]{n3, 1};
    }

    public static boolean isWheelItem(int n2) {
        int n3;
        for (n3 = 0; n3 < NORMAL_ITEMS.length; ++n3) {
            if (NORMAL_ITEMS[n3] != n2) continue;
            return true;
        }
        for (n3 = 0; n3 < VIP_ITEMS.length; ++n3) {
            if (VIP_ITEMS[n3] != n2) continue;
            return true;
        }
        return false;
    }

    public static int rollPct() {
        int n2 = RNG.nextInt(100);
        if (n2 < 70) {
            return 5 + RNG.nextInt(6);
        }
        if (n2 < 85) {
            return 1 + RNG.nextInt(4);
        }
        return 11 + RNG.nextInt(10);
    }

    public static int rollLife() {
        // return RNG.nextInt(100) < 5 ? 0 : 1 + RNG.nextInt(3);
        return 0;
    }

    public static int pack(int n2, int n3, int n4) {
        return n2 & 0xFF | (n3 & 0xFF) << 8 | (n4 & 0xFF) << 16;
    }

    public static int stat(int n2) {
        if (n2 < 1) {
            return 5;
        }
        return n2 > 20 ? 20 : n2;
    }

    public static int hp(int n2) {
        return WheelVipPatch.stat(n2 & 0xFF);
    }

    public static int critDmg(int n2) {
        return WheelVipPatch.stat(n2 >>> 8 & 0xFF);
    }

    public static int critRate(int n2) {
        return WheelVipPatch.stat(n2 >>> 16 & 0xFF);
    }

    public static H[] options(int n2, int n3, int n4, int n5) {
        int n6 = n5 > 0 ? 6 : 5;
        H[] hArray = new H[n6];
        hArray[0] = new H(77, WheelVipPatch.hp(n2));
        hArray[1] = new H(103, WheelVipPatch.stat(n3));
        hArray[2] = new H(50, WheelVipPatch.stat(n4));
        hArray[3] = new H(5, WheelVipPatch.critDmg(n2));
        hArray[4] = new H(14, WheelVipPatch.critRate(n2));
        if (n5 > 0) {
            hArray[5] = new H(185, n5);
        }
        return hArray;
    }
}


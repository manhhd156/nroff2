/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ai_0;
import a.c_0;
import a.m;
import a.q_0;
import patch.PetSlotRegistry;

public final class PetFollower {
    private static int item = -1;
    private static int last = -1;
    private static c_0 pet;
    private static m mob;
    private static int targetX;
    private static int targetY;
    private static int nextDecision;
    private static int poseTick;
    private static int lastDrawTick;
    private static int seed;

    private PetFollower() {
    }

    public static void set(int n2) {
        if (n2 >= 0) {
            if (PetSlotRegistry.isPetItem(n2)) {
                item = n2;
                return;
            }
        } else {
            item = n2;
        }
    }

    private static int abs(int n2) {
        return n2 < 0 ? -n2 : n2;
    }

    private static int rnd(int n2) {
        seed = seed * 1103515245 + 12345;
        int n3 = seed >>> 16 & Short.MAX_VALUE;
        return n2 <= 1 ? 0 : n3 % n2;
    }

    private static boolean isMobPet(int n2) {
        return n2 == 1224 || n2 == 1225 || n2 == 1226;
    }

    private static int mobId(int n2) {
        return n2 == 1224 ? 82 : (n2 == 1225 ? 83 : 84);
    }

    private static void drawMob(q_0 q_02, c_0 c_02, int n2) {
        int n3;
        if (mob == null || last != item) {
            mob = new m(-1900001224, false, false, false, false, false, PetFollower.mobId(item), 1, 1L, 0, 1L, (short)(c_02.var_int_p - 45), (short)c_02.var_int_q, 4, 0);
            PetFollower.mob.aJ = true;
            last = item;
            targetX = PetFollower.mob.cp;
            targetY = PetFollower.mob.cq;
            nextDecision = n2;
        }
        mob.ar();
        mob.g();
        int n4 = c_02.var_int_p - PetFollower.mob.cp;
        if (PetFollower.abs(n4) > 125 || PetFollower.abs(c_02.var_int_q - PetFollower.mob.cq) > 70) {
            n3 = c_02.var_int_x == 0 ? 1 : c_02.var_int_x;
            targetX = c_02.var_int_p - n3 * (38 + PetFollower.rnd(25));
            targetY = c_02.var_int_q;
            nextDecision = n2 + 35 + PetFollower.rnd(35);
        } else if (n2 >= nextDecision) {
            n3 = PetFollower.rnd(2) == 0 ? -1 : 1;
            targetX = c_02.var_int_p + n3 * (28 + PetFollower.rnd(55));
            targetY = c_02.var_int_q;
            nextDecision = n2 + 45 + PetFollower.rnd(70);
        }
        n3 = targetX - PetFollower.mob.cp;
        PetFollower.mob.cp = n3 > 4 ? (PetFollower.mob.cp += 4) : (n3 < -4 ? (PetFollower.mob.cp -= 4) : targetX);
        int n5 = targetY - PetFollower.mob.cq;
        PetFollower.mob.cq = n5 > 3 ? (PetFollower.mob.cq += 3) : (n5 < -3 ? (PetFollower.mob.cq -= 3) : targetY);
        PetFollower.mob.var_int_g = PetFollower.mob.cp;
        PetFollower.mob.h = PetFollower.mob.cq;
        PetFollower.mob.cw = n3 < 0 ? -1 : (n3 > 0 ? 1 : (c_02.var_int_x == 0 ? 1 : c_02.var_int_x));
        mob.a(q_02);
    }

    public static void draw(q_0 q_02) {
        int n2;
        boolean bl2;
        int n3;
        if (q_02 == null) {
            return;
        }
        int n4 = ai_0.jW;
        if (n4 == lastDrawTick) {
            return;
        }
        lastDrawTick = n4;
        if (item < 0) {
            pet = null;
            mob = null;
            last = -1;
            return;
        }
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null) {
            return;
        }
        if (PetFollower.isMobPet(item)) {
            pet = null;
            PetFollower.drawMob(q_02, c_02, n4);
            return;
        }
        mob = null;
        if (pet == null || last != item) {
            pet = new c_0();
            switch (item) {
                case 892: {
                    PetFollower.pet.aB = 882;
                    PetFollower.pet.aD = 883;
                    PetFollower.pet.aC = 884;
                    break;
                }
                case 893: {
                    PetFollower.pet.aB = 885;
                    PetFollower.pet.aD = 886;
                    PetFollower.pet.aC = 887;
                    break;
                }
                case 908: {
                    PetFollower.pet.aB = 891;
                    PetFollower.pet.aD = 892;
                    PetFollower.pet.aC = 893;
                    break;
                }
                case 909: {
                    PetFollower.pet.aB = 894;
                    PetFollower.pet.aD = 895;
                    PetFollower.pet.aC = 896;
                    break;
                }
                case 910: {
                    PetFollower.pet.aB = 897;
                    PetFollower.pet.aD = 898;
                    PetFollower.pet.aC = 899;
                    break;
                }
                case 916: {
                    PetFollower.pet.aB = 925;
                    PetFollower.pet.aD = 926;
                    PetFollower.pet.aC = 927;
                    break;
                }
                case 917: {
                    PetFollower.pet.aB = 928;
                    PetFollower.pet.aD = 929;
                    PetFollower.pet.aC = 930;
                    break;
                }
                case 918: {
                    PetFollower.pet.aB = 931;
                    PetFollower.pet.aD = 932;
                    PetFollower.pet.aC = 933;
                    break;
                }
                case 919: {
                    PetFollower.pet.aB = 934;
                    PetFollower.pet.aD = 935;
                    PetFollower.pet.aC = 936;
                    break;
                }
                case 936: {
                    PetFollower.pet.aB = 718;
                    PetFollower.pet.aD = 719;
                    PetFollower.pet.aC = 720;
                    break;
                }
                case 942: {
                    PetFollower.pet.aB = 966;
                    PetFollower.pet.aD = 967;
                    PetFollower.pet.aC = 968;
                    break;
                }
                case 943: {
                    PetFollower.pet.aB = 969;
                    PetFollower.pet.aD = 970;
                    PetFollower.pet.aC = 971;
                    break;
                }
                case 944: {
                    PetFollower.pet.aB = 972;
                    PetFollower.pet.aD = 973;
                    PetFollower.pet.aC = 974;
                    break;
                }
                case 967: {
                    PetFollower.pet.aB = 1050;
                    PetFollower.pet.aD = 1051;
                    PetFollower.pet.aC = 1052;
                    break;
                }
                case 1008: {
                    PetFollower.pet.aB = 1074;
                    PetFollower.pet.aD = 1075;
                    PetFollower.pet.aC = 1076;
                    break;
                }
                case 1039: {
                    PetFollower.pet.aB = 1089;
                    PetFollower.pet.aD = 1090;
                    PetFollower.pet.aC = 1091;
                    break;
                }
                case 1040: {
                    PetFollower.pet.aB = 1092;
                    PetFollower.pet.aD = 1093;
                    PetFollower.pet.aC = 1094;
                    break;
                }
                case 1046: {
                    PetFollower.pet.aB = -1;
                    PetFollower.pet.aD = -1;
                    PetFollower.pet.aC = -1;
                    break;
                }
                case 1107: {
                    PetFollower.pet.aB = 1155;
                    PetFollower.pet.aD = 1156;
                    PetFollower.pet.aC = 1157;
                    break;
                }
                case 1114: {
                    PetFollower.pet.aB = 1158;
                    PetFollower.pet.aD = 1159;
                    PetFollower.pet.aC = 1160;
                    break;
                }
                case 1188: {
                    PetFollower.pet.aB = 1183;
                    PetFollower.pet.aD = 1184;
                    PetFollower.pet.aC = 1185;
                    break;
                }
                case 1202: {
                    PetFollower.pet.aB = 1201;
                    PetFollower.pet.aD = 1202;
                    PetFollower.pet.aC = 1203;
                    break;
                }
                case 1203: {
                    PetFollower.pet.aB = 1201;
                    PetFollower.pet.aD = 1202;
                    PetFollower.pet.aC = 1203;
                    break;
                }
                case 1207: {
                    PetFollower.pet.aB = 1077;
                    PetFollower.pet.aD = 1078;
                    PetFollower.pet.aC = 1079;
                    break;
                }
                case 1224: {
                    PetFollower.pet.aB = 1227;
                    PetFollower.pet.aD = 1228;
                    PetFollower.pet.aC = 1229;
                    break;
                }
                case 1225: {
                    PetFollower.pet.aB = 1233;
                    PetFollower.pet.aD = 1234;
                    PetFollower.pet.aC = 1235;
                    break;
                }
                case 1226: {
                    PetFollower.pet.aB = 1230;
                    PetFollower.pet.aD = 1231;
                    PetFollower.pet.aC = 1232;
                    break;
                }
                case 1243: {
                    PetFollower.pet.aB = 1245;
                    PetFollower.pet.aD = 1246;
                    PetFollower.pet.aC = 1247;
                    break;
                }
                case 1244: {
                    PetFollower.pet.aB = 1248;
                    PetFollower.pet.aD = 1249;
                    PetFollower.pet.aC = 1250;
                    break;
                }
                case 1256: {
                    PetFollower.pet.aB = 1267;
                    PetFollower.pet.aD = 1268;
                    PetFollower.pet.aC = 1269;
                    break;
                }
                case 1318: {
                    PetFollower.pet.aB = 1299;
                    PetFollower.pet.aD = 1300;
                    PetFollower.pet.aC = 1301;
                    break;
                }
                case 1347: {
                    PetFollower.pet.aB = 1302;
                    PetFollower.pet.aD = 1303;
                    PetFollower.pet.aC = 1304;
                    break;
                }
                case 1414: {
                    PetFollower.pet.aB = 1341;
                    PetFollower.pet.aD = 1342;
                    PetFollower.pet.aC = 1343;
                    break;
                }
                case 1435: {
                    PetFollower.pet.aB = 1347;
                    PetFollower.pet.aD = 1348;
                    PetFollower.pet.aC = 1349;
                    break;
                }
                case 1452: {
                    PetFollower.pet.aB = 1365;
                    PetFollower.pet.aD = 1366;
                    PetFollower.pet.aC = 1367;
                    break;
                }
                case 1458: {
                    PetFollower.pet.aB = 1368;
                    PetFollower.pet.aD = 1369;
                    PetFollower.pet.aC = 1370;
                    break;
                }
                case 1482: {
                    PetFollower.pet.aB = 1398;
                    PetFollower.pet.aD = 1399;
                    PetFollower.pet.aC = 1400;
                    break;
                }
                case 1497: {
                    PetFollower.pet.aB = 1401;
                    PetFollower.pet.aD = 1402;
                    PetFollower.pet.aC = 1403;
                    break;
                }
                case 1550: {
                    PetFollower.pet.aB = 1428;
                    PetFollower.pet.aD = 1429;
                    PetFollower.pet.aC = 1430;
                    break;
                }
                case 1551: {
                    PetFollower.pet.aB = 1425;
                    PetFollower.pet.aD = 1426;
                    PetFollower.pet.aC = 1427;
                    break;
                }
                case 1564: {
                    PetFollower.pet.aB = 1437;
                    PetFollower.pet.aD = 1438;
                    PetFollower.pet.aC = 1439;
                    break;
                }
                case 1568: {
                    PetFollower.pet.aB = 1443;
                    PetFollower.pet.aD = 1444;
                    PetFollower.pet.aC = 1445;
                    break;
                }
                case 1573: {
                    PetFollower.pet.aB = 1446;
                    PetFollower.pet.aD = 1447;
                    PetFollower.pet.aC = 1448;
                    break;
                }
                case 1596: {
                    PetFollower.pet.aB = 1473;
                    PetFollower.pet.aD = 1474;
                    PetFollower.pet.aC = 1475;
                    break;
                }
                case 1597: {
                    PetFollower.pet.aB = 1473;
                    PetFollower.pet.aD = 1474;
                    PetFollower.pet.aC = 1475;
                    break;
                }
                case 1611: {
                    PetFollower.pet.aB = 1488;
                    PetFollower.pet.aD = 1494;
                    PetFollower.pet.aC = 1495;
                    break;
                }
                case 1620: {
                    PetFollower.pet.aB = 1496;
                    PetFollower.pet.aD = 1497;
                    PetFollower.pet.aC = 1498;
                    break;
                }
                case 1621: {
                    PetFollower.pet.aB = 1496;
                    PetFollower.pet.aD = 1497;
                    PetFollower.pet.aC = 1498;
                    break;
                }
                case 1622: {
                    PetFollower.pet.aB = 1488;
                    PetFollower.pet.aD = 1489;
                    PetFollower.pet.aC = 1490;
                    break;
                }
                case 1629: {
                    PetFollower.pet.aB = 1505;
                    PetFollower.pet.aD = 1506;
                    PetFollower.pet.aC = 1507;
                    break;
                }
                case 1630: {
                    PetFollower.pet.aB = 1508;
                    PetFollower.pet.aD = 1509;
                    PetFollower.pet.aC = 1510;
                    break;
                }
                case 1631: {
                    PetFollower.pet.aB = 1513;
                    PetFollower.pet.aD = 1516;
                    PetFollower.pet.aC = 1517;
                    break;
                }
                case 1633: {
                    PetFollower.pet.aB = 1523;
                    PetFollower.pet.aD = 1524;
                    PetFollower.pet.aC = 1525;
                    break;
                }
                case 1654: {
                    PetFollower.pet.aB = 1526;
                    PetFollower.pet.aD = 1529;
                    PetFollower.pet.aC = 1530;
                    break;
                }
                case 1668: {
                    PetFollower.pet.aB = 1550;
                    PetFollower.pet.aD = 1551;
                    PetFollower.pet.aC = 1552;
                    break;
                }
                case 1682: {
                    PetFollower.pet.aB = 1558;
                    PetFollower.pet.aD = 1559;
                    PetFollower.pet.aC = 1560;
                    break;
                }
                case 1683: {
                    PetFollower.pet.aB = 1561;
                    PetFollower.pet.aD = 1562;
                    PetFollower.pet.aC = 1563;
                    break;
                }
                case 1686: {
                    PetFollower.pet.aB = 1572;
                    PetFollower.pet.aD = 1573;
                    PetFollower.pet.aC = 1574;
                    break;
                }
                case 1727: {
                    PetFollower.pet.aB = 1616;
                    PetFollower.pet.aD = 1617;
                    PetFollower.pet.aC = 1618;
                    break;
                }
                case 1729: {
                    PetFollower.pet.aB = 1621;
                    PetFollower.pet.aD = 1622;
                    PetFollower.pet.aC = 1623;
                    break;
                }
                case 1750: {
                    PetFollower.pet.aB = 1464;
                    PetFollower.pet.aD = 1465;
                    PetFollower.pet.aC = 1466;
                    break;
                }
                case 1765: {
                    PetFollower.pet.aB = 1662;
                    PetFollower.pet.aD = 1663;
                    PetFollower.pet.aC = 1764;
                    break;
                }
                case 1766: {
                    PetFollower.pet.aB = 1665;
                    PetFollower.pet.aD = 1666;
                    PetFollower.pet.aC = 1667;
                    break;
                }
                case 1767: {
                    PetFollower.pet.aB = 1668;
                    PetFollower.pet.aD = 1669;
                    PetFollower.pet.aC = 1670;
                    break;
                }
                case 1768: {
                    PetFollower.pet.aB = 1671;
                    PetFollower.pet.aD = 1672;
                    PetFollower.pet.aC = 1673;
                    break;
                }
                case 1769: {
                    PetFollower.pet.aB = 1674;
                    PetFollower.pet.aD = 1675;
                    PetFollower.pet.aC = 1676;
                    break;
                }
                case 1770: {
                    PetFollower.pet.aB = 1677;
                    PetFollower.pet.aD = 1678;
                    PetFollower.pet.aC = 1679;
                    break;
                }
                case 1771: {
                    PetFollower.pet.aB = 1680;
                    PetFollower.pet.aD = 1681;
                    PetFollower.pet.aC = 1682;
                    break;
                }
                case 1789: {
                    PetFollower.pet.aB = 1724;
                    PetFollower.pet.aD = 1725;
                    PetFollower.pet.aC = 1726;
                    break;
                }
                default: {
                    pet = null;
                    last = item;
                    return;
                }
            }
            last = item;
            if (pet == null) {
                return;
            }
            n3 = c_02.var_int_x == 0 ? 1 : c_02.var_int_x;
            PetFollower.pet.var_int_p = c_02.var_int_p - n3 * 42;
            PetFollower.pet.var_int_q = c_02.var_int_q;
            PetFollower.pet.var_int_x = n3;
            PetFollower.pet.aE = -1;
            targetX = PetFollower.pet.var_int_p;
            targetY = PetFollower.pet.var_int_q;
            nextDecision = n4;
            poseTick = 0;
        }
        if (pet == null) {
            return;
        }
        if (PetFollower.abs(c_02.var_int_p - PetFollower.pet.var_int_p) > 125 || PetFollower.abs(c_02.var_int_q - PetFollower.pet.var_int_q) > 70) {
            n3 = c_02.var_int_x == 0 ? 1 : c_02.var_int_x;
            targetX = c_02.var_int_p - n3 * (38 + PetFollower.rnd(28));
            targetY = c_02.var_int_q;
            nextDecision = n4 + 30 + PetFollower.rnd(35);
        } else if (n4 >= nextDecision) {
            n3 = PetFollower.rnd(2) == 0 ? -1 : 1;
            targetX = c_02.var_int_p + n3 * (25 + PetFollower.rnd(55));
            targetY = c_02.var_int_q;
            nextDecision = n4 + 45 + PetFollower.rnd(75);
        }
        n3 = targetX - PetFollower.pet.var_int_p;
        int n5 = targetY - PetFollower.pet.var_int_q;
        boolean bl3 = bl2 = PetFollower.abs(n3) > 3 || PetFollower.abs(n5) > 3;
        if (n3 > 3) {
            PetFollower.pet.var_int_p += 3;
            PetFollower.pet.var_int_x = 1;
        } else if (n3 < -3) {
            PetFollower.pet.var_int_p -= 3;
            PetFollower.pet.var_int_x = -1;
        } else {
            PetFollower.pet.var_int_p = targetX;
        }
        PetFollower.pet.var_int_q = n5 > 2 ? (PetFollower.pet.var_int_q += 2) : (n5 < -2 ? (PetFollower.pet.var_int_q -= 2) : targetY);
        if (bl2) {
            n2 = 2 + ++poseTick / 3 % 5;
        } else {
            poseTick = 0;
            n2 = n4 / 20 & 1;
        }
        PetFollower.pet.aE = -1;
        pet.a(q_02, PetFollower.pet.var_int_p, PetFollower.pet.var_int_q, PetFollower.pet.var_int_x, n2, true);
    }

    static {
        lastDrawTick = -1;
        seed = 324508639;
    }
}


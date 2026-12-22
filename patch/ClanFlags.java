/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.f_0;

public final class ClanFlags {
    private static boolean ready;

    private ClanFlags() {
    }

    private static void add(int n2, String string, int n3, int n4, short[] sArray) {
        f_0 f_02 = new f_0();
        f_02.bP = n2;
        f_02.r = string;
        f_02.bQ = n3;
        f_02.bR = n4;
        f_02.e = sArray;
        f_0.h.b(f_02);
        f_0.a.put(String.valueOf(n2), f_02);
    }

    public static void ensure() {
        if (ready) {
            return;
        }
        if (!f_0.e(0)) {
            ClanFlags.add(0, "C\u1edd x\u00e1m", 10000, -1, new short[]{1017, 1018});
        }
        if (!f_0.e(1)) {
            ClanFlags.add(1, "C\u1edd \u0111en", 10000, -1, new short[]{1015, 1016});
        }
        if (!f_0.e(2)) {
            ClanFlags.add(2, "C\u1edd xanh l\u00e1", 10000, -1, new short[]{1001, 1002});
        }
        if (!f_0.e(3)) {
            ClanFlags.add(3, "C\u1edd xanh bi\u1ec3n", 10000, -1, new short[]{1003, 1004});
        }
        if (!f_0.e(4)) {
            ClanFlags.add(4, "C\u1edd h\u1ed3ng", 10000, -1, new short[]{1011, 1012});
        }
        if (!f_0.e(5)) {
            ClanFlags.add(5, "C\u1edd cam", 10000, -1, new short[]{1009, 1010});
        }
        if (!f_0.e(6)) {
            ClanFlags.add(6, "C\u1edd v\u00e0ng", 10000, -1, new short[]{1005, 1006});
        }
        if (!f_0.e(7)) {
            ClanFlags.add(7, "C\u1edd t\u00edm", 10000, -1, new short[]{1007, 1008});
        }
        if (!f_0.e(8)) {
            ClanFlags.add(8, "C\u1edd xanh d\u1ea1", 10000, -1, new short[]{1013, 1014});
        }
        if (!f_0.e(9)) {
            ClanFlags.add(9, "C\u1edd \u0111\u1ecf", 50000, -1, new short[]{987, 988});
        }
        if (!f_0.e(10)) {
            ClanFlags.add(10, "Kh\u0103n xanh l\u00e1", 50000, -1, new short[]{1045, 1046});
        }
        if (!f_0.e(11)) {
            ClanFlags.add(11, "Kh\u0103n xanh d\u01b0\u01a1ng", 50000, -1, new short[]{1047, 1048});
        }
        if (!f_0.e(12)) {
            ClanFlags.add(12, "Kh\u0103n v\u00e0ng", 50000, -1, new short[]{1049, 1050});
        }
        if (!f_0.e(13)) {
            ClanFlags.add(13, "Kh\u0103n t\u00edm", 50000, -1, new short[]{1051, 1052});
        }
        if (!f_0.e(14)) {
            ClanFlags.add(14, "Kh\u0103n n\u00e2u", 50000, -1, new short[]{1053, 1054});
        }
        if (!f_0.e(15)) {
            ClanFlags.add(15, "Kh\u0103n x\u00e1m", 50000, -1, new short[]{1059, 1060});
        }
        if (!f_0.e(16)) {
            ClanFlags.add(16, "Kh\u0103n \u0111\u1ecf", 50000, -1, new short[]{1061, 1062});
        }
        if (!f_0.e(17)) {
            ClanFlags.add(17, "Kh\u0103n h\u1ed3ng", 50000, -1, new short[]{1055, 1056});
        }
        if (!f_0.e(18)) {
            ClanFlags.add(18, "Kh\u0103n xanh d\u1ea1", 50000, -1, new short[]{1057, 1058});
        }
        if (!f_0.e(19)) {
            ClanFlags.add(19, "Ba l\u00f4", -1, 200, new short[]{1024});
        }
        if (!f_0.e(20)) {
            ClanFlags.add(20, "\u0110ao", -1, 500, new short[]{995});
        }
        if (!f_0.e(21)) {
            ClanFlags.add(21, "G\u1eady", -1, 400, new short[]{999});
        }
        if (!f_0.e(22)) {
            ClanFlags.add(22, "Mai r\u00f9a", -1, 300, new short[]{1000});
        }
        if (!f_0.e(23)) {
            ClanFlags.add(23, "Gi\u1ecf b\u01a1", 100000, -1, new short[]{996});
        }
        if (!f_0.e(24)) {
            ClanFlags.add(24, "Gi\u1ecf d\u01b0a h\u1ea5u", 100000, -1, new short[]{998});
        }
        if (!f_0.e(25)) {
            ClanFlags.add(25, "Gi\u1ecf c\u1ee7 c\u1ea3i tr\u1eafng", 100000, -1, new short[]{989});
        }
        if (!f_0.e(26)) {
            ClanFlags.add(26, "Gi\u1ecf c\u00e0 r\u1ed1t", 100000, -1, new short[]{990});
        }
        if (!f_0.e(27)) {
            ClanFlags.add(27, "Gi\u1ecf chu\u1ed1i", 100000, -1, new short[]{997});
        }
        if (!f_0.e(28)) {
            ClanFlags.add(28, "Em b\u00e9", -1, -1, new short[]{736});
        }
        if (!f_0.e(29)) {
            ClanFlags.add(29, "G\u1eady ph\u00e9p", -1, 600, new short[]{1073, 1074});
        }
        if (!f_0.e(30)) {
            ClanFlags.add(30, "Vi\u00ean ng\u1ecdc Nam\u1ebfc", -1, -1, new short[]{2287});
        }
        if (!f_0.e(31)) {
            ClanFlags.add(31, "Vi\u00ean ng\u1ecdc sao \u0111en", -1, -1, new short[]{2322});
        }
        if (!f_0.e(32)) {
            ClanFlags.add(32, "L\u1ed3ng \u0111\u00e8n \u00d4ng Sao", -1, 50, new short[]{4033, 4084});
        }
        if (!f_0.e(33)) {
            ClanFlags.add(33, "L\u1ed3ng \u0111\u00e8n C\u00e1 ch\u00e9p", -1, 50, new short[]{4034, 4035});
        }
        if (!f_0.e(34)) {
            ClanFlags.add(34, "L\u1ed3ng \u0111\u00e8n K\u00e9o Qu\u00e2n", -1, 50, new short[]{4036, 4037});
        }
        if (!f_0.e(35)) {
            ClanFlags.add(35, "L\u1ed3ng \u0111\u00e8n \u00d4ng tr\u0103ng", -1, 50, new short[]{4038, 4039});
        }
        if (!f_0.e(36)) {
            ClanFlags.add(36, "L\u1ed3ng \u0111\u00e8n H\u1ed9i An", -1, 50, new short[]{4040, 4041});
        }
        if (!f_0.e(37)) {
            ClanFlags.add(37, "G\u1eady th\u1ea7n ch\u1ebft", 1000000000, -1, new short[]{7017, 7018});
        }
        if (!f_0.e(38)) {
            ClanFlags.add(38, "C\u00e1nh d\u01a1i", 1000000000, -1, new short[]{7020, 7021});
        }
        if (!f_0.e(39)) {
            ClanFlags.add(39, "B\u00f4ng tuy\u1ebft", -1, -1, new short[]{7064, 7065});
        }
        if (!f_0.e(40)) {
            ClanFlags.add(40, "Qu\u1ea3 b\u00f3ng virus", -1, -1, new short[]{7224, 7225});
        }
        if (!f_0.e(41)) {
            ClanFlags.add(41, "Chi\u1ebfc thuy\u1ec1n", -1, -1, new short[]{7228, 7229});
        }
        if (!f_0.e(42)) {
            ClanFlags.add(42, "Con g\u00e0", -1, -1, new short[]{7231, 7232});
        }
        if (!f_0.e(43)) {
            ClanFlags.add(43, "Con b\u01b0\u1edbm", -1, -1, new short[]{7234, 7235});
        }
        if (!f_0.e(44)) {
            ClanFlags.add(44, "\u0110\u00f4r\u00eamon", -1, -1, new short[]{7237, 7238});
        }
        if (!f_0.e(45)) {
            ClanFlags.add(45, "V\u00f2ng th\u00e1nh", -1, -1, new short[]{7335, 7336});
        }
        if (!f_0.e(46)) {
            ClanFlags.add(46, "L\u1eeda ma tr\u01a1i", -1, -1, new short[]{7344, 7345});
        }
        if (!f_0.e(47)) {
            ClanFlags.add(47, "Among us Tr\u00e1i \u0110\u1ea5t cam", -1, -1, new short[]{7346, 7347});
        }
        if (!f_0.e(48)) {
            ClanFlags.add(48, "Among us Xayda xanh d\u01b0\u01a1ng", -1, -1, new short[]{7348, 7349});
        }
        if (!f_0.e(49)) {
            ClanFlags.add(49, "Among us Nam\u1ebfc xanh l\u1ee5c", -1, -1, new short[]{7350, 7351});
        }
        if (!f_0.e(50)) {
            ClanFlags.add(50, "C\u00e2y th\u00f4ng N\u00f4el", -1, -1, new short[]{7392, 7391});
        }
        if (!f_0.e(51)) {
            ClanFlags.add(51, "T\u00fai qu\u00e0 N\u00f4el", -1, -1, new short[]{7394, 7393});
        }
        if (!f_0.e(52)) {
            ClanFlags.add(52, "G\u1eady tr\u00fac tre", -1, -1, new short[]{7595, 7596});
        }
        if (!f_0.e(53)) {
            ClanFlags.add(53, "Thanh ki\u1ebfm Z", -1, -1, new short[]{7841, 7840});
        }
        if (!f_0.e(54)) {
            ClanFlags.add(54, "B\u00f3 hoa \u0111\u1ecf", -1, -1, new short[]{8929, 8930});
        }
        if (!f_0.e(55)) {
            ClanFlags.add(55, "B\u00f3 hoa v\u00e0ng", -1, -1, new short[]{8931, 8932});
        }
        if (!f_0.e(56)) {
            ClanFlags.add(56, "Tr\u00e1i b\u00f3ng", -1, -1, new short[]{9359, 9360});
        }
        if (!f_0.e(57)) {
            ClanFlags.add(57, "C\u00fap v\u00e0ng", -1, -1, new short[]{9400, 9401});
        }
        if (!f_0.e(58)) {
            ClanFlags.add(58, "C\u1edd teamobi", -1, -1, new short[]{9403, 9404});
        }
        if (!f_0.e(59)) {
            ClanFlags.add(59, "Con t\u00edm", -1, -1, new short[]{9487, 9488});
        }
        if (!f_0.e(60)) {
            ClanFlags.add(60, "V\u1ecf \u1ed1c", -1, -1, new short[]{9600, 9601});
        }
        if (!f_0.e(61)) {
            ClanFlags.add(61, "Kem c\u1ea7u v\u1ed3ng", -1, -1, new short[]{9603, 9604});
        }
        if (!f_0.e(62)) {
            ClanFlags.add(62, "C\u00e1 heo", -1, -1, new short[]{9606, 9607});
        }
        if (!f_0.e(63)) {
            ClanFlags.add(63, "Di\u1ec1u s\u1eafc m\u00e0u", -1, -1, new short[]{9609, 9610});
        }
        if (!f_0.e(64)) {
            ClanFlags.add(64, "Di\u1ec1u r\u1ed3ng", -1, -1, new short[]{9612, 9613});
        }
        if (!f_0.e(65)) {
            ClanFlags.add(65, "M\u00e8o mun", -1, -1, new short[]{9622, 9623});
        }
        if (!f_0.e(66)) {
            ClanFlags.add(66, "Ph\u00f3ng s\u0103n c\u00e1", -1, -1, new short[]{9625, 9626});
        }
        if (!f_0.e(67)) {
            ClanFlags.add(67, "Ph\u00f3ng heo", -1, -1, new short[]{9628, 9629});
        }
        if (!f_0.e(68)) {
            ClanFlags.add(68, "V\u00e1n l\u01b0\u1edbt s\u00f3ng", -1, -1, new short[]{9593});
        }
        if (!f_0.e(69)) {
            ClanFlags.add(69, "Ki\u1ebfm ph\u00e1t s\u00e1ng", 1000000000, -1, new short[]{9642, 9643, 9644, 9645, 9646, 9647, 9648});
        }
        if (!f_0.e(70)) {
            ClanFlags.add(70, "B\u00faa Mjolnir", 1000000000, -1, new short[]{9828, 9828, 9829, 9830, 9831, 9832, 9833});
        }
        if (!f_0.e(71)) {
            ClanFlags.add(71, "B\u00faa Stormbreaker", 1000000000, -1, new short[]{9817, 9817, 9818, 9819, 9820, 9821, 9822, 9823, 9824, 9825, 9826, 9827});
        }
        if (!f_0.e(72)) {
            ClanFlags.add(72, "Qu\u1ea1t ba ti\u00eau", -1, -1, new short[]{9834, 9835});
        }
        if (!f_0.e(73)) {
            ClanFlags.add(73, "G\u1eady nh\u01b0 \u00fd", -1, -1, new short[]{-1});
        }
        if (!f_0.e(74)) {
            ClanFlags.add(74, "B\u1ed3 c\u00e0o", -1, -1, new short[]{-1});
        }
        if (!f_0.e(75)) {
            ClanFlags.add(75, "Nguy\u1ec7t nha s\u1ea3n", -1, -1, new short[]{-1});
        }
        if (!f_0.e(76)) {
            ClanFlags.add(76, "Quy\u1ec1n tr\u01b0\u1ee3ng", -1, -1, new short[]{-1});
        }
        if (!f_0.e(77)) {
            ClanFlags.add(77, "Dao r\u0103ng c\u01b0a", 1000000000, -1, new short[]{9702, 9703});
        }
        if (!f_0.e(78)) {
            ClanFlags.add(78, "C\u1edd Hoa \u0111\u0103ng", 1000000000, -1, new short[]{9839, 9840});
        }
        if (!f_0.e(79)) {
            ClanFlags.add(79, "C\u1edd Hoa sen", 1000000000, -1, new short[]{9841, 9842});
        }
        if (!f_0.e(80)) {
            ClanFlags.add(80, "L\u1ed3ng \u0111\u00e8n lon", -1, -1, new short[]{9968, 9969, 9970, 9971});
        }
        if (!f_0.e(81)) {
            ClanFlags.add(81, "Ch\u1eadu hoa \u0103n th\u1ecbt", -1, -1, new short[]{10487, 10488});
        }
        if (!f_0.e(82)) {
            ClanFlags.add(82, "\u0110inh ba Satan", -1, -1, new short[]{10604, 10605});
        }
        if (!f_0.e(83)) {
            ClanFlags.add(83, "Ch\u1ed5i ph\u00f9 th\u1ee7y", -1, -1, new short[]{10606, 10607});
        }
        if (!f_0.e(84)) {
            ClanFlags.add(84, "C\u00e1nh thi\u00ean th\u1ea7n", -1, -1, new short[]{10608, 10609});
        }
        if (!f_0.e(85)) {
            ClanFlags.add(85, "C\u00e1nh thi\u00ean th\u1ea7n 2", -1, -1, new short[]{10610, 10611});
        }
        if (!f_0.e(86)) {
            ClanFlags.add(86, "C\u00e2y n\u1eafp \u1ea5m", -1, -1, new short[]{10612, 10613});
        }
        if (!f_0.e(87)) {
            ClanFlags.add(87, "C\u00e1 Ch\u00e0 B\u00e1", -1, -1, new short[]{10615, 10616});
        }
        if (!f_0.e(88)) {
            ClanFlags.add(88, "C\u1edd logo Quatar 1", -1, -1, new short[]{10644, 10645, 10646, 10647});
        }
        if (!f_0.e(89)) {
            ClanFlags.add(89, "C\u1edd logo Quatar 2", -1, -1, new short[]{10648, 10649, 10650, 10651});
        }
        if (!f_0.e(90)) {
            ClanFlags.add(90, "C\u1edd gi\u00e0y v\u00e0ng", -1, -1, new short[]{10652, 10653, 10654, 10655});
        }
        if (!f_0.e(91)) {
            ClanFlags.add(91, "C\u1edd GOAL", -1, -1, new short[]{10656, 10657});
        }
        if (!f_0.e(92)) {
            ClanFlags.add(92, "C\u1edd FIFA", -1, -1, new short[]{10658, 10659});
        }
        if (!f_0.e(93)) {
            ClanFlags.add(93, "Qu\u1ea3 B\u00f3ng V\u00e0ng", -1, -1, new short[]{10660, 10661, 10662, 10663});
        }
        if (!f_0.e(94)) {
            ClanFlags.add(94, "M\u00e8o mun \u0111\u1ed9t bi\u1ebfn", -1, -1, new short[]{10695, 10696});
        }
        if (!f_0.e(95)) {
            ClanFlags.add(95, "Bong b\u00f3ng heo", -1, -1, new short[]{10698, 10699, 10700, 10701, 10702, 10703, 10704, 10705});
        }
        if (!f_0.e(96)) {
            ClanFlags.add(96, "C\u00e1nh thi\u00ean s\u1ee9 h\u1eafc \u00e1m", -1, -1, new short[]{10692, 10693});
        }
        if (!f_0.e(97)) {
            ClanFlags.add(97, "Ch\u00fa l\u00f9n", -1, -1, new short[]{10814, 10815});
        }
        if (!f_0.e(98)) {
            ClanFlags.add(98, "Ch\u00fa l\u00f9n", -1, -1, new short[]{10816, 10817, 10818, 10819});
        }
        if (!f_0.e(99)) {
            ClanFlags.add(99, "Ch\u00fa l\u00f9n", -1, -1, new short[]{10820, 10821, 10822, 10823});
        }
        if (!f_0.e(100)) {
            ClanFlags.add(100, "Ch\u00fa l\u00f9n", -1, -1, new short[]{10824, 10825, 10826, 10827});
        }
        if (!f_0.e(101)) {
            ClanFlags.add(101, "Ch\u00fa l\u00f9n", -1, -1, new short[]{10828, 10829, 10830, 10831});
        }
        if (!f_0.e(102)) {
            ClanFlags.add(102, "Ch\u00fa l\u00f9n", -1, -1, new short[]{10832, 10833, 10834, 10835});
        }
        if (!f_0.e(103)) {
            ClanFlags.add(103, "Ch\u00fa l\u00f9n", -1, -1, new short[]{10836, 10837, 10838, 10839});
        }
        if (!f_0.e(104)) {
            ClanFlags.add(104, "C\u00e0nh mai", -1, -1, new short[]{10896, 10897, 10898});
        }
        if (!f_0.e(105)) {
            ClanFlags.add(105, "C\u00e0nh \u0111\u00e0o", -1, -1, new short[]{10900, 10901, 10902});
        }
        if (!f_0.e(106)) {
            ClanFlags.add(106, "B\u00f3ng V\u1ecbt V\u00e0ng", -1, -1, new short[]{10868, 10869, 10870, 10871, 10872, 10873, 10874, 10875});
        }
        if (!f_0.e(107)) {
            ClanFlags.add(107, "G\u1eady th\u01b0\u1ee3ng \u0111\u1ebf", -1, -1, new short[]{11242, 11243, 11244});
        }
        if (!f_0.e(108)) {
            ClanFlags.add(108, "Ch\u1eadu hoa h\u1ed3ng", -1, -1, new short[]{12770, 12771, 12772, 12773});
        }
        if (!f_0.e(109)) {
            ClanFlags.add(109, "Bong b\u00f3ng thi\u00ean th\u1ea7n", -1, -1, new short[]{12775, 12776, 12777, 12778, 12779, 12780, 12781, 12782});
        }
        if (!f_0.e(110)) {
            ClanFlags.add(110, "Bong b\u00f3ng hoa h\u1ed3ng", -1, -1, new short[]{12785, 12786, 12787, 12788, 12789, 12790, 12791, 12792});
        }
        if (!f_0.e(111)) {
            ClanFlags.add(111, "C\u00e1nh thi\u00ean th\u1ea7n 3", -1, -1, new short[]{12827, 12828, 12829, 12830});
        }
        if (!f_0.e(112)) {
            ClanFlags.add(112, "B\u1ee5i tre", -1, -1, new short[]{12835, 12836, 12837, 12838, 12839, 12840, 12841, 12842});
        }
        if (!f_0.e(113)) {
            ClanFlags.add(113, "M\u1eb7t tr\u1eddi t\u00ed hon", -1, -1, new short[]{12945, 12946, 12947, 12948, 12949, 12950, 12951, 12952});
        }
        if (!f_0.e(114)) {
            ClanFlags.add(114, "G\u1eady ph\u00e9p c\u1ee7a Frieren", -1, -1, new short[]{13000, 13001, 13002, 13003, 13004, 13005});
        }
        if (!f_0.e(115)) {
            ClanFlags.add(115, "Goku bay", -1, -1, new short[]{13007, 13008, 13009});
        }
        if (!f_0.e(116)) {
            ClanFlags.add(116, "C\u00e1nh s\u1ea5m s\u00e9t", -1, -1, new short[]{13019, 13020, 13021, 13022, 13023, 13024, 13025, 13026, 13027, 13028, 13029, 13030, 13031});
        }
        if (!f_0.e(117)) {
            ClanFlags.add(117, "C\u00e1nh s\u1ea5m s\u00e9t ho\u00e0ng kim", -1, -1, new short[]{13033, 13034, 13035, 13036, 13037, 13038, 13039, 13040, 13041, 13042, 13043, 13044, 13045});
        }
        if (!f_0.e(118)) {
            ClanFlags.add(118, "1 sao", -1, -1, new short[]{13055, 13056, 13057, 13058, 13059, 13060, 13061, 13062});
        }
        if (!f_0.e(119)) {
            ClanFlags.add(119, "2 sao", -1, -1, new short[]{13064, 13065, 13066, 13067, 13068, 13069, 13070, 13071});
        }
        if (!f_0.e(120)) {
            ClanFlags.add(120, "3 sao", -1, -1, new short[]{13072, 13073, 13074, 13075, 13076, 13077, 13078, 13079});
        }
        if (!f_0.e(121)) {
            ClanFlags.add(121, "4 sao", -1, -1, new short[]{13081, 13082, 13083, 13084, 13085, 13086, 13087, 13088, 13089});
        }
        if (!f_0.e(122)) {
            ClanFlags.add(122, "5 sao", -1, -1, new short[]{13091, 13092, 13093, 13094, 13095, 13096, 13097, 13098});
        }
        if (!f_0.e(123)) {
            ClanFlags.add(123, "6 sao", -1, -1, new short[]{13100, 13101, 13102, 13103, 13104, 13105, 13106, 13107});
        }
        if (!f_0.e(124)) {
            ClanFlags.add(124, "7 sao", -1, -1, new short[]{13109, 13110, 13111, 13112, 13113, 13114, 13115, 13116});
        }
        if (!f_0.e(125)) {
            ClanFlags.add(125, "Super", -1, -1, new short[]{13119, 13120, 13121, 13122, 13123, 13124, 13125, 13126});
        }
        if (!f_0.e(126)) {
            ClanFlags.add(126, "C\u00e1 n\u00f3c n\u00e2u", -1, -1, new short[]{13469, 13470, 13471, 13472});
        }
        if (!f_0.e(127)) {
            ClanFlags.add(127, "C\u00e1 n\u00f3c v\u00e0ng", -1, -1, new short[]{13473, 13474, 13475, 13476});
        }
        if (!f_0.e(128)) {
            ClanFlags.add(128, "T\u00fai n\u01b0\u1edbc m\u00eda", -1, -1, new short[]{13256, 13257});
        }
        if (!f_0.e(129)) {
            ClanFlags.add(129, "Tr\u00e1i b\u00f3ng Euro", -1, -1, new short[]{13495, 13496, 13497, 13498});
        }
        if (!f_0.e(130)) {
            ClanFlags.add(130, "Cup Euro", -1, -1, new short[]{13501, 13502, 13503, 13504});
        }
        if (!f_0.e(131)) {
            ClanFlags.add(131, "Th\u1ebb tr\u1ecdng t\u00e0i", -1, -1, new short[]{13507, 13508, 13509, 13510, 13511, 13512, 13513, 13514, 13515, 13516, 13517, 13518, 13519, 13520, 13521, 13522, 13523, 13524, 13525, 13526, 13527, 13528, 13529, 13530, 13531, 13532, 13533, 13534, 13535, 13536});
        }
        if (!f_0.e(132)) {
            ClanFlags.add(132, "Balo Capybara", -1, -1, new short[]{13741, 13742});
        }
        if (!f_0.e(133)) {
            ClanFlags.add(133, "Balo Capybara h\u1ed3ng", -1, -1, new short[]{13744, 13745});
        }
        if (!f_0.e(134)) {
            ClanFlags.add(134, "L\u1ed3ng \u0111\u00e8n k\u00e9o qu\u00e2n NRO", -1, -1, new short[]{13749, 13750, 13751, 13752, 13753, 13754, 13755, 13756, 13757, 13758, 13759, 13760});
        }
        if (!f_0.e(135)) {
            ClanFlags.add(135, "C\u1edd Olympic", -1, -1, new short[]{13802, 13803, 13804, 13805});
        }
        if (!f_0.e(136)) {
            ClanFlags.add(136, "H\u1ecfa ti\u00eam th\u01b0\u01a1ng", -1, -1, new short[]{13807, 13808, 13809, 13810, 13811, 13812, 13813, 13814, 13815, 13816, 13817, 13818, 13819, 13820, 13821, 13822, 13823, 13824, 13825, 13826, 13827, 13828, 13829, 13830, 13831, 13832, 13833, 13834, 13835, 13836, 13837, 13838, 13839, 13840, 13841, 13842, 13843, 13844, 13845, 13846, 13847, 13848, 13849, 13850, 13851});
        }
        if (!f_0.e(137)) {
            ClanFlags.add(137, "C\u1edd H\u1ea3i Ly xe m\u00e1y", -1, -1, new short[]{13853, 13854, 13855, 13856, 13857, 13858, 13859, 13860});
        }
        if (!f_0.e(138)) {
            ClanFlags.add(138, "C\u1edd Goku bay", -1, -1, new short[]{13949, 13950, 13951});
        }
        if (!f_0.e(139)) {
            ClanFlags.add(139, "C\u1edd H\u1eafc V\u00f4 Th\u01b0\u1eddng", -1, -1, new short[]{13050, 13051});
        }
        if (!f_0.e(140)) {
            ClanFlags.add(140, "C\u1edd B\u1ea1ch V\u00f4 Th\u01b0\u1eddng", -1, -1, new short[]{13047, 13048});
        }
        if (!f_0.e(142)) {
            ClanFlags.add(142, "B\u1ed3 c\u00e0o 9 r\u0103ng", -1, -1, new short[]{14079});
        }
        if (!f_0.e(143)) {
            ClanFlags.add(143, "L\u01b0\u1ee1i h\u00e1i h\u1ed3ng", -1, -1, new short[]{13996, 13997, 13998, 13999, 14000, 14001, 14002, 14003, 14004, 14005, 14006, 14007, 14008, 14009});
        }
        if (!f_0.e(144)) {
            ClanFlags.add(144, "Kh\u1ee7ng Long Th\u01a1 M\u1ed9ng", -1, -1, new short[]{14243, 14244, 14245, 14246});
        }
        if (!f_0.e(145)) {
            ClanFlags.add(145, "C\u00e1 Koi zombie", -1, -1, new short[]{14243, 14244, 14245, 14246});
        }
        if (!f_0.e(146)) {
            ClanFlags.add(146, "C\u00e1nh Thi\u00ean th\u1ea7n - \u00c1c qu\u1ef7", -1, -1, new short[]{14265, 14266, 14267, 14268, 14269, 14270});
        }
        if (!f_0.e(147)) {
            ClanFlags.add(147, "\u0110eo l\u01b0ng d\u1ee5ng c\u1ee5 h\u1ecdc t\u1eadp", -1, -1, new short[]{14338, 14339, 14340, 14341});
        }
        if (!f_0.e(148)) {
            ClanFlags.add(148, "b\u00faa", -1, -1, new short[]{14994, 14995, 14996, 14997, 14998, 14999, 15000});
        }
        if (!f_0.e(149)) {
            ClanFlags.add(149, "flag_bag", -1, -1, new short[]{14987, 14988, 14990, 14991, 14992});
        }
        if (!f_0.e(150)) {
            ClanFlags.add(150, "flag_bag", -1, -1, new short[]{15486, 15487, 15488, 15489, 15490, 15491, 15492, 15493, 15494});
        }
        if (!f_0.e(151)) {
            ClanFlags.add(151, "flag_bag", -1, -1, new short[]{13127, 13128, 13129, 13130, 13131, 13132, 13133, 13134});
        }
        if (!f_0.e(152)) {
            ClanFlags.add(152, "flag_bag", -1, -1, new short[]{13135, 13136, 13137, 13138, 13139, 13140, 13141, 13142});
        }
        if (!f_0.e(153)) {
            ClanFlags.add(153, "flag_bag", -1, -1, new short[]{13143, 13144, 13145, 13146, 13147, 13148, 13149, 13150});
        }
        if (!f_0.e(154)) {
            ClanFlags.add(154, "flag_bag", -1, -1, new short[]{13151, 13152, 13153, 13154, 13155, 13156, 13157, 13158});
        }
        if (!f_0.e(155)) {
            ClanFlags.add(155, "flag_bag", -1, -1, new short[]{13159, 13160, 13161, 13162, 13163, 13164, 13165, 13166});
        }
        if (!f_0.e(156)) {
            ClanFlags.add(156, "flag_bag", -1, -1, new short[]{13167, 13168, 13169, 13170, 13171, 13172, 13173, 13174});
        }
        if (!f_0.e(141)) {
            ClanFlags.add(141, "Labubu", -1, -1, new short[]{13995});
        }
        if (!f_0.e(300)) {
            ClanFlags.add(300, "L\u01b0\u1ee1i h\u00e1i", -1, -1, new short[]{13996, 13997, 13998, 13999, 14000, 14001, 14002, 14003, 14004, 14005, 14006, 14007, 14008, 14009});
        }
        if (!f_0.e(201)) {
            ClanFlags.add(201, "Tr\u00e1i tim Valentine", -1, -1, new short[]{11047});
        }
        if (!f_0.e(206)) {
            ClanFlags.add(206, "C\u1edd m\u00e8o Ho\u00e0ng Th\u01b0\u1ee3ng", -1, -1, new short[]{11163});
        }
        if (!f_0.e(207)) {
            ClanFlags.add(207, "B\u00f3ng kh\u00ed Gas", -1, -1, new short[]{11216});
        }
        if (!f_0.e(205)) {
            ClanFlags.add(205, "H\u00e0o Quang R\u1ef1c R\u1ee1", -1, -1, new short[]{11239});
        }
        if (!f_0.e(210)) {
            ClanFlags.add(210, "B\u00faa h\u1eafc h\u01b0\u1eddng", -1, -1, new short[]{11422});
        }
        if (!f_0.e(230)) {
            ClanFlags.add(230, "C\u1edd kh\u1ec9 ho\u00e0ng \u0111\u1ebf", -1, -1, new short[]{11678});
        }
        if (!f_0.e(231)) {
            ClanFlags.add(231, "L\u1ed3ng \u0111\u00e8n th\u1ecf tr\u1eafng", -1, -1, new short[]{11679});
        }
        if (!f_0.e(234)) {
            ClanFlags.add(234, "Con Cat h\u01b0\u1eddng", -1, -1, new short[]{11727});
        }
        if (!f_0.e(237)) {
            ClanFlags.add(237, "C\u1edd h\u1ed3n Mab\u01b0", -1, -1, new short[]{11747});
        }
        if (!f_0.e(236)) {
            ClanFlags.add(236, "C\u1edd h\u1ed3n X\u00ean B\u1ecd Hung", -1, -1, new short[]{11746});
        }
        if (!f_0.e(235)) {
            ClanFlags.add(235, "C\u1edd Ma \u0111\u00e8n nh\u1ea3y m\u00faa", -1, -1, new short[]{11744});
        }
        if (!f_0.e(238)) {
            ClanFlags.add(238, "C\u1edd Ma \u0111\u00e8n h\u00fat h\u1ed3n", -1, -1, new short[]{11745});
        }
        if (!f_0.e(239)) {
            ClanFlags.add(239, "B\u00fat ch\u00ec h\u1ed3ng", -1, -1, new short[]{11879});
        }
        if (!f_0.e(246)) {
            ClanFlags.add(246, "Ki\u1ebfm Kitetsu", -1, -1, new short[]{12321});
        }
        if (!f_0.e(249)) {
            ClanFlags.add(249, "G\u1ea5u b\u1eafc c\u1ef1c", -1, -1, new short[]{12319});
        }
        if (!f_0.e(250)) {
            ClanFlags.add(250, "C\u1edd bao l\u00ec x\u00ec", -1, -1, new short[]{12389});
        }
        if (!f_0.e(251)) {
            ClanFlags.add(251, "C\u1edd d\u00e2y ph\u00e1o", -1, -1, new short[]{12402});
        }
        if (!f_0.e(252)) {
            ClanFlags.add(252, "Thanh Long Y\u1ec3n Nguy\u1ec7t \u0111ao", -1, -1, new short[]{12658});
        }
        ready = true;
    }
}


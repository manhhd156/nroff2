/*
 * Decompiled with CFR 0.152.
 */
package a.a.a;

import patch.DH23;
import patch.MidAutumnShop;

public final class B {
    public static final String[] aF = new String[]{"id", "NAME", "head", "body", "leg", "avatar"};
    public static final String[][] u;
    public static final int Ak;

    static {
        String[][] stringArrayArray = new String[95][];
        stringArrayArray[0] = new String[]{"0", "\u00d4ng G\u00f4han", "18", "19", "20", "349"};
        stringArrayArray[1] = new String[]{"1", "Paragus", "24", "25", "26", "348"};
        stringArrayArray[2] = new String[]{"2", "\u00d4ng Moori", "21", "22", "23", "347"};
        stringArrayArray[3] = new String[]{"3", "R\u01b0\u01a1ng \u0111\u1ed3", "74", "75", "265", "0"};
        stringArrayArray[4] = new String[]{"4", "\u0110\u1eadu th\u1ea7n", "84", "51", "84", "0"};
        stringArrayArray[5] = new String[]{"5", "Con m\u00e8o", "75", "-1", "-1", "0"};
        stringArrayArray[6] = new String[]{"6", "Khu v\u1ef1c", "-1", "-1", "-1", "0"};
        stringArrayArray[7] = new String[]{"7", "Bunma", "42", "43", "44", "562"};
        stringArrayArray[8] = new String[]{"8", "Dende", "45", "46", "47", "350"};
        stringArrayArray[9] = new String[]{"9", "Appule", "3", "4", "5", "565"};
        stringArrayArray[10] = new String[]{"10", "Dr. Brief", "784", "785", "786", "7184"};
        stringArrayArray[11] = new String[]{"11", "Cargo", "54", "55", "56", "641"};
        stringArrayArray[12] = new String[]{"12", "Cui", "48", "49", "50", "639"};
        stringArrayArray[13] = new String[]{"13", "Quy L\u00e3o Kame", "33", "34", "35", "564"};
        stringArrayArray[14] = new String[]{"14", "Tr\u01b0\u1edfng l\u00e3o Guru", "39", "40", "41", "566"};
        stringArrayArray[15] = new String[]{"15", "Vua Vegeta", "36", "37", "38", "563"};
        stringArrayArray[16] = new String[]{"16", "Uron", "61", "62", "63", "728"};
        stringArrayArray[17] = new String[]{"17", "B\u00f2 M\u1ed9ng", "80", "81", "82", "1142"};
        stringArrayArray[18] = new String[]{"18", "Th\u1ea7n m\u00e8o Karin", "89", "90", "91", "1209"};
        stringArrayArray[19] = new String[]{"19", "Th\u01b0\u1ee3ng \u0110\u1ebf", "86", "87", "88", "1356"};
        stringArrayArray[20] = new String[]{"20", "Th\u1ea7n V\u0169 Tr\u1ee5", "98", "99", "100", "1357"};
        stringArrayArray[21] = new String[]{"21", "B\u00e0 H\u1ea1t M\u00edt", "117", "118", "119", "1410"};
        stringArrayArray[22] = new String[]{"22", "Tr\u1ecdng t\u00e0i", "114", "115", "116", "1411"};
        stringArrayArray[23] = new String[]{"23", "Ghi danh", "120", "121", "122", "1415"};
        stringArrayArray[24] = new String[]{"24", "R\u1ed3ng Thi\u00eang", "103", "104", "105", "0"};
        stringArrayArray[25] = new String[]{"25", "L\u00ednh canh", "132", "133", "134", "1468"};
        stringArrayArray[26] = new String[]{"26", "\u0110\u1ed9c Nh\u00e3n", "144", "145", "146", "1571"};
        stringArrayArray[27] = new String[]{"27", "R\u1ed3ng Th\u1ea7n Namec", "0", "0", "0", "0"};
        stringArrayArray[28] = new String[]{"28", "C\u1eeda h\u00e0ng k\u00fd g\u1eedi", "120", "121", "122", "1415"};
        stringArrayArray[29] = new String[]{"29", "R\u1ed3ng Omega", "204", "205", "206", "2332"};
        stringArrayArray[30] = new String[]{"30", "R\u1ed3ng 2 sao", "207", "208", "209", "2333"};
        stringArrayArray[31] = new String[]{"31", "R\u1ed3ng 3 sao", "210", "211", "212", "2334"};
        stringArrayArray[32] = new String[]{"32", "R\u1ed3ng 4 sao", "213", "214", "215", "2335"};
        stringArrayArray[33] = new String[]{"33", "R\u1ed3ng 5 sao", "216", "217", "218", "2336"};
        stringArrayArray[34] = new String[]{"34", "R\u1ed3ng 6 sao", "219", "220", "221", "2337"};
        stringArrayArray[35] = new String[]{"35", "R\u1ed3ng 7 sao", "222", "223", "224", "2338"};
        stringArrayArray[36] = new String[]{"36", "R\u1ed3ng 1 sao", "225", "226", "227", "2344"};
        stringArrayArray[37] = new String[]{"37", "Bunma", "267", "268", "269", "2752"};
        stringArrayArray[38] = new String[]{"38", "Ca L\u00edch", "270", "271", "272", "1364"};
        stringArrayArray[39] = new String[]{"39", "Santa", "300", "301", "302", "2993"};
        stringArrayArray[40] = new String[]{"40", "Mab\u01b0 m\u1eadp", "297", "298", "299", "0"};
        stringArrayArray[41] = new String[]{"41", "Trung thu", "120", "121", "122", "0"};
        stringArrayArray[42] = new String[]{"42", "Qu\u1ed1c V\u01b0\u01a1ng", "442", "443", "444", "4335"};
        stringArrayArray[43] = new String[]{"43", "T\u1ed5 S\u01b0 Kaio", "448", "449", "450", "4389"};
        stringArrayArray[44] = new String[]{"44", "\u00d4sin", "433", "434", "435", "4390"};
        stringArrayArray[45] = new String[]{"45", "Kibit", "436", "437", "438", "4391"};
        stringArrayArray[46] = new String[]{"46", "Babi\u0111\u00e2y", "430", "431", "432", "4388"};
        stringArrayArray[47] = new String[]{"47", "Giu-ma \u0110\u1ea7u B\u00f2", "445", "446", "447", "4339"};
        stringArrayArray[48] = new String[]{"48", "Ng\u1ed9 Kh\u00f4ng", "462", "470", "471", "0"};
        stringArrayArray[49] = new String[]{"49", "\u0110\u01b0\u1eddng T\u0103ng", "467", "468", "469", "4544"};
        stringArrayArray[50] = new String[]{"50", "Qu\u1ea3 tr\u1ee9ng", "-1", "-1", "-1", "0"};
        stringArrayArray[51] = new String[]{"51", "D\u01b0a h\u1ea5u", "-1", "-1", "-1", "4672"};
        stringArrayArray[52] = new String[]{"52", "H\u00f9ng V\u01b0\u01a1ng", "484", "485", "486", "4678"};
        stringArrayArray[53] = new String[]{"53", "Tapion", "481", "482", "483", "4668"};
        stringArrayArray[54] = new String[]{"54", "L\u00fd Ti\u1ec3u N\u01b0\u01a1ng", "487", "488", "489", "3049"};
        stringArrayArray[55] = new String[]{"55", "Bill", "508", "509", "510", "5067"};
        stringArrayArray[56] = new String[]{"56", "Whis", "505", "506", "507", "5073"};
        stringArrayArray[57] = new String[]{"57", "Champa", "511", "512", "513", "0"};
        stringArrayArray[58] = new String[]{"58", "Vados", "530", "531", "532", "5074"};
        stringArrayArray[59] = new String[]{"59", "Tr\u1ecdng t\u00e0i", "533", "534", "535", "0"};
        stringArrayArray[60] = new String[]{"60", "Goku SSJ", "101", "57", "66", "1359"};
        stringArrayArray[61] = new String[]{"61", "Goku SSJ", "0", "523", "524", "516"};
        stringArrayArray[62] = new String[]{"62", "Potage", "621", "622", "623", "5828"};
        stringArrayArray[63] = new String[]{"63", "Jaco", "624", "625", "626", "5833"};
        stringArrayArray[64] = new String[]{"64", "Thi\u00ean S\u1ee9 Whis", "505", "506", "507", "5073"};
        stringArrayArray[65] = new String[]{"65", "Yarirobe", "77", "78", "79", "0"};
        stringArrayArray[66] = new String[]{"66", "N\u1ed3i b\u00e1nh", "766", "767", "768", "7084"};
        stringArrayArray[67] = new String[]{"67", "Mr Popo", "83", "84", "85", "2132"};
        stringArrayArray[68] = new String[]{"68", "Panchy", "787", "788", "789", "0"};
        stringArrayArray[69] = new String[]{"69", "Th\u1ecf \u0110\u1ea1i Ca", "403", "404", "405", "0"};
        stringArrayArray[70] = new String[]{"70", "Bardock", "1012", "1013", "1014", "9075"};
        stringArrayArray[71] = new String[]{"71", "Berry", "1015", "1016", "1017", "9076"};
        stringArrayArray[72] = new String[]{"72", "\u0110\u1eb7c C\u1ea7u", "1143", "1144", "1145", "10477"};
        stringArrayArray[73] = new String[]{"73", "Fide", "1062", "1063", "1064", "9493"};
        stringArrayArray[74] = new String[]{"74", "Tori-Bot", "1143", "1144", "1145", "10477"};
        stringArrayArray[75] = new String[]{"75", "Th\u1ecf \u0110\u1ecf ChiChi", "1098", "1099", "1100", "9976"};
        stringArrayArray[76] = new String[]{"76", "Granola", "2018", "2019", "2020", "15233"};
        stringArrayArray[77] = new String[]{"77", "Qu\u1ea3 tr\u1ee9ng linh th\u00fa", "1997", "1998", "1999", "15072"};
        stringArrayArray[78] = new String[]{"78", "\u00d4ng gi\u00e0 Noel", "657", "658", "659", "0"};
        stringArrayArray[79] = new String[]{"79", "C\u00e2y th\u00f4ng Noel", "2003", "2004", "2005", "0"};
        stringArrayArray[80] = new String[]{"80", "Npc", "391", "392", "393", "0"};
        stringArrayArray[81] = new String[]{"81", "Chi Chi", "1098", "1099", "1100", "9966"};
        stringArrayArray[82] = new String[]{"82", "R\u01b0\u01a1ng S\u01b0u T\u1ea7m", "1999", "1999", "1999", "15288"};
        stringArrayArray[83] = new String[]{"83", "Dr. Myuu", "258", "259", "260", "12097"};
        stringArrayArray[84] = new String[]{"84", "Xe n\u01b0\u1edbc m\u00eda", "1758", "1759", "1760", "13267"};
        stringArrayArray[85] = new String[]{"103", "Ch\u00fa B\u00e9 \u0110\u1ea7n", "844", "845", "846", "7775"};
        stringArrayArray[86] = new String[]{"104", "Kh\u00e1 B\u1ea3nH", "2028", "1066", "1067", "15273"};
        stringArrayArray[87] = new String[]{"105", "Ti\u1ebfn Bry", "2027", "253", "254", "15272"};
        stringArrayArray[88] = new String[]{"106", "Bulma T\u1ebft Nguy\u00ean \u0110\u00e1n", "1380", "1381", "1382", "10477"};
        stringArrayArray[89] = new String[]{"107", "Bill B\u00ed Ng\u00f4", "754", "755", "756", "7016"};
        stringArrayArray[90] = new String[]{"108", "Heart", "2109", "2110", "2111", "16165"};
        stringArrayArray[91] = new String[]{"109", "Bulma Bunny", "409", "410", "411", "4119"};
        stringArrayArray[92] = new String[]{"110", "Bunma R\u1ef1c R\u1ee1", "2123", "2124", "2125", "16269"};
        u = stringArrayArray;
        Ak = u.length;
        MidAutumnShop.patchNpcTemplates(u);
        DH23.patchRuinsNpcTemplates(u);
    }

    private B() {
    }
}


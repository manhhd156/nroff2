/*
 * Decompiled with CFR 0.152.
 */
package a.a.a;

import patch.MidAutumnShop;

/*
 * Renamed from a.a.a.T
 */
public final class t_0 {
    public static final String[] aF = new String[]{"id", "npc_id", "tag_name", "type_shop"};
    public static final String[][] u;
    public static final int Ak;

    static {
        String[][] stringArray = u = new String[][]{{"1", "7", "BUNMA", "0"}, {"2", "8", "DENDE", "0"}, {"3", "9", "APPULE", "0"}, {"4", "16", "URON", "0"}, {"5", "39", "SANTA_HEAD", "0"}, {"6", "21", "BUA_1H", "0"}, {"7", "21", "BUA_8H", "0"}, {"8", "21", "BUA_1M", "0"}, {"9", "39", "SANTA", "0"}, {"10", "37", "BUNMA_FUTURE", "0"}, {"11", "55", "BILL", "0"}, {"12", "39", "SANTA_RUONG", "0"}, {"13", "39", "SANTA_HSD", "0"}, {"14", "44", "OSIN", "0"}, {"15", "37", "BUNMA_LINHTHU", "0"}, {"16", "18", "KARIN", "3"}, {"17", "37", "BULMA_TL", "0"}, {"19", "103", "CHUBEDAN", "3"}, {"20", "56", "THIEN_SU", "3"}, {"21", "106", "BULMA_EVENT", "3"}, {"22", "39", "SANTA_MO_RONG_HANH_TRANG", "0"}, {"23", "39", "SANTA_HAN_SU_DUNG", "0"}, {"25", "13", "QUY_LAO", "1"}, {"26", "39", "SANTA_DANH_HIEU", "0"}, {"29", "13", "QDDN", "3"}, {"30", "39", "SANTA_GIAM_GIA_1", "0"}, {"31", "39", "SHOP_VIP", "3"}, {"32", "75", "DOI_SKILL_DE", "3"}, {"33", "81", "SHOP_CHI_CHI", "0"}, {"34", "13", "SHOP_DOI_DIEM", "3"}, {"35", "47", "SHOP_CLAN", "3"}, {"36", "55", "SHOP_SU_KIEN_VL", "3"}};
        String[][] stringArrayArray = new String[stringArray.length + 1][];
        System.arraycopy(stringArray, 0, stringArrayArray, 0, stringArray.length);
        String[] stringArray2 = new String[]{"37", "71", "SHOP_BERRY", "3"};
        stringArrayArray[stringArray.length] = stringArray2;
        u = stringArrayArray;
        Ak = u.length;
        u = MidAutumnShop.extendT(u);
        Ak = u.length;
    }

    private t_0() {
    }
}


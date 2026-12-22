/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.H;
import a.O;
import a.ai_0;
import a.bK;
import patch.PetSlotRegistry;

public final class ab {
    public H[] b;
    public bK a;
    public O L;
    public int jh;
    public int ji;
    public boolean bS;
    public int jj;
    public int jk;
    public int jl;
    public long M;
    public boolean bT;
    public int jm;
    public int jn;
    public int jo;
    public int jp;
    public int jq;
    public int jr;
    public int js;
    public int jt;
    public int ju;
    public short G = (short)-1;
    public byte var_byte_X = (byte)-1;
    public int jv;
    public boolean bU;
    public boolean bV = false;
    public String var_java_lang_String_X = "";
    public int jw;
    public byte var_byte_Y;
    public boolean bW;
    public int jx = -1;
    public int jy = -1;
    public int jz = -1;
    public int jA = -1;
    public String var_java_lang_String_Y = "";

    public ab() {
        int[] nArray = new int[18];
        nArray[4] = 600841;
        nArray[5] = 600841;
        nArray[6] = 667658;
        nArray[7] = 667658;
        nArray[8] = 3346944;
        nArray[9] = 0x331100;
        nArray[10] = 4199680;
        nArray[11] = 5052928;
        nArray[12] = 0x320033;
        nArray[13] = 0x3C0033;
        nArray[14] = 4587571;
        nArray[15] = 5046280;
        nArray[16] = 0x66000A;
        nArray[17] = 0x334400;
        int[][] nArrayArray = new int[][]{{18687, 16869, 15052, 13235, 11161, 9344}, {45824, 39168, 32768, 26112, 19712, 13056}, {0xFF7F00, 15037184, 0xCC6600, 11753728, 10046464, 0x804000}, {13500671, 12058853, 10682572, 9371827, 7995545, 0x660080}, {16711705, 15007767, 13369364, 11730962, 0x99000F, 0x80000D}};
        int[] nArray2 = new int[]{2, 1, 1, 1, 1, 1};
    }

    public final void cn() {
        this.jw = ai_0.var_a_aa_0_a.int_a(this);
    }

    public final boolean f(int n2) {
        int n3 = 0;
        while (n3 < this.b.length) {
            H h = this.b[n3];
            if (h != null && h.a.ui == 87) {
                return true;
            }
            ++n3;
        }
        return false;
    }

    public final boolean B() {
        return PetSlotRegistry.canDiscipleEquip(this.a);
    }

    public final void g(int n2, int n3, int n4, int n5) {
        this.jx = n2;
        this.jy = n3;
        this.jz = n4;
        this.jA = n5;
    }
}


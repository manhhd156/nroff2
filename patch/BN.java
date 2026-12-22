/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.aA;
import a.aE;
import a.aa_0;
import a.ai_0;
import a.ao_0;
import a.bl_0;
import a.c_0;
import patch.BG;
import patch.BrolyWorldBossNotice394;
import patch.CC;
import patch.CR;
import patch.ChilledLock;
import patch.FutureBlackChain;
import patch.GC;
import patch.GalaxyWarriorChain;
import patch.NamekSquadWorldChain;
import patch.RabbitWorldBossHub;
import patch.WorldBossNativeClock;

public final class BN
implements aE {
    private static final BN INSTANCE = new BN();
    private static final int PAGE_1 = 9101;
    private static final int PAGE_2 = 9102;
    private static final int PAGE_3 = 9103;
    private static boolean bossMode;
    private static O backupFriends;

    private BN() {
    }

    private static String mapName(int n2) {
        switch (n2) {
            case 92: {
                return "Th\u00e0nh ph\u1ed1 ph\u00eda \u0111\u00f4ng";
            }
            case 93: {
                return "Th\u00e0nh ph\u1ed1 ph\u00eda nam";
            }
            case 94: {
                return "\u0110\u1ea3o Bal\u00ea";
            }
            case 96: {
                return "Cao nguy\u00ean";
            }
            case 97: {
                return "Th\u00e0nh ph\u1ed1 ph\u00eda b\u1eafc";
            }
            case 98: {
                return "Ng\u1ecdn n\u00fai ph\u00eda b\u1eafc";
            }
            case 103: {
                return "\u0110\u1ea1i l\u1ed9 giao chi\u1ebfn";
            }
            case 105: {
                return "C\u00e1nh \u0111\u1ed3ng tuy\u1ebft";
            }
            case 106: {
                return "R\u1eebng tuy\u1ebft";
            }
            case 107: {
                return "N\u00fai tuy\u1ebft";
            }
            case 108: {
                return "D\u00f2ng s\u00f4ng b\u0103ng";
            }
            case 109: {
                return "R\u1eebng b\u0103ng";
            }
            case 110: {
                return "Hang b\u0103ng";
            }
            case 163: {
                return "L\u00e0ng Plant nguy\u00ean th\u1ee7y";
            }
        }
        return "map " + n2;
    }

    private static String remain(long l2) {
        if (l2 <= 0L) {
            return "ch\u01b0a xu\u1ea5t hi\u1ec7n";
        }
        long l3 = l2 - WorldBossNativeClock.nowMillis();
        if (l3 <= 0L) {
            return "s\u1eafp xu\u1ea5t hi\u1ec7n";
        }
        long l4 = (l3 + 999L) / 1000L;
        long l5 = l4 / 60L;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(l5).append(':');
        if ((l4 %= 60L) < 10L) {
            stringBuffer.append('0');
        }
        stringBuffer.append(l4);
        return stringBuffer.toString();
    }

    private static String frostPage() {
        int n2 = CR.currentStage();
        String string = BN.mapName(CR.currentMap());
        String string2 = BN.remain(CR.respawnAt());
        StringBuffer stringBuffer = new StringBuffer("Boss th\u1ebf gi\u1edbi (1/3)");
        if (n2 == 1) {
            stringBuffer.append("\nFrost 1 - ").append(string);
        } else if (n2 > 1) {
            stringBuffer.append("\nFrost 1 - \u0111\u00e3 h\u1ea1");
        } else {
            stringBuffer.append("\nFrost 1 - ").append(string2);
        }
        if (n2 == 2) {
            stringBuffer.append("\nFrost 2 - ").append(string);
        } else if (n2 > 2) {
            stringBuffer.append("\nFrost 2 - \u0111\u00e3 h\u1ea1");
        } else if (n2 == 1) {
            stringBuffer.append("\nFrost 2 - ch\u1edd Frost 1");
        } else {
            stringBuffer.append("\nFrost 2 - ch\u1edd chu\u1ed7i");
        }
        if (n2 == 3) {
            stringBuffer.append("\nFrost 3 - ").append(string);
        } else if (n2 == 1) {
            stringBuffer.append("\nFrost 3 - ch\u1edd Frost 1");
        } else if (n2 == 2) {
            stringBuffer.append("\nFrost 3 - ch\u1edd Frost 2");
        } else {
            stringBuffer.append("\nFrost 3 - ch\u1edd chu\u1ed7i");
        }
        return stringBuffer.toString();
    }

    private static String blackPage() {
        StringBuffer stringBuffer = new StringBuffer("Boss th\u1ebf gi\u1edbi (2/3)");
        int n2 = GC.currentStage();
        if (n2 > 0) {
            stringBuffer.append("\nCooler V\u00e0ng - ").append(BN.mapName(GC.currentMap()));
        } else {
            stringBuffer.append("\nCooler V\u00e0ng - ").append(BN.remain(GC.respawnAt()));
        }
        int n3 = BG.currentStage();
        if (n3 == 1) {
            stringBuffer.append("\nBlack Goku - ").append(BN.mapName(BG.currentMap()));
            stringBuffer.append("\nSuper Black Goku - ch\u1edd Black Goku");
        } else if (n3 == 2) {
            stringBuffer.append("\nBlack Goku - \u0111\u00e3 h\u1ea1");
            stringBuffer.append("\nSuper Black Goku - ").append(BN.mapName(BG.currentMap()));
        } else {
            stringBuffer.append("\nBlack Goku - ").append(BN.remain(BG.respawnAt()));
            stringBuffer.append("\nSuper Black Goku - ch\u1edd chu\u1ed7i");
        }
        stringBuffer.append(FutureBlackChain.statusLine());
        return stringBuffer.toString();
    }

    private static String chilledPage() {
        StringBuffer stringBuffer = new StringBuffer("Boss th\u1ebf gi\u1edbi (3/3)");
        if (BG.whiteAlive()) {
            stringBuffer.append("\nBlack Goku SSJ White - \u0110\u1ea1i l\u1ed9 giao chi\u1ebfn");
        } else {
            stringBuffer.append("\nBlack Goku SSJ White - ").append(BN.remain(BG.whiteRespawnAt()));
        }
        int n2 = ChilledLock.currentStage();
        if (n2 == 1) {
            stringBuffer.append("\nChilled - ").append(BN.mapName(ChilledLock.currentMap()));
            stringBuffer.append("\nChilled c\u1ea5p 2 - ch\u1edd Chilled");
        } else if (n2 == 2) {
            stringBuffer.append("\nChilled - \u0111\u00e3 h\u1ea1");
            stringBuffer.append("\nChilled c\u1ea5p 2 - ").append(BN.mapName(ChilledLock.currentMap()));
        } else {
            long l2 = ChilledLock.respawnAt();
            if (l2 > 0L) {
                stringBuffer.append("\nChilled - h\u1ed3i sinh sau ").append(BN.remain(l2));
            } else {
                stringBuffer.append("\nChilled - ch\u01b0a m\u1edf kh\u00f3a/ch\u01b0a xu\u1ea5t hi\u1ec7n");
            }
            stringBuffer.append("\nChilled c\u1ea5p 2 - ch\u1edd Chilled");
        }
        return BrolyWorldBossNotice394.appendAfterMui(RabbitWorldBossHub.append(stringBuffer.toString()));
    }

    private static bl_0 closeButton() {
        return new bl_0("\u0110\u00f3ng", ai_0.var_a_ai_0_b, 8882, null);
    }

    private static bl_0 pageButton(String string, int n2) {
        return new bl_0(string, INSTANCE, n2, null);
    }

    private static void showPage(int n2) {
        if (n2 <= 1) {
            ai_0.b(BN.frostPage(), BN.closeButton(), BN.pageButton("Trang sau", 9102));
        } else if (n2 == 2) {
            ai_0.b(BN.blackPage(), BN.pageButton("Trang tr\u01b0\u1edbc", 9101), BN.pageButton("Trang sau", 9103));
        } else {
            ai_0.b(BN.chilledPage(), BN.pageButton("Trang tr\u01b0\u1edbc", 9102), BN.closeButton());
        }
    }

    public static void show() {
        aa_0 aa_02 = ai_0.var_a_aa_0_a;
        if (aa_02 != null) {
            O o;
            BN.onClose(aa_02);
            backupFriends = aa_02.var_a_O_D;
            aa_02.var_a_O_D = o = new O("boss world friend list");
            BN.addLines(o, BN.frostPage());
            BN.addLines(o, BN.coolerPage());
            BN.addLines(o, BN.blackPageNoGold());
            BN.addLines(o, BN.chilledPage());
            BN.addLines(o, NamekSquadWorldChain.statusLine());
            BN.addLines(o, GalaxyWarriorChain.statusLine());
            aa_02.be();
            bossMode = true;
        }
    }

    public void a(int n2, Object object) {
        if (n2 == 9200) {
            ai_0.f((String)object);
            return;
        }
        if (n2 == 9101) {
            BN.showPage(1);
        } else if (n2 == 9102) {
            BN.showPage(2);
        } else if (n2 == 9103) {
            BN.showPage(3);
        }
    }

    private static String coolerPage() {
        int n2 = CC.currentStage();
        StringBuffer stringBuffer = new StringBuffer("Boss th\u1ebf gi\u1edbi - Cooler");
        if (n2 == 1) {
            stringBuffer.append("\nCooler 1 - ");
            stringBuffer.append(BN.mapName(CC.currentMap()));
            stringBuffer.append("\nCooler 2 - ch\u1edd Cooler 1");
            stringBuffer.append("\nCooler V\u00e0ng - ch\u1edd Cooler 2");
        } else if (n2 == 2) {
            stringBuffer.append("\nCooler 1 - \u0111\u00e3 h\u1ea1");
            stringBuffer.append("\nCooler 2 - ");
            stringBuffer.append(BN.mapName(CC.currentMap()));
            stringBuffer.append("\nCooler V\u00e0ng - ch\u1edd Cooler 2");
        } else if (n2 == 3) {
            stringBuffer.append("\nCooler 1 - \u0111\u00e3 h\u1ea1");
            stringBuffer.append("\nCooler 2 - \u0111\u00e3 h\u1ea1");
            stringBuffer.append("\nCooler V\u00e0ng - ");
            stringBuffer.append(BN.mapName(CC.currentMap()));
        } else {
            stringBuffer.append("\nCooler 1 - ");
            stringBuffer.append(BN.remain(CC.respawnAt()));
            stringBuffer.append("\nCooler 2 - ch\u1edd chu\u1ed7i");
            stringBuffer.append("\nCooler V\u00e0ng - ch\u1edd chu\u1ed7i");
        }
        return stringBuffer.toString();
    }

    private static void addLines(O o, String string) {
        if (o != null && string != null) {
            int n2 = 0;
            boolean bl2 = true;
            for (int i = 0; i <= string.length(); ++i) {
                if (i != string.length() && string.charAt(i) != '\n') continue;
                if (bl2) {
                    bl2 = false;
                } else if (i > n2) {
                    String string2;
                    String string3;
                    String string4 = string.substring(n2, i);
                    int n3 = string4.indexOf(" - ");
                    if (n3 >= 0) {
                        string3 = string4.substring(0, n3);
                        string2 = string4.substring(n3 + 3);
                    } else {
                        string3 = string4;
                        string2 = "";
                    }
                    ao_0 ao_02 = new ao_0(string2);
                    c_0 c_02 = new c_0();
                    c_02.var_java_lang_String_h = string3;
                    c_02.aA = -1;
                    c_02.aB = BN.headPartFor(string3);
                    ao_02.p = c_02;
                    ao_02.ec = true;
                    o.b(ao_02);
                }
                n2 = i + 1;
            }
        }
    }

    public static boolean active() {
        return bossMode;
    }

    public static String title() {
        if (bossMode) {
            return "Th\u00f4ng b\u00e1o boss th\u1ebf gi\u1edbi";
        }
        return aA.cN;
    }

    public static void onClose(aa_0 aa_02) {
        if (bossMode) {
            if (aa_02 != null && backupFriends != null) {
                aa_02.var_a_O_D = backupFriends;
            }
            bossMode = false;
            backupFriends = null;
        }
    }

    private static int iconFor(String string) {
        if (string.startsWith("Cooler V\u00e0ng")) {
            return 6587;
        }
        if (string.startsWith("Cooler 1")) {
            return 3145;
        }
        if (string.startsWith("Cooler 2")) {
            return 3177;
        }
        return -1;
    }

    private static String blackPageNoGold() {
        int n2;
        String string = BN.blackPage();
        int n3 = string.indexOf(10);
        if (n3 >= 0 && (n2 = string.indexOf(10, n3 + 1)) >= 0) {
            return string.substring(0, n3) + string.substring(n2);
        }
        return string;
    }

    private static int headPartForOriginal(String string) {
        if (string.startsWith("S\u1ed1 4")) {
            return 168;
        }
        if (string.startsWith("Frost 1")) {
            return 493;
        }
        if (string.startsWith("Frost 2")) {
            return 496;
        }
        if (string.startsWith("Frost 3")) {
            return 499;
        }
        if (string.startsWith("Cooler V\u00e0ng")) {
            return 709;
        }
        if (string.startsWith("Cooler 1")) {
            return 317;
        }
        if (string.startsWith("Cooler 2")) {
            return 320;
        }
        if (string.startsWith("Black Goku SSJ White")) {
            return 906;
        }
        if (string.startsWith("Super Black Goku")) {
            return 553;
        }
        if (string.startsWith("Black Goku")) {
            return 1627;
        }
        if (string.startsWith("Chilled c\u1ea5p 2")) {
            return 1021;
        }
        if (string.startsWith("Chilled")) {
            return 1024;
        }
        return GalaxyWarriorChain.headPartForStatus(FutureBlackChain.headPartForStatus(RabbitWorldBossHub.headPart(string), string), string);
    }

    private static int headPartFor(String string) {
        int n2 = BrolyWorldBossNotice394.muiOrBrolyNativeHead(string);
        if (n2 != 0) {
            return n2;
        }
        if (string != null && string.startsWith("Vegeta Ultra Ego")) {
            return 2102;
        }
        return BN.headPartForOriginal(string);
    }
}


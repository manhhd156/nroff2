package patch;

import a.O;
import a.aE;
import a.aa_0;
import a.bl_0;
import java.lang.reflect.Field;

/**
 * Bấm vào boss đang sống trong bảng "Thông báo boss thế giới" để bay thẳng tới map và khu có boss.
 *
 * Bay bằng tàu Capsule gốc nên vẫn bị khoá theo nhiệm vụ. Các map đặc biệt (Căn cứ bí mật,
 * Đấu Trường Sức Mạnh, Cereal, Vampa) đi bằng đúng điểm vào gốc.
 * Menu này cũng có nút chọn độ khó boss, xem patch/WorldDifficulty.java.
 *
 * Được gọi từ class gốc qua bytecode hook, xem build/hooks/BossTeleportHook.java
 * (các hàm aa.btXxx() cũng do hook đó thêm vào).
 */
public final class BossTeleport implements aE {
    private static final int SECRET_BASE = 213;
    private static final int POWER_ARENA = 211;
    private static final int CEREAL = 212;
    private static final int VAMPA = 214;
    private static final int ZAMASU_ROAD = 210;
    private static final int WHITE_ROAD = 103;

    /** Boss không chia khu: khu nào cũng gặp. */
    private static final int ANY_ZONE = -1;
    /** Đáp cách chỗ boss đứng một đoạn để không bị đánh ngay. */
    private static final int LANDING_GAP = 120;
    /** Quá thời gian này mà chưa tới map thì coi như chuyến bay đã huỷ. */
    private static final long TRIP_MS = 30000L;

    private static int tripMap = -1;
    private static int tripZone;
    private static long tripEnds;

    private final aa_0 panel;
    private final int boss;
    private final int map;
    private final int zone;

    private BossTeleport(aa_0 panel, int boss, int map, int zone) {
        this.panel = panel;
        this.boss = boss;
        this.map = map;
        this.zone = zone;
    }

    // ---------- Gọi từ class gốc ----------

    /** Người chơi bấm vào 1 dòng của bảng boss. */
    public static void click(aa_0 panel) {
        int row = aa_0.btRow(panel);
        if (row < 0 || row >= aa_0.btCount(panel)) return;
        String name = aa_0.btName(panel, row);
        BossTeleport target = null;
        try {
            target = find(panel, name, order(panel, row, name), aa_0.btStatus(panel, row));
        } catch (Throwable e) {
            System.out.println(">> BOSS TELEPORT: " + name + " " + e);
        }
        O menu = new O("boss teleport");
        if (target == null) DH23Access.message(name + ": " + aa_0.btStatus(panel, row));
        else menu.addElement(new bl_0("Bay tới\nchỗ boss", target, 1, null));
        WorldDifficulty.addButton(menu, panel);
        aa_0.btMenu(panel, menu);
    }

    /** Vừa tải xong map: trả về khu sẽ vào. */
    public static int zoneOnArrival(int map, int zone) {
        boolean arrived = map == tripMap && System.currentTimeMillis() < tripEnds;
        tripMap = -1;
        return arrived ? tripZone : zone;
    }

    public void a(int action, Object unused) {
        if (!ScreenCustomButtons.alive()) {
            DH23Access.message("Không thể bay lúc này");
            return;
        }
        if (OfflineZone.currentMap() == map) {
            if (zone == ANY_ZONE || zone == OfflineZone.current()) {
                DH23Access.message("Boss đang ở ngay khu này");
            } else if (SwitchCooldown.beginZoneChange(zone)) {
                // Như chọn khu trong bảng "Đổi khu vực"
                aa_0.btClose(panel);
                OfflineZone.selectIndex(zone);
            }
            return;
        }
        if (NamekCycle.blockNativeCapsule()) return;
        aa_0.btClose(panel);
        tripMap = map;
        tripZone = zone == ANY_ZONE ? 0 : zone;
        tripEnds = System.currentTimeMillis() + TRIP_MS;
        travel();
    }

    private void travel() {
        boolean ok = true;
        if (map == SECRET_BASE) ok = BeastSecretBase.gatedTravel(map, 480, 504);
        else if (map == POWER_ARENA) ok = KKRBridge.teleport(map, 360, 480);
        else if (map == CEREAL) ok = KKRBridge.teleport(map, EgoIntroView.entryX(), EgoIntroView.entryY());
        else if (map == VAMPA) KKRBridge.capsuleTravel(map, 1000, 456);
        else KKRBridge.capsuleTravel(map, landingX(), 5);
        if (!ok) {
            tripMap = -1;
            DH23Access.message("Không thể bay lúc này");
        }
    }

    // ---------- Tìm boss ----------

    /** Boss của dòng đang bấm, null = chưa xuất hiện / đã chết / chưa tới lượt. */
    private static BossTeleport find(aa_0 p, String name, int order, String status) {
        if (name.equals("Frost 1")) return stage(p, CR.currentStage(), 1, -30001, CR.currentMap());
        if (name.equals("Frost 2")) return stage(p, CR.currentStage(), 2, -30002, CR.currentMap());
        if (name.equals("Frost 3")) return stage(p, CR.currentStage(), 3, -30003, CR.currentMap());
        if (name.equals("Cooler 1")) return stage(p, CC.currentStage(), 1, -30011, CC.currentMap());
        if (name.equals("Cooler 2")) return stage(p, CC.currentStage(), 2, -30012, CC.currentMap());
        if (name.equals("Cooler Vàng")) return stage(p, CC.currentStage(), 3, -30010, CC.currentMap());
        if (name.equals("Super Black Goku")) return stage(p, BG.currentStage(), 2, -30102, BG.currentMap());
        if (name.equals("Black Goku SSJ White")) return alive(p, BG.whiteAlive(), -30103, WHITE_ROAD);
        if (name.equals("Black Goku")) {
            // Dòng thứ 2 cùng tên là Black Goku ở tương lai, sau khi Zamasu bị hạ
            return order == 0 ? stage(p, BG.currentStage(), 1, -30101, BG.currentMap())
                    : stage(p, FutureBlackChain.currentStage(), 2, -30113, ZAMASU_ROAD);
        }
        if (name.equals("Zamasu + Black Goku")) return stage(p, FutureBlackChain.currentStage(), 1, -30112, ZAMASU_ROAD);
        if (name.equals("Black Goku Rose")) return stage(p, FutureBlackChain.currentStage(), 3, -30111, ZAMASU_ROAD);
        if (name.equals("Chilled")) return stage(p, ChilledLock.currentStage(), 1, -30201, ChilledLock.currentMap());
        if (name.equals("Chilled cấp 2")) return stage(p, ChilledLock.currentStage(), 2, -30202, ChilledLock.currentMap());
        if (name.equals("Thỏ đại ca")) return alive(p, RabbitWorldBoss.isAlive(), -30110, RabbitWorldBoss.currentMap());
        if (name.equals("Thỏ đại ca 2")) return alive(p, RabbitWorldBoss2.isAlive(), -30114, RabbitWorldBoss2.currentMap());
        if (name.equals("Thỏ đại ca 3")) return alive(p, RabbitWorldBoss3.isAlive(), -30115, RabbitWorldBoss3.currentMap());
        if (name.equals("Khỉ Đột")) return alive(p, GiantApeBoss.isAlive(), -30116, GiantApeBoss.currentMap());
        if (name.equals("Sói Hẹc Quyn")) return alive(p, WolfHerculeBoss.isAlive(), -30117, WolfHerculeBoss.currentMap());
        if (name.equals("Gohan Beast"))
            return GohanBeastWorldBoss.isAlive() ? at(p, -30118, SECRET_BASE, GohanBeastWorldBoss.currentZone()) : null;
        if (name.equals("Goku Matered UI"))
            return GokuMuiWorldBoss.isAlive() ? at(p, -30119, POWER_ARENA, GokuMuiWorldBoss.currentZone()) : null;
        if (name.equals("Broly DBS")) return BrolyWorldBoss214.isDefeated() ? null : at(p, -30214, VAMPA, ANY_ZONE);
        if (name.equals("Vegeta Ultra Ego")) {
            // Phải nói chuyện với Bill để thách đấu trước, sau đó dòng này mới ghi "... ở khu N"
            int at = status.lastIndexOf("khu ");
            return at < 0 ? null : at(p, -30402, CEREAL, Integer.parseInt(status.substring(at + 4).trim()));
        }
        if (name.equals("Số 4")) {
            int stage = NamekSquadWorldChain.currentStage();
            return stage > 4 ? null : at(p, -30210 - stage, NamekSquadWorldChain.currentMap(),
                    hidden(NamekSquadWorldChain.class, "zoneId"));
        }
        if (name.equals("Bojack") || name.equals("Super Bojack")) {
            boolean isSuper = name.startsWith("Super");
            if (hidden(GalaxyWarriorChain.class, "phase") != (isSuper ? 1 : 0)) return null;
            return at(p, isSuper ? -30225 : -30224, hidden(GalaxyWarriorChain.class, isSuper ? "superMap" : "groupMap"),
                    hidden(GalaxyWarriorChain.class, isSuper ? "superZone" : "groupZone"));
        }
        return null;
    }

    private static BossTeleport stage(aa_0 p, int current, int wanted, int boss, int map) {
        return alive(p, current == wanted, boss, map);
    }

    private static BossTeleport alive(aa_0 p, boolean alive, int boss, int map) {
        return alive ? at(p, boss, map, OfflineZone.bossZoneFor(boss, map)) : null;
    }

    private static BossTeleport at(aa_0 p, int boss, int map, int zone) {
        return map < 0 ? null : new BossTeleport(p, boss, map, zone);
    }

    /** Dòng này là dòng thứ mấy (từ 0) trong các dòng cùng tên. */
    private static int order(aa_0 panel, int row, String name) {
        int n = 0;
        for (int i = 0; i < row; i++) if (name.equals(aa_0.btName(panel, i))) n++;
        return n;
    }

    /** Field static int private của chuỗi boss. */
    private static int hidden(Class owner, String field) {
        try {
            Field f = owner.getDeclaredField(field);
            f.setAccessible(true);
            return f.getInt(null);
        } catch (Exception e) {
            throw new IllegalStateException(owner.getName() + "." + field + " " + e);
        }
    }

    /** Hoành độ đáp xuống: gần chỗ boss xuất hiện ghi trong bảng boss gốc (a.a.d). */
    private int landingX() {
        try {
            Field f = Class.forName("a.a.d").getDeclaredField("a");
            f.setAccessible(true);
            Object[] all = (Object[]) f.get(null);
            for (int i = 0; i < all.length; i++) {
                if (all[i] == null || number(all[i], "vN") != boss) continue;
                int x = number(all[i], "cp") - LANDING_GAP;
                if (x >= LANDING_GAP) return x;
            }
        } catch (Throwable e) {
            System.out.println(">> BOSS TELEPORT: landing " + e);
        }
        return 300;
    }

    private static int number(Object owner, String field) throws Exception {
        Field f = owner.getClass().getDeclaredField(field);
        f.setAccessible(true);
        return f.getInt(owner);
    }
}

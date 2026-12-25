package patch;

import a.O;
import a.a.H;
import a.a.w_0;
import a.am;
import a.ba;
import a.bv_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * Tháp vô tận: mỗi tầng một boss, càng lên cao càng mạnh, không có tầng cuối. Lưu theo từng nhân vật.
 *
 * Vào từ menu của Bà Hạt Mít trong Võ đài Hạt Mít (map 112), đánh ngay trên sàn đấu đó.
 *   - Mỗi tầng có 3 phút. Qua tầng thì hồi đầy HP / KI rồi 3 giây sau boss tầng kế tiếp xuất hiện.
 *   - Cứ 5 tầng là một mốc: nhận thưởng 1 lần (xem reward()) và là điểm lưu, lần sau leo tiếp từ đó.
 *   - Chết, hết giờ, rời võ đài hoặc bấm "Dừng leo" thì kết thúc lượt; tầng cao nhất đã qua là kỷ lục.
 *
 * Boss là 1 dòng thêm vào bảng boss gốc (a.a.d), mỗi tầng đổi tên / hình / HP / sát thương. Bảng gốc
 * tự gọi boss ra, điều khiển và tính sát thương; ở đây chỉ trả lời "lúc này boss có được ra không".
 *
 * Được gọi từ patch/DeathArena qua bytecode hook, xem build/hooks/InfiniteTowerHook.java
 * (các hàm DeathArena.itXxx() cũng do hook đó thêm vào).
 */
public final class InfiniteTower {
    private static final int MAP = 112;
    private static final int BOSS_ID = -31500;
    private static final int PLAYER_X = 401;
    private static final int BOSS_X = 535;
    private static final int FLOOR_Y = 336;

    private static final int STEP = 5;
    private static final long PREP_MS = 3000L;
    private static final long FIGHT_MS = 180000L;
    /** Quá thời gian này mà boss chưa ra thì dừng, không bắt người chơi đứng chờ. */
    private static final long SPAWN_MS = 10000L;

    /** Tầng 1; mỗi tầng HP +12%, sát thương +7%. Tầng 50: 129 triệu / 137 nghìn, tầng 100: 37 tỷ / 4 triệu. */
    private static final long BASE_HP = 500000L;
    private static final int HP_GROWTH = 12;
    private static final long MAX_HP = 10000000000000000L;
    private static final long BASE_DAMAGE = 5000L;
    private static final int DAMAGE_GROWTH = 7;
    private static final long MAX_DAMAGE = 1500000000L;

    /** Boss theo tầng, hết danh sách thì quay lại từ đầu. Hình là {đầu, thân, chân} của boss gốc. */
    private static final String[] NAMES = {
        "Kuku", "Mập Đầu Đinh", "Rambo", "Số 4", "Tiểu đội trưởng",
        "Fide đại ca 1", "Fide đại ca 2", "Android 19", "Dr.Kôrê", "Fide đại ca 3",
        "Android 15", "Android 14", "Android 13", "Póc", "Píc",
        "King Kong", "Xên Bọ Hung cấp 1", "Xên Bọ Hung cấp 2", "Pui Pui", "Xên Bọ Hung hoàn thiện",
        "Yacôn", "Drabura", "Mabư", "Broly", "Super Broly",
        "Cooler 1", "Cooler 2", "Chilled", "Super Black Goku", "Cooler Vàng"
    };
    private static final int[][] LOOKS = {
        {159, 160, 161}, {165, 166, 167}, {162, 163, 164}, {168, 169, 170}, {180, 181, 182},
        {183, 184, 185}, {186, 187, 188}, {249, 250, 251}, {255, 256, 257}, {189, 190, 191},
        {261, 262, 263}, {246, 247, 248}, {252, 253, 254}, {240, 241, 242}, {237, 238, 239},
        {243, 244, 245}, {228, 229, 230}, {231, 232, 233}, {451, 452, 453}, {234, 235, 236},
        {415, 416, 417}, {418, 419, 420}, {297, 298, 299}, {291, 292, 293}, {294, 295, 296},
        {317, 318, 319}, {320, 321, 322}, {1024, 1025, 1026}, {553, 551, 552}, {709, 710, 711}
    };
    /** {chiêu, cấp, hồi chiêu ms, % sát thương}. Chiêu 0 / 4 đánh gần, 1 / 3 / 5 là chưởng. */
    private static final int[][] SKILLS = {
        {0, 1, 500, 100}, {0, 3, 900, 120}, {4, 2, 700, 120}, {3, 3, 2000, 150}, {1, 2, 2500, 180}, {5, 4, 3000, 220}
    };

    /** Đá nâng cấp 220-224, Ngọc Rồng 1-7 sao 14-20, Hematite / Dùi đục / Đá mài, Capsule Hủy Diệt. */
    private static final int STONE = 220;
    private static final int STONES = 5;
    private static final int DRAGON_BALL = 14;
    private static final int DRAGON_BALLS = 7;
    private static final int[] CRAFT = {1423, 1438, 1439};
    private static final int CAPSULE = 2000;

    private static final String KEY = "tower_v1";
    private static final int VERSION = 1;

    private static final int MENU_NONE = 0;
    /** Menu gốc của võ đài, có thêm nút Tháp vô tận ở cuối. */
    private static final int MENU_ARENA = 1;
    private static final int MENU_TOWER = 2;
    private static final int MENU_CLIMBING = 3;

    private static int npc = -1;
    private static int menu;
    private static int towerButton;
    private static boolean claimButton;

    private static String owner;
    /** Tầng cao nhất đã qua. */
    private static int record;
    /** Mốc cao nhất đã nhận thưởng. */
    private static int claimed;

    /** Tầng đang đánh, 0 = không leo tháp. */
    private static int floor;
    private static long prepEnds;
    private static boolean fighting;
    private static long spawnBy;
    private static long fightEnds;
    private static int warned;
    private static Object boss;

    private InfiniteTower() {
    }

    // ---------- Gọi từ DeathArena ----------

    /** Mỗi khung hình, trước khi bảng boss gốc gọi / dọn boss. */
    public static void tick() {
        if (floor == 0) return;
        try {
            load();
            if (floor == 0) return;
            if (ba.pU != MAP) {
                stop("Bạn đã rời tháp");
            } else if (!DeathArena.itPlayerAlive()) {
                stop("Bạn đã gục ở tầng " + floor);
            } else {
                climb(System.currentTimeMillis());
            }
        } catch (Throwable e) {
            System.out.println(">> TOWER: " + e);
            stop("Tháp gặp lỗi, đã dừng leo");
        }
    }

    /** Bảng boss gốc hỏi boss `id` có được ở map này không. */
    public static boolean allowed(boolean allowed, int id, int map) {
        return id == BOSS_ID ? floor > 0 && fighting && !bossDead() && map == MAP : allowed;
    }

    /** Bấm vào NPC. true = đang leo tháp, đã hiện menu riêng. */
    public static boolean onNpcOpen(byte[] data) {
        menu = MENU_NONE;
        if (data == null || data.length < 2 || ba.pU != MAP) return false;
        npc = (data[0] & 0xFF) << 8 | data[1] & 0xFF;
        if (floor == 0) return false;
        show(MENU_CLIMBING, new String[]{"Dừng leo\ntháp", "Leo tiếp"},
                "Ngươi đang ở tầng " + floor + " của Tháp vô tận.");
        return true;
    }

    /** Menu võ đài sắp hiện: thêm nút Tháp vô tận vào cuối. */
    public static String[] arenaMenu(String[] labels) {
        String[] result = new String[labels.length + 1];
        System.arraycopy(labels, 0, result, 0, labels.length);
        towerButton = labels.length;
        result[towerButton] = "Tháp\nvô tận";
        menu = MENU_ARENA;
        return result;
    }

    /** Chọn 1 nút trong menu NPC. true = đã xử lý. */
    public static boolean onNpcSelect(int map, int button) {
        int from = menu;
        menu = MENU_NONE;
        if (map != MAP || from == MENU_NONE) return false;
        if (from == MENU_ARENA) {
            if (button != towerButton) return false;
            openMenu();
        } else if (from == MENU_CLIMBING) {
            if (button == 0 && floor > 0) stop("Đã dừng leo tháp");
        } else if (button == 0) {
            start();
        } else if (button == 1 && claimButton) {
            claim();
        }
        return true;
    }

    // ---------- Menu ----------

    private static void openMenu() {
        load();
        int next = claimed + STEP;
        claimButton = next <= record;
        String go = "Leo từ\ntầng " + firstFloor();
        String[] labels = claimButton ? new String[]{go, "Nhận thưởng\nmốc " + next, "Từ chối"} : new String[]{go, "Từ chối"};
        show(MENU_TOWER, labels, "Tháp vô tận: mỗi tầng một boss, càng cao càng mạnh.\n"
                + (record == 0 ? "Ngươi chưa có kỷ lục." : "Kỷ lục của ngươi: tầng " + record + ".")
                + "\nThưởng mốc " + next + ": " + describe(next));
    }

    private static void show(int kind, String[] labels, String text) {
        bv_0 owner = am.a((short) npc);
        if (owner == null) return;
        menu = kind;
        am.a(labels, owner);
        KKRBridge.npcMenuText(text, owner);
    }

    // ---------- Leo tháp ----------

    /** Leo tiếp từ sau mốc cao nhất đã qua. */
    private static int firstFloor() {
        return record / STEP * STEP + 1;
    }

    private static void start() {
        load();
        if (floor > 0 || ba.pU != MAP || !DeathArena.itPlayerAlive()) return;
        if (DeathArena.isActive()) {
            DH23Access.message("Hãy đánh xong trận võ đài trước");
            return;
        }
        DeathArena.positionPlayer(PLAYER_X, FLOOR_Y);
        prepare(firstFloor());
    }

    private static void prepare(int next) {
        floor = next;
        fighting = false;
        boss = null;
        prepEnds = System.currentTimeMillis() + PREP_MS;
        KKRBridge.cdrdFullRestore();
        DH23Access.message("Tầng " + floor + ": " + bossName(floor) + " - HP " + amount(hp(floor)));
    }

    private static void climb(long now) throws Exception {
        if (!fighting) {
            if (now < prepEnds) return;
            setUpBoss();
            fighting = true;
            warned = 0;
            spawnBy = now + SPAWN_MS;
            return;
        }
        // Trước findBoss(): boss chết thì bảng gốc xoá ngay, không được để boss khác thế chỗ
        if (bossDead()) {
            win();
            return;
        }
        // Đổi khu thì boss cũ biến mất khi còn HP: bảng gốc gọi lại boss mới đầy HP, không tính là thắng
        Object actor = findBoss();
        if (actor != null) {
            if (boss == null) fightEnds = now + FIGHT_MS;
            boss = actor;
        }
        if (boss == null) {
            if (now >= spawnBy) stop("Boss không xuất hiện, đã dừng leo tháp");
            return;
        }
        long left = fightEnds - now;
        if (left <= 0L) {
            stop("Hết giờ ở tầng " + floor);
        } else if (left <= 10000L && warned < 2) {
            warned = 2;
            DH23Access.message("Còn 10 giây!");
        } else if (left <= 60000L && warned < 1) {
            warned = 1;
            DH23Access.message("Còn 1 phút");
        }
    }

    private static void win() {
        if (floor > record) {
            record = floor;
            store();
        }
        if (floor % STEP == 0 && claimed < floor) claim();
        prepare(floor + 1);
    }

    private static void stop(String reason) {
        floor = 0;
        fighting = false;
        boss = null;
        DH23Access.message(reason + ". Kỷ lục: tầng " + record);
    }

    private static boolean bossDead() {
        return boss != null && DeathArena.itHp(boss) <= 0L;
    }

    private static Object findBoss() {
        O actors = am.U;
        for (int i = 0; i < actors.size(); i++) {
            Object actor = actors.elementAt(i);
            if (actor != null && DeathArena.itBossId(actor) == BOSS_ID) return actor;
        }
        return null;
    }

    // ---------- Boss ----------

    private static String bossName(int floor) {
        return NAMES[(floor - 1) % NAMES.length];
    }

    private static long hp(int floor) {
        return grow(BASE_HP, HP_GROWTH, MAX_HP, floor);
    }

    private static long damage(int floor) {
        return grow(BASE_DAMAGE, DAMAGE_GROWTH, MAX_DAMAGE, floor);
    }

    private static long grow(long value, int percent, long max, int floor) {
        for (int i = 1; i < floor && value < max; i++) value += value * percent / 100L;
        return Math.min(value, max);
    }

    /** Ghi boss của tầng này vào bảng boss gốc. */
    private static void setUpBoss() throws Exception {
        Object row = bossRow();
        int[] look = LOOKS[(floor - 1) % LOOKS.length];
        set(row, "r", "Tầng " + floor + " - " + bossName(floor));
        set(row, "aB", new Integer(look[0]));
        set(row, "aD", new Integer(look[1]));
        set(row, "aC", new Integer(look[2]));
        set(row, "B", new Long(hp(floor)));
        set(row, "vR", new Integer((int) damage(floor)));
        set(row, "F", SKILLS);
        set(row, "h", new long[SKILLS.length]);
    }

    /** Bảng gốc bị xoá mỗi lần vào game nên phải tìm lại, chưa có thì thêm. */
    private static Object bossRow() throws Exception {
        Class table = Class.forName("a.a.d");
        Object row = findRow(table);
        if (row != null) return row;
        Method init = table.getDeclaredMethod("fm", new Class[0]);
        init.setAccessible(true);
        init.invoke(null, new Object[0]);
        Class n = Integer.TYPE;
        Method add = table.getDeclaredMethod("a", new Class[]{n, n, n, n, n, n, String.class, n, n, n, Long.TYPE, n, n});
        add.setAccessible(true);
        // -9999: không thuộc nhiệm vụ nào; 2: hệ của boss, như các boss gốc
        Integer none = new Integer(-9999);
        add.invoke(null, new Object[]{none, none, new Integer(BOSS_ID), new Integer(0), new Integer(MAP), new Integer(2), "",
                new Integer(0), new Integer(0), new Integer(0), new Long(1L), new Integer(1), new Integer(BOSS_X)});
        row = findRow(table);
        if (row == null) throw new IllegalStateException("boss table is full");
        return row;
    }

    private static Object findRow(Class table) throws Exception {
        Field f = table.getDeclaredField("a");
        f.setAccessible(true);
        Object[] rows = (Object[]) f.get(null);
        for (int i = 0; i < rows.length; i++) {
            if (rows[i] == null) continue;
            Field id = rows[i].getClass().getDeclaredField("vN");
            id.setAccessible(true);
            if (id.getInt(rows[i]) == BOSS_ID) return rows[i];
        }
        return null;
    }

    private static void set(Object row, String name, Object value) throws Exception {
        Field f = row.getClass().getDeclaredField(name);
        f.setAccessible(true);
        f.set(row, value);
    }

    // ---------- Thưởng ----------

    /** Vật phẩm của 1 mốc: {id, số lượng}. Vàng tính riêng ở gold(). */
    private static int[][] reward(int floor) {
        boolean balls = floor % 10 == 0;
        boolean craft = floor % 25 == 0;
        boolean capsule = floor % 50 == 0;
        int[][] items = new int[STONES + (balls ? DRAGON_BALLS : 0) + (craft ? CRAFT.length : 0) + (capsule ? 1 : 0)][];
        int n = 0;
        for (int i = 0; i < STONES; i++) items[n++] = new int[]{STONE + i, floor};
        for (int i = 0; balls && i < DRAGON_BALLS; i++) items[n++] = new int[]{DRAGON_BALL + i, 1};
        for (int i = 0; craft && i < CRAFT.length; i++) items[n++] = new int[]{CRAFT[i], floor / 5};
        if (capsule) items[n] = new int[]{CAPSULE, floor / 50};
        return items;
    }

    private static long gold(int floor) {
        return floor * 100000000L;
    }

    private static String describe(int floor) {
        return amount(gold(floor)) + " vàng, " + floor + " đá nâng cấp mỗi loại"
                + (floor % 10 == 0 ? ", 1 bộ Ngọc Rồng" : "")
                + (floor % 25 == 0 ? ", " + floor / 5 + " Hematite, Dùi đục, Đá mài" : "")
                + (floor % 50 == 0 ? ", " + floor / 50 + " Capsule Hủy Diệt" : "");
    }

    /** Nhận mọi mốc chưa nhận; hành trang không đủ chỗ thì để dành, nhận sau ở NPC. */
    private static void claim() {
        H player = (H) KKRBridge.player();
        if (player == null || player.e == null) return;
        int first = claimed;
        boolean full = false;
        for (int next = claimed + STEP; next <= record; next += STEP) {
            int[][] items = reward(next);
            if (cellsNeeded(player, items) > 0) {
                full = true;
                break;
            }
            for (int i = 0; i < items.length; i++) DH23Chest.addStack(player, items[i][0], items[i][1]);
            KKRBridge.setPlayerGold(player, KKRBridge.playerGold(player) + gold(next));
            claimed = next;
            DH23Access.message("Thưởng mốc " + next + ": " + describe(next));
        }
        if (claimed > first) {
            store();
            DH23Chest.saveAndRefresh(player);
        }
        if (full) DH23Access.message("Hành trang đầy, hãy dọn bớt rồi nhận thưởng mốc " + (claimed + STEP) + " ở Bà Hạt Mít");
    }

    /** Số ô hành trang còn thiếu để nhận đủ; 0 hoặc âm = đủ chỗ. */
    private static int cellsNeeded(H player, int[][] items) {
        int missing = items.length;
        for (int i = 0; i < player.e.length; i++) if (empty(player.e[i])) missing--;
        for (int i = 0; i < items.length; i++) {
            for (int j = 0; j < player.e.length; j++) {
                if (empty(player.e[j]) || player.e[j].cG != items[i][0]) continue;
                missing--;
                break;
            }
        }
        return missing;
    }

    private static boolean empty(w_0 item) {
        return item == null || item.av() || item.xh <= 0;
    }

    /** 1500000000 -> "1,5 tỷ". */
    private static String amount(long value) {
        long unit = value >= 1000000000L ? 1000000000L : value >= 1000000L ? 1000000L : 1000L;
        long tenths = value / (unit / 10L);
        return tenths / 10L + (tenths % 10L == 0L ? "" : "," + tenths % 10L)
                + (unit == 1000L ? " nghìn" : unit == 1000000L ? " triệu" : " tỷ");
    }

    // ---------- Đọc / ghi ----------

    /** Đổi nhân vật thì dừng lượt đang leo và đọc kỷ lục của nhân vật mới. */
    private static void load() {
        String key = PlayerScope.key(KEY);
        if (key.equals(owner)) return;
        owner = key;
        floor = 0;
        fighting = false;
        boss = null;
        record = 0;
        claimed = 0;
        byte[] data = Store.read(key);
        if (data == null) return;
        try {
            DataInputStream in = new DataInputStream(new ByteArrayInputStream(data));
            if (in.readByte() != VERSION) return;
            int savedRecord = in.readInt();
            claimed = in.readInt();
            record = savedRecord;
        } catch (Exception e) {
            System.out.println(">> TOWER: load failed " + e);
        }
    }

    private static void store() {
        try {
            ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            DataOutputStream out = new DataOutputStream(bytes);
            out.writeByte(VERSION);
            out.writeInt(record);
            out.writeInt(claimed);
            Store.write(owner, bytes.toByteArray());
        } catch (Exception e) {
            System.out.println(">> TOWER: save failed " + e);
        }
    }
}

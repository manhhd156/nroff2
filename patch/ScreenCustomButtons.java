package patch;

// Hook cần a.c (nhân vật), a.q (nhiệm vụ) nhưng import a.c vào đây thì javac 17 tự sập khi biên dịch chung các patch
// inject-keep: a.c
// inject-keep: a.q
import a.a.H;
// Giữ import w_0 / m: bước dedup của inject.sh chỉ giữ class chữ thường có import
import a.a.w_0;
import a.W;
import a.aK;
import a.ai_0;
import a.am;
import a.bK;
import a.bP;
import a.bW;
import a.m;
import a.q_0;
import java.util.Vector;

/**
 * 5 nút tròn xếp vòng cung quanh cụm nút góc dưới bên phải màn hình chơi:
 *   1. Capsule đặc biệt: mở cửa sổ chọn nơi bay tới.
 *   2. Bông tai Porata: hợp thể / tách hợp thể với đệ tử.
 *   3. Tự đánh Pro: bật / tắt; tung mọi chiêu đấm + chưởng của hành tinh ngay khi hồi xong.
 *   4. Bộ đồ: lưu / mặc nhanh cả bộ, xem patch/OutfitSets.java.
 *   5. Tự ăn đậu: chọn mức HP / KI, xem patch/AutoBean.java. Đang bật thì nút sáng và ghi mức %.
 *
 * Tự đánh Pro: 1 chiêu chạy hoạt ảnh như bấm tay, các chiêu khác đã hồi thì tung chồng lên
 * (vẫn đi qua hàm ra chiêu gốc nên vẫn tính hồi chiêu, trừ KI, thể lực, tự hại của Kaioken).
 *
 * Được gọi từ class gốc qua bytecode hook, xem build/hooks/ScreenCustomButtonsHook.java
 * (các hàm am.scXxx() cũng do hook đó thêm vào).
 */
public final class ScreenCustomButtons {
    private static final int CAPSULE = 0;
    private static final int EARRING = 1;
    private static final int AUTO = 2;
    private static final int OUTFIT = 3;
    private static final int BEAN = 4;

    /** Ô chạm 34x34 như các nút gốc, hình tròn 31x31 nằm giữa. */
    private static final int HIT = 34;
    private static final int CENTER = 3;

    /** Tâm nút {x, y} tính từ góc dưới phải; cung tròn quanh nút đánh (25, 25), bán kính 90, cách nhau 23 độ;
     *  Bộ đồ và Tự ăn đậu nằm ngay trên Capsule và Bông tai. */
    private static final int[][] WIDE_ARC = {{25, 115}, {60, 108}, {90, 87}, {25, 150}, {60, 143}};
    /** Không dùng phím ảo thì góc phải chỉ có nút đậu: cung bán kính 60, cách nhau 35 độ. */
    private static final int[][] TIGHT_ARC = {{25, 85}, {59, 74}, {81, 45}, {25, 120}, {59, 109}};
    private static final int TIGHT_MIN_WIDTH = 280;

    private static final int CAPSULE_ID = 194;
    /** Bông tai xịn dùng trước. */
    private static final int[] EARRING_IDS = {1819, 921, 454};
    private static final int AUTO_ICON = 3778;
    /** Vật phẩm mượn icon: áo giáp xanh, Đậu thần cấp 1. */
    private static final int SHIRT_ID = 232;
    private static final int BEAN_ID = 13;

    /** Chiêu theo hành tinh: Trái Đất, Namek, Saiyan. */
    private static final int[][] SKILLS = {
        {0, 1, 9},   // Đấm Dragon, Kamejoko, Kaioken
        {2, 3, 17},  // Đấm Demon, Masenko, Đấm liên hoàn
        {4, 5}       // Đấm Galick, Antomic
    };
    private static final int KAIOKEN = 9;

    /** Phím di chuyển trong mảng phím của game. */
    private static final int[] MOVE_KEYS = {1, 2, 3, 4, 6, 8};

    private static final int DEAD = 14;
    private static final int DYING = 5;

    private static int pressed = -1;
    private static boolean auto;
    /** Chiêu người chơi đang chọn trước khi bật tự đánh. */
    private static aK chosen;
    private static boolean keepMotion;

    private ScreenCustomButtons() {
    }

    /** Đang điều khiển được nhân vật và còn sống. */
    public static boolean alive() {
        int state = am.scState();
        return am.scTask() != 0 && state != DEAD && state != DYING && am.scHp() > 0;
    }

    // ---------- Gọi từ class gốc ----------

    /** Mỗi khung hình, kể cả khi đang mở hành trang / menu. */
    public static void update(am screen) {
        AutoBean.tick(screen);
    }

    /** Mỗi khung hình, trước khi game xử lý chạm. */
    public static void tick(am screen) {
        // Đánh trước, xét chạm sau: nhấc tay trong lúc đang đánh thì game sẽ nhận nhầm thành "chạm để đi"
        if (auto) fight(screen);
        pressed = -1;
        if (visible(screen)) touch(screen);
    }

    public static void paint(am screen, q_0 g) {
        if (!visible(screen)) return;
        int[][] arc = arc();
        for (int i = 0; i < arc.length; i++) {
            int x = ai_0.jZ - arc[i][0];
            int y = ai_0.ka - arc[i][1];
            boolean on = i == AUTO && auto || i == BEAN && AutoBean.percent() > 0;
            g.a(i == pressed || on ? am.scNutF() : am.scNut(), x, y, CENTER);
            am.scIcon(g, icon(i), x, y, 0, CENTER);
            if (i == BEAN && on) bP.n.a(g, AutoBean.percent() + "%", x, y + 4, 2, bP.o);
        }
    }

    /** true = đang tung chiêu chồng: giữ nguyên hoạt ảnh hiện tại. */
    public static boolean keepMotion() {
        return keepMotion;
    }

    // ---------- Nút ----------

    private static boolean visible(am screen) {
        return am.scTask() != 0 && am.scState() != DEAD && am.scCaptcha(screen) == null
                && am.scScreen() == screen && !GodWheel.isActive() && !am.scObstructed(screen);
    }

    private static int[][] arc() {
        return am.lz == 0 && ai_0.jZ >= TIGHT_MIN_WIDTH ? TIGHT_ARC : WIDE_ARC;
    }

    private static void touch(am screen) {
        int[][] arc = arc();
        for (int i = 0; i < arc.length; i++) {
            if (!ai_0.a(ai_0.jZ - arc[i][0] - HIT / 2, ai_0.ka - arc[i][1] - HIT / 2, HIT, HIT)) continue;
            pressed = i;
            ai_0.cy = false;
            screen.dx = false;
            if (ai_0.cn && ai_0.co) {
                ai_0.cD();
                click(screen, i);
            }
            return;
        }
    }

    private static void click(am screen, int button) {
        if (button == CAPSULE) {
            if (owns(CAPSULE_ID)) use(CAPSULE_ID);
            else am.scToast("Không có Capsule đặc biệt trong hành trang");
        } else if (button == EARRING) {
            int id = earring();
            if (id > 0) use(id);
            else am.scToast("Không có Bông tai Porata trong hành trang");
        } else if (button == OUTFIT) {
            OutfitSets.openMenu();
        } else if (button == BEAN) {
            AutoBean.openMenu();
        } else if (auto) {
            stop(screen, "Đã tắt tự đánh Pro");
        } else {
            start();
        }
    }

    private static int icon(int button) {
        if (button == AUTO) return AUTO_ICON;
        int id = button == OUTFIT ? SHIRT_ID : button == BEAN ? BEAN_ID : CAPSULE_ID;
        if (button == EARRING) {
            id = earring();
            if (id == 0) id = EARRING_IDS[EARRING_IDS.length - 1];
        }
        bK template = bW.a((short) id);
        return template.ak;
    }

    private static int earring() {
        for (int i = 0; i < EARRING_IDS.length; i++) if (owns(EARRING_IDS[i])) return EARRING_IDS[i];
        return 0;
    }

    private static boolean owns(int id) {
        H bag = am.scBag();
        if (bag == null || bag.e == null) return false;
        for (int i = 0; i < bag.e.length; i++) {
            w_0 item = bag.e[i];
            if (item != null && item.cG == id && item.xh > 0 && !item.av()) return true;
        }
        return false;
    }

    /** Như bấm "Sử dụng" trong hành trang (-1 = tìm theo id thay vì theo ô). */
    private static void use(int id) {
        am.scUseItem(new byte[]{0, 1, -1, (byte) (id >> 8), (byte) id});
    }

    // ---------- Tự đánh Pro ----------

    private static void start() {
        if (skills().length == 0) {
            am.scToast("Chưa học chiêu nào để tự đánh");
            return;
        }
        chosen = am.scSkill();
        auto = true;
        am.scToast("Đã bật tự đánh Pro");
    }

    private static void stop(am screen, String message) {
        auto = false;
        // Người chơi có thể đã chọn chiêu khác trong lúc tự đánh
        aK skill = am.scPicked(screen);
        if (skill == null) skill = chosen;
        if (skill != null) am.scSetSkill(skill);
        chosen = null;
        am.scToast(message);
    }

    private static void fight(am screen) {
        int state = am.scState();
        if (state == DEAD || state == DYING || am.scHp() <= 0) {
            stop(screen, "Đã tắt tự đánh Pro");
            return;
        }
        if (am.scStamina() <= 0) {
            stop(screen, "Hết thể lực, đã tắt tự đánh Pro");
            return;
        }
        // Chỉ dùng 1 kiểu tự đánh: tắt kiểu có sẵn của game
        screen.lK = 0;
        if (am.scCaptcha(screen) != null || am.scScreen() != screen || am.dL || GodWheel.isActive()
                || am.scObstructed(screen) || am.scBusy(screen) || am.scCharging()
                || am.scMove() != null || moving()) return;

        aK[] skills = skills();
        if (skills.length == 0) return;
        boolean idle = am.scPlaying() == null && am.scArrow() == null && am.scDart() == null && !am.scCasting();
        int[] distance = distance(skills[0]);
        if (distance == null) {
            if (idle) focusNearest(skills);
            return;
        }

        if (idle) {
            aK main = null;
            aK approach = null;
            for (int i = 0; i < skills.length; i++) {
                aK s = skills[i];
                if (!ready(s)) continue;
                if (approach == null || s.oi > approach.oi) approach = s;
                if (inRange(s, distance) && (main == null || s.oh > main.oh)) main = s;
            }
            if (approach == null) return;
            if (main == null) {
                // Hàm đánh gốc tự chạy lại gần rồi ra chiêu khi tới nơi
                am.scSetSkill(approach);
                am.scFire(screen);
                return;
            }
            cast(main);
        }
        for (int i = 0; i < skills.length; i++)
            if (inRange(skills[i], distance) && ready(skills[i])) castNow(skills[i]);
    }

    /** Các chiêu của hành tinh đã học. */
    private static aK[] skills() {
        int planet = am.scPlanet();
        Vector learned = am.scSkills();
        if (planet < 0 || planet >= SKILLS.length || learned == null) return new aK[0];
        Vector found = new Vector();
        for (int i = 0; i < learned.size(); i++) {
            aK s = (aK) learned.elementAt(i);
            if (s == null || s.a == null || s.og <= 0) continue;
            for (int j = 0; j < SKILLS[planet].length; j++) if (s.a.K == SKILLS[planet][j]) found.addElement(s);
        }
        aK[] result = new aK[found.size()];
        found.copyInto(result);
        return result;
    }

    /** {dx, dy} tới mục tiêu đánh được, null = không có. */
    private static int[] distance(aK skill) {
        Object enemy = am.scChar();
        if (enemy != null) {
            int state = am.scCharState(enemy);
            if (state == DEAD || state == DYING) return null;
            aK old = am.scSkill();
            am.scSetSkill(skill);
            boolean hit = am.scCanHitChar(enemy);
            am.scSetSkill(old);
            return hit ? new int[]{Math.abs(am.scX() - am.scCharX(enemy)), Math.abs(am.scY() - am.scCharY(enemy))} : null;
        }
        return distance(am.scMob());
    }

    private static int[] distance(m mob) {
        if (mob == null || mob.cy == 0 || mob.cy == 1 || mob.p() && mob.cy == 4 || !am.scCanHitMob(mob)) return null;
        return new int[]{Math.abs(am.scX() - am.scMobX(mob)), Math.abs(am.scY() - am.scMobY(mob))};
    }

    /** Chọn quái gần nhất trong tầm chiêu xa nhất; game chỉ tự chọn trong tầm chiêu đang dùng. */
    private static void focusNearest(aK[] skills) {
        aK reach = skills[0];
        for (int i = 1; i < skills.length; i++) if (skills[i].oi > reach.oi) reach = skills[i];
        Vector mobs = am.scMobs();
        m nearest = null;
        int best = Integer.MAX_VALUE;
        for (int i = 0; i < mobs.size(); i++) {
            m mob = (m) mobs.elementAt(i);
            int[] distance = distance(mob);
            if (distance == null || !inRange(reach, distance)) continue;
            int far = Math.max(distance[0], distance[1]);
            if (far < best) {
                best = far;
                nearest = mob;
            }
        }
        if (nearest != null) am.scFocus(nearest);
    }

    private static boolean inRange(aK s, int[] distance) {
        return distance[0] <= s.oi && distance[1] <= s.oj;
    }

    private static boolean ready(aK s) {
        W type = s.a;
        if (type.K == KAIOKEN && am.scHp() <= am.scMaxHp() / 10L) return false;
        long cost = type.gE == 1 ? am.scMaxKi() * s.ok / 100L : s.ok;
        return am.scKi() >= cost
                && System.currentTimeMillis() - s.az >= am.scCooldown(s);
    }

    /** Ra chiêu có hoạt ảnh; game tự gửi sát thương khi chiêu chạm mục tiêu. */
    private static void cast(aK s) {
        am.scSetSkill(s);
        am.scSetDir(am.scX() < targetX() ? 1 : -1);
        am.scSetVx(0);
        am.scSetVy(0);
        am.scCast();
        if (am.scOnTile(am.scX(), am.scY(), 2)) am.scSetHover(20);
    }

    /** Tung chiêu ngay lập tức, không đụng tới chiêu đang diễn hoạt ảnh. */
    private static void castNow(aK s) {
        aK skill = am.scSkill();
        Object dart = am.scDart();
        Object step = am.scStep();
        boolean sent = am.scSent();
        long last = s.az;
        keepMotion = true;
        try {
            am.scSetSkill(s);
            am.scSetDart(null);
            am.scCast();
            if (s.az != last) {
                am.scSetStep(am.scMotion(s));
                am.scSend();
            }
        } finally {
            keepMotion = false;
            am.scSetSkill(skill);
            am.scSetDart(dart);
            am.scSetStep(step);
            am.scSetSent(sent);
        }
    }

    private static int targetX() {
        Object enemy = am.scChar();
        return enemy != null ? am.scCharX(enemy) : am.scMobX(am.scMob());
    }

    private static boolean moving() {
        boolean[] held = am.scHeld();
        for (int i = 0; i < MOVE_KEYS.length; i++) if (held[MOVE_KEYS[i]]) return true;
        return false;
    }
}

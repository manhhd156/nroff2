package patch;

import a.H;
import a.aa_0;
import a.ab;
import a.ai_0;
import a.aq_0;
import a.bP;
import a.d_0;
import a.q_0;

/**
 * Hành trang + rương đồ dạng lưới 5 cột, cuộn dọc, không phân trang.
 * Riêng các ô đồ đang mặc ở đầu hành trang vẫn là danh sách dọc (icon + tên + mô tả).
 *
 * Panel gốc (a.aa) đánh số món đang chọn bằng `im` (0 = thanh trang, 1..n = món) và `io` = trang.
 * Ở đây `io` luôn = 0 nên `im - 1` chính là vị trí món trong danh sách; nhờ vậy các hàm
 * sử dụng / cất / lấy / bán / bỏ của panel gốc chạy nguyên như cũ.
 *
 * Class này được gọi từ a.aa qua bytecode hook, xem build/hooks/BagGridHook.java
 * (các hàm bgXxx() của panel cũng do hook đó thêm vào).
 */
public final class BagGrid {
    private static final int COLS = 5;
    private static final int CELL_H = 32;
    private static final int ROW_H = 24;

    private static final int SELECTED = 0xF9FF4A;
    private static final int[] SPARK = new int[]{2, 1, 1};

    /** Toạ độ y của con trỏ ở 3 tick gần nhất, dùng để tính quán tính khi thả tay. */
    private static final int[] dragY = new int[3];

    private BagGrid() {
    }

    // ---------------------------------------------------------------- trạng thái

    private static boolean isBox(aa_0 p) {
        return p.hX == 2 && p.hY == 0;
    }

    /** Tab đang mở của panel có phải hành trang / rương không (khớp với chỗ a.aa gọi hàm vẽ). */
    private static boolean isGrid(aa_0 p) {
        switch (p.hX) {
            case 0:
            case 12:
                return p.hY == 1;
            case 1:
                return p.hY == p.bgTabCount() - 1 && aa_0.bgSide() == null && p.bgShopType() != 2;
            case 2:
                return p.hY == 0 || p.hY == 1;
            case 7:
                return true;
            case 13:
                return p.hY == 0 && p == aa_0.bgMain();
            case 21:
                return p.hY == 2;
        }
        return false;
    }

    private static int total(aa_0 p) {
        return isBox(p) ? aa_0.bgBox().length : aa_0.bgBody().length + aa_0.bgBag().length;
    }

    /** Số món đầu danh sách hiển thị theo dòng: đồ đang mặc; rương thì không có. */
    private static int rows(aa_0 p) {
        return isBox(p) ? 0 : aa_0.bgBody().length;
    }

    /** Mép trên của món thứ i (từ 0), tính từ đầu nội dung cuộn. */
    private static int topOf(aa_0 p, int i) {
        int rows = rows(p);
        return i < rows ? i * ROW_H : rows * ROW_H + (i - rows) / COLS * CELL_H;
    }

    private static int heightOf(aa_0 p, int i) {
        return i < rows(p) ? ROW_H : CELL_H;
    }

    /** Cập nhật số món và giới hạn cuộn. */
    private static void layout(aa_0 p) {
        int n = total(p);
        p.io = 0;
        p.ic = n + 1;
        if (p.im > n) {
            p.im = -1;
        }
        p.hN = (n == 0 ? 0 : topOf(p, n - 1) + heightOf(p, n - 1)) - p.ij;
        if (p.hN < 0) {
            p.hN = 0;
        }
        if (p.hJ < 0) {
            p.hJ = 0;
        }
        if (p.hJ > p.hN) {
            p.hJ = p.hN;
        }
    }

    // ---------------------------------------------------------------- hook từ a.aa

    /** Thay a.aa.l(int): số dòng của danh sách = mọi món + 1, luôn ở trang 0. */
    public static int count(aa_0 p, int n) {
        p.io = 0;
        return n + 1;
    }

    /** Đầu a.aa.bG(), chạy mỗi tick. */
    public static boolean tick(aa_0 p) {
        if (isGrid(p)) {
            layout(p);
        }
        return false;
    }

    /** Đầu a.aa.cl() và a.aa.a(int, boolean): chặn code chuyển trang cũ. */
    public static boolean noPaging(aa_0 p) {
        return isGrid(p);
    }

    /** Mép dưới của món đang chọn, thay cho `(im + 1) * hG` khi đặt menu. */
    public static int bottomOf(aa_0 p) {
        if (isGrid(p) && p.im > 0) {
            return topOf(p, p.im - 1) + heightOf(p, p.im - 1);
        }
        return (p.im + 1) * p.hG;
    }

    /**
     * Phím trái / phải, gọi trong a.aa.bs() ngay trước đoạn đổi tab.
     * Luôn trả 0 (= không có trang) để code gốc xử lý tiếp phím chưa dùng tới.
     */
    public static int sideKeys(aa_0 p) {
        boolean[] keys = aa_0.bgKeys();
        if (!isGrid(p) || !keys[4] && !keys[6]) {
            return 0;
        }
        int rows = rows(p);
        if (p.im <= rows) {
            p.im = -1;
            return 0;
        }
        aa_0 main = aa_0.bgMain();
        aa_0 side = aa_0.bgSide();
        int col = (p.im - 1 - rows) % COLS;
        if (keys[6]) {
            if (p == main && side != null && (col == COLS - 1 || p.im == total(p))) {
                ai_0.ct = true;
                focus(side);
            } else if (p.im < total(p)) {
                ++p.im;
            }
        } else if (p == side && col == 0) {
            ai_0.ct = false;
            focus(main);
        } else {
            --p.im;
        }
        keys[4] = false;
        keys[6] = false;
        reveal(p);
        return 0;
    }

    private static void focus(aa_0 p) {
        int first = isGrid(p) ? 1 : 0;
        if (p.im < first) {
            p.im = first;
        }
    }

    /** Đầu a.aa.bv(): phím lên / xuống, kéo để cuộn, chạm để chọn. */
    public static boolean input(aa_0 p) {
        if (!isGrid(p)) {
            return false;
        }
        layout(p);
        int n = total(p);
        boolean[] keys = aa_0.bgKeys();
        if (keys[2]) {
            p.im = p.im <= 0 ? n : above(p.im, rows(p));
            reveal(p);
        } else if (keys[8]) {
            p.im = p.im <= 0 ? (n > 0 ? 1 : 0) : below(p.im, rows(p), n);
            reveal(p);
        }
        if (ai_0.cm) {
            press(p);
        }
        if (ai_0.co && p.bC) {
            release(p);
        }
        return true;
    }

    /** Món ngay trên món im (1..n), 0 nếu đang ở trên cùng. */
    private static int above(int im, int rows) {
        if (im <= rows) {
            return im - 1;
        }
        return im - rows <= COLS ? rows : im - COLS;
    }

    /** Món ngay dưới món im (1..n), 0 nếu đang ở hàng cuối. */
    private static int below(int im, int rows, int n) {
        if (im <= rows) {
            return im < n ? im + 1 : 0;
        }
        if (im + COLS <= n) {
            return im + COLS;
        }
        return (im - 1 - rows) / COLS < (n - 1 - rows) / COLS ? n : 0;
    }

    private static void press(aa_0 p) {
        int y = ai_0.jR;
        if (!p.bC) {
            if (ai_0.b(p.ig, p.ih, p.ii, p.ij)) {
                dragY[0] = dragY[1] = dragY[2] = y;
                p.iq = y;
                p.ip = 0;
                p.bC = true;
                p.bD = p.is != 0;
                p.is = 0;
            }
            return;
        }
        ++p.ip;
        if (p.ip > 5 && p.iq == y && !p.bD) {
            p.iq = -1000;
            p.im = cellAt(p);
        }
        int dy = y - dragY[0];
        if (dy != 0) {
            p.im = -1;
        }
        dragY[2] = dragY[1];
        dragY[1] = dragY[0];
        dragY[0] = y;
        p.hJ -= dy;
        if (p.hJ < 0) {
            p.hJ = 0;
        }
        if (p.hJ > p.hN) {
            p.hJ = p.hN;
        }
        if (p.hK < 0 || p.hK > p.hN) {
            dy /= 2;
        }
        p.hK -= dy;
    }

    private static void release(aa_0 p) {
        int y = ai_0.jR;
        if (Math.abs(y - dragY[0]) < 20 && Math.abs(y - p.iq) < 20 && !p.bD) {
            p.im = cellAt(p);
            p.hJ = p.hK;
            p.iq = -1000;
            if (p.im != -1) {
                p.ir = 10;
                a.a.ah.s(11, 50);
            }
        } else if (p.im != -1 && p.ip > 5) {
            p.ir = 1;
        } else if (p.im == -1 && !p.bD && p.hK >= 0 && p.hK <= p.hN) {
            int v = y - dragY[2];
            p.is = v > 10 ? -1000 : (v < -10 ? 1000 : 0);
        }
        p.bC = false;
        p.ip = 0;
        ai_0.co = false;
    }

    /** Món dưới con trỏ (1..n), -1 nếu ngoài lưới. */
    private static int cellAt(aa_0 p) {
        int x = ai_0.jQ - p.ig;
        int y = ai_0.jR - p.ih + p.hK;
        int w = p.ii / COLS;
        int rows = rows(p);
        if (x < 0 || y < 0) {
            return -1;
        }
        if (y < rows * ROW_H) {
            return y / ROW_H + 1;
        }
        if (x >= w * COLS) {
            return -1;
        }
        int i = rows + (y - rows * ROW_H) / CELL_H * COLS + x / w + 1;
        return i <= total(p) ? i : -1;
    }

    /** Cuộn để thấy món đang chọn (điều khiển bằng phím). */
    private static void reveal(aa_0 p) {
        p.hJ = p.im > 0 ? topOf(p, p.im - 1) - (p.ij - heightOf(p, p.im - 1)) / 2 : 0;
        layout(p);
        p.hK = p.hJ;
        p.is = 0;
    }

    // ---------------------------------------------------------------- vẽ

    /** Thay a.aa.Q(Q) (rương) và a.aa.Z(Q) (đồ đang mặc + hành trang). */
    public static void paint(aa_0 p, q_0 g) {
        layout(p);
        boolean box = isBox(p);
        ab[] first = box ? aa_0.bgBox() : aa_0.bgBody();
        ab[] rest = box ? null : aa_0.bgBag();
        int n = p.ic - 1;
        int rows = rows(p);
        int w = p.ii / COLS;
        g.f(p.ig, p.ih, p.ii, p.ij);
        g.e(0, -p.hK);
        for (int i = 0; i < n; ++i) {
            boolean row = i < rows;
            int x = row ? p.ig : p.ig + (i - rows) % COLS * w;
            int y = p.ih + topOf(p, i);
            if (y - p.hK > p.ih + p.ij || y - p.hK + CELL_H < p.ih) {
                continue;
            }
            boolean inFirst = i < first.length;
            try {
                ab item = inFirst ? first[i] : rest[i - first.length];
                if (row) {
                    row(p, g, item, x, y, i + 1 == p.im);
                } else {
                    cell(p, g, item, x, y, w - 1, CELL_H - 1, inFirst, i + 1 == p.im);
                }
            } catch (Exception e) {
                // dữ liệu món chưa tải xong: bỏ qua ô này, giống hàm vẽ gốc
            }
        }
        p.H(g);
    }

    /** Dòng đồ đang mặc, vẽ như a.aa.Z(Q) gốc. */
    private static void row(aa_0 p, q_0 g, ab item, int x, int y, boolean selected) {
        g.p(selected ? 16383818 : 15196114);
        g.e(x + 36, y, p.ii - 36, ROW_H - 1);
        icon(p, g, item, x, y, 34, ROW_H - 1, true, selected);
        if (item == null) {
            return;
        }
        String name = item.a.hE;
        String desc = "";
        bP font = bP.m;
        H[] opts = item.b;
        if (opts != null) {
            for (int i = 0; i < opts.length; ++i) {
                int id = opts[i].a.ui;
                if (id == 72) {
                    name = item.a.hE + " [+" + opts[i].fq + "]";
                } else if (id == 41) {
                    switch (opts[i].fq) {
                        case 1:
                            font = bP.f;
                            break;
                        case 2:
                            font = bP.b;
                            break;
                        case 3:
                            font = bP.d;
                            break;
                        case 4:
                            font = bP.a;
                            break;
                    }
                }
                if (i < 2 && id != 102 && id != 107) {
                    desc = desc + (i == 0 ? "" : ",") + opts[i].b();
                }
            }
        }
        font.a(g, name, x + 41, y + 1, 0);
        (item.jw < 0 && item.a.aK != 5 ? bP.p : aa_0.bgDescFont()).a(g, desc, x + 41, y + 11, 0);
    }

    private static void cell(aa_0 p, q_0 g, ab item, int x, int y, int w, int h,
            boolean dark, boolean selected) {
        int plus = icon(p, g, item, x, y, w, h, dark, selected);
        if (plus > 0) {
            bP.n.a(g, "+" + plus, x + 2, y + 1, 0, bP.o);
        }
        if (selected) {
            g.p(SELECTED);
            g.e(x, y, w, 2);
            g.e(x, y + h - 2, w, 2);
            g.e(x, y, 2, h);
            g.e(x + w - 2, y, 2, h);
        }
    }

    /** Ô icon: nền theo cấp, icon, hiệu ứng, số lượng. Trả về cấp nâng [+n] (0 = không có). */
    private static int icon(aa_0 p, q_0 g, ab item, int x, int y, int w, int h,
            boolean dark, boolean selected) {
        H[] opts = item == null ? null : item.b;
        int color = selected ? 9541120 : (dark ? 9993045 : 11837316);
        int plus = 0;
        if (opts != null) {
            for (int i = 0; i < opts.length; ++i) {
                if (opts[i].a.ui == 72 && opts[i].fq > 0) {
                    plus = opts[i].fq;
                    int c = aa_0.k(rank(plus));
                    if (c != -1) {
                        color = c;
                    }
                }
            }
        }
        if (item != null && item.bS && aa_0.bgMain().hX == 12) {
            color = selected ? 7040779 : 6047789;
        }
        g.p(color);
        g.e(x, y, w, h);
        if (item == null) {
            return 0;
        }
        aq_0.b(g, item.a.ak, x + w / 2, y + h / 2, 0, 3);
        if (opts != null) {
            for (int i = 0; i < opts.length; ++i) {
                p.c(g, opts[i].a.ui, x, y, h);
            }
            for (int i = 0; i < opts.length; ++i) {
                if (opts[i].a.ui == 102) {
                    sparks(g, opts[i].fq, x, y, w, h);
                }
            }
        }
        if (item.jk > 1) {
            bP.n.a(g, "" + item.jk, x + w - 1, y + h - bP.n.z(), 1, bP.o);
        }
        return plus;
    }

    /** Bậc màu theo cấp nâng [+n], giống a.aa.a(int). */
    private static int rank(int n) {
        switch (n) {
            case 9:
                return 4;
            case 10:
                return 1;
            case 11:
                return 5;
            case 12:
                return 3;
            case 13:
                return 2;
        }
        return n < 9 ? 0 : 6;
    }

    /** Đốm sáng chạy quanh ô cho đồ nhiều sao; hàm gốc cố định khung rộng 34px. */
    private static void sparks(q_0 g, int stars, int x, int y, int w, int h) {
        if (stars <= d_0.bE) {
            return;
        }
        int[] colors = aa_0.bgSparkColors()[rank(stars)];
        int n = stars - d_0.bE;
        int around = 2 * (w + h);
        int tail = n > 4 ? 2 : SPARK.length;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < tail; ++j) {
                int s = SPARK[j];
                int at = ai_0.jW - (j << 2) + around / n * i;
                at = (at % around + around) % around;
                int dx = 0;
                int dy = 0;
                if (at < w) {
                    dx = at;
                } else if (at < w + h) {
                    dx = w - s;
                    dy = at - w;
                } else if (at < 2 * w + h) {
                    dx = 2 * w + h - at - s;
                    dy = h - s;
                } else {
                    dy = around - at - s;
                }
                g.p(colors[j]);
                g.e(x + (dx < 0 ? 0 : dx), y + (dy < 0 ? 0 : dy), s, s);
            }
        }
    }
}

import java.nio.file.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/**
 * ItemLevelUnlockHook — gắn patch/ItemLevelUnlock.java vào các chỗ chặn cấp nâng trang bị.
 *
 * inject.sh tự chạy file này khi ItemLevelUnlock nằm trong danh sách patch.
 * Usage: java -cp asm.jar:asm-tree.jar:<dir> ItemLevelUnlockHook <classes-root>
 * In ra mỗi dòng 1 class đã sửa. Không khớp bytecode mong đợi → exit 1.
 */
public class ItemLevelUnlockHook implements Opcodes {
    static final String J = "a/a/j", M = "a/a/m", L = "a/a/l", G = "a/g";
    static final String CONVERT = "patch/EquipmentConvert", PATCH = "patch/ItemLevelUnlock";
    static final String OUT = "java/io/DataOutputStream", IN = "java/io/DataInputStream";
    static Path root;

    public static void main(String[] args) throws Exception {
        root = Paths.get(args[0]);
        upgrade();
        gloveWish();
        convert();
        disciplePanel();
    }

    /** Cửa sổ nâng cấp: bỏ `cấp >= 8`, bảng đá / vàng dùng mức cuối khi vượt bảng. */
    static void upgrade() throws Exception {
        ClassNode cn = read(J);
        removeCap(method(cn, "a", "(La/a/H;[I)Ljava/lang/String;"), 8);
        for (String table : new String[]{"A", "B"}) {
            MethodNode m = method(cn, table, "(I)I");
            int n = 0;
            for (AbstractInsnNode i : m.instructions.toArray()) {
                if (i.getOpcode() != IALOAD) continue;
                m.instructions.insertBefore(i, call("costIndex", "(I)I"));
                n++;
            }
            expect("cost table " + table, n, 1);
        }
        write(cn);
    }

    /** Điều ước nâng găng (sư phụ + đệ tử): bỏ `cấp >= 7`, sửa tràn số khi cộng 10%. */
    static void gloveWish() throws Exception {
        ClassNode cn = read(M);
        MethodNode m = method(cn, "a", "(La/a/w;Z)Z");
        removeCap(m, 7);
        int n = 0;
        for (AbstractInsnNode i : m.instructions.toArray()) {
            if (!push(i, 10)) continue;
            AbstractInsnNode mul = real(i, true), hundred = real(mul, true), div = real(hundred, true);
            if (mul.getOpcode() != IMUL || !push(hundred, 100) || div.getOpcode() != IDIV) continue;
            m.instructions.remove(mul);
            m.instructions.remove(hundred);
            m.instructions.remove(div);
            m.instructions.set(i, call("gloveBonus", "(I)I"));
            n++;
        }
        expect("glove bonus", n, 1);
        write(cn);
    }

    /** Chuyển hóa trang bị (vàng + ngọc): bỏ `cấp > UPGRADE_COST.length`, vượt bảng thì tính mức cuối. */
    static void convert() throws Exception {
        ClassNode cn = read(CONVERT);
        int limits = 0, costs = 0;
        for (MethodNode m : cn.methods) {
            for (AbstractInsnNode i : m.instructions.toArray()) {
                if (i.getOpcode() != GETSTATIC || !((FieldInsnNode) i).name.equals("UPGRADE_COST")) continue;
                AbstractInsnNode next = real(i, true);
                if (next.getOpcode() == ARRAYLENGTH) {
                    m.instructions.remove(next);
                    m.instructions.set(i, new LdcInsnNode(Integer.MAX_VALUE));
                    limits++;
                    continue;
                }
                // UPGRADE_COST[cấp - 1]
                AbstractInsnNode load = real(real(real(next, true), true), true);
                if (load.getOpcode() != LALOAD) throw new IllegalStateException("convert cost site in " + m.name);
                m.instructions.set(load, call("convertCost", "([JI)J"));
                costs++;
            }
        }
        expect("convert limit", limits, 2);
        expect("convert cost", costs, 2);
        write(cn);
    }

    /**
     * Bảng trang bị đệ tử: l.i() ghi giá trị option bằng writeShort, g.readOption16() đọc lại bằng
     * readShort → chỉ số trên 32.767 hiện sai. Đổi cả hai đầu sang int (chỉ có 1 nơi ghi, 1 nơi đọc).
     */
    static void disciplePanel() throws Exception {
        ClassNode l = read(L);
        int n = 0;
        for (AbstractInsnNode i : method(l, "i", "(La/a/H;)V").instructions.toArray()) {
            if (!invokes(i, OUT, "writeShort") || real(i, false).getOpcode() != IALOAD) continue;
            AbstractInsnNode array = real(real(i, false), false);
            array = real(array, false);
            if (array.getOpcode() != GETFIELD || !((FieldInsnNode) array).name.equals("cF")) continue;
            ((MethodInsnNode) i).name = "writeInt";
            n++;
        }
        expect("disciple option writer", n, 1);
        write(l);

        ClassNode g = read(G);
        n = 0;
        for (MethodNode m : g.methods) {
            for (AbstractInsnNode i : m.instructions.toArray()) if (invokes(i, G, "readOption16")) n++;
        }
        expect("disciple option reader calls", n, 1);
        n = 0;
        for (AbstractInsnNode i : method(g, "readOption16", "(La/av;)La/H;").instructions.toArray()) {
            if (!invokes(i, IN, "readShort")) continue;
            MethodInsnNode c = (MethodInsnNode) i;
            c.name = "readInt";
            c.desc = "()I";
            n++;
        }
        expect("disciple option reader", n, 1);
        write(g);
    }

    /** `L(72)` → istore → iload → bipush cap → if_icmplt: đổi cap thành Integer.MAX_VALUE. */
    static void removeCap(MethodNode m, int cap) {
        int n = 0;
        for (AbstractInsnNode i : m.instructions.toArray()) {
            if (!push(i, cap) || real(i, true).getOpcode() != IF_ICMPLT) continue;
            AbstractInsnNode load = real(i, false), store = real(load, false);
            if (load.getOpcode() != ILOAD || store.getOpcode() != ISTORE) continue;
            AbstractInsnNode level = real(store, false);
            if (!invokes(level, "a/a/w", "L") || !push(real(level, false), 72)) continue;
            m.instructions.set(i, new LdcInsnNode(Integer.MAX_VALUE));
            n++;
        }
        expect("level cap " + cap + " in " + m.name + m.desc, n, 1);
    }

    static boolean push(AbstractInsnNode i, int value) {
        return i != null && i.getOpcode() == BIPUSH && ((IntInsnNode) i).operand == value;
    }

    static boolean invokes(AbstractInsnNode i, String owner, String name) {
        return i instanceof MethodInsnNode && ((MethodInsnNode) i).owner.equals(owner) && ((MethodInsnNode) i).name.equals(name);
    }

    static MethodInsnNode call(String name, String desc) {
        return new MethodInsnNode(INVOKESTATIC, PATCH, name, desc, false);
    }

    /** Lệnh thật kế tiếp / liền trước, bỏ qua label / số dòng / frame. */
    static AbstractInsnNode real(AbstractInsnNode i, boolean forward) {
        do {
            i = forward ? i.getNext() : i.getPrevious();
        } while (i.getOpcode() < 0);
        return i;
    }

    static void expect(String what, int n, int want) {
        if (n != want) throw new IllegalStateException(what + ": " + n + " match(es), expected " + want);
    }

    static MethodNode method(ClassNode cn, String name, String desc) {
        for (MethodNode m : cn.methods) if (m.name.equals(name) && m.desc.equals(desc)) return m;
        throw new IllegalStateException("missing " + cn.name + "." + name + desc);
    }

    static ClassNode read(String cls) throws Exception {
        ClassNode cn = new ClassNode();
        new ClassReader(Files.readAllBytes(root.resolve(cls + ".class"))).accept(cn, 0);
        return cn;
    }

    static void write(ClassNode cn) throws Exception {
        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        cn.accept(cw);
        Files.write(root.resolve(cn.name + ".class"), cw.toByteArray());
        System.out.println(cn.name + ".class");
    }
}

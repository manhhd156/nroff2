import java.nio.file.*;
import java.util.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/**
 * UpgradeMutipleTimesHook — gắn patch/UpgradeMutipleTimes.java vào cửa sổ ghép đồ gốc a/a/j.class.
 *
 * inject.sh tự chạy file này khi UpgradeMutipleTimes nằm trong danh sách patch.
 * Usage: java -cp asm.jar:asm-tree.jar:<dir> UpgradeMutipleTimesHook <classes-root>
 * In ra mỗi dòng 1 class đã sửa. Không khớp bytecode mong đợi → exit 1.
 */
public class UpgradeMutipleTimesHook implements Opcodes {
    static final String J = "a/a/j", PATCH = "patch/UpgradeMutipleTimes", H = "La/a/H;";
    static Path root;

    public static void main(String[] args) throws Exception {
        root = Paths.get(args[0]);

        ClassNode j = read(J);
        // --- popup xác nhận: ai.b(text, ok, cancel) → UpgradeMutipleTimes.confirm(...)
        int n = 0;
        for (AbstractInsnNode i : method(j, "b", "([I)V").instructions.toArray()) {
            if (!(i instanceof MethodInsnNode)) continue;
            MethodInsnNode c = (MethodInsnNode) i;
            if (c.owner.equals("a/ai") && c.name.equals("b") && c.desc.equals("(Ljava/lang/String;La/bL;La/bL;)V")) {
                c.owner = PATCH;
                c.name = "confirm";
                n++;
            }
        }
        if (n != 3) throw new IllegalStateException("confirm popup: " + n + " match(es), expected 3");

        // --- chức năng dùng popup gốc (ép sao, nhập đá, nhập ngọc rồng...): bỏ animation
        skipAnimation(j);

        // --- đang đập hàng loạt: không mở lại cửa sổ
        guard(j, "ap", "(I)V", false);
        guard(j, "refreshPorataCraftUI", "()V", false);

        // --- accessor cho member private / trùng tên (javac không phân biệt được theo kiểu trả về)
        getter(j, "umMode", "()I", J, "wx", "I");
        getter(j, "umPicked", "()[I", J, "cA", "[I");
        getter(j, "umBusy", "()Z", J, "gw", "Z");
        getter(j, "umKeys", "()[Z", "a/ai", "d", "[Z");
        getter(j, "umTextBox", "()La/aH;", "a/ai", "a", "La/aH;");
        add(j, "umDialog", "(La/ak;)V", new VarInsnNode(ALOAD, 0), new FieldInsnNode(PUTSTATIC, "a/ai", "a", "La/ak;"));
        forward(j, "umValidate", "a", "(" + H + "[I)Ljava/lang/String;");
        forward(j, "umUpgrade", "a", "(" + H + "[I)Z");
        forward(j, "umCrystallize", "a", "(" + H + "I)Z");
        forward(j, "umShowItems", "c", "([I)V");
        // x.b(H, boolean) có overload nhận a.c, class này bị bước dedup của inject.sh gỡ khỏi classpath
        add(j, "umSave", "(" + H + ")V", new VarInsnNode(ALOAD, 0), new InsnNode(ICONST_1),
                new MethodInsnNode(INVOKESTATIC, "a/a/x", "b", "(" + H + "Z)V", false));
        write(j);

        // --- đang đập hàng loạt: gom thông báo, lưu game và mở lại cửa sổ về 1 lần ở cuối
        hook("a/a/E", "B", "(Ljava/lang/String;)V", true);
        hook("a/a/x", "b", "(" + H + "Z)V", false);
        hook("a/a/r", "fL", "()V", false);
        hook("patch/HatMitCraftOpenFix", "open", "(I)V", false);
    }

    /**
     * j.fy() gốc: đập xong → o(kết quả) phát animation → bl = giờ hiện tại, gw = true (đang bận)
     * → vòng lặp game gọi j.d() chờ animation xong mới lưu và báo kết quả.
     * Sửa thành: không gọi o(), bl = 0 để d() khỏi chờ, và gọi d() ngay cuối fy().
     */
    static void skipAnimation(ClassNode j) {
        MethodNode m = method(j, "fy", "()V");
        MethodInsnNode effect = null, clock = null;
        AbstractInsnNode last = null;
        int effects = 0, clocks = 0;
        for (AbstractInsnNode i : m.instructions.toArray()) {
            if (i.getOpcode() == RETURN) last = i;
            if (!(i instanceof MethodInsnNode)) continue;
            MethodInsnNode c = (MethodInsnNode) i;
            if (c.owner.equals(J) && c.name.equals("o") && c.desc.equals("(Z)V")) {
                effect = c;
                effects++;
            } else if (c.owner.equals("patch/ServerGameClock") && c.name.equals("nowMillis")) {
                clock = c;
                clocks++;
            }
        }
        if (effects != 1 || clocks != 1) {
            throw new IllegalStateException("animation: " + effects + " effect(s), " + clocks + " clock(s), expected 1 and 1");
        }
        method(j, "d", "()V");
        m.instructions.set(effect, new InsnNode(POP));
        m.instructions.set(clock, new InsnNode(LCONST_0));
        m.instructions.insertBefore(last, new MethodInsnNode(INVOKESTATIC, J, "d", "()V", false));
    }

    static void hook(String cls, String name, String desc, boolean notice) throws Exception {
        ClassNode cn = read(cls);
        guard(cn, name, desc, notice);
        write(cn);
    }

    /** Chèn `if (UpgradeMutipleTimes.inBatch()) return;` (hoặc muteNotice(arg0)) vào đầu hàm void. */
    static void guard(ClassNode cn, String name, String desc, boolean notice) {
        MethodNode m = method(cn, name, desc);
        LabelNode go = new LabelNode();
        InsnList l = new InsnList();
        if (notice) l.add(new VarInsnNode(ALOAD, 0));
        l.add(new MethodInsnNode(INVOKESTATIC, PATCH, notice ? "muteNotice" : "inBatch",
                notice ? "(Ljava/lang/String;)Z" : "()Z", false));
        l.add(new JumpInsnNode(IFEQ, go));
        l.add(new InsnNode(RETURN));
        l.add(go);
        // class v50+ cần StackMapTable: đầu hàm, stack rỗng, local = tham số
        if ((cn.version & 0xFFFF) >= V1_6) l.add(new FrameNode(F_SAME, 0, null, 0, null));
        m.instructions.insert(l);
    }

    static void getter(ClassNode cn, String name, String desc, String owner, String field, String fdesc) {
        add(cn, name, desc, new FieldInsnNode(GETSTATIC, owner, field, fdesc));
    }

    /** Hàm static public `name` gọi thẳng hàm static private `target` cùng tham số. */
    static void forward(ClassNode cn, String name, String target, String desc) {
        method(cn, target, desc);
        Type[] params = Type.getArgumentTypes(desc);
        AbstractInsnNode[] body = new AbstractInsnNode[params.length + 1];
        for (int i = 0; i < params.length; i++) body[i] = new VarInsnNode(params[i].getOpcode(ILOAD), i);
        body[params.length] = new MethodInsnNode(INVOKESTATIC, cn.name, target, desc, false);
        add(cn, name, desc, body);
    }

    static void add(ClassNode cn, String name, String desc, AbstractInsnNode... body) {
        MethodNode m = new MethodNode(ACC_PUBLIC | ACC_STATIC | ACC_FINAL, name, desc, null, null);
        for (AbstractInsnNode i : body) m.instructions.add(i);
        m.instructions.add(new InsnNode(Type.getReturnType(desc).getOpcode(IRETURN)));
        cn.methods.add(m);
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

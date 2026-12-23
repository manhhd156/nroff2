import java.nio.file.*;
import java.util.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/**
 * BagGridHook — gắn patch/BagGrid.java vào panel gốc a/aa.class.
 *
 * inject.sh tự chạy file này khi BagGrid nằm trong danh sách patch.
 * Usage: java -cp asm.jar:asm-tree.jar:<dir> BagGridHook <classes-root>
 * In ra mỗi dòng 1 class đã sửa. Không khớp bytecode mong đợi → exit 1.
 */
public class BagGridHook implements Opcodes {
    static final String AA = "a/aa", PATCH = "patch/BagGrid", ITEMS = "[La/ab;";
    static ClassNode cn;

    public static void main(String[] args) throws Exception {
        Path file = Paths.get(args[0], "a", "aa.class");
        cn = new ClassNode();
        new ClassReader(Files.readAllBytes(file)).accept(cn, 0);

        // BagGrid dùng trực tiếp field/method private của panel
        for (FieldNode f : cn.fields) f.access = open(f.access);
        for (MethodNode m : cn.methods) if (!m.name.startsWith("<")) m.access = open(m.access);

        // --- thay cả hàm
        replace("Q", "(La/Q;)V", "paint", "(La/aa;La/Q;)V", ALOAD, RETURN);
        replace("Z", "(La/Q;)V", "paint", "(La/aa;La/Q;)V", ALOAD, RETURN);
        replace("l", "(I)I", "count", "(La/aa;I)I", ILOAD, IRETURN);

        // --- chen vào đầu hàm: BagGrid trả true → return luôn
        guard("bv", "()V", "input");
        guard("bG", "()V", "tick");
        guard("cl", "()V", "noPaging");
        guard("a", "(IZ)V", "noPaging");

        // --- bs(): `if (this.W <= 0)` ngay trước đoạn đổi tab bằng phím trái/phải
        int n = 0;
        for (AbstractInsnNode i : method("bs", "()V").instructions.toArray()) {
            if (i.getOpcode() == GETFIELD && ((FieldInsnNode) i).name.equals("W") && ((FieldInsnNode) i).desc.equals("B")) {
                method("bs", "()V").instructions.set(i, call("sideKeys", "(La/aa;)I"));
                n++;
            }
        }
        expect("bs().W", n, 1);

        // --- vị trí menu: (im + 1) * hG → BagGrid.bottomOf(this)
        n = 0;
        for (MethodNode m : cn.methods) {
            for (AbstractInsnNode i : m.instructions.toArray()) {
                if (!field(i, "im")) continue;
                AbstractInsnNode one = i.getNext(), add = next(one), self = next(add), hg = next(self), mul = next(hg);
                if (op(one, ICONST_1) && op(add, IADD) && op(self, ALOAD) && field(hg, "hG") && op(mul, IMUL)) {
                    for (AbstractInsnNode d : new AbstractInsnNode[]{one, add, self, hg, mul}) m.instructions.remove(d);
                    m.instructions.set(i, call("bottomOf", "(La/aa;)I"));
                    n++;
                }
            }
        }
        if (n < 3) throw new IllegalStateException("menu position: " + n + " match(es)");

        // --- accessor cho field bị trùng tên (javac không phân biệt được theo kiểu)
        getter("bgTabCount", "()I", false, get(GETFIELD, AA, "c", "[[Ljava/lang/String;"), new InsnNode(ARRAYLENGTH));
        getter("bgShopType", "()I", false, get(GETFIELD, AA, "if", "I"));
        getter("bgMain", "()La/aa;", true, get(GETSTATIC, "a/ai", "a", "La/aa;"));
        getter("bgSide", "()La/aa;", true, get(GETSTATIC, "a/ai", "b", "La/aa;"));
        getter("bgKeys", "()[Z", true, get(GETSTATIC, "a/ai", "d", "[Z"));
        getter("bgSparkColors", "()[[I", true, get(GETSTATIC, AA, "k", "[[I"));
        getter("bgDescFont", "()La/bP;", true, get(GETSTATIC, "a/bP", "q", "La/bP;"));
        getter("bgBody", "()" + ITEMS, true, me(), get(GETFIELD, "a/c", "c", ITEMS));
        getter("bgBag", "()" + ITEMS, true, me(), get(GETFIELD, "a/c", "a", ITEMS));
        getter("bgBox", "()" + ITEMS, true, me(), get(GETFIELD, "a/c", "b", ITEMS));

        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        cn.accept(cw);
        Files.write(file, cw.toByteArray());
        System.out.println("a/aa.class");
    }

    static int open(int acc) {
        return acc & ~(ACC_PRIVATE | ACC_PROTECTED) | ACC_PUBLIC;
    }

    static MethodNode method(String name, String desc) {
        for (MethodNode m : cn.methods) if (m.name.equals(name) && m.desc.equals(desc)) return m;
        throw new IllegalStateException("missing a/aa." + name + desc);
    }

    static void replace(String name, String desc, String target, String tdesc, int load, int ret) {
        MethodNode m = method(name, desc);
        m.instructions.clear();
        m.tryCatchBlocks.clear();
        m.localVariables = null;
        m.instructions.add(new VarInsnNode(ALOAD, 0));
        m.instructions.add(new VarInsnNode(load, 1));
        m.instructions.add(call(target, tdesc));
        m.instructions.add(new InsnNode(ret));
    }

    static void guard(String name, String desc, String target) {
        LabelNode go = new LabelNode();
        InsnList l = new InsnList();
        l.add(new VarInsnNode(ALOAD, 0));
        l.add(call(target, "(La/aa;)Z"));
        l.add(new JumpInsnNode(IFEQ, go));
        l.add(new InsnNode(RETURN));
        l.add(go);
        method(name, desc).instructions.insert(l);
    }

    static void getter(String name, String desc, boolean isStatic, AbstractInsnNode... body) {
        MethodNode m = new MethodNode(ACC_PUBLIC | ACC_FINAL | (isStatic ? ACC_STATIC : 0), name, desc, null, null);
        if (!isStatic) m.instructions.add(new VarInsnNode(ALOAD, 0));
        for (AbstractInsnNode i : body) m.instructions.add(i);
        m.instructions.add(new InsnNode(Type.getReturnType(desc).getOpcode(IRETURN)));
        cn.methods.add(m);
    }

    static MethodInsnNode call(String name, String desc) {
        return new MethodInsnNode(INVOKESTATIC, PATCH, name, desc, false);
    }

    static MethodInsnNode me() {
        return new MethodInsnNode(INVOKESTATIC, "a/c", "a", "()La/c;", false);
    }

    static FieldInsnNode get(int op, String owner, String name, String desc) {
        return new FieldInsnNode(op, owner, name, desc);
    }

    static AbstractInsnNode next(AbstractInsnNode i) {
        return i == null ? null : i.getNext();
    }

    static boolean op(AbstractInsnNode i, int op) {
        return i != null && i.getOpcode() == op;
    }

    static boolean field(AbstractInsnNode i, String name) {
        return op(i, GETFIELD) && ((FieldInsnNode) i).name.equals(name) && ((FieldInsnNode) i).desc.equals("I")
                && ((FieldInsnNode) i).owner.equals(AA);
    }

    static void expect(String what, int got, int want) {
        if (got != want) throw new IllegalStateException(what + ": " + got + " match(es), expected " + want);
    }
}

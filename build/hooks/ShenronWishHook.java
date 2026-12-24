import java.nio.file.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/**
 * ShenronWishHook — gắn patch/ShenronWish.java vào menu điều ước a/a/m.class và patch/PowerLimit.class gốc.
 *
 * inject.sh tự chạy file này khi ShenronWish nằm trong danh sách patch.
 * Usage: java -cp asm.jar:asm-tree.jar:<dir> ShenronWishHook <classes-root>
 * In ra mỗi dòng 1 class đã sửa. Không khớp bytecode mong đợi → exit 1.
 */
public class ShenronWishHook implements Opcodes {
    static final String M = "a/a/m", LIMIT = "patch/PowerLimit", PATCH = "patch/ShenronWish";
    static final String H = "a/a/H", LH = "La/a/H;", CHAR = "a/c";
    static Path root;

    public static void main(String[] args) throws Exception {
        root = Paths.get(args[0]);
        wishMenu();
        powerLimit();
    }

    static void wishMenu() throws Exception {
        ClassNode cn = read(M);

        // --- <clinit>: trang 1 của rồng 1 sao (ay) thêm nút đổi chiêu 4
        int n = 0;
        MethodNode init = method(cn, "<clinit>", "()V");
        for (AbstractInsnNode i : init.instructions.toArray()) {
            if (!field(i, PUTSTATIC, M, "ay", "[Ljava/lang/String;")) continue;
            init.instructions.insertBefore(i, call(PATCH, "addOption", "([Ljava/lang/String;)[Ljava/lang/String;"));
            n++;
        }
        expect("wish page 1", n, 1);

        // --- aq() (thực hiện điều ước): ngay sau kiểm tra null, trước `if (wX == 3)`
        MethodNode grant = method(cn, "aq", "()Z");
        AbstractInsnNode first = null;
        for (AbstractInsnNode i : grant.instructions.toArray()) {
            if (field(i, GETSTATIC, M, "wX", "I")) {
                first = i;
                break;
            }
        }
        if (first == null) throw new IllegalStateException("wish grant site");
        LabelNode go = new LabelNode();
        InsnList l = new InsnList();
        l.add(new FieldInsnNode(GETSTATIC, M, "wX", "I"));
        l.add(new FieldInsnNode(GETSTATIC, M, "wY", "I"));
        l.add(call(PATCH, "handles", "(II)Z"));
        l.add(new JumpInsnNode(IFEQ, go));
        l.add(new VarInsnNode(ALOAD, 0));
        l.add(new FieldInsnNode(GETSTATIC, M, "wX", "I"));
        l.add(call(PATCH, "grant", "(" + LH + "I)Z"));
        l.add(new InsnNode(IRETURN));
        l.add(go);
        grant.instructions.insertBefore(first, l);

        // --- accessor cho member package-private / trùng tên (javac không phân biệt được theo kiểu)
        // a/a/l.class có thể đã bị bước dedup của inject.sh gỡ khỏi classpath → chỉ gọi, không đọc
        method(cn, "w", "(I)I");
        add(cn, "wishRandom", "(I)I", new VarInsnNode(ILOAD, 0), call(M, "w", "(I)I"));
        add(cn, "wishRefresh", "(" + LH + ")V", new VarInsnNode(ALOAD, 0), call("a/a/l", "g", "(" + LH + ")V"));
        add(cn, "wishHud", "(" + LH + ")V",
                call(CHAR, "a", "()La/c;"), new VarInsnNode(ALOAD, 0),
                new FieldInsnNode(GETFIELD, H, "bT", "J"), new FieldInsnNode(PUTFIELD, CHAR, "a", "J"),
                call(CHAR, "a", "()La/c;"), new VarInsnNode(ALOAD, 0),
                new FieldInsnNode(GETFIELD, H, "bU", "J"), new FieldInsnNode(PUTFIELD, CHAR, "i", "J"));
        write(cn);
    }

    static void powerLimit() throws Exception {
        ClassNode cn = read(LIMIT);

        // --- clamp(): `if (x > cap) x = cap` của sức mạnh, tiềm năng, sức mạnh trên HUD
        MethodNode clamp = method(cn, "clamp", "(" + LH + ")Z");
        int n = 0;
        for (AbstractInsnNode i : clamp.instructions.toArray()) {
            if (i.getOpcode() != LLOAD) continue;
            AbstractInsnNode next = real(i, true), value = next.getOpcode() == LCMP ? real(i, false) : next;
            String cap = null;
            for (int op : new int[]{GETFIELD, PUTFIELD}) {
                if (field(value, op, H, "bT", "J") || field(value, op, CHAR, "a", "J")) cap = "powerCap";
                if (field(value, op, H, "bU", "J")) cap = "potentialCap";
            }
            if (cap == null) continue;
            clamp.instructions.insert(i, call(PATCH, cap, "(J)J"));
            n++;
        }
        expect("clamp", n, 6);

        // --- addSelf(): đã chạm trần thì gốc gán bT = cap → bỏ phép gán (clamp() lo phần cắt)
        MethodNode gain = method(cn, "addSelf", "(" + LH + "JJ)J");
        n = 0;
        for (AbstractInsnNode i : gain.instructions.toArray()) {
            if (!field(i, PUTFIELD, H, "bT", "J") || real(i, false).getOpcode() != LLOAD) continue;
            gain.instructions.insertBefore(i, new InsnNode(POP2));
            gain.instructions.set(i, new InsnNode(POP));
            n++;
        }
        expect("addSelf cap", n, 1);

        // --- ensure(): lúc nạp nhân vật (gán loadedFor)
        MethodNode ensure = method(cn, "ensure", "(" + LH + ")V");
        n = 0;
        for (AbstractInsnNode i : ensure.instructions.toArray()) {
            if (!field(i, PUTSTATIC, LIMIT, "loadedFor", "Ljava/lang/String;")) continue;
            InsnList l = new InsnList();
            l.add(new VarInsnNode(ALOAD, 0));
            l.add(call(PATCH, "loaded", "(" + LH + ")V"));
            ensure.instructions.insert(i, l);
            n++;
        }
        expect("ensure", n, 1);
        write(cn);
    }

    static MethodInsnNode call(String owner, String name, String desc) {
        return new MethodInsnNode(INVOKESTATIC, owner, name, desc, false);
    }

    static boolean field(AbstractInsnNode i, int op, String owner, String name, String desc) {
        if (i == null || i.getOpcode() != op) return false;
        FieldInsnNode f = (FieldInsnNode) i;
        return f.owner.equals(owner) && f.name.equals(name) && f.desc.equals(desc);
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

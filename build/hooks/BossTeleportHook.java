import java.nio.file.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/**
 * BossTeleportHook — gắn patch/BossTeleport.java vào bảng "Thông báo boss thế giới" (a/aa.class)
 * và bước chọn khu sau khi tải map (patch/OfflineZone.class).
 *
 * inject.sh tự chạy file này khi BossTeleport nằm trong danh sách patch.
 * Usage: java -cp asm.jar:asm-tree.jar:<dir> BossTeleportHook <classes-root>
 * In ra mỗi dòng 1 class đã sửa. Không khớp bytecode mong đợi → exit 1.
 */
public class BossTeleportHook implements Opcodes {
    static final String AA = "a/aa", AO = "a/ao", ZONE = "patch/OfflineZone", PATCH = "patch/BossTeleport";
    static final String STRING = "Ljava/lang/String;";
    static Path root;

    public static void main(String[] args) throws Exception {
        root = Paths.get(args[0]);
        hookPanel();
        hookZone();
    }

    static void hookPanel() throws Exception {
        ClassNode aa = read(AA);

        // --- bX(): `if (BN.active()) return;` → gọi BossTeleport.click trước khi return
        MethodNode m = method(aa, "bX", "()V");
        AbstractInsnNode active = next(m.instructions.getFirst());
        AbstractInsnNode jump = next(active.getNext());
        AbstractInsnNode exit = next(jump.getNext());
        if (!(active instanceof MethodInsnNode) || !((MethodInsnNode) active).owner.equals("patch/BN")
                || !((MethodInsnNode) active).name.equals("active") || jump.getOpcode() != IFEQ || exit.getOpcode() != RETURN)
            throw new IllegalStateException("bX(): boss panel guard");
        InsnList l = new InsnList();
        l.add(self());
        l.add(new MethodInsnNode(INVOKESTATIC, PATCH, "click", "(La/aa;)V", false));
        m.instructions.insertBefore(exit, l);

        // --- accessor cho member private / trùng tên (javac không phân biệt được theo kiểu)
        add(aa, "btRow", "(La/aa;)I", self(), get(AA, "im", "I"));
        add(aa, "btCount", "(La/aa;)I", self(), get(AA, "D", "La/O;"), size());
        add(aa, "btName", "(La/aa;I)" + STRING, self(), get(AA, "D", "La/O;"), row(), element(),
                new TypeInsnNode(CHECKCAST, AO), get(AO, "p", "La/c;"), get("a/c", "h", STRING));
        add(aa, "btStatus", "(La/aa;I)" + STRING, self(), get(AA, "D", "La/O;"), row(), element(),
                new TypeInsnNode(CHECKCAST, AO), get(AO, "ak", STRING));
        method(aa, "bI", "()V");
        add(aa, "btClose", "(La/aa;)V", self(), new MethodInsnNode(INVOKEVIRTUAL, AA, "bI", "()V", false));
        // Mở menu ngay dưới dòng đang chọn, như menu bạn bè gốc
        method(read("a/aD"), "b", "(La/O;II)V");
        field("a/ai", "a", "La/aD;", true);
        add(aa, "btMenu", "(La/aa;La/O;)V",
                new FieldInsnNode(GETSTATIC, "a/ai", "a", "La/aD;"), new VarInsnNode(ALOAD, 1),
                self(), get(AA, "hC", "I"),
                self(), get(AA, "im", "I"), new InsnNode(ICONST_1), new InsnNode(IADD),
                self(), get(AA, "hG", "I"), new InsnNode(IMUL),
                self(), get(AA, "hK", "I"), new InsnNode(ISUB),
                self(), get(AA, "ih", "I"), new InsnNode(IADD),
                new MethodInsnNode(INVOKEVIRTUAL, "a/aD", "b", "(La/O;II)V", false));
        write(aa);
    }

    /** Qua map mới game luôn vào khu 0: hỏi BossTeleport xem có đang bay tới boss ở khu khác không. */
    static void hookZone() throws Exception {
        ClassNode zone = read(ZONE);
        field(ZONE, "currentZone", "I", true);
        MethodNode m = method(zone, "onWorldLoaded", "()V");
        AbstractInsnNode at = null;
        for (AbstractInsnNode i : m.instructions.toArray()) {
            if (i.getOpcode() != PUTSTATIC || !((FieldInsnNode) i).name.equals("currentMap")) continue;
            if (at != null) throw new IllegalStateException("onWorldLoaded(): more than one currentMap write");
            at = i;
        }
        if (at == null || !(at.getPrevious() instanceof VarInsnNode) || ((VarInsnNode) at.getPrevious()).var != 0)
            throw new IllegalStateException("onWorldLoaded(): currentMap write");
        InsnList l = new InsnList();
        l.add(new VarInsnNode(ILOAD, 0));
        l.add(new FieldInsnNode(GETSTATIC, ZONE, "currentZone", "I"));
        l.add(new MethodInsnNode(INVOKESTATIC, PATCH, "zoneOnArrival", "(II)I", false));
        l.add(new FieldInsnNode(PUTSTATIC, ZONE, "currentZone", "I"));
        m.instructions.insert(at, l);
        write(zone);
    }

    static VarInsnNode self() {
        return new VarInsnNode(ALOAD, 0);
    }

    static VarInsnNode row() {
        return new VarInsnNode(ILOAD, 1);
    }

    static MethodInsnNode size() {
        return new MethodInsnNode(INVOKEVIRTUAL, "a/O", "size", "()I", false);
    }

    static MethodInsnNode element() {
        return new MethodInsnNode(INVOKEVIRTUAL, "a/O", "elementAt", "(I)Ljava/lang/Object;", false);
    }

    /** Lệnh thật đầu tiên kể từ i (bỏ qua label / số dòng / frame). */
    static AbstractInsnNode next(AbstractInsnNode i) {
        while (i.getOpcode() < 0) i = i.getNext();
        return i;
    }

    /** Lệnh đọc field không static, kiểm tra field có thật trong class (sai kiểu thì chỉ lộ ra lúc chơi). */
    static FieldInsnNode get(String owner, String name, String desc) throws Exception {
        field(owner, name, desc, false);
        return new FieldInsnNode(GETFIELD, owner, name, desc);
    }

    static void field(String owner, String name, String desc, boolean isStatic) throws Exception {
        for (FieldNode f : read(owner).fields)
            if (f.name.equals(name) && f.desc.equals(desc) && isStatic == ((f.access & ACC_STATIC) != 0)) return;
        throw new IllegalStateException("missing " + owner + "." + name + ":" + desc);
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

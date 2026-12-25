import java.nio.file.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/**
 * RebirthHook — gắn patch/Rebirth.java vào bảng tính chỉ số (a/a/x), menu Quốc Vương, PowerLimit và mã save.
 *
 * inject.sh tự chạy file này khi Rebirth nằm trong danh sách patch.
 * Usage: java -cp asm.jar:asm-tree.jar:<dir> RebirthHook <classes-root>
 * In ra mỗi dòng 1 class đã sửa. Không khớp bytecode mong đợi → exit 1.
 */
public class RebirthHook implements Opcodes {
    static final String PATCH = "patch/Rebirth", X = "a/a/x", LH = "La/a/H;", LIMIT = "patch/PowerLimit";
    static final String LABELS = "[Ljava/lang/String;";
    static Path root;

    public static void main(String[] args) throws Exception {
        root = Paths.get(args[0]);
        stats();
        kingMenu();
        powerLimit();
        saveData();
    }

    /** p(H) tính tổng chỉ số: nhân thêm % vào HP, KI, sức đánh ngay trước khi ghi vào nhân vật. */
    static void stats() throws Exception {
        ClassNode x = read(X);
        MethodNode m = method(x, "p", "(" + LH + ")V");
        String[] fields = {"xH", "xI", "vR"};
        int n = 0;
        for (AbstractInsnNode i : m.instructions.toArray()) {
            // x.c((long) v) rồi putfield H.xH / xI / vR
            if (!(i instanceof MethodInsnNode) || !((MethodInsnNode) i).owner.equals(X)
                    || !((MethodInsnNode) i).name.equals("c") || !((MethodInsnNode) i).desc.equals("(J)I")) continue;
            AbstractInsnNode put = i.getNext();
            if (n == 3 || put.getOpcode() != PUTFIELD || !((FieldInsnNode) put).name.equals(fields[n]))
                throw new IllegalStateException("stat totals");
            m.instructions.insertBefore(i, list(new VarInsnNode(ALOAD, 0), call(PATCH, "boost", "(J" + LH + ")J")));
            n++;
        }
        expect("stat totals", n, 3);
        method(x, "b", "(" + LH + "Z)V");
        add(x, "rbRefresh", "(" + LH + ")V", new VarInsnNode(ALOAD, 0), new InsnNode(ICONST_1),
                call(X, "b", "(" + LH + "Z)V"));
        write(x);
    }

    static void kingMenu() throws Exception {
        ClassNode menus = read("patch/KarinMenus");
        MethodNode labels = method(menus, "labels", "(II)" + LABELS);
        for (AbstractInsnNode i : labels.instructions.toArray())
            if (i.getOpcode() == ARETURN) labels.instructions.insertBefore(i, list(new VarInsnNode(ILOAD, 0),
                    new VarInsnNode(ILOAD, 1), call(PATCH, "kingMenu", "(" + LABELS + "II)" + LABELS)));
        write(menus);

        // --- handleKing(button): if (Rebirth.onKingSelect(button, kingState)) return true;
        String owner = "patch/KaioLimitMenu";
        ClassNode kaio = read(owner);
        field(kaio, "kingState", "I");
        if ((kaio.version & 0xFFFF) >= V1_6) throw new IllegalStateException(owner + " needs stack map frames");
        LabelNode go = new LabelNode();
        method(kaio, "handleKing", "(I)Z").instructions.insert(list(new VarInsnNode(ILOAD, 0),
                new FieldInsnNode(GETSTATIC, owner, "kingState", "I"), call(PATCH, "onKingSelect", "(II)Z"),
                new JumpInsnNode(IFEQ, go), new InsnNode(ICONST_1), new InsnNode(IRETURN), go));
        write(kaio);
    }

    /** rbReset(h): giới hạn sức mạnh bản thân về bậc 0, lưu, rồi nạp lại như lúc vào game. */
    static void powerLimit() throws Exception {
        ClassNode cn = read(LIMIT);
        field(cn, "selfLevel", "I");
        field(cn, "selfEnd", "J");
        field(cn, "loadedFor", "Ljava/lang/String;");
        method(cn, "save", "(" + LH + ")V");
        method(cn, "ensure", "(" + LH + ")V");
        add(cn, "rbReset", "(" + LH + ")V",
                new InsnNode(ICONST_0), new FieldInsnNode(PUTSTATIC, LIMIT, "selfLevel", "I"),
                new InsnNode(LCONST_0), new FieldInsnNode(PUTSTATIC, LIMIT, "selfEnd", "J"),
                new VarInsnNode(ALOAD, 0), call(LIMIT, "save", "(" + LH + ")V"),
                new InsnNode(ACONST_NULL), new FieldInsnNode(PUTSTATIC, LIMIT, "loadedFor", "Ljava/lang/String;"),
                new VarInsnNode(ALOAD, 0), call(LIMIT, "ensure", "(" + LH + ")V"));
        write(cn);
    }

    static void saveData() throws Exception {
        // --- mã save: danh sách khoá phụ (gán BASE_KEYS nhiều lần, lấy lần cuối)
        ClassNode extras = read("patch/SaveV6ExtrasBase");
        MethodNode init = method(extras, "<clinit>", "()V");
        AbstractInsnNode last = null;
        for (AbstractInsnNode i : init.instructions.toArray())
            if (i.getOpcode() == PUTSTATIC && ((FieldInsnNode) i).name.equals("BASE_KEYS")) last = i;
        if (last == null) throw new IllegalStateException("BASE_KEYS");
        init.instructions.insertBefore(last, call(PATCH, "saveKeys", "(" + LABELS + ")" + LABELS));
        forgetAfter(method(extras, "finishCommit", "(Ljava/lang/Object;)V"));
        write(extras);

        // --- tạo nhân vật mới / nhập mã save: dữ liệu cũ vừa bị xoá
        ClassNode wipe = read("patch/SaveIsolation");
        forgetAfter(method(wipe, "wipeGameplayStores", "()V"));
        write(wipe);
    }

    static void forgetAfter(MethodNode m) {
        for (AbstractInsnNode i : m.instructions.toArray())
            if (i.getOpcode() == RETURN) m.instructions.insertBefore(i, call(PATCH, "forget", "()V"));
    }

    static MethodInsnNode call(String owner, String name, String desc) {
        return new MethodInsnNode(INVOKESTATIC, owner, name, desc, false);
    }

    static void field(ClassNode cn, String name, String desc) {
        for (FieldNode f : cn.fields) if (f.name.equals(name) && f.desc.equals(desc) && (f.access & ACC_STATIC) != 0) return;
        throw new IllegalStateException("missing " + cn.name + "." + name + ":" + desc);
    }

    static InsnList list(AbstractInsnNode... body) {
        InsnList l = new InsnList();
        for (AbstractInsnNode i : body) l.add(i);
        return l;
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

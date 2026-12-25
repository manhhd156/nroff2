import java.nio.file.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/**
 * InfiniteTowerHook — gắn patch/InfiniteTower.java vào patch/DeathArena.class. Game gốc đã gọi DeathArena
 * ở mọi chỗ cần thiết (mỗi khung hình, lọc boss, mở / chọn menu NPC) nên không phải sửa class nào khác.
 *
 * inject.sh tự chạy file này khi InfiniteTower nằm trong danh sách patch.
 * Usage: java -cp asm.jar:asm-tree.jar:<dir> InfiniteTowerHook <classes-root>
 * In ra mỗi dòng 1 class đã sửa. Không khớp bytecode mong đợi → exit 1.
 */
public class InfiniteTowerHook implements Opcodes {
    static final String ARENA = "patch/DeathArena", ME = "a/c", PATCH = "patch/InfiniteTower";
    static final String OBJ = "Ljava/lang/Object;", LABELS = "[Ljava/lang/String;";
    static Path root;

    public static void main(String[] args) throws Exception {
        root = Paths.get(args[0]);
        ClassNode arena = read(ARENA);

        method(arena, "tick", "()V").instructions.insert(call("tick", "()V"));

        // --- filterNativeBossAllowed(allowed, id, map): allowed = InfiniteTower.allowed(allowed, id, map)
        InsnList l = new InsnList();
        for (int i = 0; i < 3; i++) l.add(new VarInsnNode(ILOAD, i));
        l.add(call("allowed", "(ZII)Z"));
        l.add(new VarInsnNode(ISTORE, 0));
        method(arena, "filterNativeBossAllowed", "(ZII)Z").instructions.insert(l);

        // --- mở / chọn menu NPC: tháp xử lý rồi thì thôi
        returnTrueIf(method(arena, "onNpcOpenPacket", "([B)Z"), new VarInsnNode(ALOAD, 0), call("onNpcOpen", "([B)Z"));
        returnTrueIf(method(arena, "onNpcSelect", "(III)Z"), new VarInsnNode(ILOAD, 1), new VarInsnNode(ILOAD, 2),
                call("onNpcSelect", "(II)Z"));

        // --- showArenaMenu(): am.a(labels, npc) → am.a(InfiniteTower.arenaMenu(labels), npc)
        MethodNode show = method(arena, "showArenaMenu", "()V");
        int n = 0;
        for (AbstractInsnNode i : show.instructions.toArray()) {
            if (!(i instanceof MethodInsnNode) || !((MethodInsnNode) i).owner.equals("a/am")
                    || !((MethodInsnNode) i).desc.equals("(" + LABELS + "La/bV;)V")) continue;
            l = new InsnList();
            l.add(new InsnNode(SWAP));
            l.add(call("arenaMenu", "(" + LABELS + ")" + LABELS));
            l.add(new InsnNode(SWAP));
            show.instructions.insertBefore(i, l);
            n++;
        }
        if (n != 2) throw new IllegalStateException("showArenaMenu(): " + n + " menu call(s), expected 2");

        MethodNode position = method(arena, "positionPlayer", "(II)V");
        position.access = position.access & ~ACC_PRIVATE | ACC_PUBLIC;

        // --- accessor nhân vật: patch dùng thẳng kiểu a.c thì javac 17 tự sập khi biên dịch chung
        add(arena, "itBossId", "(" + OBJ + ")I", new VarInsnNode(ALOAD, 0), new TypeInsnNode(CHECKCAST, ME), get("z", "I"));
        add(arena, "itHp", "(" + OBJ + ")J", new VarInsnNode(ALOAD, 0), new TypeInsnNode(CHECKCAST, ME), get("c", "J"));
        method(read(ME), "a", "()La/c;");
        method(read("patch/DH23Access"), "alive", "(La/c;)Z");
        add(arena, "itPlayerAlive", "()Z", new MethodInsnNode(INVOKESTATIC, ME, "a", "()La/c;", false),
                new MethodInsnNode(INVOKESTATIC, "patch/DH23Access", "alive", "(La/c;)Z", false));
        write(arena);
    }

    /** Đầu hàm: if (`test`) return true; */
    static void returnTrueIf(MethodNode m, AbstractInsnNode... test) {
        LabelNode go = new LabelNode();
        InsnList l = new InsnList();
        for (AbstractInsnNode i : test) l.add(i);
        l.add(new JumpInsnNode(IFEQ, go));
        l.add(new InsnNode(ICONST_1));
        l.add(new InsnNode(IRETURN));
        l.add(go);
        // Class v52 bắt buộc có frame ở đích nhảy; đầu hàm nên biến cục bộ chỉ gồm tham số
        l.add(new FrameNode(F_SAME, 0, null, 0, null));
        m.instructions.insert(l);
    }

    static MethodInsnNode call(String name, String desc) {
        return new MethodInsnNode(INVOKESTATIC, PATCH, name, desc, false);
    }

    /** Đọc field của nhân vật, kiểm tra field có thật (sai kiểu thì chỉ lộ ra lúc chơi). */
    static FieldInsnNode get(String name, String desc) throws Exception {
        for (FieldNode f : read(ME).fields)
            if (f.name.equals(name) && f.desc.equals(desc) && (f.access & ACC_STATIC) == 0)
                return new FieldInsnNode(GETFIELD, ME, name, desc);
        throw new IllegalStateException("missing " + ME + "." + name + ":" + desc);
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

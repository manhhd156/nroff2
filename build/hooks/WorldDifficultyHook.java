import java.nio.file.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/**
 * WorldDifficultyHook — gắn patch/WorldDifficulty.java vào sát thương boss (a/a/d, DH23Access, RoseDamageFix)
 * và vào các bảng rơi đồ của boss.
 *
 * inject.sh tự chạy file này khi WorldDifficulty nằm trong danh sách patch.
 * Usage: java -cp asm.jar:asm-tree.jar:<dir> WorldDifficultyHook <classes-root>
 * In ra mỗi dòng 1 class đã sửa. Không khớp bytecode mong đợi → exit 1.
 */
public class WorldDifficultyHook implements Opcodes {
    static final String PATCH = "patch/WorldDifficulty", ACCESS = "patch/DH23Access", CHAR = "a/c";
    static final String OBJ = "Ljava/lang/Object;", C = "La/c;";
    static final int ROSE = -30111;
    static Path root;

    public static void main(String[] args) throws Exception {
        root = Paths.get(args[0]);
        nativeBosses();
        directHits();
        roseHits();

        // --- quay bảng rơi đồ nhiều lần
        loot("patch/CR", "dropLoot", "(" + C + ")V", null);
        loot("patch/CC", "dropLoot", "(" + C + ")V", null);
        loot("patch/GC", "dropLoot", "(" + C + ")V", null);
        loot("patch/BG", "dropChainLoot", "(" + C + ")V", null);
        loot("patch/BG", "dropWhiteLoot", "(" + C + ")V", null);
        loot("patch/RoseGreenDrop", "tryDrop", "(" + C + ")V", null);
        loot("patch/NamekSquadWorldChain", "dropLoot", "(" + C + "I)V", null);
        loot("patch/GalaxyWarriorChain", "dropGroupLoot", "(" + C + "I)V", null);
        loot("patch/GalaxyWarriorChain", "dropSuperLoot", "(" + C + ")V", null);
        loot("patch/MuiBossLoot", "onBossDead", "(" + C + ")V", null);
        loot("patch/BeastBossLoot", "onBossDead", "(" + C + ")V", null);
        loot("patch/BrolyZBossLoot515", "onBossDead", "(" + C + ")V", null);
        loot("patch/WorldBossWhetstoneDrop", "tryDrop", "(" + C + ")V", null);
        loot("patch/BlackRoseCollectionDrop", "tryDrop", "(" + C + ")V", null);
        loot("patch/Buff2BossDrop", "onBossDead", "(" + C + ")V", null);
        // 3 bảng này nhớ boss đã phát thưởng để không phát 2 lần
        loot("patch/FutureBlackChainV918", "onBossDead", "(" + C + ")V", "lastDead");
        loot("patch/EgoBossLoot", "onBossDead", "(" + C + ")V", "lastRewarded");
        loot("patch/BrolyBossLoot400", "onBossDead", "(" + C + ")V", "lastRewarded");
        chilledLoot();
    }

    /** Bảng boss gốc: sát thương boss nhận và gây ra (cho người chơi, cho đệ tử). */
    static void nativeBosses() throws Exception {
        ClassNode d = read("a/a/d");
        int in = 0, out = 0;
        for (MethodNode m : d.methods) {
            for (AbstractInsnNode i : m.instructions.toArray()) {
                if (calls(i, "patch/EgoIntroDamageMux", "adjustIncomingDamage")) {
                    m.instructions.insert(i, list(copy(i, ALOAD), call("scaleIncoming", "(J" + OBJ + ")J")));
                    in++;
                } else if (calls(i, "patch/GalaxyWarriorChain", "adjustDamage")) {
                    m.instructions.insert(i, list(copy(i, ILOAD), call("scaleOutgoing", "(JI)J")));
                    out++;
                }
            }
        }
        expect("boss incoming damage", in, 1);
        expect("boss outgoing damage", out, 2);
        write(d);
    }

    static void directHits() throws Exception {
        ClassNode access = read(ACCESS);
        method(access, "damage", "(" + C + "J)V").instructions.insert(list(new VarInsnNode(LLOAD, 1),
                new VarInsnNode(ALOAD, 0), call("scaleDirect", "(J" + OBJ + ")J"), new VarInsnNode(LSTORE, 1)));

        // --- accessor nhân vật: patch dùng thẳng kiểu a.c thì javac 17 tự sập khi biên dịch chung
        forward(access, "wdId", "z", "I");
        forward(access, "wdHp", "hp", "J");
        forward(access, "wdMaxHp", "maxHp", "J");
        method(access, "player", "()" + C);
        add(access, "wdPlayer", "()" + OBJ, new MethodInsnNode(INVOKESTATIC, ACCESS, "player", "()" + C, false));
        write(access);
    }

    /** Black Goku Rose tự đánh bằng hàm riêng. */
    static void roseHits() throws Exception {
        ClassNode rose = read("patch/RoseDamageFix");
        MethodNode m = method(rose, "roseDamage", "()J");
        int n = 0;
        for (AbstractInsnNode i : m.instructions.toArray()) {
            if (i.getOpcode() != LRETURN) continue;
            m.instructions.insertBefore(i, list(new LdcInsnNode(ROSE), call("scaleOutgoing", "(JI)J")));
            n++;
        }
        expect("rose damage", n, 1);
        write(rose);
    }

    /**
     * Đổi tên hàm rơi đồ `name` thành `name$1`, thay bằng hàm gọi nó WorldDifficulty.rolls(boss) lần.
     * `once` = field giữ boss đã phát thưởng: xoá trước mỗi lần quay thêm, và chỉ quay thêm nếu lần đầu có phát.
     */
    static void loot(String owner, String name, String desc, String once) throws Exception {
        ClassNode cn = read(owner);
        MethodNode old = method(cn, name, desc);
        if ((old.access & ACC_STATIC) == 0) throw new IllegalStateException(owner + "." + name + " is not static");
        if (once != null) {
            boolean found = false;
            for (FieldNode f : cn.fields) found |= f.name.equals(once) && f.desc.equals(C) && (f.access & ACC_STATIC) != 0;
            if (!found) throw new IllegalStateException("missing " + owner + "." + once);
        }
        old.name = name + "$1";
        boolean frames = (cn.version & 0xFFFF) >= V1_6;
        boolean withIndex = desc.contains("I)");
        int n = withIndex ? 2 : 1;

        MethodNode m = new MethodNode(old.access, name, desc, null, null);
        InsnList l = m.instructions;
        LabelNode first = new LabelNode(), loop = new LabelNode(), end = new LabelNode();
        l.add(new InsnNode(ICONST_1));
        l.add(new VarInsnNode(ISTORE, n));
        if (once != null) {
            // Boss này phát thưởng rồi: để hàm gốc tự bỏ qua, không quay thêm
            l.add(new FieldInsnNode(GETSTATIC, owner, once, C));
            l.add(new VarInsnNode(ALOAD, 0));
            l.add(new JumpInsnNode(IF_ACMPEQ, first));
        }
        l.add(new VarInsnNode(ALOAD, 0));
        l.add(call("rolls", "(" + OBJ + ")I"));
        l.add(new VarInsnNode(ISTORE, n));
        if (once != null) {
            l.add(first);
            if (frames) l.add(new FrameNode(F_APPEND, 1, new Object[]{INTEGER}, 0, null));
        }
        original(l, owner, old, withIndex);
        l.add(loop);
        if (frames) l.add(once != null ? new FrameNode(F_SAME, 0, null, 0, null)
                : new FrameNode(F_APPEND, 1, new Object[]{INTEGER}, 0, null));
        l.add(new IincInsnNode(n, -1));
        l.add(new VarInsnNode(ILOAD, n));
        l.add(new JumpInsnNode(IFLE, end));
        if (once != null) {
            l.add(new FieldInsnNode(GETSTATIC, owner, once, C));
            l.add(new VarInsnNode(ALOAD, 0));
            l.add(new JumpInsnNode(IF_ACMPNE, end));
            l.add(new InsnNode(ACONST_NULL));
            l.add(new FieldInsnNode(PUTSTATIC, owner, once, C));
        }
        original(l, owner, old, withIndex);
        l.add(new JumpInsnNode(GOTO, loop));
        l.add(end);
        if (frames) l.add(new FrameNode(F_SAME, 0, null, 0, null));
        l.add(new InsnNode(RETURN));
        cn.methods.add(m);
        write(cn);
    }

    static void original(InsnList l, String owner, MethodNode old, boolean withIndex) {
        l.add(new VarInsnNode(ALOAD, 0));
        if (withIndex) l.add(new VarInsnNode(ILOAD, 1));
        l.add(new MethodInsnNode(INVOKESTATIC, owner, old.name, old.desc, false));
    }

    /** Chilled rơi đồ ngay trong onDead(), không có hàm riêng nhận boss: lặp từng món. */
    static void chilledLoot() throws Exception {
        ClassNode ch = read("patch/CH");
        MethodNode dead = method(ch, "onDead", "(" + C + ")Z");
        int ball = 0;
        for (AbstractInsnNode i : dead.instructions.toArray()) {
            // drop5(m, 15, 1, -1, 0): 1 viên Ngọc Rồng 2 sao
            if (i.getOpcode() != BIPUSH || ((IntInsnNode) i).operand != 15 || i.getNext().getOpcode() != ICONST_1) continue;
            dead.instructions.set(i.getNext(), call("rolls", "()I"));
            ball++;
        }
        expect("chilled dragon ball", ball, 1);
        for (String name : new String[]{"dropCommon", "dropChill2Costume"}) {
            MethodNode old = method(ch, name, "(La/m;)V");
            old.name = name + "$1";
            MethodNode m = new MethodNode(old.access, name, old.desc, null, null);
            LabelNode loop = new LabelNode(), end = new LabelNode();
            if ((ch.version & 0xFFFF) >= V1_6) throw new IllegalStateException("patch/CH needs stack map frames");
            InsnList l = m.instructions;
            l.add(call("rolls", "()I"));
            l.add(new VarInsnNode(ISTORE, 1));
            l.add(loop);
            original(l, "patch/CH", old, false);
            l.add(new IincInsnNode(1, -1));
            l.add(new VarInsnNode(ILOAD, 1));
            l.add(new JumpInsnNode(IFGT, loop));
            l.add(end);
            l.add(new InsnNode(RETURN));
            ch.methods.add(m);
        }
        write(ch);
    }

    /** `(Object) → DH23Access.name((a.c) x)`. */
    static void forward(ClassNode access, String name, String target, String type) {
        method(access, target, "(" + C + ")" + type);
        add(access, name, "(" + OBJ + ")" + type, new VarInsnNode(ALOAD, 0), new TypeInsnNode(CHECKCAST, CHAR),
                new MethodInsnNode(INVOKESTATIC, ACCESS, target, "(" + C + ")" + type, false));
    }

    static boolean calls(AbstractInsnNode i, String owner, String name) {
        return i.getOpcode() == INVOKESTATIC && ((MethodInsnNode) i).owner.equals(owner) && ((MethodInsnNode) i).name.equals(name);
    }

    /** Bản sao của lệnh nạp tham số cuối, đứng ngay trước lời gọi i. */
    static AbstractInsnNode copy(AbstractInsnNode i, int op) {
        do i = i.getPrevious(); while (i.getOpcode() < 0);
        if (i.getOpcode() != op) throw new IllegalStateException("last argument is not a local variable");
        return new VarInsnNode(op, ((VarInsnNode) i).var);
    }

    static InsnList list(AbstractInsnNode... body) {
        InsnList l = new InsnList();
        for (AbstractInsnNode i : body) l.add(i);
        return l;
    }

    static MethodInsnNode call(String name, String desc) {
        return new MethodInsnNode(INVOKESTATIC, PATCH, name, desc, false);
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

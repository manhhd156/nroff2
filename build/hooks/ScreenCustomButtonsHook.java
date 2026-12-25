import java.nio.file.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/**
 * ScreenCustomButtonsHook — gắn patch/ScreenCustomButtons.java (kèm AutoBean, OutfitSets) vào
 * màn hình chơi a/am.class, nhân vật a/c.class và hàm mặc đồ a/a/x.class.
 *
 * inject.sh tự chạy file này khi ScreenCustomButtons nằm trong danh sách patch.
 * Usage: java -cp asm.jar:asm-tree.jar:<dir> ScreenCustomButtonsHook <classes-root>
 * In ra mỗi dòng 1 class đã sửa. Không khớp bytecode mong đợi → exit 1.
 */
public class ScreenCustomButtonsHook implements Opcodes {
    static final String AM = "a/am", ME = "a/c", AI = "a/ai", PATCH = "patch/ScreenCustomButtons";
    static final String OBJ = "Ljava/lang/Object;", IMAGE = "Ljavax/microedition/lcdui/Image;";
    static Path root;

    public static void main(String[] args) throws Exception {
        root = Paths.get(args[0]);
        hookScreen();
        hookPlayer();
        openEquip();
    }

    static void hookScreen() throws Exception {
        ClassNode am = read(AM);

        // --- ak(): sau các điều kiện khoá điều khiển, ngay trước đoạn xử lý chạm `if (ai.cj && ...)`
        MethodNode input = method(am, "ak", "()V");
        AbstractInsnNode at = null;
        for (AbstractInsnNode i = input.instructions.getFirst(); at == null && i != null; i = i.getNext())
            if (i instanceof FieldInsnNode && ((FieldInsnNode) i).owner.equals(AI) && ((FieldInsnNode) i).name.equals("cj"))
                at = i;
        if (at == null || prev(at).getOpcode() != IFNE
                || !(prev(prev(at)) instanceof FieldInsnNode) || !((FieldInsnNode) prev(prev(at))).name.equals("eV"))
            throw new IllegalStateException("ak(): input site");
        InsnList l = new InsnList();
        l.add(new VarInsnNode(ALOAD, 0));
        l.add(new MethodInsnNode(INVOKESTATIC, PATCH, "tick", "(La/am;)V", false));
        input.instructions.insertBefore(at, l);

        // --- aw(): vẽ sau cùng, đè lên các nút có sẵn
        MethodNode paint = method(am, "aw", "(La/Q;)V");
        int n = 0;
        for (AbstractInsnNode i : paint.instructions.toArray()) {
            if (i.getOpcode() != RETURN) continue;
            l = new InsnList();
            l.add(new VarInsnNode(ALOAD, 0));
            l.add(new VarInsnNode(ALOAD, 1));
            l.add(new MethodInsnNode(INVOKESTATIC, PATCH, "paint", "(La/am;La/Q;)V", false));
            paint.instructions.insertBefore(i, l);
            n++;
        }
        if (n == 0) throw new IllegalStateException("aw(): no RETURN");

        // --- d(): chạy mỗi khung hình, kể cả khi đang mở hành trang / menu
        l = new InsnList();
        l.add(new VarInsnNode(ALOAD, 0));
        l.add(new MethodInsnNode(INVOKESTATIC, PATCH, "update", "(La/am;)V", false));
        method(am, "d", "()V").instructions.insert(l);

        // --- accessor cho member private / trùng tên (javac không phân biệt được theo kiểu)
        add(am, "scScreen", "()La/aG;", get(GETSTATIC, AI, "a", "La/aG;"));
        add(am, "scHeld", "()[Z", get(GETSTATIC, AI, "f", "[Z"));
        add(am, "scNut", "()" + IMAGE, get(GETSTATIC, AM, "bp", IMAGE));
        add(am, "scNutF", "()" + IMAGE, get(GETSTATIC, AM, "bq", IMAGE));
        add(am, "scPicked", "(La/am;)La/aK;", self(), get(GETFIELD, AM, "b", "La/aK;"));
        add(am, "scCaptcha", "(La/am;)" + OBJ, self(), get(GETFIELD, AM, "f", "La/m;"));
        add(am, "scObstructed", "(La/am;)Z", self(), own(am, "L", "()Z"));
        add(am, "scBusy", "(La/am;)Z", self(), own(am, "I", "()Z"));
        add(am, "scFire", "(La/am;)V", self(), new InsnNode(ICONST_0), new InsnNode(ICONST_1), own(am, "a", "(ZZ)V"));
        add(am, "scMotion", "(La/aK;)" + OBJ, get(GETSTATIC, AM, "a", "[La/bo;"), self(),
                get(GETFIELD, "a/aK", "Q", "S"), new InsnNode(AALOAD));
        add(am, "scMobX", "(La/m;)I", self(), new MethodInsnNode(INVOKEVIRTUAL, "a/m", "a", "()I", false));
        add(am, "scMobY", "(La/m;)I", self(), new MethodInsnNode(INVOKEVIRTUAL, "a/m", "b", "()I", false));
        forward(am, "scCanHitMob", AM, "a", "(La/m;)Z");
        forward(am, "scOnTile", "a/ba", "c", "(III)Z");
        forward(am, "scIcon", "a/aQ", "b", "(La/Q;IIIII)V");
        forward(am, "scToast", "a/a/E", "B", "(Ljava/lang/String;)V");
        forward(am, "scUseItem", "a/a/x", "p", "([B)Z");
        add(am, "scBag", "()La/a/H;", new MethodInsnNode(INVOKESTATIC, "a/a/r", "a", "()La/a/r;", false),
                get(GETFIELD, "a/a/r", "b", "La/a/H;"));
        // Menu nút bấm gốc ở cạnh dưới màn hình
        method(read("a/aD"), "a", "(La/O;)V");
        add(am, "scMenu", "(La/O;)V", get(GETSTATIC, AI, "a", "La/aD;"), self(),
                new MethodInsnNode(INVOKEVIRTUAL, "a/aD", "a", "(La/O;)V", false));
        // Nút đậu gốc (tự giữ hồi chiêu 10 giây)
        add(am, "scEatBean", "(La/am;)V", self(), own(am, "cT", "()V"));
        forward(am, "scEquip", "a/a/x", "f", "(La/a/H;I)Z");
        method(read("a/a/x"), "b", "(La/a/H;Z)V");
        add(am, "scRefresh", "(La/a/H;)V", self(), new InsnNode(ICONST_1),
                new MethodInsnNode(INVOKESTATIC, "a/a/x", "b", "(La/a/H;Z)V", false));
        playerAccessors(am);
        write(am);
    }

    /** Hàm mặc đồ từ hành trang (ô i) là private, mở ra cho am.scEquip gọi. */
    static void openEquip() throws Exception {
        ClassNode x = read("a/a/x");
        MethodNode m = method(x, "f", "(La/a/H;I)Z");
        m.access = m.access & ~ACC_PRIVATE | ACC_PUBLIC;
        write(x);
    }

    static void hookPlayer() throws Exception {
        ClassNode c = read(ME);
        for (FieldNode f : c.fields) if (f.name.equals("S") && f.desc.equals("Z")) f.access = f.access & ~ACC_PRIVATE | ACC_PUBLIC;

        // --- b(bo, int): bắt đầu hoạt ảnh ra chiêu; bỏ qua khi tung chiêu chồng lên chiêu đang diễn
        LabelNode go = new LabelNode();
        InsnList l = new InsnList();
        l.add(new MethodInsnNode(INVOKESTATIC, PATCH, "keepMotion", "()Z", false));
        l.add(new JumpInsnNode(IFEQ, go));
        l.add(new InsnNode(RETURN));
        l.add(go);
        method(c, "b", "(La/bo;I)V").instructions.insert(l);
        write(c);
    }

    /** Accessor của người chơi cũng đặt ở a.am: patch import a.c thì javac 17 tự sập khi biên dịch chung. */
    static void playerAccessors(ClassNode am) throws Exception {
        ClassNode c = read(ME);
        for (String[] m : new String[][]{{"P", "()V"}, {"S", "()V"}, {"b", "(La/c;)Z"}}) method(c, m[0], m[1]);
        value(am, "scSkill", "a", "La/aK;", "La/aK;");
        value(am, "scSkills", "b", "La/O;", "Ljava/util/Vector;");
        value(am, "scMob", "a", "La/m;", "La/m;");
        value(am, "scChar", "a", "La/c;", OBJ);
        value(am, "scMove", "a", "La/bT;", OBJ);
        value(am, "scPlaying", "a", "La/bo;", OBJ);
        value(am, "scStep", "b", "La/bo;", OBJ);
        value(am, "scArrow", "a", "La/bX;", OBJ);
        value(am, "scDart", "a", "La/aO;", OBJ);
        value(am, "scHp", "c", "J", "J");
        value(am, "scMaxHp", "d", "J", "J");
        value(am, "scKi", "b", "J", "J");
        value(am, "scMaxKi", "e", "J", "J");
        value(am, "scX", "p", "I", "I");
        value(am, "scY", "q", "I", "I");
        value(am, "scState", "w", "I", "I");
        value(am, "scPlanet", "D", "I", "I");
        value(am, "scStamina", "ab", "I", "I");
        value(am, "scSent", "S", "Z", "Z");
        value(am, "scCasting", "O", "Z", "Z");
        value(am, "scCharging", "w", "Z", "Z");
        // Nhiệm vụ hiện tại; 0 = chưa có / đang ở màn giới thiệu (game chưa hiện nút nào)
        LabelNode none = new LabelNode();
        add(am, "scTask", "()I", me(), get(GETFIELD, ME, "a", "La/q;"), new JumpInsnNode(IFNULL, none),
                me(), get(GETFIELD, ME, "a", "La/q;"), get(GETFIELD, "a/q", "u", "S"), new InsnNode(IRETURN),
                none, new InsnNode(ICONST_0));

        add(am, "scCharX", "(" + OBJ + ")I", self(), new TypeInsnNode(CHECKCAST, ME), get(GETFIELD, ME, "p", "I"));
        add(am, "scCharY", "(" + OBJ + ")I", self(), new TypeInsnNode(CHECKCAST, ME), get(GETFIELD, ME, "q", "I"));
        add(am, "scCharState", "(" + OBJ + ")I", self(), new TypeInsnNode(CHECKCAST, ME), get(GETFIELD, ME, "w", "I"));

        assign(am, "scSetSkill", "a", "La/aK;", "La/aK;");
        assign(am, "scSetStep", "b", "La/bo;", OBJ);
        assign(am, "scSetDart", "a", "La/aO;", OBJ);
        assign(am, "scSetSent", "S", "Z", "Z");
        assign(am, "scSetDir", "x", "I", "I");
        assign(am, "scSetVx", "r", "I", "I");
        assign(am, "scSetVy", "s", "I", "I");
        assign(am, "scSetHover", "at", "I", "I");

        method(c, "a", "(Ljava/lang/Object;)V");
        add(am, "scFocus", "(" + OBJ + ")V", me(), self(), new MethodInsnNode(INVOKEVIRTUAL, ME, "a", "(" + OBJ + ")V", false));
        add(am, "scMobs", "()Ljava/util/Vector;", get(GETSTATIC, AM, "X", "La/O;"));
        add(am, "scCast", "()V", new MethodInsnNode(INVOKESTATIC, ME, "P", "()V", false));
        add(am, "scSend", "()V", me(), new MethodInsnNode(INVOKEVIRTUAL, ME, "S", "()V", false));
        add(am, "scCanHitChar", "(" + OBJ + ")Z", me(), self(), new TypeInsnNode(CHECKCAST, ME),
                new MethodInsnNode(INVOKEVIRTUAL, ME, "b", "(La/c;)Z", false));
        method(read("patch/BrolyCollection397"), "cooldown", "(La/aK;La/c;)I");
        add(am, "scCooldown", "(La/aK;)I", self(), me(),
                new MethodInsnNode(INVOKESTATIC, "patch/BrolyCollection397", "cooldown", "(La/aK;La/c;)I", false));
    }

    /** static `name`() trả về field của người chơi. */
    static void value(ClassNode cn, String name, String field, String desc, String ret) throws Exception {
        add(cn, name, "()" + ret, me(), get(GETFIELD, ME, field, desc));
    }

    /** static `name`(v) gán field của người chơi. */
    static void assign(ClassNode cn, String name, String field, String desc, String param) throws Exception {
        VarInsnNode load = new VarInsnNode(Type.getType(desc).getOpcode(ILOAD), 0);
        FieldInsnNode put = get(PUTFIELD, ME, field, desc);
        if (param.equals(desc)) add(cn, name, "(" + param + ")V", me(), load, put);
        else add(cn, name, "(" + param + ")V", me(), load,
                new TypeInsnNode(CHECKCAST, Type.getType(desc).getInternalName()), put);
    }

    static MethodInsnNode me() {
        return new MethodInsnNode(INVOKESTATIC, ME, "a", "()La/c;", false);
    }

    static VarInsnNode self() {
        return new VarInsnNode(ALOAD, 0);
    }

    static MethodInsnNode own(ClassNode cn, String name, String desc) {
        method(cn, name, desc);
        return new MethodInsnNode(INVOKESPECIAL, cn.name, name, desc, false);
    }

    /** Lệnh đọc / ghi field, kiểm tra field có thật trong class (sai kiểu thì chỉ lộ ra lúc chơi). */
    static FieldInsnNode get(int op, String owner, String name, String desc) throws Exception {
        boolean isStatic = op == GETSTATIC || op == PUTSTATIC;
        for (FieldNode f : read(owner).fields)
            if (f.name.equals(name) && f.desc.equals(desc) && isStatic == ((f.access & ACC_STATIC) != 0))
                return new FieldInsnNode(op, owner, name, desc);
        throw new IllegalStateException("missing " + owner + "." + name + ":" + desc);
    }

    /** Lệnh thật liền trước (bỏ qua label / số dòng / frame). */
    static AbstractInsnNode prev(AbstractInsnNode i) {
        do i = i.getPrevious(); while (i.getOpcode() < 0);
        return i;
    }

    /** Hàm static public `name` gọi thẳng hàm static `target` cùng tham số. */
    static void forward(ClassNode cn, String name, String owner, String target, String desc) throws Exception {
        if ((method(owner.equals(cn.name) ? cn : read(owner), target, desc).access & ACC_STATIC) == 0)
            throw new IllegalStateException(owner + "." + target + desc + " is not static");
        Type[] params = Type.getArgumentTypes(desc);
        AbstractInsnNode[] body = new AbstractInsnNode[params.length + 1];
        for (int i = 0; i < params.length; i++) body[i] = new VarInsnNode(params[i].getOpcode(ILOAD), i);
        body[params.length] = new MethodInsnNode(INVOKESTATIC, owner, target, desc, false);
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

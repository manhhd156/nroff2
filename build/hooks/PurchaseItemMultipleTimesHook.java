import java.nio.file.*;
import java.util.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/**
 * PurchaseItemMultipleTimesHook — gắn patch/PurchaseItemMultipleTimes.java vào cửa hàng gốc:
 * nút "Mua nhiều" ở panel a/aa.class, accessor ở a/a/O.class.
 *
 * inject.sh tự chạy file này khi PurchaseItemMultipleTimes nằm trong danh sách patch.
 * Usage: java -cp asm.jar:asm-tree.jar:<dir> PurchaseItemMultipleTimesHook <classes-root>
 * In ra mỗi dòng 1 class đã sửa. Không khớp bytecode mong đợi → exit 1.
 */
public class PurchaseItemMultipleTimesHook implements Opcodes {
    static final String AA = "a/aa", SHOP = "a/a/O", PATCH = "patch/PurchaseItemMultipleTimes";
    static final String ITEM = "La/a/w;", BAG = "[La/a/w;", H = "La/a/H;";
    static Path root;

    public static void main(String[] args) throws Exception {
        root = Paths.get(args[0]);

        // --- panel: thêm nút ngay trước đoạn `if (item != null) { c.a().a(jx, jy, jz, jA); menu.b(...) }`
        ClassNode aa = read(AA);
        int n = 0;
        for (MethodNode m : aa.methods) {
            JumpInsnNode skip = null;
            for (AbstractInsnNode i : m.instructions.toArray()) {
                // `if (!BadgeUI.prepareBadgeAction(menu, item, this))` chỉ có ở menu cửa hàng;
                // nhánh true của nó nhảy thẳng tới chỗ cần chèn
                if (!(i instanceof MethodInsnNode) || !((MethodInsnNode) i).name.equals("prepareBadgeAction")) continue;
                AbstractInsnNode jump = real(i.getNext());
                if (jump.getOpcode() == IFEQ) jump = real(jump.getNext());
                if (jump.getOpcode() != GOTO && jump.getOpcode() != IFNE) throw new IllegalStateException("badge jump");
                skip = (JumpInsnNode) jump;
                int menu = ((VarInsnNode) back(i, 4)).var;

                AbstractInsnNode self = real(skip.label), item = real(self.getNext()), check = real(item.getNext());
                if (self.getOpcode() != ALOAD || !field(item, "a", "La/ab;") || check.getOpcode() != IFNULL)
                    throw new IllegalStateException("menu site");
                InsnList l = new InsnList();
                l.add(new VarInsnNode(ALOAD, menu));
                load(l, "a", "La/ab;");
                load(l, "hY", "I");
                load(l, "im", "I");
                load(l, "if", "I");
                l.add(new MethodInsnNode(INVOKESTATIC, PATCH, "addButton", "(La/O;La/ab;III)V", false));
                // Chèn sau label để mọi nhánh (nhảy tới label) đều chạy qua
                m.instructions.insertBefore(self, l);
                n++;
            }
        }
        if (n != 1) throw new IllegalStateException("shop menu: " + n + " match(es), expected 1");
        write(aa);

        // --- accessor cho member private / trùng tên (javac không phân biệt được theo kiểu trả về)
        ClassNode o = read(SHOP);
        add(o, "pmShop", "()I", new FieldInsnNode(GETSTATIC, SHOP, "zs", "I"));
        add(o, "pmBuyback", "()Z", new FieldInsnNode(GETSTATIC, SHOP, "gO", "Z"));
        add(o, "pmKeys", "()[Z", new FieldInsnNode(GETSTATIC, "a/ai", "d", "[Z"));
        add(o, "pmGoods", "()[[La/ab;", new MethodInsnNode(INVOKESTATIC, "a/c", "a", "()La/c;", false),
                new FieldInsnNode(GETFIELD, "a/c", "a", "[[La/ab;"));
        add(o, "pmDialog", "(La/ak;)V", new VarInsnNode(ALOAD, 0), new FieldInsnNode(PUTSTATIC, "a/ai", "a", "La/ak;"));
        method(o, "d", "(II)[Ljava/lang/String;");
        method(o, "a", "(II)" + ITEM);
        method(o, "a", "(" + BAG + ")" + BAG);
        method(o, "U", "(I)I");
        method(o, "H", "(I)Z");
        forward(o, "pmRow", SHOP, "d", "(II)[Ljava/lang/String;");
        forward(o, "pmItem", SHOP, "a", "(II)" + ITEM);
        forward(o, "pmExpand", SHOP, "a", "(" + BAG + ")" + BAG);
        forward(o, "pmCharmMinutes", SHOP, "U", "(I)I");
        forward(o, "pmIsFree", SHOP, "H", "(I)Z");
        forward(o, "pmSlot", "a/a/g", "a", "(" + BAG + ITEM + ")I");
        forward(o, "pmFreeOptions", "a/a/j", "a", "(" + ITEM + ")V");
        forward(o, "pmCharmIcon", "a/a/x", "e", "(" + H + "II)V");
        forward(o, "pmCharmIcons", "a/a/x", "x", "(" + H + ")V");
        add(o, "pmSave", "(" + H + ")V", new VarInsnNode(ALOAD, 0), new InsnNode(ICONST_1),
                new MethodInsnNode(INVOKESTATIC, "a/a/x", "b", "(" + H + "Z)V", false));
        write(o);
    }

    /** Bỏ qua label / số dòng / frame. */
    static AbstractInsnNode real(AbstractInsnNode i) {
        while (i != null && i.getOpcode() < 0) i = i.getNext();
        return i;
    }

    static AbstractInsnNode back(AbstractInsnNode i, int count) {
        while (count > 0) {
            i = i.getPrevious();
            if (i.getOpcode() >= 0) count--;
        }
        return i;
    }

    static boolean field(AbstractInsnNode i, String name, String desc) {
        return i.getOpcode() == GETFIELD && ((FieldInsnNode) i).owner.equals(AA)
                && ((FieldInsnNode) i).name.equals(name) && ((FieldInsnNode) i).desc.equals(desc);
    }

    static void load(InsnList l, String name, String desc) {
        l.add(new VarInsnNode(ALOAD, 0));
        l.add(new FieldInsnNode(GETFIELD, AA, name, desc));
    }

    /** Hàm static public `name` gọi thẳng hàm static `target` cùng tham số. */
    static void forward(ClassNode cn, String name, String owner, String target, String desc) {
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

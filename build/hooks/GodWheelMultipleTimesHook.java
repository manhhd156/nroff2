import java.nio.file.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/**
 * GodWheelMultipleTimesHook — gắn patch/GodWheelMultipleTimes.java vào patch/GodWheel.class gốc:
 * 3 nút quay x100 trong menu, và Rương phụ rộng GodWheelFix.MAX ô thay vì 128.
 *
 * inject.sh tự chạy file này khi GodWheelMultipleTimes nằm trong danh sách patch.
 * Usage: java -cp asm.jar:asm-tree.jar:<dir> GodWheelMultipleTimesHook <classes-root>
 * In ra mỗi dòng 1 class đã sửa. Không khớp bytecode mong đợi → exit 1.
 */
public class GodWheelMultipleTimesHook implements Opcodes {
    static final String WHEEL = "patch/GodWheel", FIX = "patch/GodWheelFix", PATCH = "patch/GodWheelMultipleTimes";

    public static void main(String[] args) throws Exception {
        Path file = Paths.get(args[0], WHEEL + ".class");
        ClassNode cn = new ClassNode();
        new ClassReader(Files.readAllBytes(file)).accept(cn, 0);

        // --- openMenu(): chèn trước `menu.b(new bl("Rương phụ", ...))`
        int n = 0;
        MethodNode menu = method(cn, "openMenu", "()V");
        for (AbstractInsnNode i : menu.instructions.toArray()) {
            if (!(i instanceof LdcInsnNode) || !"Rương phụ".equals(((LdcInsnNode) i).cst)) continue;
            AbstractInsnNode load = back(i, 3);
            if (load.getOpcode() != ALOAD) throw new IllegalStateException("menu site");
            InsnList l = new InsnList();
            l.add(new VarInsnNode(ALOAD, ((VarInsnNode) load).var));
            l.add(new MethodInsnNode(INVOKESTATIC, PATCH, "addButtons", "(La/O;)V", false));
            menu.instructions.insertBefore(load, l);
            n++;
        }
        expect("chest button", n, 1);

        // --- sức chứa Rương phụ: mảng chestId / chestQty và giới hạn khi đọc save
        n = 0;
        MethodNode init = method(cn, "<clinit>", "()V");
        for (AbstractInsnNode i : init.instructions.toArray()) {
            if (i.getOpcode() != PUTSTATIC || !((FieldInsnNode) i).owner.equals(WHEEL)) continue;
            String name = ((FieldInsnNode) i).name;
            if (!name.equals("chestId") && !name.equals("chestQty")) continue;
            if (!is128(back(i, 2))) throw new IllegalStateException(name + " size");
            init.instructions.set(back(i, 2), max());
            n++;
        }
        expect("chest arrays", n, 2);
        n = 0;
        MethodNode load = method(cn, "loadChest", "()V");
        for (AbstractInsnNode i : load.instructions.toArray()) {
            if (!is128(i)) continue;
            load.instructions.set(i, max());
            n++;
        }
        expect("loadChest limit", n, 2);

        // --- accessor cho member private
        String count = "(La/a/H;I)I";
        method(cn, "countItem", count);
        add(cn, "gwCount", count, new VarInsnNode(ALOAD, 0), new VarInsnNode(ILOAD, 1),
                new MethodInsnNode(INVOKESTATIC, WHEEL, "countItem", count, false));
        method(cn, "charge", "(I)Z");
        add(cn, "gwCharge", "(II)Z", new VarInsnNode(ILOAD, 0), new FieldInsnNode(PUTSTATIC, WHEEL, "mode", "I"),
                new VarInsnNode(ILOAD, 1), new MethodInsnNode(INVOKESTATIC, WHEEL, "charge", "(I)Z", false));

        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        cn.accept(cw);
        Files.write(file, cw.toByteArray());
        System.out.println(WHEEL + ".class");
    }

    static FieldInsnNode max() {
        return new FieldInsnNode(GETSTATIC, FIX, "MAX", "I");
    }

    static boolean is128(AbstractInsnNode i) {
        return i.getOpcode() == SIPUSH && ((IntInsnNode) i).operand == 128;
    }

    /** Lùi `count` lệnh, bỏ qua label / số dòng / frame. */
    static AbstractInsnNode back(AbstractInsnNode i, int count) {
        while (count > 0) {
            i = i.getPrevious();
            if (i.getOpcode() >= 0) count--;
        }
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
}

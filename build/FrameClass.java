import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;

/**
 * FrameClass — sửa class trong JAR gốc làm J2ME Loader báo "Dexing error".
 *
 * Một số class gốc (bytecode v47, không có StackMapTable) làm D8 crash nội bộ
 * (NPE, vd a/a/N.a([BI)La/a/H;) hoặc có max_stack sai làm dx báo
 * "SimException: stack: overflow" (vd patch/AngelCraft.addBaseOption).
 * Tool này nâng class lên v50 và để ASM tính lại StackMapTable + max_stack/max_locals.
 * Ngoài ra đổi invokespecial → invokevirtual khi gọi method non-private của chính
 * class mà không thể bị override (D8 cũ báo "unsupported use of invokespecial",
 * vd a/aa.bJ()). Ngoài 2 điểm đó code của method KHÔNG đổi.
 *
 * Usage: java -cp asm.jar:<dir> FrameClass <source-jar (để tra hierarchy)> <class-file>...
 */
public class FrameClass {
    static Map<String, String> sup = new HashMap<>();
    static Set<String> ifaces = new HashSet<>();

    public static void main(String[] a) throws Exception {
        ZipFile z = new ZipFile(a[0]);
        for (Enumeration<? extends ZipEntry> e = z.entries(); e.hasMoreElements();) {
            ZipEntry ze = e.nextElement();
            if (!ze.getName().endsWith(".class")) continue;
            ClassReader cr = new ClassReader(z.getInputStream(ze).readAllBytes());
            sup.put(cr.getClassName(), cr.getSuperName());
            if ((cr.getAccess() & Opcodes.ACC_INTERFACE) != 0) ifaces.add(cr.getClassName());
        }
        for (int i = 1; i < a.length; i++) {
            Path p = Paths.get(a[i]);
            ClassReader cr = new ClassReader(Files.readAllBytes(p));
            ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_FRAMES) {
                @Override protected String getCommonSuperClass(String t1, String t2) {
                    if (ifaces.contains(t1) || ifaces.contains(t2)) return "java/lang/Object";
                    List<String> c1 = chain(t1);
                    for (String s : chain(t2)) if (c1.contains(s)) return s;
                    return "java/lang/Object";
                }
            };
            // Pre-scan: access flags của method trong class này
            final Map<String, Integer> macc = new HashMap<>();
            final String cname = cr.getClassName();
            final boolean finalClass = (cr.getAccess() & Opcodes.ACC_FINAL) != 0;
            cr.accept(new ClassVisitor(Opcodes.ASM9) {
                @Override public MethodVisitor visitMethod(int acc, String n, String d, String s, String[] e) {
                    macc.put(n + d, acc); return null;
                }
            }, ClassReader.SKIP_CODE);
            final int[] conv = {0};
            cr.accept(new ClassVisitor(Opcodes.ASM9, cw) {
                @Override public void visit(int v, int acc, String n, String s, String sn, String[] in) {
                    super.visit(Math.max(v, Opcodes.V1_6), acc, n, s, sn, in);
                }
                @Override public MethodVisitor visitMethod(int acc, String n, String d, String s, String[] e) {
                    return new MethodVisitor(Opcodes.ASM9, super.visitMethod(acc, n, d, s, e)) {
                        @Override public void visitMethodInsn(int op, String o, String mn, String md, boolean itf) {
                            // D8 cũ: "unsupported use of invokespecial" khi gọi method non-private
                            // của chính class. Nếu không thể bị override (class final hoặc method
                            // final) thì invokevirtual có ngữ nghĩa y hệt.
                            if (op == Opcodes.INVOKESPECIAL && o.equals(cname) && !mn.equals("<init>")) {
                                Integer ta = macc.get(mn + md);
                                if (ta != null && (ta & Opcodes.ACC_PRIVATE) == 0
                                        && (finalClass || (ta & Opcodes.ACC_FINAL) != 0)) {
                                    op = Opcodes.INVOKEVIRTUAL; conv[0]++;
                                }
                            }
                            super.visitMethodInsn(op, o, mn, md, itf);
                        }
                    };
                }
            }, ClassReader.SKIP_FRAMES);
            if (conv[0] > 0) System.out.println("  " + conv[0] + " invokespecial -> invokevirtual");
            Files.write(p, cw.toByteArray());
            System.out.println("framed " + p);
        }
    }

    static List<String> chain(String t) {
        List<String> r = new ArrayList<>();
        while (t != null) { r.add(t); t = sup.containsKey(t) ? sup.get(t) : jdkSuper(t); }
        if (!r.contains("java/lang/Object")) r.add("java/lang/Object");
        return r;
    }

    static String jdkSuper(String t) {
        if (t.equals("java/lang/Object")) return null;
        try { Class<?> c = Class.forName(t.replace('/', '.'), false, FrameClass.class.getClassLoader());
              return c.getSuperclass() == null ? null : c.getSuperclass().getName().replace('.', '/'); }
        catch (Throwable e) { return "java/lang/Object"; }
    }
}

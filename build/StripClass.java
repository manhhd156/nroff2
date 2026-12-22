import java.io.FileInputStream;
import java.io.FileOutputStream;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;

/**
 * StripClass — utility nhỏ dùng ASM để xóa method khỏi class file.
 *
 * Dùng khi class gốc trong JAR có method trùng signature (do Scala/Kotlin sinh
 * bytecode không hợp lệ Java), gây "reference to <m> is ambiguous" khi compile
 * patch/*.java bằng javac.
 *
 * Cách dùng:
 *   java -cp <asm.jar>:<asm-tree.jar>:<this-class> StripClass \
 *        <class-file-path> <method-name> <descriptor>
 *
 * Ví dụ (xóa `int a(String)` khỏi a/X.class):
 *   java -cp ... StripClass a/X.class a "(Ljava/lang/String;)I"
 */
public class StripClass {
    public static void main(String[] args) throws Exception {
        if (args.length < 3) {
            System.err.println("Usage: StripClass <class-file> <method-name> <descriptor>");
            System.exit(1);
        }
        String path = args[0];
        String methodName = args[1];
        String methodDesc = args[2];

        FileInputStream fis = new FileInputStream(path);
        byte[] bytes;
        try {
            bytes = readAll(fis);
        } finally {
            fis.close();
        }

        ClassReader cr = new ClassReader(bytes);
        ClassNode cn = new ClassNode();
        cr.accept(cn, 0);

        int removed = 0;
        java.util.List<MethodNode> keep = new java.util.ArrayList<MethodNode>();
        for (MethodNode mn : cn.methods) {
            if (mn.name.equals(methodName) && mn.desc.equals(methodDesc)) {
                removed++;
                continue;
            }
            keep.add(mn);
        }
        cn.methods = keep;

        ClassWriter cw = new ClassWriter(0);
        cn.accept(cw);
        byte[] out = cw.toByteArray();

        FileOutputStream fos = new FileOutputStream(path);
        try {
            fos.write(out);
        } finally {
            fos.close();
        }
        System.out.println("Stripped " + removed + " method(s) from " + path);
    }

    private static byte[] readAll(FileInputStream fis) throws Exception {
        java.io.ByteArrayOutputStream bos = new java.io.ByteArrayOutputStream();
        byte[] buf = new byte[8192];
        int n;
        while ((n = fis.read(buf)) > 0) {
            bos.write(buf, 0, n);
        }
        return bos.toByteArray();
    }
}
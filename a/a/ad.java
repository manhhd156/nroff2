/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.H;
import a.a.aa;
import a.a.r_0;
import a.ba;
import a.c_0;
import java.io.InputStream;
import patch.OfflineZone;
import patch.ServerGameClock;

final class ad
implements Runnable {
    private final H e;
    private final int zV;
    private final int zZ;
    private final int Aa;
    private final c_0 A;
    private final int zY;
    private final int Ab;
    private final int Ac;
    private final aa.a a;

    ad(H h, int n2, int n3, int n4, c_0 c_02, int n5, int n6, int n7, aa.a a2) {
        this.e = h;
        this.zV = n2;
        this.zZ = n3;
        this.Aa = n4;
        this.A = c_02;
        this.zY = n5;
        this.Ab = n6;
        this.Ac = n7;
        this.a = a2;
    }

    private void setWorld(int n2, int n3, int n4) {
        this.e.vP = n2;
        this.e.cp = n3;
        this.e.cq = n4;
    }

    private static InputStream mapStream(int n2) {
        int n3 = n2 == 186 ? 113 : n2;
        InputStream inputStream = null;
        try {
            inputStream = ad.class.getResourceAsStream("/mymap/" + n3);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (inputStream == null) {
            try {
                inputStream = ad.class.getResourceAsStream("/map/tile_map_data/" + n3);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return inputStream;
    }

    /*
     * Exception decompiling
     */
    private boolean mapStateMatches(int var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [6[TRYBLOCK]], but top level block is 23[FORLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private boolean loadTransaction(int n2, int n3, int n4) {
        for (int i = 0; i < 3; ++i) {
            this.setWorld(n2, n3, n4);
            boolean bl2 = aa.oz$load0(this.e, this.A);
            boolean bl3 = bl2 && this.mapStateMatches(n2);
            System.out.println(">>>> MAP TX map=" + n2 + " attempt=" + (i + 1) + " loaded=" + bl2 + " coherent=" + bl3 + " runtime=" + ba.pU + " size=" + ba.pK + "x" + ba.pL);
            if (!bl3) continue;
            OfflineZone.onWorldLoaded();
            return true;
        }
        return false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        boolean bl2 = false;
        try {
            bl2 = this.loadTransaction(this.zV, this.zZ, this.Aa);
            if (bl2) {
                aa.l(ServerGameClock.nowMillis());
                r_0.a().fL();
            } else {
                this.setWorld(this.zY, this.Ab, this.Ac);
                boolean bl3 = aa.oz$load0(this.e, this.A);
                if (bl3) {
                    OfflineZone.onWorldLoaded();
                }
            }
            if (this.a != null) {
                try {
                    this.a.n(bl2);
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
        }
        catch (Exception exception) {
            this.setWorld(this.zY, this.Ab, this.Ac);
            System.out.println(">> OFFLINE: transactional map load failed id=" + this.zV);
            exception.printStackTrace();
            try {
                if (aa.oz$load0(this.e, this.A)) {
                    OfflineZone.onWorldLoaded();
                }
            }
            catch (Exception exception2) {
                // empty catch block
            }
            if (this.a != null) {
                try {
                    this.a.n(false);
                }
                catch (Exception exception3) {
                    // empty catch block
                }
            }
        }
        finally {
            c_0.var_boolean_F = false;
            aa.gV();
            aa.gW();
        }
    }
}


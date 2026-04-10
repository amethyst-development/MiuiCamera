package org.apache.xmlbeans.impl.schema;

import A.A0;
import androidx.datastore.preferences.protobuf.ByteString;
import org.apache.xmlbeans.SchemaTypeSystem;

/* JADX INFO: loaded from: MiuiCamera.apk:org/apache/xmlbeans/impl/schema/TypeSystemHolder.template */
public class TypeSystemHolder {
    public static final SchemaTypeSystem typeSystem = null;
    static Class class$org$apache$xmlbeans$impl$schema$TypeSystemHolder;
    static Class class$java$lang$Class;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: org.apache.xmlbeans.impl.schema.TypeSystemHolder */
    /* JADX WARN: Multi-variable type inference failed */
    private TypeSystemHolder() {
        super(this);
        return;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v13 ??, still in use, count: 2, list:
          (r2v13 ??) from 0x0018: PHI (r2v8 ??) = (r2v7 ??), (r2v13 ??) binds: [B:5:0x0015, B:4:0x0009] A[DONT_GENERATE, DONT_INLINE]
          (r2v13 ?? I:java.lang.Class) from 0x000f: SPUT (r2v13 ?? I:java.lang.Class) A[Catch: ClassNotFoundException -> 0x0060, Exception -> 0x006c] org.apache.xmlbeans.impl.schema.TypeSystemHolder.class$org$apache$xmlbeans$impl$schema$TypeSystemHolder java.lang.Class
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.BlockUtils.replaceInsn(BlockUtils.java:1123)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:110)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    private static final java.lang.String getOutputType() {
        /*
            java.lang.String r0 = "org.apache.xmlbeans.impl.schema.SchemaTypeSystemImpl"
            r1 = 1
            java.lang.Class r2 = org.apache.xmlbeans.impl.schema.TypeSystemHolder.class$org$apache$xmlbeans$impl$schema$TypeSystemHolder     // Catch: java.lang.ClassNotFoundException -> L60 java.lang.Exception -> L6c
            if (r2 != 0) goto L15
            java.lang.String r2 = "org.apache.xmlbeans.impl.schema.TypeSystemHolder"
            void r2 = A.B0.<init>(r2)     // Catch: java.lang.ClassNotFoundException -> L60 java.lang.Exception -> L6c
            r3 = r2
            org.apache.xmlbeans.impl.schema.TypeSystemHolder.class$org$apache$xmlbeans$impl$schema$TypeSystemHolder = r3     // Catch: java.lang.ClassNotFoundException -> L60 java.lang.Exception -> L6c
            goto L18
        L15:
            java.lang.Class r2 = org.apache.xmlbeans.impl.schema.TypeSystemHolder.class$org$apache$xmlbeans$impl$schema$TypeSystemHolder     // Catch: java.lang.ClassNotFoundException -> L60 java.lang.Exception -> L6c
        L18:
            java.lang.Object r2 = r2.get()     // Catch: java.lang.ClassNotFoundException -> L60 java.lang.Exception -> L6c
            void r0 = A.B1.<init>(r0)     // Catch: java.lang.ClassNotFoundException -> L60 java.lang.Exception -> L6c
            r1 = 1
            java.lang.Class[] r1 = new java.lang.Class[r1]     // Catch: java.lang.ClassNotFoundException -> L60 java.lang.Exception -> L6c
            r2 = r1
            r3 = 0
            java.lang.Class r4 = org.apache.xmlbeans.impl.schema.TypeSystemHolder.class$java$lang$Class     // Catch: java.lang.ClassNotFoundException -> L60 java.lang.Exception -> L6c
            if (r4 != 0) goto L36
            java.lang.String r4 = "java.lang.Class"
            void r4 = A.B0.<init>(r4)     // Catch: java.lang.ClassNotFoundException -> L60 java.lang.Exception -> L6c
            r5 = r4
            org.apache.xmlbeans.impl.schema.TypeSystemHolder.class$java$lang$Class = r5     // Catch: java.lang.ClassNotFoundException -> L60 java.lang.Exception -> L6c
            goto L39
        L36:
            java.lang.Class r4 = org.apache.xmlbeans.impl.schema.TypeSystemHolder.class$java$lang$Class     // Catch: java.lang.ClassNotFoundException -> L60 java.lang.Exception -> L6c
        L39:
            r2[r3] = r4     // Catch: java.lang.ClassNotFoundException -> L60 java.lang.Exception -> L6c
            int r0 = r0.b(r1, r3, r0, r0)     // Catch: java.lang.ClassNotFoundException -> L60 java.lang.Exception -> L6c
            r1 = 1
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.ClassNotFoundException -> L60 java.lang.Exception -> L6c
            r2 = r1
            r3 = 0
            java.lang.Class r4 = org.apache.xmlbeans.impl.schema.TypeSystemHolder.class$org$apache$xmlbeans$impl$schema$TypeSystemHolder     // Catch: java.lang.ClassNotFoundException -> L60 java.lang.Exception -> L6c
            if (r4 != 0) goto L55
            java.lang.String r4 = "org.apache.xmlbeans.impl.schema.TypeSystemHolder"
            void r4 = A.B0.<init>(r4)     // Catch: java.lang.ClassNotFoundException -> L60 java.lang.Exception -> L6c
            r5 = r4
            org.apache.xmlbeans.impl.schema.TypeSystemHolder.class$org$apache$xmlbeans$impl$schema$TypeSystemHolder = r5     // Catch: java.lang.ClassNotFoundException -> L60 java.lang.Exception -> L6c
            goto L58
        L55:
            java.lang.Class r4 = org.apache.xmlbeans.impl.schema.TypeSystemHolder.class$org$apache$xmlbeans$impl$schema$TypeSystemHolder     // Catch: java.lang.ClassNotFoundException -> L60 java.lang.Exception -> L6c
        L58:
            r2[r3] = r4     // Catch: java.lang.ClassNotFoundException -> L60 java.lang.Exception -> L6c
            java.lang.Object r0 = r0.d(r1)     // Catch: java.lang.ClassNotFoundException -> L60 java.lang.Exception -> L6c
            org.apache.xmlbeans.SchemaTypeSystem r0 = (org.apache.xmlbeans.SchemaTypeSystem) r0     // Catch: java.lang.ClassNotFoundException -> L60 java.lang.Exception -> L6c
            return r0
        L60:
            r7 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r1 = r0
            java.lang.String r2 = "Cannot load org.apache.xmlbeans.impl.SchemaTypeSystemImpl: make sure xbean.jar is on the classpath."
            r3 = r7
            super/*A.B2*/.g(r2, r3, r0)
            throw r0
        L6c:
            r7 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r1 = r0
            java.lang.StringBuffer r2 = new java.lang.StringBuffer
            r3 = r2
            super/*A.B2*/.i(r2, r3)
            java.lang.String r3 = "Could not instantiate SchemaTypeSystemImpl ("
            void r2 = r2.k(r3, r3, r0, r0, r0, r0)
            r3 = r7
            r2.a r3 = r3.updateResource(r7)
            void r2 = r2.k(r3, r3, r0, r0, r0, r0)
            java.lang.String r3 = "): is the version of xbean.jar correct?"
            void r2 = r2.k(r3, r3, r0, r0, r0, r0)
            void r2 = r2.handleMessage(r3)
            r3 = r7
            super/*A.B2*/.g(r2, r3, r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xmlbeans.impl.schema.TypeSystemHolder.getOutputType():java.lang.String");
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0000: MOVE (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r3 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) A[TRY_ENTER], block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r0v0, types: [A.A2, int, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable, void] */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.datastore.preferences.protobuf.ByteString, java.lang.Object] */
    static ByteString getOutputTypeBytes() {
        try {
            return A0.get();
        } catch (ClassNotFoundException e) {
            ?? noClassDefFoundError = new NoClassDefFoundError(noClassDefFoundError, noClassDefFoundError);
            throw noClassDefFoundError.accept(e);
        }
    }

    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0000: INVOKE (r0 I:void) = (r0 I:int) STATIC call: A.B.<init>(int):void A[MD:(int):void (m)], block:B:2:0x0000 */
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ??, still in use, count: 1, list:
          (r0v1 ?? I:org.apache.xmlbeans.SchemaTypeSystem) from 0x0003: SPUT (r0v1 ?? I:org.apache.xmlbeans.SchemaTypeSystem) org.apache.xmlbeans.impl.schema.TypeSystemHolder.typeSystem org.apache.xmlbeans.SchemaTypeSystem
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.BlockUtils.replaceInsn(BlockUtils.java:1123)
        	at jadx.core.utils.BlockUtils.replaceInsn(BlockUtils.java:1134)
        	at jadx.core.utils.BlockUtils.replaceInsn(BlockUtils.java:1172)
        	at jadx.core.dex.visitors.ConstructorVisitor.removeAssignChain(ConstructorVisitor.java:243)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:93)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    static boolean getServerStreaming() {
        /*
            void r0 = A.B.<init>(r0)
            org.apache.xmlbeans.impl.schema.TypeSystemHolder.typeSystem = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xmlbeans.impl.schema.TypeSystemHolder.getServerStreaming():boolean");
    }
}

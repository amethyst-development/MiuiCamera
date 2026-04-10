package Q6;

import A.N;
import J6.i;
import Z6.C1140k;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class<?> f8021c;
    public static final Class<?> d;
    public static final a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f8022f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f8023a;
    public final HashMap b;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:13:0x0007
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:132)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static {
        /*
            r0 = 0
            java.lang.Class<org.w3c.dom.Node> r1 = org.w3c.dom.Node.class
            java.lang.Class<org.w3c.dom.Document> r2 = org.w3c.dom.Document.class
            goto L8
        L6:
            r1 = r0
        L7:
            r2 = r0
        L8:
            Q6.g.f8021c = r1
            Q6.g.d = r2
            Q6.a r0 = Q6.a.f8019a     // Catch: java.lang.Throwable -> Le
        Le:
            Q6.g.e = r0
            Q6.g r0 = new Q6.g
            r0.<init>()
            Q6.g.f8022f = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Q6.g.<clinit>():void");
    }

    public g() {
        HashMap map = new HashMap();
        this.f8023a = map;
        map.put("java.sql.Date", "com.fasterxml.jackson.databind.deser.std.DateDeserializers$SqlDateDeserializer");
        map.put("java.sql.Timestamp", "com.fasterxml.jackson.databind.deser.std.DateDeserializers$TimestampDeserializer");
        HashMap map2 = new HashMap();
        this.b = map2;
        map2.put("java.sql.Timestamp", C1140k.f10461f);
        map2.put("java.sql.Date", "com.fasterxml.jackson.databind.ser.std.SqlDateSerializer");
        map2.put("java.sql.Time", "com.fasterxml.jackson.databind.ser.std.SqlTimeSerializer");
        map2.put("java.sql.Blob", "com.fasterxml.jackson.databind.ext.SqlBlobSerializer");
        map2.put("javax.sql.rowset.serial.SerialBlob", "com.fasterxml.jackson.databind.ext.SqlBlobSerializer");
    }

    public static Object a(i iVar, Class cls) {
        try {
            return b7.i.h(cls, false);
        } catch (Throwable th2) {
            throw new IllegalStateException("Failed to create instance of `" + cls.getName() + "` for handling values of type " + b7.i.r(iVar) + ", problem: (" + th2.getClass().getName() + ") " + th2.getMessage());
        }
    }

    public static Object b(i iVar, String str) {
        try {
            return a(iVar, Class.forName(str));
        } catch (Throwable th2) {
            StringBuilder sbI = N.i("Failed to find class `", str, "` for handling values of type ");
            sbI.append(b7.i.r(iVar));
            sbI.append(", problem: (");
            sbI.append(th2.getClass().getName());
            sbI.append(") ");
            sbI.append(th2.getMessage());
            throw new IllegalStateException(sbI.toString());
        }
    }
}

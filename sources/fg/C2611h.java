package fg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rg.AbstractC3250C;

/* JADX INFO: renamed from: fg.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2611h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2611h f22163a = new C2611h();

    /* JADX INFO: renamed from: fg.h$a */
    public static final class a extends Lambda implements lf.l<Bf.B, AbstractC3250C> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ yf.k f22164a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(yf.k kVar) {
            super(1);
            this.f22164a = kVar;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final AbstractC3250C invoke(Bf.B b) {
            Bf.B it = b;
            kotlin.jvm.internal.l.f(it, "it");
            return it.j().q(this.f22164a);
        }
    }

    public final C2605b a(List<?> list, Bf.B b, yf.k kVar) {
        List listS0 = Xe.u.s0(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listS0.iterator();
        while (it.hasNext()) {
            AbstractC2610g<?> abstractC2610gB = b(it.next(), null);
            if (abstractC2610gB != null) {
                arrayList.add(abstractC2610gB);
            }
        }
        return b != null ? new w(arrayList, b.j().q(kVar)) : new C2605b(arrayList, new a(kVar));
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:106:0x00cb */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:107:0x0100 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:108:0x0147 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:109:0x017c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:110:0x01b1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:111:0x01e6 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:112:0x021a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [Xe.w] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [fg.h] */
    public final AbstractC2610g<?> b(Object obj, Bf.B b) {
        if (obj instanceof Byte) {
            return new C2607d(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new u(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new m(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new s(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            Character ch = (Character) obj;
            ch.getClass();
            return new C2608e(ch);
        }
        if (obj instanceof Float) {
            return new l(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new i(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            Boolean bool = (Boolean) obj;
            bool.getClass();
            return new C2606c(bool);
        }
        if (obj instanceof String) {
            String value = (String) obj;
            kotlin.jvm.internal.l.f(value, "value");
            return new v(value);
        }
        boolean z4 = obj instanceof byte[];
        ?? Q10 = Xe.w.f10168a;
        int i10 = 0;
        if (z4) {
            byte[] bArr = (byte[]) obj;
            kotlin.jvm.internal.l.f(bArr, "<this>");
            int length = bArr.length;
            if (length != 0) {
                if (length != 1) {
                    Q10 = new ArrayList(bArr.length);
                    int length2 = bArr.length;
                    while (i10 < length2) {
                        Q10.add(Byte.valueOf(bArr[i10]));
                        i10++;
                    }
                } else {
                    Q10 = Bg.l.q(Byte.valueOf(bArr[0]));
                }
            }
            return a(Q10, b, yf.k.BYTE);
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            kotlin.jvm.internal.l.f(sArr, "<this>");
            int length3 = sArr.length;
            if (length3 != 0) {
                if (length3 != 1) {
                    Q10 = new ArrayList(sArr.length);
                    int length4 = sArr.length;
                    while (i10 < length4) {
                        Q10.add(Short.valueOf(sArr[i10]));
                        i10++;
                    }
                } else {
                    Q10 = Bg.l.q(Short.valueOf(sArr[0]));
                }
            }
            return a(Q10, b, yf.k.SHORT);
        }
        if (obj instanceof int[]) {
            return a(Xe.k.S((int[]) obj), b, yf.k.INT);
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            kotlin.jvm.internal.l.f(jArr, "<this>");
            int length5 = jArr.length;
            if (length5 != 0) {
                if (length5 != 1) {
                    Q10 = new ArrayList(jArr.length);
                    int length6 = jArr.length;
                    while (i10 < length6) {
                        Q10.add(Long.valueOf(jArr[i10]));
                        i10++;
                    }
                } else {
                    Q10 = Bg.l.q(Long.valueOf(jArr[0]));
                }
            }
            return a(Q10, b, yf.k.LONG);
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            kotlin.jvm.internal.l.f(cArr, "<this>");
            int length7 = cArr.length;
            if (length7 != 0) {
                if (length7 != 1) {
                    Q10 = new ArrayList(cArr.length);
                    int length8 = cArr.length;
                    while (i10 < length8) {
                        Q10.add(Character.valueOf(cArr[i10]));
                        i10++;
                    }
                } else {
                    Q10 = Bg.l.q(Character.valueOf(cArr[0]));
                }
            }
            return a(Q10, b, yf.k.CHAR);
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            kotlin.jvm.internal.l.f(fArr, "<this>");
            int length9 = fArr.length;
            if (length9 != 0) {
                if (length9 != 1) {
                    Q10 = new ArrayList(fArr.length);
                    int length10 = fArr.length;
                    while (i10 < length10) {
                        Q10.add(Float.valueOf(fArr[i10]));
                        i10++;
                    }
                } else {
                    Q10 = Bg.l.q(Float.valueOf(fArr[0]));
                }
            }
            return a(Q10, b, yf.k.FLOAT);
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            kotlin.jvm.internal.l.f(dArr, "<this>");
            int length11 = dArr.length;
            if (length11 != 0) {
                if (length11 != 1) {
                    Q10 = new ArrayList(dArr.length);
                    int length12 = dArr.length;
                    while (i10 < length12) {
                        Q10.add(Double.valueOf(dArr[i10]));
                        i10++;
                    }
                } else {
                    Q10 = Bg.l.q(Double.valueOf(dArr[0]));
                }
            }
            return a(Q10, b, yf.k.DOUBLE);
        }
        if (!(obj instanceof boolean[])) {
            if (obj == null) {
                return new t(null);
            }
            return null;
        }
        boolean[] zArr = (boolean[]) obj;
        kotlin.jvm.internal.l.f(zArr, "<this>");
        int length13 = zArr.length;
        if (length13 != 0) {
            if (length13 != 1) {
                Q10 = new ArrayList(zArr.length);
                int length14 = zArr.length;
                while (i10 < length14) {
                    Q10.add(Boolean.valueOf(zArr[i10]));
                    i10++;
                }
            } else {
                Q10 = Bg.l.q(Boolean.valueOf(zArr[0]));
            }
        }
        return a(Q10, b, yf.k.BOOLEAN);
    }
}

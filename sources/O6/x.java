package O6;

import J6.InterfaceC0893c;
import b7.C1358d;
import b7.EnumC1355a;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Objects;
import y6.EnumC3669J;
import y6.InterfaceC3687k;
import z6.AbstractC3748i;
import z6.C3741b;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class x<T> extends B<T> implements M6.i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f6153g = 0;
    public final Boolean d;
    public transient Object e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final M6.r f6154f;

    @K6.a
    public static final class a extends x<boolean[]> {
        @Override // J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            boolean zM;
            int i10;
            if (!abstractC3748i.T()) {
                return n0(abstractC3748i, gVar);
            }
            C1358d c1358dU = gVar.u();
            if (c1358dU.f11426a == null) {
                c1358dU.f11426a = new C1358d.a();
            }
            C1358d.a aVar = c1358dU.f11426a;
            boolean[] zArrD = aVar.d();
            int i11 = 0;
            while (true) {
                try {
                    EnumC3751l enumC3751lY = abstractC3748i.Y();
                    if (enumC3751lY == EnumC3751l.END_ARRAY) {
                        return (boolean[]) aVar.c(i11, zArrD);
                    }
                    try {
                        if (enumC3751lY == EnumC3751l.VALUE_TRUE) {
                            zM = true;
                        } else {
                            if (enumC3751lY != EnumC3751l.VALUE_FALSE) {
                                if (enumC3751lY == EnumC3751l.VALUE_NULL) {
                                    M6.r rVar = this.f6154f;
                                    if (rVar != null) {
                                        rVar.d(gVar);
                                    } else {
                                        a0(gVar);
                                    }
                                } else {
                                    zM = M(abstractC3748i, gVar);
                                }
                            }
                            zM = false;
                        }
                        zArrD[i11] = zM;
                        i11 = i10;
                    } catch (Exception e) {
                        e = e;
                        i11 = i10;
                        throw J6.k.h(aVar.d + i11, zArrD, e);
                    }
                    if (i11 >= zArrD.length) {
                        boolean[] zArr = (boolean[]) aVar.b(i11, zArrD);
                        i11 = 0;
                        zArrD = zArr;
                    }
                    i10 = i11 + 1;
                } catch (Exception e2) {
                    e = e2;
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final boolean[] l0(boolean[] zArr, boolean[] zArr2) {
            boolean[] zArr3 = zArr;
            boolean[] zArr4 = zArr2;
            int length = zArr3.length;
            int length2 = zArr4.length;
            boolean[] zArrCopyOf = Arrays.copyOf(zArr3, length + length2);
            System.arraycopy(zArr4, 0, zArrCopyOf, length, length2);
            return zArrCopyOf;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final boolean[] m0() {
            return new boolean[0];
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final boolean[] o0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            return new boolean[]{M(abstractC3748i, gVar)};
        }

        @Override // O6.x
        public final x<?> p0(M6.r rVar, Boolean bool) {
            return new a(this, rVar, bool);
        }
    }

    @K6.a
    public static final class b extends x<byte[]> {
        @Override // J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            byte bJ;
            int i10;
            EnumC3751l enumC3751lE = abstractC3748i.e();
            if (enumC3751lE == EnumC3751l.VALUE_STRING) {
                try {
                    return abstractC3748i.h(gVar.f3950c.b.f4763g);
                } catch (B6.b e) {
                    String strB = e.b();
                    if (strB.contains("base64")) {
                        gVar.G(byte[].class, abstractC3748i.C(), strB, new Object[0]);
                        throw null;
                    }
                }
            }
            if (enumC3751lE == EnumC3751l.VALUE_EMBEDDED_OBJECT) {
                Object objR = abstractC3748i.r();
                if (objR == null) {
                    return null;
                }
                if (objR instanceof byte[]) {
                    return (byte[]) objR;
                }
            }
            if (!abstractC3748i.T()) {
                return n0(abstractC3748i, gVar);
            }
            C1358d c1358dU = gVar.u();
            if (c1358dU.b == null) {
                c1358dU.b = new C1358d.b();
            }
            C1358d.b bVar = c1358dU.b;
            byte[] bArrD = bVar.d();
            int i11 = 0;
            while (true) {
                try {
                    EnumC3751l enumC3751lY = abstractC3748i.Y();
                    if (enumC3751lY == EnumC3751l.END_ARRAY) {
                        return (byte[]) bVar.c(i11, bArrD);
                    }
                    try {
                        if (enumC3751lY == EnumC3751l.VALUE_NUMBER_INT) {
                            bJ = abstractC3748i.j();
                        } else if (enumC3751lY == EnumC3751l.VALUE_NULL) {
                            M6.r rVar = this.f6154f;
                            if (rVar != null) {
                                rVar.d(gVar);
                            } else {
                                a0(gVar);
                                bJ = 0;
                            }
                        } else {
                            bJ = N(abstractC3748i, gVar);
                        }
                        bArrD[i11] = bJ;
                        i11 = i10;
                    } catch (Exception e2) {
                        e = e2;
                        i11 = i10;
                        throw J6.k.h(bVar.d + i11, bArrD, e);
                    }
                    if (i11 >= bArrD.length) {
                        byte[] bArr = (byte[]) bVar.b(i11, bArrD);
                        i11 = 0;
                        bArrD = bArr;
                    }
                    i10 = i11 + 1;
                } catch (Exception e4) {
                    e = e4;
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final byte[] l0(byte[] bArr, byte[] bArr2) {
            byte[] bArr3 = bArr;
            byte[] bArr4 = bArr2;
            int length = bArr3.length;
            int length2 = bArr4.length;
            byte[] bArrCopyOf = Arrays.copyOf(bArr3, length + length2);
            System.arraycopy(bArr4, 0, bArrCopyOf, length, length2);
            return bArrCopyOf;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final byte[] m0() {
            return new byte[0];
        }

        @Override // O6.x, J6.j
        public final a7.f n() {
            return a7.f.f10723k;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final byte[] o0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            EnumC3751l enumC3751lE = abstractC3748i.e();
            if (enumC3751lE == EnumC3751l.VALUE_NUMBER_INT) {
                return new byte[]{abstractC3748i.j()};
            }
            if (enumC3751lE != EnumC3751l.VALUE_NULL) {
                gVar.C(this.f6034a.getComponentType(), abstractC3748i);
                throw null;
            }
            M6.r rVar = this.f6154f;
            if (rVar != null) {
                rVar.d(gVar);
                return (byte[]) j(gVar);
            }
            a0(gVar);
            return null;
        }

        @Override // O6.x
        public final x<?> p0(M6.r rVar, Boolean bool) {
            return new b(this, rVar, bool);
        }
    }

    @K6.a
    public static final class c extends x<char[]> {
        @Override // J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            String strC;
            if (abstractC3748i.P(EnumC3751l.VALUE_STRING)) {
                char[] cArrD = abstractC3748i.D();
                int iF = abstractC3748i.F();
                int iE = abstractC3748i.E();
                char[] cArr = new char[iE];
                System.arraycopy(cArrD, iF, cArr, 0, iE);
                return cArr;
            }
            if (!abstractC3748i.T()) {
                if (abstractC3748i.P(EnumC3751l.VALUE_EMBEDDED_OBJECT)) {
                    Object objR = abstractC3748i.r();
                    if (objR == null) {
                        return null;
                    }
                    if (objR instanceof char[]) {
                        return (char[]) objR;
                    }
                    if (objR instanceof String) {
                        return ((String) objR).toCharArray();
                    }
                    if (objR instanceof byte[]) {
                        return C3741b.f30567a.e((byte[]) objR).toCharArray();
                    }
                }
                gVar.C(this.f6034a, abstractC3748i);
                throw null;
            }
            StringBuilder sb2 = new StringBuilder(64);
            while (true) {
                EnumC3751l enumC3751lY = abstractC3748i.Y();
                if (enumC3751lY == EnumC3751l.END_ARRAY) {
                    return sb2.toString().toCharArray();
                }
                if (enumC3751lY == EnumC3751l.VALUE_STRING) {
                    strC = abstractC3748i.C();
                } else {
                    if (enumC3751lY != EnumC3751l.VALUE_NULL) {
                        gVar.C(Character.TYPE, abstractC3748i);
                        throw null;
                    }
                    M6.r rVar = this.f6154f;
                    if (rVar != null) {
                        rVar.d(gVar);
                    } else {
                        a0(gVar);
                        strC = "\u0000";
                    }
                }
                if (strC.length() != 1) {
                    gVar.T(this, "Cannot convert a JSON String of length %d into a char element of char array", Integer.valueOf(strC.length()));
                    throw null;
                }
                sb2.append(strC.charAt(0));
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final char[] l0(char[] cArr, char[] cArr2) {
            char[] cArr3 = cArr;
            char[] cArr4 = cArr2;
            int length = cArr3.length;
            int length2 = cArr4.length;
            char[] cArrCopyOf = Arrays.copyOf(cArr3, length + length2);
            System.arraycopy(cArr4, 0, cArrCopyOf, length, length2);
            return cArrCopyOf;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final char[] m0() {
            return new char[0];
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final char[] o0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            gVar.C(this.f6034a, abstractC3748i);
            throw null;
        }

        @Override // O6.x
        public final x<?> p0(M6.r rVar, Boolean bool) {
            return this;
        }
    }

    @K6.a
    public static final class d extends x<double[]> {
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            M6.r rVar;
            if (!abstractC3748i.T()) {
                return n0(abstractC3748i, gVar);
            }
            C1358d c1358dU = gVar.u();
            if (c1358dU.f11429g == null) {
                c1358dU.f11429g = new C1358d.c();
            }
            C1358d.c cVar = c1358dU.f11429g;
            double[] dArr = (double[]) cVar.d();
            int i10 = 0;
            while (true) {
                try {
                    EnumC3751l enumC3751lY = abstractC3748i.Y();
                    if (enumC3751lY == EnumC3751l.END_ARRAY) {
                        return (double[]) cVar.c(i10, dArr);
                    }
                    if (enumC3751lY != EnumC3751l.VALUE_NULL || (rVar = this.f6154f) == null) {
                        double dP = P(abstractC3748i, gVar);
                        if (i10 >= dArr.length) {
                            double[] dArr2 = (double[]) cVar.b(i10, dArr);
                            i10 = 0;
                            dArr = dArr2;
                        }
                        int i11 = i10 + 1;
                        try {
                            dArr[i10] = dP;
                            i10 = i11;
                        } catch (Exception e) {
                            e = e;
                            i10 = i11;
                            throw J6.k.h(cVar.d + i10, dArr, e);
                        }
                    } else {
                        rVar.d(gVar);
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final double[] l0(double[] dArr, double[] dArr2) {
            double[] dArr3 = dArr;
            double[] dArr4 = dArr2;
            int length = dArr3.length;
            int length2 = dArr4.length;
            double[] dArrCopyOf = Arrays.copyOf(dArr3, length + length2);
            System.arraycopy(dArr4, 0, dArrCopyOf, length, length2);
            return dArrCopyOf;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final double[] m0() {
            return new double[0];
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final double[] o0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            return new double[]{P(abstractC3748i, gVar)};
        }

        @Override // O6.x
        public final x<?> p0(M6.r rVar, Boolean bool) {
            return new d(this, rVar, bool);
        }
    }

    @K6.a
    public static final class e extends x<float[]> {
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            M6.r rVar;
            if (!abstractC3748i.T()) {
                return n0(abstractC3748i, gVar);
            }
            C1358d c1358dU = gVar.u();
            if (c1358dU.f11428f == null) {
                c1358dU.f11428f = new C1358d.C0188d();
            }
            C1358d.C0188d c0188d = c1358dU.f11428f;
            float[] fArr = (float[]) c0188d.d();
            int i10 = 0;
            while (true) {
                try {
                    EnumC3751l enumC3751lY = abstractC3748i.Y();
                    if (enumC3751lY == EnumC3751l.END_ARRAY) {
                        return (float[]) c0188d.c(i10, fArr);
                    }
                    if (enumC3751lY != EnumC3751l.VALUE_NULL || (rVar = this.f6154f) == null) {
                        float fQ = Q(abstractC3748i, gVar);
                        if (i10 >= fArr.length) {
                            float[] fArr2 = (float[]) c0188d.b(i10, fArr);
                            i10 = 0;
                            fArr = fArr2;
                        }
                        int i11 = i10 + 1;
                        try {
                            fArr[i10] = fQ;
                            i10 = i11;
                        } catch (Exception e) {
                            e = e;
                            i10 = i11;
                            throw J6.k.h(c0188d.d + i10, fArr, e);
                        }
                    } else {
                        rVar.d(gVar);
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final float[] l0(float[] fArr, float[] fArr2) {
            float[] fArr3 = fArr;
            float[] fArr4 = fArr2;
            int length = fArr3.length;
            int length2 = fArr4.length;
            float[] fArrCopyOf = Arrays.copyOf(fArr3, length + length2);
            System.arraycopy(fArr4, 0, fArrCopyOf, length, length2);
            return fArrCopyOf;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final float[] m0() {
            return new float[0];
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final float[] o0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            return new float[]{Q(abstractC3748i, gVar)};
        }

        @Override // O6.x
        public final x<?> p0(M6.r rVar, Boolean bool) {
            return new e(this, rVar, bool);
        }
    }

    @K6.a
    public static final class f extends x<int[]> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final f f6155h = new f(int[].class);

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            int iT;
            int i10;
            if (!abstractC3748i.T()) {
                return n0(abstractC3748i, gVar);
            }
            C1358d c1358dU = gVar.u();
            if (c1358dU.d == null) {
                c1358dU.d = new C1358d.e();
            }
            C1358d.e eVar = c1358dU.d;
            int[] iArr = (int[]) eVar.d();
            int i11 = 0;
            while (true) {
                try {
                    EnumC3751l enumC3751lY = abstractC3748i.Y();
                    if (enumC3751lY == EnumC3751l.END_ARRAY) {
                        return (int[]) eVar.c(i11, iArr);
                    }
                    try {
                        if (enumC3751lY == EnumC3751l.VALUE_NUMBER_INT) {
                            iT = abstractC3748i.t();
                        } else if (enumC3751lY == EnumC3751l.VALUE_NULL) {
                            M6.r rVar = this.f6154f;
                            if (rVar != null) {
                                rVar.d(gVar);
                            } else {
                                a0(gVar);
                                iT = 0;
                            }
                        } else {
                            iT = S(abstractC3748i, gVar);
                        }
                        iArr[i11] = iT;
                        i11 = i10;
                    } catch (Exception e) {
                        e = e;
                        i11 = i10;
                        throw J6.k.h(eVar.d + i11, iArr, e);
                    }
                    if (i11 >= iArr.length) {
                        int[] iArr2 = (int[]) eVar.b(i11, iArr);
                        i11 = 0;
                        iArr = iArr2;
                    }
                    i10 = i11 + 1;
                } catch (Exception e2) {
                    e = e2;
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final int[] l0(int[] iArr, int[] iArr2) {
            int[] iArr3 = iArr;
            int[] iArr4 = iArr2;
            int length = iArr3.length;
            int length2 = iArr4.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr3, length + length2);
            System.arraycopy(iArr4, 0, iArrCopyOf, length, length2);
            return iArrCopyOf;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final int[] m0() {
            return new int[0];
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final int[] o0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            return new int[]{S(abstractC3748i, gVar)};
        }

        @Override // O6.x
        public final x<?> p0(M6.r rVar, Boolean bool) {
            return new f(this, rVar, bool);
        }
    }

    @K6.a
    public static final class g extends x<long[]> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final g f6156h = new g(long[].class);

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            long jU;
            int i10;
            if (!abstractC3748i.T()) {
                return n0(abstractC3748i, gVar);
            }
            C1358d c1358dU = gVar.u();
            if (c1358dU.e == null) {
                c1358dU.e = new C1358d.f();
            }
            C1358d.f fVar = c1358dU.e;
            long[] jArr = (long[]) fVar.d();
            int i11 = 0;
            while (true) {
                try {
                    EnumC3751l enumC3751lY = abstractC3748i.Y();
                    if (enumC3751lY == EnumC3751l.END_ARRAY) {
                        return (long[]) fVar.c(i11, jArr);
                    }
                    try {
                        if (enumC3751lY == EnumC3751l.VALUE_NUMBER_INT) {
                            jU = abstractC3748i.u();
                        } else if (enumC3751lY == EnumC3751l.VALUE_NULL) {
                            M6.r rVar = this.f6154f;
                            if (rVar != null) {
                                rVar.d(gVar);
                            } else {
                                a0(gVar);
                                jU = 0;
                            }
                        } else {
                            jU = V(abstractC3748i, gVar);
                        }
                        jArr[i11] = jU;
                        i11 = i10;
                    } catch (Exception e) {
                        e = e;
                        i11 = i10;
                        throw J6.k.h(fVar.d + i11, jArr, e);
                    }
                    if (i11 >= jArr.length) {
                        long[] jArr2 = (long[]) fVar.b(i11, jArr);
                        i11 = 0;
                        jArr = jArr2;
                    }
                    i10 = i11 + 1;
                } catch (Exception e2) {
                    e = e2;
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final long[] l0(long[] jArr, long[] jArr2) {
            long[] jArr3 = jArr;
            long[] jArr4 = jArr2;
            int length = jArr3.length;
            int length2 = jArr4.length;
            long[] jArrCopyOf = Arrays.copyOf(jArr3, length + length2);
            System.arraycopy(jArr4, 0, jArrCopyOf, length, length2);
            return jArrCopyOf;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final long[] m0() {
            return new long[0];
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final long[] o0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            return new long[]{V(abstractC3748i, gVar)};
        }

        @Override // O6.x
        public final x<?> p0(M6.r rVar, Boolean bool) {
            return new g(this, rVar, bool);
        }
    }

    @K6.a
    public static final class h extends x<short[]> {
        @Override // J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            short sW;
            int i10;
            if (!abstractC3748i.T()) {
                return n0(abstractC3748i, gVar);
            }
            C1358d c1358dU = gVar.u();
            if (c1358dU.f11427c == null) {
                c1358dU.f11427c = new C1358d.g();
            }
            C1358d.g gVar2 = c1358dU.f11427c;
            short[] sArrD = gVar2.d();
            int i11 = 0;
            while (true) {
                try {
                    EnumC3751l enumC3751lY = abstractC3748i.Y();
                    if (enumC3751lY == EnumC3751l.END_ARRAY) {
                        return (short[]) gVar2.c(i11, sArrD);
                    }
                    try {
                        if (enumC3751lY == EnumC3751l.VALUE_NULL) {
                            M6.r rVar = this.f6154f;
                            if (rVar != null) {
                                rVar.d(gVar);
                            } else {
                                a0(gVar);
                                sW = 0;
                            }
                        } else {
                            sW = W(abstractC3748i, gVar);
                        }
                        sArrD[i11] = sW;
                        i11 = i10;
                    } catch (Exception e) {
                        e = e;
                        i11 = i10;
                        throw J6.k.h(gVar2.d + i11, sArrD, e);
                    }
                    if (i11 >= sArrD.length) {
                        short[] sArr = (short[]) gVar2.b(i11, sArrD);
                        i11 = 0;
                        sArrD = sArr;
                    }
                    i10 = i11 + 1;
                } catch (Exception e2) {
                    e = e2;
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final short[] l0(short[] sArr, short[] sArr2) {
            short[] sArr3 = sArr;
            short[] sArr4 = sArr2;
            int length = sArr3.length;
            int length2 = sArr4.length;
            short[] sArrCopyOf = Arrays.copyOf(sArr3, length + length2);
            System.arraycopy(sArr4, 0, sArrCopyOf, length, length2);
            return sArrCopyOf;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final short[] m0() {
            return new short[0];
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // O6.x
        public final short[] o0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            return new short[]{W(abstractC3748i, gVar)};
        }

        @Override // O6.x
        public final x<?> p0(M6.r rVar, Boolean bool) {
            return new h(this, rVar, bool);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public x(Class<T> cls) {
        super((Class<?>) cls);
        this.d = null;
        this.f6154f = null;
    }

    @Override // M6.i
    public final J6.j<?> a(J6.g gVar, InterfaceC0893c interfaceC0893c) throws J6.k {
        EnumC3669J enumC3669J;
        InterfaceC3687k.a aVar = InterfaceC3687k.a.f30270a;
        Class<?> cls = this.f6034a;
        Boolean boolE0 = B.e0(gVar, interfaceC0893c, cls, aVar);
        if (interfaceC0893c != null) {
            enumC3669J = interfaceC0893c.getMetadata().f4039g;
        } else {
            gVar.f3950c.f4795g.getClass();
            enumC3669J = EnumC3669J.d;
        }
        M6.r rVar = enumC3669J == EnumC3669J.f30254a ? N6.q.b : enumC3669J == EnumC3669J.b ? interfaceC0893c == null ? new N6.r(null, gVar.k(cls.getComponentType())) : new N6.r(interfaceC0893c.getFullName(), interfaceC0893c.getType().k()) : null;
        return (Objects.equals(boolE0, this.d) && rVar == this.f6154f) ? this : p0(rVar, boolE0);
    }

    @Override // J6.j
    public final T f(AbstractC3748i abstractC3748i, J6.g gVar, T t10) throws IOException {
        T tE = e(abstractC3748i, gVar);
        return (t10 == null || Array.getLength(t10) == 0) ? tE : l0(t10, tE);
    }

    @Override // O6.B, J6.j
    public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
        return eVar.c(abstractC3748i, gVar);
    }

    @Override // J6.j
    public final EnumC1355a i() {
        return EnumC1355a.b;
    }

    @Override // J6.j
    public final Object j(J6.g gVar) throws J6.k {
        Object obj = this.e;
        if (obj != null) {
            return obj;
        }
        T tM0 = m0();
        this.e = tM0;
        return tM0;
    }

    public abstract T l0(T t10, T t11);

    public abstract T m0();

    @Override // J6.j
    public a7.f n() {
        return a7.f.f10716a;
    }

    public final T n0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        if (abstractC3748i.P(EnumC3751l.VALUE_STRING)) {
            return E(abstractC3748i, gVar);
        }
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = this.d;
        if (bool2 == bool || (bool2 == null && gVar.K(J6.h.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            return o0(abstractC3748i, gVar);
        }
        gVar.C(this.f6034a, abstractC3748i);
        throw null;
    }

    @Override // J6.j
    public final Boolean o(J6.f fVar) {
        return Boolean.TRUE;
    }

    public abstract T o0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException;

    public abstract x<?> p0(M6.r rVar, Boolean bool);

    public x(x<?> xVar, M6.r rVar, Boolean bool) {
        super(xVar.f6034a);
        this.d = bool;
        this.f6154f = rVar;
    }
}

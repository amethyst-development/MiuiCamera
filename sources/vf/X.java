package vf;

import A.C0535a3;
import Bf.InterfaceC0748a;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Gf.i;
import Hf.C0873d;
import Hf.C0874e;
import ag.C1195b;
import ag.C1196c;
import ag.C1197d;
import ag.C1199f;
import bg.AbstractC1383h;
import fg.AbstractC2610g;
import fg.C2604a;
import fg.C2605b;
import fg.C2609f;
import fg.r;
import hg.C2718b;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.xmlbeans.impl.common.NameUtil;
import org.apache.xmlbeans.impl.schema.SoapEncSchemaTypeSystem;
import rg.AbstractC3250C;
import rg.f0;
import sf.InterfaceC3331c;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1196c f29505a = new C1196c("kotlin.jvm.JvmStatic");

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29506a;

        static {
            int[] iArr = new int[yf.k.values().length];
            try {
                iArr[yf.k.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[yf.k.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[yf.k.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[yf.k.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[yf.k.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[yf.k.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[yf.k.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[yf.k.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f29506a = iArr;
        }
    }

    public static final AbstractC3536f a(InterfaceC3331c interfaceC3331c) {
        AbstractC3536f abstractC3536f = interfaceC3331c instanceof AbstractC3536f ? (AbstractC3536f) interfaceC3331c : null;
        if (abstractC3536f != null) {
            return abstractC3536f;
        }
        C3550t c3550tB = b(interfaceC3331c);
        return c3550tB != null ? c3550tB : c(interfaceC3331c);
    }

    public static final C3550t b(Object obj) {
        C3550t c3550t = obj instanceof C3550t ? (C3550t) obj : null;
        if (c3550t != null) {
            return c3550t;
        }
        kotlin.jvm.internal.j jVar = obj instanceof kotlin.jvm.internal.j ? (kotlin.jvm.internal.j) obj : null;
        InterfaceC3331c interfaceC3331cCompute = jVar != null ? jVar.compute() : null;
        if (interfaceC3331cCompute instanceof C3550t) {
            return (C3550t) interfaceC3331cCompute;
        }
        return null;
    }

    public static final AbstractC3516H<?> c(Object obj) {
        AbstractC3516H<?> abstractC3516H = obj instanceof AbstractC3516H ? (AbstractC3516H) obj : null;
        if (abstractC3516H != null) {
            return abstractC3516H;
        }
        kotlin.jvm.internal.y yVar = obj instanceof kotlin.jvm.internal.y ? (kotlin.jvm.internal.y) obj : null;
        InterfaceC3331c interfaceC3331cCompute = yVar != null ? yVar.compute() : null;
        if (interfaceC3331cCompute instanceof AbstractC3516H) {
            return (AbstractC3516H) interfaceC3331cCompute;
        }
        return null;
    }

    public static final ArrayList d(Cf.a aVar) throws IllegalAccessException, InvocationTargetException {
        List listQ;
        kotlin.jvm.internal.l.f(aVar, "<this>");
        Cf.h annotations = aVar.getAnnotations();
        ArrayList<Annotation> arrayList = new ArrayList();
        Iterator<Cf.c> it = annotations.iterator();
        while (true) {
            Annotation annotationI = null;
            if (!it.hasNext()) {
                break;
            }
            Cf.c next = it.next();
            Bf.U source = next.getSource();
            if (source instanceof Gf.b) {
                annotationI = ((Gf.b) source).f3150a;
            } else if (source instanceof i.a) {
                Hf.v vVar = ((i.a) source).f3156a;
                C0874e c0874e = vVar instanceof C0874e ? (C0874e) vVar : null;
                if (c0874e != null) {
                    annotationI = c0874e.f3547a;
                }
            } else {
                annotationI = i(next);
            }
            if (annotationI != null) {
                arrayList.add(annotationI);
            }
        }
        if (arrayList.isEmpty()) {
            return arrayList;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (C0535a3.m(C0535a3.g((Annotation) it2.next())).getSimpleName().equals("Container")) {
                ArrayList arrayList2 = new ArrayList();
                for (Annotation annotation : arrayList) {
                    Class clsM = C0535a3.m(C0535a3.g(annotation));
                    if (!clsM.getSimpleName().equals("Container") || clsM.getAnnotation(kotlin.jvm.internal.F.class) == null) {
                        listQ = Bg.l.q(annotation);
                    } else {
                        Object objInvoke = clsM.getDeclaredMethod("value", null).invoke(annotation, null);
                        kotlin.jvm.internal.l.d(objInvoke, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
                        listQ = Jg.i.b((Annotation[]) objInvoke);
                    }
                    Xe.q.H(arrayList2, listQ);
                }
                return arrayList2;
            }
        }
        return arrayList;
    }

    public static final Object e(Type type) {
        if (!(type instanceof Class) || !((Class) type).isPrimitive()) {
            return null;
        }
        if (type.equals(Boolean.TYPE)) {
            return Boolean.FALSE;
        }
        if (type.equals(Character.TYPE)) {
            return (char) 0;
        }
        if (type.equals(Byte.TYPE)) {
            return (byte) 0;
        }
        if (type.equals(Short.TYPE)) {
            return (short) 0;
        }
        if (type.equals(Integer.TYPE)) {
            return 0;
        }
        if (type.equals(Float.TYPE)) {
            return Float.valueOf(0.0f);
        }
        if (type.equals(Long.TYPE)) {
            return 0L;
        }
        if (type.equals(Double.TYPE)) {
            return Double.valueOf(0.0d);
        }
        if (type.equals(Void.TYPE)) {
            throw new IllegalStateException("Parameter with void type is illegal");
        }
        throw new UnsupportedOperationException("Unknown primitive: " + type);
    }

    public static final InterfaceC0748a f(Class moduleAnchor, AbstractC1383h.c proto, Xf.c nameResolver, Xf.g typeTable, Xf.a metadataVersion, lf.p createDescriptor) {
        List<Vf.r> list;
        kotlin.jvm.internal.l.f(moduleAnchor, "moduleAnchor");
        kotlin.jvm.internal.l.f(proto, "proto");
        kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.f(typeTable, "typeTable");
        kotlin.jvm.internal.l.f(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.l.f(createDescriptor, "createDescriptor");
        Gf.h hVarA = C3524P.a(moduleAnchor);
        if (proto instanceof Vf.h) {
            list = ((Vf.h) proto).f9210i;
        } else {
            if (!(proto instanceof Vf.m)) {
                throw new IllegalStateException(("Unsupported message: " + proto).toString());
            }
            list = ((Vf.m) proto).f9265i;
        }
        List<Vf.r> typeParameters = list;
        ng.l lVar = hVarA.f3154a;
        Xf.h hVar = Xf.h.b;
        kotlin.jvm.internal.l.e(typeParameters, "typeParameters");
        return (InterfaceC0748a) createDescriptor.mo1invoke(new ng.w(new ng.n(lVar, nameResolver, lVar.b, typeTable, hVar, metadataVersion, null, null, typeParameters)), proto);
    }

    public static final Bf.P g(InterfaceC0749b interfaceC0749b) {
        kotlin.jvm.internal.l.f(interfaceC0749b, "<this>");
        if (interfaceC0749b.Z() == null) {
            return null;
        }
        InterfaceC0758k interfaceC0758kD = interfaceC0749b.d();
        kotlin.jvm.internal.l.d(interfaceC0758kD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return ((InterfaceC0752e) interfaceC0758kD).S();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class<?> h(ClassLoader classLoader, C1195b c1195b, int i10) {
        String str = Af.c.f923a;
        C1197d c1197dI = c1195b.b().i();
        kotlin.jvm.internal.l.e(c1197dI, "kotlinClassId.asSingleFqName().toUnsafe()");
        C1195b c1195bF = Af.c.f(c1197dI);
        if (c1195bF != null) {
            c1195b = c1195bF;
        }
        String strB = c1195b.g().b();
        String strB2 = c1195b.h().b();
        if (strB.equals("kotlin")) {
            switch (strB2.hashCode()) {
                case -901856463:
                    if (strB2.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (strB2.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (strB2.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (strB2.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (strB2.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (strB2.equals(SoapEncSchemaTypeSystem.SOAP_ARRAY)) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (strB2.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (strB2.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (strB2.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        if (i10 > 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append("[");
            }
            sb2.append("L");
        }
        if (strB.length() > 0) {
            sb2.append(strB.concat("."));
        }
        sb2.append(Cg.m.M(strB2, NameUtil.PERIOD, '$'));
        if (i10 > 0) {
            sb2.append(";");
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "StringBuilder().apply(builderAction).toString()");
        return Ti.b.p(classLoader, string);
    }

    public static final Annotation i(Cf.c cVar) {
        InterfaceC0752e interfaceC0752eD = C2718b.d(cVar);
        Class<?> clsJ = interfaceC0752eD != null ? j(interfaceC0752eD) : null;
        if (clsJ == null) {
            clsJ = null;
        }
        if (clsJ == null) {
            return null;
        }
        Set<Map.Entry<C1199f, AbstractC2610g<?>>> setEntrySet = cVar.b().entrySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            C1199f c1199f = (C1199f) entry.getKey();
            AbstractC2610g abstractC2610g = (AbstractC2610g) entry.getValue();
            ClassLoader classLoader = clsJ.getClassLoader();
            kotlin.jvm.internal.l.e(classLoader, "annotationClass.classLoader");
            Object objK = k(abstractC2610g, classLoader);
            We.j jVar = objK != null ? new We.j(c1199f.b(), objK) : null;
            if (jVar != null) {
                arrayList.add(jVar);
            }
        }
        Map mapP = Xe.G.P(arrayList);
        Set setKeySet = mapP.keySet();
        ArrayList arrayList2 = new ArrayList(Xe.m.y(setKeySet, 10));
        Iterator it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            arrayList2.add(clsJ.getDeclaredMethod((String) it2.next(), null));
        }
        return (Annotation) wf.c.a(clsJ, mapP, arrayList2);
    }

    public static final Class<?> j(InterfaceC0752e interfaceC0752e) {
        kotlin.jvm.internal.l.f(interfaceC0752e, "<this>");
        Bf.U source = interfaceC0752e.getSource();
        kotlin.jvm.internal.l.e(source, "source");
        if (source instanceof Tf.s) {
            return ((Gf.d) ((Tf.s) source).f8674a).f3151a;
        }
        if (source instanceof i.a) {
            Hf.v vVar = ((i.a) source).f3156a;
            kotlin.jvm.internal.l.d(vVar, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            return ((Hf.r) vVar).f3559a;
        }
        C1195b c1195bF = C2718b.f(interfaceC0752e);
        if (c1195bF == null) {
            return null;
        }
        return h(C0873d.d(interfaceC0752e.getClass()), c1195bF, 0);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:124:0x01f9 */
    /* JADX DEBUG: Type inference failed for r0v5. Raw type applied. Possible types: A */
    /* JADX DEBUG: Type inference failed for r4v0. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r7v19. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r7v21. Raw type applied. Possible types: B */
    /* JADX DEBUG: Type inference failed for r7v27. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r7v3. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r7v59. Raw type applied. Possible types: T */
    /* JADX WARN: Incorrect type for immutable var: ssa=boolean[], code=short[], for r8v16, types: [boolean[]] */
    /* JADX WARN: Incorrect type for immutable var: ssa=byte[], code=short[], for r8v18, types: [byte[]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v54, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r8v15, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r8v20, types: [int[]] */
    /* JADX WARN: Type inference failed for: r8v21, types: [float[]] */
    /* JADX WARN: Type inference failed for: r8v22, types: [long[]] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24, types: [double[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object k(AbstractC2610g<?> abstractC2610g, ClassLoader classLoader) {
        AbstractC3250C abstractC3250C;
        Class<?> clsH;
        short[] sArr;
        if (abstractC2610g instanceof C2604a) {
            return i((Cf.c) ((C2604a) abstractC2610g).f22162a);
        }
        int i10 = 0;
        if (abstractC2610g instanceof C2605b) {
            C2605b c2605b = (C2605b) abstractC2610g;
            fg.w wVar = c2605b instanceof fg.w ? (fg.w) c2605b : null;
            if (wVar != null && (abstractC3250C = wVar.f22171c) != null) {
                Iterable iterable = (Iterable) c2605b.f22162a;
                ArrayList arrayList = new ArrayList(Xe.m.y(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(k((AbstractC2610g) it.next(), classLoader));
                }
                C1199f c1199f = yf.j.e;
                InterfaceC0755h interfaceC0755hC = abstractC3250C.D0().c();
                yf.k kVarR = interfaceC0755hC == null ? null : yf.j.r(interfaceC0755hC);
                int i11 = kVarR == null ? -1 : a.f29506a[kVarR.ordinal()];
                Object obj = c2605b.f22162a;
                switch (i11) {
                    case -1:
                        if (!yf.j.y(abstractC3250C)) {
                            throw new IllegalStateException(("Not an array type: " + abstractC3250C).toString());
                        }
                        AbstractC3250C type = ((f0) Xe.u.j0(abstractC3250C.B0())).getType();
                        kotlin.jvm.internal.l.e(type, "type.arguments.single().type");
                        InterfaceC0755h interfaceC0755hC2 = type.D0().c();
                        InterfaceC0752e interfaceC0752e = interfaceC0755hC2 instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0755hC2 : null;
                        if (interfaceC0752e == null) {
                            throw new IllegalStateException(("Not a class type: " + type).toString());
                        }
                        if (yf.j.D(type, m.a.f30486f)) {
                            int size = ((List) obj).size();
                            sArr = new String[size];
                            while (i10 < size) {
                                Object obj2 = arrayList.get(i10);
                                kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
                                sArr[i10] = obj2;
                                i10++;
                            }
                        } else if (yf.j.b(interfaceC0752e, m.a.f30470P)) {
                            int size2 = ((List) obj).size();
                            sArr = new Class[size2];
                            while (i10 < size2) {
                                Object obj3 = arrayList.get(i10);
                                kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type java.lang.Class<*>");
                                sArr[i10] = obj3;
                                i10++;
                            }
                        } else {
                            C1195b c1195bF = C2718b.f(interfaceC0752e);
                            if (c1195bF != null && (clsH = h(classLoader, c1195bF, 0)) != null) {
                                Object objNewInstance = Array.newInstance(clsH, ((List) obj).size());
                                kotlin.jvm.internal.l.d(objNewInstance, "null cannot be cast to non-null type kotlin.Array<in kotlin.Any?>");
                                sArr = (Object[]) objNewInstance;
                                int size3 = arrayList.size();
                                while (i10 < size3) {
                                    sArr[i10] = arrayList.get(i10);
                                    i10++;
                                }
                            }
                        }
                        return sArr;
                    case 0:
                    default:
                        throw new We.h();
                    case 1:
                        int size4 = ((List) obj).size();
                        sArr = new boolean[size4];
                        while (i10 < size4) {
                            Object obj4 = arrayList.get(i10);
                            kotlin.jvm.internal.l.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            sArr[i10] = ((Boolean) obj4).booleanValue();
                            i10++;
                        }
                        return sArr;
                    case 2:
                        int size5 = ((List) obj).size();
                        sArr = new char[size5];
                        while (i10 < size5) {
                            Object obj5 = arrayList.get(i10);
                            kotlin.jvm.internal.l.d(obj5, "null cannot be cast to non-null type kotlin.Char");
                            sArr[i10] = ((Character) obj5).charValue();
                            i10++;
                        }
                        return sArr;
                    case 3:
                        int size6 = ((List) obj).size();
                        sArr = new byte[size6];
                        while (i10 < size6) {
                            Object obj6 = arrayList.get(i10);
                            kotlin.jvm.internal.l.d(obj6, "null cannot be cast to non-null type kotlin.Byte");
                            sArr[i10] = ((Byte) obj6).byteValue();
                            i10++;
                        }
                        return sArr;
                    case 4:
                        int size7 = ((List) obj).size();
                        sArr = new short[size7];
                        while (i10 < size7) {
                            Object obj7 = arrayList.get(i10);
                            kotlin.jvm.internal.l.d(obj7, "null cannot be cast to non-null type kotlin.Short");
                            sArr[i10] = ((Short) obj7).shortValue();
                            i10++;
                        }
                        return sArr;
                    case 5:
                        int size8 = ((List) obj).size();
                        sArr = new int[size8];
                        while (i10 < size8) {
                            Object obj8 = arrayList.get(i10);
                            kotlin.jvm.internal.l.d(obj8, "null cannot be cast to non-null type kotlin.Int");
                            sArr[i10] = ((Integer) obj8).intValue();
                            i10++;
                        }
                        return sArr;
                    case 6:
                        int size9 = ((List) obj).size();
                        sArr = new float[size9];
                        while (i10 < size9) {
                            Object obj9 = arrayList.get(i10);
                            kotlin.jvm.internal.l.d(obj9, "null cannot be cast to non-null type kotlin.Float");
                            sArr[i10] = ((Float) obj9).floatValue();
                            i10++;
                        }
                        return sArr;
                    case 7:
                        int size10 = ((List) obj).size();
                        sArr = new long[size10];
                        while (i10 < size10) {
                            Object obj10 = arrayList.get(i10);
                            kotlin.jvm.internal.l.d(obj10, "null cannot be cast to non-null type kotlin.Long");
                            sArr[i10] = ((Long) obj10).longValue();
                            i10++;
                        }
                        return sArr;
                    case 8:
                        int size11 = ((List) obj).size();
                        sArr = new double[size11];
                        while (i10 < size11) {
                            Object obj11 = arrayList.get(i10);
                            kotlin.jvm.internal.l.d(obj11, "null cannot be cast to non-null type kotlin.Double");
                            sArr[i10] = ((Double) obj11).doubleValue();
                            i10++;
                        }
                        return sArr;
                }
            }
        } else if (abstractC2610g instanceof fg.j) {
            We.j jVar = (We.j) ((fg.j) abstractC2610g).f22162a;
            C1195b c1195b = (C1195b) jVar.f9910a;
            C1199f c1199f2 = (C1199f) jVar.b;
            Class<?> clsH2 = h(classLoader, c1195b, 0);
            if (clsH2 != null) {
                return Enum.valueOf(clsH2, c1199f2.b());
            }
        } else if (abstractC2610g instanceof fg.r) {
            r.a aVar = (r.a) ((fg.r) abstractC2610g).f22162a;
            if (aVar instanceof r.a.b) {
                C2609f c2609f = ((r.a.b) aVar).f22170a;
                return h(classLoader, c2609f.f22161a, c2609f.b);
            }
            if (!(aVar instanceof r.a.C0303a)) {
                throw new We.h();
            }
            InterfaceC0755h interfaceC0755hC3 = ((r.a.C0303a) aVar).f22169a.D0().c();
            InterfaceC0752e interfaceC0752e2 = interfaceC0755hC3 instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0755hC3 : null;
            if (interfaceC0752e2 != null) {
                return j(interfaceC0752e2);
            }
        } else {
            if (!(abstractC2610g instanceof fg.k ? true : abstractC2610g instanceof fg.t)) {
                return abstractC2610g.b();
            }
        }
        return null;
    }
}

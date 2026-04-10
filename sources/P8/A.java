package P8;

import A.C0542c0;
import A.M;
import A.N;
import A.N2;
import P8.l;
import P8.q;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f7578a = new b();
    public static final c b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f7579c = new d();
    public static final e d = new e();
    public static final f e = new f();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f7580f = new g();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final h f7581g = new h();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i f7582h = new i();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final j f7583i = new j();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f7584j = new a();

    public class a extends P8.l<String> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // P8.l
        public final String fromJson(q qVar) throws IOException {
            return qVar.l();
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [P8.v, java.lang.Object] */
        @Override // P8.l
        public final void toJson(v vVar, String str) throws IOException {
            vVar.n(str);
        }

        public final String toString() {
            return "JsonAdapter(String)";
        }
    }

    public class b implements l.e {
        /* JADX DEBUG: Type inference failed for r5v21. Raw type applied. Possible types: P8.l<T>, P8.l<?> */
        @Override // P8.l.e
        public final P8.l<?> a(Type type, Set<? extends Annotation> set, y yVar) {
            P8.l<?> lVarNullSafe;
            Constructor<?> declaredConstructor;
            Object[] objArr;
            boolean zIsEmpty = set.isEmpty();
            Class<?> cls = null;
            if (!zIsEmpty) {
                return null;
            }
            if (type == Boolean.TYPE) {
                return A.b;
            }
            if (type == Byte.TYPE) {
                return A.f7579c;
            }
            if (type == Character.TYPE) {
                return A.d;
            }
            if (type == Double.TYPE) {
                return A.e;
            }
            if (type == Float.TYPE) {
                return A.f7580f;
            }
            if (type == Integer.TYPE) {
                return A.f7581g;
            }
            if (type == Long.TYPE) {
                return A.f7582h;
            }
            if (type == Short.TYPE) {
                return A.f7583i;
            }
            if (type == Boolean.class) {
                return A.b.nullSafe();
            }
            if (type == Byte.class) {
                return A.f7579c.nullSafe();
            }
            if (type == Character.class) {
                return A.d.nullSafe();
            }
            if (type == Double.class) {
                return A.e.nullSafe();
            }
            if (type == Float.class) {
                return A.f7580f.nullSafe();
            }
            if (type == Integer.class) {
                return A.f7581g.nullSafe();
            }
            if (type == Long.class) {
                return A.f7582h.nullSafe();
            }
            if (type == Short.class) {
                return A.f7583i.nullSafe();
            }
            if (type == String.class) {
                return A.f7584j.nullSafe();
            }
            if (type == Object.class) {
                return new l(yVar).nullSafe();
            }
            Class<?> clsC = B.c(type);
            Set<Annotation> set2 = Q8.c.f8026a;
            m mVar = (m) clsC.getAnnotation(m.class);
            if (mVar == null || !mVar.generateAdapter()) {
                lVarNullSafe = null;
            } else {
                try {
                    try {
                        Class<?> cls2 = Class.forName(clsC.getName().replace("$", "_") + "JsonAdapter", true, clsC.getClassLoader());
                        try {
                            if (type instanceof ParameterizedType) {
                                Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                                try {
                                    declaredConstructor = cls2.getDeclaredConstructor(y.class, Type[].class);
                                    objArr = new Object[]{yVar, actualTypeArguments};
                                } catch (NoSuchMethodException unused) {
                                    declaredConstructor = cls2.getDeclaredConstructor(Type[].class);
                                    objArr = new Object[]{actualTypeArguments};
                                }
                            } else {
                                try {
                                    declaredConstructor = cls2.getDeclaredConstructor(y.class);
                                    objArr = new Object[]{yVar};
                                } catch (NoSuchMethodException unused2) {
                                    declaredConstructor = cls2.getDeclaredConstructor(null);
                                    objArr = new Object[0];
                                }
                            }
                            declaredConstructor.setAccessible(true);
                            lVarNullSafe = ((P8.l) declaredConstructor.newInstance(objArr)).nullSafe();
                        } catch (NoSuchMethodException e) {
                            e = e;
                            cls = cls2;
                            if ((type instanceof ParameterizedType) || cls.getTypeParameters().length == 0) {
                                throw new RuntimeException("Failed to find the generated JsonAdapter constructor for " + type, e);
                            }
                            throw new RuntimeException("Failed to find the generated JsonAdapter constructor for '" + type + "'. Suspiciously, the type was not parameterized but the target class '" + cls.getCanonicalName() + "' is generic. Consider using Types#newParameterizedType() to define these missing type variables.", e);
                        }
                    } catch (NoSuchMethodException e2) {
                        e = e2;
                    }
                } catch (ClassNotFoundException e4) {
                    throw new RuntimeException("Failed to find the generated JsonAdapter class for " + type, e4);
                } catch (IllegalAccessException e7) {
                    throw new RuntimeException("Failed to access the generated JsonAdapter for " + type, e7);
                } catch (InstantiationException e10) {
                    throw new RuntimeException("Failed to instantiate the generated JsonAdapter for " + type, e10);
                } catch (InvocationTargetException e11) {
                    Q8.c.g(e11);
                    throw null;
                }
            }
            if (lVarNullSafe != null) {
                return lVarNullSafe;
            }
            if (clsC.isEnum()) {
                return new k(clsC).nullSafe();
            }
            return null;
        }
    }

    public class c extends P8.l<Boolean> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // P8.l
        public final Boolean fromJson(q qVar) throws IOException {
            return Boolean.valueOf(qVar.f());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [P8.v, java.lang.Object] */
        @Override // P8.l
        public final void toJson(v vVar, Boolean bool) throws IOException {
            vVar.o(bool.booleanValue());
        }

        public final String toString() {
            return "JsonAdapter(Boolean)";
        }
    }

    public class d extends P8.l<Byte> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // P8.l
        public final Byte fromJson(q qVar) throws IOException {
            return Byte.valueOf((byte) A.a(qVar, "a byte", -128, 255));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [P8.v, java.lang.Object] */
        @Override // P8.l
        public final void toJson(v vVar, Byte b) throws IOException {
            vVar.l(b.intValue() & 255);
        }

        public final String toString() {
            return "JsonAdapter(Byte)";
        }
    }

    public class e extends P8.l<Character> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // P8.l
        public final Character fromJson(q qVar) throws IOException {
            String strL = qVar.l();
            if (strL.length() <= 1) {
                return Character.valueOf(strL.charAt(0));
            }
            throw new n(N.g("Expected a char but was ", C0542c0.h('\"', "\"", strL), " at path ", qVar.getPath()));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [P8.v, java.lang.Object] */
        @Override // P8.l
        public final void toJson(v vVar, Character ch) throws IOException {
            vVar.n(ch.toString());
        }

        public final String toString() {
            return "JsonAdapter(Character)";
        }
    }

    public class f extends P8.l<Double> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // P8.l
        public final Double fromJson(q qVar) throws IOException {
            return Double.valueOf(qVar.g());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [P8.v, java.lang.Object] */
        @Override // P8.l
        public final void toJson(v vVar, Double d) throws IOException {
            vVar.k(d.doubleValue());
        }

        public final String toString() {
            return "JsonAdapter(Double)";
        }
    }

    public class g extends P8.l<Float> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // P8.l
        public final Float fromJson(q qVar) throws IOException {
            float fG = (float) qVar.g();
            if (qVar.e || !Float.isInfinite(fG)) {
                return Float.valueOf(fG);
            }
            throw new n("JSON forbids NaN and infinities: " + fG + " at path " + qVar.getPath());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [P8.v, java.lang.Object] */
        @Override // P8.l
        public final void toJson(v vVar, Float f10) throws IOException {
            Float f11 = f10;
            f11.getClass();
            vVar.m(f11);
        }

        public final String toString() {
            return "JsonAdapter(Float)";
        }
    }

    public class h extends P8.l<Integer> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // P8.l
        public final Integer fromJson(q qVar) throws IOException {
            return Integer.valueOf(qVar.h());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [P8.v, java.lang.Object] */
        @Override // P8.l
        public final void toJson(v vVar, Integer num) throws IOException {
            vVar.l(num.intValue());
        }

        public final String toString() {
            return "JsonAdapter(Integer)";
        }
    }

    public class i extends P8.l<Long> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // P8.l
        public final Long fromJson(q qVar) throws IOException {
            return Long.valueOf(qVar.i());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [P8.v, java.lang.Object] */
        @Override // P8.l
        public final void toJson(v vVar, Long l8) throws IOException {
            vVar.l(l8.longValue());
        }

        public final String toString() {
            return "JsonAdapter(Long)";
        }
    }

    public class j extends P8.l<Short> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // P8.l
        public final Short fromJson(q qVar) throws IOException {
            return Short.valueOf((short) A.a(qVar, "a short", -32768, 32767));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [P8.v, java.lang.Object] */
        @Override // P8.l
        public final void toJson(v vVar, Short sh2) throws IOException {
            vVar.l(sh2.intValue());
        }

        public final String toString() {
            return "JsonAdapter(Short)";
        }
    }

    public static final class k<T extends Enum<T>> extends P8.l<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<T> f7585a;
        public final String[] b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final T[] f7586c;
        public final q.a d;

        public k(Class<T> cls) {
            this.f7585a = cls;
            try {
                T[] enumConstants = cls.getEnumConstants();
                this.f7586c = enumConstants;
                this.b = new String[enumConstants.length];
                int i10 = 0;
                while (true) {
                    T[] tArr = this.f7586c;
                    if (i10 >= tArr.length) {
                        this.d = q.a.a(this.b);
                        return;
                    }
                    String strName = tArr[i10].name();
                    String[] strArr = this.b;
                    Field field = cls.getField(strName);
                    Set<Annotation> set = Q8.c.f8026a;
                    P8.k kVar = (P8.k) field.getAnnotation(P8.k.class);
                    if (kVar != null) {
                        String strName2 = kVar.name();
                        if (!"\u0000".equals(strName2)) {
                            strName = strName2;
                        }
                    }
                    strArr[i10] = strName;
                    i10++;
                }
            } catch (NoSuchFieldException e) {
                throw new AssertionError("Missing field in ".concat(cls.getName()), e);
            }
        }

        @Override // P8.l
        public final Object fromJson(q qVar) throws IOException {
            int iR = qVar.r(this.d);
            if (iR != -1) {
                return this.f7586c[iR];
            }
            String path = qVar.getPath();
            throw new n("Expected one of " + Arrays.asList(this.b) + " but was " + qVar.l() + " at path " + path);
        }

        @Override // P8.l
        public final void toJson(v vVar, Object obj) throws IOException {
            vVar.n(this.b[((Enum) obj).ordinal()]);
        }

        public final String toString() {
            return N2.f(this.f7585a, new StringBuilder("JsonAdapter("), ")");
        }
    }

    public static final class l extends P8.l<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y f7587a;
        public final P8.l<List> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final P8.l<Map> f7588c;
        public final P8.l<String> d;
        public final P8.l<Double> e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final P8.l<Boolean> f7589f;

        public l(y yVar) {
            this.f7587a = yVar;
            yVar.getClass();
            Set<Annotation> set = Q8.c.f8026a;
            this.b = yVar.a(List.class, set);
            this.f7588c = yVar.a(Map.class, set);
            this.d = yVar.a(String.class, set);
            this.e = yVar.a(Double.class, set);
            this.f7589f = yVar.a(Boolean.class, set);
        }

        @Override // P8.l
        public final Object fromJson(q qVar) throws IOException {
            int iOrdinal = qVar.m().ordinal();
            if (iOrdinal == 0) {
                return this.b.fromJson(qVar);
            }
            if (iOrdinal == 2) {
                return this.f7588c.fromJson(qVar);
            }
            if (iOrdinal == 5) {
                return this.d.fromJson(qVar);
            }
            if (iOrdinal == 6) {
                return this.e.fromJson(qVar);
            }
            if (iOrdinal == 7) {
                return this.f7589f.fromJson(qVar);
            }
            if (iOrdinal == 8) {
                qVar.k();
                return null;
            }
            throw new IllegalStateException("Expected a value but was " + qVar.m() + " at path " + qVar.getPath());
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0017 A[PHI: r1
          0x0017: PHI (r1v4 java.lang.Class<?>) = (r1v1 java.lang.Class<?>), (r1v2 java.lang.Class<?>) binds: [B:6:0x0015, B:9:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // P8.l
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void toJson(v vVar, Object obj) throws IOException {
            Class<?> cls = obj.getClass();
            if (cls == Object.class) {
                vVar.b();
                vVar.e();
                return;
            }
            Class<?> cls2 = Map.class;
            if (cls2.isAssignableFrom(cls)) {
                cls = cls2;
            } else {
                cls2 = Collection.class;
                if (cls2.isAssignableFrom(cls)) {
                }
            }
            this.f7587a.b(cls, Q8.c.f8026a, null).toJson(vVar, obj);
        }

        public final String toString() {
            return "JsonAdapter(Object)";
        }
    }

    public static int a(q qVar, String str, int i10, int i11) throws IOException {
        int iH = qVar.h();
        if (iH >= i10 && iH <= i11) {
            return iH;
        }
        String path = qVar.getPath();
        StringBuilder sbH = M.h("Expected ", str, " but was ", iH, " at path ");
        sbH.append(path);
        throw new n(sbH.toString());
    }
}

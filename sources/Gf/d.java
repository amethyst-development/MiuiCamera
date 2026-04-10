package Gf;

import A.C0535a3;
import A.X;
import Cg.m;
import Hf.C0873d;
import Kf.B;
import Tf.b;
import Tf.r;
import Tf.t;
import Uf.a;
import Uf.b.C0113b;
import Uf.b.c;
import Uf.b.d;
import ag.C1195b;
import ag.C1196c;
import ag.C1199f;
import ag.C1201h;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f3151a;
    public final Uf.a b;

    public static final class a {
        /* JADX WARN: Removed duplicated region for block: B:41:0x00ba  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static d a(Class klass) throws InvocationTargetException {
            Uf.a aVar;
            a.EnumC0112a enumC0112a;
            r.a dVar;
            l.f(klass, "klass");
            Uf.b bVar = new Uf.b();
            bVar.f8806a = null;
            bVar.b = null;
            bVar.f8807c = 0;
            bVar.d = null;
            bVar.e = null;
            bVar.f8808f = null;
            bVar.f8809g = null;
            bVar.f8810h = null;
            Annotation[] declaredAnnotations = klass.getDeclaredAnnotations();
            l.e(declaredAnnotations, "klass.declaredAnnotations");
            for (Annotation annotation : declaredAnnotations) {
                l.e(annotation, "annotation");
                Class clsM = C0535a3.m(C0535a3.g(annotation));
                C1195b c1195bA = C0873d.a(clsM);
                C1196c c1196cB = c1195bA.b();
                if (c1196cB.equals(B.f4390a)) {
                    dVar = bVar.new C0113b();
                } else if (c1196cB.equals(B.f4401o)) {
                    dVar = bVar.new c();
                } else if (Uf.b.f8804i || bVar.f8809g != null || (enumC0112a = (a.EnumC0112a) Uf.b.f8805j.get(c1195bA)) == null) {
                    dVar = null;
                } else {
                    bVar.f8809g = enumC0112a;
                    dVar = bVar.new d();
                }
                if (dVar != null) {
                    c.c(dVar, annotation, clsM);
                }
            }
            Zf.e eVar = Zf.e.f10611g;
            if (bVar.f8809g == null || bVar.f8806a == null) {
                aVar = null;
            } else {
                Zf.e eVar2 = new Zf.e((bVar.f8807c & 8) != 0, bVar.f8806a);
                if (eVar2.b(eVar)) {
                    a.EnumC0112a enumC0112a2 = bVar.f8809g;
                    if ((enumC0112a2 == a.EnumC0112a.CLASS || enumC0112a2 == a.EnumC0112a.FILE_FACADE || enumC0112a2 == a.EnumC0112a.MULTIFILE_CLASS_PART) && bVar.d == null) {
                    }
                } else {
                    bVar.f8808f = bVar.d;
                    bVar.d = null;
                }
                String[] strArr = bVar.f8810h;
                if (strArr != null) {
                    Zf.a.a(strArr);
                }
                aVar = new Uf.a(bVar.f8809g, eVar2, bVar.d, bVar.f8808f, bVar.e, bVar.b, bVar.f8807c);
            }
            if (aVar == null) {
                return null;
            }
            return new d(klass, aVar);
        }
    }

    public d() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public d(Class cls, Uf.a aVar) {
        this.f3151a = cls;
        this.b = aVar;
    }

    @Override // Tf.r
    public final void a(r.c cVar) {
        Class<?> klass = this.f3151a;
        l.f(klass, "klass");
        Annotation[] declaredAnnotations = klass.getDeclaredAnnotations();
        l.e(declaredAnnotations, "klass.declaredAnnotations");
        for (Annotation annotation : declaredAnnotations) {
            l.e(annotation, "annotation");
            c.b(cVar, annotation);
        }
        cVar.a();
    }

    @Override // Tf.r
    public final Uf.a b() {
        return this.b;
    }

    @Override // Tf.r
    public final void c(Tf.b bVar) throws InvocationTargetException {
        String str;
        String str2;
        String str3;
        String str4;
        Class<?> klass = this.f3151a;
        l.f(klass, "klass");
        Method[] declaredMethods = klass.getDeclaredMethods();
        l.e(declaredMethods, "klass.declaredMethods");
        int length = declaredMethods.length;
        int i10 = 0;
        while (true) {
            str = "annotations";
            str2 = "sb.toString()";
            str3 = "parameterType";
            str4 = "(";
            if (i10 >= length) {
                break;
            }
            Method method = declaredMethods[i10];
            C1199f c1199fF = C1199f.f(method.getName());
            StringBuilder sb2 = new StringBuilder("(");
            Class<?>[] parameterTypes = method.getParameterTypes();
            l.e(parameterTypes, "method.parameterTypes");
            for (Class<?> parameterType : parameterTypes) {
                l.e(parameterType, "parameterType");
                sb2.append(C0873d.b(parameterType));
            }
            sb2.append(")");
            Class<?> returnType = method.getReturnType();
            l.e(returnType, "method.returnType");
            sb2.append(C0873d.b(returnType));
            String string = sb2.toString();
            l.e(string, "sb.toString()");
            b.a aVarA = bVar.a(c1199fF, string);
            Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
            l.e(declaredAnnotations, "method.declaredAnnotations");
            for (Annotation annotation : declaredAnnotations) {
                l.e(annotation, "annotation");
                c.b(aVarA, annotation);
            }
            Annotation[][] parameterAnnotations = method.getParameterAnnotations();
            l.e(parameterAnnotations, "method.parameterAnnotations");
            Annotation[][] annotationArr = parameterAnnotations;
            int length2 = annotationArr.length;
            for (int i11 = 0; i11 < length2; i11++) {
                Annotation[] annotations = annotationArr[i11];
                l.e(annotations, "annotations");
                int length3 = annotations.length;
                int i12 = 0;
                while (i12 < length3) {
                    Annotation annotation2 = annotations[i12];
                    Class clsM = C0535a3.m(C0535a3.g(annotation2));
                    Method[] methodArr = declaredMethods;
                    Tf.i iVarC = aVarA.c(i11, C0873d.a(clsM), new b(annotation2));
                    if (iVarC != null) {
                        c.c(iVarC, annotation2, clsM);
                    }
                    i12++;
                    declaredMethods = methodArr;
                }
            }
            aVarA.a();
            i10++;
            declaredMethods = declaredMethods;
        }
        Constructor<?>[] declaredConstructors = klass.getDeclaredConstructors();
        l.e(declaredConstructors, "klass.declaredConstructors");
        int length4 = declaredConstructors.length;
        int i13 = 0;
        while (i13 < length4) {
            Constructor<?> constructor = declaredConstructors[i13];
            C1199f c1199f = C1201h.e;
            l.e(constructor, "constructor");
            StringBuilder sb3 = new StringBuilder(str4);
            Class<?>[] parameterTypes2 = constructor.getParameterTypes();
            l.e(parameterTypes2, "constructor.parameterTypes");
            int length5 = parameterTypes2.length;
            int i14 = 0;
            while (i14 < length5) {
                Constructor<?>[] constructorArr = declaredConstructors;
                Class<?> cls = parameterTypes2[i14];
                l.e(cls, str3);
                sb3.append(C0873d.b(cls));
                i14++;
                declaredConstructors = constructorArr;
            }
            Constructor<?>[] constructorArr2 = declaredConstructors;
            sb3.append(")V");
            String string2 = sb3.toString();
            l.e(string2, str2);
            b.a aVarA2 = bVar.a(c1199f, string2);
            Annotation[] declaredAnnotations2 = constructor.getDeclaredAnnotations();
            l.e(declaredAnnotations2, "constructor.declaredAnnotations");
            for (Annotation annotation3 : declaredAnnotations2) {
                l.e(annotation3, "annotation");
                c.b(aVarA2, annotation3);
            }
            Annotation[][] parameterAnnotations2 = constructor.getParameterAnnotations();
            l.e(parameterAnnotations2, "parameterAnnotations");
            if (parameterAnnotations2.length != 0) {
                int length6 = constructor.getParameterTypes().length - parameterAnnotations2.length;
                int length7 = parameterAnnotations2.length;
                int i15 = 0;
                while (i15 < length7) {
                    Annotation[] annotationArr2 = parameterAnnotations2[i15];
                    l.e(annotationArr2, str);
                    int length8 = annotationArr2.length;
                    int i16 = length4;
                    int i17 = 0;
                    while (i17 < length8) {
                        String str5 = str;
                        Annotation annotation4 = annotationArr2[i17];
                        String str6 = str2;
                        Class clsM2 = C0535a3.m(C0535a3.g(annotation4));
                        String str7 = str3;
                        int i18 = length6;
                        String str8 = str4;
                        Tf.i iVarC2 = aVarA2.c(i15 + length6, C0873d.a(clsM2), new b(annotation4));
                        if (iVarC2 != null) {
                            c.c(iVarC2, annotation4, clsM2);
                        }
                        i17++;
                        str = str5;
                        str3 = str7;
                        str2 = str6;
                        length6 = i18;
                        str4 = str8;
                    }
                    i15++;
                    length4 = i16;
                }
            }
            int i19 = length4;
            String str9 = str;
            String str10 = str2;
            String str11 = str3;
            String str12 = str4;
            aVarA2.a();
            i13++;
            declaredConstructors = constructorArr2;
            length4 = i19;
            str = str9;
            str3 = str11;
            str2 = str10;
            str4 = str12;
        }
        Field[] declaredFields = klass.getDeclaredFields();
        l.e(declaredFields, "klass.declaredFields");
        for (Field field : declaredFields) {
            C1199f c1199fF2 = C1199f.f(field.getName());
            Class<?> type = field.getType();
            l.e(type, "field.type");
            String desc = C0873d.b(type);
            l.f(desc, "desc");
            String strB = c1199fF2.b();
            l.e(strB, "name.asString()");
            t tVar = new t(strB + '#' + desc);
            ArrayList arrayList = new ArrayList();
            Annotation[] declaredAnnotations3 = field.getDeclaredAnnotations();
            l.e(declaredAnnotations3, "field.declaredAnnotations");
            for (Annotation annotation5 : declaredAnnotations3) {
                l.e(annotation5, "annotation");
                Class clsM3 = C0535a3.m(C0535a3.g(annotation5));
                Tf.i iVarR = bVar.f8637a.r(C0873d.a(clsM3), new b(annotation5), arrayList);
                if (iVarR != null) {
                    c.c(iVarR, annotation5, clsM3);
                }
            }
            if (!arrayList.isEmpty()) {
                bVar.b.put(tVar, arrayList);
            }
        }
    }

    @Override // Tf.r
    public final C1195b d() {
        return C0873d.a(this.f3151a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            if (l.a(this.f3151a, ((d) obj).f3151a)) {
                return true;
            }
        }
        return false;
    }

    @Override // Tf.r
    public final String getLocation() {
        return m.M(this.f3151a.getName(), NameUtil.PERIOD, '/').concat(".class");
    }

    public final int hashCode() {
        return this.f3151a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        X.m(d.class, sb2, ": ");
        sb2.append(this.f3151a);
        return sb2.toString();
    }
}

package Gf;

import A.C0535a3;
import Hf.C0873d;
import Tf.r;
import ag.C1195b;
import ag.C1196c;
import ag.C1199f;
import fg.C2609f;
import ig.EnumC2777c;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.l;
import sf.InterfaceC3332d;
import yf.k;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class c {
    /* JADX WARN: Type inference failed for: r3v12, types: [We.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v8, types: [We.f, java.lang.Object] */
    public static C2609f a(Class cls) {
        int i10 = 0;
        while (cls.isArray()) {
            i10++;
            cls = cls.getComponentType();
            l.e(cls, "currentClass.componentType");
        }
        if (cls.isPrimitive()) {
            if (cls.equals(Void.TYPE)) {
                return new C2609f(C1195b.j(m.a.d.g()), i10);
            }
            k kVarE = EnumC2777c.b(cls.getName()).e();
            l.e(kVarE, "get(currentClass.name).primitiveType");
            return i10 > 0 ? new C2609f(C1195b.j((C1196c) kVarE.d.getValue()), i10 - 1) : new C2609f(C1195b.j((C1196c) kVarE.f30438c.getValue()), i10);
        }
        C1195b c1195bA = C0873d.a(cls);
        String str = Af.c.f923a;
        C1195b c1195b = Af.c.f927h.get(c1195bA.b().i());
        if (c1195b != null) {
            c1195bA = c1195b;
        }
        return new C2609f(c1195bA, i10);
    }

    public static void b(r.c cVar, Annotation annotation) throws InvocationTargetException {
        Class clsM = C0535a3.m(C0535a3.g(annotation));
        r.a aVarB = cVar.b(C0873d.a(clsM), new b(annotation));
        if (aVarB != null) {
            c(aVarB, annotation, clsM);
        }
    }

    public static void c(r.a aVar, Annotation annotation, Class cls) throws InvocationTargetException {
        Method[] declaredMethods = cls.getDeclaredMethods();
        l.e(declaredMethods, "annotationType.declaredMethods");
        for (Method method : declaredMethods) {
            try {
                Object objInvoke = method.invoke(annotation, null);
                l.c(objInvoke);
                C1199f c1199fF = C1199f.f(method.getName());
                Class<?> enclosingClass = objInvoke.getClass();
                if (enclosingClass.equals(Class.class)) {
                    aVar.d(c1199fF, a((Class) objInvoke));
                } else if (f.f3153a.contains(enclosingClass)) {
                    aVar.c(c1199fF, objInvoke);
                } else {
                    List<InterfaceC3332d<? extends Object>> list = C0873d.f3543a;
                    if (Enum.class.isAssignableFrom(enclosingClass)) {
                        if (!enclosingClass.isEnum()) {
                            enclosingClass = enclosingClass.getEnclosingClass();
                        }
                        l.e(enclosingClass, "if (clazz.isEnum) clazz else clazz.enclosingClass");
                        aVar.e(c1199fF, C0873d.a(enclosingClass), C1199f.f(((Enum) objInvoke).name()));
                    } else if (Annotation.class.isAssignableFrom(enclosingClass)) {
                        Class<?>[] interfaces = enclosingClass.getInterfaces();
                        l.e(interfaces, "clazz.interfaces");
                        Class annotationClass = (Class) Xe.k.P(interfaces);
                        l.e(annotationClass, "annotationClass");
                        r.a aVarB = aVar.b(C0873d.a(annotationClass), c1199fF);
                        if (aVarB != null) {
                            c(aVarB, (Annotation) objInvoke, annotationClass);
                        }
                    } else {
                        if (!enclosingClass.isArray()) {
                            throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + objInvoke);
                        }
                        r.b bVarF = aVar.f(c1199fF);
                        if (bVarF != null) {
                            Class<?> componentType = enclosingClass.getComponentType();
                            if (componentType.isEnum()) {
                                C1195b c1195bA = C0873d.a(componentType);
                                for (Object obj : (Object[]) objInvoke) {
                                    l.d(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
                                    bVarF.e(c1195bA, C1199f.f(((Enum) obj).name()));
                                }
                            } else if (componentType.equals(Class.class)) {
                                for (Object obj2 : (Object[]) objInvoke) {
                                    l.d(obj2, "null cannot be cast to non-null type java.lang.Class<*>");
                                    bVarF.d(a((Class) obj2));
                                }
                            } else if (Annotation.class.isAssignableFrom(componentType)) {
                                for (Object obj3 : (Object[]) objInvoke) {
                                    r.a aVarB2 = bVarF.b(C0873d.a(componentType));
                                    if (aVarB2 != null) {
                                        l.d(obj3, "null cannot be cast to non-null type kotlin.Annotation");
                                        c(aVarB2, (Annotation) obj3, componentType);
                                    }
                                }
                            } else {
                                for (Object obj4 : (Object[]) objInvoke) {
                                    bVarF.c(obj4);
                                }
                            }
                            bVarF.a();
                        }
                    }
                }
            } catch (IllegalAccessException unused) {
            }
        }
        aVar.a();
    }
}

package Hf;

import Bf.g0;
import Bf.h0;
import Hf.C0872c;
import Rf.InterfaceC1047a;
import ag.C1196c;
import ag.C1199f;
import ag.C1201h;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public abstract class z extends v implements Rf.d, Rf.r, Rf.p {
    public abstract Member C();

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList D(Type[] typeArr, Annotation[][] annotationArr, boolean z4) throws IllegalAccessException, InvocationTargetException {
        Method method;
        ArrayList arrayList;
        E c6;
        String str;
        boolean z7;
        C0872c.a aVar;
        ArrayList arrayList2 = new ArrayList(typeArr.length);
        C0872c c0872c = C0872c.f3541a;
        Member member = C();
        kotlin.jvm.internal.l.f(member, "member");
        C0872c.a aVar2 = C0872c.b;
        if (aVar2 == null) {
            synchronized (c0872c) {
                aVar2 = C0872c.b;
                if (aVar2 == null) {
                    Class<?> cls = member.getClass();
                    try {
                        aVar = new C0872c.a(cls.getMethod("getParameters", null), C0873d.d(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", null));
                    } catch (NoSuchMethodException unused) {
                        aVar = new C0872c.a(null, null);
                    }
                    C0872c.b = aVar;
                    aVar2 = aVar;
                }
            }
        }
        Method method2 = aVar2.f3542a;
        if (method2 == null || (method = aVar2.b) == null) {
            arrayList = null;
        } else {
            Object objInvoke = method2.invoke(member, null);
            kotlin.jvm.internal.l.d(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr = (Object[]) objInvoke;
            arrayList = new ArrayList(objArr.length);
            for (Object obj : objArr) {
                Object objInvoke2 = method.invoke(obj, null);
                kotlin.jvm.internal.l.d(objInvoke2, "null cannot be cast to non-null type kotlin.String");
                arrayList.add((String) objInvoke2);
            }
        }
        int size = arrayList != null ? arrayList.size() - typeArr.length : 0;
        int length = typeArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            Type type = typeArr[i10];
            kotlin.jvm.internal.l.f(type, "type");
            boolean z10 = type instanceof Class;
            if (z10) {
                Class cls2 = (Class) type;
                c6 = cls2.isPrimitive() ? new C(cls2) : ((type instanceof GenericArrayType) || (z10 && ((Class) type).isArray())) ? new i(type) : type instanceof WildcardType ? new H((WildcardType) type) : new t(type);
            }
            if (arrayList != null) {
                str = (String) Xe.u.X(i10 + size, arrayList);
                if (str == null) {
                    throw new IllegalStateException(("No parameter with index " + i10 + '+' + size + " (name=" + getName() + " type=" + c6 + ") in " + this).toString());
                }
            } else {
                str = null;
            }
            if (z4) {
                z7 = true;
                if (i10 != typeArr.length - 1) {
                    z7 = false;
                }
            }
            arrayList2.add(new G(c6, annotationArr[i10], str, z7));
        }
        return arrayList2;
    }

    @Override // Rf.d
    public final InterfaceC1047a a(C1196c fqName) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        Member memberC = C();
        kotlin.jvm.internal.l.d(memberC, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        Annotation[] declaredAnnotations = ((AnnotatedElement) memberC).getDeclaredAnnotations();
        if (declaredAnnotations != null) {
            return Ti.b.h(declaredAnnotations, fqName);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof z) && kotlin.jvm.internal.l.a(C(), ((z) obj).C());
    }

    @Override // Rf.d
    public final Collection getAnnotations() {
        Member memberC = C();
        kotlin.jvm.internal.l.d(memberC, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        Annotation[] declaredAnnotations = ((AnnotatedElement) memberC).getDeclaredAnnotations();
        return declaredAnnotations != null ? Ti.b.k(declaredAnnotations) : Xe.w.f10168a;
    }

    @Override // Rf.s
    public final C1199f getName() {
        String name = C().getName();
        C1199f c1199fF = name != null ? C1199f.f(name) : null;
        return c1199fF == null ? C1201h.f10871a : c1199fF;
    }

    @Override // Rf.r
    public final h0 getVisibility() {
        int modifiers = C().getModifiers();
        return Modifier.isPublic(modifiers) ? g0.h.f1224c : Modifier.isPrivate(modifiers) ? g0.e.f1221c : Modifier.isProtected(modifiers) ? Modifier.isStatic(modifiers) ? Ff.c.f2949c : Ff.b.f2948c : Ff.a.f2947c;
    }

    public final int hashCode() {
        return C().hashCode();
    }

    @Override // Rf.r
    public final boolean isAbstract() {
        return Modifier.isAbstract(C().getModifiers());
    }

    @Override // Rf.r
    public final boolean isFinal() {
        return Modifier.isFinal(C().getModifiers());
    }

    @Override // Rf.r
    public final boolean isStatic() {
        return Modifier.isStatic(C().getModifiers());
    }

    @Override // Rf.p
    public final r p() {
        Class<?> declaringClass = C().getDeclaringClass();
        kotlin.jvm.internal.l.e(declaringClass, "member.declaringClass");
        return new r(declaringClass);
    }

    public final String toString() {
        return getClass().getName() + ": " + C();
    }
}

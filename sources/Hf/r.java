package Hf;

import A.X;
import Bf.g0;
import Bf.h0;
import Hf.C0871b;
import Rf.InterfaceC1047a;
import ag.C1196c;
import ag.C1199f;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends v implements Rf.d, Rf.r, Rf.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f3559a;

    public r(Class<?> klass) {
        kotlin.jvm.internal.l.f(klass, "klass");
        this.f3559a = klass;
    }

    @Override // Rf.d
    public final InterfaceC1047a a(C1196c fqName) {
        Annotation[] declaredAnnotations;
        kotlin.jvm.internal.l.f(fqName, "fqName");
        Class<?> cls = this.f3559a;
        if (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) {
            return null;
        }
        return Ti.b.h(declaredAnnotations, fqName);
    }

    @Override // Rf.g
    public final C1196c c() {
        return C0873d.a(this.f3559a).b();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            if (kotlin.jvm.internal.l.a(this.f3559a, ((r) obj).f3559a)) {
                return true;
            }
        }
        return false;
    }

    @Override // Rf.g
    public final Collection<Rf.j> g() {
        Class cls;
        Class<?> cls2 = this.f3559a;
        cls = Object.class;
        if (kotlin.jvm.internal.l.a(cls2, cls)) {
            return Xe.w.f10168a;
        }
        kotlin.jvm.internal.G g2 = new kotlin.jvm.internal.G(2);
        Type genericSuperclass = cls2.getGenericSuperclass();
        g2.a(genericSuperclass != null ? genericSuperclass : Object.class);
        Type[] genericInterfaces = cls2.getGenericInterfaces();
        kotlin.jvm.internal.l.e(genericInterfaces, "klass.genericInterfaces");
        g2.b(genericInterfaces);
        ArrayList arrayList = (ArrayList) g2.b;
        List listA = Xe.m.A(arrayList.toArray(new Type[arrayList.size()]));
        ArrayList arrayList2 = new ArrayList(Xe.m.y(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            arrayList2.add(new t((Type) it.next()));
        }
        return arrayList2;
    }

    @Override // Rf.d
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        Class<?> cls = this.f3559a;
        return (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) ? Xe.w.f10168a : Ti.b.k(declaredAnnotations);
    }

    @Override // Rf.g
    public final Collection getConstructors() {
        Constructor<?>[] declaredConstructors = this.f3559a.getDeclaredConstructors();
        kotlin.jvm.internal.l.e(declaredConstructors, "klass.declaredConstructors");
        return Bg.w.K(Bg.w.I(Bg.w.F(Xe.k.B(declaredConstructors), j.f3551a), k.f3552a));
    }

    @Override // Rf.g
    public final Collection getFields() {
        Field[] declaredFields = this.f3559a.getDeclaredFields();
        kotlin.jvm.internal.l.e(declaredFields, "klass.declaredFields");
        return Bg.w.K(Bg.w.I(Bg.w.F(Xe.k.B(declaredFields), l.f3553a), m.f3554a));
    }

    @Override // Rf.g
    public final Collection getMethods() {
        Method[] declaredMethods = this.f3559a.getDeclaredMethods();
        kotlin.jvm.internal.l.e(declaredMethods, "klass.declaredMethods");
        return Bg.w.K(Bg.w.I(Bg.w.E(Xe.k.B(declaredMethods), new p(this, 0)), q.f3558a));
    }

    @Override // Rf.s
    public final C1199f getName() {
        return C1199f.f(this.f3559a.getSimpleName());
    }

    @Override // Rf.y
    public final ArrayList getTypeParameters() {
        TypeVariable<Class<?>>[] typeParameters = this.f3559a.getTypeParameters();
        kotlin.jvm.internal.l.e(typeParameters, "klass.typeParameters");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Class<?>> typeVariable : typeParameters) {
            arrayList.add(new F(typeVariable));
        }
        return arrayList;
    }

    @Override // Rf.r
    public final h0 getVisibility() {
        int modifiers = this.f3559a.getModifiers();
        return Modifier.isPublic(modifiers) ? g0.h.f1224c : Modifier.isPrivate(modifiers) ? g0.e.f1221c : Modifier.isProtected(modifiers) ? Modifier.isStatic(modifiers) ? Ff.c.f2949c : Ff.b.f2948c : Ff.a.f2947c;
    }

    public final int hashCode() {
        return this.f3559a.hashCode();
    }

    @Override // Rf.r
    public final boolean isAbstract() {
        return Modifier.isAbstract(this.f3559a.getModifiers());
    }

    @Override // Rf.g
    public final boolean isAnnotationType() {
        return this.f3559a.isAnnotation();
    }

    @Override // Rf.r
    public final boolean isFinal() {
        return Modifier.isFinal(this.f3559a.getModifiers());
    }

    @Override // Rf.g
    public final boolean isInterface() {
        return this.f3559a.isInterface();
    }

    @Override // Rf.r
    public final boolean isStatic() {
        return Modifier.isStatic(this.f3559a.getModifiers());
    }

    @Override // Rf.g
    public final Collection k() {
        Class<?>[] declaredClasses = this.f3559a.getDeclaredClasses();
        kotlin.jvm.internal.l.e(declaredClasses, "klass.declaredClasses");
        return Bg.w.K(Bg.w.J(Bg.w.F(Xe.k.B(declaredClasses), n.f3555a), o.f3556a));
    }

    @Override // Rf.g
    public final Collection<Rf.j> l() throws IllegalAccessException, InvocationTargetException {
        Class<?> clazz = this.f3559a;
        kotlin.jvm.internal.l.f(clazz, "clazz");
        C0871b.a aVar = C0871b.f3538a;
        Class[] clsArr = null;
        if (aVar == null) {
            try {
                aVar = new C0871b.a(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
            } catch (NoSuchMethodException unused) {
                aVar = new C0871b.a(null, null, null, null);
            }
            C0871b.f3538a = aVar;
        }
        Method method = aVar.b;
        if (method != null) {
            Object objInvoke = method.invoke(clazz, null);
            kotlin.jvm.internal.l.d(objInvoke, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
            clsArr = (Class[]) objInvoke;
        }
        if (clsArr == null) {
            return Xe.w.f10168a;
        }
        ArrayList arrayList = new ArrayList(clsArr.length);
        for (Class cls : clsArr) {
            arrayList.add(new t(cls));
        }
        return arrayList;
    }

    @Override // Rf.g
    public final ArrayList o() {
        Class<?> clazz = this.f3559a;
        kotlin.jvm.internal.l.f(clazz, "clazz");
        C0871b.a aVar = C0871b.f3538a;
        if (aVar == null) {
            try {
                aVar = new C0871b.a(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
            } catch (NoSuchMethodException unused) {
                aVar = new C0871b.a(null, null, null, null);
            }
            C0871b.f3538a = aVar;
        }
        Method method = aVar.d;
        Object[] objArr = method != null ? (Object[]) method.invoke(clazz, null) : null;
        if (objArr == null) {
            objArr = new Object[0];
        }
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(new D(obj));
        }
        return arrayList;
    }

    @Override // Rf.g
    public final r q() {
        Class<?> declaringClass = this.f3559a.getDeclaringClass();
        if (declaringClass != null) {
            return new r(declaringClass);
        }
        return null;
    }

    @Override // Rf.g
    public final boolean r() throws IllegalAccessException, InvocationTargetException {
        Class<?> clazz = this.f3559a;
        kotlin.jvm.internal.l.f(clazz, "clazz");
        C0871b.a aVar = C0871b.f3538a;
        Boolean bool = null;
        if (aVar == null) {
            try {
                aVar = new C0871b.a(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
            } catch (NoSuchMethodException unused) {
                aVar = new C0871b.a(null, null, null, null);
            }
            C0871b.f3538a = aVar;
        }
        Method method = aVar.f3540c;
        if (method != null) {
            Object objInvoke = method.invoke(clazz, null);
            kotlin.jvm.internal.l.d(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            bool = (Boolean) objInvoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        X.m(r.class, sb2, ": ");
        sb2.append(this.f3559a);
        return sb2.toString();
    }

    @Override // Rf.g
    public final boolean v() {
        return this.f3559a.isEnum();
    }

    @Override // Rf.g
    public final boolean w() throws IllegalAccessException, InvocationTargetException {
        Class<?> clazz = this.f3559a;
        kotlin.jvm.internal.l.f(clazz, "clazz");
        C0871b.a aVar = C0871b.f3538a;
        Boolean bool = null;
        if (aVar == null) {
            try {
                aVar = new C0871b.a(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
            } catch (NoSuchMethodException unused) {
                aVar = new C0871b.a(null, null, null, null);
            }
            C0871b.f3538a = aVar;
        }
        Method method = aVar.f3539a;
        if (method != null) {
            Object objInvoke = method.invoke(clazz, null);
            kotlin.jvm.internal.l.d(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            bool = (Boolean) objInvoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}

package Hf;

import A.C0535a3;
import A.X;
import Rf.InterfaceC1047a;
import ag.C1195b;
import ag.C1199f;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import sf.InterfaceC3332d;

/* JADX INFO: renamed from: Hf.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0874e extends v implements InterfaceC1047a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Annotation f3547a;

    public C0874e(Annotation annotation) {
        kotlin.jvm.internal.l.f(annotation, "annotation");
        this.f3547a = annotation;
    }

    @Override // Rf.InterfaceC1047a
    public final C1195b d() {
        return C0873d.a(C0535a3.m(C0535a3.g(this.f3547a)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0874e) {
            if (this.f3547a == ((C0874e) obj).f3547a) {
                return true;
            }
        }
        return false;
    }

    @Override // Rf.InterfaceC1047a
    public final ArrayList h() throws IllegalAccessException, InvocationTargetException {
        Annotation annotation = this.f3547a;
        Method[] declaredMethods = C0535a3.m(C0535a3.g(annotation)).getDeclaredMethods();
        kotlin.jvm.internal.l.e(declaredMethods, "annotation.annotationClass.java.declaredMethods");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            Object objInvoke = method.invoke(annotation, null);
            kotlin.jvm.internal.l.e(objInvoke, "method.invoke(annotation)");
            C1199f c1199fF = C1199f.f(method.getName());
            Class<?> cls = objInvoke.getClass();
            List<InterfaceC3332d<? extends Object>> list = C0873d.f3543a;
            arrayList.add(Enum.class.isAssignableFrom(cls) ? new w(c1199fF, (Enum) objInvoke) : objInvoke instanceof Annotation ? new C0876g(c1199fF, (Annotation) objInvoke) : objInvoke instanceof Object[] ? new C0877h(c1199fF, (Object[]) objInvoke) : objInvoke instanceof Class ? new s(c1199fF, (Class) objInvoke) : new y(c1199fF, objInvoke));
        }
        return arrayList;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f3547a);
    }

    @Override // Rf.InterfaceC1047a
    public final r i() {
        return new r(C0535a3.m(C0535a3.g(this.f3547a)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        X.m(C0874e.class, sb2, ": ");
        sb2.append(this.f3547a);
        return sb2.toString();
    }
}

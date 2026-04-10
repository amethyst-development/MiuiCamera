package Hf;

import A.X;
import Rf.InterfaceC1047a;
import ag.C1196c;
import ag.C1199f;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public final class F extends v implements Rf.d, Rf.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TypeVariable<?> f3532a;

    public F(TypeVariable<?> typeVariable) {
        kotlin.jvm.internal.l.f(typeVariable, "typeVariable");
        this.f3532a = typeVariable;
    }

    @Override // Rf.d
    public final InterfaceC1047a a(C1196c fqName) {
        Annotation[] declaredAnnotations;
        kotlin.jvm.internal.l.f(fqName, "fqName");
        TypeVariable<?> typeVariable = this.f3532a;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        if (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) {
            return null;
        }
        return Ti.b.h(declaredAnnotations, fqName);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof F) {
            if (kotlin.jvm.internal.l.a(this.f3532a, ((F) obj).f3532a)) {
                return true;
            }
        }
        return false;
    }

    @Override // Rf.d
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        TypeVariable<?> typeVariable = this.f3532a;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        return (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) ? Xe.w.f10168a : Ti.b.k(declaredAnnotations);
    }

    @Override // Rf.s
    public final C1199f getName() {
        return C1199f.f(this.f3532a.getName());
    }

    @Override // Rf.x
    public final Collection getUpperBounds() {
        Type[] bounds = this.f3532a.getBounds();
        kotlin.jvm.internal.l.e(bounds, "typeVariable.bounds");
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new t(type));
        }
        t tVar = (t) Xe.u.l0(arrayList);
        Collection collection = arrayList;
        if (kotlin.jvm.internal.l.a(tVar != null ? tVar.f3560a : null, Object.class)) {
            collection = Xe.w.f10168a;
        }
        return collection;
    }

    public final int hashCode() {
        return this.f3532a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        X.m(F.class, sb2, ": ");
        sb2.append(this.f3532a);
        return sb2.toString();
    }
}

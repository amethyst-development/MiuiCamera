package Hf;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends z implements Rf.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Constructor<?> f3561a;

    public u(Constructor<?> member) {
        kotlin.jvm.internal.l.f(member, "member");
        this.f3561a = member;
    }

    @Override // Hf.z
    public final Member C() {
        return this.f3561a;
    }

    @Override // Rf.k
    public final List<Rf.z> e() {
        Constructor<?> constructor = this.f3561a;
        Type[] types = constructor.getGenericParameterTypes();
        kotlin.jvm.internal.l.e(types, "types");
        if (types.length == 0) {
            return Xe.w.f10168a;
        }
        Class<?> declaringClass = constructor.getDeclaringClass();
        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
            types = (Type[]) Jg.i.h(1, types.length, types);
        }
        Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
        if (parameterAnnotations.length >= types.length) {
            if (parameterAnnotations.length > types.length) {
                parameterAnnotations = (Annotation[][]) Jg.i.h(parameterAnnotations.length - types.length, parameterAnnotations.length, parameterAnnotations);
            }
            return D(types, parameterAnnotations, constructor.isVarArgs());
        }
        throw new IllegalStateException("Illegal generic signature: " + constructor);
    }

    @Override // Rf.y
    public final ArrayList getTypeParameters() {
        TypeVariable<Constructor<?>>[] typeParameters = this.f3561a.getTypeParameters();
        kotlin.jvm.internal.l.e(typeParameters, "member.typeParameters");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Constructor<?>> typeVariable : typeParameters) {
            arrayList.add(new F(typeVariable));
        }
        return arrayList;
    }
}

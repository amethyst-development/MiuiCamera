package Hf;

import java.lang.annotation.Annotation;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;
import sf.InterfaceC3332d;

/* JADX INFO: loaded from: classes6.dex */
public final class A extends z implements Rf.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f3528a;

    public A(Method member) {
        kotlin.jvm.internal.l.f(member, "member");
        this.f3528a = member;
    }

    @Override // Rf.q
    public final boolean B() {
        Object defaultValue = this.f3528a.getDefaultValue();
        Object wVar = null;
        if (defaultValue != null) {
            Class<?> cls = defaultValue.getClass();
            List<InterfaceC3332d<? extends Object>> list = C0873d.f3543a;
            wVar = Enum.class.isAssignableFrom(cls) ? new w(null, (Enum) defaultValue) : defaultValue instanceof Annotation ? new C0876g(null, (Annotation) defaultValue) : defaultValue instanceof Object[] ? new C0877h(null, (Object[]) defaultValue) : defaultValue instanceof Class ? new s(null, (Class) defaultValue) : new y(null, defaultValue);
        }
        return wVar != null;
    }

    @Override // Hf.z
    public final Member C() {
        return this.f3528a;
    }

    @Override // Rf.q
    public final List<Rf.z> e() {
        Method method = this.f3528a;
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        kotlin.jvm.internal.l.e(genericParameterTypes, "member.genericParameterTypes");
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        kotlin.jvm.internal.l.e(parameterAnnotations, "member.parameterAnnotations");
        return D(genericParameterTypes, parameterAnnotations, method.isVarArgs());
    }

    @Override // Rf.y
    public final ArrayList getTypeParameters() {
        TypeVariable<Method>[] typeParameters = this.f3528a.getTypeParameters();
        kotlin.jvm.internal.l.e(typeParameters, "member.typeParameters");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Method> typeVariable : typeParameters) {
            arrayList.add(new F(typeVariable));
        }
        return arrayList;
    }

    @Override // Rf.q
    public final E y() {
        Type genericReturnType = this.f3528a.getGenericReturnType();
        kotlin.jvm.internal.l.e(genericReturnType, "member.genericReturnType");
        boolean z4 = genericReturnType instanceof Class;
        if (z4) {
            Class cls = (Class) genericReturnType;
            if (cls.isPrimitive()) {
                return new C(cls);
            }
        }
        return ((genericReturnType instanceof GenericArrayType) || (z4 && ((Class) genericReturnType).isArray())) ? new i(genericReturnType) : genericReturnType instanceof WildcardType ? new H((WildcardType) genericReturnType) : new t(genericReturnType);
    }
}

package Hf;

import Rf.InterfaceC1047a;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends E implements Rf.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f3549a;
    public final E b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Xe.w f3550c;

    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: java.lang.Class<?> */
    /* JADX WARN: Multi-variable type inference failed */
    public i(Type type) {
        E c6;
        E c10;
        this.f3549a = type;
        if (!(type instanceof GenericArrayType)) {
            if (type instanceof Class) {
                Class cls = (Class) type;
                if (cls.isArray()) {
                    Class<?> componentType = cls.getComponentType();
                    kotlin.jvm.internal.l.e(componentType, "getComponentType()");
                    c6 = componentType.isPrimitive() ? new C(componentType) : ((componentType instanceof GenericArrayType) || componentType.isArray()) ? new i(componentType) : componentType instanceof WildcardType ? new H((WildcardType) componentType) : new t(componentType);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + type.getClass() + "): " + type);
        }
        Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
        kotlin.jvm.internal.l.e(genericComponentType, "genericComponentType");
        boolean z4 = genericComponentType instanceof Class;
        if (z4) {
            Class cls2 = (Class) genericComponentType;
            if (cls2.isPrimitive()) {
                c10 = new C(cls2);
                this.b = c10;
                this.f3550c = Xe.w.f10168a;
            }
        }
        c6 = ((genericComponentType instanceof GenericArrayType) || (z4 && ((Class) genericComponentType).isArray())) ? new i(genericComponentType) : genericComponentType instanceof WildcardType ? new H((WildcardType) genericComponentType) : new t(genericComponentType);
        c10 = c6;
        this.b = c10;
        this.f3550c = Xe.w.f10168a;
    }

    @Override // Hf.E
    public final Type C() {
        return this.f3549a;
    }

    @Override // Rf.d
    public final Collection<InterfaceC1047a> getAnnotations() {
        return this.f3550c;
    }

    @Override // Rf.f
    public final E x() {
        return this.b;
    }
}

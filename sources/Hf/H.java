package Hf;

import Rf.InterfaceC1047a;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public final class H extends E implements Rf.A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WildcardType f3535a;
    public final Xe.w b = Xe.w.f10168a;

    public H(WildcardType wildcardType) {
        this.f3535a = wildcardType;
    }

    @Override // Rf.A
    public final boolean A() {
        kotlin.jvm.internal.l.e(this.f3535a.getUpperBounds(), "reflectType.upperBounds");
        return !kotlin.jvm.internal.l.a(Xe.k.H(r1), Object.class);
    }

    @Override // Hf.E
    public final Type C() {
        return this.f3535a;
    }

    @Override // Rf.d
    public final Collection<InterfaceC1047a> getAnnotations() {
        return this.b;
    }

    @Override // Rf.A
    public final E s() {
        E iVar;
        WildcardType wildcardType = this.f3535a;
        Type[] upperBounds = wildcardType.getUpperBounds();
        Type[] lowerBounds = wildcardType.getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + wildcardType);
        }
        if (lowerBounds.length != 1) {
            if (upperBounds.length == 1) {
                Type ub2 = (Type) Xe.k.P(upperBounds);
                if (!kotlin.jvm.internal.l.a(ub2, Object.class)) {
                    kotlin.jvm.internal.l.e(ub2, "ub");
                    boolean z4 = ub2 instanceof Class;
                    if (z4) {
                        Class cls = (Class) ub2;
                        if (cls.isPrimitive()) {
                            return new C(cls);
                        }
                    }
                    iVar = ((ub2 instanceof GenericArrayType) || (z4 && ((Class) ub2).isArray())) ? new i(ub2) : ub2 instanceof WildcardType ? new H((WildcardType) ub2) : new t(ub2);
                }
            }
            return null;
        }
        Object objP = Xe.k.P(lowerBounds);
        kotlin.jvm.internal.l.e(objP, "lowerBounds.single()");
        Type type = (Type) objP;
        boolean z7 = type instanceof Class;
        if (z7) {
            Class cls2 = (Class) type;
            if (cls2.isPrimitive()) {
                return new C(cls2);
            }
        }
        iVar = ((type instanceof GenericArrayType) || (z7 && ((Class) type).isArray())) ? new i(type) : type instanceof WildcardType ? new H((WildcardType) type) : new t(type);
        return iVar;
    }
}

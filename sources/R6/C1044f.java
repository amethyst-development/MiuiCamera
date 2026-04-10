package R6;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Type;

/* JADX INFO: renamed from: R6.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1044f extends o {
    public final Constructor<?> d;

    public C1044f(F f10, Constructor<?> constructor, G1.l lVar, G1.l[] lVarArr) {
        super(f10, lVar, lVarArr);
        if (constructor == null) {
            throw new IllegalArgumentException("Null constructor not allowed");
        }
        this.d = constructor;
    }

    @Override // R6.AbstractC1040b
    public final AnnotatedElement b() {
        return this.d;
    }

    @Override // R6.AbstractC1040b
    public final String d() {
        return this.d.getName();
    }

    @Override // R6.AbstractC1040b
    public final Class<?> e() {
        return this.d.getDeclaringClass();
    }

    @Override // R6.AbstractC1040b
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!b7.i.s(C1044f.class, obj)) {
            return false;
        }
        Constructor<?> constructor = ((C1044f) obj).d;
        Constructor<?> constructor2 = this.d;
        return constructor == null ? constructor2 == null : constructor.equals(constructor2);
    }

    @Override // R6.AbstractC1040b
    public final J6.i f() {
        return this.f8232a.a(this.d.getDeclaringClass());
    }

    @Override // R6.j
    public final Class<?> h() {
        return this.d.getDeclaringClass();
    }

    @Override // R6.AbstractC1040b
    public final int hashCode() {
        return this.d.getName().hashCode();
    }

    @Override // R6.j
    public final Member j() {
        return this.d;
    }

    @Override // R6.j
    public final Object k(Object obj) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot call getValue() on constructor of ".concat(this.d.getDeclaringClass().getName()));
    }

    @Override // R6.j
    public final AbstractC1040b n(G1.l lVar) {
        return new C1044f(this.f8232a, this.d, lVar, this.f8237c);
    }

    @Override // R6.o
    public final Object o() throws Exception {
        return this.d.newInstance(null);
    }

    @Override // R6.o
    public final Object p(Object[] objArr) throws Exception {
        return this.d.newInstance(objArr);
    }

    @Override // R6.o
    public final Object q(Object obj) throws Exception {
        return this.d.newInstance(obj);
    }

    @Override // R6.o
    public final int s() {
        return this.d.getParameterCount();
    }

    @Override // R6.o
    public final J6.i t(int i10) {
        Type[] genericParameterTypes = this.d.getGenericParameterTypes();
        if (i10 >= genericParameterTypes.length) {
            return null;
        }
        return this.f8232a.a(genericParameterTypes[i10]);
    }

    @Override // R6.AbstractC1040b
    public final String toString() {
        Constructor<?> constructor = this.d;
        int parameterCount = constructor.getParameterCount();
        return String.format("[constructor for %s (%d arg%s), annotations: %s", b7.i.z(constructor.getDeclaringClass()), Integer.valueOf(parameterCount), parameterCount == 1 ? "" : "s", this.b);
    }

    @Override // R6.o
    public final Class<?> u(int i10) {
        Class<?>[] parameterTypes = this.d.getParameterTypes();
        if (i10 >= parameterTypes.length) {
            return null;
        }
        return parameterTypes[i10];
    }
}

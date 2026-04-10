package R6;

import A3.H2;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends o {
    public final transient Method d;
    public Class<?>[] e;

    public k(F f10, Method method, G1.l lVar, G1.l[] lVarArr) {
        super(f10, lVar, lVarArr);
        if (method == null) {
            throw new IllegalArgumentException("Cannot construct AnnotatedMethod with null Method");
        }
        this.d = method;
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
        return this.d.getReturnType();
    }

    @Override // R6.AbstractC1040b
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!b7.i.s(k.class, obj)) {
            return false;
        }
        Method method = ((k) obj).d;
        Method method2 = this.d;
        return method == null ? method2 == null : method.equals(method2);
    }

    @Override // R6.AbstractC1040b
    public final J6.i f() {
        return this.f8232a.a(this.d.getGenericReturnType());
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
    public final String i() {
        String strI = super.i();
        Method method = this.d;
        int parameterCount = method.getParameterCount();
        if (parameterCount == 0) {
            return androidx.concurrent.futures.a.g(strI, "()");
        }
        if (parameterCount != 1) {
            return String.format("%s(%d params)", super.i(), Integer.valueOf(method.getParameterCount()));
        }
        StringBuilder sbI = H2.i(strI, "(");
        sbI.append(u(0).getName());
        sbI.append(")");
        return sbI.toString();
    }

    @Override // R6.j
    public final Member j() {
        return this.d;
    }

    @Override // R6.j
    public final Object k(Object obj) throws IllegalArgumentException {
        try {
            return this.d.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new IllegalArgumentException("Failed to getValue() with method " + this.i() + ": " + b7.i.i(e), e);
        }
    }

    @Override // R6.j
    public final AbstractC1040b n(G1.l lVar) {
        return new k(this.f8232a, this.d, lVar, this.f8237c);
    }

    @Override // R6.o
    public final Object o() throws Exception {
        return this.d.invoke(null, null);
    }

    @Override // R6.o
    public final Object p(Object[] objArr) throws Exception {
        return this.d.invoke(null, objArr);
    }

    @Override // R6.o
    public final Object q(Object obj) throws Exception {
        return this.d.invoke(null, obj);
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
        return "[method " + i() + "]";
    }

    @Override // R6.o
    public final Class<?> u(int i10) {
        if (this.e == null) {
            this.e = this.d.getParameterTypes();
        }
        Class<?>[] clsArr = this.e;
        if (clsArr.length <= 0) {
            return null;
        }
        return clsArr[0];
    }
}

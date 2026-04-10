package R6;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Field;
import java.lang.reflect.Member;

/* JADX INFO: renamed from: R6.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1046h extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Field f8228c;

    public C1046h(F f10, Field field, G1.l lVar) {
        super(f10, lVar);
        this.f8228c = field;
    }

    @Override // R6.AbstractC1040b
    public final AnnotatedElement b() {
        return this.f8228c;
    }

    @Override // R6.AbstractC1040b
    public final String d() {
        return this.f8228c.getName();
    }

    @Override // R6.AbstractC1040b
    public final Class<?> e() {
        return this.f8228c.getType();
    }

    @Override // R6.AbstractC1040b
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!b7.i.s(C1046h.class, obj)) {
            return false;
        }
        Field field = ((C1046h) obj).f8228c;
        Field field2 = this.f8228c;
        return field == null ? field2 == null : field.equals(field2);
    }

    @Override // R6.AbstractC1040b
    public final J6.i f() {
        return this.f8232a.a(this.f8228c.getGenericType());
    }

    @Override // R6.j
    public final Class<?> h() {
        return this.f8228c.getDeclaringClass();
    }

    @Override // R6.AbstractC1040b
    public final int hashCode() {
        return this.f8228c.getName().hashCode();
    }

    @Override // R6.j
    public final Member j() {
        return this.f8228c;
    }

    @Override // R6.j
    public final Object k(Object obj) throws IllegalArgumentException {
        try {
            return this.f8228c.get(obj);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException("Failed to getValue() for field " + this.i() + ": " + e.getMessage(), e);
        }
    }

    @Override // R6.j
    public final AbstractC1040b n(G1.l lVar) {
        return new C1046h(this.f8232a, this.f8228c, lVar);
    }

    public final void o(Object obj, Object obj2) throws IllegalArgumentException {
        try {
            this.f8228c.set(obj, obj2);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException("Failed to setValue() for field " + i() + ": " + e.getMessage(), e);
        }
    }

    @Override // R6.AbstractC1040b
    public final String toString() {
        return "[field " + i() + "]";
    }
}

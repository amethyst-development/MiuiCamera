package R6;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f8236c;
    public final J6.i d;
    public final int e;

    public n(o oVar, J6.i iVar, F f10, G1.l lVar, int i10) {
        super(f10, lVar);
        this.f8236c = oVar;
        this.d = iVar;
        this.e = i10;
    }

    @Override // R6.AbstractC1040b
    public final AnnotatedElement b() {
        return null;
    }

    @Override // R6.AbstractC1040b
    public final String d() {
        return "";
    }

    @Override // R6.AbstractC1040b
    public final Class<?> e() {
        return this.d.f3983a;
    }

    @Override // R6.AbstractC1040b
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!b7.i.s(n.class, obj)) {
            return false;
        }
        n nVar = (n) obj;
        return nVar.f8236c.equals(this.f8236c) && nVar.e == this.e;
    }

    @Override // R6.AbstractC1040b
    public final J6.i f() {
        return this.d;
    }

    @Override // R6.j
    public final Class<?> h() {
        return this.f8236c.h();
    }

    @Override // R6.AbstractC1040b
    public final int hashCode() {
        return this.f8236c.hashCode() + this.e;
    }

    @Override // R6.j
    public final Member j() {
        return this.f8236c.j();
    }

    @Override // R6.j
    public final Object k(Object obj) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot call getValue() on constructor parameter of ".concat(this.f8236c.h().getName()));
    }

    @Override // R6.j
    public final AbstractC1040b n(G1.l lVar) {
        if (lVar == this.b) {
            return this;
        }
        o oVar = this.f8236c;
        G1.l[] lVarArr = oVar.f8237c;
        int i10 = this.e;
        lVarArr[i10] = lVar;
        return oVar.r(i10);
    }

    public final int o() {
        return this.e;
    }

    public final o p() {
        return this.f8236c;
    }

    @Override // R6.AbstractC1040b
    public final String toString() {
        return "[parameter #" + this.e + ", annotations: " + this.b + "]";
    }
}

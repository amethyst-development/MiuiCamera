package a7;

import A.X;

/* JADX INFO: loaded from: classes2.dex */
public class d extends m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final J6.i f10715j;

    public d(Class<?> cls, n nVar, J6.i iVar, J6.i[] iVarArr, J6.i iVar2, Object obj, Object obj2, boolean z4) {
        super(cls, nVar, iVar, iVarArr, iVar2.b, obj, obj2, z4);
        this.f10715j = iVar2;
    }

    @Override // J6.i
    public J6.i E(Class<?> cls, n nVar, J6.i iVar, J6.i[] iVarArr) {
        return new d(cls, nVar, iVar, iVarArr, this.f10715j, this.f3984c, this.d, this.e);
    }

    @Override // J6.i
    public J6.i F(J6.i iVar) {
        if (this.f10715j == iVar) {
            return this;
        }
        return new d(this.f3983a, this.f10738h, this.f10736f, this.f10737g, iVar, this.f3984c, this.d, this.e);
    }

    @Override // J6.i
    public final J6.i I(J6.i iVar) {
        J6.i iVar2;
        J6.i iVarI;
        J6.i iVarI2 = super.I(iVar);
        J6.i iVarK = iVar.k();
        return (iVarK == null || (iVarI = (iVar2 = this.f10715j).I(iVarK)) == iVar2) ? iVarI2 : iVarI2.F(iVarI);
    }

    @Override // a7.m
    public final String O() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f3983a.getName());
        J6.i iVar = this.f10715j;
        if (iVar != null && N(1)) {
            sb2.append('<');
            sb2.append(iVar.d());
            sb2.append('>');
        }
        return sb2.toString();
    }

    /* JADX DEBUG: Method merged with bridge method: G(Ljava/lang/Object;)LJ6/i; */
    @Override // J6.i
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public d G(Object obj) {
        J6.i iVarK = this.f10715j.K(obj);
        return new d(this.f3983a, this.f10738h, this.f10736f, this.f10737g, iVarK, this.f3984c, this.d, this.e);
    }

    /* JADX DEBUG: Method merged with bridge method: H(LJ6/j;)LJ6/i; */
    @Override // J6.i
    public d Q(J6.j jVar) {
        J6.i iVarL = this.f10715j.L(jVar);
        return new d(this.f3983a, this.f10738h, this.f10736f, this.f10737g, iVarL, this.f3984c, this.d, this.e);
    }

    /* JADX DEBUG: Method merged with bridge method: J()LJ6/i; */
    @Override // J6.i
    public d R() {
        if (this.e) {
            return this;
        }
        J6.i iVarR = this.f10715j.R();
        return new d(this.f3983a, this.f10738h, this.f10736f, this.f10737g, iVarR, this.f3984c, this.d, true);
    }

    /* JADX DEBUG: Method merged with bridge method: K(Ljava/lang/Object;)LJ6/i; */
    @Override // J6.i
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public d K(Object obj) {
        return new d(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10715j, this.f3984c, obj, this.e);
    }

    /* JADX DEBUG: Method merged with bridge method: L(Ljava/lang/Object;)LJ6/i; */
    @Override // J6.i
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public d L(Object obj) {
        return new d(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10715j, obj, this.d, this.e);
    }

    @Override // J6.i
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f3983a == dVar.f3983a && this.f10715j.equals(dVar.f10715j);
    }

    @Override // J6.i
    public final J6.i k() {
        return this.f10715j;
    }

    @Override // J6.i
    public final StringBuilder l(StringBuilder sb2) {
        m.M(this.f3983a, sb2, true);
        return sb2;
    }

    @Override // J6.i
    public final StringBuilder m(StringBuilder sb2) {
        m.M(this.f3983a, sb2, false);
        sb2.append('<');
        this.f10715j.m(sb2);
        sb2.append(">;");
        return sb2;
    }

    @Override // J6.i
    public final boolean t() {
        return super.t() || this.f10715j.t();
    }

    @Override // J6.i
    public String toString() {
        StringBuilder sb2 = new StringBuilder("[collection-like type; class ");
        X.m(this.f3983a, sb2, ", contains ");
        sb2.append(this.f10715j);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // J6.i
    public final boolean w() {
        return true;
    }

    @Override // J6.i
    public final boolean y() {
        return true;
    }
}

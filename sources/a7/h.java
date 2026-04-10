package a7;

import A.X;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends g {
    public h() {
        throw null;
    }

    @Override // a7.g, J6.i
    public final J6.i E(Class<?> cls, n nVar, J6.i iVar, J6.i[] iVarArr) {
        return new h(cls, nVar, iVar, iVarArr, this.f10727j, this.f10728k, this.f3984c, this.d, this.e);
    }

    @Override // a7.g, J6.i
    public final J6.i F(J6.i iVar) {
        return this.f10728k == iVar ? this : new h(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10727j, iVar, this.f3984c, this.d, this.e);
    }

    @Override // a7.g, J6.i
    public final J6.i G(Object obj) {
        J6.i iVarK = this.f10728k.K(obj);
        return new h(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10727j, iVarK, this.f3984c, this.d, this.e);
    }

    @Override // a7.g, J6.i
    /* JADX INFO: renamed from: H */
    public final J6.i Q(J6.j jVar) {
        J6.i iVarL = this.f10728k.L(jVar);
        return new h(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10727j, iVarL, this.f3984c, this.d, this.e);
    }

    @Override // a7.g, J6.i
    public final J6.i K(Object obj) {
        return new h(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10727j, this.f10728k, this.f3984c, obj, this.e);
    }

    @Override // a7.g, J6.i
    public final J6.i L(Object obj) {
        return new h(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10727j, this.f10728k, obj, this.d, this.e);
    }

    @Override // a7.g
    /* JADX INFO: renamed from: P */
    public final g G(Object obj) {
        J6.i iVarK = this.f10728k.K(obj);
        return new h(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10727j, iVarK, this.f3984c, this.d, this.e);
    }

    @Override // a7.g
    public final g Q(J6.j jVar) {
        J6.i iVarL = this.f10728k.L(jVar);
        return new h(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10727j, iVarL, this.f3984c, this.d, this.e);
    }

    @Override // a7.g
    public final g R(J6.i iVar) {
        if (iVar == this.f10727j) {
            return this;
        }
        return new h(this.f3983a, this.f10738h, this.f10736f, this.f10737g, iVar, this.f10728k, this.f3984c, this.d, this.e);
    }

    @Override // a7.g
    public final g S(J6.o oVar) {
        return new h(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10727j.L(oVar), this.f10728k, this.f3984c, this.d, this.e);
    }

    @Override // a7.g
    /* JADX INFO: renamed from: U */
    public final g K(Object obj) {
        return new h(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10727j, this.f10728k, this.f3984c, obj, this.e);
    }

    @Override // a7.g
    /* JADX INFO: renamed from: V */
    public final g L(Object obj) {
        return new h(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10727j, this.f10728k, obj, this.d, this.e);
    }

    /* JADX DEBUG: Method merged with bridge method: J()LJ6/i; */
    /* JADX DEBUG: Method merged with bridge method: T()La7/g; */
    @Override // a7.g
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public final h R() {
        if (this.e) {
            return this;
        }
        return new h(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10727j.R(), this.f10728k.R(), this.f3984c, this.d, true);
    }

    @Override // a7.g, J6.i
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[map type; class ");
        X.m(this.f3983a, sb2, ", ");
        sb2.append(this.f10727j);
        sb2.append(" -> ");
        sb2.append(this.f10728k);
        sb2.append("]");
        return sb2.toString();
    }
}

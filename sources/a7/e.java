package a7;

import A.X;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends d {
    public e() {
        throw null;
    }

    @Override // a7.d, J6.i
    public final J6.i E(Class<?> cls, n nVar, J6.i iVar, J6.i[] iVarArr) {
        return new e(cls, nVar, iVar, iVarArr, this.f10715j, this.f3984c, this.d, this.e);
    }

    @Override // a7.d, J6.i
    public final J6.i F(J6.i iVar) {
        return this.f10715j == iVar ? this : new e(this.f3983a, this.f10738h, this.f10736f, this.f10737g, iVar, this.f3984c, this.d, this.e);
    }

    @Override // a7.d, J6.i
    public final J6.i G(Object obj) {
        J6.i iVarK = this.f10715j.K(obj);
        return new e(this.f3983a, this.f10738h, this.f10736f, this.f10737g, iVarK, this.f3984c, this.d, this.e);
    }

    @Override // a7.d, J6.i
    /* JADX INFO: renamed from: H */
    public final J6.i Q(J6.j jVar) {
        J6.i iVarL = this.f10715j.L(jVar);
        return new e(this.f3983a, this.f10738h, this.f10736f, this.f10737g, iVarL, this.f3984c, this.d, this.e);
    }

    @Override // a7.d, J6.i
    public final J6.i K(Object obj) {
        return new e(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10715j, this.f3984c, obj, this.e);
    }

    @Override // a7.d, J6.i
    public final J6.i L(Object obj) {
        return new e(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10715j, obj, this.d, this.e);
    }

    @Override // a7.d
    /* JADX INFO: renamed from: P */
    public final d G(Object obj) {
        J6.i iVarK = this.f10715j.K(obj);
        return new e(this.f3983a, this.f10738h, this.f10736f, this.f10737g, iVarK, this.f3984c, this.d, this.e);
    }

    @Override // a7.d
    public final d Q(J6.j jVar) {
        J6.i iVarL = this.f10715j.L(jVar);
        return new e(this.f3983a, this.f10738h, this.f10736f, this.f10737g, iVarL, this.f3984c, this.d, this.e);
    }

    @Override // a7.d
    /* JADX INFO: renamed from: S */
    public final d K(Object obj) {
        return new e(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10715j, this.f3984c, obj, this.e);
    }

    @Override // a7.d
    /* JADX INFO: renamed from: T */
    public final d L(Object obj) {
        return new e(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10715j, obj, this.d, this.e);
    }

    /* JADX DEBUG: Method merged with bridge method: J()LJ6/i; */
    /* JADX DEBUG: Method merged with bridge method: R()La7/d; */
    @Override // a7.d
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final e R() {
        if (this.e) {
            return this;
        }
        return new e(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10715j.R(), this.f3984c, this.d, true);
    }

    @Override // a7.d, J6.i
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[collection type; class ");
        X.m(this.f3983a, sb2, ", contains ");
        sb2.append(this.f10715j);
        sb2.append("]");
        return sb2.toString();
    }
}

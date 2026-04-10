package a7;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public J6.i f10734j;

    public k() {
        throw null;
    }

    @Override // J6.i
    public final J6.i E(Class<?> cls, n nVar, J6.i iVar, J6.i[] iVarArr) {
        return null;
    }

    @Override // J6.i
    public final J6.i F(J6.i iVar) {
        return this;
    }

    @Override // J6.i
    public final J6.i G(Object obj) {
        return this;
    }

    @Override // J6.i
    /* JADX INFO: renamed from: H */
    public final J6.i Q(J6.j jVar) {
        return this;
    }

    @Override // J6.i
    /* JADX INFO: renamed from: J */
    public final J6.i R() {
        return this;
    }

    @Override // J6.i
    public final J6.i K(Object obj) {
        return this;
    }

    @Override // J6.i
    public final J6.i L(Object obj) {
        return this;
    }

    @Override // J6.i
    public final boolean equals(Object obj) {
        return obj == this;
    }

    @Override // a7.m, J6.i
    public final n j() {
        J6.i iVar = this.f10734j;
        return iVar != null ? iVar.j() : this.f10738h;
    }

    @Override // J6.i
    public final StringBuilder l(StringBuilder sb2) {
        J6.i iVar = this.f10734j;
        return iVar != null ? iVar.l(sb2) : sb2;
    }

    @Override // J6.i
    public final StringBuilder m(StringBuilder sb2) {
        J6.i iVar = this.f10734j;
        if (iVar != null) {
            return iVar.l(sb2);
        }
        sb2.append("?");
        return sb2;
    }

    @Override // a7.m, J6.i
    public final J6.i q() {
        J6.i iVar = this.f10734j;
        return iVar != null ? iVar.q() : this.f10736f;
    }

    @Override // J6.i
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("[recursive type; ");
        J6.i iVar = this.f10734j;
        if (iVar == null) {
            sb2.append("UNRESOLVED");
        } else {
            sb2.append(iVar.f3983a.getName());
        }
        return sb2.toString();
    }

    @Override // J6.i
    public final boolean y() {
        return false;
    }
}

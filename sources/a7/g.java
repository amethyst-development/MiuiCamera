package a7;

/* JADX INFO: loaded from: classes2.dex */
public class g extends m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final J6.i f10727j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final J6.i f10728k;

    public g(Class<?> cls, n nVar, J6.i iVar, J6.i[] iVarArr, J6.i iVar2, J6.i iVar3, Object obj, Object obj2, boolean z4) {
        super(cls, nVar, iVar, iVarArr, iVar2.b ^ iVar3.b, obj, obj2, z4);
        this.f10727j = iVar2;
        this.f10728k = iVar3;
    }

    @Override // J6.i
    public final boolean B() {
        return true;
    }

    @Override // J6.i
    public J6.i E(Class<?> cls, n nVar, J6.i iVar, J6.i[] iVarArr) {
        return new g(cls, nVar, iVar, iVarArr, this.f10727j, this.f10728k, this.f3984c, this.d, this.e);
    }

    @Override // J6.i
    public J6.i F(J6.i iVar) {
        if (this.f10728k == iVar) {
            return this;
        }
        return new g(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10727j, iVar, this.f3984c, this.d, this.e);
    }

    @Override // J6.i
    public final J6.i I(J6.i iVar) {
        J6.i iVar2;
        J6.i iVarI;
        J6.i iVar3;
        J6.i iVarI2;
        J6.i iVarI3 = super.I(iVar);
        J6.i iVarO = iVar.o();
        if ((iVarI3 instanceof g) && iVarO != null && (iVarI2 = (iVar3 = this.f10727j).I(iVarO)) != iVar3) {
            iVarI3 = ((g) iVarI3).R(iVarI2);
        }
        J6.i iVarK = iVar.k();
        return (iVarK == null || (iVarI = (iVar2 = this.f10728k).I(iVarK)) == iVar2) ? iVarI3 : iVarI3.F(iVarI);
    }

    @Override // a7.m
    public final String O() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f3983a.getName());
        J6.i iVar = this.f10727j;
        if (iVar != null && N(2)) {
            sb2.append('<');
            sb2.append(iVar.d());
            sb2.append(',');
            sb2.append(this.f10728k.d());
            sb2.append('>');
        }
        return sb2.toString();
    }

    /* JADX DEBUG: Method merged with bridge method: G(Ljava/lang/Object;)LJ6/i; */
    @Override // J6.i
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public g G(Object obj) {
        J6.i iVarK = this.f10728k.K(obj);
        return new g(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10727j, iVarK, this.f3984c, this.d, this.e);
    }

    /* JADX DEBUG: Method merged with bridge method: H(LJ6/j;)LJ6/i; */
    @Override // J6.i
    public g Q(J6.j jVar) {
        J6.i iVarL = this.f10728k.L(jVar);
        return new g(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10727j, iVarL, this.f3984c, this.d, this.e);
    }

    public g R(J6.i iVar) {
        if (iVar == this.f10727j) {
            return this;
        }
        return new g(this.f3983a, this.f10738h, this.f10736f, this.f10737g, iVar, this.f10728k, this.f3984c, this.d, this.e);
    }

    public g S(J6.o oVar) {
        return new g(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10727j.L(oVar), this.f10728k, this.f3984c, this.d, this.e);
    }

    /* JADX DEBUG: Method merged with bridge method: J()LJ6/i; */
    @Override // J6.i
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public g R() {
        if (this.e) {
            return this;
        }
        J6.i iVarR = this.f10728k.R();
        return new g(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10727j, iVarR, this.f3984c, this.d, true);
    }

    /* JADX DEBUG: Method merged with bridge method: K(Ljava/lang/Object;)LJ6/i; */
    @Override // J6.i
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public g K(Object obj) {
        return new g(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10727j, this.f10728k, this.f3984c, obj, this.e);
    }

    /* JADX DEBUG: Method merged with bridge method: L(Ljava/lang/Object;)LJ6/i; */
    @Override // J6.i
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public g L(Object obj) {
        return new g(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10727j, this.f10728k, obj, this.d, this.e);
    }

    @Override // J6.i
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        g gVar = (g) obj;
        return this.f3983a == gVar.f3983a && this.f10727j.equals(gVar.f10727j) && this.f10728k.equals(gVar.f10728k);
    }

    @Override // J6.i
    public final J6.i k() {
        return this.f10728k;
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
        this.f10727j.m(sb2);
        this.f10728k.m(sb2);
        sb2.append(">;");
        return sb2;
    }

    @Override // J6.i
    public final J6.i o() {
        return this.f10727j;
    }

    @Override // J6.i
    public final boolean t() {
        return super.t() || this.f10728k.t() || this.f10727j.t();
    }

    @Override // J6.i
    public String toString() {
        return String.format("[map-like type; class %s, %s -> %s]", this.f3983a.getName(), this.f10727j, this.f10728k);
    }

    @Override // J6.i
    public final boolean y() {
        return true;
    }
}

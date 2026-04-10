package a7;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends l {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f10731l = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final J6.i f10732j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final J6.i f10733k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public j(Class<?> cls, n nVar, J6.i iVar, J6.i[] iVarArr, J6.i iVar2, J6.i iVar3, Object obj, Object obj2, boolean z4) {
        super(cls, nVar, iVar, iVarArr, Objects.hashCode(iVar2), obj, obj2, z4);
        this.f10732j = iVar2;
        this.f10733k = iVar3 == null ? this : iVar3;
    }

    @Override // a7.l, J6.i
    public final J6.i E(Class<?> cls, n nVar, J6.i iVar, J6.i[] iVarArr) {
        return new j(cls, this.f10738h, iVar, iVarArr, this.f10732j, this.f10733k, this.f3984c, this.d, this.e);
    }

    @Override // a7.l, J6.i
    public final J6.i F(J6.i iVar) {
        if (this.f10732j == iVar) {
            return this;
        }
        return new j(this.f3983a, this.f10738h, this.f10736f, this.f10737g, iVar, this.f10733k, this.f3984c, this.d, this.e);
    }

    @Override // a7.l, J6.i
    public final J6.i G(Object obj) {
        J6.i iVar = this.f10732j;
        if (obj == iVar.d) {
            return this;
        }
        return new j(this.f3983a, this.f10738h, this.f10736f, this.f10737g, iVar.K(obj), this.f10733k, this.f3984c, this.d, this.e);
    }

    @Override // a7.l, J6.i
    public final J6.i K(Object obj) {
        if (obj == this.d) {
            return this;
        }
        return new j(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10732j, this.f10733k, this.f3984c, obj, this.e);
    }

    @Override // a7.l, J6.i
    public final J6.i L(Object obj) {
        if (obj == this.f3984c) {
            return this;
        }
        return new j(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10732j, this.f10733k, obj, this.d, this.e);
    }

    @Override // a7.l, a7.m
    public final String O() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f3983a.getName());
        J6.i iVar = this.f10732j;
        if (iVar != null && N(1)) {
            sb2.append('<');
            sb2.append(iVar.d());
            sb2.append('>');
        }
        return sb2.toString();
    }

    @Override // a7.l
    /* JADX INFO: renamed from: S */
    public final l K(Object obj) {
        if (obj == this.d) {
            return this;
        }
        return new j(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10732j, this.f10733k, this.f3984c, obj, this.e);
    }

    @Override // a7.l
    /* JADX INFO: renamed from: T */
    public final l L(Object obj) {
        if (obj == this.f3984c) {
            return this;
        }
        return new j(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10732j, this.f10733k, obj, this.d, this.e);
    }

    /* JADX DEBUG: Method merged with bridge method: H(LJ6/j;)LJ6/i; */
    /* JADX DEBUG: Method merged with bridge method: Q(LJ6/j;)La7/l; */
    @Override // a7.l
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final j Q(J6.j jVar) {
        J6.i iVar = this.f10732j;
        if (jVar == iVar.f3984c) {
            return this;
        }
        return new j(this.f3983a, this.f10738h, this.f10736f, this.f10737g, iVar.L(jVar), this.f10733k, this.f3984c, this.d, this.e);
    }

    /* JADX DEBUG: Method merged with bridge method: J()LJ6/i; */
    /* JADX DEBUG: Method merged with bridge method: R()La7/l; */
    @Override // a7.l
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final j R() {
        if (this.e) {
            return this;
        }
        return new j(this.f3983a, this.f10738h, this.f10736f, this.f10737g, this.f10732j.R(), this.f10733k, this.f3984c, this.d, true);
    }

    @Override // J6.i, H6.a
    public final J6.i a() {
        return this.f10732j;
    }

    @Override // H6.a
    public final boolean c() {
        return true;
    }

    @Override // a7.l, J6.i
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != j.class) {
            return false;
        }
        j jVar = (j) obj;
        if (jVar.f3983a != this.f3983a) {
            return false;
        }
        return this.f10732j.equals(jVar.f10732j);
    }

    @Override // J6.i
    public final J6.i k() {
        return this.f10732j;
    }

    @Override // a7.l, J6.i
    public final StringBuilder l(StringBuilder sb2) {
        m.M(this.f3983a, sb2, true);
        return sb2;
    }

    @Override // a7.l, J6.i
    public final StringBuilder m(StringBuilder sb2) {
        m.M(this.f3983a, sb2, false);
        sb2.append('<');
        StringBuilder sbM = this.f10732j.m(sb2);
        sbM.append(">;");
        return sbM;
    }

    @Override // J6.i
    /* JADX INFO: renamed from: p */
    public final J6.i a() {
        return this.f10732j;
    }

    @Override // a7.l, J6.i
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("[reference type, class ");
        sb2.append(O());
        sb2.append('<');
        sb2.append(this.f10732j);
        sb2.append(">]");
        return sb2.toString();
    }

    public j(m mVar, J6.i iVar) {
        super(mVar);
        this.f10732j = iVar;
        this.f10733k = this;
    }
}

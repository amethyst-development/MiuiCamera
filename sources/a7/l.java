package a7;

/* JADX INFO: loaded from: classes2.dex */
public class l extends m {
    public l() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public l(Class<?> cls, n nVar, J6.i iVar, J6.i[] iVarArr) {
        super(cls, nVar, iVar, iVarArr, 0, null, null, false);
    }

    public static l P(Class<?> cls) {
        return new l(cls, null, null, null, 0, null, null, false);
    }

    @Override // J6.i
    public J6.i E(Class<?> cls, n nVar, J6.i iVar, J6.i[] iVarArr) {
        return null;
    }

    @Override // J6.i
    public J6.i F(J6.i iVar) {
        throw new IllegalArgumentException("Simple types have no content types; cannot call withContentType()");
    }

    @Override // J6.i
    public J6.i G(Object obj) {
        throw new IllegalArgumentException("Simple types have no content types; cannot call withContenTypeHandler()");
    }

    @Override // a7.m
    public String O() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f3983a.getName());
        n nVar = this.f10738h;
        int length = nVar.b.length;
        if (length > 0 && N(length)) {
            sb2.append('<');
            for (int i10 = 0; i10 < length; i10++) {
                J6.i iVarD = nVar.d(i10);
                if (i10 > 0) {
                    sb2.append(',');
                }
                sb2.append(iVarD.d());
            }
            sb2.append('>');
        }
        return sb2.toString();
    }

    /* JADX DEBUG: Method merged with bridge method: H(LJ6/j;)LJ6/i; */
    @Override // J6.i
    public l Q(J6.j jVar) {
        throw new IllegalArgumentException("Simple types have no content types; cannot call withContenValueHandler()");
    }

    /* JADX DEBUG: Method merged with bridge method: J()LJ6/i; */
    @Override // J6.i
    public l R() {
        return this.e ? this : new l(this.f3983a, this.f10738h, this.f10736f, this.f10737g, 0, this.f3984c, this.d, true);
    }

    /* JADX DEBUG: Method merged with bridge method: K(Ljava/lang/Object;)LJ6/i; */
    @Override // J6.i
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public l K(Object obj) {
        return this.d == obj ? this : new l(this.f3983a, this.f10738h, this.f10736f, this.f10737g, 0, this.f3984c, obj, this.e);
    }

    /* JADX DEBUG: Method merged with bridge method: L(Ljava/lang/Object;)LJ6/i; */
    @Override // J6.i
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public l L(Object obj) {
        return obj == this.f3984c ? this : new l(this.f3983a, this.f10738h, this.f10736f, this.f10737g, 0, obj, this.d, this.e);
    }

    @Override // J6.i
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        l lVar = (l) obj;
        if (lVar.f3983a != this.f3983a) {
            return false;
        }
        return this.f10738h.equals(lVar.f10738h);
    }

    @Override // J6.i
    public StringBuilder l(StringBuilder sb2) {
        m.M(this.f3983a, sb2, true);
        return sb2;
    }

    @Override // J6.i
    public StringBuilder m(StringBuilder sb2) {
        m.M(this.f3983a, sb2, false);
        n nVar = this.f10738h;
        int length = nVar.b.length;
        if (length > 0) {
            sb2.append('<');
            for (int i10 = 0; i10 < length; i10++) {
                sb2 = nVar.d(i10).m(sb2);
            }
            sb2.append('>');
        }
        sb2.append(';');
        return sb2;
    }

    @Override // J6.i
    public boolean r() {
        return this instanceof j;
    }

    @Override // J6.i
    public String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("[simple type, class ");
        sb2.append(O());
        sb2.append(']');
        return sb2.toString();
    }

    @Override // J6.i
    public final boolean y() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public l(Class<?> cls) {
        this(cls, n.f10740g, null, null);
    }
}

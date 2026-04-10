package J6;

import R6.E;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends L6.o<h, f> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f3945o = L6.n.b(h.class);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final W6.l f3946l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final L6.c f3947m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f3948n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public f(L6.a aVar, V6.n nVar, E e, b7.z zVar, L6.g gVar, L6.c cVar, L6.j jVar) {
        super(aVar, nVar, e, zVar, gVar, jVar);
        this.f3948n = f3945o;
        this.f3946l = W6.l.f9820a;
        this.f3947m = cVar;
    }

    @Override // L6.o
    public final L6.o l(L6.a aVar) {
        return this.b == aVar ? this : new f(this, aVar);
    }

    public final L6.o o(long j10) {
        return new f(this, j10, this.f3948n);
    }

    public final R6.q p(i iVar) {
        this.b.b.getClass();
        R6.q qVarB = R6.r.b(this, iVar);
        if (qVarB != null) {
            return qVarB;
        }
        R6.q qVarA = R6.r.a(this, iVar);
        return qVarA == null ? new R6.q(R6.r.d(this, iVar, this, false)) : qVarA;
    }

    public final R6.q q(i iVar) {
        this.b.b.getClass();
        R6.q qVarB = R6.r.b(this, iVar);
        if (qVarB != null) {
            return qVarB;
        }
        R6.q qVarA = R6.r.a(this, iVar);
        return qVarA == null ? new R6.q(R6.r.d(this, iVar, this, false)) : qVarA;
    }

    public final boolean r(h hVar) {
        return (this.f3948n & hVar.b) != 0;
    }

    public f(f fVar, long j10, int i10) {
        super(fVar, j10);
        this.f3948n = i10;
        this.f3946l = fVar.f3946l;
        this.f3947m = fVar.f3947m;
    }

    public f(f fVar, L6.a aVar) {
        super(fVar, aVar);
        this.f3948n = fVar.f3948n;
        this.f3946l = fVar.f3946l;
        this.f3947m = fVar.f3947m;
    }
}

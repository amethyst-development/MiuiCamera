package J6;

import R6.E;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
public final class A extends L6.o<B, A> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final I6.e f3904n = new I6.e();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f3905o = L6.n.b(B.class);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final I6.e f3906l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f3907m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public A(L6.a aVar, V6.n nVar, E e, b7.z zVar, L6.g gVar, L6.j jVar) {
        super(aVar, nVar, e, zVar, gVar, jVar);
        this.f3907m = f3905o;
        this.f3906l = f3904n;
    }

    @Override // L6.o
    public final L6.o l(L6.a aVar) {
        return this.b == aVar ? this : new A(this, aVar);
    }

    public final L6.o o(long j10) {
        return new A(this, j10, this.f3907m);
    }

    public final void p(AbstractC3745f abstractC3745f) {
        int i10 = B.INDENT_OUTPUT.b;
        int i11 = this.f3907m;
        if ((i10 & i11) != 0 && abstractC3745f.f30577a == null) {
            I6.e eVarI = this.f3906l;
            if (eVarI != null) {
                eVarI = eVarI.i();
            }
            if (eVarI != null) {
                abstractC3745f.f30577a = eVarI;
            }
        }
        boolean z4 = (B.WRITE_BIGDECIMAL_AS_PLAIN.b & i11) != 0;
        if (z4) {
            int i12 = z4 ? AbstractC3745f.a.WRITE_BIGDECIMAL_AS_PLAIN.b : 0;
            abstractC3745f.i(i12, i12);
        }
    }

    public final R6.q q(i iVar) {
        this.b.b.getClass();
        R6.q qVarB = R6.r.b(this, iVar);
        if (qVarB != null) {
            return qVarB;
        }
        R6.q qVarA = R6.r.a(this, iVar);
        return qVarA == null ? new R6.q(R6.r.d(this, iVar, this, true)) : qVarA;
    }

    public final boolean r(B b) {
        return (this.f3907m & b.b) != 0;
    }

    public A(A a10, long j10, int i10) {
        super(a10, j10);
        this.f3907m = i10;
        this.f3906l = a10.f3906l;
    }

    public A(A a10, L6.a aVar) {
        super(a10, aVar);
        this.f3907m = a10.f3907m;
        this.f3906l = a10.f3906l;
    }
}

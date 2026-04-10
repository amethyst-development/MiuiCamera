package N6;

import J6.AbstractC0891a;
import y6.InterfaceC3678b;

/* JADX INFO: renamed from: N6.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0964d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0891a f5630a;
    public final R6.o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5631c;
    public final a[] d;

    /* JADX INFO: renamed from: N6.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final R6.n f5632a;
        public final R6.s b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final InterfaceC3678b.a f5633c;

        public a(R6.n nVar, R6.s sVar, InterfaceC3678b.a aVar) {
            this.f5632a = nVar;
            this.b = sVar;
            this.f5633c = aVar;
        }
    }

    public C0964d(AbstractC0891a abstractC0891a, R6.o oVar, a[] aVarArr, int i10) {
        this.f5630a = abstractC0891a;
        this.b = oVar;
        this.d = aVarArr;
        this.f5631c = i10;
    }

    public static C0964d a(AbstractC0891a abstractC0891a, R6.o oVar, R6.s[] sVarArr) {
        int iS = oVar.s();
        a[] aVarArr = new a[iS];
        for (int i10 = 0; i10 < iS; i10++) {
            R6.n nVarR = oVar.r(i10);
            aVarArr[i10] = new a(nVarR, sVarArr == null ? null : sVarArr[i10], abstractC0891a.p(nVarR));
        }
        return new C0964d(abstractC0891a, oVar, aVarArr, iS);
    }

    public final J6.x b(int i10) {
        String strO = this.f5630a.o(this.d[i10].f5632a);
        if (strO == null || strO.isEmpty()) {
            return null;
        }
        return J6.x.a(strO);
    }

    public final J6.x c(int i10) {
        R6.s sVar = this.d[i10].b;
        if (sVar != null) {
            return sVar.getFullName();
        }
        return null;
    }

    public final R6.s d(int i10) {
        return this.d[i10].b;
    }

    public final String toString() {
        return this.b.toString();
    }
}

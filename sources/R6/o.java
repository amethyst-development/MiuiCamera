package R6;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G1.l[] f8237c;

    public o(F f10, G1.l lVar, G1.l[] lVarArr) {
        super(f10, lVar);
        this.f8237c = lVarArr;
    }

    public abstract Object o() throws Exception;

    public abstract Object p(Object[] objArr) throws Exception;

    public abstract Object q(Object obj) throws Exception;

    public final n r(int i10) {
        J6.i iVarT = t(i10);
        G1.l[] lVarArr = this.f8237c;
        return new n(this, iVarT, this.f8232a, (lVarArr == null || i10 < 0 || i10 >= lVarArr.length) ? null : lVarArr[i10], i10);
    }

    public abstract int s();

    public abstract J6.i t(int i10);

    public abstract Class<?> u(int i10);
}

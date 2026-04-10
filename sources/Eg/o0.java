package Eg;

/* JADX INFO: loaded from: classes6.dex */
public final class o0 extends t0 {
    public final lf.l<Throwable, We.s> e;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: lf.l<? super java.lang.Throwable, We.s> */
    /* JADX WARN: Multi-variable type inference failed */
    public o0(lf.l<? super Throwable, We.s> lVar) {
        this.e = lVar;
    }

    @Override // Eg.t0
    public final boolean h() {
        return false;
    }

    @Override // Eg.t0
    public final void i(Throwable th2) {
        this.e.invoke(th2);
    }
}

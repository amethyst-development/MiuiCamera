package Eg;

/* JADX INFO: renamed from: Eg.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC0837h extends y0 {

    /* JADX INFO: renamed from: Eg.h$a */
    public static final class a implements InterfaceC0837h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final lf.l<Throwable, We.s> f2463a;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: lf.l<? super java.lang.Throwable, We.s> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(lf.l<? super Throwable, We.s> lVar) {
            this.f2463a = lVar;
        }

        @Override // Eg.InterfaceC0837h
        public final void a(Throwable th2) {
            this.f2463a.invoke(th2);
        }

        public final String toString() {
            return "CancelHandler.UserSupplied[" + this.f2463a.getClass().getSimpleName() + '@' + J.c(this) + ']';
        }
    }

    void a(Throwable th2);
}

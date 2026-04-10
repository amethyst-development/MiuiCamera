package Eg;

/* JADX INFO: loaded from: classes6.dex */
public final class G0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<AbstractC0830d0> f2428a = new ThreadLocal<>();

    public static AbstractC0830d0 a() {
        ThreadLocal<AbstractC0830d0> threadLocal = f2428a;
        AbstractC0830d0 abstractC0830d0 = threadLocal.get();
        if (abstractC0830d0 != null) {
            return abstractC0830d0;
        }
        C0831e c0831e = new C0831e(Thread.currentThread());
        threadLocal.set(c0831e);
        return c0831e;
    }
}

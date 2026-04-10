package Eg;

import af.InterfaceC1191h;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes6.dex */
public interface p0 extends InterfaceC1191h.a {

    public static final class a implements InterfaceC1191h.b<p0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f2475a = new a();
    }

    InterfaceC0851o A(u0 u0Var);

    void a(CancellationException cancellationException);

    Z c(boolean z4, boolean z7, s0 s0Var);

    boolean isActive();

    boolean isCancelled();

    boolean start();

    CancellationException t();

    boolean v();

    Z y(lf.l<? super Throwable, We.s> lVar);
}

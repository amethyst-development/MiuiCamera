package Eg;

import Eg.p0;
import Jg.C0899f;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class U<T> extends Lg.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2439c;

    public U(int i10) {
        this.f2439c = i10;
    }

    public void a(CancellationException cancellationException) {
    }

    public abstract InterfaceC1188e<T> c();

    public Throwable e(Object obj) {
        C0856u c0856u = obj instanceof C0856u ? (C0856u) obj : null;
        if (c0856u != null) {
            return c0856u.f2480a;
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public <T> T f(Object obj) {
        return obj;
    }

    public final void g(Throwable th2) {
        E.a(c().getContext(), new I("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th2));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            InterfaceC1188e<T> interfaceC1188eC = c();
            kotlin.jvm.internal.l.d(interfaceC1188eC, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C0899f c0899f = (C0899f) interfaceC1188eC;
            InterfaceC1188e<T> interfaceC1188e = c0899f.e;
            Object obj = c0899f.f4102g;
            InterfaceC1191h context = interfaceC1188e.getContext();
            Object objC = Jg.A.c(context, obj);
            p0 p0Var = null;
            K0<?> k0C = objC != Jg.A.f4087a ? A.c(interfaceC1188e, context, objC) : null;
            try {
                InterfaceC1191h context2 = interfaceC1188e.getContext();
                Object objI = i();
                Throwable thE = e(objI);
                if (thE == null && V.j(this.f2439c)) {
                    p0Var = (p0) context2.get(p0.a.f2475a);
                }
                if (p0Var != null && !p0Var.isActive()) {
                    CancellationException cancellationExceptionT = p0Var.t();
                    a(cancellationExceptionT);
                    interfaceC1188e.resumeWith(We.l.a(cancellationExceptionT));
                } else if (thE != null) {
                    interfaceC1188e.resumeWith(We.l.a(thE));
                } else {
                    interfaceC1188e.resumeWith(f(objI));
                }
                We.s sVar = We.s.f9920a;
                if (k0C == null || k0C.k0()) {
                    Jg.A.a(context, objC);
                }
            } catch (Throwable th2) {
                if (k0C == null || k0C.k0()) {
                    Jg.A.a(context, objC);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            g(th3);
        }
    }
}

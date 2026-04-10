package Gg;

import Eg.AbstractC0823a;
import Eg.q0;
import Gg.c;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes6.dex */
public class i<E> extends AbstractC0823a<We.s> implements h<E> {
    public final c d;

    public i(InterfaceC1191h interfaceC1191h, c cVar) {
        super(interfaceC1191h, true);
        this.d = cVar;
    }

    @Override // Eg.u0
    public final void E(CancellationException cancellationException) {
        this.d.f(cancellationException, true);
        D(cancellationException);
    }

    @Override // Eg.u0, Eg.p0
    public final void a(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new q0(G(), null, this);
        }
        E(cancellationException);
    }

    @Override // Gg.x
    public final j<E> iterator() {
        c cVar = this.d;
        cVar.getClass();
        return new c.a();
    }

    @Override // Gg.y
    public final Object j(E e) {
        return this.d.j(e);
    }

    @Override // Gg.x
    public final Object k() {
        return this.d.k();
    }

    @Override // Gg.y
    public final boolean n() {
        return this.d.n();
    }

    @Override // Gg.y
    public final void q(s sVar) {
        this.d.q(sVar);
    }

    @Override // Gg.y
    public final Object s(InterfaceC1188e interfaceC1188e, Object obj) {
        return this.d.s(interfaceC1188e, obj);
    }

    @Override // Gg.x
    public final Object x(InterfaceC1188e<? super E> interfaceC1188e) {
        return this.d.x(interfaceC1188e);
    }

    @Override // Gg.y
    public final boolean z(Throwable th2) {
        return this.d.f(th2, false);
    }
}

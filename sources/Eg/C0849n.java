package Eg;

import Jg.C0899f;
import af.InterfaceC1188e;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Eg.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0849n extends t0 {
    public final C0843k<?> e;

    public C0849n(C0843k<?> c0843k) {
        this.e = c0843k;
    }

    @Override // Eg.t0
    public final boolean h() {
        return true;
    }

    @Override // Eg.t0
    public final void i(Throwable th2) {
        u0 u0VarG = g();
        C0843k<?> c0843k = this.e;
        Throwable thP = c0843k.p(u0VarG);
        if (c0843k.w()) {
            InterfaceC1188e<?> interfaceC1188e = c0843k.d;
            kotlin.jvm.internal.l.d(interfaceC1188e, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            C0899f c0899f = (C0899f) interfaceC1188e;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0899f.f4100h;
                Object obj = atomicReferenceFieldUpdater.get(c0899f);
                Ja.a aVar = Jg.g.b;
                if (!kotlin.jvm.internal.l.a(obj, aVar)) {
                    if (!(obj instanceof Throwable)) {
                        while (!atomicReferenceFieldUpdater.compareAndSet(c0899f, obj, null)) {
                            if (atomicReferenceFieldUpdater.get(c0899f) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    return;
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(c0899f, aVar, thP)) {
                    if (atomicReferenceFieldUpdater.get(c0899f) != aVar) {
                        break;
                    }
                }
                return;
            }
        }
        c0843k.d(thP);
        if (c0843k.w()) {
            return;
        }
        c0843k.m();
    }
}

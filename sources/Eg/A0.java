package Eg;

import Eg.u0;

/* JADX INFO: loaded from: classes6.dex */
public final class A0<T> extends t0 {
    public final u0.a e;

    public A0(u0.a aVar) {
        this.e = aVar;
    }

    @Override // Eg.t0
    public final boolean h() {
        return false;
    }

    @Override // Eg.t0
    public final void i(Throwable th2) {
        Object obj = u0.f2481a.get(g());
        boolean z4 = obj instanceof C0856u;
        u0.a aVar = this.e;
        if (z4) {
            aVar.resumeWith(We.l.a(((C0856u) obj).f2480a));
        } else {
            aVar.resumeWith(v0.b(obj));
        }
    }
}

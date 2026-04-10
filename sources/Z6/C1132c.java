package Z6;

import J6.InterfaceC0893c;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Z6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1132c extends F<AtomicReference<?>> {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // Z6.F
    public final Object p(AtomicReference<?> atomicReference) {
        return atomicReference.get();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // Z6.F
    public final Object q(AtomicReference<?> atomicReference) {
        return atomicReference.get();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // Z6.F
    public final boolean r(AtomicReference<?> atomicReference) {
        return atomicReference.get() != null;
    }

    @Override // Z6.F
    public final F<AtomicReference<?>> s(Object obj, boolean z4) {
        return new C1132c(this, this.d, this.e, this.f10429f, this.f10430g, obj, z4);
    }

    @Override // Z6.F
    public final F<AtomicReference<?>> t(InterfaceC0893c interfaceC0893c, U6.h hVar, J6.n<?> nVar, b7.t tVar) {
        return new C1132c(this, interfaceC0893c, hVar, nVar, tVar, this.f10432i, this.f10433j);
    }
}

package Ng;

import Jg.u;
import af.InterfaceC1191h;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends u<k> {
    public final /* synthetic */ AtomicReferenceArray e;

    public k(long j10, k kVar, int i10) {
        super(j10, kVar, i10);
        this.e = new AtomicReferenceArray(j.f5888f);
    }

    @Override // Jg.u
    public final int g() {
        return j.f5888f;
    }

    @Override // Jg.u
    public final void h(int i10, InterfaceC1191h interfaceC1191h) {
        this.e.set(i10, j.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f4123c + ", hashCode=" + hashCode() + ']';
    }
}

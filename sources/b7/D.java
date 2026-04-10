package b7;

import z6.AbstractC3750k;
import z6.C3746g;

/* JADX INFO: loaded from: classes2.dex */
public final class D extends AbstractC3750k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC3750k f11417c;
    public final C3746g d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f11418f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(AbstractC3750k abstractC3750k) {
        super(abstractC3750k);
        C6.b bVar = C6.b.f1674c;
        this.f11417c = abstractC3750k.c();
        this.e = abstractC3750k.a();
        this.f11418f = abstractC3750k.b();
        if (!(abstractC3750k instanceof F6.d)) {
            this.d = C3746g.f30589g;
        } else {
            F6.d dVar = (F6.d) abstractC3750k;
            this.d = new C3746g(bVar, -1L, -1L, dVar.f2773h, dVar.f2774i);
        }
    }

    @Override // z6.AbstractC3750k
    public final String a() {
        return this.e;
    }

    @Override // z6.AbstractC3750k
    public final Object b() {
        return this.f11418f;
    }

    @Override // z6.AbstractC3750k
    public final AbstractC3750k c() {
        return this.f11417c;
    }

    @Override // z6.AbstractC3750k
    public final void g(Object obj) {
        this.f11418f = obj;
    }

    public D(AbstractC3750k abstractC3750k, C3746g c3746g) {
        super(abstractC3750k);
        this.f11417c = abstractC3750k.c();
        this.e = abstractC3750k.a();
        this.f11418f = abstractC3750k.b();
        this.d = c3746g;
    }

    public D() {
        super(0);
        this.f11417c = null;
        this.d = C3746g.f30589g;
    }

    public D(D d, int i10) {
        super(i10);
        this.f11417c = d;
        this.d = d.d;
    }
}

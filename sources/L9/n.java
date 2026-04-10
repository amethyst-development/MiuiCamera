package L9;

import J9.a;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f4844a;

    public n(j jVar) {
        this.f4844a = jVar;
    }

    @Override // J9.a.b
    public final void a() {
        i.e.set(true);
        this.f4844a.a(Integer.valueOf(i.f4835a.decrementAndGet()));
    }

    @Override // J9.a.b
    public final void b() {
        this.f4844a.a(Integer.valueOf(i.f4835a.decrementAndGet()));
    }
}

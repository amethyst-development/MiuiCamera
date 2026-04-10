package L9;

import J9.a;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f4843a;

    public m(j jVar) {
        this.f4843a = jVar;
    }

    @Override // J9.a.b
    public final void a() {
        i.e.set(true);
        this.f4843a.a(Integer.valueOf(i.f4835a.decrementAndGet()));
    }

    @Override // J9.a.b
    public final void b() {
        this.f4843a.a(Integer.valueOf(i.f4835a.decrementAndGet()));
    }
}

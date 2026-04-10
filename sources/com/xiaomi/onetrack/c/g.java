package com.xiaomi.onetrack.c;

/* JADX INFO: loaded from: classes6.dex */
class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.xiaomi.onetrack.f.b f20080a;
    final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ d f20081c;

    public g(d dVar, com.xiaomi.onetrack.f.b bVar, boolean z4) {
        this.f20081c = dVar;
        this.f20080a = bVar;
        this.b = z4;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            this.f20081c.b(this.f20080a, this.b);
            if (this.b) {
                com.xiaomi.onetrack.a.a.a().a(this.f20080a);
            }
            com.xiaomi.onetrack.a.c.b.a().b();
            com.xiaomi.onetrack.util.r.a("EventManager", "addEvent: " + this.f20080a.e() + ", data: " + this.f20080a.g().toString());
            ah.a().a(this.f20080a.f(), false);
        } catch (Exception e) {
            com.xiaomi.onetrack.util.r.b("EventManager", "EventManager.addEvent exception: ", e);
        }
    }
}

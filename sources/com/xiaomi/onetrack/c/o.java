package com.xiaomi.onetrack.c;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f20118a;
    final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.xiaomi.onetrack.f.b f20119c;
    final /* synthetic */ Map d;
    final /* synthetic */ boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ n f20120f;

    public o(n nVar, String str, String str2, com.xiaomi.onetrack.f.b bVar, Map map, boolean z4) {
        this.f20120f = nVar;
        this.f20118a = str;
        this.b = str2;
        this.f20119c = bVar;
        this.d = map;
        this.e = z4;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            this.f20120f.b(this.f20118a, this.b, this.f20119c, this.d, this.e);
            if (this.e) {
                com.xiaomi.onetrack.a.a.a().a(this.f20119c);
            }
            com.xiaomi.onetrack.a.c.b.a().b();
            ah.a().a(this.f20119c.f(), false);
        } catch (Exception e) {
            com.xiaomi.onetrack.util.r.b("PubSubEventManager", "EventManager.addTrackMessage exception: ", e);
        }
    }
}
